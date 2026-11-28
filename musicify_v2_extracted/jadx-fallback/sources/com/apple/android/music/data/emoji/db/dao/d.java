package com.apple.android.music.data.emoji.db.dao;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class d implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42994a;

    public /* synthetic */ d(int r1) {
            r0 = this;
            r0.f42994a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r4) {
            r3 = this;
            int r3 = r3.f42994a
            switch(r3) {
                case 0: goto L69;
                case 1: goto L62;
                case 2: goto L5b;
                case 3: goto L30;
                case 4: goto L2b;
                default: goto L5;
            }
        L5:
            w6.c r4 = (p452w6.c) r4
            rc.k r3 = p362rc.k.f74939c
            r3.getClass()
            java.util.Objects.toString(r4)
            r0 = 0
            if (r4 == 0) goto L15
            w6.c$a r1 = r4.f80338a
            goto L16
        L15:
            r1 = r0
        L16:
            w6.c$a r2 = w6.c.a.ENTITY_CHANGE_EVENT
            if (r1 == r2) goto L24
            if (r4 == 0) goto L1f
            w6.c$a r4 = r4.f80338a
            goto L20
        L1f:
            r4 = r0
        L20:
            w6.c$a r1 = w6.c.a.REVISION_NUMBER_UPDATE
            if (r4 != r1) goto L28
        L24:
            r4 = 7
            p263mc.AbstractC5494m.g(r3, r0, r0, r4)
        L28:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L2b:
            z1.Q r4 = (p507z1.Q) r4
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L30:
            o5.a r4 = (p295o5.a) r4
            java.lang.String r3 = "_connection"
            kotlin.jvm.internal.l.g(r4, r3)
            java.lang.String r3 = "SELECT id FROM cachedaudioanalysis WHERE hasFades != 1"
            o5.c r3 = r4.J0(r3)
            java.util.ArrayList r4 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L51
            r4.<init>()     // Catch: java.lang.Throwable -> L51
        L42:
            boolean r0 = r3.H0()     // Catch: java.lang.Throwable -> L51
            if (r0 == 0) goto L53
            r0 = 0
            java.lang.String r0 = r3.y0(r0)     // Catch: java.lang.Throwable -> L51
            r4.add(r0)     // Catch: java.lang.Throwable -> L51
            goto L42
        L51:
            r4 = move-exception
            goto L57
        L53:
            r3.close()
            return r4
        L57:
            r3.close()
            throw r4
        L5b:
            java.lang.String r4 = (java.lang.String) r4
            java.lang.CharSequence r3 = com.apple.mediaservices.amsuikit.pageview.webcontainer.WebContainerScripts.a(r4)
            return r3
        L62:
            com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r4 = (com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor) r4
            com.apple.mediaservices.amskit.accounts.MediaAccount r3 = com.apple.mediaservices.amskit.privacy.SyncPrivacyTask.b(r4)
            return r3
        L69:
            o5.a r4 = (p295o5.a) r4
            kotlin.Unit r3 = com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao_Impl.g(r4)
            return r3
    }
}
