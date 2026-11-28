package androidx.paging;

/* JADX INFO: renamed from: androidx.paging.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2930c extends androidx.paging.T.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.paging.C2928a<java.lang.Object> f32703d;

    public C2930c(androidx.paging.C2928a<java.lang.Object> r1) {
            r0 = this;
            r0.f32703d = r1
            r0.<init>()
            return
    }

    @Override // androidx.paging.T.e
    public final void a(T4.D r2, androidx.paging.AbstractC2950x r3) {
            r1 = this;
            java.lang.String r0 = "type"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "state"
            kotlin.jvm.internal.l.g(r3, r0)
            androidx.paging.a<java.lang.Object> r1 = r1.f32703d
            java.util.concurrent.CopyOnWriteArrayList r1 = r1.f32682i
            java.util.Iterator r1 = r1.iterator()
        L12:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L22
            java.lang.Object r0 = r1.next()
            oi.p r0 = (p308oi.p) r0
            r0.invoke(r2, r3)
            goto L12
        L22:
            return
    }
}
