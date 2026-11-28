package p042bi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class u implements Fj.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36255a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Iterable f36256b;

    public u() {
            r1 = this;
            r0 = 1
            r1.f36255a = r0
            r1.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.f36256b = r0
            return
    }

    public u(java.lang.Iterable r2) {
            r1 = this;
            r0 = 0
            r1.f36255a = r0
            r1.<init>()
            r1.f36256b = r2
            return
    }

    public void c(java.lang.String r2, java.lang.Object r3) {
            r1 = this;
            java.lang.Iterable r1 = r1.f36256b
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            p1.h1 r0 = new p1.h1
            r0.<init>(r3, r2)
            r1.add(r0)
            return
    }

    @Override // Fj.i
    public final java.util.Iterator iterator() {
            r1 = this;
            int r0 = r1.f36255a
            switch(r0) {
                case 0: goto Le;
                default: goto L5;
            }
        L5:
            java.lang.Iterable r1 = r1.f36256b
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            java.util.Iterator r1 = r1.iterator()
            return r1
        Le:
            java.lang.Iterable r1 = r1.f36256b
            java.util.Iterator r1 = r1.iterator()
            return r1
    }
}
