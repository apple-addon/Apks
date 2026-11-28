package androidx.work.impl.utils;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34090a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f34091b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f34092c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f34093d;

    public /* synthetic */ a(java.lang.Object r1, java.lang.Object r2, java.lang.Object r3, int r4) {
            r0 = this;
            r0.f34090a = r4
            r0.f34091b = r1
            r0.f34092c = r2
            r0.f34093d = r3
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r3 = this;
            int r0 = r3.f34090a
            switch(r0) {
                case 0: goto L15;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r3.f34091b
            com.apple.android.music.mli.MLIViewModel r0 = (com.apple.android.music.mli.MLIViewModel) r0
            java.lang.Object r1 = r3.f34092c
            com.apple.android.music.mediaapi.models.mli.MliProgress$MliProgressResult r1 = (com.apple.android.music.mediaapi.models.mli.MliProgress.MliProgressResult) r1
            java.lang.Object r3 = r3.f34093d
            com.apple.android.music.mli.MLIViewModel$a r3 = (com.apple.android.music.mli.MLIViewModel.a) r3
            com.apple.android.music.mli.MLIViewModel.access$showCompletionBanner(r0, r1, r3)
            return
        L15:
            java.lang.Object r0 = r3.f34091b
            androidx.work.impl.WorkDatabase r0 = (androidx.work.impl.WorkDatabase) r0
            U5.A r0 = r0.g()
            java.lang.Object r1 = r3.f34092c
            java.lang.String r1 = (java.lang.String) r1
            java.util.List r0 = r0.g(r1)
            java.util.Iterator r0 = r0.iterator()
        L29:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L3d
            java.lang.Object r1 = r0.next()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r2 = r3.f34093d
            N5.Z r2 = (N5.Z) r2
            androidx.work.impl.utils.c.a(r2, r1)
            goto L29
        L3d:
            return
    }
}
