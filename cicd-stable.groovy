node('linux') {
  stage ('Poll') {
    checkout([
      $class: 'GitSCM', branches: [[name: '*/main']], extensions: [],
      userRemoteConfigs: [[url: 'https://github.com/zopencommunity/cbxpport.git']]])
  }
  stage('Build') {
    build job: 'Port-Pipeline', parameters: [
      string(name: 'PORT_GITHUB_REPO', value: 'https://github.com/zopencommunity/cbxpport.git'),
      string(name: 'PORT_DESCRIPTION', value: 'A unified and standardized interface for extracting z/OS control block data.'),
      string(name: 'BUILD_LINE', value: 'STABLE')
    ]
  }
}
