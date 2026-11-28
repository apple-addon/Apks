package p478X0;

import ai.C8537n;
import kotlin.jvm.internal.C19981l;
import p295O1.C4290d;
import p295O1.EnumC4300n;
import p295O1.InterfaceC4289c;
import p419U0.C6546f;
import p438V0.AbstractC7014v;
import p438V0.C6996i;
import p438V0.C6997i0;
import p438V0.C6998j;
import p438V0.C6999j0;
import p438V0.C7017y;
import p438V0.C7018z;
import p438V0.InterfaceC6969O;
import p438V0.InterfaceC6976W;
import p438V0.InterfaceC6977X;
import p438V0.InterfaceC7016x;
import p498Y0.C7880e;

/* JADX INFO: renamed from: X0.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7564a implements InterfaceC7568e {

    /* JADX INFO: renamed from: a */
    public final a f25709a;

    /* JADX INFO: renamed from: b */
    public final b f25710b;

    /* JADX INFO: renamed from: c */
    public C6996i f25711c;

    /* JADX INFO: renamed from: d */
    public C6996i f25712d;

    /* JADX INFO: renamed from: X0.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public InterfaceC4289c f25713a;

        /* JADX INFO: renamed from: b */
        public EnumC4300n f25714b;

        /* JADX INFO: renamed from: c */
        public InterfaceC7016x f25715c;

        /* JADX INFO: renamed from: d */
        public long f25716d;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return C19981l.m26521c(this.f25713a, aVar.f25713a) && this.f25714b == aVar.f25714b && C19981l.m26521c(this.f25715c, aVar.f25715c) && C6546f.m8832a(this.f25716d, aVar.f25716d);
        }

        public final int hashCode() {
            return Long.hashCode(this.f25716d) + ((this.f25715c.hashCode() + ((this.f25714b.hashCode() + (this.f25713a.hashCode() * 31)) * 31)) * 31);
        }

        public final String toString() {
            return "DrawParams(density=" + this.f25713a + ", layoutDirection=" + this.f25714b + ", canvas=" + this.f25715c + ", size=" + ((Object) C6546f.m8838g(this.f25716d)) + ')';
        }
    }

    /* JADX INFO: renamed from: X0.a$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final C7565b f25717a = new C7565b(this);

        /* JADX INFO: renamed from: b */
        public C7880e f25718b;

        public b() {
        }

        /* JADX INFO: renamed from: a */
        public final InterfaceC7016x m10019a() {
            return C7564a.this.f25709a.f25715c;
        }

        /* JADX INFO: renamed from: b */
        public final InterfaceC4289c m10020b() {
            return C7564a.this.f25709a.f25713a;
        }

        /* JADX INFO: renamed from: c */
        public final EnumC4300n m10021c() {
            return C7564a.this.f25709a.f25714b;
        }

        /* JADX INFO: renamed from: d */
        public final long m10022d() {
            return C7564a.this.f25709a.f25716d;
        }

        /* JADX INFO: renamed from: e */
        public final void m10023e(InterfaceC7016x interfaceC7016x) {
            C7564a.this.f25709a.f25715c = interfaceC7016x;
        }

        /* JADX INFO: renamed from: f */
        public final void m10024f(InterfaceC4289c interfaceC4289c) {
            C7564a.this.f25709a.f25713a = interfaceC4289c;
        }

        /* JADX INFO: renamed from: g */
        public final void m10025g(EnumC4300n enumC4300n) {
            C7564a.this.f25709a.f25714b = enumC4300n;
        }

        /* JADX INFO: renamed from: h */
        public final void m10026h(long j10) {
            C7564a.this.f25709a.f25716d = j10;
        }
    }

    public C7564a() {
        C4290d c4290d = C7567d.f25721a;
        EnumC4300n enumC4300n = EnumC4300n.Ltr;
        C7571h c7571h = C7571h.f25724a;
        a aVar = new a();
        aVar.f25713a = c4290d;
        aVar.f25714b = enumC4300n;
        aVar.f25715c = c7571h;
        aVar.f25716d = 0L;
        this.f25709a = aVar;
        this.f25710b = new b();
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC6976W m10000b(C7564a c7564a, long j10, AbstractC7569f abstractC7569f, float f10, C7018z c7018z, int i10) {
        InterfaceC6976W interfaceC6976WM10015f = c7564a.m10015f(abstractC7569f);
        if (f10 != 1.0f) {
            j10 = C7017y.m9469b(j10, C7017y.m9471d(j10) * f10);
        }
        C6996i c6996i = (C6996i) interfaceC6976WM10015f;
        if (!C7017y.m9470c(c6996i.mo9373a(), j10)) {
            c6996i.mo9375c(j10);
        }
        if (c6996i.f23576c != null) {
            c6996i.mo9378f(null);
        }
        if (!C19981l.m26521c(c6996i.f23577d, c7018z)) {
            c6996i.m9436l(c7018z);
        }
        if (c6996i.f23575b != i10) {
            c6996i.mo9377e(i10);
        }
        if (c6996i.f23574a.isFilterBitmap()) {
            return interfaceC6976WM10015f;
        }
        c6996i.mo9374b(1);
        return interfaceC6976WM10015f;
    }

    @Override // p478X0.InterfaceC7568e
    /* JADX INFO: renamed from: D */
    public final void mo10001D(AbstractC7014v abstractC7014v, long j10, long j11, long j12, float f10, AbstractC7569f abstractC7569f, C7018z c7018z, int i10) {
        int i11 = (int) (j10 >> 32);
        int i12 = (int) (j10 & 4294967295L);
        this.f25709a.f25715c.mo9416k(Float.intBitsToFloat(i11), Float.intBitsToFloat(i12), Float.intBitsToFloat((int) (j11 >> 32)) + Float.intBitsToFloat(i11), Float.intBitsToFloat((int) (j11 & 4294967295L)) + Float.intBitsToFloat(i12), Float.intBitsToFloat((int) (j12 >> 32)), Float.intBitsToFloat((int) (j12 & 4294967295L)), m10013d(abstractC7014v, abstractC7569f, f10, c7018z, i10, 1));
    }

    @Override // p478X0.InterfaceC7568e
    /* JADX INFO: renamed from: D0 */
    public final void mo10002D0(AbstractC7014v abstractC7014v, long j10, long j11, AbstractC7569f abstractC7569f) {
        int i10 = (int) (j10 >> 32);
        int i11 = (int) (j10 & 4294967295L);
        this.f25709a.f25715c.mo9424u(Float.intBitsToFloat(i10), Float.intBitsToFloat(i11), Float.intBitsToFloat((int) (j11 >> 32)) + Float.intBitsToFloat(i10), Float.intBitsToFloat((int) (4294967295L & j11)) + Float.intBitsToFloat(i11), m10013d(abstractC7014v, abstractC7569f, 1.0f, null, 3, 1));
    }

    @Override // p478X0.InterfaceC7568e
    /* JADX INFO: renamed from: E0 */
    public final void mo10003E0(C6999j0 c6999j0, long j10, long j11, AbstractC7569f abstractC7569f) {
        int i10 = (int) (j10 >> 32);
        int i11 = (int) (j10 & 4294967295L);
        this.f25709a.f25715c.mo9409d(Float.intBitsToFloat(i10), Float.intBitsToFloat(i11), Float.intBitsToFloat((int) (j11 >> 32)) + Float.intBitsToFloat(i10), Float.intBitsToFloat((int) (j11 & 4294967295L)) + Float.intBitsToFloat(i11), 0.0f, 360.0f, false, m10013d(c6999j0, abstractC7569f, 1.0f, null, 3, 1));
    }

    @Override // p478X0.InterfaceC7568e
    /* JADX INFO: renamed from: E1 */
    public final b mo10004E1() {
        return this.f25710b;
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
    @Override // p478X0.InterfaceC7568e
    /* JADX INFO: renamed from: M */
    public final void mo10005M(long j10, long j11, long j12, float f10, int i10) {
        InterfaceC7016x interfaceC7016x = this.f25709a.f25715c;
        C6996i c6996iM9441a = this.f25712d;
        if (c6996iM9441a == null) {
            c6996iM9441a = C6998j.m9441a();
            c6996iM9441a.mo9381i(1);
            this.f25712d = c6996iM9441a;
        }
        if (!C7017y.m9470c(c6996iM9441a.mo9373a(), j10)) {
            c6996iM9441a.mo9375c(j10);
        }
        if (c6996iM9441a.f23576c != null) {
            c6996iM9441a.mo9378f(null);
        }
        if (!C19981l.m26521c(c6996iM9441a.f23577d, null)) {
            c6996iM9441a.m9436l(null);
        }
        if (c6996iM9441a.f23575b != 3) {
            c6996iM9441a.mo9377e(3);
        }
        if (c6996iM9441a.f23574a.getStrokeWidth() != f10) {
            c6996iM9441a.m9440p(f10);
        }
        if (c6996iM9441a.f23574a.getStrokeMiter() != 4.0f) {
            c6996iM9441a.m9439o(4.0f);
        }
        if (c6996iM9441a.m9434j() != i10) {
            c6996iM9441a.m9437m(i10);
        }
        if (c6996iM9441a.m9435k() != 0) {
            c6996iM9441a.m9438n(0);
        }
        if (!c6996iM9441a.f23574a.isFilterBitmap()) {
            c6996iM9441a.mo9374b(1);
        }
        interfaceC7016x.mo9417l(j11, j12, c6996iM9441a);
    }

    @Override // p478X0.InterfaceC7568e
    /* JADX INFO: renamed from: P0 */
    public final void mo10006P0(AbstractC7014v abstractC7014v, long j10, long j11, float f10, AbstractC7569f abstractC7569f, C7018z c7018z, int i10) {
        int i11 = (int) (j10 >> 32);
        int i12 = (int) (j10 & 4294967295L);
        this.f25709a.f25715c.mo9408c(Float.intBitsToFloat(i11), Float.intBitsToFloat(i12), Float.intBitsToFloat((int) (j11 >> 32)) + Float.intBitsToFloat(i11), Float.intBitsToFloat((int) (4294967295L & j11)) + Float.intBitsToFloat(i12), m10013d(abstractC7014v, abstractC7569f, f10, c7018z, i10, 1));
    }

    @Override // p478X0.InterfaceC7568e
    /* JADX INFO: renamed from: R */
    public final void mo10007R(InterfaceC6977X interfaceC6977X, long j10, float f10, AbstractC7569f abstractC7569f) {
        this.f25709a.f25715c.mo9420o(interfaceC6977X, m10000b(this, j10, abstractC7569f, f10, null, 3));
    }

    @Override // p478X0.InterfaceC7568e
    /* JADX INFO: renamed from: V1 */
    public final void mo10008V1(InterfaceC6969O interfaceC6969O, long j10, long j11, long j12, long j13, float f10, AbstractC7569f abstractC7569f, C7018z c7018z, int i10, int i11) {
        this.f25709a.f25715c.mo9410e(interfaceC6969O, j10, j11, j12, j13, m10013d(null, abstractC7569f, f10, c7018z, i10, i11));
    }

    @Override // p478X0.InterfaceC7568e
    /* JADX INFO: renamed from: a0 */
    public final void mo10009a0(long j10, long j11, long j12, long j13, AbstractC7569f abstractC7569f, C7018z c7018z) {
        int i10 = (int) (j11 >> 32);
        int i11 = (int) (j11 & 4294967295L);
        this.f25709a.f25715c.mo9416k(Float.intBitsToFloat(i10), Float.intBitsToFloat(i11), Float.intBitsToFloat((int) (j12 >> 32)) + Float.intBitsToFloat(i10), Float.intBitsToFloat((int) (j12 & 4294967295L)) + Float.intBitsToFloat(i11), Float.intBitsToFloat((int) (j13 >> 32)), Float.intBitsToFloat((int) (j13 & 4294967295L)), m10000b(this, j10, abstractC7569f, 1.0f, c7018z, 3));
    }

    @Override // p478X0.InterfaceC7568e
    /* JADX INFO: renamed from: b0 */
    public final void mo10010b0(InterfaceC6969O interfaceC6969O, long j10, float f10, AbstractC7569f abstractC7569f, C7018z c7018z, int i10) {
        this.f25709a.f25715c.mo9413h(interfaceC6969O, j10, m10013d(null, abstractC7569f, f10, c7018z, i10, 1));
    }

    @Override // p478X0.InterfaceC7568e
    /* JADX INFO: renamed from: b2 */
    public final void mo10011b2(InterfaceC6977X interfaceC6977X, AbstractC7014v abstractC7014v, float f10, AbstractC7569f abstractC7569f, C7018z c7018z, int i10) {
        this.f25709a.f25715c.mo9420o(interfaceC6977X, m10013d(abstractC7014v, abstractC7569f, f10, c7018z, i10, 1));
    }

    @Override // p478X0.InterfaceC7568e
    /* JADX INFO: renamed from: c2 */
    public final void mo10012c2(long j10, float f10, long j11, AbstractC7569f abstractC7569f, C7018z c7018z, int i10) {
        this.f25709a.f25715c.mo9423t(f10, j11, m10000b(this, j10, abstractC7569f, 1.0f, c7018z, i10));
    }

    /* JADX INFO: renamed from: d */
    public final InterfaceC6976W m10013d(AbstractC7014v abstractC7014v, AbstractC7569f abstractC7569f, float f10, C7018z c7018z, int i10, int i11) {
        InterfaceC6976W interfaceC6976WM10015f = m10015f(abstractC7569f);
        if (abstractC7014v != null) {
            abstractC7014v.mo9429a(f10, mo10050c(), interfaceC6976WM10015f);
        } else {
            C6996i c6996i = (C6996i) interfaceC6976WM10015f;
            if (c6996i.f23576c != null) {
                c6996i.mo9378f(null);
            }
            long jMo9373a = c6996i.mo9373a();
            long j10 = C7017y.f23605b;
            if (!C7017y.m9470c(jMo9373a, j10)) {
                c6996i.mo9375c(j10);
            }
            if (c6996i.getAlpha() != f10) {
                c6996i.mo9382r(f10);
            }
        }
        C6996i c6996i2 = (C6996i) interfaceC6976WM10015f;
        if (!C19981l.m26521c(c6996i2.f23577d, c7018z)) {
            c6996i2.m9436l(c7018z);
        }
        if (c6996i2.f23575b != i10) {
            c6996i2.mo9377e(i10);
        }
        if (c6996i2.f23574a.isFilterBitmap() == i11) {
            return interfaceC6976WM10015f;
        }
        c6996i2.mo9374b(i11);
        return interfaceC6976WM10015f;
    }

    @Override // p478X0.InterfaceC7568e
    /* JADX INFO: renamed from: d0 */
    public final void mo10014d0(long j10, float f10, float f11, boolean z10, long j11, long j12, float f12, AbstractC7569f abstractC7569f, C7018z c7018z, int i10) {
        int i11 = (int) (j11 >> 32);
        int i12 = (int) (j11 & 4294967295L);
        this.f25709a.f25715c.mo9409d(Float.intBitsToFloat(i11), Float.intBitsToFloat(i12), Float.intBitsToFloat((int) (j12 >> 32)) + Float.intBitsToFloat(i11), Float.intBitsToFloat((int) (j12 & 4294967295L)) + Float.intBitsToFloat(i12), f10, f11, z10, m10000b(this, j10, abstractC7569f, f12, c7018z, i10));
    }

    /* JADX INFO: renamed from: f */
    public final InterfaceC6976W m10015f(AbstractC7569f abstractC7569f) {
        if (C19981l.m26521c(abstractC7569f, C7572i.f25725a)) {
            C6996i c6996i = this.f25711c;
            if (c6996i != null) {
                return c6996i;
            }
            C6996i c6996iM9441a = C6998j.m9441a();
            c6996iM9441a.mo9381i(0);
            this.f25711c = c6996iM9441a;
            return c6996iM9441a;
        }
        if (!(abstractC7569f instanceof C7573j)) {
            throw new C8537n();
        }
        C6996i c6996iM9441a2 = this.f25712d;
        if (c6996iM9441a2 == null) {
            c6996iM9441a2 = C6998j.m9441a();
            c6996iM9441a2.mo9381i(1);
            this.f25712d = c6996iM9441a2;
        }
        float strokeWidth = c6996iM9441a2.f23574a.getStrokeWidth();
        C7573j c7573j = (C7573j) abstractC7569f;
        float f10 = c7573j.f25726a;
        if (strokeWidth != f10) {
            c6996iM9441a2.m9440p(f10);
        }
        int iM9434j = c6996iM9441a2.m9434j();
        int i10 = c7573j.f25728c;
        if (iM9434j != i10) {
            c6996iM9441a2.m9437m(i10);
        }
        float strokeMiter = c6996iM9441a2.f23574a.getStrokeMiter();
        float f11 = c7573j.f25727b;
        if (strokeMiter != f11) {
            c6996iM9441a2.m9439o(f11);
        }
        int iM9435k = c6996iM9441a2.m9435k();
        int i11 = c7573j.f25729d;
        if (iM9435k != i11) {
            c6996iM9441a2.m9438n(i11);
        }
        return c6996iM9441a2;
    }

    @Override // p295O1.InterfaceC4289c
    public final float getDensity() {
        return this.f25709a.f25713a.getDensity();
    }

    @Override // p478X0.InterfaceC7568e
    public final EnumC4300n getLayoutDirection() {
        return this.f25709a.f25714b;
    }

    @Override // p478X0.InterfaceC7568e
    /* JADX INFO: renamed from: h0 */
    public final void mo10016h0(AbstractC7014v abstractC7014v, float f10, long j10, AbstractC7569f abstractC7569f, int i10) {
        this.f25709a.f25715c.mo9423t(f10, j10, m10013d(abstractC7014v, abstractC7569f, 1.0f, null, i10, 1));
    }

    @Override // p478X0.InterfaceC7568e
    /* JADX INFO: renamed from: i0 */
    public final void mo10017i0(long j10, long j11, long j12, float f10, AbstractC7569f abstractC7569f, int i10) {
        int i11 = (int) (j11 >> 32);
        int i12 = (int) (j11 & 4294967295L);
        this.f25709a.f25715c.mo9408c(Float.intBitsToFloat(i11), Float.intBitsToFloat(i12), Float.intBitsToFloat((int) (j12 >> 32)) + Float.intBitsToFloat(i11), Float.intBitsToFloat((int) (j12 & 4294967295L)) + Float.intBitsToFloat(i12), m10000b(this, j10, abstractC7569f, f10, null, i10));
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
    @Override // p478X0.InterfaceC7568e
    /* JADX INFO: renamed from: j0 */
    public final void mo10018j0(C6997i0 c6997i0, long j10, long j11, float f10, float f11) {
        InterfaceC7016x interfaceC7016x = this.f25709a.f25715c;
        C6996i c6996iM9441a = this.f25712d;
        if (c6996iM9441a == null) {
            c6996iM9441a = C6998j.m9441a();
            c6996iM9441a.mo9381i(1);
            this.f25712d = c6996iM9441a;
        }
        if (c6997i0 != null) {
            c6997i0.mo9429a(f11, mo10050c(), c6996iM9441a);
        } else if (c6996iM9441a.getAlpha() != f11) {
            c6996iM9441a.mo9382r(f11);
        }
        if (!C19981l.m26521c(c6996iM9441a.f23577d, null)) {
            c6996iM9441a.m9436l(null);
        }
        if (c6996iM9441a.f23575b != 3) {
            c6996iM9441a.mo9377e(3);
        }
        if (c6996iM9441a.f23574a.getStrokeWidth() != f10) {
            c6996iM9441a.m9440p(f10);
        }
        if (c6996iM9441a.f23574a.getStrokeMiter() != 4.0f) {
            c6996iM9441a.m9439o(4.0f);
        }
        if (c6996iM9441a.m9434j() != 0) {
            c6996iM9441a.m9437m(0);
        }
        if (c6996iM9441a.m9435k() != 0) {
            c6996iM9441a.m9438n(0);
        }
        if (!c6996iM9441a.f23574a.isFilterBitmap()) {
            c6996iM9441a.mo9374b(1);
        }
        interfaceC7016x.mo9417l(j10, j11, c6996iM9441a);
    }

    @Override // p295O1.InterfaceC4289c
    /* JADX INFO: renamed from: y1 */
    public final float mo6325y1() {
        return this.f25709a.f25713a.mo6325y1();
    }
}
