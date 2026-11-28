package Re;

import com.google.android.gms.internal.measurement.C4693t1;
import java.util.Objects;
import p283ne.C5538m;

/* JADX INFO: renamed from: Re.f1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC1913f1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17825a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f17826b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f17827c;

    public RunnableC1913f1(V0 v9, k4 k4Var) {
        this.f17825a = 0;
        this.f17826b = k4Var;
        this.f17827c = v9;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        C4693t1 c4693t1Z;
        switch (this.f17825a) {
            case 0:
                V0 v9 = (V0) this.f17827c;
                v9.f17654f.i0();
                c4 c4Var = v9.f17654f;
                F9.k.f(c4Var);
                k4 k4Var = (k4) this.f17826b;
                C5538m.h(k4Var);
                String str = k4Var.f17942a;
                C5538m.e(str);
                int i10 = 0;
                if (c4Var.Y().r(null, I.f17408x0)) {
                    c4Var.b().getClass();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    int iM = c4Var.Y().m(null, I.f17367g0);
                    c4Var.Y();
                    long jLongValue = jCurrentTimeMillis - I.f17360e.a(null).longValue();
                    while (i10 < iM && c4Var.R(jLongValue, null)) {
                        i10++;
                    }
                } else {
                    c4Var.Y();
                    long jIntValue = I.l.a(null).intValue();
                    while (i10 < jIntValue && c4Var.R(0L, str)) {
                        i10++;
                    }
                }
                if (c4Var.Y().r(null, I.f17410y0)) {
                    c4Var.k().g();
                    c4Var.J();
                }
                if (c4Var.Y().r(null, I.f17327P0)) {
                    com.google.android.gms.internal.measurement.S1.b bVarE = com.google.android.gms.internal.measurement.S1.b.e(k4Var.f17958i0);
                    b4 b4Var = c4Var.f17775k;
                    b4Var.g();
                    if (!b4Var.f18141a.f17595g.r(null, I.f17325O0) || bVarE != com.google.android.gms.internal.measurement.S1.b.CLIENT_UPLOAD_ELIGIBLE || b4.o(str) || (c4693t1Z = b4Var.l().z(str)) == null || !c4693t1Z.N() || c4693t1Z.E().w().isEmpty()) {
                        return;
                    }
                    c4Var.j().f17987H.a(str, "[sgtm] Going background, trigger client side upload. appId");
                    c4Var.b().getClass();
                    c4Var.E(System.currentTimeMillis(), str);
                    return;
                }
                return;
            case 1:
                Ve.v vVar = (Ve.v) this.f17827c;
                synchronized (vVar.f24214b) {
                    vVar.f24215c.b((Ve.k) this.f17826b);
                    break;
                }
                return;
            default:
                p248lh.g gVarB = ((p248lh.h) this.f17826b).b();
                if (gVarB == null) {
                    throw new IllegalStateException("No pending post available");
                }
                ((p248lh.b) this.f17827c).c(gVarB);
                return;
        }
    }

    public RunnableC1913f1(Ve.v vVar, Ve.k kVar) {
        this.f17825a = 1;
        this.f17826b = kVar;
        Objects.requireNonNull(vVar);
        this.f17827c = vVar;
    }

    public RunnableC1913f1(p248lh.b bVar) {
        this.f17825a = 2;
        this.f17827c = bVar;
        this.f17826b = new p248lh.h();
    }
}
