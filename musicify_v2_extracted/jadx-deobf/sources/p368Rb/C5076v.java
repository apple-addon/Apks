package p368Rb;

import p282N8.C3932d;
import p803oi.InterfaceC21222a;
import p984z0.InterfaceC25546Q;

/* JADX INFO: renamed from: Rb.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C5076v implements InterfaceC25546Q {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC21222a f17274a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f17275b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC21222a f17276c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C3932d f17277d;

    public C5076v(InterfaceC21222a interfaceC21222a, String str, InterfaceC21222a interfaceC21222a2, C3932d c3932d) {
        this.f17274a = interfaceC21222a;
        this.f17275b = str;
        this.f17276c = interfaceC21222a2;
        this.f17277d = c3932d;
    }

    @Override // p984z0.InterfaceC25546Q
    public final void dispose() {
        String str = this.f17275b;
        C3932d c3932d = this.f17277d;
        try {
            this.f17276c.invoke();
        } finally {
            c3932d.m6039l(str);
        }
    }
}
