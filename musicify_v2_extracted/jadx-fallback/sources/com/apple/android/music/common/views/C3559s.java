package com.apple.android.music.common.views;

/* JADX INFO: renamed from: com.apple.android.music.common.views.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3559s implements com.airbnb.epoxy.c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p054c8.j f42660a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Nj.C1709l f42661b;

    /* JADX INFO: renamed from: com.apple.android.music.common.views.s$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Nj.C1709l f42662a;

        public a(Nj.C1709l r1) {
                r0 = this;
                r0.<init>()
                r0.f42662a = r1
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r1 = this;
                kotlin.Unit r0 = kotlin.Unit.f62964a
                Nj.l r1 = r1.f42662a
                r1.resumeWith(r0)
                return
        }
    }

    public C3559s(p054c8.j r1, Nj.C1709l r2) {
            r0 = this;
            r0.<init>()
            r0.f42660a = r1
            r0.f42661b = r2
            return
    }

    @Override // com.airbnb.epoxy.c0
    public final void a(com.airbnb.epoxy.C3238o r2) {
            r1 = this;
            java.lang.String r0 = "result"
            kotlin.jvm.internal.l.g(r2, r0)
            c8.j r2 = r1.f42660a
            r2.removeModelBuildListener(r1)
            Nj.l r1 = r1.f42661b
            boolean r2 = r1.isActive()
            if (r2 == 0) goto L36
            android.os.Looper r2 = android.os.Looper.myLooper()
            if (r2 != 0) goto L1c
            android.os.Looper r2 = android.os.Looper.getMainLooper()
        L1c:
            java.util.Objects.toString(r2)
            android.os.Handler r2 = new android.os.Handler
            android.os.Looper r0 = android.os.Looper.myLooper()
            if (r0 != 0) goto L2b
            android.os.Looper r0 = android.os.Looper.getMainLooper()
        L2b:
            r2.<init>(r0)
            com.apple.android.music.common.views.s$a r0 = new com.apple.android.music.common.views.s$a
            r0.<init>(r1)
            r2.post(r0)
        L36:
            return
    }
}
