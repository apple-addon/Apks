package p958xh;

import p984z0.InterfaceC25546Q;

/* JADX INFO: renamed from: xh.F */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25140F implements InterfaceC25546Q {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C25151Q f85795a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C25141G f85796b;

    public C25140F(C25151Q c25151q, C25141G c25141g) {
        this.f85795a = c25151q;
        this.f85796b = c25141g;
    }

    @Override // p984z0.InterfaceC25546Q
    public final void dispose() {
        this.f85795a.f85828d.remove(this.f85796b);
    }
}
