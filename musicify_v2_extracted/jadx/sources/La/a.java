package La;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.apple.android.music.playback.preferences.MediaPlaybackPreferences;
import p144gc.d;
import p202ja.C5143u0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class a extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f11649a = 0;

    /* JADX INFO: renamed from: La.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public class C0101a extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Context f11650a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ BroadcastReceiver.PendingResult f11651b;

        public C0101a(Context context, BroadcastReceiver.PendingResult pendingResult) {
            this.f11650a = context;
            this.f11651b = pendingResult;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() {
            d dVarD = d.d();
            Context context = this.f11650a;
            dVarD.getClass();
            boolean zH = d.h(context);
            C5143u0.f60984z = Boolean.valueOf(zH);
            C5143u0.f60961a.getClass();
            C5143u0.j().h(C5143u0.f60974o, Boolean.valueOf(zH));
            MediaPlaybackPreferences.getInstance().setCellularDataSaverEnabled(zH);
            int i10 = a.f11649a;
            this.f11651b.finish();
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        new C0101a(context, goAsync()).start();
    }
}
