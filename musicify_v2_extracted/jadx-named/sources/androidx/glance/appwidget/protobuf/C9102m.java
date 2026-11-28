package androidx.glance.appwidget.protobuf;

import java.io.IOException;

/* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9102m implements InterfaceC9117t0 {

    /* JADX INFO: renamed from: a */
    public final AbstractC9100l f31810a;

    public C9102m(AbstractC9100l abstractC9100l) {
        C9123z.m12764a(abstractC9100l, "output");
        this.f31810a = abstractC9100l;
        abstractC9100l.f31802a = this;
    }

    /* JADX INFO: renamed from: a */
    public final void m12652a(int i10, AbstractC9094i abstractC9094i) throws IOException {
        this.f31810a.mo12630n(i10, abstractC9094i);
    }

    /* JADX INFO: renamed from: b */
    public final void m12653b(int i10, Object obj, InterfaceC9091g0 interfaceC9091g0) throws IOException {
        AbstractC9100l abstractC9100l = this.f31810a;
        abstractC9100l.mo12641y(i10, 3);
        interfaceC9091g0.mo12447f((InterfaceC9070S) obj, abstractC9100l.f31802a);
        abstractC9100l.mo12641y(i10, 4);
    }

    /* JADX INFO: renamed from: c */
    public final void m12654c(int i10, Object obj) throws IOException {
        boolean z10 = obj instanceof AbstractC9094i;
        AbstractC9100l abstractC9100l = this.f31810a;
        if (z10) {
            abstractC9100l.mo12639w(i10, (AbstractC9094i) obj);
        } else {
            abstractC9100l.mo12638v(i10, (InterfaceC9070S) obj);
        }
    }
}
