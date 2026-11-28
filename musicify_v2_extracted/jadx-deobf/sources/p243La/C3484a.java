package p243La;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.apple.android.music.playback.preferences.MediaPlaybackPreferences;
import p658gc.C18715d;
import p712ja.C19465u0;

/* JADX INFO: renamed from: La.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C3484a extends BroadcastReceiver {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f11784a = 0;

    /* JADX INFO: renamed from: La.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends Thread {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Context f11785a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ BroadcastReceiver.PendingResult f11786b;

        public a(Context context, BroadcastReceiver.PendingResult pendingResult) {
            this.f11785a = context;
            this.f11786b = pendingResult;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() {
            C18715d c18715dM24829d = C18715d.m24829d();
            Context context = this.f11785a;
            c18715dM24829d.getClass();
            boolean zM24833h = C18715d.m24833h(context);
            C19465u0.f62572z = Boolean.valueOf(zM24833h);
            C19465u0.f62547a.getClass();
            C19465u0.m25828j().m25683h(C19465u0.f62561o, Boolean.valueOf(zM24833h));
            MediaPlaybackPreferences.getInstance().setCellularDataSaverEnabled(zM24833h);
            int i10 = C3484a.f11784a;
            this.f11786b.finish();
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        new a(context, goAsync()).start();
    }
}
