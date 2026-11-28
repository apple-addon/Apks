package com.apple.android.music.remoteclient.generated;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.C5263g;
import kotlin.jvm.internal.l;
import p085dh.a;
import p085dh.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/apple/android/music/remoteclient/generated/PlayerClientParticipantsUpdateMessageProtobufKt;", "", "<init>", "()V", "Dsl", "SV_RemoteClient_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PlayerClientParticipantsUpdateMessageProtobufKt {
    public static final PlayerClientParticipantsUpdateMessageProtobufKt INSTANCE = new PlayerClientParticipantsUpdateMessageProtobufKt();

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u001c\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u0000 32\u00020\u0001:\u000234B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0015\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f2\u0006\u0010\u0012\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0013\u0010\u0014J(\u0010\u0017\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f2\u0006\u0010\u0012\u001a\u00020\u0010H\u0087\n¢\u0006\u0004\b\u0016\u0010\u0014J-\u0010\u001c\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00100\u0018H\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ.\u0010\u0017\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00100\u0018H\u0087\n¢\u0006\u0004\b\u001d\u0010\u001bJ0\u0010\"\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0012\u001a\u00020\u0010H\u0087\u0002¢\u0006\u0004\b \u0010!J\u001f\u0010%\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000fH\u0007¢\u0006\u0004\b#\u0010$R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010&R$\u0010,\u001a\u00020'2\u0006\u0010\u0012\u001a\u00020'8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u0017\u0010/\u001a\u0004\u0018\u00010'*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b-\u0010.R\u001d\u00102\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f8F¢\u0006\u0006\u001a\u0004\b0\u00101¨\u00065"}, d2 = {"Lcom/apple/android/music/remoteclient/generated/PlayerClientParticipantsUpdateMessageProtobufKt$Dsl;", "", "Lcom/apple/android/music/remoteclient/generated/PlayerClientParticipantsUpdateMessageProtobuf$Builder;", "_builder", "<init>", "(Lcom/apple/android/music/remoteclient/generated/PlayerClientParticipantsUpdateMessageProtobuf$Builder;)V", "Lcom/apple/android/music/remoteclient/generated/PlayerClientParticipantsUpdateMessageProtobuf;", "_build", "()Lcom/apple/android/music/remoteclient/generated/PlayerClientParticipantsUpdateMessageProtobuf;", "", "clearPlayerPath", "()V", "", "hasPlayerPath", "()Z", "Ldh/a;", "Lcom/apple/android/music/remoteclient/generated/PlaybackQueueParticipantProtobuf;", "Lcom/apple/android/music/remoteclient/generated/PlayerClientParticipantsUpdateMessageProtobufKt$Dsl$ParticipantsProxy;", "value", "addParticipants", "(Ldh/a;Lcom/apple/android/music/remoteclient/generated/PlaybackQueueParticipantProtobuf;)V", "add", "plusAssignParticipants", "plusAssign", "", "values", "addAllParticipants", "(Ldh/a;Ljava/lang/Iterable;)V", "addAll", "plusAssignAllParticipants", "", "index", "setParticipants", "(Ldh/a;ILcom/apple/android/music/remoteclient/generated/PlaybackQueueParticipantProtobuf;)V", "set", "clearParticipants", "(Ldh/a;)V", "clear", "Lcom/apple/android/music/remoteclient/generated/PlayerClientParticipantsUpdateMessageProtobuf$Builder;", "Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;", "getPlayerPath", "()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;", "setPlayerPath", "(Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;)V", "playerPath", "getPlayerPathOrNull", "(Lcom/apple/android/music/remoteclient/generated/PlayerClientParticipantsUpdateMessageProtobufKt$Dsl;)Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;", "playerPathOrNull", "getParticipants", "()Ldh/a;", "participants", "Companion", "ParticipantsProxy", "SV_RemoteClient_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Dsl {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final PlayerClientParticipantsUpdateMessageProtobuf.Builder _builder;

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¨\u0006\b"}, d2 = {"Lcom/apple/android/music/remoteclient/generated/PlayerClientParticipantsUpdateMessageProtobufKt$Dsl$Companion;", "", "<init>", "()V", "_create", "Lcom/apple/android/music/remoteclient/generated/PlayerClientParticipantsUpdateMessageProtobufKt$Dsl;", "builder", "Lcom/apple/android/music/remoteclient/generated/PlayerClientParticipantsUpdateMessageProtobuf$Builder;", "SV_RemoteClient_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(C5263g c5263g) {
                this();
            }

            public final /* synthetic */ Dsl _create(PlayerClientParticipantsUpdateMessageProtobuf.Builder builder) {
                l.g(builder, "builder");
                return new Dsl(builder, null);
            }

            private Companion() {
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/android/music/remoteclient/generated/PlayerClientParticipantsUpdateMessageProtobufKt$Dsl$ParticipantsProxy;", "Ldh/b;", "<init>", "()V", "SV_RemoteClient_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class ParticipantsProxy extends b {
            private ParticipantsProxy() {
            }
        }

        public /* synthetic */ Dsl(PlayerClientParticipantsUpdateMessageProtobuf.Builder builder, C5263g c5263g) {
            this(builder);
        }

        public final /* synthetic */ PlayerClientParticipantsUpdateMessageProtobuf _build() {
            PlayerClientParticipantsUpdateMessageProtobuf playerClientParticipantsUpdateMessageProtobufBuild = this._builder.build();
            l.f(playerClientParticipantsUpdateMessageProtobufBuild, "build(...)");
            return playerClientParticipantsUpdateMessageProtobufBuild;
        }

        public final /* synthetic */ void addAllParticipants(a aVar, Iterable values) {
            l.g(aVar, "<this>");
            l.g(values, "values");
            this._builder.addAllParticipants(values);
        }

        public final /* synthetic */ void addParticipants(a aVar, PlaybackQueueParticipantProtobuf value) {
            l.g(aVar, "<this>");
            l.g(value, "value");
            this._builder.addParticipants(value);
        }

        public final /* synthetic */ void clearParticipants(a aVar) {
            l.g(aVar, "<this>");
            this._builder.clearParticipants();
        }

        public final void clearPlayerPath() {
            this._builder.clearPlayerPath();
        }

        public final /* synthetic */ a getParticipants() {
            List<PlaybackQueueParticipantProtobuf> participantsList = this._builder.getParticipantsList();
            l.f(participantsList, "getParticipantsList(...)");
            return new a(participantsList);
        }

        public final NowPlayingPlayerPathProtobuf getPlayerPath() {
            NowPlayingPlayerPathProtobuf playerPath = this._builder.getPlayerPath();
            l.f(playerPath, "getPlayerPath(...)");
            return playerPath;
        }

        public final NowPlayingPlayerPathProtobuf getPlayerPathOrNull(Dsl dsl) {
            l.g(dsl, "<this>");
            return PlayerClientParticipantsUpdateMessageProtobufKtKt.getPlayerPathOrNull(dsl._builder);
        }

        public final boolean hasPlayerPath() {
            return this._builder.hasPlayerPath();
        }

        public final /* synthetic */ void plusAssignAllParticipants(a<PlaybackQueueParticipantProtobuf, ParticipantsProxy> aVar, Iterable<PlaybackQueueParticipantProtobuf> values) {
            l.g(aVar, "<this>");
            l.g(values, "values");
            addAllParticipants(aVar, values);
        }

        public final /* synthetic */ void plusAssignParticipants(a<PlaybackQueueParticipantProtobuf, ParticipantsProxy> aVar, PlaybackQueueParticipantProtobuf value) {
            l.g(aVar, "<this>");
            l.g(value, "value");
            addParticipants(aVar, value);
        }

        public final /* synthetic */ void setParticipants(a aVar, int i10, PlaybackQueueParticipantProtobuf value) {
            l.g(aVar, "<this>");
            l.g(value, "value");
            this._builder.setParticipants(i10, value);
        }

        public final void setPlayerPath(NowPlayingPlayerPathProtobuf value) {
            l.g(value, "value");
            this._builder.setPlayerPath(value);
        }

        private Dsl(PlayerClientParticipantsUpdateMessageProtobuf.Builder builder) {
            this._builder = builder;
        }
    }

    private PlayerClientParticipantsUpdateMessageProtobufKt() {
    }
}
