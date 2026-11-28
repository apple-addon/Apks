package p518Z0;

import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19981l;
import p234L0.C3408a;
import p295O1.EnumC4300n;
import p419U0.C6544d;
import p438V0.C6996i;
import p438V0.C6998j;
import p438V0.C7018z;
import p438V0.InterfaceC7016x;
import p478X0.InterfaceC7568e;
import p540a1.C8369d;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: Z0.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8041c {

    /* JADX INFO: renamed from: a */
    public C6996i f27891a;

    /* JADX INFO: renamed from: b */
    public boolean f27892b;

    /* JADX INFO: renamed from: c */
    public C7018z f27893c;

    /* JADX INFO: renamed from: d */
    public float f27894d = 1.0f;

    /* JADX INFO: renamed from: e */
    public EnumC4300n f27895e = EnumC4300n.Ltr;

    /* JADX INFO: renamed from: Z0.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC19983n implements InterfaceC21233l<InterfaceC7568e, Unit> {
        public a() {
            super(1);
        }

        @Override // p803oi.InterfaceC21233l
        public final Unit invoke(InterfaceC7568e interfaceC7568e) {
            AbstractC8041c.this.mo1186i(interfaceC7568e);
            return Unit.f64582a;
        }
    }

    public AbstractC8041c() {
        new a();
    }

    /* JADX INFO: renamed from: a */
    public boolean mo1179a(float f10) {
        return false;
    }

    /* JADX INFO: renamed from: b */
    public boolean mo1180b(C7018z c7018z) {
        return false;
    }

    /* JADX INFO: renamed from: c */
    public void mo1181c(EnumC4300n enumC4300n) {
        boolean z10 = this instanceof C8369d;
    }

    /* JADX INFO: renamed from: g */
    public final void m10564g(InterfaceC7568e interfaceC7568e, long j10, float f10, C7018z c7018z) {
        if (this.f27894d != f10) {
            if (!mo1179a(f10)) {
                if (f10 == 1.0f) {
                    C6996i c6996i = this.f27891a;
                    if (c6996i != null) {
                        c6996i.mo9382r(f10);
                    }
                    this.f27892b = false;
                } else {
                    C6996i c6996iM9441a = this.f27891a;
                    if (c6996iM9441a == null) {
                        c6996iM9441a = C6998j.m9441a();
                        this.f27891a = c6996iM9441a;
                    }
                    c6996iM9441a.mo9382r(f10);
                    this.f27892b = true;
                }
            }
            this.f27894d = f10;
        }
        if (!C19981l.m26521c(this.f27893c, c7018z)) {
            if (!mo1180b(c7018z)) {
                if (c7018z == null) {
                    C6996i c6996i2 = this.f27891a;
                    if (c6996i2 != null) {
                        c6996i2.m9436l(null);
                    }
                    this.f27892b = false;
                } else {
                    C6996i c6996iM9441a2 = this.f27891a;
                    if (c6996iM9441a2 == null) {
                        c6996iM9441a2 = C6998j.m9441a();
                        this.f27891a = c6996iM9441a2;
                    }
                    c6996iM9441a2.m9436l(c7018z);
                    this.f27892b = true;
                }
            }
            this.f27893c = c7018z;
        }
        EnumC4300n layoutDirection = interfaceC7568e.getLayoutDirection();
        if (this.f27895e != layoutDirection) {
            mo1181c(layoutDirection);
            this.f27895e = layoutDirection;
        }
        int i10 = (int) (j10 >> 32);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (interfaceC7568e.mo10050c() >> 32)) - Float.intBitsToFloat(i10);
        int i11 = (int) (j10 & 4294967295L);
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (interfaceC7568e.mo10050c() & 4294967295L)) - Float.intBitsToFloat(i11);
        interfaceC7568e.mo10004E1().f25717a.m10033h(0.0f, 0.0f, fIntBitsToFloat, fIntBitsToFloat2);
        if (f10 > 0.0f) {
            try {
                if (Float.intBitsToFloat(i10) > 0.0f && Float.intBitsToFloat(i11) > 0.0f) {
                    if (this.f27892b) {
                        float fIntBitsToFloat3 = Float.intBitsToFloat(i10);
                        C6544d c6544dM5300e = C3408a.m5300e(0L, (((long) Float.floatToRawIntBits(Float.intBitsToFloat(i11))) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat3) << 32));
                        InterfaceC7016x interfaceC7016xM10019a = interfaceC7568e.mo10004E1().m10019a();
                        C6996i c6996iM9441a3 = this.f27891a;
                        if (c6996iM9441a3 == null) {
                            c6996iM9441a3 = C6998j.m9441a();
                            this.f27891a = c6996iM9441a3;
                        }
                        try {
                            interfaceC7016xM10019a.mo9419n(c6544dM5300e, c6996iM9441a3);
                            mo1186i(interfaceC7568e);
                            interfaceC7016xM10019a.mo9412g();
                        } catch (Throwable th2) {
                            interfaceC7016xM10019a.mo9412g();
                            throw th2;
                        }
                    } else {
                        mo1186i(interfaceC7568e);
                    }
                }
            } catch (Throwable th3) {
                interfaceC7568e.mo10004E1().f25717a.m10033h(-0.0f, -0.0f, -fIntBitsToFloat, -fIntBitsToFloat2);
                throw th3;
            }
        }
        interfaceC7568e.mo10004E1().f25717a.m10033h(-0.0f, -0.0f, -fIntBitsToFloat, -fIntBitsToFloat2);
    }

    /* JADX INFO: renamed from: h */
    public abstract long mo1185h();

    /* JADX INFO: renamed from: i */
    public abstract void mo1186i(InterfaceC7568e interfaceC7568e);
}
