package p019Aj;

import p333Pi.C4672e;

/* JADX INFO: renamed from: Aj.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC0159n implements InterfaceC0151f {

    /* JADX INFO: renamed from: a */
    public final String f497a;

    /* JADX INFO: renamed from: Aj.n$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC0159n {

        /* JADX INFO: renamed from: b */
        public static final a f498b = new a("must be a member function");

        @Override // p019Aj.InterfaceC0151f
        /* JADX INFO: renamed from: b */
        public final boolean mo330b(C4672e c4672e) {
            return c4672e.f6411k != null;
        }
    }

    /* JADX INFO: renamed from: Aj.n$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC0159n {

        /* JADX INFO: renamed from: b */
        public static final b f499b = new b("must be a member or an extension function");

        @Override // p019Aj.InterfaceC0151f
        /* JADX INFO: renamed from: b */
        public final boolean mo330b(C4672e c4672e) {
            return (c4672e.f6411k == null && c4672e.f6410j == null) ? false : true;
        }
    }

    public AbstractC0159n(String str) {
        this.f497a = str;
    }

    @Override // p019Aj.InterfaceC0151f
    /* JADX INFO: renamed from: a */
    public final String mo329a(C4672e c4672e) {
        return InterfaceC0151f.a.m336a(this, c4672e);
    }

    @Override // p019Aj.InterfaceC0151f
    public final String getDescription() {
        return this.f497a;
    }
}
