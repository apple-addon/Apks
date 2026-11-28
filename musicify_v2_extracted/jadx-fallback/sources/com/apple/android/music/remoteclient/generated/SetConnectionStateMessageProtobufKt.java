package com.apple.android.music.remoteclient.generated;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/apple/android/music/remoteclient/generated/SetConnectionStateMessageProtobufKt;", "", "<init>", "()V", "Dsl", "SV_RemoteClient_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SetConnectionStateMessageProtobufKt {
    public static final com.apple.android.music.remoteclient.generated.SetConnectionStateMessageProtobufKt INSTANCE = null;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u0011\u001a\u00020\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0014"}, d2 = {"Lcom/apple/android/music/remoteclient/generated/SetConnectionStateMessageProtobufKt$Dsl;", "", "_builder", "Lcom/apple/android/music/remoteclient/generated/SetConnectionStateMessageProtobuf$Builder;", "<init>", "(Lcom/apple/android/music/remoteclient/generated/SetConnectionStateMessageProtobuf$Builder;)V", "_build", "Lcom/apple/android/music/remoteclient/generated/SetConnectionStateMessageProtobuf;", "value", "Lcom/apple/android/music/remoteclient/generated/ConnectionStateProtobuf;", "state", "getState", "()Lcom/apple/android/music/remoteclient/generated/ConnectionStateProtobuf;", "setState", "(Lcom/apple/android/music/remoteclient/generated/ConnectionStateProtobuf;)V", "clearState", "", "hasState", "", "Companion", "SV_RemoteClient_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Dsl {
        public static final com.apple.android.music.remoteclient.generated.SetConnectionStateMessageProtobufKt.Dsl.Companion Companion = null;
        private final com.apple.android.music.remoteclient.generated.SetConnectionStateMessageProtobuf.Builder _builder;

        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¨\u0006\b"}, d2 = {"Lcom/apple/android/music/remoteclient/generated/SetConnectionStateMessageProtobufKt$Dsl$Companion;", "", "<init>", "()V", "_create", "Lcom/apple/android/music/remoteclient/generated/SetConnectionStateMessageProtobufKt$Dsl;", "builder", "Lcom/apple/android/music/remoteclient/generated/SetConnectionStateMessageProtobuf$Builder;", "SV_RemoteClient_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

            public final /* synthetic */ com.apple.android.music.remoteclient.generated.SetConnectionStateMessageProtobufKt.Dsl _create(com.apple.android.music.remoteclient.generated.SetConnectionStateMessageProtobuf.Builder r2) {
                    r1 = this;
                    java.lang.String r1 = "builder"
                    kotlin.jvm.internal.l.g(r2, r1)
                    com.apple.android.music.remoteclient.generated.SetConnectionStateMessageProtobufKt$Dsl r1 = new com.apple.android.music.remoteclient.generated.SetConnectionStateMessageProtobufKt$Dsl
                    r0 = 0
                    r1.<init>(r2, r0)
                    return r1
            }
        }

        static {
                com.apple.android.music.remoteclient.generated.SetConnectionStateMessageProtobufKt$Dsl$Companion r0 = new com.apple.android.music.remoteclient.generated.SetConnectionStateMessageProtobufKt$Dsl$Companion
                r1 = 0
                r0.<init>(r1)
                com.apple.android.music.remoteclient.generated.SetConnectionStateMessageProtobufKt.Dsl.Companion = r0
                return
        }

        private Dsl(com.apple.android.music.remoteclient.generated.SetConnectionStateMessageProtobuf.Builder r1) {
                r0 = this;
                r0.<init>()
                r0._builder = r1
                return
        }

        public /* synthetic */ Dsl(com.apple.android.music.remoteclient.generated.SetConnectionStateMessageProtobuf.Builder r1, kotlin.jvm.internal.C5263g r2) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        public final /* synthetic */ com.apple.android.music.remoteclient.generated.SetConnectionStateMessageProtobuf _build() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.SetConnectionStateMessageProtobuf$Builder r1 = r1._builder
                com.apple.android.music.remoteclient.generated.SetConnectionStateMessageProtobuf r1 = r1.build()
                java.lang.String r0 = "build(...)"
                kotlin.jvm.internal.l.f(r1, r0)
                return r1
        }

        public final void clearState() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SetConnectionStateMessageProtobuf$Builder r0 = r0._builder
                r0.clearState()
                return
        }

        public final com.apple.android.music.remoteclient.generated.ConnectionStateProtobuf getState() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.SetConnectionStateMessageProtobuf$Builder r1 = r1._builder
                com.apple.android.music.remoteclient.generated.ConnectionStateProtobuf r1 = r1.getState()
                java.lang.String r0 = "getState(...)"
                kotlin.jvm.internal.l.f(r1, r0)
                return r1
        }

        public final boolean hasState() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SetConnectionStateMessageProtobuf$Builder r0 = r0._builder
                boolean r0 = r0.hasState()
                return r0
        }

        public final void setState(com.apple.android.music.remoteclient.generated.ConnectionStateProtobuf r2) {
                r1 = this;
                java.lang.String r0 = "value"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.android.music.remoteclient.generated.SetConnectionStateMessageProtobuf$Builder r1 = r1._builder
                r1.setState(r2)
                return
        }
    }

    static {
            com.apple.android.music.remoteclient.generated.SetConnectionStateMessageProtobufKt r0 = new com.apple.android.music.remoteclient.generated.SetConnectionStateMessageProtobufKt
            r0.<init>()
            com.apple.android.music.remoteclient.generated.SetConnectionStateMessageProtobufKt.INSTANCE = r0
            return
    }

    private SetConnectionStateMessageProtobufKt() {
            r0 = this;
            r0.<init>()
            return
    }
}
