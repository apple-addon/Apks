package androidx.paging;

/* JADX INFO: renamed from: androidx.paging.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2948v implements androidx.paging.AbstractC2935h.c, kotlin.jvm.internal.InterfaceC5264h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.paging.C2947u<java.lang.Object, java.lang.Object> f32869a;

    public C2948v(androidx.paging.C2947u<java.lang.Object, java.lang.Object> r1) {
            r0 = this;
            r0.<init>()
            r0.f32869a = r1
            return
    }

    @Override // androidx.paging.AbstractC2935h.c
    public final void a() {
            r0 = this;
            androidx.paging.u<java.lang.Object, java.lang.Object> r0 = r0.f32869a
            r0.c()
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r3 instanceof androidx.paging.AbstractC2935h.c
            r1 = 0
            if (r0 == 0) goto L18
            boolean r0 = r3 instanceof kotlin.jvm.internal.InterfaceC5264h
            if (r0 == 0) goto L18
            ai.f r2 = r2.getFunctionDelegate()
            kotlin.jvm.internal.h r3 = (kotlin.jvm.internal.InterfaceC5264h) r3
            ai.f r3 = r3.getFunctionDelegate()
            boolean r2 = r2.equals(r3)
            return r2
        L18:
            return r1
    }

    @Override // kotlin.jvm.internal.InterfaceC5264h
    public final p020ai.InterfaceC2826f<?> getFunctionDelegate() {
            r7 = this;
            kotlin.jvm.internal.k r0 = new kotlin.jvm.internal.k
            java.lang.String r5 = "invalidate()V"
            r6 = 0
            r1 = 0
            androidx.paging.u<java.lang.Object, java.lang.Object> r2 = r7.f32869a
            java.lang.Class<androidx.paging.u> r3 = androidx.paging.C2947u.class
            java.lang.String r4 = "invalidate"
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return r0
    }

    public final int hashCode() {
            r0 = this;
            ai.f r0 = r0.getFunctionDelegate()
            int r0 = r0.hashCode()
            return r0
    }
}
