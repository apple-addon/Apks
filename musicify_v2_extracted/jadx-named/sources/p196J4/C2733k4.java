package p196J4;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.SparseBooleanArray;
import com.google.android.exoplayer2.C16311C;
import java.util.ArrayList;
import java.util.List;
import p047C3.C0519d0;
import p112F3.C1255m;
import p217K4.AbstractServiceC3214g;
import p434Uf.AbstractC6765E;
import p649g1.C18623c;
import p987z3.AbstractC25712M;
import p987z3.C25738q;
import p987z3.C25744w;
import p987z3.InterfaceC25705F;

/* JADX INFO: renamed from: J4.k4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2733k4 {

    /* JADX INFO: renamed from: a */
    public static final AbstractServiceC3214g.b f8785a = new AbstractServiceC3214g.b("androidx.media3.session.MediaLibraryService", null);

    /* JADX INFO: renamed from: a */
    public static boolean m4485a(C2793u4 c2793u4, C2793u4 c2793u5) {
        InterfaceC25705F.d dVar = c2793u4.f9160a;
        int i10 = dVar.f88389b;
        InterfaceC25705F.d dVar2 = c2793u5.f9160a;
        return i10 == dVar2.f88389b && dVar.f88392e == dVar2.f88392e && dVar.f88395h == dVar2.f88395h && dVar.f88396i == dVar2.f88396i;
    }

    /* JADX INFO: renamed from: b */
    public static int m4486b(long j10, long j11) {
        if (j10 == C16311C.TIME_UNSET || j11 == C16311C.TIME_UNSET) {
            return 0;
        }
        if (j11 == 0) {
            return 100;
        }
        return C0519d0.m996j(C0519d0.m973R(j10, j11), 0, 100);
    }

    /* JADX INFO: renamed from: c */
    public static long m4487c(C2745m4 c2745m4, long j10, long j11, long j12) {
        boolean zEquals = c2745m4.f8901c.equals(C2793u4.f9149l);
        C2793u4 c2793u4 = c2745m4.f8901c;
        boolean z10 = zEquals || j11 < c2793u4.f9162c;
        if (c2745m4.f8922x) {
            if (z10 || j10 == C16311C.TIME_UNSET) {
                if (j12 == C16311C.TIME_UNSET) {
                    j12 = SystemClock.elapsedRealtime() - c2793u4.f9162c;
                }
                long j13 = c2793u4.f9160a.f88393f + ((long) (j12 * c2745m4.f8905g.f88372a));
                long j14 = c2793u4.f9163d;
                return j14 != C16311C.TIME_UNSET ? Math.min(j13, j14) : j13;
            }
        } else if (z10 || j10 == C16311C.TIME_UNSET) {
            return c2793u4.f9160a.f88393f;
        }
        return j10;
    }

    /* JADX INFO: renamed from: d */
    public static InterfaceC25705F.a m4488d(InterfaceC25705F.a aVar, InterfaceC25705F.a aVar2) {
        if (aVar == null || aVar2 == null) {
            return InterfaceC25705F.a.f88375b;
        }
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        int i10 = 0;
        while (true) {
            C25738q c25738q = aVar.f88377a;
            if (i10 >= c25738q.f88763a.size()) {
                C1255m.m2211y(!false);
                return new InterfaceC25705F.a(new C25738q(sparseBooleanArray));
            }
            if (aVar2.m32077a(c25738q.m32149b(i10))) {
                int iM32149b = c25738q.m32149b(i10);
                C1255m.m2211y(!false);
                sparseBooleanArray.append(iM32149b, true);
            }
            i10++;
        }
    }

    /* JADX INFO: renamed from: e */
    public static C2745m4 m4489e(C2745m4 c2745m4, C2745m4 c2745m5, C2745m4.a aVar, InterfaceC25705F.a aVar2, boolean z10, C2805w4 c2805w4) {
        C2745m4 c2745m4M4501b;
        boolean z11 = true;
        if (aVar.f8928a && aVar2.m32077a(17)) {
            boolean zM32091p = c2745m4.f8908j.m32091p();
            AbstractC25712M abstractC25712M = c2745m4.f8908j;
            C18623c.m24752g("Invalid PlayerInfo update, old index: " + c2745m4.f8901c.f9160a.f88389b + " (count=" + abstractC25712M.mo3618o() + "), new index = " + c2745m5.f8901c.f9160a.f88389b + ", sent from " + c2805w4.f9207a.mo4662v() + ", interface version=" + c2805w4.f9207a.mo4665y(), zM32091p || c2745m5.f8901c.f9160a.f88389b < abstractC25712M.mo3618o());
            c2745m4M4501b = c2745m5.m4511l(abstractC25712M);
        } else {
            c2745m4M4501b = c2745m5;
        }
        if (aVar.f8929b && aVar2.m32077a(30)) {
            c2745m4M4501b = c2745m4M4501b.m4501b(c2745m4.f8897F);
        }
        if (!z10 || c2745m5.f8912n != 0.0f) {
            return c2745m4M4501b;
        }
        float f10 = c2745m4.f8913o;
        AbstractC25712M abstractC25712M2 = c2745m4M4501b.f8908j;
        boolean zM32091p2 = abstractC25712M2.m32091p();
        C2793u4 c2793u4 = c2745m4M4501b.f8901c;
        if (!zM32091p2 && c2793u4.f9160a.f88389b >= abstractC25712M2.mo3618o()) {
            z11 = false;
        }
        C1255m.m2211y(z11);
        return new C2745m4(c2745m4M4501b.f8899a, c2745m4M4501b.f8900b, c2793u4, c2745m4M4501b.f8902d, c2745m4M4501b.f8903e, c2745m4M4501b.f8904f, c2745m4M4501b.f8905g, c2745m4M4501b.f8906h, c2745m4M4501b.f8907i, c2745m4M4501b.f8910l, abstractC25712M2, c2745m4M4501b.f8909k, c2745m4M4501b.f8911m, c2745m4M4501b.f8912n, f10, c2745m4M4501b.f8915q, c2745m4M4501b.f8914p, c2745m4M4501b.f8916r, c2745m4M4501b.f8917s, c2745m4M4501b.f8918t, c2745m4M4501b.f8919u, c2745m4M4501b.f8920v, c2745m4M4501b.f8921w, c2745m4M4501b.f8924z, c2745m4M4501b.f8892A, c2745m4M4501b.f8922x, c2745m4M4501b.f8923y, c2745m4M4501b.f8893B, c2745m4M4501b.f8894C, c2745m4M4501b.f8895D, c2745m4M4501b.f8896E, c2745m4M4501b.f8897F, c2745m4M4501b.f8898G);
    }

    /* JADX INFO: renamed from: f */
    public static void m4490f(InterfaceC25705F interfaceC25705F, C2767q2.f fVar) {
        int i10 = fVar.f9071b;
        AbstractC6765E<C25744w> abstractC6765E = fVar.f9070a;
        if (i10 == -1) {
            if (interfaceC25705F.mo4110h(20)) {
                interfaceC25705F.mo4115j0(abstractC6765E);
                return;
            } else {
                if (abstractC6765E.isEmpty()) {
                    return;
                }
                interfaceC25705F.mo4088S(abstractC6765E.get(0));
                return;
            }
        }
        boolean zMo4110h = interfaceC25705F.mo4110h(20);
        long j10 = fVar.f9072c;
        if (zMo4110h) {
            interfaceC25705F.mo4089T(abstractC6765E, fVar.f9071b, j10);
        } else {
            if (abstractC6765E.isEmpty()) {
                return;
            }
            interfaceC25705F.mo4092W(abstractC6765E.get(0), j10);
        }
    }

    /* JADX INFO: renamed from: g */
    public static ArrayList m4491g(List list) {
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
