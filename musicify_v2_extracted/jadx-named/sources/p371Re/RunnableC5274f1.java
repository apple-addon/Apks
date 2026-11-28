package p371Re;

import com.google.android.gms.internal.measurement.C17057S1;
import com.google.android.gms.internal.measurement.C17252t1;
import java.util.Objects;
import ne.C20856m;
import p118F9.C1365k;
import p452Ve.AbstractC7201k;
import p452Ve.C7212v;
import p753lh.C20390b;
import p753lh.C20395g;
import p753lh.C20396h;

/* JADX INFO: renamed from: Re.f1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC5274f1 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18056a;

    /* JADX INFO: renamed from: b */
    public final Object f18057b;

    /* JADX INFO: renamed from: c */
    public final Object f18058c;

    public RunnableC5274f1(BinderC5218V0 binderC5218V0, C5307k4 c5307k4) {
        this.f18056a = 0;
        this.f18057b = c5307k4;
        this.f18058c = binderC5218V0;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        C17252t1 c17252t1M7453z;
        switch (this.f18056a) {
            case 0:
                BinderC5218V0 binderC5218V0 = (BinderC5218V0) this.f18058c;
                binderC5218V0.f17883f.m7696i0();
                C5259c4 c5259c4 = binderC5218V0.f17883f;
                C1365k.m2302f(c5259c4);
                C5307k4 c5307k4 = (C5307k4) this.f18057b;
                C20856m.m27427h(c5307k4);
                String str = c5307k4.f18174a;
                C20856m.m27424e(str);
                int i10 = 0;
                if (c5259c4.m7683Y().m7745r(null, C5153I.f17631x0)) {
                    c5259c4.mo7586b().getClass();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    int iM7740m = c5259c4.m7683Y().m7740m(null, C5153I.f17588g0);
                    c5259c4.m7683Y();
                    long jLongValue = jCurrentTimeMillis - C5153I.f17581e.m7600a(null).longValue();
                    while (i10 < iM7740m && c5259c4.m7676R(jLongValue, null)) {
                        i10++;
                    }
                } else {
                    c5259c4.m7683Y();
                    long jIntValue = C5153I.f17602l.m7600a(null).intValue();
                    while (i10 < jIntValue && c5259c4.m7676R(0L, str)) {
                        i10++;
                    }
                }
                if (c5259c4.m7683Y().m7745r(null, C5153I.f17633y0)) {
                    c5259c4.mo7590k().mo7517g();
                    c5259c4.m7668J();
                }
                if (c5259c4.m7683Y().m7745r(null, C5153I.f17548P0)) {
                    C17057S1.b bVarM21279e = C17057S1.b.m21279e(c5307k4.f18190i0);
                    C5253b4 c5253b4 = c5259c4.f18005k;
                    c5253b4.mo7517g();
                    if (!c5253b4.f18376a.f17823g.m7745r(null, C5153I.f17546O0) || bVarM21279e != C17057S1.b.CLIENT_UPLOAD_ELIGIBLE || C5253b4.m7645o(str) || (c17252t1M7453z = c5253b4.m7606l().m7453z(str)) == null || !c17252t1M7453z.m21708N() || c17252t1M7453z.m21699E().m21753w().isEmpty()) {
                        return;
                    }
                    c5259c4.mo7589j().f18220H.m7867a(str, "[sgtm] Going background, trigger client side upload. appId");
                    c5259c4.mo7586b().getClass();
                    c5259c4.m7663E(System.currentTimeMillis(), str);
                    return;
                }
                return;
            case 1:
                C7212v c7212v = (C7212v) this.f18058c;
                synchronized (c7212v.f24533b) {
                    c7212v.f24534c.mo388b((AbstractC7201k) this.f18057b);
                    break;
                }
                return;
            default:
                C20395g c20395gM26876b = ((C20396h) this.f18057b).m26876b();
                if (c20395gM26876b == null) {
                    throw new IllegalStateException("No pending post available");
                }
                ((C20390b) this.f18058c).m26864c(c20395gM26876b);
                return;
        }
    }

    public RunnableC5274f1(C7212v c7212v, AbstractC7201k abstractC7201k) {
        this.f18056a = 1;
        this.f18057b = abstractC7201k;
        Objects.requireNonNull(c7212v);
        this.f18058c = c7212v;
    }

    public RunnableC5274f1(C20390b c20390b) {
        this.f18056a = 2;
        this.f18058c = c20390b;
        this.f18057b = new C20396h();
    }
}
