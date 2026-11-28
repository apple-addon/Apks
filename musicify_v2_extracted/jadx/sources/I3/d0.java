package I3;

import C3.C1005x;
import R3.C1854d;
import R3.InterfaceC1870u;
import R3.InterfaceC1871v;
import android.util.Pair;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f7019a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f7020b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final R3.J[] f7021c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f7022d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f7023e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f7024f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public e0 f7025g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f7026h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean[] f7027i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final androidx.media3.exoplayer.k[] f7028j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final U3.v f7029k;
    public final androidx.media3.exoplayer.h l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public d0 f7030m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public R3.T f7031n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public U3.w f7032o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f7033p;

    public d0(androidx.media3.exoplayer.k[] kVarArr, long j10, U3.v vVar, V3.b bVar, androidx.media3.exoplayer.h hVar, e0 e0Var, U3.w wVar) {
        this.f7028j = kVarArr;
        this.f7033p = j10;
        this.f7029k = vVar;
        this.l = hVar;
        InterfaceC1871v.b bVar2 = e0Var.f7045a;
        this.f7020b = bVar2.f16825a;
        this.f7025g = e0Var;
        this.f7031n = R3.T.f16694d;
        this.f7032o = wVar;
        this.f7021c = new R3.J[kVarArr.length];
        this.f7027i = new boolean[kVarArr.length];
        hVar.getClass();
        int i10 = AbstractC1278a.f7012g;
        Pair pair = (Pair) bVar2.f16825a;
        Object obj = pair.first;
        InterfaceC1871v.b bVarA = bVar2.a(pair.second);
        androidx.media3.exoplayer.h.c cVar = (androidx.media3.exoplayer.h.c) hVar.f32011d.get(obj);
        cVar.getClass();
        hVar.f32014g.add(cVar);
        androidx.media3.exoplayer.h.b bVar3 = hVar.f32013f.get(cVar);
        if (bVar3 != null) {
            bVar3.f32021a.a(bVar3.f32022b);
        }
        cVar.f32026c.add(bVarA);
        InterfaceC1870u interfaceC1870uH = cVar.f32024a.h(bVarA, bVar, e0Var.f7046b);
        hVar.f32010c.put(interfaceC1870uH, cVar);
        hVar.c();
        long j11 = e0Var.f7049e;
        this.f7019a = j11 != com.google.android.exoplayer2.C.TIME_UNSET ? new C1854d(interfaceC1870uH, !e0Var.f7051g, 0L, j11) : interfaceC1870uH;
    }

    /* JADX WARN: Type inference failed for: r9v0, types: [R3.u, java.lang.Object] */
    public final long a(U3.w wVar, long j10, boolean z10, boolean[] zArr) {
        androidx.media3.exoplayer.k[] kVarArr;
        R3.J[] jArr;
        int i10 = 0;
        while (true) {
            boolean z11 = true;
            if (i10 >= wVar.f22051a) {
                break;
            }
            if (z10 || !wVar.a(this.f7032o, i10)) {
                z11 = false;
            }
            this.f7027i[i10] = z11;
            i10++;
        }
        int i11 = 0;
        while (true) {
            kVarArr = this.f7028j;
            int length = kVarArr.length;
            jArr = this.f7021c;
            if (i11 >= length) {
                break;
            }
            if (((androidx.media3.exoplayer.a) kVarArr[i11]).f31649b == -2) {
                jArr[i11] = null;
            }
            i11++;
        }
        b();
        this.f7032o = wVar;
        c();
        long jG = this.f7019a.g(wVar.f22053c, this.f7027i, this.f7021c, zArr, j10);
        for (int i12 = 0; i12 < kVarArr.length; i12++) {
            if (((androidx.media3.exoplayer.a) kVarArr[i12]).f31649b == -2 && this.f7032o.b(i12)) {
                jArr[i12] = new G.b();
            }
        }
        this.f7024f = false;
        for (int i13 = 0; i13 < jArr.length; i13++) {
            if (jArr[i13] != null) {
                F3.m.y(wVar.b(i13));
                if (((androidx.media3.exoplayer.a) kVarArr[i13]).f31649b != -2) {
                    this.f7024f = true;
                }
            } else {
                F3.m.y(wVar.f22053c[i13] == null);
            }
        }
        return jG;
    }

    public final void b() {
        if (this.f7030m != null) {
            return;
        }
        int i10 = 0;
        while (true) {
            U3.w wVar = this.f7032o;
            if (i10 >= wVar.f22051a) {
                return;
            }
            boolean zB = wVar.b(i10);
            U3.q qVar = this.f7032o.f22053c[i10];
            if (zB && qVar != null) {
                qVar.disable();
            }
            i10++;
        }
    }

    public final void c() {
        if (this.f7030m != null) {
            return;
        }
        int i10 = 0;
        while (true) {
            U3.w wVar = this.f7032o;
            if (i10 >= wVar.f22051a) {
                return;
            }
            boolean zB = wVar.b(i10);
            U3.q qVar = this.f7032o.f22053c[i10];
            if (zB && qVar != null) {
                qVar.enable();
            }
            i10++;
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [R3.K, java.lang.Object] */
    public final long d() {
        if (!this.f7023e) {
            return this.f7025g.f7046b;
        }
        long bufferedPositionUs = this.f7024f ? this.f7019a.getBufferedPositionUs() : Long.MIN_VALUE;
        return bufferedPositionUs == Long.MIN_VALUE ? this.f7025g.f7050f : bufferedPositionUs;
    }

    public final long e() {
        return this.f7025g.f7046b + this.f7033p;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [R3.u, java.lang.Object] */
    public final void f(float f10, p509z3.M m10, boolean z10) throws C1290k {
        this.f7023e = true;
        this.f7031n = this.f7019a.getTrackGroups();
        U3.w wVarJ = j(f10, m10, z10);
        e0 e0Var = this.f7025g;
        long j10 = e0Var.f7050f;
        long jMax = e0Var.f7046b;
        if (j10 != com.google.android.exoplayer2.C.TIME_UNSET && jMax >= j10) {
            jMax = Math.max(0L, j10 - 1);
        }
        long jA = a(wVarJ, jMax, false, new boolean[this.f7028j.length]);
        long j11 = this.f7033p;
        e0 e0Var2 = this.f7025g;
        this.f7033p = (e0Var2.f7046b - jA) + j11;
        this.f7025g = e0Var2.b(jA, e0Var2.f7047c);
    }

    /* JADX WARN: Type inference failed for: r4v3, types: [R3.K, java.lang.Object] */
    public final boolean g() {
        if (this.f7023e) {
            return !this.f7024f || this.f7019a.getBufferedPositionUs() == Long.MIN_VALUE;
        }
        return false;
    }

    public final boolean h() {
        if (this.f7023e) {
            return g() || d() - this.f7025g.f7046b >= com.google.android.exoplayer2.C.TIME_UNSET;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [R3.u, java.lang.Object] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void i() {
        b();
        ?? r10 = this.f7019a;
        try {
            boolean z10 = r10 instanceof C1854d;
            androidx.media3.exoplayer.h hVar = this.l;
            if (z10) {
                hVar.f(((C1854d) r10).f16711a);
            } else {
                hVar.f(r10);
            }
        } catch (RuntimeException e10) {
            C1005x.e("Period release failed.", e10);
        }
    }

    public final U3.w j(float f10, p509z3.M m10, boolean z10) throws C1290k {
        U3.q[] qVarArr;
        R3.T t9 = this.f7031n;
        e0 e0Var = this.f7025g;
        U3.v vVar = this.f7029k;
        androidx.media3.exoplayer.k[] kVarArr = this.f7028j;
        U3.w wVarE = vVar.e(kVarArr, t9, e0Var.f7045a, m10);
        int i10 = 0;
        while (true) {
            int i11 = wVarE.f22051a;
            qVarArr = wVarE.f22053c;
            if (i10 >= i11) {
                break;
            }
            boolean z11 = true;
            if (wVarE.b(i10)) {
                if (qVarArr[i10] == null && ((androidx.media3.exoplayer.a) kVarArr[i10]).f31649b != -2) {
                    z11 = false;
                }
                F3.m.y(z11);
            } else {
                F3.m.y(qVarArr[i10] == null);
            }
            i10++;
        }
        for (U3.q qVar : qVarArr) {
            if (qVar != null) {
                qVar.onPlaybackSpeed(f10);
                qVar.e(z10);
            }
        }
        return wVarE;
    }

    public final void k() {
        Object obj = this.f7019a;
        if (obj instanceof C1854d) {
            long j10 = this.f7025g.f7049e;
            if (j10 == com.google.android.exoplayer2.C.TIME_UNSET) {
                j10 = Long.MIN_VALUE;
            }
            C1854d c1854d = (C1854d) obj;
            c1854d.f16716f = 0L;
            c1854d.f16717g = j10;
        }
    }
}
