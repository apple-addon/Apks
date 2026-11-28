package com.apple.mediaservices.amsuikit.ui.components;

/* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.ui.components.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C4348e implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f52277a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f52278b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f52279c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f52280d;

    public /* synthetic */ C4348e(java.lang.Object r1, java.lang.Object r2, java.lang.Object r3, int r4) {
            r0 = this;
            r0.f52277a = r4
            r0.f52278b = r1
            r0.f52279c = r2
            r0.f52280d = r3
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r13) {
            r12 = this;
            int r0 = r12.f52277a
            switch(r0) {
                case 0: goto Lcf;
                default: goto L5;
            }
        L5:
            N.g r13 = (N.g) r13
            java.lang.Object r0 = r12.f52278b
            e0.c r0 = (p090e0.c) r0
            java.lang.Object r0 = r0.f57066a
            r1 = r0
            java.util.Collection r1 = (java.util.Collection) r1
            int r1 = r1.size()
            r2 = 0
            r3 = r2
        L16:
            if (r3 >= r1) goto Lcc
            java.lang.Object r4 = r0.get(r3)
            e0.b r4 = (p090e0.b) r4
            boolean r5 = r4 instanceof p090e0.d
            r6 = 1
            r7 = 6
            r8 = 0
            if (r5 == 0) goto L51
            S.O r5 = new S.O
            r9 = r4
            e0.d r9 = (p090e0.d) r9
            r10 = 1
            r5.<init>(r9, r10)
            e0.d r4 = (p090e0.d) r4
            int r4 = r4.f57068c
            if (r4 != 0) goto L35
            goto L42
        L35:
            g0.o$a r4 = new g0.o$a
            r4.<init>(r9)
            H0.h r8 = new H0.h
            r10 = -1930700965(0xffffffff8cebd75b, float:-3.6337095E-31)
            r8.<init>(r10, r4, r6)
        L42:
            b9.d r4 = new b9.d
            java.lang.Object r6 = r12.f52280d
            e0.g r6 = (p090e0.g) r6
            r10 = 2
            r4.<init>(r9, r10, r6)
            N.g.b(r13, r5, r8, r4, r7)
            goto Lc8
        L51:
            boolean r5 = r4 instanceof p090e0.h
            if (r5 == 0) goto Lbd
            e0.h r4 = (p090e0.h) r4
            java.lang.Object r5 = r12.f52279c
            android.content.Context r5 = (android.content.Context) r5
            if (r5 != 0) goto L5e
            goto Lc8
        L5e:
            int r9 = r4.f57077c
            android.view.textclassifier.TextClassification r4 = r4.f57076b
            if (r9 >= 0) goto L87
            com.apple.android.music.settings2.fragment.a r9 = new com.apple.android.music.settings2.fragment.a
            r9.<init>(r4)
            android.graphics.drawable.Drawable r10 = r4.getIcon()
            if (r10 == 0) goto L7d
            g0.A r8 = new g0.A
            r8.<init>(r10)
            H0.h r10 = new H0.h
            r11 = -1123224187(0xffffffffbd0cf585, float:-0.034413833)
            r10.<init>(r11, r8, r6)
            r8 = r10
        L7d:
            g0.y r6 = new g0.y
            r10 = 0
            r6.<init>(r5, r10, r4)
            N.g.b(r13, r9, r8, r6, r7)
            goto Lc8
        L87:
            java.util.List r4 = r4.getActions()
            java.lang.Object r4 = r4.get(r9)
            android.app.RemoteAction r4 = (android.app.RemoteAction) r4
            if (r9 != 0) goto L95
            r5 = r6
            goto L96
        L95:
            r5 = r2
        L96:
            F7.s r9 = new F7.s
            r10 = 2
            r9.<init>(r4, r10)
            if (r5 != 0) goto La4
            boolean r5 = r4.shouldShowIcon()
            if (r5 == 0) goto Lb2
        La4:
            Sb.f2 r5 = new Sb.f2
            r8 = 1
            r5.<init>(r4, r8)
            H0.h r8 = new H0.h
            r10 = -1261173016(0xffffffffb4d406e8, float:-3.9493102E-7)
            r8.<init>(r10, r5, r6)
        Lb2:
            O4.B r5 = new O4.B
            r6 = 11
            r5.<init>(r4, r6)
            N.g.b(r13, r9, r8, r5, r7)
            goto Lc8
        Lbd:
            boolean r4 = r4 instanceof p090e0.f
            if (r4 == 0) goto Lc8
            H0.h r4 = N.c.f12594b
            M0.q<oi.q<N.d, z0.n, java.lang.Integer, kotlin.Unit>> r5 = r13.f12607a
            r5.add(r4)
        Lc8:
            int r3 = r3 + 1
            goto L16
        Lcc:
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
        Lcf:
            java.lang.Object r0 = r12.f52280d
            com.apple.mediaservices.amskit.dialoghandling.DialogRequest r0 = (com.apple.mediaservices.amskit.dialoghandling.DialogRequest) r0
            com.apple.mediaservices.amskit.dialoghandling.DialogAction r13 = (com.apple.mediaservices.amskit.dialoghandling.DialogAction) r13
            java.lang.Object r1 = r12.f52279c
            oi.l r1 = (p308oi.l) r1
            java.lang.Object r12 = r12.f52278b
            java.util.List r12 = (java.util.List) r12
            kotlin.Unit r12 = com.apple.mediaservices.amsuikit.ui.components.AppleDialogKt.b(r12, r1, r0, r13)
            return r12
    }
}
