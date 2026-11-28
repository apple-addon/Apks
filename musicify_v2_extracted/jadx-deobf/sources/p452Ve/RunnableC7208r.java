package p452Ve;

import java.util.Objects;

/* JADX INFO: renamed from: Ve.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC7208r implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC7201k f24523a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C7209s f24524b;

    public RunnableC7208r(C7209s c7209s, AbstractC7201k abstractC7201k) {
        this.f24523a = abstractC7201k;
        Objects.requireNonNull(c7209s);
        this.f24524b = c7209s;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C7209s c7209s = this.f24524b;
        try {
            AbstractC7201k abstractC7201k = (AbstractC7201k) c7209s.f24526b.mo45c(this.f24523a);
            if (abstractC7201k == null) {
                c7209s.onFailure(new NullPointerException("Continuation returned null"));
                return;
            }
            ExecutorC7188D executorC7188D = C7203m.f24508b;
            abstractC7201k.mo9667g(executorC7188D, c7209s);
            abstractC7201k.mo9665e(executorC7188D, c7209s);
            abstractC7201k.mo9661a(executorC7188D, c7209s);
        } catch (C7199i e10) {
            if (!(e10.getCause() instanceof Exception)) {
                c7209s.f24527c.m9680t(e10);
            } else {
                c7209s.f24527c.m9680t((Exception) e10.getCause());
            }
        } catch (Exception e11) {
            c7209s.f24527c.m9680t(e11);
        }
    }
}
