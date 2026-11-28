package G9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class d {
    public static p298o8.f a(int r1, java.lang.String r2) {
            com.apple.android.music.mediaapi.models.anthem.PositionType r0 = com.apple.android.music.mediaapi.models.anthem.PositionType.INVALID
            int r0 = r0.getPosition()
            if (r1 == r0) goto L3c
            com.apple.android.music.mediaapi.models.anthem.PositionType r0 = com.apple.android.music.mediaapi.models.anthem.PositionType.BEGINNING
            int r0 = r0.getPosition()
            if (r1 != r0) goto L11
            goto L3c
        L11:
            com.apple.android.music.mediaapi.models.anthem.PositionType r0 = com.apple.android.music.mediaapi.models.anthem.PositionType.END
            int r0 = r0.getPosition()
            if (r1 != r0) goto L1c
            o8.f$c r1 = o8.f.c.f67086a
            return r1
        L1c:
            com.apple.android.music.mediaapi.models.anthem.PositionType r0 = com.apple.android.music.mediaapi.models.anthem.PositionType.AFTER_POSITION
            int r0 = r0.getPosition()
            if (r1 != r0) goto L34
            if (r2 == 0) goto L2c
            o8.f$a r1 = new o8.f$a
            r1.<init>(r2)
            return r1
        L2c:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "insertUUID must not be null when positionType is AFTER_POSITION"
            r1.<init>(r2)
            throw r1
        L34:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "Unsupported Position Type"
            r1.<init>(r2)
            throw r1
        L3c:
            o8.f$b r1 = o8.f.b.f67085a
            return r1
    }

    public static com.apple.android.music.mediaapi.models.anthem.AddOperation b(p298o8.a.C0786a r13) {
            o8.f r0 = r13.f67061d
            kotlin.Pair r0 = c(r0)
            java.lang.Object r1 = r0.component1()
            java.lang.Number r1 = (java.lang.Number) r1
            int r8 = r1.intValue()
            java.lang.Object r0 = r0.component2()
            r9 = r0
            java.lang.String r9 = (java.lang.String) r9
            com.apple.android.music.mediaapi.models.anthem.AddOperation r2 = new com.apple.android.music.mediaapi.models.anthem.AddOperation
            T r0 = r13.f67060c
            K9.g r0 = (K9.g) r0
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r0.f10721e
            java.lang.String r4 = r0.catalogId()
            java.lang.String r7 = r13.f67059b
            java.lang.String r10 = "songs"
            r3 = 0
            r5 = 0
            java.lang.String r6 = r13.f67058a
            r11 = 5
            r12 = 0
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            return r2
    }

    public static kotlin.Pair c(p298o8.f r2) {
            java.lang.String r0 = "position"
            kotlin.jvm.internal.l.g(r2, r0)
            boolean r0 = r2 instanceof o8.f.b
            r1 = 0
            if (r0 == 0) goto L1a
            kotlin.Pair r2 = new kotlin.Pair
            com.apple.android.music.mediaapi.models.anthem.PositionType r0 = com.apple.android.music.mediaapi.models.anthem.PositionType.BEGINNING
            int r0 = r0.getPosition()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r2.<init>(r0, r1)
            return r2
        L1a:
            boolean r0 = r2 instanceof o8.f.c
            if (r0 == 0) goto L2e
            kotlin.Pair r2 = new kotlin.Pair
            com.apple.android.music.mediaapi.models.anthem.PositionType r0 = com.apple.android.music.mediaapi.models.anthem.PositionType.END
            int r0 = r0.getPosition()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r2.<init>(r0, r1)
            return r2
        L2e:
            boolean r0 = r2 instanceof o8.f.a
            if (r0 == 0) goto L46
            kotlin.Pair r0 = new kotlin.Pair
            com.apple.android.music.mediaapi.models.anthem.PositionType r1 = com.apple.android.music.mediaapi.models.anthem.PositionType.AFTER_POSITION
            int r1 = r1.getPosition()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            o8.f$a r2 = (o8.f.a) r2
            java.lang.String r2 = r2.f67084a
            r0.<init>(r1, r2)
            return r0
        L46:
            ai.n r2 = new ai.n
            r2.<init>()
            throw r2
    }
}
