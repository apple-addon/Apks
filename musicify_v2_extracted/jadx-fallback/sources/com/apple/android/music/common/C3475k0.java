package com.apple.android.music.common;

/* JADX INFO: renamed from: com.apple.android.music.common.k0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3475k0 implements O4.C1812w.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f41651a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.MainContentActivity f41652b;

    public C3475k0(java.lang.String r1, com.apple.android.music.common.MainContentActivity r2) {
            r0 = this;
            r0.<init>()
            r0.f41651a = r1
            r0.f41652b = r2
            return
    }

    @Override // O4.C1812w.b
    public final void a(O4.C1812w r8, O4.G r9, android.os.Bundle r10) {
            r7 = this;
            java.lang.String r10 = "controller"
            kotlin.jvm.internal.l.g(r8, r10)
            java.lang.String r10 = "destination"
            kotlin.jvm.internal.l.g(r9, r10)
            r8.h(r7)
            boolean r8 = r9 instanceof androidx.navigation.fragment.FragmentNavigator.a
            if (r8 == 0) goto L49
            androidx.navigation.fragment.FragmentNavigator$a r9 = (androidx.navigation.fragment.FragmentNavigator.a) r9
            java.lang.String r8 = r9.u()
            java.lang.String r9 = r7.f41651a
            if (r9 == 0) goto L49
            java.lang.String r10 = "search"
            boolean r9 = r9.equals(r10)
            if (r9 == 0) goto L49
            java.lang.String r9 = "SearchActivityBaseFragment"
            r10 = 0
            boolean r9 = Gj.A.F(r8, r9, r10)
            if (r9 != 0) goto L34
            java.lang.String r9 = "Search2ResultsPagerFragment"
            boolean r8 = Gj.A.F(r8, r9, r10)
            if (r8 == 0) goto L49
        L34:
            com.apple.android.music.metrics.b r8 = com.apple.android.music.metrics.b.INSTANCE
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r1 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r2 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.BACK
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionDetail r8 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionDetail.BACK
            java.util.HashMap r6 = r8.getActionDetail()
            com.apple.android.music.common.MainContentActivity r0 = r7.f41652b
            java.lang.String r3 = "search"
            r4 = 0
            r5 = 0
            com.apple.android.music.metrics.b.t(r0, r1, r2, r3, r4, r5, r6)
        L49:
            return
    }
}
