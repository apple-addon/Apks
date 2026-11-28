package p047C3;

import android.os.Looper;

/* JADX INFO: renamed from: C3.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC0546t {

    /* JADX INFO: renamed from: C3.t$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a {
    }

    /* JADX INFO: renamed from: a */
    boolean mo913a(int i10, int i11);

    /* JADX INFO: renamed from: b */
    void mo914b();

    /* JADX INFO: renamed from: c */
    boolean mo915c(int i10);

    /* JADX INFO: renamed from: d */
    boolean mo916d(a aVar);

    /* JADX INFO: renamed from: e */
    boolean mo917e(Runnable runnable);

    /* JADX INFO: renamed from: f */
    boolean mo918f(long j10);

    Looper getLooper();

    C0504S.a obtainMessage(int i10);

    C0504S.a obtainMessage(int i10, int i11, int i12);

    C0504S.a obtainMessage(int i10, int i11, int i12, Object obj);

    C0504S.a obtainMessage(int i10, Object obj);

    boolean post(Runnable runnable);

    void removeMessages(int i10);

    boolean sendEmptyMessage(int i10);
}
