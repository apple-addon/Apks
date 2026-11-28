package Ak;

import com.apple.android.music.library3.W;
import java.util.Objects;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class u implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f688a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f689b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f690c;

    public u(t tVar, Throwable th2) {
        this.f689b = tVar;
        this.f690c = th2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f688a) {
            case 0:
                W.c((t) this.f689b).resumeWith(p020ai.r.a((Throwable) this.f690c));
                break;
            default:
                Ve.A a10 = (Ve.A) this.f690c;
                try {
                    Ve.k kVarA = a10.f24173b.a(((Ve.k) this.f689b).k());
                    if (kVarA != null) {
                        Ve.D d10 = Ve.m.f24189b;
                        kVarA.g(d10, a10);
                        kVarA.e(d10, a10);
                        kVarA.a(d10, a10);
                    } else {
                        a10.onFailure(new NullPointerException("Continuation returned null"));
                    }
                    break;
                } catch (Ve.i e10) {
                    if (e10.getCause() instanceof Exception) {
                        a10.onFailure((Exception) e10.getCause());
                        return;
                    }
                    a10.onFailure(e10);
                } catch (CancellationException unused) {
                    a10.onCanceled();
                    return;
                } catch (Exception e11) {
                    a10.onFailure(e11);
                    return;
                }
                break;
        }
    }

    public u(Ve.A a10, Ve.k kVar) {
        this.f689b = kVar;
        Objects.requireNonNull(a10);
        this.f690c = a10;
    }
}
