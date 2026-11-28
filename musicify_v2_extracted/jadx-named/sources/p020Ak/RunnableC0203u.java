package p020Ak;

import ai.C8541r;
import com.apple.android.music.library3.C12957W;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import p452Ve.AbstractC7201k;
import p452Ve.C7185A;
import p452Ve.C7199i;
import p452Ve.C7203m;
import p452Ve.ExecutorC7188D;

/* JADX INFO: renamed from: Ak.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC0203u implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f665a = 0;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f666b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f667c;

    public RunnableC0203u(C0202t c0202t, Throwable th2) {
        this.f666b = c0202t;
        this.f667c = th2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f665a) {
            case 0:
                C12957W.m16698c((C0202t) this.f666b).resumeWith(C8541r.m11033a((Throwable) this.f667c));
                break;
            default:
                C7185A c7185a = (C7185A) this.f667c;
                try {
                    AbstractC7201k abstractC7201kMo1523a = c7185a.f24492b.mo1523a(((AbstractC7201k) this.f666b).mo9671k());
                    if (abstractC7201kMo1523a != null) {
                        ExecutorC7188D executorC7188D = C7203m.f24508b;
                        abstractC7201kMo1523a.mo9667g(executorC7188D, c7185a);
                        abstractC7201kMo1523a.mo9665e(executorC7188D, c7185a);
                        abstractC7201kMo1523a.mo9661a(executorC7188D, c7185a);
                    } else {
                        c7185a.onFailure(new NullPointerException("Continuation returned null"));
                    }
                    break;
                } catch (C7199i e10) {
                    if (e10.getCause() instanceof Exception) {
                        c7185a.onFailure((Exception) e10.getCause());
                        return;
                    }
                    c7185a.onFailure(e10);
                } catch (CancellationException unused) {
                    c7185a.onCanceled();
                    return;
                } catch (Exception e11) {
                    c7185a.onFailure(e11);
                    return;
                }
                break;
        }
    }

    public RunnableC0203u(C7185A c7185a, AbstractC7201k abstractC7201k) {
        this.f666b = abstractC7201k;
        Objects.requireNonNull(c7185a);
        this.f667c = c7185a;
    }
}
