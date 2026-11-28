package com.apple.android.music.remoteclient.generated;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/apple/android/music/remoteclient/generated/GetVolumeMutedResultMessageProtobufKt;", "", "<init>", "()V", "Dsl", "SV_RemoteClient_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GetVolumeMutedResultMessageProtobufKt {
    public static final com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobufKt INSTANCE = null;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u0011\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0013"}, d2 = {"Lcom/apple/android/music/remoteclient/generated/GetVolumeMutedResultMessageProtobufKt$Dsl;", "", "_builder", "Lcom/apple/android/music/remoteclient/generated/GetVolumeMutedResultMessageProtobuf$Builder;", "<init>", "(Lcom/apple/android/music/remoteclient/generated/GetVolumeMutedResultMessageProtobuf$Builder;)V", "_build", "Lcom/apple/android/music/remoteclient/generated/GetVolumeMutedResultMessageProtobuf;", "value", "", "isMuted", "getIsMuted", "()Z", "setIsMuted", "(Z)V", "clearIsMuted", "", "hasIsMuted", "Companion", "SV_RemoteClient_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Dsl {
        public static final com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobufKt.Dsl.Companion Companion = null;
        private final com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf.Builder _builder;

        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¨\u0006\b"}, d2 = {"Lcom/apple/android/music/remoteclient/generated/GetVolumeMutedResultMessageProtobufKt$Dsl$Companion;", "", "<init>", "()V", "_create", "Lcom/apple/android/music/remoteclient/generated/GetVolumeMutedResultMessageProtobufKt$Dsl;", "builder", "Lcom/apple/android/music/remoteclient/generated/GetVolumeMutedResultMessageProtobuf$Builder;", "SV_RemoteClient_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

            public final /* synthetic */ com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobufKt.Dsl _create(com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf.Builder r2) {
                    r1 = this;
                    java.lang.String r1 = "builder"
                    kotlin.jvm.internal.l.g(r2, r1)
                    com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobufKt$Dsl r1 = new com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobufKt$Dsl
                    r0 = 0
                    r1.<init>(r2, r0)
                    return r1
            }
        }

        static {
                com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobufKt$Dsl$Companion r0 = new com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobufKt$Dsl$Companion
                r1 = 0
                r0.<init>(r1)
                com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobufKt.Dsl.Companion = r0
                return
        }

        private Dsl(com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf.Builder r1) {
                r0 = this;
                r0.<init>()
                r0._builder = r1
                return
        }

        public /* synthetic */ Dsl(com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf.Builder r1, kotlin.jvm.internal.C5263g r2) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        public final /* synthetic */ com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf _build() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf$Builder r1 = r1._builder
                com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf r1 = r1.build()
                java.lang.String r0 = "build(...)"
                kotlin.jvm.internal.l.f(r1, r0)
                return r1
        }

        public final void clearIsMuted() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf$Builder r0 = r0._builder
                r0.clearIsMuted()
                return
        }

        public final boolean getIsMuted() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf$Builder r0 = r0._builder
                boolean r0 = r0.getIsMuted()
                return r0
        }

        public final boolean hasIsMuted() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf$Builder r0 = r0._builder
                boolean r0 = r0.hasIsMuted()
                return r0
        }

        public final void setIsMuted(boolean r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobuf$Builder r0 = r0._builder
                r0.setIsMuted(r1)
                return
        }
    }

    static {
            com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobufKt r0 = new com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobufKt
            r0.<init>()
            com.apple.android.music.remoteclient.generated.GetVolumeMutedResultMessageProtobufKt.INSTANCE = r0
            return
    }

    private GetVolumeMutedResultMessageProtobufKt() {
            r0 = this;
            r0.<init>()
            return
    }
}
