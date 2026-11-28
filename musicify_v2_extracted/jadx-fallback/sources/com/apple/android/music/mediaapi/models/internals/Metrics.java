package com.apple.android.music.mediaapi.models.internals;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\bA\b\u0007\u0018\u0000 j2\u00020\u0001:\u0002kjBË\u0002\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b \u0010!B©\u0002\b\u0010\u0012\u0006\u0010\"\u001a\u00020\n\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010$\u001a\u0004\u0018\u00010#¢\u0006\u0004\b \u0010%J'\u0010.\u001a\u00020+2\u0006\u0010&\u001a\u00020\u00002\u0006\u0010(\u001a\u00020'2\u0006\u0010*\u001a\u00020)H\u0001¢\u0006\u0004\b,\u0010-R\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010/\u0012\u0004\b2\u00103\u001a\u0004\b0\u00101R\"\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010/\u0012\u0004\b5\u00103\u001a\u0004\b4\u00101R\"\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010/\u0012\u0004\b7\u00103\u001a\u0004\b6\u00101R\"\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0006\u0010/\u0012\u0004\b9\u00103\u001a\u0004\b8\u00101R\"\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u0010/\u0012\u0004\b;\u00103\u001a\u0004\b:\u00101R\"\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\t\u0010<\u0012\u0004\b?\u00103\u001a\u0004\b=\u0010>R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010@\u001a\u0004\bA\u0010BR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010/\u001a\u0004\bC\u00101R\"\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\r\u0010/\u0012\u0004\bE\u00103\u001a\u0004\bD\u00101R\"\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000e\u0010/\u0012\u0004\bG\u00103\u001a\u0004\bF\u00101R\"\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000f\u0010/\u0012\u0004\bI\u00103\u001a\u0004\bH\u00101R\"\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0010\u0010/\u0012\u0004\bK\u00103\u001a\u0004\bJ\u00101R\"\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0011\u0010/\u0012\u0004\bM\u00103\u001a\u0004\bL\u00101R\"\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0012\u0010/\u0012\u0004\bO\u00103\u001a\u0004\bN\u00101R\"\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0013\u0010/\u0012\u0004\bQ\u00103\u001a\u0004\bP\u00101R\"\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0014\u0010/\u0012\u0004\bS\u00103\u001a\u0004\bR\u00101R\"\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0015\u0010/\u0012\u0004\bU\u00103\u001a\u0004\bT\u00101R\"\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0016\u0010/\u0012\u0004\bW\u00103\u001a\u0004\bV\u00101R\"\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0017\u0010/\u0012\u0004\bY\u00103\u001a\u0004\bX\u00101R\"\u0010\u0018\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0018\u0010/\u0012\u0004\b[\u00103\u001a\u0004\bZ\u00101R\"\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0019\u0010/\u0012\u0004\b]\u00103\u001a\u0004\b\\\u00101R\"\u0010\u001a\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001a\u0010/\u0012\u0004\b_\u00103\u001a\u0004\b^\u00101R\"\u0010\u001b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001b\u0010/\u0012\u0004\ba\u00103\u001a\u0004\b`\u00101R\"\u0010\u001c\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001c\u0010/\u0012\u0004\bc\u00103\u001a\u0004\bb\u00101R\"\u0010\u001d\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001d\u0010/\u0012\u0004\be\u00103\u001a\u0004\bd\u00101R\"\u0010\u001e\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001e\u0010/\u0012\u0004\bg\u00103\u001a\u0004\bf\u00101R\"\u0010\u001f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001f\u0010/\u0012\u0004\bi\u00103\u001a\u0004\bh\u00101¨\u0006l"}, d2 = {"Lcom/apple/android/music/mediaapi/models/internals/Metrics;", "", "", "recoAdditionalData", "platform", "recoEligible", "recoId", "recoAlgoId", "", "recoTimeStamp", "", "moduleType", "dataSetId", "targetId", "marketingItemId", "messageId", "offerDecisionId", "notificationId", "itemId", "eligibilityType", "placementType", "placement", "channelPartner", "idType", "locationId", "locationName", "offerType", "locationIdType", "name", "offerTrialPeriod", "id", "adamId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/models/internals/Metrics;Lek/b;Ldk/e;)V", "write$Self", "Ljava/lang/String;", "getRecoAdditionalData", "()Ljava/lang/String;", "getRecoAdditionalData$annotations", "()V", "getPlatform", "getPlatform$annotations", "getRecoEligible", "getRecoEligible$annotations", "getRecoId", "getRecoId$annotations", "getRecoAlgoId", "getRecoAlgoId$annotations", "Ljava/lang/Long;", "getRecoTimeStamp", "()Ljava/lang/Long;", "getRecoTimeStamp$annotations", "Ljava/lang/Integer;", "getModuleType", "()Ljava/lang/Integer;", "getDataSetId", "getTargetId", "getTargetId$annotations", "getMarketingItemId", "getMarketingItemId$annotations", "getMessageId", "getMessageId$annotations", "getOfferDecisionId", "getOfferDecisionId$annotations", "getNotificationId", "getNotificationId$annotations", "getItemId", "getItemId$annotations", "getEligibilityType", "getEligibilityType$annotations", "getPlacementType", "getPlacementType$annotations", "getPlacement", "getPlacement$annotations", "getChannelPartner", "getChannelPartner$annotations", "getIdType", "getIdType$annotations", "getLocationId", "getLocationId$annotations", "getLocationName", "getLocationName$annotations", "getOfferType", "getOfferType$annotations", "getLocationIdType", "getLocationIdType$annotations", "getName", "getName$annotations", "getOfferTrialPeriod", "getOfferTrialPeriod$annotations", "getId", "getId$annotations", "getAdamId", "getAdamId$annotations", "Companion", "$serializer", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public final class Metrics {
    public static final com.apple.android.music.mediaapi.models.internals.Metrics.Companion Companion = null;
    private final java.lang.String adamId;
    private final java.lang.String channelPartner;
    private final java.lang.String dataSetId;
    private final java.lang.String eligibilityType;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private final java.lang.String f45362id;
    private final java.lang.String idType;
    private final java.lang.String itemId;
    private final java.lang.String locationId;
    private final java.lang.String locationIdType;
    private final java.lang.String locationName;
    private final java.lang.String marketingItemId;
    private final java.lang.String messageId;
    private final java.lang.Integer moduleType;
    private final java.lang.String name;
    private final java.lang.String notificationId;
    private final java.lang.String offerDecisionId;
    private final java.lang.String offerTrialPeriod;
    private final java.lang.String offerType;
    private final java.lang.String placement;
    private final java.lang.String placementType;
    private final java.lang.String platform;
    private final java.lang.String recoAdditionalData;
    private final java.lang.String recoAlgoId;
    private final java.lang.String recoEligible;
    private final java.lang.String recoId;
    private final java.lang.Long recoTimeStamp;
    private final java.lang.String targetId;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/mediaapi/models/internals/Metrics$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/internals/Metrics;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public final p044bk.c<com.apple.android.music.mediaapi.models.internals.Metrics> serializer() {
                r0 = this;
                com.apple.android.music.mediaapi.models.internals.Metrics$$serializer r0 = com.apple.android.music.mediaapi.models.internals.Metrics$$serializer.INSTANCE
                return r0
        }
    }

    static {
            com.apple.android.music.mediaapi.models.internals.Metrics$Companion r0 = new com.apple.android.music.mediaapi.models.internals.Metrics$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.mediaapi.models.internals.Metrics.Companion = r0
            return
    }

    public Metrics() {
            r30 = this;
            r28 = 134217727(0x7ffffff, float:3.8518597E-34)
            r29 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            r27 = 0
            r0 = r30
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29)
            return
    }

    public /* synthetic */ Metrics(int r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, java.lang.String r7, java.lang.String r8, java.lang.Long r9, java.lang.Integer r10, java.lang.String r11, java.lang.String r12, java.lang.String r13, java.lang.String r14, java.lang.String r15, java.lang.String r16, java.lang.String r17, java.lang.String r18, java.lang.String r19, java.lang.String r20, java.lang.String r21, java.lang.String r22, java.lang.String r23, java.lang.String r24, java.lang.String r25, java.lang.String r26, java.lang.String r27, java.lang.String r28, java.lang.String r29, java.lang.String r30, fk.k0 r31) {
            r2 = this;
            r2.<init>()
            r0 = r3 & 1
            r1 = 0
            if (r0 != 0) goto Lb
            r2.recoAdditionalData = r1
            goto Ld
        Lb:
            r2.recoAdditionalData = r4
        Ld:
            r4 = r3 & 2
            if (r4 != 0) goto L14
            r2.platform = r1
            goto L16
        L14:
            r2.platform = r5
        L16:
            r4 = r3 & 4
            if (r4 != 0) goto L1d
            r2.recoEligible = r1
            goto L1f
        L1d:
            r2.recoEligible = r6
        L1f:
            r4 = r3 & 8
            if (r4 != 0) goto L26
            r2.recoId = r1
            goto L28
        L26:
            r2.recoId = r7
        L28:
            r4 = r3 & 16
            if (r4 != 0) goto L2f
            r2.recoAlgoId = r1
            goto L31
        L2f:
            r2.recoAlgoId = r8
        L31:
            r4 = r3 & 32
            if (r4 != 0) goto L38
            r2.recoTimeStamp = r1
            goto L3a
        L38:
            r2.recoTimeStamp = r9
        L3a:
            r4 = r3 & 64
            if (r4 != 0) goto L41
            r2.moduleType = r1
            goto L43
        L41:
            r2.moduleType = r10
        L43:
            r4 = r3 & 128(0x80, float:1.8E-43)
            if (r4 != 0) goto L4a
            r2.dataSetId = r1
            goto L4c
        L4a:
            r2.dataSetId = r11
        L4c:
            r4 = r3 & 256(0x100, float:3.59E-43)
            if (r4 != 0) goto L53
            r2.targetId = r1
            goto L55
        L53:
            r2.targetId = r12
        L55:
            r4 = r3 & 512(0x200, float:7.17E-43)
            if (r4 != 0) goto L5c
            r2.marketingItemId = r1
            goto L5e
        L5c:
            r2.marketingItemId = r13
        L5e:
            r4 = r3 & 1024(0x400, float:1.435E-42)
            if (r4 != 0) goto L65
            r2.messageId = r1
            goto L67
        L65:
            r2.messageId = r14
        L67:
            r4 = r3 & 2048(0x800, float:2.87E-42)
            if (r4 != 0) goto L6e
            r2.offerDecisionId = r1
            goto L70
        L6e:
            r2.offerDecisionId = r15
        L70:
            r4 = r3 & 4096(0x1000, float:5.74E-42)
            if (r4 != 0) goto L77
            r2.notificationId = r1
            goto L7b
        L77:
            r4 = r16
            r2.notificationId = r4
        L7b:
            r4 = r3 & 8192(0x2000, float:1.148E-41)
            if (r4 != 0) goto L82
            r2.itemId = r1
            goto L86
        L82:
            r4 = r17
            r2.itemId = r4
        L86:
            r4 = r3 & 16384(0x4000, float:2.2959E-41)
            if (r4 != 0) goto L8d
            r2.eligibilityType = r1
            goto L91
        L8d:
            r4 = r18
            r2.eligibilityType = r4
        L91:
            r4 = 32768(0x8000, float:4.5918E-41)
            r4 = r4 & r3
            if (r4 != 0) goto L9a
            r2.placementType = r1
            goto L9e
        L9a:
            r4 = r19
            r2.placementType = r4
        L9e:
            r4 = 65536(0x10000, float:9.1835E-41)
            r4 = r4 & r3
            if (r4 != 0) goto La6
            r2.placement = r1
            goto Laa
        La6:
            r4 = r20
            r2.placement = r4
        Laa:
            r4 = 131072(0x20000, float:1.83671E-40)
            r4 = r4 & r3
            if (r4 != 0) goto Lb2
            r2.channelPartner = r1
            goto Lb6
        Lb2:
            r4 = r21
            r2.channelPartner = r4
        Lb6:
            r4 = 262144(0x40000, float:3.67342E-40)
            r4 = r4 & r3
            if (r4 != 0) goto Lbe
            r2.idType = r1
            goto Lc2
        Lbe:
            r4 = r22
            r2.idType = r4
        Lc2:
            r4 = 524288(0x80000, float:7.34684E-40)
            r4 = r4 & r3
            if (r4 != 0) goto Lca
            r2.locationId = r1
            goto Lce
        Lca:
            r4 = r23
            r2.locationId = r4
        Lce:
            r4 = 1048576(0x100000, float:1.469368E-39)
            r4 = r4 & r3
            if (r4 != 0) goto Ld6
            r2.locationName = r1
            goto Lda
        Ld6:
            r4 = r24
            r2.locationName = r4
        Lda:
            r4 = 2097152(0x200000, float:2.938736E-39)
            r4 = r4 & r3
            if (r4 != 0) goto Le2
            r2.offerType = r1
            goto Le6
        Le2:
            r4 = r25
            r2.offerType = r4
        Le6:
            r4 = 4194304(0x400000, float:5.877472E-39)
            r4 = r4 & r3
            if (r4 != 0) goto Lee
            r2.locationIdType = r1
            goto Lf2
        Lee:
            r4 = r26
            r2.locationIdType = r4
        Lf2:
            r4 = 8388608(0x800000, float:1.1754944E-38)
            r4 = r4 & r3
            if (r4 != 0) goto Lfa
            r2.name = r1
            goto Lfe
        Lfa:
            r4 = r27
            r2.name = r4
        Lfe:
            r4 = 16777216(0x1000000, float:2.3509887E-38)
            r4 = r4 & r3
            if (r4 != 0) goto L106
            r2.offerTrialPeriod = r1
            goto L10a
        L106:
            r4 = r28
            r2.offerTrialPeriod = r4
        L10a:
            r4 = 33554432(0x2000000, float:9.403955E-38)
            r4 = r4 & r3
            if (r4 != 0) goto L112
            r2.f45362id = r1
            goto L116
        L112:
            r4 = r29
            r2.f45362id = r4
        L116:
            r4 = 67108864(0x4000000, float:1.5046328E-36)
            r3 = r3 & r4
            if (r3 != 0) goto L11e
            r2.adamId = r1
            return
        L11e:
            r3 = r30
            r2.adamId = r3
            return
    }

    public Metrics(java.lang.String r1, java.lang.String r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, java.lang.Long r6, java.lang.Integer r7, java.lang.String r8, java.lang.String r9, java.lang.String r10, java.lang.String r11, java.lang.String r12, java.lang.String r13, java.lang.String r14, java.lang.String r15, java.lang.String r16, java.lang.String r17, java.lang.String r18, java.lang.String r19, java.lang.String r20, java.lang.String r21, java.lang.String r22, java.lang.String r23, java.lang.String r24, java.lang.String r25, java.lang.String r26, java.lang.String r27) {
            r0 = this;
            r0.<init>()
            r0.recoAdditionalData = r1
            r0.platform = r2
            r0.recoEligible = r3
            r0.recoId = r4
            r0.recoAlgoId = r5
            r0.recoTimeStamp = r6
            r0.moduleType = r7
            r0.dataSetId = r8
            r0.targetId = r9
            r0.marketingItemId = r10
            r0.messageId = r11
            r0.offerDecisionId = r12
            r0.notificationId = r13
            r0.itemId = r14
            r0.eligibilityType = r15
            r1 = r16
            r0.placementType = r1
            r1 = r17
            r0.placement = r1
            r1 = r18
            r0.channelPartner = r1
            r1 = r19
            r0.idType = r1
            r1 = r20
            r0.locationId = r1
            r1 = r21
            r0.locationName = r1
            r1 = r22
            r0.offerType = r1
            r1 = r23
            r0.locationIdType = r1
            r1 = r24
            r0.name = r1
            r1 = r25
            r0.offerTrialPeriod = r1
            r1 = r26
            r0.f45362id = r1
            r1 = r27
            r0.adamId = r1
            return
    }

    public /* synthetic */ Metrics(java.lang.String r29, java.lang.String r30, java.lang.String r31, java.lang.String r32, java.lang.String r33, java.lang.Long r34, java.lang.Integer r35, java.lang.String r36, java.lang.String r37, java.lang.String r38, java.lang.String r39, java.lang.String r40, java.lang.String r41, java.lang.String r42, java.lang.String r43, java.lang.String r44, java.lang.String r45, java.lang.String r46, java.lang.String r47, java.lang.String r48, java.lang.String r49, java.lang.String r50, java.lang.String r51, java.lang.String r52, java.lang.String r53, java.lang.String r54, java.lang.String r55, int r56, kotlin.jvm.internal.C5263g r57) {
            r28 = this;
            r0 = r56
            r1 = r0 & 1
            if (r1 == 0) goto L8
            r1 = 0
            goto La
        L8:
            r1 = r29
        La:
            r3 = r0 & 2
            if (r3 == 0) goto L10
            r3 = 0
            goto L12
        L10:
            r3 = r30
        L12:
            r4 = r0 & 4
            if (r4 == 0) goto L18
            r4 = 0
            goto L1a
        L18:
            r4 = r31
        L1a:
            r5 = r0 & 8
            if (r5 == 0) goto L20
            r5 = 0
            goto L22
        L20:
            r5 = r32
        L22:
            r6 = r0 & 16
            if (r6 == 0) goto L28
            r6 = 0
            goto L2a
        L28:
            r6 = r33
        L2a:
            r7 = r0 & 32
            if (r7 == 0) goto L30
            r7 = 0
            goto L32
        L30:
            r7 = r34
        L32:
            r8 = r0 & 64
            if (r8 == 0) goto L38
            r8 = 0
            goto L3a
        L38:
            r8 = r35
        L3a:
            r9 = r0 & 128(0x80, float:1.8E-43)
            if (r9 == 0) goto L40
            r9 = 0
            goto L42
        L40:
            r9 = r36
        L42:
            r10 = r0 & 256(0x100, float:3.59E-43)
            if (r10 == 0) goto L48
            r10 = 0
            goto L4a
        L48:
            r10 = r37
        L4a:
            r11 = r0 & 512(0x200, float:7.17E-43)
            if (r11 == 0) goto L50
            r11 = 0
            goto L52
        L50:
            r11 = r38
        L52:
            r12 = r0 & 1024(0x400, float:1.435E-42)
            if (r12 == 0) goto L58
            r12 = 0
            goto L5a
        L58:
            r12 = r39
        L5a:
            r13 = r0 & 2048(0x800, float:2.87E-42)
            if (r13 == 0) goto L60
            r13 = 0
            goto L62
        L60:
            r13 = r40
        L62:
            r14 = r0 & 4096(0x1000, float:5.74E-42)
            if (r14 == 0) goto L68
            r14 = 0
            goto L6a
        L68:
            r14 = r41
        L6a:
            r15 = r0 & 8192(0x2000, float:1.148E-41)
            if (r15 == 0) goto L70
            r15 = 0
            goto L72
        L70:
            r15 = r42
        L72:
            r2 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r2 == 0) goto L78
            r2 = 0
            goto L7a
        L78:
            r2 = r43
        L7a:
            r16 = 32768(0x8000, float:4.5918E-41)
            r16 = r0 & r16
            if (r16 == 0) goto L84
            r16 = 0
            goto L86
        L84:
            r16 = r44
        L86:
            r17 = 65536(0x10000, float:9.1835E-41)
            r17 = r0 & r17
            if (r17 == 0) goto L8f
            r17 = 0
            goto L91
        L8f:
            r17 = r45
        L91:
            r18 = 131072(0x20000, float:1.83671E-40)
            r18 = r0 & r18
            if (r18 == 0) goto L9a
            r18 = 0
            goto L9c
        L9a:
            r18 = r46
        L9c:
            r19 = 262144(0x40000, float:3.67342E-40)
            r19 = r0 & r19
            if (r19 == 0) goto La5
            r19 = 0
            goto La7
        La5:
            r19 = r47
        La7:
            r20 = 524288(0x80000, float:7.34684E-40)
            r20 = r0 & r20
            if (r20 == 0) goto Lb0
            r20 = 0
            goto Lb2
        Lb0:
            r20 = r48
        Lb2:
            r21 = 1048576(0x100000, float:1.469368E-39)
            r21 = r0 & r21
            if (r21 == 0) goto Lbb
            r21 = 0
            goto Lbd
        Lbb:
            r21 = r49
        Lbd:
            r22 = 2097152(0x200000, float:2.938736E-39)
            r22 = r0 & r22
            if (r22 == 0) goto Lc6
            r22 = 0
            goto Lc8
        Lc6:
            r22 = r50
        Lc8:
            r23 = 4194304(0x400000, float:5.877472E-39)
            r23 = r0 & r23
            if (r23 == 0) goto Ld1
            r23 = 0
            goto Ld3
        Ld1:
            r23 = r51
        Ld3:
            r24 = 8388608(0x800000, float:1.1754944E-38)
            r24 = r0 & r24
            if (r24 == 0) goto Ldc
            r24 = 0
            goto Lde
        Ldc:
            r24 = r52
        Lde:
            r25 = 16777216(0x1000000, float:2.3509887E-38)
            r25 = r0 & r25
            if (r25 == 0) goto Le7
            r25 = 0
            goto Le9
        Le7:
            r25 = r53
        Le9:
            r26 = 33554432(0x2000000, float:9.403955E-38)
            r26 = r0 & r26
            if (r26 == 0) goto Lf2
            r26 = 0
            goto Lf4
        Lf2:
            r26 = r54
        Lf4:
            r27 = 67108864(0x4000000, float:1.5046328E-36)
            r0 = r0 & r27
            if (r0 == 0) goto L133
            r56 = 0
        Lfc:
            r29 = r28
            r30 = r1
            r44 = r2
            r31 = r3
            r32 = r4
            r33 = r5
            r34 = r6
            r35 = r7
            r36 = r8
            r37 = r9
            r38 = r10
            r39 = r11
            r40 = r12
            r41 = r13
            r42 = r14
            r43 = r15
            r45 = r16
            r46 = r17
            r47 = r18
            r48 = r19
            r49 = r20
            r50 = r21
            r51 = r22
            r52 = r23
            r53 = r24
            r54 = r25
            r55 = r26
            goto L136
        L133:
            r56 = r55
            goto Lfc
        L136:
            r29.<init>(r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52, r53, r54, r55, r56)
            return
    }

    public static /* synthetic */ void getAdamId$annotations() {
            return
    }

    public static /* synthetic */ void getChannelPartner$annotations() {
            return
    }

    public static /* synthetic */ void getEligibilityType$annotations() {
            return
    }

    public static /* synthetic */ void getId$annotations() {
            return
    }

    public static /* synthetic */ void getIdType$annotations() {
            return
    }

    public static /* synthetic */ void getItemId$annotations() {
            return
    }

    public static /* synthetic */ void getLocationId$annotations() {
            return
    }

    public static /* synthetic */ void getLocationIdType$annotations() {
            return
    }

    public static /* synthetic */ void getLocationName$annotations() {
            return
    }

    public static /* synthetic */ void getMarketingItemId$annotations() {
            return
    }

    public static /* synthetic */ void getMessageId$annotations() {
            return
    }

    public static /* synthetic */ void getName$annotations() {
            return
    }

    public static /* synthetic */ void getNotificationId$annotations() {
            return
    }

    public static /* synthetic */ void getOfferDecisionId$annotations() {
            return
    }

    public static /* synthetic */ void getOfferTrialPeriod$annotations() {
            return
    }

    public static /* synthetic */ void getOfferType$annotations() {
            return
    }

    public static /* synthetic */ void getPlacement$annotations() {
            return
    }

    public static /* synthetic */ void getPlacementType$annotations() {
            return
    }

    public static /* synthetic */ void getPlatform$annotations() {
            return
    }

    public static /* synthetic */ void getRecoAdditionalData$annotations() {
            return
    }

    public static /* synthetic */ void getRecoAlgoId$annotations() {
            return
    }

    public static /* synthetic */ void getRecoEligible$annotations() {
            return
    }

    public static /* synthetic */ void getRecoId$annotations() {
            return
    }

    public static /* synthetic */ void getRecoTimeStamp$annotations() {
            return
    }

    public static /* synthetic */ void getTargetId$annotations() {
            return
    }

    public static final /* synthetic */ void write$Self$SV_MediaApi_release(com.apple.android.music.mediaapi.models.internals.Metrics r3, ek.b r4, p088dk.e r5) {
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L7
            goto Lb
        L7:
            java.lang.String r0 = r3.recoAdditionalData
            if (r0 == 0) goto L13
        Lb:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r3.recoAdditionalData
            r2 = 0
            r4.Z(r5, r2, r0, r1)
        L13:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L1a
            goto L1e
        L1a:
            java.lang.String r0 = r3.platform
            if (r0 == 0) goto L26
        L1e:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r3.platform
            r2 = 1
            r4.Z(r5, r2, r0, r1)
        L26:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L2d
            goto L31
        L2d:
            java.lang.String r0 = r3.recoEligible
            if (r0 == 0) goto L39
        L31:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r3.recoEligible
            r2 = 2
            r4.Z(r5, r2, r0, r1)
        L39:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L40
            goto L44
        L40:
            java.lang.String r0 = r3.recoId
            if (r0 == 0) goto L4c
        L44:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r3.recoId
            r2 = 3
            r4.Z(r5, r2, r0, r1)
        L4c:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L53
            goto L57
        L53:
            java.lang.String r0 = r3.recoAlgoId
            if (r0 == 0) goto L5f
        L57:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r3.recoAlgoId
            r2 = 4
            r4.Z(r5, r2, r0, r1)
        L5f:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L66
            goto L6a
        L66:
            java.lang.Long r0 = r3.recoTimeStamp
            if (r0 == 0) goto L72
        L6a:
            fk.S r0 = fk.S.f58280a
            java.lang.Long r1 = r3.recoTimeStamp
            r2 = 5
            r4.Z(r5, r2, r0, r1)
        L72:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L79
            goto L7d
        L79:
            java.lang.Integer r0 = r3.moduleType
            if (r0 == 0) goto L85
        L7d:
            fk.J r0 = fk.J.f58272a
            java.lang.Integer r1 = r3.moduleType
            r2 = 6
            r4.Z(r5, r2, r0, r1)
        L85:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L8c
            goto L90
        L8c:
            java.lang.String r0 = r3.dataSetId
            if (r0 == 0) goto L98
        L90:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r3.dataSetId
            r2 = 7
            r4.Z(r5, r2, r0, r1)
        L98:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L9f
            goto La3
        L9f:
            java.lang.String r0 = r3.targetId
            if (r0 == 0) goto Lac
        La3:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r3.targetId
            r2 = 8
            r4.Z(r5, r2, r0, r1)
        Lac:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto Lb3
            goto Lb7
        Lb3:
            java.lang.String r0 = r3.marketingItemId
            if (r0 == 0) goto Lc0
        Lb7:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r3.marketingItemId
            r2 = 9
            r4.Z(r5, r2, r0, r1)
        Lc0:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto Lc7
            goto Lcb
        Lc7:
            java.lang.String r0 = r3.messageId
            if (r0 == 0) goto Ld4
        Lcb:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r3.messageId
            r2 = 10
            r4.Z(r5, r2, r0, r1)
        Ld4:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto Ldb
            goto Ldf
        Ldb:
            java.lang.String r0 = r3.offerDecisionId
            if (r0 == 0) goto Le8
        Ldf:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r3.offerDecisionId
            r2 = 11
            r4.Z(r5, r2, r0, r1)
        Le8:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto Lef
            goto Lf3
        Lef:
            java.lang.String r0 = r3.notificationId
            if (r0 == 0) goto Lfc
        Lf3:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r3.notificationId
            r2 = 12
            r4.Z(r5, r2, r0, r1)
        Lfc:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L103
            goto L107
        L103:
            java.lang.String r0 = r3.itemId
            if (r0 == 0) goto L110
        L107:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r3.itemId
            r2 = 13
            r4.Z(r5, r2, r0, r1)
        L110:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L117
            goto L11b
        L117:
            java.lang.String r0 = r3.eligibilityType
            if (r0 == 0) goto L124
        L11b:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r3.eligibilityType
            r2 = 14
            r4.Z(r5, r2, r0, r1)
        L124:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L12b
            goto L12f
        L12b:
            java.lang.String r0 = r3.placementType
            if (r0 == 0) goto L138
        L12f:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r3.placementType
            r2 = 15
            r4.Z(r5, r2, r0, r1)
        L138:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L13f
            goto L143
        L13f:
            java.lang.String r0 = r3.placement
            if (r0 == 0) goto L14c
        L143:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r3.placement
            r2 = 16
            r4.Z(r5, r2, r0, r1)
        L14c:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L153
            goto L157
        L153:
            java.lang.String r0 = r3.channelPartner
            if (r0 == 0) goto L160
        L157:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r3.channelPartner
            r2 = 17
            r4.Z(r5, r2, r0, r1)
        L160:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L167
            goto L16b
        L167:
            java.lang.String r0 = r3.idType
            if (r0 == 0) goto L174
        L16b:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r3.idType
            r2 = 18
            r4.Z(r5, r2, r0, r1)
        L174:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L17b
            goto L17f
        L17b:
            java.lang.String r0 = r3.locationId
            if (r0 == 0) goto L188
        L17f:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r3.locationId
            r2 = 19
            r4.Z(r5, r2, r0, r1)
        L188:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L18f
            goto L193
        L18f:
            java.lang.String r0 = r3.locationName
            if (r0 == 0) goto L19c
        L193:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r3.locationName
            r2 = 20
            r4.Z(r5, r2, r0, r1)
        L19c:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L1a3
            goto L1a7
        L1a3:
            java.lang.String r0 = r3.offerType
            if (r0 == 0) goto L1b0
        L1a7:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r3.offerType
            r2 = 21
            r4.Z(r5, r2, r0, r1)
        L1b0:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L1b7
            goto L1bb
        L1b7:
            java.lang.String r0 = r3.locationIdType
            if (r0 == 0) goto L1c4
        L1bb:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r3.locationIdType
            r2 = 22
            r4.Z(r5, r2, r0, r1)
        L1c4:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L1cb
            goto L1cf
        L1cb:
            java.lang.String r0 = r3.name
            if (r0 == 0) goto L1d8
        L1cf:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r3.name
            r2 = 23
            r4.Z(r5, r2, r0, r1)
        L1d8:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L1df
            goto L1e3
        L1df:
            java.lang.String r0 = r3.offerTrialPeriod
            if (r0 == 0) goto L1ec
        L1e3:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r3.offerTrialPeriod
            r2 = 24
            r4.Z(r5, r2, r0, r1)
        L1ec:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L1f3
            goto L1f7
        L1f3:
            java.lang.String r0 = r3.f45362id
            if (r0 == 0) goto L200
        L1f7:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r3.f45362id
            r2 = 25
            r4.Z(r5, r2, r0, r1)
        L200:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L207
            goto L20b
        L207:
            java.lang.String r0 = r3.adamId
            if (r0 == 0) goto L214
        L20b:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r3 = r3.adamId
            r1 = 26
            r4.Z(r5, r1, r0, r3)
        L214:
            return
    }

    public final java.lang.String getAdamId() {
            r0 = this;
            java.lang.String r0 = r0.adamId
            return r0
    }

    public final java.lang.String getChannelPartner() {
            r0 = this;
            java.lang.String r0 = r0.channelPartner
            return r0
    }

    public final java.lang.String getDataSetId() {
            r0 = this;
            java.lang.String r0 = r0.dataSetId
            return r0
    }

    public final java.lang.String getEligibilityType() {
            r0 = this;
            java.lang.String r0 = r0.eligibilityType
            return r0
    }

    public final java.lang.String getId() {
            r0 = this;
            java.lang.String r0 = r0.f45362id
            return r0
    }

    public final java.lang.String getIdType() {
            r0 = this;
            java.lang.String r0 = r0.idType
            return r0
    }

    public final java.lang.String getItemId() {
            r0 = this;
            java.lang.String r0 = r0.itemId
            return r0
    }

    public final java.lang.String getLocationId() {
            r0 = this;
            java.lang.String r0 = r0.locationId
            return r0
    }

    public final java.lang.String getLocationIdType() {
            r0 = this;
            java.lang.String r0 = r0.locationIdType
            return r0
    }

    public final java.lang.String getLocationName() {
            r0 = this;
            java.lang.String r0 = r0.locationName
            return r0
    }

    public final java.lang.String getMarketingItemId() {
            r0 = this;
            java.lang.String r0 = r0.marketingItemId
            return r0
    }

    public final java.lang.String getMessageId() {
            r0 = this;
            java.lang.String r0 = r0.messageId
            return r0
    }

    public final java.lang.Integer getModuleType() {
            r0 = this;
            java.lang.Integer r0 = r0.moduleType
            return r0
    }

    public final java.lang.String getName() {
            r0 = this;
            java.lang.String r0 = r0.name
            return r0
    }

    public final java.lang.String getNotificationId() {
            r0 = this;
            java.lang.String r0 = r0.notificationId
            return r0
    }

    public final java.lang.String getOfferDecisionId() {
            r0 = this;
            java.lang.String r0 = r0.offerDecisionId
            return r0
    }

    public final java.lang.String getOfferTrialPeriod() {
            r0 = this;
            java.lang.String r0 = r0.offerTrialPeriod
            return r0
    }

    public final java.lang.String getOfferType() {
            r0 = this;
            java.lang.String r0 = r0.offerType
            return r0
    }

    public final java.lang.String getPlacement() {
            r0 = this;
            java.lang.String r0 = r0.placement
            return r0
    }

    public final java.lang.String getPlacementType() {
            r0 = this;
            java.lang.String r0 = r0.placementType
            return r0
    }

    public final java.lang.String getPlatform() {
            r0 = this;
            java.lang.String r0 = r0.platform
            return r0
    }

    public final java.lang.String getRecoAdditionalData() {
            r0 = this;
            java.lang.String r0 = r0.recoAdditionalData
            return r0
    }

    public final java.lang.String getRecoAlgoId() {
            r0 = this;
            java.lang.String r0 = r0.recoAlgoId
            return r0
    }

    public final java.lang.String getRecoEligible() {
            r0 = this;
            java.lang.String r0 = r0.recoEligible
            return r0
    }

    public final java.lang.String getRecoId() {
            r0 = this;
            java.lang.String r0 = r0.recoId
            return r0
    }

    public final java.lang.Long getRecoTimeStamp() {
            r0 = this;
            java.lang.Long r0 = r0.recoTimeStamp
            return r0
    }

    public final java.lang.String getTargetId() {
            r0 = this;
            java.lang.String r0 = r0.targetId
            return r0
    }
}
