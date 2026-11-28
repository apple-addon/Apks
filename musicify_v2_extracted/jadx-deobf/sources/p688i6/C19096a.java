package p688i6;

import androidx.lifecycle.AbstractC9187u;
import androidx.lifecycle.InterfaceC9131C;
import p292Nj.InterfaceC4124r0;

/* JADX INFO: renamed from: i6.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C19096a implements InterfaceC19108m {

    /* JADX INFO: renamed from: a */
    public final AbstractC9187u f61125a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC4124r0 f61126b;

    public C19096a(AbstractC9187u abstractC9187u, InterfaceC4124r0 interfaceC4124r0) {
        this.f61125a = abstractC9187u;
        this.f61126b = interfaceC4124r0;
    }

    @Override // androidx.lifecycle.InterfaceC9170h
    public final void onDestroy(InterfaceC9131C interfaceC9131C) {
        this.f61126b.mo6132a(null);
    }

    @Override // p688i6.InterfaceC19108m
    public final void start() {
        this.f61125a.mo12769a(this);
    }

    @Override // p688i6.InterfaceC19108m
    /* JADX INFO: renamed from: u */
    public final void mo25304u() {
        this.f61125a.mo12772d(this);
    }
}
