package J4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g4 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8588a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f8589b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f8590c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f8591d;

    public /* synthetic */ g4(java.lang.Object r1, java.lang.Object r2, java.lang.Object r3, int r4) {
            r0 = this;
            r0.f8588a = r4
            r0.f8589b = r1
            r0.f8590c = r2
            r0.f8591d = r3
            r0.<init>()
            return
    }

    public /* synthetic */ g4(java.lang.String r2, p509z3.y r3, com.apple.android.music.model.PlaybackItem r4) {
            r1 = this;
            r0 = 1
            r1.f8588a = r0
            r1.<init>()
            r1.f8589b = r2
            r1.f8590c = r3
            com.apple.android.music.model.BaseContentItem r4 = (com.apple.android.music.model.BaseContentItem) r4
            r1.f8591d = r4
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r4 = this;
            int r0 = r4.f8588a
            switch(r0) {
                case 0: goto L54;
                case 1: goto L28;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r4.f8589b
            g0.b r0 = (p132g0.C4984b) r0
            android.view.View r1 = r0.f58392a
            g0.p r2 = new g0.p
            java.lang.Object r3 = r4.f8590c
            g0.v r3 = (p132g0.v) r3
            r2.<init>(r3)
            r3 = 1
            android.view.ActionMode r1 = r1.startActionMode(r2, r3)
            android.view.ActionMode r0 = r0.f58399h
            kotlin.jvm.internal.l.c(r0, r1)
            if (r1 != 0) goto L27
            java.lang.Object r4 = r4.f8591d
            g0.b$b r4 = (p132g0.C4984b.C0689b) r4
            r4.close()
        L27:
            return
        L28:
            com.apple.android.music.player.e$a r0 = com.apple.android.music.player.C3890e.f46363e
            if (r0 == 0) goto L2f
            java.lang.String r0 = r0.f46370a
            goto L30
        L2f:
            r0 = 0
        L30:
            java.lang.Object r1 = r4.f8589b
            java.lang.String r1 = (java.lang.String) r1
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L44
            com.apple.android.music.player.e r0 = com.apple.android.music.player.C3890e.f46359a
            java.lang.Object r4 = r4.f8590c
            z3.y r4 = (p509z3.y) r4
            r0.D(r4)
            goto L53
        L44:
            com.apple.android.music.player.e$a r0 = com.apple.android.music.player.C3890e.f46363e
            java.lang.Object r4 = r4.f8591d
            com.apple.android.music.model.BaseContentItem r4 = (com.apple.android.music.model.BaseContentItem) r4
            if (r0 == 0) goto L50
            r4.getTitle()
            goto L53
        L50:
            r4.getTitle()
        L53:
            return
        L54:
            java.lang.Object r0 = r4.f8589b
            J4.G2 r0 = (J4.G2) r0
            boolean r1 = r0.p()
            if (r1 != 0) goto L6b
            J4.n4 r0 = r0.f8095t
            java.lang.Object r1 = r4.f8590c
            J4.i4$d r1 = (J4.i4.d) r1
            java.lang.Object r4 = r4.f8591d
            J4.q2$f r4 = (J4.C1452q2.f) r4
            r1.a(r0, r4)
        L6b:
            return
    }
}
