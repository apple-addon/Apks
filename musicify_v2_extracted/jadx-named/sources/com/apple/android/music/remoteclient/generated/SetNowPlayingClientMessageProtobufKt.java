package com.apple.android.music.remoteclient.generated;

import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/SetNowPlayingClientMessageProtobufKt;", "", "<init>", "()V", "Dsl", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class SetNowPlayingClientMessageProtobufKt {
    public static final SetNowPlayingClientMessageProtobufKt INSTANCE = new SetNowPlayingClientMessageProtobufKt();

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u0011\u001a\u00020\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0017\u0010\u0013\u001a\u0004\u0018\u00010\t*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/SetNowPlayingClientMessageProtobufKt$Dsl;", "", "_builder", "Lcom/apple/android/music/remoteclient/generated/SetNowPlayingClientMessageProtobuf$Builder;", "<init>", "(Lcom/apple/android/music/remoteclient/generated/SetNowPlayingClientMessageProtobuf$Builder;)V", "_build", "Lcom/apple/android/music/remoteclient/generated/SetNowPlayingClientMessageProtobuf;", "value", "Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;", "client", "getClient", "()Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;", "setClient", "(Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;)V", "clearClient", "", "hasClient", "", "clientOrNull", "getClientOrNull", "(Lcom/apple/android/music/remoteclient/generated/SetNowPlayingClientMessageProtobufKt$Dsl;)Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;", "Companion", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Dsl {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final SetNowPlayingClientMessageProtobuf.Builder _builder;

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/SetNowPlayingClientMessageProtobufKt$Dsl$Companion;", "", "<init>", "()V", "_create", "Lcom/apple/android/music/remoteclient/generated/SetNowPlayingClientMessageProtobufKt$Dsl;", "builder", "Lcom/apple/android/music/remoteclient/generated/SetNowPlayingClientMessageProtobuf$Builder;", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(C19976g c19976g) {
                this();
            }

            public final /* synthetic */ Dsl _create(SetNowPlayingClientMessageProtobuf.Builder builder) {
                C19981l.m26525g(builder, "builder");
                return new Dsl(builder, null);
            }

            private Companion() {
            }
        }

        public /* synthetic */ Dsl(SetNowPlayingClientMessageProtobuf.Builder builder, C19976g c19976g) {
            this(builder);
        }

        public final /* synthetic */ SetNowPlayingClientMessageProtobuf _build() {
            SetNowPlayingClientMessageProtobuf setNowPlayingClientMessageProtobufBuild = this._builder.build();
            C19981l.m26524f(setNowPlayingClientMessageProtobufBuild, "build(...)");
            return setNowPlayingClientMessageProtobufBuild;
        }

        public final void clearClient() {
            this._builder.clearClient();
        }

        public final NowPlayingClientProtobuf getClient() {
            NowPlayingClientProtobuf client = this._builder.getClient();
            C19981l.m26524f(client, "getClient(...)");
            return client;
        }

        public final NowPlayingClientProtobuf getClientOrNull(Dsl dsl) {
            C19981l.m26525g(dsl, "<this>");
            return SetNowPlayingClientMessageProtobufKtKt.getClientOrNull(dsl._builder);
        }

        public final boolean hasClient() {
            return this._builder.hasClient();
        }

        public final void setClient(NowPlayingClientProtobuf value) {
            C19981l.m26525g(value, "value");
            this._builder.setClient(value);
        }

        private Dsl(SetNowPlayingClientMessageProtobuf.Builder builder) {
            this._builder = builder;
        }
    }

    private SetNowPlayingClientMessageProtobufKt() {
    }
}
