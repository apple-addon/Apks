package Ve;

import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class r implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k f24204a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ s f24205b;

    public r(s sVar, k kVar) {
        this.f24204a = kVar;
        Objects.requireNonNull(sVar);
        this.f24205b = sVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        s sVar = this.f24205b;
        try {
            k kVar = (k) sVar.f24207b.c(this.f24204a);
            if (kVar == null) {
                sVar.onFailure(new NullPointerException("Continuation returned null"));
                return;
            }
            D d10 = m.f24189b;
            kVar.g(d10, sVar);
            kVar.e(d10, sVar);
            kVar.a(d10, sVar);
        } catch (i e10) {
            if (!(e10.getCause() instanceof Exception)) {
                sVar.f24208c.t(e10);
            } else {
                sVar.f24208c.t((Exception) e10.getCause());
            }
        } catch (Exception e11) {
            sVar.f24208c.t(e11);
        }
    }
}
