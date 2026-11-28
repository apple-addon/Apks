package p507z1;

import D1.f;
import D1.o;
import G1.c;
import G1.d;
import K1.e;
import K1.i;
import K1.k;
import K1.l;
import K1.m;
import O1.n;
import O1.p;
import O1.r;
import Sa.C2131e;
import V0.e0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Y {

    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f86334a;

        static {
            int[] iArr = new int[n.values().length];
            try {
                iArr[n.Ltr.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[n.Rtl.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f86334a = iArr;
        }
    }

    public static final X a(X x10, n nVar) {
        L l = x10.f86331a;
        k kVar = M.f86299d;
        k kVarB = l.f86281a.b(new C2131e(6));
        r[] rVarArr = p.f14408b;
        long j10 = l.f86282b;
        if ((j10 & 1095216660480L) == 0) {
            j10 = M.f86296a;
        }
        long j11 = j10;
        D1.p pVar = l.f86283c;
        if (pVar == null) {
            pVar = D1.p.f2517d;
        }
        D1.p pVar2 = pVar;
        D1.n nVar2 = l.f86284d;
        D1.n nVar3 = new D1.n(nVar2 != null ? nVar2.f2513a : 0);
        o oVar = l.f86285e;
        o oVar2 = new o(oVar != null ? oVar.f2514a : 65535);
        f fVar = l.f86286f;
        if (fVar == null) {
            fVar = f.f2496a;
        }
        f fVar2 = fVar;
        String str = l.f86287g;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        long j12 = l.f86288h;
        if ((j12 & 1095216660480L) == 0) {
            j12 = M.f86297b;
        }
        long j13 = j12;
        K1.a aVar = l.f86289i;
        float f10 = aVar != null ? aVar.f9856a : 0.0f;
        K1.a aVar2 = new K1.a(Float.isNaN(f10) ? 0.0f : f10);
        l lVar = l.f86290j;
        if (lVar == null) {
            lVar = l.f9881c;
        }
        l lVar2 = lVar;
        c cVarA = l.f86291k;
        if (cVarA == null) {
            c cVar = c.f4537c;
            cVarA = d.f4540a.a();
        }
        c cVar2 = cVarA;
        long j14 = l.l;
        if (j14 == 16) {
            j14 = M.f86298c;
        }
        long j15 = j14;
        i iVar = l.f86292m;
        if (iVar == null) {
            iVar = i.f9875b;
        }
        i iVar2 = iVar;
        e0 e0Var = l.f86293n;
        if (e0Var == null) {
            e0Var = e0.f23245d;
        }
        e0 e0Var2 = e0Var;
        X0.f fVar3 = l.f86295p;
        if (fVar3 == null) {
            fVar3 = X0.i.f25382a;
        }
        L l10 = new L(kVarB, j11, pVar2, nVar3, oVar2, fVar2, str2, j13, aVar2, lVar2, cVar2, j15, iVar2, e0Var2, l.f86294o, fVar3);
        int i10 = C7037z.f86430b;
        C7036y c7036y = x10.f86332b;
        int i11 = c7036y.f86420a;
        int i12 = 5;
        int i13 = i11 == 0 ? 5 : i11;
        int i14 = c7036y.f86421b;
        if (i14 == 3) {
            int i15 = a.f86334a[nVar.ordinal()];
            if (i15 == 1) {
                i12 = 4;
            } else if (i15 != 2) {
                throw new p020ai.n();
            }
            i14 = i12;
        } else if (i14 == 0) {
            int i16 = a.f86334a[nVar.ordinal()];
            if (i16 == 1) {
                i14 = 1;
            } else {
                if (i16 != 2) {
                    throw new p020ai.n();
                }
                i14 = 2;
            }
        }
        long j16 = c7036y.f86422c;
        if ((j16 & 1095216660480L) == 0) {
            j16 = C7037z.f86429a;
        }
        long j17 = j16;
        m mVar = c7036y.f86423d;
        if (mVar == null) {
            mVar = m.f9884c;
        }
        m mVar2 = mVar;
        int i17 = c7036y.f86426g;
        if (i17 == 0) {
            i17 = e.f9861b;
        }
        int i18 = i17;
        int i19 = c7036y.f86427h;
        int i20 = i19 == 0 ? 1 : i19;
        K1.n nVar4 = c7036y.f86428i;
        if (nVar4 == null) {
            nVar4 = K1.n.f9887c;
        }
        return new X(l10, new C7036y(i13, i14, j17, mVar2, c7036y.f86424e, c7036y.f86425f, i18, i20, nVar4), x10.f86333c);
    }
}
