package p970y7;

import kotlin.Unit;
import p073D7.C0802h;
import p073D7.InterfaceC0815u;
import p389Sb.C6191z5;
import p389Sb.InterfaceC5835B5;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: y7.C */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C25292C implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C0802h f86779a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC0815u f86780b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC25295F f86781c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C6191z5 f86782d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ boolean f86783e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ InterfaceC5835B5 f86784f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ InterfaceC21233l<InterfaceC25297H, Unit> f86785g;

    /* JADX WARN: Multi-variable type inference failed */
    public C25292C(C0802h c0802h, InterfaceC0815u interfaceC0815u, InterfaceC25295F interfaceC25295F, C6191z5 c6191z5, boolean z10, InterfaceC5835B5 interfaceC5835B5, InterfaceC21233l<? super InterfaceC25297H, Unit> interfaceC21233l) {
        this.f86779a = c0802h;
        this.f86780b = interfaceC0815u;
        this.f86781c = interfaceC25295F;
        this.f86782d = c6191z5;
        this.f86783e = z10;
        this.f86784f = interfaceC5835B5;
        this.f86785g = interfaceC21233l;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            boolean zMo8314a = this.f86784f.mo8314a();
            C25294E.m31367d(null, this.f86779a, this.f86780b, this.f86781c, this.f86782d, this.f86783e, zMo8314a, this.f86785g, interfaceC25604n2, 0);
        }
        return Unit.f64582a;
    }
}
