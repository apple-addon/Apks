package com.apple.android.music.mediaapi.models.internals;

import com.apple.android.music.playback.util.PlayerConstants;
import com.google.android.exoplayer2.C16311C;
import dk.InterfaceC18177e;
import fk.C18521J;
import fk.C18529S;
import fk.C18558k0;
import fk.C18566o0;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;
import p627ek.InterfaceC18339b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\bA\b\u0007\u0018\u0000 j2\u00020\u0001:\u0002kjBË\u0002\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b \u0010!B©\u0002\b\u0010\u0012\u0006\u0010\"\u001a\u00020\n\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010$\u001a\u0004\u0018\u00010#¢\u0006\u0004\b \u0010%J'\u0010.\u001a\u00020+2\u0006\u0010&\u001a\u00020\u00002\u0006\u0010(\u001a\u00020'2\u0006\u0010*\u001a\u00020)H\u0001¢\u0006\u0004\b,\u0010-R\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010/\u0012\u0004\b2\u00103\u001a\u0004\b0\u00101R\"\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010/\u0012\u0004\b5\u00103\u001a\u0004\b4\u00101R\"\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010/\u0012\u0004\b7\u00103\u001a\u0004\b6\u00101R\"\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0006\u0010/\u0012\u0004\b9\u00103\u001a\u0004\b8\u00101R\"\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u0010/\u0012\u0004\b;\u00103\u001a\u0004\b:\u00101R\"\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\t\u0010<\u0012\u0004\b?\u00103\u001a\u0004\b=\u0010>R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010@\u001a\u0004\bA\u0010BR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010/\u001a\u0004\bC\u00101R\"\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\r\u0010/\u0012\u0004\bE\u00103\u001a\u0004\bD\u00101R\"\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000e\u0010/\u0012\u0004\bG\u00103\u001a\u0004\bF\u00101R\"\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000f\u0010/\u0012\u0004\bI\u00103\u001a\u0004\bH\u00101R\"\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0010\u0010/\u0012\u0004\bK\u00103\u001a\u0004\bJ\u00101R\"\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0011\u0010/\u0012\u0004\bM\u00103\u001a\u0004\bL\u00101R\"\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0012\u0010/\u0012\u0004\bO\u00103\u001a\u0004\bN\u00101R\"\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0013\u0010/\u0012\u0004\bQ\u00103\u001a\u0004\bP\u00101R\"\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0014\u0010/\u0012\u0004\bS\u00103\u001a\u0004\bR\u00101R\"\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0015\u0010/\u0012\u0004\bU\u00103\u001a\u0004\bT\u00101R\"\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0016\u0010/\u0012\u0004\bW\u00103\u001a\u0004\bV\u00101R\"\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0017\u0010/\u0012\u0004\bY\u00103\u001a\u0004\bX\u00101R\"\u0010\u0018\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0018\u0010/\u0012\u0004\b[\u00103\u001a\u0004\bZ\u00101R\"\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0019\u0010/\u0012\u0004\b]\u00103\u001a\u0004\b\\\u00101R\"\u0010\u001a\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001a\u0010/\u0012\u0004\b_\u00103\u001a\u0004\b^\u00101R\"\u0010\u001b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001b\u0010/\u0012\u0004\ba\u00103\u001a\u0004\b`\u00101R\"\u0010\u001c\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001c\u0010/\u0012\u0004\bc\u00103\u001a\u0004\bb\u00101R\"\u0010\u001d\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001d\u0010/\u0012\u0004\be\u00103\u001a\u0004\bd\u00101R\"\u0010\u001e\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001e\u0010/\u0012\u0004\bg\u00103\u001a\u0004\bf\u00101R\"\u0010\u001f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001f\u0010/\u0012\u0004\bi\u00103\u001a\u0004\bh\u00101¨\u0006l"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/internals/Metrics;", "", "", "recoAdditionalData", "platform", "recoEligible", "recoId", "recoAlgoId", "", "recoTimeStamp", "", "moduleType", "dataSetId", "targetId", "marketingItemId", "messageId", "offerDecisionId", "notificationId", PlayerConstants.KEY_ITEMID, "eligibilityType", "placementType", "placement", "channelPartner", "idType", "locationId", "locationName", "offerType", "locationIdType", "name", "offerTrialPeriod", "id", "adamId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/models/internals/Metrics;Lek/b;Ldk/e;)V", "write$Self", "Ljava/lang/String;", "getRecoAdditionalData", "()Ljava/lang/String;", "getRecoAdditionalData$annotations", "()V", "getPlatform", "getPlatform$annotations", "getRecoEligible", "getRecoEligible$annotations", "getRecoId", "getRecoId$annotations", "getRecoAlgoId", "getRecoAlgoId$annotations", "Ljava/lang/Long;", "getRecoTimeStamp", "()Ljava/lang/Long;", "getRecoTimeStamp$annotations", "Ljava/lang/Integer;", "getModuleType", "()Ljava/lang/Integer;", "getDataSetId", "getTargetId", "getTargetId$annotations", "getMarketingItemId", "getMarketingItemId$annotations", "getMessageId", "getMessageId$annotations", "getOfferDecisionId", "getOfferDecisionId$annotations", "getNotificationId", "getNotificationId$annotations", "getItemId", "getItemId$annotations", "getEligibilityType", "getEligibilityType$annotations", "getPlacementType", "getPlacementType$annotations", "getPlacement", "getPlacement$annotations", "getChannelPartner", "getChannelPartner$annotations", "getIdType", "getIdType$annotations", "getLocationId", "getLocationId$annotations", "getLocationName", "getLocationName$annotations", "getOfferType", "getOfferType$annotations", "getLocationIdType", "getLocationIdType$annotations", "getName", "getName$annotations", "getOfferTrialPeriod", "getOfferTrialPeriod$annotations", "getId", "getId$annotations", "getAdamId", "getAdamId$annotations", "Companion", "$serializer", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h
public final class Metrics {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String adamId;
    private final String channelPartner;
    private final String dataSetId;
    private final String eligibilityType;
    private final String id;
    private final String idType;
    private final String itemId;
    private final String locationId;
    private final String locationIdType;
    private final String locationName;
    private final String marketingItemId;
    private final String messageId;
    private final Integer moduleType;
    private final String name;
    private final String notificationId;
    private final String offerDecisionId;
    private final String offerTrialPeriod;
    private final String offerType;
    private final String placement;
    private final String placementType;
    private final String platform;
    private final String recoAdditionalData;
    private final String recoAlgoId;
    private final String recoEligible;
    private final String recoId;
    private final Long recoTimeStamp;
    private final String targetId;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/internals/Metrics$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/internals/Metrics;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC10091c<Metrics> serializer() {
            return Metrics$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }
    }

    public Metrics() {
        this((String) null, (String) null, (String) null, (String) null, (String) null, (Long) null, (Integer) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 134217727, (C19976g) null);
    }

    public static final /* synthetic */ void write$Self$SV_MediaApi_release(Metrics self, InterfaceC18339b output, InterfaceC18177e serialDesc) {
        if (output.mo24452u0(serialDesc) || self.recoAdditionalData != null) {
            output.mo3434Z(serialDesc, 0, C18566o0.f59891a, self.recoAdditionalData);
        }
        if (output.mo24452u0(serialDesc) || self.platform != null) {
            output.mo3434Z(serialDesc, 1, C18566o0.f59891a, self.platform);
        }
        if (output.mo24452u0(serialDesc) || self.recoEligible != null) {
            output.mo3434Z(serialDesc, 2, C18566o0.f59891a, self.recoEligible);
        }
        if (output.mo24452u0(serialDesc) || self.recoId != null) {
            output.mo3434Z(serialDesc, 3, C18566o0.f59891a, self.recoId);
        }
        if (output.mo24452u0(serialDesc) || self.recoAlgoId != null) {
            output.mo3434Z(serialDesc, 4, C18566o0.f59891a, self.recoAlgoId);
        }
        if (output.mo24452u0(serialDesc) || self.recoTimeStamp != null) {
            output.mo3434Z(serialDesc, 5, C18529S.f59830a, self.recoTimeStamp);
        }
        if (output.mo24452u0(serialDesc) || self.moduleType != null) {
            output.mo3434Z(serialDesc, 6, C18521J.f59822a, self.moduleType);
        }
        if (output.mo24452u0(serialDesc) || self.dataSetId != null) {
            output.mo3434Z(serialDesc, 7, C18566o0.f59891a, self.dataSetId);
        }
        if (output.mo24452u0(serialDesc) || self.targetId != null) {
            output.mo3434Z(serialDesc, 8, C18566o0.f59891a, self.targetId);
        }
        if (output.mo24452u0(serialDesc) || self.marketingItemId != null) {
            output.mo3434Z(serialDesc, 9, C18566o0.f59891a, self.marketingItemId);
        }
        if (output.mo24452u0(serialDesc) || self.messageId != null) {
            output.mo3434Z(serialDesc, 10, C18566o0.f59891a, self.messageId);
        }
        if (output.mo24452u0(serialDesc) || self.offerDecisionId != null) {
            output.mo3434Z(serialDesc, 11, C18566o0.f59891a, self.offerDecisionId);
        }
        if (output.mo24452u0(serialDesc) || self.notificationId != null) {
            output.mo3434Z(serialDesc, 12, C18566o0.f59891a, self.notificationId);
        }
        if (output.mo24452u0(serialDesc) || self.itemId != null) {
            output.mo3434Z(serialDesc, 13, C18566o0.f59891a, self.itemId);
        }
        if (output.mo24452u0(serialDesc) || self.eligibilityType != null) {
            output.mo3434Z(serialDesc, 14, C18566o0.f59891a, self.eligibilityType);
        }
        if (output.mo24452u0(serialDesc) || self.placementType != null) {
            output.mo3434Z(serialDesc, 15, C18566o0.f59891a, self.placementType);
        }
        if (output.mo24452u0(serialDesc) || self.placement != null) {
            output.mo3434Z(serialDesc, 16, C18566o0.f59891a, self.placement);
        }
        if (output.mo24452u0(serialDesc) || self.channelPartner != null) {
            output.mo3434Z(serialDesc, 17, C18566o0.f59891a, self.channelPartner);
        }
        if (output.mo24452u0(serialDesc) || self.idType != null) {
            output.mo3434Z(serialDesc, 18, C18566o0.f59891a, self.idType);
        }
        if (output.mo24452u0(serialDesc) || self.locationId != null) {
            output.mo3434Z(serialDesc, 19, C18566o0.f59891a, self.locationId);
        }
        if (output.mo24452u0(serialDesc) || self.locationName != null) {
            output.mo3434Z(serialDesc, 20, C18566o0.f59891a, self.locationName);
        }
        if (output.mo24452u0(serialDesc) || self.offerType != null) {
            output.mo3434Z(serialDesc, 21, C18566o0.f59891a, self.offerType);
        }
        if (output.mo24452u0(serialDesc) || self.locationIdType != null) {
            output.mo3434Z(serialDesc, 22, C18566o0.f59891a, self.locationIdType);
        }
        if (output.mo24452u0(serialDesc) || self.name != null) {
            output.mo3434Z(serialDesc, 23, C18566o0.f59891a, self.name);
        }
        if (output.mo24452u0(serialDesc) || self.offerTrialPeriod != null) {
            output.mo3434Z(serialDesc, 24, C18566o0.f59891a, self.offerTrialPeriod);
        }
        if (output.mo24452u0(serialDesc) || self.id != null) {
            output.mo3434Z(serialDesc, 25, C18566o0.f59891a, self.id);
        }
        if (!output.mo24452u0(serialDesc) && self.adamId == null) {
            return;
        }
        output.mo3434Z(serialDesc, 26, C18566o0.f59891a, self.adamId);
    }

    public final String getAdamId() {
        return this.adamId;
    }

    public final String getChannelPartner() {
        return this.channelPartner;
    }

    public final String getDataSetId() {
        return this.dataSetId;
    }

    public final String getEligibilityType() {
        return this.eligibilityType;
    }

    public final String getId() {
        return this.id;
    }

    public final String getIdType() {
        return this.idType;
    }

    public final String getItemId() {
        return this.itemId;
    }

    public final String getLocationId() {
        return this.locationId;
    }

    public final String getLocationIdType() {
        return this.locationIdType;
    }

    public final String getLocationName() {
        return this.locationName;
    }

    public final String getMarketingItemId() {
        return this.marketingItemId;
    }

    public final String getMessageId() {
        return this.messageId;
    }

    public final Integer getModuleType() {
        return this.moduleType;
    }

    public final String getName() {
        return this.name;
    }

    public final String getNotificationId() {
        return this.notificationId;
    }

    public final String getOfferDecisionId() {
        return this.offerDecisionId;
    }

    public final String getOfferTrialPeriod() {
        return this.offerTrialPeriod;
    }

    public final String getOfferType() {
        return this.offerType;
    }

    public final String getPlacement() {
        return this.placement;
    }

    public final String getPlacementType() {
        return this.placementType;
    }

    public final String getPlatform() {
        return this.platform;
    }

    public final String getRecoAdditionalData() {
        return this.recoAdditionalData;
    }

    public final String getRecoAlgoId() {
        return this.recoAlgoId;
    }

    public final String getRecoEligible() {
        return this.recoEligible;
    }

    public final String getRecoId() {
        return this.recoId;
    }

    public final Long getRecoTimeStamp() {
        return this.recoTimeStamp;
    }

    public final String getTargetId() {
        return this.targetId;
    }

    public /* synthetic */ Metrics(int i10, String str, String str2, String str3, String str4, String str5, Long l, Integer num, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, String str21, String str22, String str23, String str24, String str25, C18558k0 c18558k0) {
        if ((i10 & 1) == 0) {
            this.recoAdditionalData = null;
        } else {
            this.recoAdditionalData = str;
        }
        if ((i10 & 2) == 0) {
            this.platform = null;
        } else {
            this.platform = str2;
        }
        if ((i10 & 4) == 0) {
            this.recoEligible = null;
        } else {
            this.recoEligible = str3;
        }
        if ((i10 & 8) == 0) {
            this.recoId = null;
        } else {
            this.recoId = str4;
        }
        if ((i10 & 16) == 0) {
            this.recoAlgoId = null;
        } else {
            this.recoAlgoId = str5;
        }
        if ((i10 & 32) == 0) {
            this.recoTimeStamp = null;
        } else {
            this.recoTimeStamp = l;
        }
        if ((i10 & 64) == 0) {
            this.moduleType = null;
        } else {
            this.moduleType = num;
        }
        if ((i10 & 128) == 0) {
            this.dataSetId = null;
        } else {
            this.dataSetId = str6;
        }
        if ((i10 & 256) == 0) {
            this.targetId = null;
        } else {
            this.targetId = str7;
        }
        if ((i10 & 512) == 0) {
            this.marketingItemId = null;
        } else {
            this.marketingItemId = str8;
        }
        if ((i10 & 1024) == 0) {
            this.messageId = null;
        } else {
            this.messageId = str9;
        }
        if ((i10 & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) == 0) {
            this.offerDecisionId = null;
        } else {
            this.offerDecisionId = str10;
        }
        if ((i10 & 4096) == 0) {
            this.notificationId = null;
        } else {
            this.notificationId = str11;
        }
        if ((i10 & C16311C.ROLE_FLAG_EASY_TO_READ) == 0) {
            this.itemId = null;
        } else {
            this.itemId = str12;
        }
        if ((i10 & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) == 0) {
            this.eligibilityType = null;
        } else {
            this.eligibilityType = str13;
        }
        if ((32768 & i10) == 0) {
            this.placementType = null;
        } else {
            this.placementType = str14;
        }
        if ((65536 & i10) == 0) {
            this.placement = null;
        } else {
            this.placement = str15;
        }
        if ((131072 & i10) == 0) {
            this.channelPartner = null;
        } else {
            this.channelPartner = str16;
        }
        if ((262144 & i10) == 0) {
            this.idType = null;
        } else {
            this.idType = str17;
        }
        if ((524288 & i10) == 0) {
            this.locationId = null;
        } else {
            this.locationId = str18;
        }
        if ((1048576 & i10) == 0) {
            this.locationName = null;
        } else {
            this.locationName = str19;
        }
        if ((2097152 & i10) == 0) {
            this.offerType = null;
        } else {
            this.offerType = str20;
        }
        if ((4194304 & i10) == 0) {
            this.locationIdType = null;
        } else {
            this.locationIdType = str21;
        }
        if ((8388608 & i10) == 0) {
            this.name = null;
        } else {
            this.name = str22;
        }
        if ((16777216 & i10) == 0) {
            this.offerTrialPeriod = null;
        } else {
            this.offerTrialPeriod = str23;
        }
        if ((33554432 & i10) == 0) {
            this.id = null;
        } else {
            this.id = str24;
        }
        if ((i10 & 67108864) == 0) {
            this.adamId = null;
        } else {
            this.adamId = str25;
        }
    }

    public Metrics(String str, String str2, String str3, String str4, String str5, Long l, Integer num, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, String str21, String str22, String str23, String str24, String str25) {
        this.recoAdditionalData = str;
        this.platform = str2;
        this.recoEligible = str3;
        this.recoId = str4;
        this.recoAlgoId = str5;
        this.recoTimeStamp = l;
        this.moduleType = num;
        this.dataSetId = str6;
        this.targetId = str7;
        this.marketingItemId = str8;
        this.messageId = str9;
        this.offerDecisionId = str10;
        this.notificationId = str11;
        this.itemId = str12;
        this.eligibilityType = str13;
        this.placementType = str14;
        this.placement = str15;
        this.channelPartner = str16;
        this.idType = str17;
        this.locationId = str18;
        this.locationName = str19;
        this.offerType = str20;
        this.locationIdType = str21;
        this.name = str22;
        this.offerTrialPeriod = str23;
        this.id = str24;
        this.adamId = str25;
    }

    public static /* synthetic */ void getAdamId$annotations() {
    }

    public static /* synthetic */ void getChannelPartner$annotations() {
    }

    public static /* synthetic */ void getEligibilityType$annotations() {
    }

    public static /* synthetic */ void getId$annotations() {
    }

    public static /* synthetic */ void getIdType$annotations() {
    }

    public static /* synthetic */ void getItemId$annotations() {
    }

    public static /* synthetic */ void getLocationId$annotations() {
    }

    public static /* synthetic */ void getLocationIdType$annotations() {
    }

    public static /* synthetic */ void getLocationName$annotations() {
    }

    public static /* synthetic */ void getMarketingItemId$annotations() {
    }

    public static /* synthetic */ void getMessageId$annotations() {
    }

    public static /* synthetic */ void getName$annotations() {
    }

    public static /* synthetic */ void getNotificationId$annotations() {
    }

    public static /* synthetic */ void getOfferDecisionId$annotations() {
    }

    public static /* synthetic */ void getOfferTrialPeriod$annotations() {
    }

    public static /* synthetic */ void getOfferType$annotations() {
    }

    public static /* synthetic */ void getPlacement$annotations() {
    }

    public static /* synthetic */ void getPlacementType$annotations() {
    }

    public static /* synthetic */ void getPlatform$annotations() {
    }

    public static /* synthetic */ void getRecoAdditionalData$annotations() {
    }

    public static /* synthetic */ void getRecoAlgoId$annotations() {
    }

    public static /* synthetic */ void getRecoEligible$annotations() {
    }

    public static /* synthetic */ void getRecoId$annotations() {
    }

    public static /* synthetic */ void getRecoTimeStamp$annotations() {
    }

    public static /* synthetic */ void getTargetId$annotations() {
    }

    public /* synthetic */ Metrics(String str, String str2, String str3, String str4, String str5, Long l, Integer num, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, String str21, String str22, String str23, String str24, String str25, int i10, C19976g c19976g) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5, (i10 & 32) != 0 ? null : l, (i10 & 64) != 0 ? null : num, (i10 & 128) != 0 ? null : str6, (i10 & 256) != 0 ? null : str7, (i10 & 512) != 0 ? null : str8, (i10 & 1024) != 0 ? null : str9, (i10 & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0 ? null : str10, (i10 & 4096) != 0 ? null : str11, (i10 & C16311C.ROLE_FLAG_EASY_TO_READ) != 0 ? null : str12, (i10 & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0 ? null : str13, (i10 & 32768) != 0 ? null : str14, (i10 & C16311C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0 ? null : str15, (i10 & 131072) != 0 ? null : str16, (i10 & 262144) != 0 ? null : str17, (i10 & 524288) != 0 ? null : str18, (i10 & 1048576) != 0 ? null : str19, (i10 & 2097152) != 0 ? null : str20, (i10 & 4194304) != 0 ? null : str21, (i10 & 8388608) != 0 ? null : str22, (i10 & 16777216) != 0 ? null : str23, (i10 & 33554432) != 0 ? null : str24, (i10 & 67108864) != 0 ? null : str25);
    }
}
