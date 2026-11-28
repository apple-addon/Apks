package androidx.biometric;

import java.util.Objects;
import je.C19512b;
import p750le.BinderC20341O;

/* JADX INFO: renamed from: androidx.biometric.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC8667e implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f30286a = 0;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f30287b;

    public RunnableC8667e(BinderC20341O binderC20341O) {
        Objects.requireNonNull(binderC20341O);
        this.f30287b = binderC20341O;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f30286a) {
            case 0:
                ((C8668f) this.f30287b).f30288a.getClientCallback().getClass();
                break;
            default:
                ((BinderC20341O) this.f30287b).f66015l.m26801b(new C19512b(4, null, null));
                break;
        }
    }

    public RunnableC8667e(C8668f c8668f, C8670h c8670h) {
        this.f30287b = c8668f;
    }
}
