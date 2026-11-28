package com.apple.android.music.library3;

/* JADX INFO: renamed from: com.apple.android.music.library3.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3682e implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44588a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f44589b;

    public /* synthetic */ C3682e(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f44588a = r2
            r0.f44589b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r9) {
            r8 = this;
            java.lang.Object r0 = r8.f44589b
            int r8 = r8.f44588a
            switch(r8) {
                case 0: goto L4e;
                case 1: goto L36;
                case 2: goto L31;
                default: goto L7;
            }
        L7:
            m1.A r9 = (p252m1.A) r9
            l0.P0 r0 = (p233l0.P0) r0
            m0.q r8 = r0.f63080W
            z0.M r8 = r8.f64762y
            java.lang.Object r8 = r8.getValue()
            U0.d r8 = (U0.d) r8
            if (r8 != 0) goto L19
            U0.d r8 = U0.d.f21744e
        L19:
            l0.l1 r0 = r0.f63078U
            m1.A r0 = r0.e()
            if (r0 == 0) goto L26
            U0.d r8 = p153h0.m.b(r8, r0, r9)
            return r8
        L26:
            java.lang.String r8 = "Required value was null."
            R.d.d(r8)
            ai.h r8 = new ai.h
            r8.<init>()
            throw r8
        L31:
            G7.a$a r9 = (G7.a.C0056a) r9
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        L36:
            java.lang.String r9 = (java.lang.String) r9
            java.lang.String r8 = "js"
            kotlin.jvm.internal.l.g(r9, r8)
            com.apple.android.music.mli.MLIFragment r0 = (com.apple.android.music.mli.MLIFragment) r0
            com.apple.android.music.mli.k r8 = r0.f45430b
            if (r8 == 0) goto L4b
            com.apple.android.music.mli.c r0 = new com.apple.android.music.mli.c
            r0.<init>()
            r8.evaluateJavascript(r9, r0)
        L4b:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        L4e:
            z0.S r9 = (p506z0.S) r9
            int r8 = com.apple.android.music.library3.LibraryComposeContentFragment.f44381U
            java.lang.String r8 = "$this$DisposableEffect"
            kotlin.jvm.internal.l.g(r9, r8)
            com.apple.android.music.library3.LibraryComposeContentFragment r0 = (com.apple.android.music.library3.LibraryComposeContentFragment) r0
            android.os.Bundle r8 = r0.getArguments()
            if (r8 == 0) goto Lb7
            com.apple.android.music.library2.J$a r9 = com.apple.android.music.library2.J.f44065t
            r9.getClass()
            java.lang.String r9 = com.apple.android.music.library2.J.a.f44067b
            boolean r8 = r8.getBoolean(r9)
            r1 = 1
            if (r8 != r1) goto Lb7
            android.os.Bundle r8 = r0.getArguments()
            if (r8 == 0) goto L76
            r8.remove(r9)
        L76:
            boolean r8 = r0.isDownloadedMusicMode()
            if (r8 == 0) goto Lb7
            boolean r8 = r0 instanceof com.apple.android.music.library3.LibraryDownloadsComposeContentFragment
            if (r8 != 0) goto Lb7
            r0.isDownloadedMusicMode()
            android.os.Bundle r4 = new android.os.Bundle
            r4.<init>()
            java.lang.String r8 = "intent_key_library_downloaded_music"
            r4.putBoolean(r8, r1)
            android.content.Context r8 = r0.requireContext()
            com.apple.android.music.library.model.LibrarySections r9 = com.apple.android.music.library.model.LibrarySections.DOWNLOADED
            int r1 = r9.getTitleResourceId()
            java.lang.String r8 = r8.getString(r1)
            java.lang.String r1 = "intent_key_library_detail_title"
            r4.putString(r1, r8)
            java.lang.String r8 = "intent_key_library_detail_pagetype_position"
            int r9 = r9.getPosition()
            r4.putInt(r8, r9)
            O4.w r2 = E1.M.g(r0)
            r5 = 0
            r6 = 0
            r3 = 2131361905(0x7f0a0071, float:1.8343576E38)
            r7 = 12
            M9.p.p(r2, r3, r4, r5, r6, r7)
        Lb7:
            com.apple.android.music.library3.LibraryComposeContentFragment$g r8 = new com.apple.android.music.library3.LibraryComposeContentFragment$g
            r8.<init>()
            return r8
    }
}
