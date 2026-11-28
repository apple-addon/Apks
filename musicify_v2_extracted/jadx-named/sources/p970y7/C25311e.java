package p970y7;

import kotlin.Unit;
import p073D7.C0802h;
import p073D7.C0808n;
import p073D7.InterfaceC0814t;
import p073D7.InterfaceC0815u;
import p389Sb.C6191z5;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: y7.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C25311e implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ EnumC25307a f86851a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C0802h f86852b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C0808n f86853c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC0815u f86854d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C6191z5 f86855e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ boolean f86856f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ boolean f86857g;

    /* JADX INFO: renamed from: y7.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f86858a;

        static {
            int[] iArr = new int[EnumC25307a.values().length];
            try {
                iArr[EnumC25307a.Playlist.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f86858a = iArr;
        }
    }

    public C25311e(EnumC25307a enumC25307a, C0802h c0802h, C0808n c0808n, InterfaceC0815u interfaceC0815u, C6191z5 c6191z5, boolean z10, boolean z11) {
        this.f86851a = enumC25307a;
        this.f86852b = c0802h;
        this.f86853c = c0808n;
        this.f86854d = interfaceC0815u;
        this.f86855e = c6191z5;
        this.f86856f = z10;
        this.f86857g = z11;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            int i10 = a.f86858a[this.f86851a.ordinal()];
            C0808n c0808n = this.f86853c;
            if (i10 == 1) {
                interfaceC25604n2.mo31810P(-1535979106);
                boolean z10 = this.f86852b.f2696d instanceof InterfaceC0814t.a;
                C25294E.m31364a(c0808n.f2717e, interfaceC25604n2, 0);
                interfaceC25604n2.mo31804J();
            } else {
                interfaceC25604n2.mo31810P(-1535724937);
                C25314h.m31373a(null, c0808n, this.f86854d, this.f86855e, this.f86856f, this.f86857g, interfaceC25604n2, 0);
                interfaceC25604n2.mo31804J();
            }
        }
        return Unit.f64582a;
    }
}
