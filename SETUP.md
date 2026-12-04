# Parent app setup

## GitHub secret
- `STUDYLOCK_FIREBASE_API_KEY` = Web API key of the `studylock-family` Firebase project. Restrict it in Google
  Cloud to `com.studylock.parent` (and `com.studylock.student` if you reuse one key). Optional override:
  `STUDYLOCK_PARENT_FIREBASE_APP_ID`.

## Firebase
Same project as the student app. Anonymous sign-in must be enabled and the rules from **StudyLock-Firebase**
must be deployed (they allow parent and student to share a channel). If App Check is enforced, register the
debug token for debug builds.

## Pairing
Open the parent app: it shows a 6-digit code and a QR. On the student phone open Settings -> Parent sync and
type the code or tap "Scan QR code". Keep the parent app open while pairing. Same Wi-Fi is not required (the
cloud path works anywhere), but direct Wi-Fi is used when available.

## Limits
Requests from the student appear while the parent app is open. Notifications for a closed parent app are not
built yet.

## Reports and pause vouchers
"REPORTS" shows weekly study time, level, coins and the student's day streak. "PAUSE VOUCHERS" lets you turn the
student's earned pause vouchers on or off and cap them per week (0, 15, 30 or 60 minutes).
