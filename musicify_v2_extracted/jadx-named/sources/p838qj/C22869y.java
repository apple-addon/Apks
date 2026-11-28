package p838qj;

import bi.C10083v;
import bi.C10085x;
import java.util.List;
import p626ej.AbstractC18320h;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: qj.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C22869y implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final C22834E f76207a;

    /* JADX INFO: renamed from: b */
    public final AbstractC18320h.d f76208b;

    /* JADX INFO: renamed from: c */
    public final EnumC22847c f76209c;

    public C22869y(C22834E c22834e, AbstractC18320h.d dVar, EnumC22847c enumC22847c) {
        this.f76207a = c22834e;
        this.f76208b = dVar;
        this.f76209c = enumC22847c;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        C22834E c22834e = this.f76207a;
        AbstractC22837H abstractC22837HM29136a = c22834e.m29136a(c22834e.f76100a.f76178c);
        List listM14426M0 = abstractC22837HM29136a != null ? C10083v.m14426M0(c22834e.f76100a.f76176a.f76159e.mo9920d(abstractC22837HM29136a, this.f76208b, this.f76209c)) : null;
        return listM14426M0 == null ? C10085x.f36819a : listM14426M0;
    }
}
