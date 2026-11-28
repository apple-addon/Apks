package com.apple.android.music.player.mediarouter.cast;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/apple/android/music/player/mediarouter/cast/CastSessionState;", "", "<init>", "()V", "Connecting", "Connected", "Disconnecting", "Disconnected", "Lcom/apple/android/music/player/mediarouter/cast/CastSessionState$Connected;", "Lcom/apple/android/music/player/mediarouter/cast/CastSessionState$Connecting;", "Lcom/apple/android/music/player/mediarouter/cast/CastSessionState$Disconnected;", "Lcom/apple/android/music/player/mediarouter/cast/CastSessionState$Disconnecting;", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class CastSessionState {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007¨\u0006\u0017"}, d2 = {"Lcom/apple/android/music/player/mediarouter/cast/CastSessionState$Connected;", "Lcom/apple/android/music/player/mediarouter/cast/CastSessionState;", "Lce/e;", "session", "<init>", "(Lce/e;)V", "component1", "()Lce/e;", "copy", "(Lce/e;)Lcom/apple/android/music/player/mediarouter/cast/CastSessionState$Connected;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lce/e;", "getSession", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Connected extends com.apple.android.music.player.mediarouter.cast.CastSessionState {
        public static final int $stable = 8;
        private final p060ce.C3205e session;

        public Connected(p060ce.C3205e r2) {
                r1 = this;
                java.lang.String r0 = "session"
                kotlin.jvm.internal.l.g(r2, r0)
                r0 = 0
                r1.<init>(r0)
                r1.session = r2
                return
        }

        public static /* synthetic */ com.apple.android.music.player.mediarouter.cast.CastSessionState.Connected copy$default(com.apple.android.music.player.mediarouter.cast.CastSessionState.Connected r0, p060ce.C3205e r1, int r2, java.lang.Object r3) {
                r2 = r2 & 1
                if (r2 == 0) goto L6
                ce.e r1 = r0.session
            L6:
                com.apple.android.music.player.mediarouter.cast.CastSessionState$Connected r0 = r0.copy(r1)
                return r0
        }

        public final p060ce.C3205e component1() {
                r0 = this;
                ce.e r0 = r0.session
                return r0
        }

        public final com.apple.android.music.player.mediarouter.cast.CastSessionState.Connected copy(p060ce.C3205e r1) {
                r0 = this;
                java.lang.String r0 = "session"
                kotlin.jvm.internal.l.g(r1, r0)
                com.apple.android.music.player.mediarouter.cast.CastSessionState$Connected r0 = new com.apple.android.music.player.mediarouter.cast.CastSessionState$Connected
                r0.<init>(r1)
                return r0
        }

        public boolean equals(java.lang.Object r4) {
                r3 = this;
                r0 = 1
                if (r3 != r4) goto L4
                return r0
            L4:
                boolean r1 = r4 instanceof com.apple.android.music.player.mediarouter.cast.CastSessionState.Connected
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.android.music.player.mediarouter.cast.CastSessionState$Connected r4 = (com.apple.android.music.player.mediarouter.cast.CastSessionState.Connected) r4
                ce.e r3 = r3.session
                ce.e r4 = r4.session
                boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
                if (r3 != 0) goto L17
                return r2
            L17:
                return r0
        }

        public final p060ce.C3205e getSession() {
                r0 = this;
                ce.e r0 = r0.session
                return r0
        }

        public int hashCode() {
                r0 = this;
                ce.e r0 = r0.session
                int r0 = r0.hashCode()
                return r0
        }

        public java.lang.String toString() {
                r2 = this;
                ce.e r2 = r2.session
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Connected(session="
                r0.<init>(r1)
                r0.append(r2)
                java.lang.String r2 = ")"
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007¨\u0006\u0017"}, d2 = {"Lcom/apple/android/music/player/mediarouter/cast/CastSessionState$Connecting;", "Lcom/apple/android/music/player/mediarouter/cast/CastSessionState;", "Lce/e;", "session", "<init>", "(Lce/e;)V", "component1", "()Lce/e;", "copy", "(Lce/e;)Lcom/apple/android/music/player/mediarouter/cast/CastSessionState$Connecting;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lce/e;", "getSession", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Connecting extends com.apple.android.music.player.mediarouter.cast.CastSessionState {
        public static final int $stable = 8;
        private final p060ce.C3205e session;

        public Connecting(p060ce.C3205e r2) {
                r1 = this;
                java.lang.String r0 = "session"
                kotlin.jvm.internal.l.g(r2, r0)
                r0 = 0
                r1.<init>(r0)
                r1.session = r2
                return
        }

        public static /* synthetic */ com.apple.android.music.player.mediarouter.cast.CastSessionState.Connecting copy$default(com.apple.android.music.player.mediarouter.cast.CastSessionState.Connecting r0, p060ce.C3205e r1, int r2, java.lang.Object r3) {
                r2 = r2 & 1
                if (r2 == 0) goto L6
                ce.e r1 = r0.session
            L6:
                com.apple.android.music.player.mediarouter.cast.CastSessionState$Connecting r0 = r0.copy(r1)
                return r0
        }

        public final p060ce.C3205e component1() {
                r0 = this;
                ce.e r0 = r0.session
                return r0
        }

        public final com.apple.android.music.player.mediarouter.cast.CastSessionState.Connecting copy(p060ce.C3205e r1) {
                r0 = this;
                java.lang.String r0 = "session"
                kotlin.jvm.internal.l.g(r1, r0)
                com.apple.android.music.player.mediarouter.cast.CastSessionState$Connecting r0 = new com.apple.android.music.player.mediarouter.cast.CastSessionState$Connecting
                r0.<init>(r1)
                return r0
        }

        public boolean equals(java.lang.Object r4) {
                r3 = this;
                r0 = 1
                if (r3 != r4) goto L4
                return r0
            L4:
                boolean r1 = r4 instanceof com.apple.android.music.player.mediarouter.cast.CastSessionState.Connecting
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.android.music.player.mediarouter.cast.CastSessionState$Connecting r4 = (com.apple.android.music.player.mediarouter.cast.CastSessionState.Connecting) r4
                ce.e r3 = r3.session
                ce.e r4 = r4.session
                boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
                if (r3 != 0) goto L17
                return r2
            L17:
                return r0
        }

        public final p060ce.C3205e getSession() {
                r0 = this;
                ce.e r0 = r0.session
                return r0
        }

        public int hashCode() {
                r0 = this;
                ce.e r0 = r0.session
                int r0 = r0.hashCode()
                return r0
        }

        public java.lang.String toString() {
                r2 = this;
                ce.e r2 = r2.session
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Connecting(session="
                r0.<init>(r1)
                r0.append(r2)
                java.lang.String r2 = ")"
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/apple/android/music/player/mediarouter/cast/CastSessionState$Disconnected;", "Lcom/apple/android/music/player/mediarouter/cast/CastSessionState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Disconnected extends com.apple.android.music.player.mediarouter.cast.CastSessionState {
        public static final int $stable = 0;
        public static final com.apple.android.music.player.mediarouter.cast.CastSessionState.Disconnected INSTANCE = null;

        static {
                com.apple.android.music.player.mediarouter.cast.CastSessionState$Disconnected r0 = new com.apple.android.music.player.mediarouter.cast.CastSessionState$Disconnected
                r0.<init>()
                com.apple.android.music.player.mediarouter.cast.CastSessionState.Disconnected.INSTANCE = r0
                return
        }

        private Disconnected() {
                r1 = this;
                r0 = 0
                r1.<init>(r0)
                return
        }

        public boolean equals(java.lang.Object r2) {
                r1 = this;
                r0 = 1
                if (r1 != r2) goto L4
                return r0
            L4:
                boolean r1 = r2 instanceof com.apple.android.music.player.mediarouter.cast.CastSessionState.Disconnected
                if (r1 != 0) goto La
                r1 = 0
                return r1
            La:
                return r0
        }

        public int hashCode() {
                r0 = this;
                r0 = 482834949(0x1cc77a05, float:1.3200257E-21)
                return r0
        }

        public java.lang.String toString() {
                r0 = this;
                java.lang.String r0 = "Disconnected"
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007¨\u0006\u0017"}, d2 = {"Lcom/apple/android/music/player/mediarouter/cast/CastSessionState$Disconnecting;", "Lcom/apple/android/music/player/mediarouter/cast/CastSessionState;", "Lce/e;", "session", "<init>", "(Lce/e;)V", "component1", "()Lce/e;", "copy", "(Lce/e;)Lcom/apple/android/music/player/mediarouter/cast/CastSessionState$Disconnecting;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lce/e;", "getSession", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Disconnecting extends com.apple.android.music.player.mediarouter.cast.CastSessionState {
        public static final int $stable = 8;
        private final p060ce.C3205e session;

        public Disconnecting(p060ce.C3205e r2) {
                r1 = this;
                java.lang.String r0 = "session"
                kotlin.jvm.internal.l.g(r2, r0)
                r0 = 0
                r1.<init>(r0)
                r1.session = r2
                return
        }

        public static /* synthetic */ com.apple.android.music.player.mediarouter.cast.CastSessionState.Disconnecting copy$default(com.apple.android.music.player.mediarouter.cast.CastSessionState.Disconnecting r0, p060ce.C3205e r1, int r2, java.lang.Object r3) {
                r2 = r2 & 1
                if (r2 == 0) goto L6
                ce.e r1 = r0.session
            L6:
                com.apple.android.music.player.mediarouter.cast.CastSessionState$Disconnecting r0 = r0.copy(r1)
                return r0
        }

        public final p060ce.C3205e component1() {
                r0 = this;
                ce.e r0 = r0.session
                return r0
        }

        public final com.apple.android.music.player.mediarouter.cast.CastSessionState.Disconnecting copy(p060ce.C3205e r1) {
                r0 = this;
                java.lang.String r0 = "session"
                kotlin.jvm.internal.l.g(r1, r0)
                com.apple.android.music.player.mediarouter.cast.CastSessionState$Disconnecting r0 = new com.apple.android.music.player.mediarouter.cast.CastSessionState$Disconnecting
                r0.<init>(r1)
                return r0
        }

        public boolean equals(java.lang.Object r4) {
                r3 = this;
                r0 = 1
                if (r3 != r4) goto L4
                return r0
            L4:
                boolean r1 = r4 instanceof com.apple.android.music.player.mediarouter.cast.CastSessionState.Disconnecting
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.android.music.player.mediarouter.cast.CastSessionState$Disconnecting r4 = (com.apple.android.music.player.mediarouter.cast.CastSessionState.Disconnecting) r4
                ce.e r3 = r3.session
                ce.e r4 = r4.session
                boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
                if (r3 != 0) goto L17
                return r2
            L17:
                return r0
        }

        public final p060ce.C3205e getSession() {
                r0 = this;
                ce.e r0 = r0.session
                return r0
        }

        public int hashCode() {
                r0 = this;
                ce.e r0 = r0.session
                int r0 = r0.hashCode()
                return r0
        }

        public java.lang.String toString() {
                r2 = this;
                ce.e r2 = r2.session
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Disconnecting(session="
                r0.<init>(r1)
                r0.append(r2)
                java.lang.String r2 = ")"
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    private CastSessionState() {
            r0 = this;
            r0.<init>()
            return
    }

    public /* synthetic */ CastSessionState(kotlin.jvm.internal.C5263g r1) {
            r0 = this;
            r0.<init>()
            return
    }
}
