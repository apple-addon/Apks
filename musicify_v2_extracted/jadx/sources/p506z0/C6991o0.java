package p506z0;

import B0.a;
import Ba.f0;
import F.H;
import F.K;
import F.P;
import F.W;
import com.google.android.exoplayer2.util.Log;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p042bi.s;

/* JADX INFO: renamed from: z0.o0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6991o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l1 f86086a;

    public C6991o0(l1 l1Var) {
        this.f86086a = l1Var;
    }

    public static final void a(o1 o1Var, int i10) {
        while (o1Var.f86107v >= 0 && o1Var.f86106u <= i10) {
            o1Var.O();
            o1Var.j();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final K b(InterfaceC6959c interfaceC6959c, P p8) {
        l1 l1Var;
        int i10;
        int i11 = 1;
        int i12 = 1;
        int i13 = 1;
        int i14 = 1;
        int i15 = 1;
        int i16 = 1;
        int i17 = 1;
        int i18 = 1;
        boolean z10 = true;
        Object[] objArr = p8.f3526a;
        int i19 = p8.f3527b;
        Object[] objArr2 = 0;
        int i20 = 0;
        int i21 = 0;
        int i22 = 0;
        int i23 = 0;
        boolean z11 = false;
        int i24 = 0;
        while (true) {
            l1Var = this.f86086a;
            if (i24 >= i19) {
                break;
            }
            if (!l1Var.q(((C6993p0) objArr[i24]).f86115e)) {
                H h3 = new H((Object) null);
                Object[] objArr3 = p8.f3526a;
                int i25 = p8.f3527b;
                for (int i26 = i20; i26 < i25; i26 += i13) {
                    Object obj = objArr3[i26];
                    if (l1Var.q(((C6993p0) obj).f86115e)) {
                        h3.g(obj);
                    }
                }
                p8 = h3;
                break;
            }
            i24 += i12;
        }
        f0 f0Var = new f0(this, 8);
        if (p8.f3527b > i11) {
            Comparable comparable = (Comparable) f0Var.invoke(p8.b(i22));
            int i27 = p8.f3527b;
            int i28 = i17;
            while (i28 < i27) {
                Comparable comparable2 = (Comparable) f0Var.invoke(p8.b(i28));
                if (comparable.compareTo(comparable2) > 0) {
                    H h10 = new H(p8.f3527b);
                    Object[] objArr4 = p8.f3526a;
                    int i29 = p8.f3527b;
                    for (int i30 = i21; i30 < i29; i30 += i15) {
                        h10.g(objArr4[i30]);
                    }
                    H.b bVar = h10.f3483c;
                    if (bVar == null) {
                        bVar = new H.b(h10);
                        h10.f3483c = bVar;
                    }
                    if (bVar.f3486a.f3527b > i16) {
                        s.P(bVar, new a(f0Var, objArr2 == true ? 1 : 0));
                    }
                    p8 = h10;
                    break;
                }
                i28 += i14;
                comparable = comparable2;
            }
        }
        if (p8.d()) {
            K k10 = W.f3553b;
            l.e(k10, "null cannot be cast to non-null type androidx.collection.ScatterMap<K of androidx.collection.ScatterMapKt.emptyScatterMap, V of androidx.collection.ScatterMapKt.emptyScatterMap>");
            return k10;
        }
        K kB = W.b();
        o1 o1VarG = l1Var.g();
        try {
            Object[] objArr5 = p8.f3526a;
            int i31 = p8.f3527b;
            for (int i32 = i23; i32 < i31; i32 += i18) {
                C6993p0 c6993p0 = (C6993p0) objArr5[i32];
                int iC = o1VarG.c(c6993p0.f86115e);
                int iG = o1VarG.G(iC, o1VarG.f86088b);
                a(o1VarG, iG);
                a(o1VarG, iG);
                while (true) {
                    i10 = o1VarG.f86105t;
                    if (i10 == iG || i10 == o1VarG.f86106u) {
                        break;
                        break;
                    }
                    if (iG < o1VarG.u(i10) + i10) {
                        o1VarG.R();
                    } else {
                        o1VarG.N();
                    }
                }
                if (i10 != iG) {
                    C7003v.a("Unexpected slot table structure");
                }
                o1VarG.R();
                o1VarG.a(iC - o1VarG.f86105t);
                kB.m(c6993p0, C7003v.c(c6993p0.f86113c, c6993p0, o1VarG, interfaceC6959c));
            }
            a(o1VarG, Log.LOG_LEVEL_OFF);
            Unit unit = Unit.f62964a;
            return kB;
        } finally {
            o1VarG.e(z11);
        }
    }
}
