package p838qj;

import bi.C10083v;
import bi.C10085x;
import java.util.List;
import p515Yi.C8008m;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: qj.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C22870z implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final C22834E f76210a;

    /* JADX INFO: renamed from: b */
    public final boolean f76211b;

    /* JADX INFO: renamed from: c */
    public final C8008m f76212c;

    public C22870z(C22834E c22834e, boolean z10, C8008m c8008m) {
        this.f76210a = c22834e;
        this.f76211b = z10;
        this.f76212c = c8008m;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        List listM14426M0;
        C22834E c22834e = this.f76210a;
        AbstractC22837H abstractC22837HM29136a = c22834e.m29136a(c22834e.f76100a.f76178c);
        if (abstractC22837HM29136a != null) {
            boolean z10 = this.f76211b;
            C8008m c8008m = this.f76212c;
            C22858n c22858n = c22834e.f76100a;
            listM14426M0 = z10 ? C10083v.m14426M0(c22858n.f76176a.f76159e.mo9919c(abstractC22837HM29136a, c8008m)) : C10083v.m14426M0(c22858n.f76176a.f76159e.mo9918b(abstractC22837HM29136a, c8008m));
        } else {
            listM14426M0 = null;
        }
        return listM14426M0 == null ? C10085x.f36819a : listM14426M0;
    }
}
