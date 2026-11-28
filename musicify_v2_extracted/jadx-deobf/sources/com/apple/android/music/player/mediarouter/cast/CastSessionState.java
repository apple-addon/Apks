package com.apple.android.music.player.mediarouter.cast;

import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p582ce.C10312e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, m26487d2 = {"Lcom/apple/android/music/player/mediarouter/cast/CastSessionState;", "", "<init>", "()V", "Connecting", "Connected", "Disconnecting", "Disconnected", "Lcom/apple/android/music/player/mediarouter/cast/CastSessionState$Connected;", "Lcom/apple/android/music/player/mediarouter/cast/CastSessionState$Connecting;", "Lcom/apple/android/music/player/mediarouter/cast/CastSessionState$Disconnected;", "Lcom/apple/android/music/player/mediarouter/cast/CastSessionState$Disconnecting;", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public abstract class CastSessionState {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007¨\u0006\u0017"}, m26487d2 = {"Lcom/apple/android/music/player/mediarouter/cast/CastSessionState$Connected;", "Lcom/apple/android/music/player/mediarouter/cast/CastSessionState;", "Lce/e;", "session", "<init>", "(Lce/e;)V", "component1", "()Lce/e;", "copy", "(Lce/e;)Lcom/apple/android/music/player/mediarouter/cast/CastSessionState$Connected;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lce/e;", "getSession", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final /* data */ class Connected extends CastSessionState {
        public static final int $stable = 8;
        private final C10312e session;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Connected(C10312e session) {
            super(null);
            C19981l.m26525g(session, "session");
            this.session = session;
        }

        public static /* synthetic */ Connected copy$default(Connected connected, C10312e c10312e, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                c10312e = connected.session;
            }
            return connected.copy(c10312e);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final C10312e getSession() {
            return this.session;
        }

        public final Connected copy(C10312e session) {
            C19981l.m26525g(session, "session");
            return new Connected(session);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Connected) && C19981l.m26521c(this.session, ((Connected) other).session);
        }

        public final C10312e getSession() {
            return this.session;
        }

        public int hashCode() {
            return this.session.hashCode();
        }

        public String toString() {
            return "Connected(session=" + this.session + ")";
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007¨\u0006\u0017"}, m26487d2 = {"Lcom/apple/android/music/player/mediarouter/cast/CastSessionState$Connecting;", "Lcom/apple/android/music/player/mediarouter/cast/CastSessionState;", "Lce/e;", "session", "<init>", "(Lce/e;)V", "component1", "()Lce/e;", "copy", "(Lce/e;)Lcom/apple/android/music/player/mediarouter/cast/CastSessionState$Connecting;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lce/e;", "getSession", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final /* data */ class Connecting extends CastSessionState {
        public static final int $stable = 8;
        private final C10312e session;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Connecting(C10312e session) {
            super(null);
            C19981l.m26525g(session, "session");
            this.session = session;
        }

        public static /* synthetic */ Connecting copy$default(Connecting connecting, C10312e c10312e, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                c10312e = connecting.session;
            }
            return connecting.copy(c10312e);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final C10312e getSession() {
            return this.session;
        }

        public final Connecting copy(C10312e session) {
            C19981l.m26525g(session, "session");
            return new Connecting(session);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Connecting) && C19981l.m26521c(this.session, ((Connecting) other).session);
        }

        public final C10312e getSession() {
            return this.session;
        }

        public int hashCode() {
            return this.session.hashCode();
        }

        public String toString() {
            return "Connecting(session=" + this.session + ")";
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m26487d2 = {"Lcom/apple/android/music/player/mediarouter/cast/CastSessionState$Disconnected;", "Lcom/apple/android/music/player/mediarouter/cast/CastSessionState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final /* data */ class Disconnected extends CastSessionState {
        public static final int $stable = 0;
        public static final Disconnected INSTANCE = new Disconnected();

        private Disconnected() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Disconnected);
        }

        public int hashCode() {
            return 482834949;
        }

        public String toString() {
            return "Disconnected";
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007¨\u0006\u0017"}, m26487d2 = {"Lcom/apple/android/music/player/mediarouter/cast/CastSessionState$Disconnecting;", "Lcom/apple/android/music/player/mediarouter/cast/CastSessionState;", "Lce/e;", "session", "<init>", "(Lce/e;)V", "component1", "()Lce/e;", "copy", "(Lce/e;)Lcom/apple/android/music/player/mediarouter/cast/CastSessionState$Disconnecting;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lce/e;", "getSession", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final /* data */ class Disconnecting extends CastSessionState {
        public static final int $stable = 8;
        private final C10312e session;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Disconnecting(C10312e session) {
            super(null);
            C19981l.m26525g(session, "session");
            this.session = session;
        }

        public static /* synthetic */ Disconnecting copy$default(Disconnecting disconnecting, C10312e c10312e, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                c10312e = disconnecting.session;
            }
            return disconnecting.copy(c10312e);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final C10312e getSession() {
            return this.session;
        }

        public final Disconnecting copy(C10312e session) {
            C19981l.m26525g(session, "session");
            return new Disconnecting(session);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Disconnecting) && C19981l.m26521c(this.session, ((Disconnecting) other).session);
        }

        public final C10312e getSession() {
            return this.session;
        }

        public int hashCode() {
            return this.session.hashCode();
        }

        public String toString() {
            return "Disconnecting(session=" + this.session + ")";
        }
    }

    public /* synthetic */ CastSessionState(C19976g c19976g) {
        this();
    }

    private CastSessionState() {
    }
}
