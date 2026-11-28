package com.apple.android.music.playback.player.kotlinlease.lease;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@gk.q
@kotlin.Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u001e\b\u0087\b\u0018\u0000 S2\u00020\u0001:\u0002STB\u0083\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0013\u0010\u0014B\u0083\u0001\b\u0010\u0012\u0006\u0010\u0015\u001a\u00020\u000e\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0013\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001aJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0018\u0010!\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b!\u0010\"J\u0012\u0010#\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b#\u0010$J\u0012\u0010%\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0004\b%\u0010&J\u0012\u0010'\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0004\b'\u0010(J\u0012\u0010)\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0004\b)\u0010&J\u008c\u0001\u0010*\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u000eHÆ\u0001¢\u0006\u0004\b*\u0010+J\u0010\u0010,\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b,\u0010\u001aJ\u0010\u0010-\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b-\u0010.J\u001a\u00100\u001a\u00020\b2\b\u0010/\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b0\u00101J'\u0010:\u001a\u0002072\u0006\u00102\u001a\u00020\u00002\u0006\u00104\u001a\u0002032\u0006\u00106\u001a\u000205H\u0001¢\u0006\u0004\b8\u00109R\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010;\u0012\u0004\b=\u0010>\u001a\u0004\b<\u0010\u001aR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010;\u001a\u0004\b?\u0010\u001aR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010@\u001a\u0004\bA\u0010\u001dR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010;\u001a\u0004\bB\u0010\u001aR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010C\u001a\u0004\bD\u0010 R(\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\f\u0010E\u0012\u0004\bG\u0010>\u001a\u0004\bF\u0010\"R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\r\u0010H\u001a\u0004\bI\u0010$R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010J\u001a\u0004\bK\u0010&R\"\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0011\u0010L\u0012\u0004\bN\u0010>\u001a\u0004\bM\u0010(R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u0012\u0010J\u001a\u0004\bO\u0010&R\u0011\u0010R\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\bP\u0010Q¨\u0006U"}, d2 = {"Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;", "", "", "keyBag", "subKeyBag", "", "leaseDurationInSeconds", "ckc", "", "offlineSlotAvailable", "", "Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;", "playbackItemList", "status", "", "failureType", "Lcom/apple/android/music/playback/player/kotlinlease/lease/StoreErrorCondition;", "error", "httpStatusCode", "<init>", "(Ljava/lang/String;Ljava/lang/String;DLjava/lang/String;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Double;Ljava/lang/Integer;Lcom/apple/android/music/playback/player/kotlinlease/lease/StoreErrorCondition;Ljava/lang/Integer;)V", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;DLjava/lang/String;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Double;Ljava/lang/Integer;Lcom/apple/android/music/playback/player/kotlinlease/lease/StoreErrorCondition;Ljava/lang/Integer;Lfk/k0;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()D", "component4", "component5", "()Ljava/lang/Boolean;", "component6", "()Ljava/util/List;", "component7", "()Ljava/lang/Double;", "component8", "()Ljava/lang/Integer;", "component9", "()Lcom/apple/android/music/playback/player/kotlinlease/lease/StoreErrorCondition;", "component10", "copy", "(Ljava/lang/String;Ljava/lang/String;DLjava/lang/String;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Double;Ljava/lang/Integer;Lcom/apple/android/music/playback/player/kotlinlease/lease/StoreErrorCondition;Ljava/lang/Integer;)Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;", "toString", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaPlayback_fuseRelease", "(Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;Lek/b;Ldk/e;)V", "write$Self", "Ljava/lang/String;", "getKeyBag", "getKeyBag$annotations", "()V", "getSubKeyBag", "D", "getLeaseDurationInSeconds", "getCkc", "Ljava/lang/Boolean;", "getOfflineSlotAvailable", "Ljava/util/List;", "getPlaybackItemList", "getPlaybackItemList$annotations", "Ljava/lang/Double;", "getStatus", "Ljava/lang/Integer;", "getFailureType", "Lcom/apple/android/music/playback/player/kotlinlease/lease/StoreErrorCondition;", "getError", "getError$annotations", "getHttpStatusCode", "getDidEndLease", "()Z", "didEndLease", "Companion", "$serializer", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public final class LeasePlaybackResponse {
    private static final p044bk.c<java.lang.Object>[] $childSerializers = null;
    public static final com.apple.android.music.playback.player.kotlinlease.lease.LeasePlaybackResponse.Companion Companion = null;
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
    private final java.lang.String ckc;
    private final com.apple.android.music.playback.player.kotlinlease.lease.StoreErrorCondition error;
    private final java.lang.Integer failureType;
    private final java.lang.Integer httpStatusCode;
    private final java.lang.String keyBag;
    private final double leaseDurationInSeconds;
    private final java.lang.Boolean offlineSlotAvailable;
    private final java.util.List<com.apple.android.music.playback.player.kotlinlease.lease.PlaybackItem> playbackItemList;
    private final java.lang.Double status;
    private final java.lang.String subKeyBag;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\t\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\nR\u0014\u0010\f\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\nR\u0014\u0010\r\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\nR\u0014\u0010\u000e\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\nR\u0014\u0010\u000f\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\nR\u0014\u0010\u0010\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\nR\u0014\u0010\u0011\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\nR\u0014\u0010\u0012\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\nR\u0014\u0010\u0013\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\nR\u0014\u0010\u0014\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\nR\u0014\u0010\u0015\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\n¨\u0006\u0016"}, d2 = {"Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;", "serializer", "()Lbk/c;", "", "LEASE_ERROR_FAIRPLAY_IMPORT_ERROR", "I", "LEASE_ERROR_RESPONSE_ERROR", "LEASE_ERROR_CONNECTION_ERROR", "UNKNOWN_ERROR", "LEASE_ERROR_EXPIRED_LICENSE_TOKEN", "LEASE_ERROR_EXPIRED_TOKEN", "LEASE_ERROR_SLOT", "LEASE_ERROR_NO_LEASE", "LEASE_ERROR_ABUSE", "LEASE_ERROR_SUBSCRIPTION_EXPIRED", "LEASE_ERROR_AGE_VERIFICATION_REQUIRED", "LEASE_ERROR_SLOT_LIMIT", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final p044bk.c<com.apple.android.music.playback.player.kotlinlease.lease.LeasePlaybackResponse> serializer() {
                r0 = this;
                com.apple.android.music.playback.player.kotlinlease.lease.LeasePlaybackResponse$$serializer r0 = com.apple.android.music.playback.player.kotlinlease.lease.LeasePlaybackResponse$$serializer.INSTANCE
                return r0
        }
    }

    static {
            r0 = 0
            com.apple.android.music.playback.player.kotlinlease.lease.LeasePlaybackResponse$Companion r1 = new com.apple.android.music.playback.player.kotlinlease.lease.LeasePlaybackResponse$Companion
            r2 = 0
            r1.<init>(r2)
            com.apple.android.music.playback.player.kotlinlease.lease.LeasePlaybackResponse.Companion = r1
            fk.e r1 = new fk.e
            com.apple.android.music.playback.player.kotlinlease.lease.PlaybackItem$$serializer r3 = com.apple.android.music.playback.player.kotlinlease.lease.PlaybackItem$$serializer.INSTANCE
            r1.<init>(r3)
            bk.a r3 = new bk.a
            kotlin.jvm.internal.H r4 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.playback.player.kotlinlease.lease.StoreErrorCondition> r5 = com.apple.android.music.playback.player.kotlinlease.lease.StoreErrorCondition.class
            vi.d r4 = r4.b(r5)
            bk.c[] r5 = new p044bk.c[r0]
            r3.<init>(r4, r5)
            r4 = 10
            bk.c[] r4 = new p044bk.c[r4]
            r4[r0] = r2
            r0 = 1
            r4[r0] = r2
            r0 = 2
            r4[r0] = r2
            r0 = 3
            r4[r0] = r2
            r0 = 4
            r4[r0] = r2
            r0 = 5
            r4[r0] = r1
            r0 = 6
            r4[r0] = r2
            r0 = 7
            r4[r0] = r2
            r0 = 8
            r4[r0] = r3
            r0 = 9
            r4[r0] = r2
            com.apple.android.music.playback.player.kotlinlease.lease.LeasePlaybackResponse.$childSerializers = r4
            return
    }

    public LeasePlaybackResponse() {
            r14 = this;
            r12 = 1023(0x3ff, float:1.434E-42)
            r13 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r0 = r14
            r0.<init>(r1, r2, r3, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            return
    }

    public /* synthetic */ LeasePlaybackResponse(int r2, java.lang.String r3, java.lang.String r4, double r5, java.lang.String r7, java.lang.Boolean r8, java.util.List r9, java.lang.Double r10, java.lang.Integer r11, com.apple.android.music.playback.player.kotlinlease.lease.StoreErrorCondition r12, java.lang.Integer r13, fk.k0 r14) {
            r1 = this;
            r1.<init>()
            r14 = r2 & 1
            r0 = 0
            if (r14 != 0) goto Lb
            r1.keyBag = r0
            goto Ld
        Lb:
            r1.keyBag = r3
        Ld:
            r3 = r2 & 2
            if (r3 != 0) goto L14
            r1.subKeyBag = r0
            goto L16
        L14:
            r1.subKeyBag = r4
        L16:
            r3 = r2 & 4
            if (r3 != 0) goto L22
            r3 = 4648488871632306176(0x4082c00000000000, double:600.0)
            r1.leaseDurationInSeconds = r3
            goto L24
        L22:
            r1.leaseDurationInSeconds = r5
        L24:
            r3 = r2 & 8
            if (r3 != 0) goto L2b
            r1.ckc = r0
            goto L2d
        L2b:
            r1.ckc = r7
        L2d:
            r3 = r2 & 16
            if (r3 != 0) goto L34
            r1.offlineSlotAvailable = r0
            goto L36
        L34:
            r1.offlineSlotAvailable = r8
        L36:
            r3 = r2 & 32
            if (r3 != 0) goto L3f
            bi.x r3 = p042bi.x.f36258a
            r1.playbackItemList = r3
            goto L41
        L3f:
            r1.playbackItemList = r9
        L41:
            r3 = r2 & 64
            if (r3 != 0) goto L4e
            r3 = 0
            java.lang.Double r3 = java.lang.Double.valueOf(r3)
            r1.status = r3
            goto L50
        L4e:
            r1.status = r10
        L50:
            r3 = r2 & 128(0x80, float:1.8E-43)
            if (r3 != 0) goto L57
            r1.failureType = r0
            goto L59
        L57:
            r1.failureType = r11
        L59:
            r3 = r2 & 256(0x100, float:3.59E-43)
            if (r3 != 0) goto L60
            r1.error = r0
            goto L62
        L60:
            r1.error = r12
        L62:
            r2 = r2 & 512(0x200, float:7.17E-43)
            if (r2 != 0) goto L6e
            r2 = -1
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r1.httpStatusCode = r2
            return
        L6e:
            r1.httpStatusCode = r13
            return
    }

    public LeasePlaybackResponse(java.lang.String r1, java.lang.String r2, double r3, java.lang.String r5, java.lang.Boolean r6, java.util.List<com.apple.android.music.playback.player.kotlinlease.lease.PlaybackItem> r7, java.lang.Double r8, java.lang.Integer r9, com.apple.android.music.playback.player.kotlinlease.lease.StoreErrorCondition r10, java.lang.Integer r11) {
            r0 = this;
            r0.<init>()
            r0.keyBag = r1
            r0.subKeyBag = r2
            r0.leaseDurationInSeconds = r3
            r0.ckc = r5
            r0.offlineSlotAvailable = r6
            r0.playbackItemList = r7
            r0.status = r8
            r0.failureType = r9
            r0.error = r10
            r0.httpStatusCode = r11
            return
    }

    public /* synthetic */ LeasePlaybackResponse(java.lang.String r11, java.lang.String r12, double r13, java.lang.String r15, java.lang.Boolean r16, java.util.List r17, java.lang.Double r18, java.lang.Integer r19, com.apple.android.music.playback.player.kotlinlease.lease.StoreErrorCondition r20, java.lang.Integer r21, int r22, kotlin.jvm.internal.C5263g r23) {
            r10 = this;
            r0 = r22
            r1 = r0 & 1
            r2 = 0
            if (r1 == 0) goto L8
            r11 = r2
        L8:
            r1 = r0 & 2
            if (r1 == 0) goto Ld
            r12 = r2
        Ld:
            r1 = r0 & 4
            if (r1 == 0) goto L17
            r3 = 4648488871632306176(0x4082c00000000000, double:600.0)
            goto L18
        L17:
            r3 = r13
        L18:
            r1 = r0 & 8
            if (r1 == 0) goto L1e
            r1 = r2
            goto L1f
        L1e:
            r1 = r15
        L1f:
            r5 = r0 & 16
            if (r5 == 0) goto L25
            r5 = r2
            goto L27
        L25:
            r5 = r16
        L27:
            r6 = r0 & 32
            if (r6 == 0) goto L2e
            bi.x r6 = p042bi.x.f36258a
            goto L30
        L2e:
            r6 = r17
        L30:
            r7 = r0 & 64
            if (r7 == 0) goto L3b
            r7 = 0
            java.lang.Double r7 = java.lang.Double.valueOf(r7)
            goto L3d
        L3b:
            r7 = r18
        L3d:
            r8 = r0 & 128(0x80, float:1.8E-43)
            if (r8 == 0) goto L43
            r8 = r2
            goto L45
        L43:
            r8 = r19
        L45:
            r9 = r0 & 256(0x100, float:3.59E-43)
            if (r9 == 0) goto L4a
            goto L4c
        L4a:
            r2 = r20
        L4c:
            r0 = r0 & 512(0x200, float:7.17E-43)
            if (r0 == 0) goto L68
            r0 = -1
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r22 = r0
        L57:
            r13 = r12
            r16 = r1
            r21 = r2
            r14 = r3
            r17 = r5
            r18 = r6
            r19 = r7
            r20 = r8
            r12 = r11
            r11 = r10
            goto L6b
        L68:
            r22 = r21
            goto L57
        L6b:
            r11.<init>(r12, r13, r14, r16, r17, r18, r19, r20, r21, r22)
            return
    }

    public static final /* synthetic */ p044bk.c[] access$get$childSerializers$cp() {
            bk.c<java.lang.Object>[] r0 = com.apple.android.music.playback.player.kotlinlease.lease.LeasePlaybackResponse.$childSerializers
            return r0
    }

    public static /* synthetic */ com.apple.android.music.playback.player.kotlinlease.lease.LeasePlaybackResponse copy$default(com.apple.android.music.playback.player.kotlinlease.lease.LeasePlaybackResponse r0, java.lang.String r1, java.lang.String r2, double r3, java.lang.String r5, java.lang.Boolean r6, java.util.List r7, java.lang.Double r8, java.lang.Integer r9, com.apple.android.music.playback.player.kotlinlease.lease.StoreErrorCondition r10, java.lang.Integer r11, int r12, java.lang.Object r13) {
            r13 = r12 & 1
            if (r13 == 0) goto L6
            java.lang.String r1 = r0.keyBag
        L6:
            r13 = r12 & 2
            if (r13 == 0) goto Lc
            java.lang.String r2 = r0.subKeyBag
        Lc:
            r13 = r12 & 4
            if (r13 == 0) goto L12
            double r3 = r0.leaseDurationInSeconds
        L12:
            r13 = r12 & 8
            if (r13 == 0) goto L18
            java.lang.String r5 = r0.ckc
        L18:
            r13 = r12 & 16
            if (r13 == 0) goto L1e
            java.lang.Boolean r6 = r0.offlineSlotAvailable
        L1e:
            r13 = r12 & 32
            if (r13 == 0) goto L24
            java.util.List<com.apple.android.music.playback.player.kotlinlease.lease.PlaybackItem> r7 = r0.playbackItemList
        L24:
            r13 = r12 & 64
            if (r13 == 0) goto L2a
            java.lang.Double r8 = r0.status
        L2a:
            r13 = r12 & 128(0x80, float:1.8E-43)
            if (r13 == 0) goto L30
            java.lang.Integer r9 = r0.failureType
        L30:
            r13 = r12 & 256(0x100, float:3.59E-43)
            if (r13 == 0) goto L36
            com.apple.android.music.playback.player.kotlinlease.lease.StoreErrorCondition r10 = r0.error
        L36:
            r12 = r12 & 512(0x200, float:7.17E-43)
            if (r12 == 0) goto L3c
            java.lang.Integer r11 = r0.httpStatusCode
        L3c:
            r12 = r10
            r13 = r11
            r10 = r8
            r11 = r9
            r8 = r6
            r9 = r7
            r7 = r5
            r5 = r3
            r3 = r1
            r4 = r2
            r2 = r0
            com.apple.android.music.playback.player.kotlinlease.lease.LeasePlaybackResponse r0 = r2.copy(r3, r4, r5, r7, r8, r9, r10, r11, r12, r13)
            return r0
    }

    public static /* synthetic */ void getError$annotations() {
            return
    }

    public static /* synthetic */ void getKeyBag$annotations() {
            return
    }

    public static /* synthetic */ void getPlaybackItemList$annotations() {
            return
    }

    public static final /* synthetic */ void write$Self$SV_MediaPlayback_fuseRelease(com.apple.android.music.playback.player.kotlinlease.lease.LeasePlaybackResponse r5, ek.b r6, p088dk.e r7) {
            bk.c<java.lang.Object>[] r0 = com.apple.android.music.playback.player.kotlinlease.lease.LeasePlaybackResponse.$childSerializers
            boolean r1 = r6.u0(r7)
            if (r1 == 0) goto L9
            goto Ld
        L9:
            java.lang.String r1 = r5.keyBag
            if (r1 == 0) goto L15
        Ld:
            fk.o0 r1 = fk.o0.f58340a
            java.lang.String r2 = r5.keyBag
            r3 = 0
            r6.Z(r7, r3, r1, r2)
        L15:
            boolean r1 = r6.u0(r7)
            if (r1 == 0) goto L1c
            goto L20
        L1c:
            java.lang.String r1 = r5.subKeyBag
            if (r1 == 0) goto L28
        L20:
            fk.o0 r1 = fk.o0.f58340a
            java.lang.String r2 = r5.subKeyBag
            r3 = 1
            r6.Z(r7, r3, r1, r2)
        L28:
            boolean r1 = r6.u0(r7)
            if (r1 == 0) goto L2f
            goto L3c
        L2f:
            double r1 = r5.leaseDurationInSeconds
            r3 = 4648488871632306176(0x4082c00000000000, double:600.0)
            int r1 = java.lang.Double.compare(r1, r3)
            if (r1 == 0) goto L42
        L3c:
            double r1 = r5.leaseDurationInSeconds
            r3 = 2
            r6.N(r7, r3, r1)
        L42:
            boolean r1 = r6.u0(r7)
            if (r1 == 0) goto L49
            goto L4d
        L49:
            java.lang.String r1 = r5.ckc
            if (r1 == 0) goto L55
        L4d:
            fk.o0 r1 = fk.o0.f58340a
            java.lang.String r2 = r5.ckc
            r3 = 3
            r6.Z(r7, r3, r1, r2)
        L55:
            boolean r1 = r6.u0(r7)
            if (r1 == 0) goto L5c
            goto L60
        L5c:
            java.lang.Boolean r1 = r5.offlineSlotAvailable
            if (r1 == 0) goto L68
        L60:
            fk.h r1 = fk.C4965h.f58317a
            java.lang.Boolean r2 = r5.offlineSlotAvailable
            r3 = 4
            r6.Z(r7, r3, r1, r2)
        L68:
            boolean r1 = r6.u0(r7)
            if (r1 == 0) goto L6f
            goto L79
        L6f:
            java.util.List<com.apple.android.music.playback.player.kotlinlease.lease.PlaybackItem> r1 = r5.playbackItemList
            bi.x r2 = p042bi.x.f36258a
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            if (r1 != 0) goto L81
        L79:
            r1 = 5
            r2 = r0[r1]
            java.util.List<com.apple.android.music.playback.player.kotlinlease.lease.PlaybackItem> r3 = r5.playbackItemList
            r6.Z(r7, r1, r2, r3)
        L81:
            boolean r1 = r6.u0(r7)
            if (r1 == 0) goto L88
            goto L96
        L88:
            java.lang.Double r1 = r5.status
            r2 = 0
            java.lang.Double r2 = java.lang.Double.valueOf(r2)
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            if (r1 != 0) goto L9e
        L96:
            fk.t r1 = fk.C4976t.f58353a
            java.lang.Double r2 = r5.status
            r3 = 6
            r6.Z(r7, r3, r1, r2)
        L9e:
            boolean r1 = r6.u0(r7)
            if (r1 == 0) goto La5
            goto La9
        La5:
            java.lang.Integer r1 = r5.failureType
            if (r1 == 0) goto Lb1
        La9:
            fk.J r1 = fk.J.f58272a
            java.lang.Integer r2 = r5.failureType
            r3 = 7
            r6.Z(r7, r3, r1, r2)
        Lb1:
            boolean r1 = r6.u0(r7)
            if (r1 == 0) goto Lb8
            goto Lbc
        Lb8:
            com.apple.android.music.playback.player.kotlinlease.lease.StoreErrorCondition r1 = r5.error
            if (r1 == 0) goto Lc5
        Lbc:
            r1 = 8
            r0 = r0[r1]
            com.apple.android.music.playback.player.kotlinlease.lease.StoreErrorCondition r2 = r5.error
            r6.Z(r7, r1, r0, r2)
        Lc5:
            boolean r0 = r6.u0(r7)
            if (r0 == 0) goto Lcc
            goto Ld8
        Lcc:
            java.lang.Integer r0 = r5.httpStatusCode
            if (r0 != 0) goto Ld1
            goto Ld8
        Ld1:
            int r0 = r0.intValue()
            r1 = -1
            if (r0 == r1) goto Le1
        Ld8:
            fk.J r0 = fk.J.f58272a
            java.lang.Integer r5 = r5.httpStatusCode
            r1 = 9
            r6.Z(r7, r1, r0, r5)
        Le1:
            return
    }

    public final java.lang.String component1() {
            r0 = this;
            java.lang.String r0 = r0.keyBag
            return r0
    }

    public final java.lang.Integer component10() {
            r0 = this;
            java.lang.Integer r0 = r0.httpStatusCode
            return r0
    }

    public final java.lang.String component2() {
            r0 = this;
            java.lang.String r0 = r0.subKeyBag
            return r0
    }

    public final double component3() {
            r2 = this;
            double r0 = r2.leaseDurationInSeconds
            return r0
    }

    public final java.lang.String component4() {
            r0 = this;
            java.lang.String r0 = r0.ckc
            return r0
    }

    public final java.lang.Boolean component5() {
            r0 = this;
            java.lang.Boolean r0 = r0.offlineSlotAvailable
            return r0
    }

    public final java.util.List<com.apple.android.music.playback.player.kotlinlease.lease.PlaybackItem> component6() {
            r0 = this;
            java.util.List<com.apple.android.music.playback.player.kotlinlease.lease.PlaybackItem> r0 = r0.playbackItemList
            return r0
    }

    public final java.lang.Double component7() {
            r0 = this;
            java.lang.Double r0 = r0.status
            return r0
    }

    public final java.lang.Integer component8() {
            r0 = this;
            java.lang.Integer r0 = r0.failureType
            return r0
    }

    public final com.apple.android.music.playback.player.kotlinlease.lease.StoreErrorCondition component9() {
            r0 = this;
            com.apple.android.music.playback.player.kotlinlease.lease.StoreErrorCondition r0 = r0.error
            return r0
    }

    public final com.apple.android.music.playback.player.kotlinlease.lease.LeasePlaybackResponse copy(java.lang.String r1, java.lang.String r2, double r3, java.lang.String r5, java.lang.Boolean r6, java.util.List<com.apple.android.music.playback.player.kotlinlease.lease.PlaybackItem> r7, java.lang.Double r8, java.lang.Integer r9, com.apple.android.music.playback.player.kotlinlease.lease.StoreErrorCondition r10, java.lang.Integer r11) {
            r0 = this;
            com.apple.android.music.playback.player.kotlinlease.lease.LeasePlaybackResponse r0 = new com.apple.android.music.playback.player.kotlinlease.lease.LeasePlaybackResponse
            r0.<init>(r1, r2, r3, r5, r6, r7, r8, r9, r10, r11)
            return r0
    }

    public boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            boolean r1 = r8 instanceof com.apple.android.music.playback.player.kotlinlease.lease.LeasePlaybackResponse
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.playback.player.kotlinlease.lease.LeasePlaybackResponse r8 = (com.apple.android.music.playback.player.kotlinlease.lease.LeasePlaybackResponse) r8
            java.lang.String r1 = r7.keyBag
            java.lang.String r3 = r8.keyBag
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.String r1 = r7.subKeyBag
            java.lang.String r3 = r8.subKeyBag
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            double r3 = r7.leaseDurationInSeconds
            double r5 = r8.leaseDurationInSeconds
            int r1 = java.lang.Double.compare(r3, r5)
            if (r1 == 0) goto L2d
            return r2
        L2d:
            java.lang.String r1 = r7.ckc
            java.lang.String r3 = r8.ckc
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L38
            return r2
        L38:
            java.lang.Boolean r1 = r7.offlineSlotAvailable
            java.lang.Boolean r3 = r8.offlineSlotAvailable
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L43
            return r2
        L43:
            java.util.List<com.apple.android.music.playback.player.kotlinlease.lease.PlaybackItem> r1 = r7.playbackItemList
            java.util.List<com.apple.android.music.playback.player.kotlinlease.lease.PlaybackItem> r3 = r8.playbackItemList
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L4e
            return r2
        L4e:
            java.lang.Double r1 = r7.status
            java.lang.Double r3 = r8.status
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L59
            return r2
        L59:
            java.lang.Integer r1 = r7.failureType
            java.lang.Integer r3 = r8.failureType
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L64
            return r2
        L64:
            com.apple.android.music.playback.player.kotlinlease.lease.StoreErrorCondition r1 = r7.error
            com.apple.android.music.playback.player.kotlinlease.lease.StoreErrorCondition r3 = r8.error
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L6f
            return r2
        L6f:
            java.lang.Integer r7 = r7.httpStatusCode
            java.lang.Integer r8 = r8.httpStatusCode
            boolean r7 = kotlin.jvm.internal.l.c(r7, r8)
            if (r7 != 0) goto L7a
            return r2
        L7a:
            return r0
    }

    public final java.lang.String getCkc() {
            r0 = this;
            java.lang.String r0 = r0.ckc
            return r0
    }

    public final boolean getDidEndLease() {
            r4 = this;
            r0 = 3059(0xbf3, float:4.287E-42)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1 = 3060(0xbf4, float:4.288E-42)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r2 = 3062(0xbf6, float:4.291E-42)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r3 = 3084(0xc0c, float:4.322E-42)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.Integer[] r0 = new java.lang.Integer[]{r0, r1, r2, r3}
            java.util.Set r0 = p042bi.n.q0(r0)
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.lang.Integer r4 = r4.failureType
            boolean r4 = p042bi.v.T(r0, r4)
            return r4
    }

    public final com.apple.android.music.playback.player.kotlinlease.lease.StoreErrorCondition getError() {
            r0 = this;
            com.apple.android.music.playback.player.kotlinlease.lease.StoreErrorCondition r0 = r0.error
            return r0
    }

    public final java.lang.Integer getFailureType() {
            r0 = this;
            java.lang.Integer r0 = r0.failureType
            return r0
    }

    public final java.lang.Integer getHttpStatusCode() {
            r0 = this;
            java.lang.Integer r0 = r0.httpStatusCode
            return r0
    }

    public final java.lang.String getKeyBag() {
            r0 = this;
            java.lang.String r0 = r0.keyBag
            return r0
    }

    public final double getLeaseDurationInSeconds() {
            r2 = this;
            double r0 = r2.leaseDurationInSeconds
            return r0
    }

    public final java.lang.Boolean getOfflineSlotAvailable() {
            r0 = this;
            java.lang.Boolean r0 = r0.offlineSlotAvailable
            return r0
    }

    public final java.util.List<com.apple.android.music.playback.player.kotlinlease.lease.PlaybackItem> getPlaybackItemList() {
            r0 = this;
            java.util.List<com.apple.android.music.playback.player.kotlinlease.lease.PlaybackItem> r0 = r0.playbackItemList
            return r0
    }

    public final java.lang.Double getStatus() {
            r0 = this;
            java.lang.Double r0 = r0.status
            return r0
    }

    public final java.lang.String getSubKeyBag() {
            r0 = this;
            java.lang.String r0 = r0.subKeyBag
            return r0
    }

    public int hashCode() {
            r4 = this;
            java.lang.String r0 = r4.keyBag
            r1 = 0
            if (r0 != 0) goto L7
            r0 = r1
            goto Lb
        L7:
            int r0 = r0.hashCode()
        Lb:
            int r0 = r0 * 31
            java.lang.String r2 = r4.subKeyBag
            if (r2 != 0) goto L13
            r2 = r1
            goto L17
        L13:
            int r2 = r2.hashCode()
        L17:
            int r0 = r0 + r2
            int r0 = r0 * 31
            double r2 = r4.leaseDurationInSeconds
            int r2 = java.lang.Double.hashCode(r2)
            int r2 = r2 + r0
            int r2 = r2 * 31
            java.lang.String r0 = r4.ckc
            if (r0 != 0) goto L29
            r0 = r1
            goto L2d
        L29:
            int r0 = r0.hashCode()
        L2d:
            int r2 = r2 + r0
            int r2 = r2 * 31
            java.lang.Boolean r0 = r4.offlineSlotAvailable
            if (r0 != 0) goto L36
            r0 = r1
            goto L3a
        L36:
            int r0 = r0.hashCode()
        L3a:
            int r2 = r2 + r0
            int r2 = r2 * 31
            java.util.List<com.apple.android.music.playback.player.kotlinlease.lease.PlaybackItem> r0 = r4.playbackItemList
            if (r0 != 0) goto L43
            r0 = r1
            goto L47
        L43:
            int r0 = r0.hashCode()
        L47:
            int r2 = r2 + r0
            int r2 = r2 * 31
            java.lang.Double r0 = r4.status
            if (r0 != 0) goto L50
            r0 = r1
            goto L54
        L50:
            int r0 = r0.hashCode()
        L54:
            int r2 = r2 + r0
            int r2 = r2 * 31
            java.lang.Integer r0 = r4.failureType
            if (r0 != 0) goto L5d
            r0 = r1
            goto L61
        L5d:
            int r0 = r0.hashCode()
        L61:
            int r2 = r2 + r0
            int r2 = r2 * 31
            com.apple.android.music.playback.player.kotlinlease.lease.StoreErrorCondition r0 = r4.error
            if (r0 != 0) goto L6a
            r0 = r1
            goto L6e
        L6a:
            int r0 = r0.hashCode()
        L6e:
            int r2 = r2 + r0
            int r2 = r2 * 31
            java.lang.Integer r4 = r4.httpStatusCode
            if (r4 != 0) goto L76
            goto L7a
        L76:
            int r1 = r4.hashCode()
        L7a:
            int r2 = r2 + r1
            return r2
    }

    public java.lang.String toString() {
            r13 = this;
            java.lang.String r0 = r13.keyBag
            java.lang.String r1 = r13.subKeyBag
            double r2 = r13.leaseDurationInSeconds
            java.lang.String r4 = r13.ckc
            java.lang.Boolean r5 = r13.offlineSlotAvailable
            java.util.List<com.apple.android.music.playback.player.kotlinlease.lease.PlaybackItem> r6 = r13.playbackItemList
            java.lang.Double r7 = r13.status
            java.lang.Integer r8 = r13.failureType
            com.apple.android.music.playback.player.kotlinlease.lease.StoreErrorCondition r9 = r13.error
            java.lang.Integer r13 = r13.httpStatusCode
            java.lang.String r10 = "LeasePlaybackResponse(keyBag="
            java.lang.String r11 = ", subKeyBag="
            java.lang.String r12 = ", leaseDurationInSeconds="
            java.lang.StringBuilder r0 = A6.m.b(r10, r0, r11, r1, r12)
            r0.append(r2)
            java.lang.String r1 = ", ckc="
            r0.append(r1)
            r0.append(r4)
            java.lang.String r1 = ", offlineSlotAvailable="
            r0.append(r1)
            r0.append(r5)
            java.lang.String r1 = ", playbackItemList="
            r0.append(r1)
            r0.append(r6)
            java.lang.String r1 = ", status="
            r0.append(r1)
            r0.append(r7)
            java.lang.String r1 = ", failureType="
            r0.append(r1)
            r0.append(r8)
            java.lang.String r1 = ", error="
            r0.append(r1)
            r0.append(r9)
            java.lang.String r1 = ", httpStatusCode="
            r0.append(r1)
            r0.append(r13)
            java.lang.String r13 = ")"
            r0.append(r13)
            java.lang.String r13 = r0.toString()
            return r13
    }
}
