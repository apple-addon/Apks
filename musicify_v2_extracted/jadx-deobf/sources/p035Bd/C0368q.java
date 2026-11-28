package p035Bd;

import p674hd.InterfaceC18946p;
import p798od.AbstractC21183a;
import p798od.C21199q;
import p798od.C21200r;
import p832qd.AbstractC22801f;
import p898ud.AbstractC23501p;
import p898ud.C23484E;
import p898ud.C23490e;
import p898ud.C23493h;
import p898ud.C23496k;

/* JADX INFO: renamed from: Bd.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0368q extends AbstractC23501p {

    /* JADX INFO: renamed from: b */
    public final C23484E f1249b;

    /* JADX INFO: renamed from: c */
    public final C21199q f1250c;

    /* JADX INFO: renamed from: d */
    public final C21200r f1251d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC18946p.b f1252e;

    public C0368q(AbstractC21183a abstractC21183a, C23484E c23484e, C21200r c21200r, C21199q c21199q, InterfaceC18946p.b bVar) {
        this.f1249b = c23484e;
        this.f1251d = c21200r;
        this.f1250c = c21199q == null ? C21199q.f69066j : c21199q;
        this.f1252e = bVar;
    }

    /* JADX INFO: renamed from: z */
    public static C0368q m602z(AbstractC22801f abstractC22801f, C23484E c23484e, C21200r c21200r, C21199q c21199q, InterfaceC18946p.a aVar) {
        InterfaceC18946p.b bVar;
        InterfaceC18946p.a aVar2;
        if (aVar == null || aVar == (aVar2 = InterfaceC18946p.a.USE_DEFAULTS)) {
            bVar = AbstractC23501p.f78564a;
        } else {
            InterfaceC18946p.b bVar2 = InterfaceC18946p.b.f60776e;
            bVar = aVar != aVar2 ? new InterfaceC18946p.b(aVar, null, null, null) : InterfaceC18946p.b.f60776e;
        }
        return new C0368q(abstractC22801f.m29121c(), c23484e, c21200r, c21199q, bVar);
    }

    @Override // p898ud.AbstractC23501p
    /* JADX INFO: renamed from: e */
    public final InterfaceC18946p.b mo603e() {
        return this.f1252e;
    }

    @Override // p898ud.AbstractC23501p
    /* JADX INFO: renamed from: p */
    public final C23496k mo604p() {
        return null;
    }

    @Override // p898ud.AbstractC23501p
    /* JADX INFO: renamed from: q */
    public final C23490e mo605q() {
        return null;
    }

    @Override // p898ud.AbstractC23501p
    /* JADX INFO: renamed from: r */
    public final C23493h mo606r() {
        return null;
    }

    @Override // p898ud.AbstractC23501p
    /* JADX INFO: renamed from: s */
    public final C21199q mo607s() {
        return this.f1250c;
    }

    @Override // p898ud.AbstractC23501p
    /* JADX INFO: renamed from: t */
    public final String mo608t() {
        return this.f1251d.f69077a;
    }

    @Override // p898ud.AbstractC23501p
    /* JADX INFO: renamed from: u */
    public final Class<?> mo609u() {
        C23484E c23484e = this.f1249b;
        return c23484e == null ? Object.class : c23484e.f78477e.f69047b;
    }

    @Override // p898ud.AbstractC23501p
    /* JADX INFO: renamed from: v */
    public final C23493h mo610v() {
        return null;
    }

    @Override // p898ud.AbstractC23501p
    /* JADX INFO: renamed from: x */
    public final boolean mo612x() {
        return false;
    }

    @Override // p898ud.AbstractC23501p
    /* JADX INFO: renamed from: w */
    public final void mo611w() {
    }
}
