package p838qj;

import bi.C10085x;
import java.util.List;
import p626ej.AbstractC18320h;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: qj.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C22830A implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final C22834E f76085a;

    /* JADX INFO: renamed from: b */
    public final AbstractC18320h.d f76086b;

    /* JADX INFO: renamed from: c */
    public final EnumC22847c f76087c;

    public C22830A(C22834E c22834e, AbstractC18320h.d dVar, EnumC22847c enumC22847c) {
        this.f76085a = c22834e;
        this.f76086b = dVar;
        this.f76087c = enumC22847c;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        C22834E c22834e = this.f76085a;
        AbstractC22837H abstractC22837HM29136a = c22834e.m29136a(c22834e.f76100a.f76178c);
        List listMo9922h = abstractC22837HM29136a != null ? c22834e.f76100a.f76176a.f76159e.mo9922h(abstractC22837HM29136a, this.f76086b, this.f76087c) : null;
        return listMo9922h == null ? C10085x.f36819a : listMo9922h;
    }
}
