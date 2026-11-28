package p559b1;

import android.graphics.Bitmap;
import com.apple.android.music.library3.librarypin.C13017o;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19981l;
import la.C20236f0;
import p048C4.C0558f;
import p150H.C1787a;
import p295O1.C4299m;
import p295O1.EnumC4300n;
import p295O1.InterfaceC4289c;
import p419U0.C6546f;
import p438V0.C6982b;
import p438V0.C6992g;
import p438V0.C7010r;
import p438V0.C7017y;
import p438V0.C7018z;
import p438V0.InterfaceC7016x;
import p478X0.C7564a;
import p478X0.InterfaceC7568e;
import p741l1.C20115a;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p984z0.C25512C0;

/* JADX INFO: renamed from: b1.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9749j extends AbstractC9748i {

    /* JADX INFO: renamed from: b */
    public final C9742c f35476b;

    /* JADX INFO: renamed from: c */
    public String f35477c;

    /* JADX INFO: renamed from: d */
    public boolean f35478d;

    /* JADX INFO: renamed from: e */
    public final C9740a f35479e;

    /* JADX INFO: renamed from: f */
    public AbstractC19983n f35480f;

    /* JADX INFO: renamed from: g */
    public final C25512C0 f35481g;

    /* JADX INFO: renamed from: h */
    public C7010r f35482h;

    /* JADX INFO: renamed from: i */
    public final C25512C0 f35483i;

    /* JADX INFO: renamed from: j */
    public long f35484j;

    /* JADX INFO: renamed from: k */
    public float f35485k;

    /* JADX INFO: renamed from: l */
    public float f35486l;

    /* JADX INFO: renamed from: m */
    public final b f35487m;

    /* JADX INFO: renamed from: b1.j$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC19983n implements InterfaceC21233l<AbstractC9748i, Unit> {
        public a() {
            super(1);
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [kotlin.jvm.internal.n, oi.a] */
        @Override // p803oi.InterfaceC21233l
        public final Unit invoke(AbstractC9748i abstractC9748i) {
            C9749j c9749j = C9749j.this;
            c9749j.f35478d = true;
            c9749j.f35480f.invoke();
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: b1.j$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC19983n implements InterfaceC21233l<InterfaceC7568e, Unit> {
        public b() {
            super(1);
        }

        @Override // p803oi.InterfaceC21233l
        public final Unit invoke(InterfaceC7568e interfaceC7568e) {
            InterfaceC7568e interfaceC7568e2 = interfaceC7568e;
            C9749j c9749j = C9749j.this;
            C9742c c9742c = c9749j.f35476b;
            float f10 = c9749j.f35485k;
            float f11 = c9749j.f35486l;
            C7564a.b bVarMo10004E1 = interfaceC7568e2.mo10004E1();
            long jM10022d = bVarMo10004E1.m10022d();
            bVarMo10004E1.m10019a().save();
            try {
                bVarMo10004E1.f25717a.mo10028b(f10, f11, 0L);
                c9742c.mo14043a(interfaceC7568e2);
                return Unit.f64582a;
            } finally {
                C1787a.m3023i(bVarMo10004E1, jM10022d);
            }
        }
    }

    /* JADX INFO: renamed from: b1.j$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends AbstractC19983n implements InterfaceC21222a<Unit> {

        /* JADX INFO: renamed from: a */
        public static final c f35490a = new c(0);

        @Override // p803oi.InterfaceC21222a
        public final /* bridge */ /* synthetic */ Unit invoke() {
            return Unit.f64582a;
        }
    }

    public C9749j(C9742c c9742c) {
        this.f35476b = c9742c;
        c9742c.f35347i = new a();
        this.f35477c = "";
        this.f35478d = true;
        this.f35479e = new C9740a();
        this.f35480f = c.f35490a;
        this.f35481g = C0558f.m1093h(null);
        this.f35483i = C0558f.m1093h(new C6546f(0L));
        this.f35484j = 9205357640488583168L;
        this.f35485k = 1.0f;
        this.f35486l = 1.0f;
        this.f35487m = new b();
    }

    @Override // p559b1.AbstractC9748i
    /* JADX INFO: renamed from: a */
    public final void mo14043a(InterfaceC7568e interfaceC7568e) {
        m14064e(interfaceC7568e, 1.0f, null);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0044  */
    /* JADX WARN: Code duplicated, block: B:34:0x0065 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x0067  */
    /* JADX WARN: Code duplicated, block: B:38:0x0076  */
    /* JADX WARN: Code duplicated, block: B:40:0x0080  */
    /* JADX WARN: Code duplicated, block: B:51:0x0115  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: e */
    public final void m14064e(InterfaceC7568e interfaceC7568e, float f10, C7018z c7018z) {
        int i10;
        C7010r c7010r;
        C6992g c6992gM16727b;
        char c10;
        C6982b c6982bM26720b;
        long jM9469b;
        C7018z c7018z2;
        int i11;
        int i12;
        C9742c c9742c = this.f35476b;
        boolean z10 = c9742c.f35342d;
        C25512C0 c25512c0 = this.f35481g;
        if (!z10 || c9742c.f35343e == 16) {
            i10 = 0;
        } else {
            C7018z c7018z3 = (C7018z) c25512c0.getValue();
            int i13 = C9751l.f35502a;
            if (!(c7018z3 instanceof C7010r) ? c7018z3 == null : (i12 = ((C7010r) c7018z3).f23596c) == 5 || i12 == 3) {
                i10 = 0;
            } else if (!(c7018z instanceof C7010r) ? c7018z == null : (i11 = ((C7010r) c7018z).f23596c) == 5 || i11 == 3) {
                i10 = 0;
            } else {
                i10 = 1;
            }
        }
        boolean z11 = this.f35478d;
        C9740a c9740a = this.f35479e;
        if (z11 || !C6546f.m8832a(this.f35484j, interfaceC7568e.mo10050c())) {
            if (i10 == 1) {
                jM9469b = c9742c.f35343e;
                int i14 = C9751l.f35502a;
                if (C7017y.m9471d(jM9469b) != 1.0f) {
                    jM9469b = C7017y.m9469b(jM9469b, 1.0f);
                }
                c7010r = new C7010r(jM9469b, 5);
            } else {
                c7010r = null;
            }
            this.f35482h = c7010r;
            float fIntBitsToFloat = Float.intBitsToFloat((int) (interfaceC7568e.mo10050c() >> 32));
            C25512C0 c25512c1 = this.f35483i;
            this.f35485k = fIntBitsToFloat / Float.intBitsToFloat((int) (((C6546f) c25512c1.getValue()).f22033a >> 32));
            this.f35486l = Float.intBitsToFloat((int) (interfaceC7568e.mo10050c() & 4294967295L)) / Float.intBitsToFloat((int) (((C6546f) c25512c1.getValue()).f22033a & 4294967295L));
            long jCeil = (((long) ((int) Math.ceil(Float.intBitsToFloat((int) (interfaceC7568e.mo10050c() >> 32))))) << 32) | (((long) ((int) Math.ceil(Float.intBitsToFloat((int) (interfaceC7568e.mo10050c() & 4294967295L))))) & 4294967295L);
            EnumC4300n layoutDirection = interfaceC7568e.getLayoutDirection();
            c9740a.f35334c = interfaceC7568e;
            c6992gM16727b = c9740a.f35332a;
            C6982b c6982b = c9740a.f35333b;
            if (c6992gM16727b != null || c6982b == null) {
                c10 = ' ';
            } else {
                int i15 = (int) (jCeil >> 32);
                Bitmap bitmap = c6992gM16727b.f23555a;
                c10 = ' ';
                if (i15 <= bitmap.getWidth() && ((int) (jCeil & 4294967295L)) <= bitmap.getHeight() && c9740a.f35336e == i10) {
                    c6982bM26720b = c6982b;
                }
                c9740a.f35335d = jCeil;
                long jM6495c = C4299m.m6495c(jCeil);
                C7564a c7564a = c9740a.f35337f;
                C7564a.a aVar = c7564a.f25709a;
                InterfaceC4289c interfaceC4289c = aVar.f25713a;
                EnumC4300n enumC4300n = aVar.f25714b;
                InterfaceC7016x interfaceC7016x = aVar.f25715c;
                long j10 = aVar.f25716d;
                aVar.f25713a = interfaceC7568e;
                aVar.f25714b = layoutDirection;
                aVar.f25715c = c6982bM26720b;
                aVar.f25716d = jM6495c;
                c6982bM26720b.save();
                InterfaceC7568e.m10047u1(c7564a, C7017y.f23605b, 0L, 0L, 0.0f, 0, 62);
                this.f35487m.invoke(c7564a);
                c6982bM26720b.mo9412g();
                C7564a.a aVar2 = c7564a.f25709a;
                aVar2.f25713a = interfaceC4289c;
                aVar2.f25714b = enumC4300n;
                aVar2.f25715c = interfaceC7016x;
                aVar2.f25716d = j10;
                c6992gM16727b.m9431b();
                this.f35478d = false;
                this.f35484j = interfaceC7568e.mo10050c();
            }
            c6992gM16727b = C13017o.m16727b((int) (jCeil >> c10), (int) (jCeil & 4294967295L), i10);
            c6982bM26720b = C20236f0.m26720b(c6992gM16727b);
            c9740a.f35332a = c6992gM16727b;
            c9740a.f35333b = c6982bM26720b;
            c9740a.f35336e = i10;
            c9740a.f35335d = jCeil;
            long jM6495c2 = C4299m.m6495c(jCeil);
            C7564a c7564a2 = c9740a.f35337f;
            C7564a.a aVar3 = c7564a2.f25709a;
            InterfaceC4289c interfaceC4289c2 = aVar3.f25713a;
            EnumC4300n enumC4300n2 = aVar3.f25714b;
            InterfaceC7016x interfaceC7016x2 = aVar3.f25715c;
            long j11 = aVar3.f25716d;
            aVar3.f25713a = interfaceC7568e;
            aVar3.f25714b = layoutDirection;
            aVar3.f25715c = c6982bM26720b;
            aVar3.f25716d = jM6495c2;
            c6982bM26720b.save();
            InterfaceC7568e.m10047u1(c7564a2, C7017y.f23605b, 0L, 0L, 0.0f, 0, 62);
            this.f35487m.invoke(c7564a2);
            c6982bM26720b.mo9412g();
            C7564a.a aVar4 = c7564a2.f25709a;
            aVar4.f25713a = interfaceC4289c2;
            aVar4.f25714b = enumC4300n2;
            aVar4.f25715c = interfaceC7016x2;
            aVar4.f25716d = j11;
            c6992gM16727b.m9431b();
            this.f35478d = false;
            this.f35484j = interfaceC7568e.mo10050c();
        } else {
            C6992g c6992g = c9740a.f35332a;
            if (i10 != (c6992g != null ? c6992g.m9430a() : 0)) {
                if (i10 == 1) {
                    jM9469b = c9742c.f35343e;
                    int i16 = C9751l.f35502a;
                    if (C7017y.m9471d(jM9469b) != 1.0f) {
                        jM9469b = C7017y.m9469b(jM9469b, 1.0f);
                    }
                    c7010r = new C7010r(jM9469b, 5);
                } else {
                    c7010r = null;
                }
                this.f35482h = c7010r;
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (interfaceC7568e.mo10050c() >> 32));
                C25512C0 c25512c2 = this.f35483i;
                this.f35485k = fIntBitsToFloat2 / Float.intBitsToFloat((int) (((C6546f) c25512c2.getValue()).f22033a >> 32));
                this.f35486l = Float.intBitsToFloat((int) (interfaceC7568e.mo10050c() & 4294967295L)) / Float.intBitsToFloat((int) (((C6546f) c25512c2.getValue()).f22033a & 4294967295L));
                long jCeil2 = (((long) ((int) Math.ceil(Float.intBitsToFloat((int) (interfaceC7568e.mo10050c() >> 32))))) << 32) | (((long) ((int) Math.ceil(Float.intBitsToFloat((int) (interfaceC7568e.mo10050c() & 4294967295L))))) & 4294967295L);
                EnumC4300n layoutDirection2 = interfaceC7568e.getLayoutDirection();
                c9740a.f35334c = interfaceC7568e;
                c6992gM16727b = c9740a.f35332a;
                C6982b c6982b2 = c9740a.f35333b;
                if (c6992gM16727b != null) {
                    c10 = ' ';
                    c6992gM16727b = C13017o.m16727b((int) (jCeil2 >> c10), (int) (jCeil2 & 4294967295L), i10);
                    c6982bM26720b = C20236f0.m26720b(c6992gM16727b);
                    c9740a.f35332a = c6992gM16727b;
                    c9740a.f35333b = c6982bM26720b;
                    c9740a.f35336e = i10;
                } else {
                    c10 = ' ';
                    c6992gM16727b = C13017o.m16727b((int) (jCeil2 >> c10), (int) (jCeil2 & 4294967295L), i10);
                    c6982bM26720b = C20236f0.m26720b(c6992gM16727b);
                    c9740a.f35332a = c6992gM16727b;
                    c9740a.f35333b = c6982bM26720b;
                    c9740a.f35336e = i10;
                }
                c9740a.f35335d = jCeil2;
                long jM6495c3 = C4299m.m6495c(jCeil2);
                C7564a c7564a3 = c9740a.f35337f;
                C7564a.a aVar5 = c7564a3.f25709a;
                InterfaceC4289c interfaceC4289c3 = aVar5.f25713a;
                EnumC4300n enumC4300n3 = aVar5.f25714b;
                InterfaceC7016x interfaceC7016x3 = aVar5.f25715c;
                long j12 = aVar5.f25716d;
                aVar5.f25713a = interfaceC7568e;
                aVar5.f25714b = layoutDirection2;
                aVar5.f25715c = c6982bM26720b;
                aVar5.f25716d = jM6495c3;
                c6982bM26720b.save();
                InterfaceC7568e.m10047u1(c7564a3, C7017y.f23605b, 0L, 0L, 0.0f, 0, 62);
                this.f35487m.invoke(c7564a3);
                c6982bM26720b.mo9412g();
                C7564a.a aVar6 = c7564a3.f25709a;
                aVar6.f25713a = interfaceC4289c3;
                aVar6.f25714b = enumC4300n3;
                aVar6.f25715c = interfaceC7016x3;
                aVar6.f25716d = j12;
                c6992gM16727b.m9431b();
                this.f35478d = false;
                this.f35484j = interfaceC7568e.mo10050c();
            }
        }
        if (c7018z != null) {
            c7018z2 = c7018z;
        } else {
            c7018z2 = ((C7018z) c25512c0.getValue()) != null ? (C7018z) c25512c0.getValue() : this.f35482h;
        }
        C6992g c6992g2 = c9740a.f35332a;
        if (c6992g2 == null) {
            C20115a.m26657b("drawCachedImage must be invoked first before attempting to draw the result into another destination");
        }
        InterfaceC7568e.m10042b1(interfaceC7568e, c6992g2, 0L, c9740a.f35335d, 0L, 0L, f10, null, c7018z2, 0, 0, 858);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Params: \tname: ");
        sb2.append(this.f35477c);
        sb2.append("\n\tviewportWidth: ");
        C25512C0 c25512c0 = this.f35483i;
        sb2.append(Float.intBitsToFloat((int) (((C6546f) c25512c0.getValue()).f22033a >> 32)));
        sb2.append("\n\tviewportHeight: ");
        sb2.append(Float.intBitsToFloat((int) (((C6546f) c25512c0.getValue()).f22033a & 4294967295L)));
        sb2.append("\n");
        String string = sb2.toString();
        C19981l.m26524f(string, "toString(...)");
        return string;
    }
}
