package com.apple.android.music.playback.player.kotlinlease.lease;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\t\u0004\u0005\u0006\u0007\b\t\n\u000b\fB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\t\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015¨\u0006\u0016"}, d2 = {"Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation;", "", "<init>", "()V", "RequestAsset", "RequestLease", "GetLeaseInfo", "IsLeaseExpired", "SetAutoRefresh", "RefreshNow", "EndLease", "CancelPending", "Release", "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$CancelPending;", "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$EndLease;", "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$GetLeaseInfo;", "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$IsLeaseExpired;", "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RefreshNow;", "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$Release;", "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;", "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestLease;", "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$SetAutoRefresh;", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class LeaseOperation {

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$CancelPending;", "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation;", "<init>", "()V", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class CancelPending extends com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation {
        public static final com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation.CancelPending INSTANCE = null;

        static {
                com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation$CancelPending r0 = new com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation$CancelPending
                r0.<init>()
                com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation.CancelPending.INSTANCE = r0
                return
        }

        private CancelPending() {
                r1 = this;
                r0 = 0
                r1.<init>(r0)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$EndLease;", "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation;", "<init>", "()V", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class EndLease extends com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation {
        public static final com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation.EndLease INSTANCE = null;

        static {
                com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation$EndLease r0 = new com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation$EndLease
                r0.<init>()
                com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation.EndLease.INSTANCE = r0
                return
        }

        private EndLease() {
                r1 = this;
                r0 = 0
                r1.<init>(r0)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ \u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0016\u0010\b¨\u0006\u0017"}, d2 = {"Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$GetLeaseInfo;", "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation;", "LNj/r;", "", "result", "<init>", "(LNj/r;)V", "component1", "()LNj/r;", "copy", "(LNj/r;)Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$GetLeaseInfo;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "LNj/r;", "getResult", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class GetLeaseInfo extends com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation {
        private final Nj.r<java.lang.String> result;

        public GetLeaseInfo(Nj.r<java.lang.String> r2) {
                r1 = this;
                java.lang.String r0 = "result"
                kotlin.jvm.internal.l.g(r2, r0)
                r0 = 0
                r1.<init>(r0)
                r1.result = r2
                return
        }

        public static /* synthetic */ com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation.GetLeaseInfo copy$default(com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation.GetLeaseInfo r0, Nj.r r1, int r2, java.lang.Object r3) {
                r2 = r2 & 1
                if (r2 == 0) goto L6
                Nj.r<java.lang.String> r1 = r0.result
            L6:
                com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation$GetLeaseInfo r0 = r0.copy(r1)
                return r0
        }

        public final Nj.r<java.lang.String> component1() {
                r0 = this;
                Nj.r<java.lang.String> r0 = r0.result
                return r0
        }

        public final com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation.GetLeaseInfo copy(Nj.r<java.lang.String> r1) {
                r0 = this;
                java.lang.String r0 = "result"
                kotlin.jvm.internal.l.g(r1, r0)
                com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation$GetLeaseInfo r0 = new com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation$GetLeaseInfo
                r0.<init>(r1)
                return r0
        }

        public boolean equals(java.lang.Object r4) {
                r3 = this;
                r0 = 1
                if (r3 != r4) goto L4
                return r0
            L4:
                boolean r1 = r4 instanceof com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation.GetLeaseInfo
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation$GetLeaseInfo r4 = (com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation.GetLeaseInfo) r4
                Nj.r<java.lang.String> r3 = r3.result
                Nj.r<java.lang.String> r4 = r4.result
                boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
                if (r3 != 0) goto L17
                return r2
            L17:
                return r0
        }

        public final Nj.r<java.lang.String> getResult() {
                r0 = this;
                Nj.r<java.lang.String> r0 = r0.result
                return r0
        }

        public int hashCode() {
                r0 = this;
                Nj.r<java.lang.String> r0 = r0.result
                int r0 = r0.hashCode()
                return r0
        }

        public java.lang.String toString() {
                r2 = this;
                Nj.r<java.lang.String> r2 = r2.result
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "GetLeaseInfo(result="
                r0.<init>(r1)
                r0.append(r2)
                java.lang.String r2 = ")"
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ \u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00032\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0016\u0010\b¨\u0006\u0017"}, d2 = {"Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$IsLeaseExpired;", "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation;", "LNj/r;", "", "result", "<init>", "(LNj/r;)V", "component1", "()LNj/r;", "copy", "(LNj/r;)Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$IsLeaseExpired;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "LNj/r;", "getResult", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class IsLeaseExpired extends com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation {
        private final Nj.r<java.lang.Boolean> result;

        public IsLeaseExpired(Nj.r<java.lang.Boolean> r2) {
                r1 = this;
                java.lang.String r0 = "result"
                kotlin.jvm.internal.l.g(r2, r0)
                r0 = 0
                r1.<init>(r0)
                r1.result = r2
                return
        }

        public static /* synthetic */ com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation.IsLeaseExpired copy$default(com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation.IsLeaseExpired r0, Nj.r r1, int r2, java.lang.Object r3) {
                r2 = r2 & 1
                if (r2 == 0) goto L6
                Nj.r<java.lang.Boolean> r1 = r0.result
            L6:
                com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation$IsLeaseExpired r0 = r0.copy(r1)
                return r0
        }

        public final Nj.r<java.lang.Boolean> component1() {
                r0 = this;
                Nj.r<java.lang.Boolean> r0 = r0.result
                return r0
        }

        public final com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation.IsLeaseExpired copy(Nj.r<java.lang.Boolean> r1) {
                r0 = this;
                java.lang.String r0 = "result"
                kotlin.jvm.internal.l.g(r1, r0)
                com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation$IsLeaseExpired r0 = new com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation$IsLeaseExpired
                r0.<init>(r1)
                return r0
        }

        public boolean equals(java.lang.Object r4) {
                r3 = this;
                r0 = 1
                if (r3 != r4) goto L4
                return r0
            L4:
                boolean r1 = r4 instanceof com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation.IsLeaseExpired
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation$IsLeaseExpired r4 = (com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation.IsLeaseExpired) r4
                Nj.r<java.lang.Boolean> r3 = r3.result
                Nj.r<java.lang.Boolean> r4 = r4.result
                boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
                if (r3 != 0) goto L17
                return r2
            L17:
                return r0
        }

        public final Nj.r<java.lang.Boolean> getResult() {
                r0 = this;
                Nj.r<java.lang.Boolean> r0 = r0.result
                return r0
        }

        public int hashCode() {
                r0 = this;
                Nj.r<java.lang.Boolean> r0 = r0.result
                int r0 = r0.hashCode()
                return r0
        }

        public java.lang.String toString() {
                r2 = this;
                Nj.r<java.lang.Boolean> r2 = r2.result
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "IsLeaseExpired(result="
                r0.<init>(r1)
                r0.append(r2)
                java.lang.String r2 = ")"
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RefreshNow;", "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation;", "<init>", "()V", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class RefreshNow extends com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation {
        public static final com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation.RefreshNow INSTANCE = null;

        static {
                com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation$RefreshNow r0 = new com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation$RefreshNow
                r0.<init>()
                com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation.RefreshNow.INSTANCE = r0
                return
        }

        private RefreshNow() {
                r1 = this;
                r0 = 0
                r1.<init>(r0)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$Release;", "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation;", "<init>", "()V", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Release extends com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation {
        public static final com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation.Release INSTANCE = null;

        static {
                com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation$Release r0 = new com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation$Release
                r0.<init>()
                com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation.Release.INSTANCE = r0
                return
        }

        private Release() {
                r1 = this;
                r0 = 0
                r1.<init>(r0)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0012\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t\u0012\b\b\u0002\u0010\r\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0016\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u001c\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\tHÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0012J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ`\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\u0014\b\u0002\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t2\b\b\u0002\u0010\r\u001a\u00020\u00022\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001bJ\u0010\u0010 \u001a\u00020\u001fHÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010$\u001a\u00020\u00072\b\u0010#\u001a\u0004\u0018\u00010\"HÖ\u0003¢\u0006\u0004\b$\u0010%R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010&\u001a\u0004\b'\u0010\u0012R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010(\u001a\u0004\b)\u0010\u0014R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010*\u001a\u0004\b+\u0010\u0016R#\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t8\u0006¢\u0006\f\n\u0004\b\f\u0010,\u001a\u0004\b-\u0010\u0018R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010&\u001a\u0004\b.\u0010\u0012R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u000e\u0010/\u001a\u0004\b0\u0010\u001b¨\u00061"}, d2 = {"Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;", "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation;", "", "itemId", "", "", "flavors", "", "forceLeaseAcquisition", "LNj/r;", "Lai/q;", "Lcom/apple/android/music/playback/model/MediaAssetInfo;", "result", "sequence", "playbackQueryParams", "<init>", "(JLjava/util/List;ZLNj/r;JLjava/lang/String;)V", "component1", "()J", "component2", "()Ljava/util/List;", "component3", "()Z", "component4", "()LNj/r;", "component5", "component6", "()Ljava/lang/String;", "copy", "(JLjava/util/List;ZLNj/r;JLjava/lang/String;)Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "J", "getItemId", "Ljava/util/List;", "getFlavors", "Z", "getForceLeaseAcquisition", "LNj/r;", "getResult", "getSequence", "Ljava/lang/String;", "getPlaybackQueryParams", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class RequestAsset extends com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation {
        private final java.util.List<java.lang.String> flavors;
        private final boolean forceLeaseAcquisition;
        private final long itemId;
        private final java.lang.String playbackQueryParams;
        private final Nj.r<p020ai.q<com.apple.android.music.playback.model.MediaAssetInfo>> result;
        private final long sequence;

        public RequestAsset(long r2, java.util.List<java.lang.String> r4, boolean r5, Nj.r<p020ai.q<com.apple.android.music.playback.model.MediaAssetInfo>> r6, long r7, java.lang.String r9) {
                r1 = this;
                java.lang.String r0 = "flavors"
                kotlin.jvm.internal.l.g(r4, r0)
                java.lang.String r0 = "result"
                kotlin.jvm.internal.l.g(r6, r0)
                r0 = 0
                r1.<init>(r0)
                r1.itemId = r2
                r1.flavors = r4
                r1.forceLeaseAcquisition = r5
                r1.result = r6
                r1.sequence = r7
                r1.playbackQueryParams = r9
                return
        }

        public /* synthetic */ RequestAsset(long r12, java.util.List r14, boolean r15, Nj.r r16, long r17, java.lang.String r19, int r20, kotlin.jvm.internal.C5263g r21) {
                r11 = this;
                r0 = r20 & 16
                if (r0 == 0) goto L8
                r0 = 0
                r8 = r0
                goto La
            L8:
                r8 = r17
            La:
                r0 = r20 & 32
                if (r0 == 0) goto L17
                r0 = 0
                r10 = r0
            L10:
                r2 = r11
                r3 = r12
                r5 = r14
                r6 = r15
                r7 = r16
                goto L1a
            L17:
                r10 = r19
                goto L10
            L1a:
                r2.<init>(r3, r5, r6, r7, r8, r10)
                return
        }

        public static /* synthetic */ com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation.RequestAsset copy$default(com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation.RequestAsset r9, long r10, java.util.List r12, boolean r13, Nj.r r14, long r15, java.lang.String r17, int r18, java.lang.Object r19) {
                r0 = r18 & 1
                if (r0 == 0) goto L6
                long r10 = r9.itemId
            L6:
                r1 = r10
                r10 = r18 & 2
                if (r10 == 0) goto Ld
                java.util.List<java.lang.String> r12 = r9.flavors
            Ld:
                r3 = r12
                r10 = r18 & 4
                if (r10 == 0) goto L14
                boolean r13 = r9.forceLeaseAcquisition
            L14:
                r4 = r13
                r10 = r18 & 8
                if (r10 == 0) goto L1b
                Nj.r<ai.q<com.apple.android.music.playback.model.MediaAssetInfo>> r14 = r9.result
            L1b:
                r5 = r14
                r10 = r18 & 16
                if (r10 == 0) goto L24
                long r10 = r9.sequence
                r6 = r10
                goto L25
            L24:
                r6 = r15
            L25:
                r10 = r18 & 32
                if (r10 == 0) goto L2e
                java.lang.String r10 = r9.playbackQueryParams
                r8 = r10
            L2c:
                r0 = r9
                goto L31
            L2e:
                r8 = r17
                goto L2c
            L31:
                com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation$RequestAsset r9 = r0.copy(r1, r3, r4, r5, r6, r8)
                return r9
        }

        public final long component1() {
                r2 = this;
                long r0 = r2.itemId
                return r0
        }

        public final java.util.List<java.lang.String> component2() {
                r0 = this;
                java.util.List<java.lang.String> r0 = r0.flavors
                return r0
        }

        public final boolean component3() {
                r0 = this;
                boolean r0 = r0.forceLeaseAcquisition
                return r0
        }

        public final Nj.r<p020ai.q<com.apple.android.music.playback.model.MediaAssetInfo>> component4() {
                r0 = this;
                Nj.r<ai.q<com.apple.android.music.playback.model.MediaAssetInfo>> r0 = r0.result
                return r0
        }

        public final long component5() {
                r2 = this;
                long r0 = r2.sequence
                return r0
        }

        public final java.lang.String component6() {
                r0 = this;
                java.lang.String r0 = r0.playbackQueryParams
                return r0
        }

        public final com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation.RequestAsset copy(long r10, java.util.List<java.lang.String> r12, boolean r13, Nj.r<p020ai.q<com.apple.android.music.playback.model.MediaAssetInfo>> r14, long r15, java.lang.String r17) {
                r9 = this;
                java.lang.String r9 = "flavors"
                kotlin.jvm.internal.l.g(r12, r9)
                java.lang.String r9 = "result"
                kotlin.jvm.internal.l.g(r14, r9)
                com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation$RequestAsset r0 = new com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation$RequestAsset
                r1 = r10
                r3 = r12
                r4 = r13
                r5 = r14
                r6 = r15
                r8 = r17
                r0.<init>(r1, r3, r4, r5, r6, r8)
                return r0
        }

        public boolean equals(java.lang.Object r8) {
                r7 = this;
                r0 = 1
                if (r7 != r8) goto L4
                return r0
            L4:
                boolean r1 = r8 instanceof com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation.RequestAsset
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation$RequestAsset r8 = (com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation.RequestAsset) r8
                long r3 = r7.itemId
                long r5 = r8.itemId
                int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r1 == 0) goto L15
                return r2
            L15:
                java.util.List<java.lang.String> r1 = r7.flavors
                java.util.List<java.lang.String> r3 = r8.flavors
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L20
                return r2
            L20:
                boolean r1 = r7.forceLeaseAcquisition
                boolean r3 = r8.forceLeaseAcquisition
                if (r1 == r3) goto L27
                return r2
            L27:
                Nj.r<ai.q<com.apple.android.music.playback.model.MediaAssetInfo>> r1 = r7.result
                Nj.r<ai.q<com.apple.android.music.playback.model.MediaAssetInfo>> r3 = r8.result
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L32
                return r2
            L32:
                long r3 = r7.sequence
                long r5 = r8.sequence
                int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r1 == 0) goto L3b
                return r2
            L3b:
                java.lang.String r7 = r7.playbackQueryParams
                java.lang.String r8 = r8.playbackQueryParams
                boolean r7 = kotlin.jvm.internal.l.c(r7, r8)
                if (r7 != 0) goto L46
                return r2
            L46:
                return r0
        }

        public final java.util.List<java.lang.String> getFlavors() {
                r0 = this;
                java.util.List<java.lang.String> r0 = r0.flavors
                return r0
        }

        public final boolean getForceLeaseAcquisition() {
                r0 = this;
                boolean r0 = r0.forceLeaseAcquisition
                return r0
        }

        public final long getItemId() {
                r2 = this;
                long r0 = r2.itemId
                return r0
        }

        public final java.lang.String getPlaybackQueryParams() {
                r0 = this;
                java.lang.String r0 = r0.playbackQueryParams
                return r0
        }

        public final Nj.r<p020ai.q<com.apple.android.music.playback.model.MediaAssetInfo>> getResult() {
                r0 = this;
                Nj.r<ai.q<com.apple.android.music.playback.model.MediaAssetInfo>> r0 = r0.result
                return r0
        }

        public final long getSequence() {
                r2 = this;
                long r0 = r2.sequence
                return r0
        }

        public int hashCode() {
                r5 = this;
                long r0 = r5.itemId
                int r0 = java.lang.Long.hashCode(r0)
                r1 = 31
                int r0 = r0 * r1
                java.util.List<java.lang.String> r2 = r5.flavors
                int r0 = F9.i.d(r0, r1, r2)
                boolean r2 = r5.forceLeaseAcquisition
                int r0 = F9.j.b(r0, r1, r2)
                Nj.r<ai.q<com.apple.android.music.playback.model.MediaAssetInfo>> r2 = r5.result
                int r2 = r2.hashCode()
                int r2 = r2 + r0
                int r2 = r2 * r1
                long r3 = r5.sequence
                int r0 = F9.h.b(r2, r1, r3)
                java.lang.String r5 = r5.playbackQueryParams
                if (r5 != 0) goto L29
                r5 = 0
                goto L2d
            L29:
                int r5 = r5.hashCode()
            L2d:
                int r0 = r0 + r5
                return r0
        }

        public java.lang.String toString() {
                r9 = this;
                long r0 = r9.itemId
                java.util.List<java.lang.String> r2 = r9.flavors
                boolean r3 = r9.forceLeaseAcquisition
                Nj.r<ai.q<com.apple.android.music.playback.model.MediaAssetInfo>> r4 = r9.result
                long r5 = r9.sequence
                java.lang.String r9 = r9.playbackQueryParams
                java.lang.StringBuilder r7 = new java.lang.StringBuilder
                java.lang.String r8 = "RequestAsset(itemId="
                r7.<init>(r8)
                r7.append(r0)
                java.lang.String r0 = ", flavors="
                r7.append(r0)
                r7.append(r2)
                java.lang.String r0 = ", forceLeaseAcquisition="
                r7.append(r0)
                r7.append(r3)
                java.lang.String r0 = ", result="
                r7.append(r0)
                r7.append(r4)
                java.lang.String r0 = ", sequence="
                java.lang.String r1 = ", playbackQueryParams="
                J3.B.c(r7, r0, r5, r1)
                java.lang.String r0 = ")"
                java.lang.String r9 = J3.B.a(r7, r9, r0)
                return r9
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ*\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00022\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\tR\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestLease;", "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation;", "", "forceLeaseAcquisition", "LNj/r;", "result", "<init>", "(ZLNj/r;)V", "component1", "()Z", "component2", "()LNj/r;", "copy", "(ZLNj/r;)Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestLease;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "getForceLeaseAcquisition", "LNj/r;", "getResult", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class RequestLease extends com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation {
        private final boolean forceLeaseAcquisition;
        private final Nj.r<java.lang.Boolean> result;

        public RequestLease(boolean r2, Nj.r<java.lang.Boolean> r3) {
                r1 = this;
                java.lang.String r0 = "result"
                kotlin.jvm.internal.l.g(r3, r0)
                r0 = 0
                r1.<init>(r0)
                r1.forceLeaseAcquisition = r2
                r1.result = r3
                return
        }

        public static /* synthetic */ com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation.RequestLease copy$default(com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation.RequestLease r0, boolean r1, Nj.r r2, int r3, java.lang.Object r4) {
                r4 = r3 & 1
                if (r4 == 0) goto L6
                boolean r1 = r0.forceLeaseAcquisition
            L6:
                r3 = r3 & 2
                if (r3 == 0) goto Lc
                Nj.r<java.lang.Boolean> r2 = r0.result
            Lc:
                com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation$RequestLease r0 = r0.copy(r1, r2)
                return r0
        }

        public final boolean component1() {
                r0 = this;
                boolean r0 = r0.forceLeaseAcquisition
                return r0
        }

        public final Nj.r<java.lang.Boolean> component2() {
                r0 = this;
                Nj.r<java.lang.Boolean> r0 = r0.result
                return r0
        }

        public final com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation.RequestLease copy(boolean r1, Nj.r<java.lang.Boolean> r2) {
                r0 = this;
                java.lang.String r0 = "result"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation$RequestLease r0 = new com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation$RequestLease
                r0.<init>(r1, r2)
                return r0
        }

        public boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation.RequestLease
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation$RequestLease r5 = (com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation.RequestLease) r5
                boolean r1 = r4.forceLeaseAcquisition
                boolean r3 = r5.forceLeaseAcquisition
                if (r1 == r3) goto L13
                return r2
            L13:
                Nj.r<java.lang.Boolean> r4 = r4.result
                Nj.r<java.lang.Boolean> r5 = r5.result
                boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
                if (r4 != 0) goto L1e
                return r2
            L1e:
                return r0
        }

        public final boolean getForceLeaseAcquisition() {
                r0 = this;
                boolean r0 = r0.forceLeaseAcquisition
                return r0
        }

        public final Nj.r<java.lang.Boolean> getResult() {
                r0 = this;
                Nj.r<java.lang.Boolean> r0 = r0.result
                return r0
        }

        public int hashCode() {
                r1 = this;
                boolean r0 = r1.forceLeaseAcquisition
                int r0 = java.lang.Boolean.hashCode(r0)
                int r0 = r0 * 31
                Nj.r<java.lang.Boolean> r1 = r1.result
                int r1 = r1.hashCode()
                int r1 = r1 + r0
                return r1
        }

        public java.lang.String toString() {
                r3 = this;
                boolean r0 = r3.forceLeaseAcquisition
                Nj.r<java.lang.Boolean> r3 = r3.result
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r2 = "RequestLease(forceLeaseAcquisition="
                r1.<init>(r2)
                r1.append(r0)
                java.lang.String r0 = ", result="
                r1.append(r0)
                r1.append(r3)
                java.lang.String r3 = ")"
                r1.append(r3)
                java.lang.String r3 = r1.toString()
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$SetAutoRefresh;", "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation;", "enabled", "", "<init>", "(Z)V", "getEnabled", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class SetAutoRefresh extends com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation {
        private final boolean enabled;

        public SetAutoRefresh(boolean r2) {
                r1 = this;
                r0 = 0
                r1.<init>(r0)
                r1.enabled = r2
                return
        }

        public static /* synthetic */ com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation.SetAutoRefresh copy$default(com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation.SetAutoRefresh r0, boolean r1, int r2, java.lang.Object r3) {
                r2 = r2 & 1
                if (r2 == 0) goto L6
                boolean r1 = r0.enabled
            L6:
                com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation$SetAutoRefresh r0 = r0.copy(r1)
                return r0
        }

        public final boolean component1() {
                r0 = this;
                boolean r0 = r0.enabled
                return r0
        }

        public final com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation.SetAutoRefresh copy(boolean r1) {
                r0 = this;
                com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation$SetAutoRefresh r0 = new com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation$SetAutoRefresh
                r0.<init>(r1)
                return r0
        }

        public boolean equals(java.lang.Object r4) {
                r3 = this;
                r0 = 1
                if (r3 != r4) goto L4
                return r0
            L4:
                boolean r1 = r4 instanceof com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation.SetAutoRefresh
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation$SetAutoRefresh r4 = (com.apple.android.music.playback.player.kotlinlease.lease.LeaseOperation.SetAutoRefresh) r4
                boolean r3 = r3.enabled
                boolean r4 = r4.enabled
                if (r3 == r4) goto L13
                return r2
            L13:
                return r0
        }

        public final boolean getEnabled() {
                r0 = this;
                boolean r0 = r0.enabled
                return r0
        }

        public int hashCode() {
                r0 = this;
                boolean r0 = r0.enabled
                int r0 = java.lang.Boolean.hashCode(r0)
                return r0
        }

        public java.lang.String toString() {
                r2 = this;
                boolean r2 = r2.enabled
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "SetAutoRefresh(enabled="
                r0.<init>(r1)
                r0.append(r2)
                java.lang.String r2 = ")"
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    private LeaseOperation() {
            r0 = this;
            r0.<init>()
            return
    }

    public /* synthetic */ LeaseOperation(kotlin.jvm.internal.C5263g r1) {
            r0 = this;
            r0.<init>()
            return
    }
}
