package p740l0;

import kotlin.Unit;
import p032Ba.C0304a0;
import p089E1.C0952L;
import p089E1.C0982q;
import p558b0.C9715r1;
import p786o1.C21004i;
import p803oi.InterfaceC21233l;
import p808p1.C21471o0;
import p808p1.InterfaceC21475p1;

/* JADX INFO: renamed from: l0.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C20047a implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C0952L f64751a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C20053c f64752b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C0982q f64753c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C9715r1 f64754d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C0304a0 f64755e;

    public /* synthetic */ C20047a(C0952L c0952l, C20053c c20053c, C0982q c0982q, C9715r1 c9715r1, C0304a0 c0304a0) {
        this.f64751a = c0952l;
        this.f64752b = c20053c;
        this.f64753c = c0982q;
        this.f64754d = c9715r1;
        this.f64755e = c0304a0;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        C20001C0 c20001c0 = (C20001C0) obj;
        C20108w0 c20108w0 = this.f64752b.f64610a;
        c20001c0.f64637h = this.f64751a;
        c20001c0.f64638i = this.f64753c;
        c20001c0.f64632c = this.f64754d;
        c20001c0.f64633d = this.f64755e;
        c20001c0.f64634e = c20108w0 != null ? c20108w0.f65009M : null;
        c20001c0.f64635f = c20108w0 != null ? c20108w0.f65010Q : null;
        c20001c0.f64636g = c20108w0 != null ? (InterfaceC21475p1) C21004i.m27763a(c20108w0, C21471o0.f69662s) : null;
        return Unit.f64582a;
    }
}
