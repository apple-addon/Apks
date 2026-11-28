package C3;

import android.os.Looper;

/* JADX INFO: renamed from: C3.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC1001t {

    /* JADX INFO: renamed from: C3.t$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a {
    }

    boolean a(int i10, int i11);

    void b();

    boolean c(int i10);

    boolean d(a aVar);

    boolean e(Runnable runnable);

    boolean f(long j10);

    Looper getLooper();

    S.a obtainMessage(int i10);

    S.a obtainMessage(int i10, int i11, int i12);

    S.a obtainMessage(int i10, int i11, int i12, Object obj);

    S.a obtainMessage(int i10, Object obj);

    boolean post(Runnable runnable);

    void removeMessages(int i10);

    boolean sendEmptyMessage(int i10);
}
