package com.apple.android.music.remoteclient.generated;

import com.apple.mediaservices.amskit.device.AMSStableIdentifier;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/PlaybackQueueParticipantProtobufKt;", "", "<init>", "()V", "Dsl", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class PlaybackQueueParticipantProtobufKt {
    public static final PlaybackQueueParticipantProtobufKt INSTANCE = new PlaybackQueueParticipantProtobufKt();

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u0011\u001a\u00020\u0012J\u0006\u0010\u0019\u001a\u00020\u0010J\u0006\u0010\u001a\u001a\u00020\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR$\u0010\u0014\u001a\u00020\u00132\u0006\u0010\b\u001a\u00020\u00138G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0017\u0010\u001b\u001a\u0004\u0018\u00010\u0013*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/PlaybackQueueParticipantProtobufKt$Dsl;", "", "_builder", "Lcom/apple/android/music/remoteclient/generated/PlaybackQueueParticipantProtobuf$Builder;", "<init>", "(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueParticipantProtobuf$Builder;)V", "_build", "Lcom/apple/android/music/remoteclient/generated/PlaybackQueueParticipantProtobuf;", "value", "", AMSStableIdentifier.COLUMN_IDENTIFIER, "getIdentifier", "()Ljava/lang/String;", "setIdentifier", "(Ljava/lang/String;)V", "clearIdentifier", "", "hasIdentifier", "", "Lcom/apple/android/music/remoteclient/generated/UserIdentityProtobuf;", "identity", "getIdentity", "()Lcom/apple/android/music/remoteclient/generated/UserIdentityProtobuf;", "setIdentity", "(Lcom/apple/android/music/remoteclient/generated/UserIdentityProtobuf;)V", "clearIdentity", "hasIdentity", "identityOrNull", "getIdentityOrNull", "(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueParticipantProtobufKt$Dsl;)Lcom/apple/android/music/remoteclient/generated/UserIdentityProtobuf;", "Companion", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Dsl {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final PlaybackQueueParticipantProtobuf.Builder _builder;

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/PlaybackQueueParticipantProtobufKt$Dsl$Companion;", "", "<init>", "()V", "_create", "Lcom/apple/android/music/remoteclient/generated/PlaybackQueueParticipantProtobufKt$Dsl;", "builder", "Lcom/apple/android/music/remoteclient/generated/PlaybackQueueParticipantProtobuf$Builder;", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(C19976g c19976g) {
                this();
            }

            public final /* synthetic */ Dsl _create(PlaybackQueueParticipantProtobuf.Builder builder) {
                C19981l.m26525g(builder, "builder");
                return new Dsl(builder, null);
            }

            private Companion() {
            }
        }

        public /* synthetic */ Dsl(PlaybackQueueParticipantProtobuf.Builder builder, C19976g c19976g) {
            this(builder);
        }

        public final /* synthetic */ PlaybackQueueParticipantProtobuf _build() {
            PlaybackQueueParticipantProtobuf playbackQueueParticipantProtobufBuild = this._builder.build();
            C19981l.m26524f(playbackQueueParticipantProtobufBuild, "build(...)");
            return playbackQueueParticipantProtobufBuild;
        }

        public final void clearIdentifier() {
            this._builder.clearIdentifier();
        }

        public final void clearIdentity() {
            this._builder.clearIdentity();
        }

        public final String getIdentifier() {
            String identifier = this._builder.getIdentifier();
            C19981l.m26524f(identifier, "getIdentifier(...)");
            return identifier;
        }

        public final UserIdentityProtobuf getIdentity() {
            UserIdentityProtobuf identity = this._builder.getIdentity();
            C19981l.m26524f(identity, "getIdentity(...)");
            return identity;
        }

        public final UserIdentityProtobuf getIdentityOrNull(Dsl dsl) {
            C19981l.m26525g(dsl, "<this>");
            return PlaybackQueueParticipantProtobufKtKt.getIdentityOrNull(dsl._builder);
        }

        public final boolean hasIdentifier() {
            return this._builder.hasIdentifier();
        }

        public final boolean hasIdentity() {
            return this._builder.hasIdentity();
        }

        public final void setIdentifier(String value) {
            C19981l.m26525g(value, "value");
            this._builder.setIdentifier(value);
        }

        public final void setIdentity(UserIdentityProtobuf value) {
            C19981l.m26525g(value, "value");
            this._builder.setIdentity(value);
        }

        private Dsl(PlaybackQueueParticipantProtobuf.Builder builder) {
            this._builder = builder;
        }
    }

    private PlaybackQueueParticipantProtobufKt() {
    }
}
