package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class H7 extends p338q8.I8 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f70096c = 0;

    public static int K(com.apple.android.music.model.CollectionItemView r4) {
            boolean r0 = r4 instanceof com.apple.android.music.model.RadioStation
            r1 = 0
            if (r0 == 0) goto L24
            com.apple.android.music.mediaapi.models.RadioStation$StreamingRadioSubType r0 = com.apple.android.music.mediaapi.models.RadioStation.StreamingRadioSubType.EPISODE
            java.lang.String r0 = r0.name()
            r2 = r4
            com.apple.android.music.model.RadioStation r2 = (com.apple.android.music.model.RadioStation) r2
            java.lang.String r3 = r2.getStreamingRadioSubType()
            boolean r0 = r0.equalsIgnoreCase(r3)
            if (r0 != 0) goto L24
            int r0 = r2.getRadioStationTypeId()
            com.apple.android.music.model.RadioStation$StationType r2 = com.apple.android.music.model.RadioStation.StationType.Streaming
            int r2 = r2.typeId
            if (r0 != r2) goto L24
            r0 = 1
            goto L25
        L24:
            r0 = r1
        L25:
            java.lang.String r4 = p338q8.W2.B(r4)
            if (r0 == 0) goto L34
            if (r4 == 0) goto L34
            boolean r4 = r4.isEmpty()
            if (r4 != 0) goto L34
            return r1
        L34:
            r4 = 8
            return r4
    }

    public static int L(com.apple.android.music.model.CollectionItemView r4) {
            java.lang.String r0 = O(r4)
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            boolean r1 = r4 instanceof com.apple.android.music.model.RadioStation
            r2 = 0
            if (r1 == 0) goto L2b
            com.apple.android.music.mediaapi.models.RadioStation$StreamingRadioSubType r1 = com.apple.android.music.mediaapi.models.RadioStation.StreamingRadioSubType.EPISODE
            java.lang.String r1 = r1.name()
            com.apple.android.music.model.RadioStation r4 = (com.apple.android.music.model.RadioStation) r4
            java.lang.String r3 = r4.getStreamingRadioSubType()
            boolean r1 = r1.equalsIgnoreCase(r3)
            if (r1 != 0) goto L2b
            int r4 = r4.getRadioStationTypeId()
            com.apple.android.music.model.RadioStation$StationType r1 = com.apple.android.music.model.RadioStation.StationType.Streaming
            int r1 = r1.typeId
            if (r4 != r1) goto L2b
            r4 = 1
            goto L2c
        L2b:
            r4 = r2
        L2c:
            if (r0 != 0) goto L32
            if (r4 == 0) goto L31
            goto L32
        L31:
            return r2
        L32:
            r4 = 8
            return r4
    }

    public static java.lang.String M(android.content.Context r6, com.apple.android.music.model.CollectionItemView r7) {
            boolean r0 = r7 instanceof com.apple.android.music.model.RadioShow
            if (r0 == 0) goto L23
            com.apple.android.music.model.RadioShow r7 = (com.apple.android.music.model.RadioShow) r7
            java.util.Date r6 = r7.getStartTime()
            java.util.Date r7 = r7.getEndTime()
            java.util.Locale r0 = java.util.Locale.US
            java.util.Locale r1 = java.util.Locale.getDefault()
            boolean r0 = r0.equals(r1)
            r1 = 16384(0x4000, float:2.2959E-41)
            int[] r1 = new int[]{r1}
            java.lang.String r6 = com.apple.android.music.utils.L0.d(r6, r7, r0, r1)
            return r6
        L23:
            boolean r0 = r7 instanceof com.apple.android.music.model.RadioStation
            if (r0 == 0) goto L99
            r0 = r7
            com.apple.android.music.model.RadioStation r0 = (com.apple.android.music.model.RadioStation) r0
            com.apple.android.music.model.AirTime r1 = r0.getAirTime()
            r2 = 0
            if (r1 == 0) goto L50
            com.apple.android.music.model.AirTime r1 = r0.getAirTime()
            int r3 = com.apple.android.music.utils.J.f51137b
            if (r1 == 0) goto L3e
            java.lang.String r3 = r1.getStart()     // Catch: java.lang.Exception -> L4b
            goto L3f
        L3e:
            r3 = r2
        L3f:
            java.time.Instant r3 = java.time.Instant.parse(r3)     // Catch: java.lang.Exception -> L4b
            java.util.Date r3 = java.util.Date.from(r3)     // Catch: java.lang.Exception -> L4b
            kotlin.jvm.internal.l.d(r3)     // Catch: java.lang.Exception -> L4b
            goto L51
        L4b:
            if (r1 == 0) goto L50
            r1.getStart()
        L50:
            r3 = r2
        L51:
            java.lang.String r1 = r0.getDescription()
            int r4 = r0.getEpisodeNumber()
            r5 = -1
            if (r4 == r5) goto L74
            int r7 = r0.getEpisodeNumber()
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            java.lang.Object[] r7 = new java.lang.Object[]{r7}
            r0 = 2132018347(0x7f1404ab, float:1.9674998E38)
            java.lang.String r6 = r6.getString(r0, r7)
            java.lang.String r6 = r6.toUpperCase()
            return r6
        L74:
            if (r3 == 0) goto L81
            com.apple.android.music.utils.J$a r7 = com.apple.android.music.utils.J.a.MONTH_DAY_YEAR
            java.lang.String r6 = com.apple.android.music.utils.J.s(r6, r3, r7, r2)
            java.lang.String r6 = r6.toUpperCase()
            return r6
        L81:
            if (r1 == 0) goto L99
            boolean r6 = android.text.TextUtils.isEmpty(r1)
            if (r6 != 0) goto L99
            com.apple.android.music.utils.i r6 = com.apple.android.music.utils.C4153i.f51285a
            r6 = 0
            android.text.Spanned r6 = android.text.Html.fromHtml(r1, r6)
            java.lang.String r6 = r6.toString()
            java.lang.String r6 = r6.toUpperCase()
            return r6
        L99:
            java.lang.String r6 = r7.getSecondarySubTitle()
            return r6
    }

    public static int N(android.content.Context r4, com.apple.android.music.model.CollectionItemView r5) {
            boolean r0 = r5 instanceof com.apple.android.music.model.RadioStation
            r1 = 0
            if (r0 == 0) goto L24
            com.apple.android.music.mediaapi.models.RadioStation$StreamingRadioSubType r0 = com.apple.android.music.mediaapi.models.RadioStation.StreamingRadioSubType.EPISODE
            java.lang.String r0 = r0.name()
            r2 = r5
            com.apple.android.music.model.RadioStation r2 = (com.apple.android.music.model.RadioStation) r2
            java.lang.String r3 = r2.getStreamingRadioSubType()
            boolean r0 = r0.equalsIgnoreCase(r3)
            if (r0 != 0) goto L24
            int r0 = r2.getRadioStationTypeId()
            com.apple.android.music.model.RadioStation$StationType r2 = com.apple.android.music.model.RadioStation.StationType.Streaming
            int r2 = r2.typeId
            if (r0 != r2) goto L24
            r0 = 1
            goto L25
        L24:
            r0 = r1
        L25:
            java.lang.String r4 = M(r4, r5)
            if (r0 != 0) goto L34
            if (r4 == 0) goto L34
            boolean r4 = r4.isEmpty()
            if (r4 != 0) goto L34
            return r1
        L34:
            r4 = 8
            return r4
    }

    public static java.lang.String O(com.apple.android.music.model.CollectionItemView r1) {
            boolean r0 = r1 instanceof com.apple.android.music.model.RadioShow
            if (r0 == 0) goto L9
            java.lang.String r1 = r1.getDescription()
            return r1
        L9:
            java.lang.String r1 = r1.getSubTitle()
            return r1
    }

    public static float P(com.apple.android.music.model.CollectionItemView r3, boolean r4) {
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
            android.content.res.Resources r0 = r0.getResources()
            int r3 = r3.getContentType()
            r1 = 4
            r2 = 2131165645(0x7f0701cd, float:1.7945513E38)
            if (r3 == r1) goto L24
            r4 = 6
            if (r3 == r4) goto L1c
            float r3 = r0.getDimension(r2)
            return r3
        L1c:
            r3 = 2131165641(0x7f0701c9, float:1.7945505E38)
            float r3 = r0.getDimension(r3)
            return r3
        L24:
            if (r4 == 0) goto L2e
            r3 = 2131165646(0x7f0701ce, float:1.7945515E38)
            float r3 = r0.getDimension(r3)
            return r3
        L2e:
            float r3 = r0.getDimension(r2)
            return r3
    }
}
