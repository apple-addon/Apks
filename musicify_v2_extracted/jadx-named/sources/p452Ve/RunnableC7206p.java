package p452Ve;

import com.apple.android.music.common.views.CustomTextView;
import java.util.Objects;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: Ve.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC7206p implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f24517a = 0;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f24518b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f24519c;

    public RunnableC7206p(InterfaceC21233l interfaceC21233l, CustomTextView customTextView) {
        this.f24518b = interfaceC21233l;
        this.f24519c = customTextView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f24517a) {
            case 0:
                AbstractC7201k abstractC7201k = (AbstractC7201k) this.f24518b;
                boolean zMo9673m = abstractC7201k.mo9673m();
                C7207q c7207q = (C7207q) this.f24519c;
                if (zMo9673m) {
                    c7207q.f24522c.m9681u();
                    break;
                } else {
                    try {
                        c7207q.f24522c.m9678r(c7207q.f24521b.mo45c(abstractC7201k));
                        break;
                    } catch (C7199i e10) {
                        if (!(e10.getCause() instanceof Exception)) {
                            c7207q.f24522c.m9680t(e10);
                            return;
                        } else {
                            c7207q.f24522c.m9680t((Exception) e10.getCause());
                            return;
                        }
                    } catch (Exception e11) {
                        c7207q.f24522c.m9680t(e11);
                        return;
                    }
                }
                break;
            default:
                ((InterfaceC21233l) this.f24518b).invoke((CustomTextView) this.f24519c);
                break;
        }
    }

    public RunnableC7206p(C7207q c7207q, AbstractC7201k abstractC7201k) {
        this.f24518b = abstractC7201k;
        Objects.requireNonNull(c7207q);
        this.f24519c = c7207q;
    }
}
