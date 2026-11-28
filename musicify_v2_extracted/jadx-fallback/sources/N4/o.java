package N4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static java.util.Set<java.lang.String> a(android.media.MediaRoute2Info r0) {
                java.util.Set r0 = r0.getDeduplicationIds()
                return r0
        }

        public static int b(android.media.MediaRoute2Info r0) {
                int r0 = r0.getType()
                return r0
        }
    }

    public static java.util.ArrayList a(java.util.List r2) {
            if (r2 != 0) goto L8
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            return r2
        L8:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r2 = r2.iterator()
        L11:
            boolean r1 = r2.hasNext()
            if (r1 == 0) goto L28
            java.lang.Object r1 = r2.next()
            android.media.MediaRoute2Info r1 = (android.media.MediaRoute2Info) r1
            if (r1 != 0) goto L20
            goto L11
        L20:
            java.lang.String r1 = r1.getId()
            r0.add(r1)
            goto L11
        L28:
            return r0
    }

    public static N4.g b(android.media.MediaRoute2Info r13) {
            r0 = 0
            if (r13 != 0) goto L5
            goto L175
        L5:
            N4.g$a r1 = new N4.g$a
            java.lang.String r2 = r13.getId()
            java.lang.CharSequence r3 = r13.getName()
            java.lang.String r3 = r3.toString()
            r1.<init>(r2, r3)
            int r2 = r13.getConnectionState()
            java.lang.String r3 = "connectionState"
            android.os.Bundle r4 = r1.f12788a
            r4.putInt(r3, r2)
            int r2 = r13.getVolumeHandling()
            java.lang.String r3 = "volumeHandling"
            r4.putInt(r3, r2)
            int r2 = r13.getVolumeMax()
            java.lang.String r3 = "volumeMax"
            r4.putInt(r3, r2)
            int r2 = r13.getVolume()
            java.lang.String r3 = "volume"
            r4.putInt(r3, r2)
            android.os.Bundle r2 = r13.getExtras()
            java.lang.String r3 = "extras"
            if (r2 != 0) goto L48
            r4.putBundle(r3, r0)
            goto L50
        L48:
            android.os.Bundle r5 = new android.os.Bundle
            r5.<init>(r2)
            r4.putBundle(r3, r5)
        L50:
            java.lang.String r2 = "enabled"
            r5 = 1
            r4.putBoolean(r2, r5)
            java.lang.String r2 = "canDisconnect"
            r6 = 0
            r4.putBoolean(r2, r6)
            int r2 = android.os.Build.VERSION.SDK_INT
            r7 = 34
            if (r2 < r7) goto Ld5
            java.util.Set r2 = N4.o.a.a(r13)
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>(r2)
            java.lang.String r2 = "deduplicationIds"
            r4.putStringArrayList(r2, r7)
            int r2 = N4.o.a.b(r13)
            r7 = 2
            if (r2 == r7) goto Ld2
            r8 = 3
            if (r2 == r8) goto Lcf
            r9 = 4
            if (r2 == r9) goto Lcc
            r10 = 22
            if (r2 == r10) goto Lc9
            r11 = 23
            if (r2 == r11) goto Lc6
            r12 = 26
            if (r2 == r12) goto Lc4
            r10 = 29
            if (r2 == r10) goto Lc1
            r10 = 2000(0x7d0, float:2.803E-42)
            if (r2 == r10) goto Lbe
            switch(r2) {
                case 8: goto Lbc;
                case 9: goto Lb9;
                case 10: goto Lb7;
                case 11: goto Lb4;
                case 12: goto Lb1;
                case 13: goto Lae;
                default: goto L94;
            }
        L94:
            switch(r2) {
                case 1001: goto Lac;
                case 1002: goto Ld6;
                case 1003: goto Laa;
                case 1004: goto La8;
                case 1005: goto La6;
                case 1006: goto La4;
                case 1007: goto La1;
                case 1008: goto L9e;
                case 1009: goto L9b;
                case 1010: goto L98;
                default: goto L97;
            }
        L97:
            goto Ld5
        L98:
            r7 = 11
            goto Ld6
        L9b:
            r7 = 10
            goto Ld6
        L9e:
            r7 = 9
            goto Ld6
        La1:
            r7 = 8
            goto Ld6
        La4:
            r7 = 7
            goto Ld6
        La6:
            r7 = 6
            goto Ld6
        La8:
            r7 = 5
            goto Ld6
        Laa:
            r7 = r9
            goto Ld6
        Lac:
            r7 = r5
            goto Ld6
        Lae:
            r7 = 19
            goto Ld6
        Lb1:
            r7 = 18
            goto Ld6
        Lb4:
            r7 = 17
            goto Ld6
        Lb7:
            r7 = r11
            goto Ld6
        Lb9:
            r7 = 16
            goto Ld6
        Lbc:
            r7 = r8
            goto Ld6
        Lbe:
            r7 = 1000(0x3e8, float:1.401E-42)
            goto Ld6
        Lc1:
            r7 = 24
            goto Ld6
        Lc4:
            r7 = r10
            goto Ld6
        Lc6:
            r7 = 21
            goto Ld6
        Lc9:
            r7 = 20
            goto Ld6
        Lcc:
            r7 = 14
            goto Ld6
        Lcf:
            r7 = 13
            goto Ld6
        Ld2:
            r7 = 12
            goto Ld6
        Ld5:
            r7 = r6
        Ld6:
            java.lang.CharSequence r2 = r13.getDescription()
            if (r2 == 0) goto Le5
            java.lang.String r2 = r2.toString()
            java.lang.String r8 = "status"
            r4.putString(r8, r2)
        Le5:
            android.net.Uri r2 = r13.getIconUri()
            if (r2 == 0) goto Lf4
            java.lang.String r8 = "iconUri"
            java.lang.String r2 = r2.toString()
            r4.putString(r8, r2)
        Lf4:
            android.os.Bundle r2 = r13.getExtras()
            if (r2 == 0) goto L175
            java.lang.String r8 = "androidx.mediarouter.media.KEY_EXTRAS"
            boolean r9 = r2.containsKey(r8)
            if (r9 == 0) goto L175
            java.lang.String r9 = "androidx.mediarouter.media.KEY_DEVICE_TYPE"
            boolean r10 = r2.containsKey(r9)
            if (r10 == 0) goto L175
            java.lang.String r10 = "androidx.mediarouter.media.KEY_CONTROL_FILTERS"
            boolean r11 = r2.containsKey(r10)
            if (r11 != 0) goto L113
            goto L175
        L113:
            android.os.Bundle r8 = r2.getBundle(r8)
            if (r8 != 0) goto L11d
            r4.putBundle(r3, r0)
            goto L125
        L11d:
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>(r8)
            r4.putBundle(r3, r0)
        L125:
            if (r7 == 0) goto L128
            goto L12c
        L128:
            int r7 = r2.getInt(r9, r6)
        L12c:
            java.lang.String r0 = "deviceType"
            r4.putInt(r0, r7)
            java.lang.String r0 = "androidx.mediarouter.media.KEY_PLAYBACK_TYPE"
            int r0 = r2.getInt(r0, r5)
            java.lang.String r3 = "playbackType"
            r4.putInt(r3, r0)
            java.util.ArrayList r0 = r2.getParcelableArrayList(r10)
            if (r0 == 0) goto L145
            r1.a(r0)
        L145:
            java.util.List r13 = r13.getFeatures()
            java.lang.String r0 = "android.media.route.feature.REMOTE_DYNAMIC_GROUP_ROUTE"
            boolean r0 = r13.contains(r0)
            if (r0 == 0) goto L156
            java.lang.String r0 = "isDynamicGroupRoute"
            r4.putBoolean(r0, r5)
        L156:
            java.lang.String r0 = "android.media.route.feature.REMOTE_GROUP_PLAYBACK"
            boolean r13 = r13.contains(r0)
            if (r13 == 0) goto L170
            java.lang.String r13 = "androidx.mediarouter.media.KEY_GROUP_MEMBER_IDS"
            java.util.ArrayList r13 = r2.getStringArrayList(r13)
            if (r13 == 0) goto L170
            boolean r0 = r13.isEmpty()
            if (r0 == 0) goto L16d
            goto L170
        L16d:
            r1.b(r13)
        L170:
            N4.g r13 = r1.c()
            return r13
        L175:
            return r0
    }
}
