package p722k;

import android.view.ViewGroup;
import p315P0.C4569o;
import p943x2.C24861E;
import p943x2.C24873Q;

/* JADX INFO: renamed from: k.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC19616k implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ LayoutInflaterFactory2C19613h f63256a;

    /* JADX INFO: renamed from: k.k$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends C4569o {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ RunnableC19616k f63257b;

        public a(RunnableC19616k runnableC19616k) {
            super(11);
            this.f63257b = runnableC19616k;
        }

        @Override // p943x2.InterfaceC24874S
        /* JADX INFO: renamed from: b */
        public final void mo11379b() {
            LayoutInflaterFactory2C19613h layoutInflaterFactory2C19613h = this.f63257b.f63256a;
            layoutInflaterFactory2C19613h.f63185X.setAlpha(1.0f);
            layoutInflaterFactory2C19613h.f63188a0.m30973d(null);
            layoutInflaterFactory2C19613h.f63188a0 = null;
        }

        @Override // p315P0.C4569o, p943x2.InterfaceC24874S
        /* JADX INFO: renamed from: d */
        public final void mo6878d() {
            this.f63257b.f63256a.f63185X.setVisibility(0);
        }
    }

    public RunnableC19616k(LayoutInflaterFactory2C19613h layoutInflaterFactory2C19613h) {
        this.f63256a = layoutInflaterFactory2C19613h;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewGroup viewGroup;
        LayoutInflaterFactory2C19613h layoutInflaterFactory2C19613h = this.f63256a;
        layoutInflaterFactory2C19613h.f63186Y.showAtLocation(layoutInflaterFactory2C19613h.f63185X, 55, 0, 0);
        C24873Q c24873q = layoutInflaterFactory2C19613h.f63188a0;
        if (c24873q != null) {
            c24873q.m30971b();
        }
        if (!(layoutInflaterFactory2C19613h.f63190c0 && (viewGroup = layoutInflaterFactory2C19613h.f63191d0) != null && viewGroup.isLaidOut())) {
            layoutInflaterFactory2C19613h.f63185X.setAlpha(1.0f);
            layoutInflaterFactory2C19613h.f63185X.setVisibility(0);
            return;
        }
        layoutInflaterFactory2C19613h.f63185X.setAlpha(0.0f);
        C24873Q c24873qM30917b = C24861E.m30917b(layoutInflaterFactory2C19613h.f63185X);
        c24873qM30917b.m30970a(1.0f);
        layoutInflaterFactory2C19613h.f63188a0 = c24873qM30917b;
        c24873qM30917b.m30973d(new a(this));
    }
}
