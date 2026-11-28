package p152H1;

import p984z0.InterfaceC25516D1;

/* JADX INFO: renamed from: H1.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1879o {

    /* JADX INFO: renamed from: a */
    public final InterfaceC25516D1<Object> f6054a;

    /* JADX INFO: renamed from: b */
    public final C1879o f6055b;

    /* JADX INFO: renamed from: c */
    public final Object f6056c;

    public C1879o(InterfaceC25516D1<? extends Object> interfaceC25516D1, C1879o c1879o) {
        this.f6054a = interfaceC25516D1;
        this.f6055b = c1879o;
        this.f6056c = interfaceC25516D1.getValue();
    }

    /* JADX INFO: renamed from: a */
    public final boolean m3128a() {
        if (this.f6054a.getValue() != this.f6056c) {
            return true;
        }
        C1879o c1879o = this.f6055b;
        return c1879o != null && c1879o.m3128a();
    }
}
