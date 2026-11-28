package p505Y7;

import java.util.LinkedHashSet;

/* JADX INFO: renamed from: Y7.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C7943b implements InterfaceC7942a {

    /* JADX INFO: renamed from: a */
    public final LinkedHashSet f27153a = new LinkedHashSet();

    @Override // p505Y7.InterfaceC7942a
    /* JADX INFO: renamed from: a */
    public final void mo10401a(InterfaceC7947f interfaceC7947f) {
        this.f27153a.remove(interfaceC7947f);
    }

    @Override // p505Y7.InterfaceC7942a
    /* JADX INFO: renamed from: b */
    public final void mo10402b(InterfaceC7947f interfaceC7947f) {
        this.f27153a.add(interfaceC7947f);
    }

    @Override // p505Y7.InterfaceC7942a
    /* JADX INFO: renamed from: c */
    public final void mo10403c() {
        for (InterfaceC7947f interfaceC7947f : this.f27153a) {
            if (interfaceC7947f.mo7364c()) {
                interfaceC7947f.mo7362a();
            }
        }
    }

    @Override // p505Y7.InterfaceC7942a
    public final void clear() {
        this.f27153a.clear();
    }

    @Override // p505Y7.InterfaceC7942a
    /* JADX INFO: renamed from: d */
    public final void mo10404d() {
        for (InterfaceC7947f interfaceC7947f : this.f27153a) {
            if (!interfaceC7947f.mo7364c()) {
                interfaceC7947f.mo7363b();
            }
        }
    }
}
