package androidx.datastore.preferences.protobuf;

import java.io.IOException;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8938l implements InterfaceC8953s0 {

    /* JADX INFO: renamed from: a */
    public final AbstractC8936k f31181a;

    public C8938l(AbstractC8936k abstractC8936k) {
        C8959y.m12082a(abstractC8936k, "output");
        this.f31181a = abstractC8936k;
        abstractC8936k.f31173a = this;
    }

    /* JADX INFO: renamed from: a */
    public final void m11976a(int i10, AbstractC8930h abstractC8930h) throws IOException {
        this.f31181a.mo11955o(i10, abstractC8930h);
    }

    /* JADX INFO: renamed from: b */
    public final void m11977b(int i10, Object obj, InterfaceC8927f0 interfaceC8927f0) throws IOException {
        AbstractC8936k abstractC8936k = this.f31181a;
        abstractC8936k.mo11946C(i10, 3);
        interfaceC8927f0.mo11784h((InterfaceC8907Q) obj, abstractC8936k.f31173a);
        abstractC8936k.mo11946C(i10, 4);
    }

    /* JADX INFO: renamed from: c */
    public final void m11978c(int i10, Object obj) throws IOException {
        boolean z10 = obj instanceof AbstractC8930h;
        AbstractC8936k abstractC8936k = this.f31181a;
        if (z10) {
            abstractC8936k.mo11966z(i10, (AbstractC8930h) obj);
        } else {
            abstractC8936k.mo11965y(i10, (InterfaceC8907Q) obj);
        }
    }
}
