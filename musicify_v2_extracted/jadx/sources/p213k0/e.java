package p213k0;

import B0.c;
import C4.f;
import Gj.w;
import H1.n;
import M0.g;
import Nj.C1727u0;
import Pe.C1820d;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p024b0.C2991b1;
import p024b0.C3000e1;
import p233l0.C5294n;
import p233l0.E0;
import p270n0.d;
import p506z0.A0;
import p506z0.C0;
import p507z1.W;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f61748a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p213k0.a f61749b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C0 f61750c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C0 f61751d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C1820d f61752e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final c<a> f61753f;

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        void a(p213k0.b bVar, p213k0.b bVar2, boolean z10);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f61754a;

        static {
            int[] iArr = new int[p270n0.c.values().length];
            try {
                iArr[p270n0.c.ClearHistory.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[p270n0.c.MergeIfPossible.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[p270n0.c.NeverMerge.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f61754a = iArr;
        }
    }

    public e(String str) {
        int length = str.length();
        long jD = C1727u0.d(length, length);
        this.f61748a = new h(0);
        this.f61749b = new p213k0.a(new p213k0.b(str, C1727u0.h(str.length(), jD), null, null, null, null, 60), null, null, 14);
        this.f61750c = f.h(Boolean.FALSE);
        this.f61751d = f.h(new p213k0.b(str, jD, null, null, null, null, 60));
        this.f61752e = new C1820d(this);
        this.f61753f = new c<>(0, new a[16]);
    }

    /* JADX WARN: Code duplicated, block: B:54:0x0191  */
    public static final void a(e eVar, C2991b1 c2991b1, boolean z10, p270n0.c cVar) {
        boolean z11;
        p213k0.b bVarB = eVar.b();
        if (eVar.f61749b.a().f63333a.f757c == 0 && W.c(bVarB.f61739d, eVar.f61749b.f61732d)) {
            if (l.c(bVarB.f61740e, eVar.f61749b.f61733e)) {
                if (l.c(bVarB.f61741f, eVar.f61749b.f61735g)) {
                    if (l.c(bVarB.f61736a, eVar.f61749b.f61734f)) {
                        return;
                    }
                }
            }
            p213k0.b bVarB2 = eVar.b();
            String string = eVar.f61749b.f61730b.toString();
            p213k0.a aVar = eVar.f61749b;
            long j10 = aVar.f61732d;
            W w = aVar.f61733e;
            eVar.d(bVarB2, new p213k0.b(string, j10, w, aVar.f61735g, f.a(w, aVar.f61734f), null, 32), z10);
            return;
        }
        boolean z12 = eVar.f61749b.a().f63333a.f757c != 0;
        String string2 = eVar.f61749b.f61730b.toString();
        p213k0.a aVar2 = eVar.f61749b;
        long j11 = aVar2.f61732d;
        W w10 = aVar2.f61733e;
        p213k0.b bVar = new p213k0.b(string2, j11, w10, aVar2.f61735g, f.a(w10, aVar2.f61734f), null, 32);
        if (c2991b1 == null) {
            eVar.d(bVarB, bVar, z12 && z10);
            eVar.c(bVarB, bVar, eVar.f61749b.a(), cVar);
            return;
        }
        p213k0.a aVar3 = new p213k0.a(bVar, eVar.f61749b.a(), null, 8);
        c2991b1.getClass();
        if (aVar3.a().f63333a.f757c == 1 && W.e(aVar3.a().c()) == 1 && W.d(aVar3.f61732d)) {
            int iG = W.g(aVar3.a().c());
            if (((A0) c2991b1.f34473b).p() != iG) {
                ((C3000e1) c2991b1.f34472a).invoke();
                c2991b1.b(iG);
            }
        } else {
            c2991b1.b(-1);
        }
        E0 e10 = aVar3.f61730b;
        boolean zV = w.v(e10, bVar);
        boolean zC = W.c(aVar3.f61732d, bVar.f61739d);
        if (zV && zC) {
            eVar.d(bVarB, p213k0.a.g(aVar3, 0L, bVar.f61740e, 13), z10);
        } else {
            p213k0.b bVarG = p213k0.a.g(eVar.f61749b, 0L, null, 15);
            if (zV) {
                z11 = zC;
                if (!z11) {
                    p213k0.a aVar4 = eVar.f61749b;
                    long j12 = aVar3.f61732d;
                    aVar4.f(C1727u0.d((int) (j12 >> 32), (int) (j12 & 4294967295L)));
                }
            } else {
                z11 = zC;
                eVar.f61749b = new p213k0.a(new p213k0.b(e10.toString(), aVar3.f61732d, null, null, null, null, 60), null, null, 14);
            }
            if (zV && z11) {
                if (!l.c(bVarG.f61740e, aVar3.f61733e)) {
                    eVar.f61749b.e(null);
                }
            } else {
                eVar.f61749b.e(null);
            }
            eVar.d(bVarG, p213k0.a.g(eVar.f61749b, 0L, null, 15), true);
        }
        eVar.c(bVarB, eVar.b(), aVar3.a(), cVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final p213k0.b b() {
        return (p213k0.b) this.f61751d.getValue();
    }

    public final void c(p213k0.b bVar, p213k0.b bVar2, C5294n c5294n, p270n0.c cVar) {
        int i10 = b.f61754a[cVar.ordinal()];
        h hVar = this.f61748a;
        if (i10 == 1) {
            hVar.f61757b.setValue(null);
            p270n0.e<d> eVar = hVar.f61756a;
            eVar.f65656b.clear();
            eVar.f65657c.clear();
            return;
        }
        if (i10 == 2) {
            n.g(hVar, bVar, bVar2, c5294n, true);
        } else {
            if (i10 != 3) {
                throw new p020ai.n();
            }
            n.g(hVar, bVar, bVar2, c5294n, false);
        }
    }

    public final void d(p213k0.b bVar, p213k0.b bVar2, boolean z10) {
        this.f61751d.setValue(bVar2);
        this.f61750c.setValue(Boolean.FALSE);
        c<a> cVar = this.f61753f;
        a[] aVarArr = cVar.f755a;
        int i10 = cVar.f757c;
        for (int i11 = 0; i11 < i10; i11++) {
            aVarArr[i11].a(bVar, bVar2, (!z10 || w.v(bVar.f61738c, bVar2) || bVar.f61740e == null) ? false : true);
        }
    }

    public final String toString() {
        g gVarA = g.a.a();
        p308oi.l<Object, Unit> lVarE = gVarA != null ? gVarA.e() : null;
        g gVarB = g.a.b(gVarA);
        try {
            return "TextFieldState(selection=" + ((Object) W.i(b().f61739d)) + ", text=\"" + ((Object) b().f61738c) + "\")";
        } finally {
            g.a.d(gVarA, gVarB, lVarE);
        }
    }
}
