package com.apple.android.music.playback.player.kotlinlease.lease;

import bi.C10075n;
import bi.C10083v;
import bi.C10085x;
import com.apple.android.music.data.emoji.p584db.entities.EmojiClass;
import dk.InterfaceC18177e;
import fk.C18521J;
import fk.C18545e;
import fk.C18551h;
import fk.C18558k0;
import fk.C18566o0;
import fk.C18575t;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p006A6.C0087m;
import p569bk.C10089a;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;
import p627ek.InterfaceC18339b;
import p660gk.InterfaceC18822q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18822q
@Metadata(m26486d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u001e\b\u0087\b\u0018\u0000 S2\u00020\u0001:\u0002STB\u0083\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0013\u0010\u0014B\u0083\u0001\b\u0010\u0012\u0006\u0010\u0015\u001a\u00020\u000e\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0013\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001aJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0018\u0010!\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b!\u0010\"J\u0012\u0010#\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b#\u0010$J\u0012\u0010%\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0004\b%\u0010&J\u0012\u0010'\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0004\b'\u0010(J\u0012\u0010)\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0004\b)\u0010&J\u008c\u0001\u0010*\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u000eHÆ\u0001¢\u0006\u0004\b*\u0010+J\u0010\u0010,\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b,\u0010\u001aJ\u0010\u0010-\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b-\u0010.J\u001a\u00100\u001a\u00020\b2\b\u0010/\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b0\u00101J'\u0010:\u001a\u0002072\u0006\u00102\u001a\u00020\u00002\u0006\u00104\u001a\u0002032\u0006\u00106\u001a\u000205H\u0001¢\u0006\u0004\b8\u00109R\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010;\u0012\u0004\b=\u0010>\u001a\u0004\b<\u0010\u001aR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010;\u001a\u0004\b?\u0010\u001aR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010@\u001a\u0004\bA\u0010\u001dR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010;\u001a\u0004\bB\u0010\u001aR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010C\u001a\u0004\bD\u0010 R(\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\f\u0010E\u0012\u0004\bG\u0010>\u001a\u0004\bF\u0010\"R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\r\u0010H\u001a\u0004\bI\u0010$R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010J\u001a\u0004\bK\u0010&R\"\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0011\u0010L\u0012\u0004\bN\u0010>\u001a\u0004\bM\u0010(R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u0012\u0010J\u001a\u0004\bO\u0010&R\u0011\u0010R\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\bP\u0010Q¨\u0006U"}, m26487d2 = {"Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;", "", "", "keyBag", "subKeyBag", "", "leaseDurationInSeconds", "ckc", "", "offlineSlotAvailable", "", "Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;", "playbackItemList", EmojiClass.COLUMN_EMOJI_STATUS, "", "failureType", "Lcom/apple/android/music/playback/player/kotlinlease/lease/StoreErrorCondition;", "error", "httpStatusCode", "<init>", "(Ljava/lang/String;Ljava/lang/String;DLjava/lang/String;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Double;Ljava/lang/Integer;Lcom/apple/android/music/playback/player/kotlinlease/lease/StoreErrorCondition;Ljava/lang/Integer;)V", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;DLjava/lang/String;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Double;Ljava/lang/Integer;Lcom/apple/android/music/playback/player/kotlinlease/lease/StoreErrorCondition;Ljava/lang/Integer;Lfk/k0;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()D", "component4", "component5", "()Ljava/lang/Boolean;", "component6", "()Ljava/util/List;", "component7", "()Ljava/lang/Double;", "component8", "()Ljava/lang/Integer;", "component9", "()Lcom/apple/android/music/playback/player/kotlinlease/lease/StoreErrorCondition;", "component10", "copy", "(Ljava/lang/String;Ljava/lang/String;DLjava/lang/String;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Double;Ljava/lang/Integer;Lcom/apple/android/music/playback/player/kotlinlease/lease/StoreErrorCondition;Ljava/lang/Integer;)Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;", "toString", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaPlayback_fuseRelease", "(Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;Lek/b;Ldk/e;)V", "write$Self", "Ljava/lang/String;", "getKeyBag", "getKeyBag$annotations", "()V", "getSubKeyBag", "D", "getLeaseDurationInSeconds", "getCkc", "Ljava/lang/Boolean;", "getOfflineSlotAvailable", "Ljava/util/List;", "getPlaybackItemList", "getPlaybackItemList$annotations", "Ljava/lang/Double;", "getStatus", "Ljava/lang/Integer;", "getFailureType", "Lcom/apple/android/music/playback/player/kotlinlease/lease/StoreErrorCondition;", "getError", "getError$annotations", "getHttpStatusCode", "getDidEndLease", "()Z", "didEndLease", "Companion", "$serializer", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h
public final /* data */ class LeasePlaybackResponse {
    public static final int LEASE_ERROR_ABUSE = 3062;
    public static final int LEASE_ERROR_AGE_VERIFICATION_REQUIRED = 3770;
    public static final int LEASE_ERROR_CONNECTION_ERROR = -1;
    public static final int LEASE_ERROR_EXPIRED_LICENSE_TOKEN = 2002;
    public static final int LEASE_ERROR_EXPIRED_TOKEN = 2034;
    public static final int LEASE_ERROR_FAIRPLAY_IMPORT_ERROR = -3;
    public static final int LEASE_ERROR_NO_LEASE = 3060;
    public static final int LEASE_ERROR_RESPONSE_ERROR = -2;
    public static final int LEASE_ERROR_SLOT = 3059;
    private static final int LEASE_ERROR_SLOT_LIMIT = 3084;
    public static final int LEASE_ERROR_SUBSCRIPTION_EXPIRED = 3063;
    public static final int UNKNOWN_ERROR = 0;
    private final String ckc;
    private final StoreErrorCondition error;
    private final Integer failureType;
    private final Integer httpStatusCode;
    private final String keyBag;
    private final double leaseDurationInSeconds;
    private final Boolean offlineSlotAvailable;
    private final List<PlaybackItem> playbackItemList;
    private final Double status;
    private final String subKeyBag;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final InterfaceC10091c<Object>[] $childSerializers = {null, null, null, null, null, new C18545e(PlaybackItem$$serializer.INSTANCE), null, null, new C10089a(C19965G.f64588a.mo26494b(StoreErrorCondition.class), new InterfaceC10091c[0]), null};

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\t\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\nR\u0014\u0010\f\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\nR\u0014\u0010\r\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\nR\u0014\u0010\u000e\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\nR\u0014\u0010\u000f\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\nR\u0014\u0010\u0010\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\nR\u0014\u0010\u0011\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\nR\u0014\u0010\u0012\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\nR\u0014\u0010\u0013\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\nR\u0014\u0010\u0014\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\nR\u0014\u0010\u0015\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\n¨\u0006\u0016"}, m26487d2 = {"Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;", "serializer", "()Lbk/c;", "", "LEASE_ERROR_FAIRPLAY_IMPORT_ERROR", "I", "LEASE_ERROR_RESPONSE_ERROR", "LEASE_ERROR_CONNECTION_ERROR", "UNKNOWN_ERROR", "LEASE_ERROR_EXPIRED_LICENSE_TOKEN", "LEASE_ERROR_EXPIRED_TOKEN", "LEASE_ERROR_SLOT", "LEASE_ERROR_NO_LEASE", "LEASE_ERROR_ABUSE", "LEASE_ERROR_SUBSCRIPTION_EXPIRED", "LEASE_ERROR_AGE_VERIFICATION_REQUIRED", "LEASE_ERROR_SLOT_LIMIT", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final InterfaceC10091c<LeasePlaybackResponse> serializer() {
            return LeasePlaybackResponse$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public LeasePlaybackResponse() {
        this((String) null, (String) null, 0.0d, (String) null, (Boolean) null, (List) null, (Double) null, (Integer) null, (StoreErrorCondition) null, (Integer) null, 1023, (C19976g) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LeasePlaybackResponse copy$default(LeasePlaybackResponse leasePlaybackResponse, String str, String str2, double d10, String str3, Boolean bool, List list, Double d11, Integer num, StoreErrorCondition storeErrorCondition, Integer num2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = leasePlaybackResponse.keyBag;
        }
        if ((i10 & 2) != 0) {
            str2 = leasePlaybackResponse.subKeyBag;
        }
        if ((i10 & 4) != 0) {
            d10 = leasePlaybackResponse.leaseDurationInSeconds;
        }
        if ((i10 & 8) != 0) {
            str3 = leasePlaybackResponse.ckc;
        }
        if ((i10 & 16) != 0) {
            bool = leasePlaybackResponse.offlineSlotAvailable;
        }
        if ((i10 & 32) != 0) {
            list = leasePlaybackResponse.playbackItemList;
        }
        if ((i10 & 64) != 0) {
            d11 = leasePlaybackResponse.status;
        }
        if ((i10 & 128) != 0) {
            num = leasePlaybackResponse.failureType;
        }
        if ((i10 & 256) != 0) {
            storeErrorCondition = leasePlaybackResponse.error;
        }
        if ((i10 & 512) != 0) {
            num2 = leasePlaybackResponse.httpStatusCode;
        }
        StoreErrorCondition storeErrorCondition2 = storeErrorCondition;
        Integer num3 = num2;
        Integer num4 = num;
        List list2 = list;
        String str4 = str3;
        double d12 = d10;
        return leasePlaybackResponse.copy(str, str2, d12, str4, bool, list2, d11, num4, storeErrorCondition2, num3);
    }

    public static final /* synthetic */ void write$Self$SV_MediaPlayback_fuseRelease(LeasePlaybackResponse self, InterfaceC18339b output, InterfaceC18177e serialDesc) {
        Integer num;
        InterfaceC10091c<Object>[] interfaceC10091cArr = $childSerializers;
        if (output.mo24452u0(serialDesc) || self.keyBag != null) {
            output.mo3434Z(serialDesc, 0, C18566o0.f59891a, self.keyBag);
        }
        if (output.mo24452u0(serialDesc) || self.subKeyBag != null) {
            output.mo3434Z(serialDesc, 1, C18566o0.f59891a, self.subKeyBag);
        }
        if (output.mo24452u0(serialDesc) || Double.compare(self.leaseDurationInSeconds, 600.0d) != 0) {
            output.mo3430N(serialDesc, 2, self.leaseDurationInSeconds);
        }
        if (output.mo24452u0(serialDesc) || self.ckc != null) {
            output.mo3434Z(serialDesc, 3, C18566o0.f59891a, self.ckc);
        }
        if (output.mo24452u0(serialDesc) || self.offlineSlotAvailable != null) {
            output.mo3434Z(serialDesc, 4, C18551h.f59868a, self.offlineSlotAvailable);
        }
        if (output.mo24452u0(serialDesc) || !C19981l.m26521c(self.playbackItemList, C10085x.f36819a)) {
            output.mo3434Z(serialDesc, 5, interfaceC10091cArr[5], self.playbackItemList);
        }
        if (output.mo24452u0(serialDesc) || !C19981l.m26521c(self.status, Double.valueOf(0.0d))) {
            output.mo3434Z(serialDesc, 6, C18575t.f59904a, self.status);
        }
        if (output.mo24452u0(serialDesc) || self.failureType != null) {
            output.mo3434Z(serialDesc, 7, C18521J.f59822a, self.failureType);
        }
        if (output.mo24452u0(serialDesc) || self.error != null) {
            output.mo3434Z(serialDesc, 8, interfaceC10091cArr[8], self.error);
        }
        if (output.mo24452u0(serialDesc) || (num = self.httpStatusCode) == null || num.intValue() != -1) {
            output.mo3434Z(serialDesc, 9, C18521J.f59822a, self.httpStatusCode);
        }
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getKeyBag() {
        return this.keyBag;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSubKeyBag() {
        return this.subKeyBag;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final double getLeaseDurationInSeconds() {
        return this.leaseDurationInSeconds;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCkc() {
        return this.ckc;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Boolean getOfflineSlotAvailable() {
        return this.offlineSlotAvailable;
    }

    public final List<PlaybackItem> component6() {
        return this.playbackItemList;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Double getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Integer getFailureType() {
        return this.failureType;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final StoreErrorCondition getError() {
        return this.error;
    }

    public final LeasePlaybackResponse copy(String keyBag, String subKeyBag, double leaseDurationInSeconds, String ckc, Boolean offlineSlotAvailable, List<PlaybackItem> playbackItemList, Double status, Integer failureType, StoreErrorCondition error, Integer httpStatusCode) {
        return new LeasePlaybackResponse(keyBag, subKeyBag, leaseDurationInSeconds, ckc, offlineSlotAvailable, playbackItemList, status, failureType, error, httpStatusCode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LeasePlaybackResponse)) {
            return false;
        }
        LeasePlaybackResponse leasePlaybackResponse = (LeasePlaybackResponse) other;
        return C19981l.m26521c(this.keyBag, leasePlaybackResponse.keyBag) && C19981l.m26521c(this.subKeyBag, leasePlaybackResponse.subKeyBag) && Double.compare(this.leaseDurationInSeconds, leasePlaybackResponse.leaseDurationInSeconds) == 0 && C19981l.m26521c(this.ckc, leasePlaybackResponse.ckc) && C19981l.m26521c(this.offlineSlotAvailable, leasePlaybackResponse.offlineSlotAvailable) && C19981l.m26521c(this.playbackItemList, leasePlaybackResponse.playbackItemList) && C19981l.m26521c(this.status, leasePlaybackResponse.status) && C19981l.m26521c(this.failureType, leasePlaybackResponse.failureType) && C19981l.m26521c(this.error, leasePlaybackResponse.error) && C19981l.m26521c(this.httpStatusCode, leasePlaybackResponse.httpStatusCode);
    }

    public final String getCkc() {
        return this.ckc;
    }

    public final boolean getDidEndLease() {
        return C10083v.m14436T(C10075n.m14383q0(new Integer[]{Integer.valueOf(LEASE_ERROR_SLOT), Integer.valueOf(LEASE_ERROR_NO_LEASE), Integer.valueOf(LEASE_ERROR_ABUSE), Integer.valueOf(LEASE_ERROR_SLOT_LIMIT)}), this.failureType);
    }

    public final StoreErrorCondition getError() {
        return this.error;
    }

    public final Integer getFailureType() {
        return this.failureType;
    }

    public final Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public final String getKeyBag() {
        return this.keyBag;
    }

    public final double getLeaseDurationInSeconds() {
        return this.leaseDurationInSeconds;
    }

    public final Boolean getOfflineSlotAvailable() {
        return this.offlineSlotAvailable;
    }

    public final List<PlaybackItem> getPlaybackItemList() {
        return this.playbackItemList;
    }

    public final Double getStatus() {
        return this.status;
    }

    public final String getSubKeyBag() {
        return this.subKeyBag;
    }

    public int hashCode() {
        String str = this.keyBag;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.subKeyBag;
        int iHashCode2 = (Double.hashCode(this.leaseDurationInSeconds) + ((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31)) * 31;
        String str3 = this.ckc;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.offlineSlotAvailable;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        List<PlaybackItem> list = this.playbackItemList;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        Double d10 = this.status;
        int iHashCode6 = (iHashCode5 + (d10 == null ? 0 : d10.hashCode())) * 31;
        Integer num = this.failureType;
        int iHashCode7 = (iHashCode6 + (num == null ? 0 : num.hashCode())) * 31;
        StoreErrorCondition storeErrorCondition = this.error;
        int iHashCode8 = (iHashCode7 + (storeErrorCondition == null ? 0 : storeErrorCondition.hashCode())) * 31;
        Integer num2 = this.httpStatusCode;
        return iHashCode8 + (num2 != null ? num2.hashCode() : 0);
    }

    public String toString() {
        String str = this.keyBag;
        String str2 = this.subKeyBag;
        double d10 = this.leaseDurationInSeconds;
        String str3 = this.ckc;
        Boolean bool = this.offlineSlotAvailable;
        List<PlaybackItem> list = this.playbackItemList;
        Double d11 = this.status;
        Integer num = this.failureType;
        StoreErrorCondition storeErrorCondition = this.error;
        Integer num2 = this.httpStatusCode;
        StringBuilder sbM226b = C0087m.m226b("LeasePlaybackResponse(keyBag=", str, ", subKeyBag=", str2, ", leaseDurationInSeconds=");
        sbM226b.append(d10);
        sbM226b.append(", ckc=");
        sbM226b.append(str3);
        sbM226b.append(", offlineSlotAvailable=");
        sbM226b.append(bool);
        sbM226b.append(", playbackItemList=");
        sbM226b.append(list);
        sbM226b.append(", status=");
        sbM226b.append(d11);
        sbM226b.append(", failureType=");
        sbM226b.append(num);
        sbM226b.append(", error=");
        sbM226b.append(storeErrorCondition);
        sbM226b.append(", httpStatusCode=");
        sbM226b.append(num2);
        sbM226b.append(")");
        return sbM226b.toString();
    }

    public /* synthetic */ LeasePlaybackResponse(int i10, String str, String str2, double d10, String str3, Boolean bool, List list, Double d11, Integer num, StoreErrorCondition storeErrorCondition, Integer num2, C18558k0 c18558k0) {
        if ((i10 & 1) == 0) {
            this.keyBag = null;
        } else {
            this.keyBag = str;
        }
        if ((i10 & 2) == 0) {
            this.subKeyBag = null;
        } else {
            this.subKeyBag = str2;
        }
        if ((i10 & 4) == 0) {
            this.leaseDurationInSeconds = 600.0d;
        } else {
            this.leaseDurationInSeconds = d10;
        }
        if ((i10 & 8) == 0) {
            this.ckc = null;
        } else {
            this.ckc = str3;
        }
        if ((i10 & 16) == 0) {
            this.offlineSlotAvailable = null;
        } else {
            this.offlineSlotAvailable = bool;
        }
        if ((i10 & 32) == 0) {
            this.playbackItemList = C10085x.f36819a;
        } else {
            this.playbackItemList = list;
        }
        if ((i10 & 64) == 0) {
            this.status = Double.valueOf(0.0d);
        } else {
            this.status = d11;
        }
        if ((i10 & 128) == 0) {
            this.failureType = null;
        } else {
            this.failureType = num;
        }
        if ((i10 & 256) == 0) {
            this.error = null;
        } else {
            this.error = storeErrorCondition;
        }
        if ((i10 & 512) == 0) {
            this.httpStatusCode = -1;
        } else {
            this.httpStatusCode = num2;
        }
    }

    public LeasePlaybackResponse(String str, String str2, double d10, String str3, Boolean bool, List<PlaybackItem> list, Double d11, Integer num, StoreErrorCondition storeErrorCondition, Integer num2) {
        this.keyBag = str;
        this.subKeyBag = str2;
        this.leaseDurationInSeconds = d10;
        this.ckc = str3;
        this.offlineSlotAvailable = bool;
        this.playbackItemList = list;
        this.status = d11;
        this.failureType = num;
        this.error = storeErrorCondition;
        this.httpStatusCode = num2;
    }

    public static /* synthetic */ void getError$annotations() {
    }

    public static /* synthetic */ void getKeyBag$annotations() {
    }

    public static /* synthetic */ void getPlaybackItemList$annotations() {
    }

    public /* synthetic */ LeasePlaybackResponse(String str, String str2, double d10, String str3, Boolean bool, List list, Double d11, Integer num, StoreErrorCondition storeErrorCondition, Integer num2, int i10, C19976g c19976g) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? 600.0d : d10, (i10 & 8) != 0 ? null : str3, (i10 & 16) != 0 ? null : bool, (i10 & 32) != 0 ? C10085x.f36819a : list, (i10 & 64) != 0 ? Double.valueOf(0.0d) : d11, (i10 & 128) != 0 ? null : num, (i10 & 256) == 0 ? storeErrorCondition : null, (i10 & 512) != 0 ? -1 : num2);
    }
}
