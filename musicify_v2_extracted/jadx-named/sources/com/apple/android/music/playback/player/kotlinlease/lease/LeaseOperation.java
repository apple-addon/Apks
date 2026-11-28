package com.apple.android.music.playback.player.kotlinlease.lease;

import ai.C8540q;
import com.apple.android.music.playback.model.MediaAssetInfo;
import com.apple.android.music.playback.util.PlayerConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p118F9.C1362h;
import p118F9.C1363i;
import p118F9.C1364j;
import p195J3.C2446B;
import p292Nj.InterfaceC4123r;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\t\u0004\u0005\u0006\u0007\b\t\n\u000b\fB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\t\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015¨\u0006\u0016"}, m26487d2 = {"Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation;", "", "<init>", "()V", "RequestAsset", "RequestLease", "GetLeaseInfo", "IsLeaseExpired", "SetAutoRefresh", "RefreshNow", "EndLease", "CancelPending", "Release", "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$CancelPending;", "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$EndLease;", "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$GetLeaseInfo;", "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$IsLeaseExpired;", "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RefreshNow;", "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$Release;", "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;", "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestLease;", "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$SetAutoRefresh;", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public abstract class LeaseOperation {

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$CancelPending;", "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation;", "<init>", "()V", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class CancelPending extends LeaseOperation {
        public static final CancelPending INSTANCE = new CancelPending();

        private CancelPending() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$EndLease;", "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation;", "<init>", "()V", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class EndLease extends LeaseOperation {
        public static final EndLease INSTANCE = new EndLease();

        private EndLease() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ \u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0016\u0010\b¨\u0006\u0017"}, m26487d2 = {"Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$GetLeaseInfo;", "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation;", "LNj/r;", "", "result", "<init>", "(LNj/r;)V", "component1", "()LNj/r;", "copy", "(LNj/r;)Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$GetLeaseInfo;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "LNj/r;", "getResult", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final /* data */ class GetLeaseInfo extends LeaseOperation {
        private final InterfaceC4123r<String> result;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GetLeaseInfo(InterfaceC4123r<String> result) {
            super(null);
            C19981l.m26525g(result, "result");
            this.result = result;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ GetLeaseInfo copy$default(GetLeaseInfo getLeaseInfo, InterfaceC4123r interfaceC4123r, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                interfaceC4123r = getLeaseInfo.result;
            }
            return getLeaseInfo.copy(interfaceC4123r);
        }

        public final InterfaceC4123r<String> component1() {
            return this.result;
        }

        public final GetLeaseInfo copy(InterfaceC4123r<String> result) {
            C19981l.m26525g(result, "result");
            return new GetLeaseInfo(result);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof GetLeaseInfo) && C19981l.m26521c(this.result, ((GetLeaseInfo) other).result);
        }

        public final InterfaceC4123r<String> getResult() {
            return this.result;
        }

        public int hashCode() {
            return this.result.hashCode();
        }

        public String toString() {
            return "GetLeaseInfo(result=" + this.result + ")";
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ \u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00032\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0016\u0010\b¨\u0006\u0017"}, m26487d2 = {"Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$IsLeaseExpired;", "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation;", "LNj/r;", "", "result", "<init>", "(LNj/r;)V", "component1", "()LNj/r;", "copy", "(LNj/r;)Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$IsLeaseExpired;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "LNj/r;", "getResult", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final /* data */ class IsLeaseExpired extends LeaseOperation {
        private final InterfaceC4123r<Boolean> result;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public IsLeaseExpired(InterfaceC4123r<Boolean> result) {
            super(null);
            C19981l.m26525g(result, "result");
            this.result = result;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ IsLeaseExpired copy$default(IsLeaseExpired isLeaseExpired, InterfaceC4123r interfaceC4123r, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                interfaceC4123r = isLeaseExpired.result;
            }
            return isLeaseExpired.copy(interfaceC4123r);
        }

        public final InterfaceC4123r<Boolean> component1() {
            return this.result;
        }

        public final IsLeaseExpired copy(InterfaceC4123r<Boolean> result) {
            C19981l.m26525g(result, "result");
            return new IsLeaseExpired(result);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof IsLeaseExpired) && C19981l.m26521c(this.result, ((IsLeaseExpired) other).result);
        }

        public final InterfaceC4123r<Boolean> getResult() {
            return this.result;
        }

        public int hashCode() {
            return this.result.hashCode();
        }

        public String toString() {
            return "IsLeaseExpired(result=" + this.result + ")";
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RefreshNow;", "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation;", "<init>", "()V", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class RefreshNow extends LeaseOperation {
        public static final RefreshNow INSTANCE = new RefreshNow();

        private RefreshNow() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$Release;", "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation;", "<init>", "()V", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Release extends LeaseOperation {
        public static final Release INSTANCE = new Release();

        private Release() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0012\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t\u0012\b\b\u0002\u0010\r\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0016\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u001c\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\tHÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0012J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ`\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\u0014\b\u0002\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t2\b\b\u0002\u0010\r\u001a\u00020\u00022\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001bJ\u0010\u0010 \u001a\u00020\u001fHÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010$\u001a\u00020\u00072\b\u0010#\u001a\u0004\u0018\u00010\"HÖ\u0003¢\u0006\u0004\b$\u0010%R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010&\u001a\u0004\b'\u0010\u0012R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010(\u001a\u0004\b)\u0010\u0014R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010*\u001a\u0004\b+\u0010\u0016R#\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t8\u0006¢\u0006\f\n\u0004\b\f\u0010,\u001a\u0004\b-\u0010\u0018R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010&\u001a\u0004\b.\u0010\u0012R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u000e\u0010/\u001a\u0004\b0\u0010\u001b¨\u00061"}, m26487d2 = {"Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;", "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation;", "", PlayerConstants.KEY_ITEMID, "", "", "flavors", "", "forceLeaseAcquisition", "LNj/r;", "Lai/q;", "Lcom/apple/android/music/playback/model/MediaAssetInfo;", "result", "sequence", "playbackQueryParams", "<init>", "(JLjava/util/List;ZLNj/r;JLjava/lang/String;)V", "component1", "()J", "component2", "()Ljava/util/List;", "component3", "()Z", "component4", "()LNj/r;", "component5", "component6", "()Ljava/lang/String;", "copy", "(JLjava/util/List;ZLNj/r;JLjava/lang/String;)Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "J", "getItemId", "Ljava/util/List;", "getFlavors", "Z", "getForceLeaseAcquisition", "LNj/r;", "getResult", "getSequence", "Ljava/lang/String;", "getPlaybackQueryParams", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final /* data */ class RequestAsset extends LeaseOperation {
        private final List<String> flavors;
        private final boolean forceLeaseAcquisition;
        private final long itemId;
        private final String playbackQueryParams;
        private final InterfaceC4123r<C8540q<MediaAssetInfo>> result;
        private final long sequence;

        public /* synthetic */ RequestAsset(long j10, List list, boolean z10, InterfaceC4123r interfaceC4123r, long j11, String str, int i10, C19976g c19976g) {
            this(j10, list, z10, interfaceC4123r, (i10 & 16) != 0 ? 0L : j11, (i10 & 32) != 0 ? null : str);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ RequestAsset copy$default(RequestAsset requestAsset, long j10, List list, boolean z10, InterfaceC4123r interfaceC4123r, long j11, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                j10 = requestAsset.itemId;
            }
            long j12 = j10;
            if ((i10 & 2) != 0) {
                list = requestAsset.flavors;
            }
            List list2 = list;
            if ((i10 & 4) != 0) {
                z10 = requestAsset.forceLeaseAcquisition;
            }
            boolean z11 = z10;
            if ((i10 & 8) != 0) {
                interfaceC4123r = requestAsset.result;
            }
            return requestAsset.copy(j12, list2, z11, interfaceC4123r, (i10 & 16) != 0 ? requestAsset.sequence : j11, (i10 & 32) != 0 ? requestAsset.playbackQueryParams : str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getItemId() {
            return this.itemId;
        }

        public final List<String> component2() {
            return this.flavors;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getForceLeaseAcquisition() {
            return this.forceLeaseAcquisition;
        }

        public final InterfaceC4123r<C8540q<MediaAssetInfo>> component4() {
            return this.result;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final long getSequence() {
            return this.sequence;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getPlaybackQueryParams() {
            return this.playbackQueryParams;
        }

        public final RequestAsset copy(long itemId, List<String> flavors, boolean forceLeaseAcquisition, InterfaceC4123r<C8540q<MediaAssetInfo>> result, long sequence, String playbackQueryParams) {
            C19981l.m26525g(flavors, "flavors");
            C19981l.m26525g(result, "result");
            return new RequestAsset(itemId, flavors, forceLeaseAcquisition, result, sequence, playbackQueryParams);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RequestAsset)) {
                return false;
            }
            RequestAsset requestAsset = (RequestAsset) other;
            return this.itemId == requestAsset.itemId && C19981l.m26521c(this.flavors, requestAsset.flavors) && this.forceLeaseAcquisition == requestAsset.forceLeaseAcquisition && C19981l.m26521c(this.result, requestAsset.result) && this.sequence == requestAsset.sequence && C19981l.m26521c(this.playbackQueryParams, requestAsset.playbackQueryParams);
        }

        public final List<String> getFlavors() {
            return this.flavors;
        }

        public final boolean getForceLeaseAcquisition() {
            return this.forceLeaseAcquisition;
        }

        public final long getItemId() {
            return this.itemId;
        }

        public final String getPlaybackQueryParams() {
            return this.playbackQueryParams;
        }

        public final InterfaceC4123r<C8540q<MediaAssetInfo>> getResult() {
            return this.result;
        }

        public final long getSequence() {
            return this.sequence;
        }

        public int hashCode() {
            int iM2292b = C1362h.m2292b((this.result.hashCode() + C1364j.m2296b(C1363i.m2293d(Long.hashCode(this.itemId) * 31, 31, this.flavors), 31, this.forceLeaseAcquisition)) * 31, 31, this.sequence);
            String str = this.playbackQueryParams;
            return iM2292b + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            long j10 = this.itemId;
            List<String> list = this.flavors;
            boolean z10 = this.forceLeaseAcquisition;
            InterfaceC4123r<C8540q<MediaAssetInfo>> interfaceC4123r = this.result;
            long j11 = this.sequence;
            String str = this.playbackQueryParams;
            StringBuilder sb2 = new StringBuilder("RequestAsset(itemId=");
            sb2.append(j10);
            sb2.append(", flavors=");
            sb2.append(list);
            sb2.append(", forceLeaseAcquisition=");
            sb2.append(z10);
            sb2.append(", result=");
            sb2.append(interfaceC4123r);
            C2446B.m3849c(sb2, ", sequence=", j11, ", playbackQueryParams=");
            return C2446B.m3847a(sb2, str, ")");
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RequestAsset(long j10, List<String> flavors, boolean z10, InterfaceC4123r<C8540q<MediaAssetInfo>> result, long j11, String str) {
            super(null);
            C19981l.m26525g(flavors, "flavors");
            C19981l.m26525g(result, "result");
            this.itemId = j10;
            this.flavors = flavors;
            this.forceLeaseAcquisition = z10;
            this.result = result;
            this.sequence = j11;
            this.playbackQueryParams = str;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ*\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00022\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\tR\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\u000b¨\u0006\u001c"}, m26487d2 = {"Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestLease;", "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation;", "", "forceLeaseAcquisition", "LNj/r;", "result", "<init>", "(ZLNj/r;)V", "component1", "()Z", "component2", "()LNj/r;", "copy", "(ZLNj/r;)Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestLease;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "getForceLeaseAcquisition", "LNj/r;", "getResult", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final /* data */ class RequestLease extends LeaseOperation {
        private final boolean forceLeaseAcquisition;
        private final InterfaceC4123r<Boolean> result;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RequestLease(boolean z10, InterfaceC4123r<Boolean> result) {
            super(null);
            C19981l.m26525g(result, "result");
            this.forceLeaseAcquisition = z10;
            this.result = result;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ RequestLease copy$default(RequestLease requestLease, boolean z10, InterfaceC4123r interfaceC4123r, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                z10 = requestLease.forceLeaseAcquisition;
            }
            if ((i10 & 2) != 0) {
                interfaceC4123r = requestLease.result;
            }
            return requestLease.copy(z10, interfaceC4123r);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getForceLeaseAcquisition() {
            return this.forceLeaseAcquisition;
        }

        public final InterfaceC4123r<Boolean> component2() {
            return this.result;
        }

        public final RequestLease copy(boolean forceLeaseAcquisition, InterfaceC4123r<Boolean> result) {
            C19981l.m26525g(result, "result");
            return new RequestLease(forceLeaseAcquisition, result);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RequestLease)) {
                return false;
            }
            RequestLease requestLease = (RequestLease) other;
            return this.forceLeaseAcquisition == requestLease.forceLeaseAcquisition && C19981l.m26521c(this.result, requestLease.result);
        }

        public final boolean getForceLeaseAcquisition() {
            return this.forceLeaseAcquisition;
        }

        public final InterfaceC4123r<Boolean> getResult() {
            return this.result;
        }

        public int hashCode() {
            return this.result.hashCode() + (Boolean.hashCode(this.forceLeaseAcquisition) * 31);
        }

        public String toString() {
            return "RequestLease(forceLeaseAcquisition=" + this.forceLeaseAcquisition + ", result=" + this.result + ")";
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, m26487d2 = {"Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$SetAutoRefresh;", "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation;", "enabled", "", "<init>", "(Z)V", "getEnabled", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final /* data */ class SetAutoRefresh extends LeaseOperation {
        private final boolean enabled;

        public SetAutoRefresh(boolean z10) {
            super(null);
            this.enabled = z10;
        }

        public static /* synthetic */ SetAutoRefresh copy$default(SetAutoRefresh setAutoRefresh, boolean z10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                z10 = setAutoRefresh.enabled;
            }
            return setAutoRefresh.copy(z10);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getEnabled() {
            return this.enabled;
        }

        public final SetAutoRefresh copy(boolean enabled) {
            return new SetAutoRefresh(enabled);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SetAutoRefresh) && this.enabled == ((SetAutoRefresh) other).enabled;
        }

        public final boolean getEnabled() {
            return this.enabled;
        }

        public int hashCode() {
            return Boolean.hashCode(this.enabled);
        }

        public String toString() {
            return "SetAutoRefresh(enabled=" + this.enabled + ")";
        }
    }

    public /* synthetic */ LeaseOperation(C19976g c19976g) {
        this();
    }

    private LeaseOperation() {
    }
}
