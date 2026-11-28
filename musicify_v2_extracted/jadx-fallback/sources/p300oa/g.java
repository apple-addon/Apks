package p300oa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class g {
    public static java.lang.String a(com.apple.android.music.mediaapi.models.MediaEntity r1) {
            java.lang.String r0 = r1.getSubtitle()
            if (r0 == 0) goto L11
            java.lang.String r1 = b(r1)
            boolean r1 = r0.equals(r1)
            if (r1 != 0) goto L11
            return r0
        L11:
            r1 = 0
            return r1
    }

    public static java.lang.String b(com.apple.android.music.mediaapi.models.MediaEntity r2) {
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r2.getAttributes()
            if (r0 == 0) goto L11
            java.lang.Boolean r0 = r0.isLive()
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            goto L12
        L11:
            r0 = 0
        L12:
            if (r0 == 0) goto L19
            java.lang.String r2 = r2.getSubtitle()
            return r2
        L19:
            com.apple.android.music.mediaapi.models.internals.Attributes r2 = r2.getAttributes()
            if (r2 == 0) goto L2a
            com.apple.android.music.mediaapi.models.internals.EditorialNotes r2 = r2.getEditorialNotes()
            if (r2 == 0) goto L2a
            java.lang.String r2 = r2.getShort()
            return r2
        L2a:
            r2 = 0
            return r2
    }

    public static java.lang.String c(com.apple.android.music.mediaapi.models.MediaEntity r2) {
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r2.getAttributes()
            if (r0 == 0) goto Lb
            java.lang.String r0 = r0.getStreamingRadioSubType()
            goto Lc
        Lb:
            r0 = 0
        Lc:
            java.lang.String r1 = "Episode"
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 == 0) goto L2d
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r2.getAttributes()
            if (r0 == 0) goto L28
            com.apple.android.music.mediaapi.models.internals.EditorialNotes r0 = r0.getEditorialNotes()
            if (r0 == 0) goto L28
            java.lang.String r0 = r0.getName()
            if (r0 != 0) goto L27
            goto L28
        L27:
            return r0
        L28:
            java.lang.String r2 = r2.getTitle()
            return r2
        L2d:
            java.lang.String r2 = r2.getTitle()
            return r2
    }

    public static boolean d(com.apple.android.music.mediaapi.models.EditorialElement r1, com.apple.android.music.mediaapi.models.MediaEntity r2) {
            java.lang.String r0 = "firstEntity"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r1 = r1.getDisplayStyle()
            java.lang.String r0 = "expanded"
            boolean r1 = kotlin.jvm.internal.l.c(r1, r0)
            if (r1 == 0) goto L27
            com.apple.android.music.mediaapi.models.internals.Attributes r1 = r2.getAttributes()
            if (r1 == 0) goto L1c
            java.lang.String r1 = r1.getStreamingRadioSubType()
            goto L1d
        L1c:
            r1 = 0
        L1d:
            java.lang.String r2 = "Episode"
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            if (r1 == 0) goto L27
            r1 = 1
            return r1
        L27:
            r1 = 0
            return r1
    }

    public static boolean e(com.apple.android.music.mediaapi.models.EditorialElement r1, com.apple.android.music.mediaapi.models.MediaEntity r2) {
            java.lang.String r0 = "firstEntity"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r1 = r1.getDisplayStyle()
            java.lang.String r0 = "expanded"
            boolean r1 = kotlin.jvm.internal.l.c(r1, r0)
            r0 = 0
            if (r1 == 0) goto L28
            com.apple.android.music.mediaapi.models.internals.Attributes r1 = r2.getAttributes()
            if (r1 == 0) goto L23
            java.lang.Boolean r1 = r1.isLive()
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            goto L24
        L23:
            r1 = r0
        L24:
            if (r1 == 0) goto L28
            r1 = 1
            return r1
        L28:
            return r0
    }

    public static boolean f(com.apple.android.music.mediaapi.models.EditorialElement r2, com.apple.android.music.mediaapi.models.MediaEntity r3) {
            java.lang.String r0 = "firstEntity"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r2 = r2.getDisplayStyle()
            java.lang.String r0 = "expanded"
            boolean r2 = kotlin.jvm.internal.l.c(r2, r0)
            r0 = 0
            if (r2 == 0) goto L38
            java.lang.String r2 = r3.getType()
            com.apple.android.music.mediaapi.models.Type r1 = com.apple.android.music.mediaapi.models.Type.STATIONS
            java.lang.String r1 = r1.getType()
            boolean r2 = kotlin.jvm.internal.l.c(r2, r1)
            if (r2 == 0) goto L38
            com.apple.android.music.mediaapi.models.internals.Attributes r2 = r3.getAttributes()
            if (r2 == 0) goto L33
            java.lang.Boolean r2 = r2.isLive()
            java.lang.Boolean r3 = java.lang.Boolean.TRUE
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            goto L34
        L33:
            r2 = r0
        L34:
            if (r2 != 0) goto L38
            r2 = 1
            return r2
        L38:
            return r0
    }
}
