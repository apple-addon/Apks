package p047C3;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;

/* JADX INFO: renamed from: C3.Q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0503Q implements InterfaceC0530j {
    @Override // p047C3.InterfaceC0530j
    public final C0504S createHandler(Looper looper, Handler.Callback callback) {
        return new C0504S(new Handler(looper, callback));
    }

    @Override // p047C3.InterfaceC0530j
    public final long elapsedRealtime() {
        return SystemClock.elapsedRealtime();
    }
}
