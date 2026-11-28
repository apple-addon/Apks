package p559b1;

import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import p048C4.C0558f;
import p150H.C1787a;
import p295O1.EnumC4300n;
import p419U0.C6546f;
import p438V0.C7018z;
import p478X0.C7564a;
import p478X0.InterfaceC7568e;
import p518Z0.AbstractC8041c;
import p803oi.InterfaceC21222a;
import p984z0.C25512C0;
import p984z0.C25629v0;

/* JADX INFO: renamed from: b1.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9753n extends AbstractC8041c {

    /* JADX INFO: renamed from: f */
    public final C25512C0 f35503f;

    /* JADX INFO: renamed from: g */
    public final C25512C0 f35504g;

    /* JADX INFO: renamed from: h */
    public final C9749j f35505h;

    /* JADX INFO: renamed from: j */
    public final C25512C0 f35506j;

    /* JADX INFO: renamed from: k */
    public float f35507k;

    /* JADX INFO: renamed from: l */
    public C7018z f35508l;

    /* JADX INFO: renamed from: b1.n$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC19983n implements InterfaceC21222a<Unit> {
        public a() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final Unit invoke() {
            Unit unit = Unit.f64582a;
            C9753n.this.f35506j.setValue(unit);
            return unit;
        }
    }

    public C9753n() {
        this(new C9742c());
    }

    @Override // p518Z0.AbstractC8041c
    /* JADX INFO: renamed from: a */
    public final boolean mo1179a(float f10) {
        this.f35507k = f10;
        return true;
    }

    @Override // p518Z0.AbstractC8041c
    /* JADX INFO: renamed from: b */
    public final boolean mo1180b(C7018z c7018z) {
        this.f35508l = c7018z;
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p518Z0.AbstractC8041c
    /* JADX INFO: renamed from: h */
    public final long mo1185h() {
        return ((C6546f) this.f35503f.getValue()).f22033a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p518Z0.AbstractC8041c
    /* JADX INFO: renamed from: i */
    public final void mo1186i(InterfaceC7568e interfaceC7568e) {
        C7018z c7018z = this.f35508l;
        C9749j c9749j = this.f35505h;
        if (c7018z == null) {
            c7018z = (C7018z) c9749j.f35481g.getValue();
        }
        if (((Boolean) this.f35504g.getValue()).booleanValue() && interfaceC7568e.getLayoutDirection() == EnumC4300n.Rtl) {
            long jMo10052t = interfaceC7568e.mo10052t();
            C7564a.b bVarMo10004E1 = interfaceC7568e.mo10004E1();
            long jM10022d = bVarMo10004E1.m10022d();
            bVarMo10004E1.m10019a().save();
            try {
                bVarMo10004E1.f25717a.mo10028b(-1.0f, 1.0f, jMo10052t);
                c9749j.m14064e(interfaceC7568e, this.f35507k, c7018z);
                C1787a.m3023i(bVarMo10004E1, jM10022d);
            } catch (Throwable th2) {
                C1787a.m3023i(bVarMo10004E1, jM10022d);
                throw th2;
            }
        } else {
            c9749j.m14064e(interfaceC7568e, this.f35507k, c7018z);
        }
        this.f35506j.getValue();
        Unit unit = Unit.f64582a;
    }

    public C9753n(C9742c c9742c) {
        this.f35503f = C0558f.m1093h(new C6546f(0L));
        this.f35504g = C0558f.m1093h(Boolean.FALSE);
        C9749j c9749j = new C9749j(c9742c);
        c9749j.f35480f = new a();
        this.f35505h = c9749j;
        this.f35506j = new C25512C0(Unit.f64582a, C25629v0.f88111a);
        this.f35507k = 1.0f;
    }
}
