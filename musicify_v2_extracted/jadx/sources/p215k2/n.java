package p215k2;

import android.app.Notification;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class n extends o {

    /* JADX INFO: compiled from: MusicApp */
    public static class a {
        public static Notification.Builder a(Notification.Builder builder, String str) {
            return builder.setCategory(str);
        }
    }

    @Override // p215k2.o
    public final void a(Bundle bundle) {
        super.a(bundle);
        bundle.putInt("android.callType", 0);
        bundle.putBoolean("android.callIsVideo", false);
        bundle.putCharSequence("android.verificationText", null);
        bundle.putParcelable("android.answerIntent", null);
        bundle.putParcelable("android.declineIntent", null);
        bundle.putParcelable("android.hangUpIntent", null);
    }

    @Override // p215k2.o
    public final void b(p pVar) {
        if (Build.VERSION.SDK_INT >= 31) {
            if (Log.isLoggable("NotifCompat", 3)) {
                String.valueOf(0);
            }
        } else {
            Notification.Builder builder = pVar.f61808a;
            builder.setContentTitle(null);
            Bundle bundle = this.f61807a.f61800q;
            CharSequence charSequence = (bundle == null || !bundle.containsKey("android.text")) ? null : this.f61807a.f61800q.getCharSequence("android.text");
            builder.setContentText(charSequence != null ? charSequence : null);
            a.a(builder, "call");
        }
    }

    @Override // p215k2.o
    public final String c() {
        return "androidx.core.app.NotificationCompat$CallStyle";
    }
}
