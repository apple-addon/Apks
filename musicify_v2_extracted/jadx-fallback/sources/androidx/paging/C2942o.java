package androidx.paging;

/* JADX INFO: renamed from: androidx.paging.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2942o extends kotlin.jvm.internal.n implements p308oi.p<androidx.paging.C2940m.a, androidx.paging.C2940m.a, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.paging.o0 f32830a;

    public C2942o(androidx.paging.o0 r1) {
            r0 = this;
            r0.f32830a = r1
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
            androidx.paging.o0 r0 = r3.f32814a
            T4.D r1 = T4.D.PREPEND
            androidx.paging.o0 r2 = r2.f32830a
            boolean r0 = com.apple.android.music.library3.librarypin.p.o(r2, r0, r1)
            if (r0 == 0) goto L21
            r3.f32814a = r2
            Qj.o0 r3 = r3.f32815b
            r3.a(r2)
        L21:
            androidx.paging.o0 r3 = r4.f32814a
            T4.D r0 = T4.D.APPEND
            boolean r3 = com.apple.android.music.library3.librarypin.p.o(r2, r3, r0)
            if (r3 == 0) goto L32
            r4.f32814a = r2
            Qj.o0 r3 = r4.f32815b
            r3.a(r2)
        L32:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
