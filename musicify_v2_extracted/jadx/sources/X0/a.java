package X0;

import O1.n;
import V0.AbstractC2555v;
import V0.C2543i;
import V0.C2544j;
import V0.C2558y;
import V0.C2559z;
import V0.InterfaceC2557x;
import V0.O;
import V0.W;
import V0.X;
import V0.i0;
import V0.j0;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0267a f25366a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f25367b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public C2543i f25368c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public C2543i f25369d;

    /* JADX INFO: renamed from: X0.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0267a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public O1.c f25370a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public n f25371b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public InterfaceC2557x f25372c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f25373d;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0267a)) {
                return false;
            }
            C0267a c0267a = (C0267a) obj;
            return l.c(this.f25370a, c0267a.f25370a) && this.f25371b == c0267a.f25371b && l.c(this.f25372c, c0267a.f25372c) && U0.f.a(this.f25373d, c0267a.f25373d);
        }

        public final int hashCode() {
            return Long.hashCode(this.f25373d) + ((this.f25372c.hashCode() + ((this.f25371b.hashCode() + (this.f25370a.hashCode() * 31)) * 31)) * 31);
        }

        public final String toString() {
            return "DrawParams(density=" + this.f25370a + ", layoutDirection=" + this.f25371b + ", canvas=" + this.f25372c + ", size=" + ((Object) U0.f.g(this.f25373d)) + ')';
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final X0.b f25374a = new X0.b(this);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Y0.e f25375b;

        public b() {
        }

        public final InterfaceC2557x a() {
            return a.this.f25366a.f25372c;
        }

        public final O1.c b() {
            return a.this.f25366a.f25370a;
        }

        public final n c() {
            return a.this.f25366a.f25371b;
        }

        public final long d() {
            return a.this.f25366a.f25373d;
        }

        public final void e(InterfaceC2557x interfaceC2557x) {
            a.this.f25366a.f25372c = interfaceC2557x;
        }

        public final void f(O1.c cVar) {
            a.this.f25366a.f25370a = cVar;
        }

        public final void g(n nVar) {
            a.this.f25366a.f25371b = nVar;
        }

        public final void h(long j10) {
            a.this.f25366a.f25373d = j10;
        }
    }

    public a() {
        O1.d dVar = d.f25378a;
        n nVar = n.Ltr;
        h hVar = h.f25381a;
        C0267a c0267a = new C0267a();
        c0267a.f25370a = dVar;
        c0267a.f25371b = nVar;
        c0267a.f25372c = hVar;
        c0267a.f25373d = 0L;
        this.f25366a = c0267a;
        this.f25367b = new b();
    }

    public static W b(a aVar, long j10, f fVar, float f10, C2559z c2559z, int i10) {
        W wF = aVar.f(fVar);
        if (f10 != 1.0f) {
            j10 = C2558y.b(j10, C2558y.d(j10) * f10);
        }
        C2543i c2543i = (C2543i) wF;
        if (!C2558y.c(c2543i.a(), j10)) {
            c2543i.c(j10);
        }
        if (c2543i.f23275c != null) {
            c2543i.f(null);
        }
        if (!l.c(c2543i.f23276d, c2559z)) {
            c2543i.l(c2559z);
        }
        if (c2543i.f23274b != i10) {
            c2543i.e(i10);
        }
        if (c2543i.f23273a.isFilterBitmap()) {
            return wF;
        }
        c2543i.b(1);
        return wF;
    }

    @Override // X0.e
    public final void D(AbstractC2555v abstractC2555v, long j10, long j11, long j12, float f10, f fVar, C2559z c2559z, int i10) {
        int i11 = (int) (j10 >> 32);
        int i12 = (int) (j10 & 4294967295L);
        this.f25366a.f25372c.k(Float.intBitsToFloat(i11), Float.intBitsToFloat(i12), Float.intBitsToFloat((int) (j11 >> 32)) + Float.intBitsToFloat(i11), Float.intBitsToFloat((int) (j11 & 4294967295L)) + Float.intBitsToFloat(i12), Float.intBitsToFloat((int) (j12 >> 32)), Float.intBitsToFloat((int) (j12 & 4294967295L)), d(abstractC2555v, fVar, f10, c2559z, i10, 1));
    }

    @Override // X0.e
    public final void D0(AbstractC2555v abstractC2555v, long j10, long j11, f fVar) {
        int i10 = (int) (j10 >> 32);
        int i11 = (int) (j10 & 4294967295L);
        this.f25366a.f25372c.u(Float.intBitsToFloat(i10), Float.intBitsToFloat(i11), Float.intBitsToFloat((int) (j11 >> 32)) + Float.intBitsToFloat(i10), Float.intBitsToFloat((int) (4294967295L & j11)) + Float.intBitsToFloat(i11), d(abstractC2555v, fVar, 1.0f, null, 3, 1));
    }

    @Override // X0.e
    public final void E0(j0 j0Var, long j10, long j11, f fVar) {
        int i10 = (int) (j10 >> 32);
        int i11 = (int) (j10 & 4294967295L);
        this.f25366a.f25372c.d(Float.intBitsToFloat(i10), Float.intBitsToFloat(i11), Float.intBitsToFloat((int) (j11 >> 32)) + Float.intBitsToFloat(i10), Float.intBitsToFloat((int) (j11 & 4294967295L)) + Float.intBitsToFloat(i11), 0.0f, 360.0f, false, d(j0Var, fVar, 1.0f, null, 3, 1));
    }

    @Override // X0.e
    public final b E1() {
        return this.f25367b;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // X0.e
    public final void M(long j10, long j11, long j12, float f10, int i10) {
        InterfaceC2557x interfaceC2557x = this.f25366a.f25372c;
        C2543i c2543iA = this.f25369d;
        if (c2543iA == null) {
            c2543iA = C2544j.a();
            c2543iA.i(1);
            this.f25369d = c2543iA;
        }
        if (!C2558y.c(c2543iA.a(), j10)) {
            c2543iA.c(j10);
        }
        if (c2543iA.f23275c != null) {
            c2543iA.f(null);
        }
        if (!l.c(c2543iA.f23276d, null)) {
            c2543iA.l(null);
        }
        if (c2543iA.f23274b != 3) {
            c2543iA.e(3);
        }
        if (c2543iA.f23273a.getStrokeWidth() != f10) {
            c2543iA.p(f10);
        }
        if (c2543iA.f23273a.getStrokeMiter() != 4.0f) {
            c2543iA.o(4.0f);
        }
        if (c2543iA.j() != i10) {
            c2543iA.m(i10);
        }
        if (c2543iA.k() != 0) {
            c2543iA.n(0);
        }
        if (!c2543iA.f23273a.isFilterBitmap()) {
            c2543iA.b(1);
        }
        interfaceC2557x.l(j11, j12, c2543iA);
    }

    @Override // X0.e
    public final void P0(AbstractC2555v abstractC2555v, long j10, long j11, float f10, f fVar, C2559z c2559z, int i10) {
        int i11 = (int) (j10 >> 32);
        int i12 = (int) (j10 & 4294967295L);
        this.f25366a.f25372c.c(Float.intBitsToFloat(i11), Float.intBitsToFloat(i12), Float.intBitsToFloat((int) (j11 >> 32)) + Float.intBitsToFloat(i11), Float.intBitsToFloat((int) (4294967295L & j11)) + Float.intBitsToFloat(i12), d(abstractC2555v, fVar, f10, c2559z, i10, 1));
    }

    @Override // X0.e
    public final void R(X x10, long j10, float f10, f fVar) {
        this.f25366a.f25372c.o(x10, b(this, j10, fVar, f10, null, 3));
    }

    @Override // X0.e
    public final void V1(O o10, long j10, long j11, long j12, long j13, float f10, f fVar, C2559z c2559z, int i10, int i11) {
        this.f25366a.f25372c.e(o10, j10, j11, j12, j13, d(null, fVar, f10, c2559z, i10, i11));
    }

    @Override // X0.e
    public final void a0(long j10, long j11, long j12, long j13, f fVar, C2559z c2559z) {
        int i10 = (int) (j11 >> 32);
        int i11 = (int) (j11 & 4294967295L);
        this.f25366a.f25372c.k(Float.intBitsToFloat(i10), Float.intBitsToFloat(i11), Float.intBitsToFloat((int) (j12 >> 32)) + Float.intBitsToFloat(i10), Float.intBitsToFloat((int) (j12 & 4294967295L)) + Float.intBitsToFloat(i11), Float.intBitsToFloat((int) (j13 >> 32)), Float.intBitsToFloat((int) (j13 & 4294967295L)), b(this, j10, fVar, 1.0f, c2559z, 3));
    }

    @Override // X0.e
    public final void b0(O o10, long j10, float f10, f fVar, C2559z c2559z, int i10) {
        this.f25366a.f25372c.h(o10, j10, d(null, fVar, f10, c2559z, i10, 1));
    }

    @Override // X0.e
    public final void b2(X x10, AbstractC2555v abstractC2555v, float f10, f fVar, C2559z c2559z, int i10) {
        this.f25366a.f25372c.o(x10, d(abstractC2555v, fVar, f10, c2559z, i10, 1));
    }

    @Override // X0.e
    public final void c2(long j10, float f10, long j11, f fVar, C2559z c2559z, int i10) {
        this.f25366a.f25372c.t(f10, j11, b(this, j10, fVar, 1.0f, c2559z, i10));
    }

    public final W d(AbstractC2555v abstractC2555v, f fVar, float f10, C2559z c2559z, int i10, int i11) {
        W wF = f(fVar);
        if (abstractC2555v != null) {
            abstractC2555v.a(f10, c(), wF);
        } else {
            C2543i c2543i = (C2543i) wF;
            if (c2543i.f23275c != null) {
                c2543i.f(null);
            }
            long jA = c2543i.a();
            long j10 = C2558y.f23304b;
            if (!C2558y.c(jA, j10)) {
                c2543i.c(j10);
            }
            if (c2543i.getAlpha() != f10) {
                c2543i.r(f10);
            }
        }
        C2543i c2543i2 = (C2543i) wF;
        if (!l.c(c2543i2.f23276d, c2559z)) {
            c2543i2.l(c2559z);
        }
        if (c2543i2.f23274b != i10) {
            c2543i2.e(i10);
        }
        if (c2543i2.f23273a.isFilterBitmap() == i11) {
            return wF;
        }
        c2543i2.b(i11);
        return wF;
    }

    @Override // X0.e
    public final void d0(long j10, float f10, float f11, boolean z10, long j11, long j12, float f12, f fVar, C2559z c2559z, int i10) {
        int i11 = (int) (j11 >> 32);
        int i12 = (int) (j11 & 4294967295L);
        this.f25366a.f25372c.d(Float.intBitsToFloat(i11), Float.intBitsToFloat(i12), Float.intBitsToFloat((int) (j12 >> 32)) + Float.intBitsToFloat(i11), Float.intBitsToFloat((int) (j12 & 4294967295L)) + Float.intBitsToFloat(i12), f10, f11, z10, b(this, j10, fVar, f12, c2559z, i10));
    }

    public final W f(f fVar) {
        if (l.c(fVar, i.f25382a)) {
            C2543i c2543i = this.f25368c;
            if (c2543i != null) {
                return c2543i;
            }
            C2543i c2543iA = C2544j.a();
            c2543iA.i(0);
            this.f25368c = c2543iA;
            return c2543iA;
        }
        if (!(fVar instanceof j)) {
            throw new p020ai.n();
        }
        C2543i c2543iA2 = this.f25369d;
        if (c2543iA2 == null) {
            c2543iA2 = C2544j.a();
            c2543iA2.i(1);
            this.f25369d = c2543iA2;
        }
        float strokeWidth = c2543iA2.f23273a.getStrokeWidth();
        j jVar = (j) fVar;
        float f10 = jVar.f25383a;
        if (strokeWidth != f10) {
            c2543iA2.p(f10);
        }
        int iJ = c2543iA2.j();
        int i10 = jVar.f25385c;
        if (iJ != i10) {
            c2543iA2.m(i10);
        }
        float strokeMiter = c2543iA2.f23273a.getStrokeMiter();
        float f11 = jVar.f25384b;
        if (strokeMiter != f11) {
            c2543iA2.o(f11);
        }
        int iK = c2543iA2.k();
        int i11 = jVar.f25386d;
        if (iK != i11) {
            c2543iA2.n(i11);
        }
        return c2543iA2;
    }

    @Override // O1.c
    public final float getDensity() {
        return this.f25366a.f25370a.getDensity();
    }

    @Override // X0.e
    public final n getLayoutDirection() {
        return this.f25366a.f25371b;
    }

    @Override // X0.e
    public final void h0(AbstractC2555v abstractC2555v, float f10, long j10, f fVar, int i10) {
        this.f25366a.f25372c.t(f10, j10, d(abstractC2555v, fVar, 1.0f, null, i10, 1));
    }

    @Override // X0.e
    public final void i0(long j10, long j11, long j12, float f10, f fVar, int i10) {
        int i11 = (int) (j11 >> 32);
        int i12 = (int) (j11 & 4294967295L);
        this.f25366a.f25372c.c(Float.intBitsToFloat(i11), Float.intBitsToFloat(i12), Float.intBitsToFloat((int) (j12 >> 32)) + Float.intBitsToFloat(i11), Float.intBitsToFloat((int) (j12 & 4294967295L)) + Float.intBitsToFloat(i12), b(this, j10, fVar, f10, null, i10));
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // X0.e
    public final void j0(i0 i0Var, long j10, long j11, float f10, float f11) {
        InterfaceC2557x interfaceC2557x = this.f25366a.f25372c;
        C2543i c2543iA = this.f25369d;
        if (c2543iA == null) {
            c2543iA = C2544j.a();
            c2543iA.i(1);
            this.f25369d = c2543iA;
        }
        if (i0Var != null) {
            i0Var.a(f11, c(), c2543iA);
        } else if (c2543iA.getAlpha() != f11) {
            c2543iA.r(f11);
        }
        if (!l.c(c2543iA.f23276d, null)) {
            c2543iA.l(null);
        }
        if (c2543iA.f23274b != 3) {
            c2543iA.e(3);
        }
        if (c2543iA.f23273a.getStrokeWidth() != f10) {
            c2543iA.p(f10);
        }
        if (c2543iA.f23273a.getStrokeMiter() != 4.0f) {
            c2543iA.o(4.0f);
        }
        if (c2543iA.j() != 0) {
            c2543iA.m(0);
        }
        if (c2543iA.k() != 0) {
            c2543iA.n(0);
        }
        if (!c2543iA.f23273a.isFilterBitmap()) {
            c2543iA.b(1);
        }
        interfaceC2557x.l(j10, j11, c2543iA);
    }

    @Override // O1.c
    public final float y1() {
        return this.f25366a.f25370a.y1();
    }
}
