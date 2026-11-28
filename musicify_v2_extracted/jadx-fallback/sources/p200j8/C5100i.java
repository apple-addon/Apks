package p200j8;

/* JADX INFO: renamed from: j8.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5100i {
    public static final java.lang.String a(android.content.Context r0, java.util.Date r1, java.time.ZoneId r2, java.time.LocalDateTime r3, com.apple.android.music.utils.J.a r4, boolean r5) {
            java.lang.String r1 = com.apple.android.music.utils.J.s(r0, r1, r4, r2)
            java.lang.String r0 = com.apple.android.music.utils.C4153i.o(r0, r3, r5)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            int r3 = r1.length()
            if (r3 <= 0) goto L16
            r2.append(r1)
        L16:
            int r1 = r0.length()
            if (r1 <= 0) goto L25
            java.lang.String r1 = " • "
            java.lang.String r0 = r1.concat(r0)
            r2.append(r0)
        L25:
            java.lang.String r0 = r2.toString()
            return r0
    }
}
