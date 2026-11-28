package Ck;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class z0 implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2455a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f2456b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f2457c;

    public /* synthetic */ z0(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f2455a = r2
            r0.f2456b = r1
            r0.f2457c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r12 = this;
            r0 = 1
            java.lang.Object r1 = r12.f2457c
            java.lang.Object r2 = r12.f2456b
            int r12 = r12.f2455a
            switch(r12) {
                case 0: goto L9c;
                case 1: goto L7d;
                case 2: goto L68;
                case 3: goto L45;
                case 4: goto L3c;
                case 5: goto L21;
                default: goto La;
            }
        La:
            D7.r r2 = (D7.r) r2
            z0.t0 r12 = r2.f2741b
            java.lang.Object r12 = r12.getValue()
            java.util.Set r12 = (java.util.Set) r12
            D7.n r1 = (D7.n) r1
            java.lang.String r0 = r1.f2711a
            boolean r12 = r12.contains(r0)
            java.lang.Boolean r12 = java.lang.Boolean.valueOf(r12)
            return r12
        L21:
            U.L r2 = (U.L) r2
            boolean r12 = r2.c()
            if (r12 != 0) goto L2b
            r0 = 0
            goto L37
        L2b:
            w0.o1 r12 = new w0.o1
            r3 = 0
            r12.<init>(r2, r3)
            r2 = 3
            Nj.G r1 = (Nj.G) r1
            Nj.C1699g.c(r1, r3, r3, r12, r2)
        L37:
            java.lang.Boolean r12 = java.lang.Boolean.valueOf(r0)
            return r12
        L3c:
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Exception r1 = (java.lang.Exception) r1
            java.lang.String r12 = com.apple.android.music.social.viewmodel.ProfileEditViewModel.d(r2, r1)
            return r12
        L45:
            int r12 = com.apple.android.music.library3.LibraryComposeContentFragment.f44381U
            com.apple.android.music.library3.LibraryComposeContentFragment r2 = (com.apple.android.music.library3.LibraryComposeContentFragment) r2
            com.apple.android.music.library2.LibraryViewModel r12 = r2.getLibraryViewModel()
            r12.updatePinItemNewPositions()
            r2.f()
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r4 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r5 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.DISMISS
            r10 = 0
            java.lang.String r11 = "contextualAction"
            r3 = r1
            android.content.Context r3 = (android.content.Context) r3
            java.lang.String r6 = "Done"
            r7 = 0
            r8 = 0
            r9 = 0
            com.apple.android.music.metrics.b.u(r3, r4, r5, r6, r7, r8, r9, r10, r11)
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
        L68:
            java.util.HashMap<java.lang.String, java.lang.String> r12 = com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment.f38861e
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment r2 = (com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment) r2
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r12 = r2.A1()
            r12.clearSelectedIdsForDeletion()
            java.lang.Boolean r12 = java.lang.Boolean.FALSE
            oi.l r1 = (p308oi.l) r1
            r1.invoke(r12)
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
        L7d:
            N5.Z r2 = (N5.Z) r2
            androidx.work.impl.WorkDatabase r12 = r2.f13011c
            java.lang.String r3 = "getWorkDatabase(...)"
            kotlin.jvm.internal.l.f(r12, r3)
            K3.n r3 = new K3.n
            java.util.UUID r1 = (java.util.UUID) r1
            r3.<init>(r2, r0, r1)
            r12.runInTransaction(r3)
            androidx.work.a r12 = r2.f13010b
            androidx.work.impl.WorkDatabase r0 = r2.f13011c
            java.util.List<N5.r> r1 = r2.f13013e
            N5.C1669u.b(r12, r0, r1)
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
        L9c:
            z0.t0 r2 = (p506z0.InterfaceC7000t0) r2
            java.lang.Object r12 = r2.getValue()
            oi.a r12 = (p308oi.a) r12
            java.lang.Object r12 = r12.invoke()
            java.lang.Number r12 = (java.lang.Number) r12
            float r12 = r12.floatValue()
            z0.t0 r1 = (p506z0.InterfaceC7000t0) r1
            java.lang.Object r0 = r1.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            r1 = 1148846080(0x447a0000, float:1000.0)
            float r0 = r0 / r1
            float r12 = r12 / r0
            java.lang.Float r12 = java.lang.Float.valueOf(r12)
            return r12
    }
}
