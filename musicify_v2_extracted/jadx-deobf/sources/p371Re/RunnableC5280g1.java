package p371Re;

import ne.C20856m;

/* JADX INFO: renamed from: Re.g1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC5280g1 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C5290i f18072a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ BinderC5218V0 f18073b;

    public RunnableC5280g1(BinderC5218V0 binderC5218V0, C5290i c5290i) {
        this.f18072a = c5290i;
        this.f18073b = binderC5218V0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BinderC5218V0 binderC5218V0 = this.f18073b;
        binderC5218V0.f17883f.m7696i0();
        C5290i c5290i = this.f18072a;
        Object objM7736a = c5290i.f18099c.m7736a();
        C5259c4 c5259c4 = binderC5218V0.f17883f;
        if (objM7736a == null) {
            c5259c4.getClass();
            String str = c5290i.f18097a;
            C20856m.m27427h(str);
            C5307k4 c5307k4M7678T = c5259c4.m7678T(str);
            if (c5307k4M7678T != null) {
                c5259c4.m7703p(c5290i, c5307k4M7678T);
                return;
            }
            return;
        }
        c5259c4.getClass();
        String str2 = c5290i.f18097a;
        C20856m.m27427h(str2);
        C5307k4 c5307k4M7678T2 = c5259c4.m7678T(str2);
        if (c5307k4M7678T2 != null) {
            c5259c4.m7672N(c5290i, c5307k4M7678T2);
        }
    }
}
