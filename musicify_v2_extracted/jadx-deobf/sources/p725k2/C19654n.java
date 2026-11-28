package p725k2;

import android.app.Notification;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;

/* JADX INFO: renamed from: k2.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C19654n extends AbstractC19655o {

    /* JADX INFO: renamed from: k2.n$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static Notification.Builder m26236a(Notification.Builder builder, String str) {
            return builder.setCategory(str);
        }
    }

    @Override // p725k2.AbstractC19655o
    /* JADX INFO: renamed from: a */
    public final void mo26235a(Bundle bundle) {
        super.mo26235a(bundle);
        bundle.putInt("android.callType", 0);
        bundle.putBoolean("android.callIsVideo", false);
        bundle.putCharSequence("android.verificationText", null);
        bundle.putParcelable("android.answerIntent", null);
        bundle.putParcelable("android.declineIntent", null);
        bundle.putParcelable("android.hangUpIntent", null);
    }

    @Override // p725k2.AbstractC19655o
    /* JADX INFO: renamed from: b */
    public final void mo4458b(C19656p c19656p) {
        if (Build.VERSION.SDK_INT >= 31) {
            if (Log.isLoggable("NotifCompat", 3)) {
                String.valueOf(0);
            }
        } else {
            Notification.Builder builder = c19656p.f63412a;
            builder.setContentTitle(null);
            Bundle bundle = this.f63411a.f63403q;
            CharSequence charSequence = (bundle == null || !bundle.containsKey("android.text")) ? null : this.f63411a.f63403q.getCharSequence("android.text");
            builder.setContentText(charSequence != null ? charSequence : null);
            a.m26236a(builder, "call");
        }
    }

    @Override // p725k2.AbstractC19655o
    /* JADX INFO: renamed from: c */
    public final String mo26220c() {
        return "androidx.core.app.NotificationCompat$CallStyle";
    }
}
