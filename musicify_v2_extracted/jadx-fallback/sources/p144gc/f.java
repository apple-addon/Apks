package p144gc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class f extends android.content.BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(android.content.Context r5, android.content.Intent r6) {
            r4 = this;
            r4 = 0
            if (r6 == 0) goto L8
            java.lang.String r6 = r6.getAction()
            goto L9
        L8:
            r6 = r4
        L9:
            if (r6 == 0) goto L10f
            int r0 = r6.hashCode()
            java.lang.String r1 = "toString(...)"
            r2 = 2130903055(0x7f03000f, float:1.7412917E38)
            r3 = 1
            switch(r0) {
                case -1823790459: goto Lbc;
                case -1665311200: goto Lb3;
                case -1514214344: goto L42;
                case -963871873: goto L38;
                case -625887599: goto L2e;
                case 257177710: goto L24;
                case 2045140818: goto L1a;
                default: goto L18;
            }
        L18:
            goto L10f
        L1a:
            java.lang.String r0 = "android.intent.action.MEDIA_BAD_REMOVAL"
            boolean r6 = r6.equals(r0)
            if (r6 != 0) goto Lc5
            goto L10f
        L24:
            java.lang.String r0 = "android.intent.action.MEDIA_NOFS"
            boolean r6 = r6.equals(r0)
            if (r6 != 0) goto Lc5
            goto L10f
        L2e:
            java.lang.String r0 = "android.intent.action.MEDIA_EJECT"
            boolean r6 = r6.equals(r0)
            if (r6 != 0) goto Lc5
            goto L10f
        L38:
            java.lang.String r0 = "android.intent.action.MEDIA_UNMOUNTED"
            boolean r6 = r6.equals(r0)
            if (r6 != 0) goto Lc5
            goto L10f
        L42:
            java.lang.String r0 = "android.intent.action.MEDIA_MOUNTED"
            boolean r6 = r6.equals(r0)
            if (r6 != 0) goto L4c
            goto L10f
        L4c:
            java.lang.String r6 = p202ja.J.a()
            java.lang.String r0 = p202ja.J.e()
            if (r5 == 0) goto L65
            android.content.res.Resources r5 = r5.getResources()
            if (r5 == 0) goto L65
            java.lang.String[] r5 = r5.getStringArray(r2)
            if (r5 == 0) goto L65
            r5 = r5[r3]
            goto L66
        L65:
            r5 = r4
        L66:
            kotlin.jvm.internal.l.c(r6, r5)
            com.apple.android.music.download.b r5 = new com.apple.android.music.download.b
            r5.<init>()
            p379s8.j.h()
            boolean r6 = p379s8.j.h()
            if (r6 == 0) goto La6
            if (r0 == 0) goto La6
            android.util.Pair r5 = r5.e(r3)
            java.lang.Object r5 = r5.second
            java.lang.Integer r5 = (java.lang.Integer) r5
            int r5 = r5.intValue()
            if (r5 <= 0) goto La6
            com.apple.android.music.download.g r5 = com.apple.android.music.download.g.SDCARD
            Xj.c r6 = Nj.Y.f13596a
            Xj.b r6 = Xj.b.f26480b
            ja.G r0 = new ja.G
            r0.<init>(r5, r4)
            Nj.C1699g.d(r6, r0)
            Ma.b$b r5 = Ma.b.EnumC0117b.DOWNLOAD_LOCATION_SD_CARD
            java.lang.String r5 = r5.toString()
            kotlin.jvm.internal.l.f(r5, r1)
            ja.E r0 = new ja.E
            r0.<init>(r5, r4)
            Nj.C1699g.d(r6, r0)
        La6:
            lh.b r4 = p248lh.b.b()
            com.apple.android.music.download.events.ExternalSDCardMountedEvent r5 = new com.apple.android.music.download.events.ExternalSDCardMountedEvent
            r5.<init>()
            r4.f(r5)
            return
        Lb3:
            java.lang.String r0 = "android.intent.action.MEDIA_REMOVED"
            boolean r6 = r6.equals(r0)
            if (r6 != 0) goto Lc5
            goto L10f
        Lbc:
            java.lang.String r0 = "android.intent.action.MEDIA_SHARED"
            boolean r6 = r6.equals(r0)
            if (r6 != 0) goto Lc5
            goto L10f
        Lc5:
            p202ja.J.a()
            java.lang.String r6 = p202ja.J.a()
            if (r5 == 0) goto Ldd
            android.content.res.Resources r5 = r5.getResources()
            if (r5 == 0) goto Ldd
            java.lang.String[] r5 = r5.getStringArray(r2)
            if (r5 == 0) goto Ldd
            r5 = r5[r3]
            goto Lde
        Ldd:
            r5 = r4
        Lde:
            boolean r5 = kotlin.jvm.internal.l.c(r6, r5)
            if (r5 == 0) goto L103
            com.apple.android.music.download.g r6 = com.apple.android.music.download.g.APPSPACE
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            ja.G r2 = new ja.G
            r2.<init>(r6, r4)
            Nj.C1699g.d(r0, r2)
            Ma.b$b r6 = Ma.b.EnumC0117b.DOWNLOAD_LOCATION_INTERNAL_STORAGE
            java.lang.String r6 = r6.toString()
            kotlin.jvm.internal.l.f(r6, r1)
            ja.E r1 = new ja.E
            r1.<init>(r6, r4)
            Nj.C1699g.d(r0, r1)
        L103:
            lh.b r4 = p248lh.b.b()
            com.apple.android.music.download.events.ExternalSDCardUnmountedEvent r6 = new com.apple.android.music.download.events.ExternalSDCardUnmountedEvent
            r6.<init>(r5)
            r4.f(r6)
        L10f:
            return
    }
}
