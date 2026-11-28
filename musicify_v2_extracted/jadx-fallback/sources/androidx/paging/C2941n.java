package androidx.paging;

/* JADX INFO: renamed from: androidx.paging.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2941n extends kotlin.jvm.internal.n implements p308oi.p<androidx.paging.C2940m.a, androidx.paging.C2940m.a, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ T4.D f32823a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ androidx.paging.o0 f32824b;

    public C2941n(T4.D r1, androidx.paging.o0 r2) {
            r0 = this;
            r0.f32823a = r1
            r0.f32824b = r2
            r1 = 2
            r0.<init>(r1)
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(androidx.paging.C2940m.a r3, androidx.paging.C2940m.a r4) {
            r2 = this;
            androidx.paging.m$a r3 = (androidx.paging.C2940m.a) r3
            androidx.paging.m$a r4 = (androidx.paging.C2940m.a) r4
            java.lang.String r0 = "prependHint"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "appendHint"
            kotlin.jvm.internal.l.g(r4, r0)
            T4.D r0 = T4.D.PREPEND
            T4.D r1 = r2.f32823a
            androidx.paging.o0 r2 = r2.f32824b
            if (r1 != r0) goto L20
            r3.f32814a = r2
            if (r2 == 0) goto L29
            Qj.o0 r3 = r3.f32815b
            r3.a(r2)
            goto L29
        L20:
            r4.f32814a = r2
            if (r2 == 0) goto L29
            Qj.o0 r3 = r4.f32815b
            r3.a(r2)
        L29:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
