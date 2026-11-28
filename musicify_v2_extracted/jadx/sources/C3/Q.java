package C3;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Q implements InterfaceC0992j {
    @Override // C3.InterfaceC0992j
    public final S createHandler(Looper looper, Handler.Callback callback) {
        return new S(new Handler(looper, callback));
    }

    @Override // C3.InterfaceC0992j
    public final long elapsedRealtime() {
        return SystemClock.elapsedRealtime();
    }
}
