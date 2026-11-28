package Ve;

import com.apple.android.music.common.views.CustomTextView;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class p implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24198a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f24199b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f24200c;

    public p(p308oi.l lVar, CustomTextView customTextView) {
        this.f24199b = lVar;
        this.f24200c = customTextView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f24198a) {
            case 0:
                k kVar = (k) this.f24199b;
                boolean zM = kVar.m();
                q qVar = (q) this.f24200c;
                if (zM) {
                    qVar.f24203c.u();
                    break;
                } else {
                    try {
                        qVar.f24203c.r(qVar.f24202b.c(kVar));
                        break;
                    } catch (i e10) {
                        if (!(e10.getCause() instanceof Exception)) {
                            qVar.f24203c.t(e10);
                            return;
                        } else {
                            qVar.f24203c.t((Exception) e10.getCause());
                            return;
                        }
                    } catch (Exception e11) {
                        qVar.f24203c.t(e11);
                        return;
                    }
                }
                break;
            default:
                ((p308oi.l) this.f24199b).invoke((CustomTextView) this.f24200c);
                break;
        }
    }

    public p(q qVar, k kVar) {
        this.f24199b = kVar;
        Objects.requireNonNull(qVar);
        this.f24200c = qVar;
    }
}
