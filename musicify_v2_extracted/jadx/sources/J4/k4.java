package J4;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.SparseBooleanArray;
import java.util.ArrayList;
import java.util.List;
import p509z3.C7054q;
import p509z3.C7059w;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class k4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final K4.g.b f8686a = new K4.g.b("androidx.media3.session.MediaLibraryService", null);

    public static boolean a(u4 u4Var, u4 u4Var2) {
        z3.F.d dVar = u4Var.f9050a;
        int i10 = dVar.f86470b;
        z3.F.d dVar2 = u4Var2.f9050a;
        return i10 == dVar2.f86470b && dVar.f86473e == dVar2.f86473e && dVar.f86476h == dVar2.f86476h && dVar.f86477i == dVar2.f86477i;
    }

    public static int b(long j10, long j11) {
        if (j10 == com.google.android.exoplayer2.C.TIME_UNSET || j11 == com.google.android.exoplayer2.C.TIME_UNSET) {
            return 0;
        }
        if (j11 == 0) {
            return 100;
        }
        return C3.d0.j(C3.d0.R(j10, j11), 0, 100);
    }

    public static long c(m4 m4Var, long j10, long j11, long j12) {
        boolean zEquals = m4Var.f8799c.equals(u4.l);
        u4 u4Var = m4Var.f8799c;
        boolean z10 = zEquals || j11 < u4Var.f9052c;
        if (m4Var.f8818x) {
            if (z10 || j10 == com.google.android.exoplayer2.C.TIME_UNSET) {
                if (j12 == com.google.android.exoplayer2.C.TIME_UNSET) {
                    j12 = SystemClock.elapsedRealtime() - u4Var.f9052c;
                }
                long j13 = u4Var.f9050a.f86474f + ((long) (j12 * m4Var.f8803g.f86454a));
                long j14 = u4Var.f9053d;
                return j14 != com.google.android.exoplayer2.C.TIME_UNSET ? Math.min(j13, j14) : j13;
            }
        } else if (z10 || j10 == com.google.android.exoplayer2.C.TIME_UNSET) {
            return u4Var.f9050a.f86474f;
        }
        return j10;
    }

    public static z3.F.a d(z3.F.a aVar, z3.F.a aVar2) {
        if (aVar == null || aVar2 == null) {
            return z3.F.a.f86457b;
        }
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        int i10 = 0;
        while (true) {
            C7054q c7054q = aVar.f86459a;
            if (i10 >= c7054q.f86832a.size()) {
                F3.m.y(!false);
                return new z3.F.a(new C7054q(sparseBooleanArray));
            }
            if (aVar2.a(c7054q.b(i10))) {
                int iB = c7054q.b(i10);
                F3.m.y(!false);
                sparseBooleanArray.append(iB, true);
            }
            i10++;
        }
    }

    public static m4 e(m4 m4Var, m4 m4Var2, m4.a aVar, z3.F.a aVar2, boolean z10, w4 w4Var) {
        m4 m4VarB;
        boolean z11 = true;
        if (aVar.f8824a && aVar2.a(17)) {
            boolean zP = m4Var.f8806j.p();
            p509z3.M m10 = m4Var.f8806j;
            p133g1.c.g("Invalid PlayerInfo update, old index: " + m4Var.f8799c.f9050a.f86470b + " (count=" + m10.o() + "), new index = " + m4Var2.f8799c.f9050a.f86470b + ", sent from " + w4Var.f9097a.v() + ", interface version=" + w4Var.f9097a.y(), zP || m4Var2.f8799c.f9050a.f86470b < m10.o());
            m4VarB = m4Var2.l(m10);
        } else {
            m4VarB = m4Var2;
        }
        if (aVar.f8825b && aVar2.a(30)) {
            m4VarB = m4VarB.b(m4Var.f8795F);
        }
        if (!z10 || m4Var2.f8809n != 0.0f) {
            return m4VarB;
        }
        float f10 = m4Var.f8810o;
        p509z3.M m11 = m4VarB.f8806j;
        boolean zP2 = m11.p();
        u4 u4Var = m4VarB.f8799c;
        if (!zP2 && u4Var.f9050a.f86470b >= m11.o()) {
            z11 = false;
        }
        F3.m.y(z11);
        return new m4(m4VarB.f8797a, m4VarB.f8798b, u4Var, m4VarB.f8800d, m4VarB.f8801e, m4VarB.f8802f, m4VarB.f8803g, m4VarB.f8804h, m4VarB.f8805i, m4VarB.l, m11, m4VarB.f8807k, m4VarB.f8808m, m4VarB.f8809n, f10, m4VarB.f8812q, m4VarB.f8811p, m4VarB.f8813r, m4VarB.f8814s, m4VarB.f8815t, m4VarB.f8816u, m4VarB.f8817v, m4VarB.w, m4VarB.f8820z, m4VarB.f8790A, m4VarB.f8818x, m4VarB.f8819y, m4VarB.f8791B, m4VarB.f8792C, m4VarB.f8793D, m4VarB.f8794E, m4VarB.f8795F, m4VarB.f8796G);
    }

    public static void f(p509z3.F f10, C1452q2.f fVar) {
        int i10 = fVar.f8963b;
        Uf.E<C7059w> e10 = fVar.f8962a;
        if (i10 == -1) {
            if (f10.h(20)) {
                f10.j0(e10);
                return;
            } else {
                if (e10.isEmpty()) {
                    return;
                }
                f10.S(e10.get(0));
                return;
            }
        }
        boolean zH = f10.h(20);
        long j10 = fVar.f8964c;
        if (zH) {
            f10.T(e10, fVar.f8963b, j10);
        } else {
            if (e10.isEmpty()) {
                return;
            }
            f10.W(e10.get(0), j10);
        }
    }

    public static ArrayList g(List list) {
        ArrayList arrayList = new ArrayList();
        Parcel parcelObtain = Parcel.obtain();
        for (int i10 = 0; i10 < list.size(); i10++) {
            try {
                Parcelable parcelable = (Parcelable) list.get(i10);
                parcelObtain.writeParcelable(parcelable, 0);
                if (parcelObtain.dataSize() >= 262144) {
                    break;
                }
                arrayList.add(parcelable);
            } catch (Throwable th2) {
                parcelObtain.recycle();
                throw th2;
            }
        }
        parcelObtain.recycle();
        return arrayList;
    }
}
