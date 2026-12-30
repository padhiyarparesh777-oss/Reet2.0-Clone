package ai.reetdev.app

import ai.antigem.data.receiver.TermuxOpenActivity as CoreOpenActivity

/**
 * Direct ai.reetdev.app.TermuxOpenActivity and TermuxUrlOpenActivity implementations for debug builds.
 */
class TermuxOpenActivity : CoreOpenActivity()
class TermuxUrlOpenActivity : CoreOpenActivity()
