package com.apple.android.music.remoteclient.generated;

import kotlin.Metadata;
import kotlin.jvm.internal.C5263g;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/apple/android/music/remoteclient/generated/RemoveClientMessageProtobufKt;", "", "<init>", "()V", "Dsl", "SV_RemoteClient_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RemoveClientMessageProtobufKt {
    public static final RemoveClientMessageProtobufKt INSTANCE = new RemoveClientMessageProtobufKt();

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u0011\u001a\u00020\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0017\u0010\u0013\u001a\u0004\u0018\u00010\t*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/apple/android/music/remoteclient/generated/RemoveClientMessageProtobufKt$Dsl;", "", "_builder", "Lcom/apple/android/music/remoteclient/generated/RemoveClientMessageProtobuf$Builder;", "<init>", "(Lcom/apple/android/music/remoteclient/generated/RemoveClientMessageProtobuf$Builder;)V", "_build", "Lcom/apple/android/music/remoteclient/generated/RemoveClientMessageProtobuf;", "value", "Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;", "client", "getClient", "()Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;", "setClient", "(Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;)V", "clearClient", "", "hasClient", "", "clientOrNull", "getClientOrNull", "(Lcom/apple/android/music/remoteclient/generated/RemoveClientMessageProtobufKt$Dsl;)Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;", "Companion", "SV_RemoteClient_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Dsl {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final RemoveClientMessageProtobuf.Builder _builder;

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¨\u0006\b"}, d2 = {"Lcom/apple/android/music/remoteclient/generated/RemoveClientMessageProtobufKt$Dsl$Companion;", "", "<init>", "()V", "_create", "Lcom/apple/android/music/remoteclient/generated/RemoveClientMessageProtobufKt$Dsl;", "builder", "Lcom/apple/android/music/remoteclient/generated/RemoveClientMessageProtobuf$Builder;", "SV_RemoteClient_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(C5263g c5263g) {
                this();
            }

            public final /* synthetic */ Dsl _create(RemoveClientMessageProtobuf.Builder builder) {
                l.g(builder, "builder");
                return new Dsl(builder, null);
            }

            private Companion() {
            }
        }

        public /* synthetic */ Dsl(RemoveClientMessageProtobuf.Builder builder, C5263g c5263g) {
            this(builder);
        }

        public final /* synthetic */ RemoveClientMessageProtobuf _build() {
            RemoveClientMessageProtobuf removeClientMessageProtobufBuild = this._builder.build();
            l.f(removeClientMessageProtobufBuild, "build(...)");
            return removeClientMessageProtobufBuild;
        }

        public final void clearClient() {
            this._builder.clearClient();
        }

        public final NowPlayingClientProtobuf getClient() {
            NowPlayingClientProtobuf client = this._builder.getClient();
            l.f(client, "getClient(...)");
            return client;
        }

        public final NowPlayingClientProtobuf getClientOrNull(Dsl dsl) {
            l.g(dsl, "<this>");
            return RemoveClientMessageProtobufKtKt.getClientOrNull(dsl._builder);
        }

        public final boolean hasClient() {
            return this._builder.hasClient();
        }

        public final void setClient(NowPlayingClientProtobuf value) {
            l.g(value, "value");
            this._builder.setClient(value);
        }

        private Dsl(RemoveClientMessageProtobuf.Builder builder) {
            this._builder = builder;
        }
    }

    private RemoveClientMessageProtobufKt() {
    }
}
