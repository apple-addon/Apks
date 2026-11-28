package p984z0;

import ai.C8531h;

/* JADX INFO: renamed from: z0.P0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25545P0<T> {

    /* JADX INFO: renamed from: a */
    public final AbstractC25543O0 f87815a;

    /* JADX INFO: renamed from: b */
    public final boolean f87816b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC25624t1<T> f87817c;

    /* JADX INFO: renamed from: d */
    public final boolean f87818d;

    /* JADX INFO: renamed from: e */
    public final T f87819e;

    /* JADX INFO: renamed from: f */
    public boolean f87820f = true;

    /* JADX WARN: Multi-variable type inference failed */
    public C25545P0(AbstractC25543O0 abstractC25543O0, Object obj, boolean z10, InterfaceC25624t1 interfaceC25624t1, boolean z11) {
        this.f87815a = abstractC25543O0;
        this.f87816b = z10;
        this.f87817c = interfaceC25624t1;
        this.f87818d = z11;
        this.f87819e = obj;
    }

    /* JADX INFO: renamed from: a */
    public final T m31704a() {
        if (this.f87816b) {
            return null;
        }
        T t9 = this.f87819e;
        if (t9 != null) {
            return t9;
        }
        C25628v.m31961b("Unexpected form of a provided value");
        throw new C8531h();
    }
}
