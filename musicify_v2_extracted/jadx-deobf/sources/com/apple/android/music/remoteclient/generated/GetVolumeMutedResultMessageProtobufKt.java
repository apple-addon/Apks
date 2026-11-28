package com.apple.android.music.remoteclient.generated;

import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/GetVolumeMutedResultMessageProtobufKt;", "", "<init>", "()V", "Dsl", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class GetVolumeMutedResultMessageProtobufKt {
    public static final GetVolumeMutedResultMessageProtobufKt INSTANCE = new GetVolumeMutedResultMessageProtobufKt();

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u0011\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0013"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/GetVolumeMutedResultMessageProtobufKt$Dsl;", "", "_builder", "Lcom/apple/android/music/remoteclient/generated/GetVolumeMutedResultMessageProtobuf$Builder;", "<init>", "(Lcom/apple/android/music/remoteclient/generated/GetVolumeMutedResultMessageProtobuf$Builder;)V", "_build", "Lcom/apple/android/music/remoteclient/generated/GetVolumeMutedResultMessageProtobuf;", "value", "", "isMuted", "getIsMuted", "()Z", "setIsMuted", "(Z)V", "clearIsMuted", "", "hasIsMuted", "Companion", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Dsl {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final GetVolumeMutedResultMessageProtobuf.Builder _builder;

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/GetVolumeMutedResultMessageProtobufKt$Dsl$Companion;", "", "<init>", "()V", "_create", "Lcom/apple/android/music/remoteclient/generated/GetVolumeMutedResultMessageProtobufKt$Dsl;", "builder", "Lcom/apple/android/music/remoteclient/generated/GetVolumeMutedResultMessageProtobuf$Builder;", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(C19976g c19976g) {
                this();
            }

            public final /* synthetic */ Dsl _create(GetVolumeMutedResultMessageProtobuf.Builder builder) {
                C19981l.m26525g(builder, "builder");
                return new Dsl(builder, null);
            }

            private Companion() {
            }
        }

        public /* synthetic */ Dsl(GetVolumeMutedResultMessageProtobuf.Builder builder, C19976g c19976g) {
            this(builder);
        }

        public final /* synthetic */ GetVolumeMutedResultMessageProtobuf _build() {
            GetVolumeMutedResultMessageProtobuf getVolumeMutedResultMessageProtobufBuild = this._builder.build();
            C19981l.m26524f(getVolumeMutedResultMessageProtobufBuild, "build(...)");
            return getVolumeMutedResultMessageProtobufBuild;
        }

        public final void clearIsMuted() {
            this._builder.clearIsMuted();
        }

        public final boolean getIsMuted() {
            return this._builder.getIsMuted();
        }

        public final boolean hasIsMuted() {
            return this._builder.hasIsMuted();
        }

        public final void setIsMuted(boolean z10) {
            this._builder.setIsMuted(z10);
        }

        private Dsl(GetVolumeMutedResultMessageProtobuf.Builder builder) {
            this._builder = builder;
        }
    }

    private GetVolumeMutedResultMessageProtobufKt() {
    }
}
