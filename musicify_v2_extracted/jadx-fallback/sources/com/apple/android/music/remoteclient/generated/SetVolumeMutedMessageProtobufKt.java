package com.apple.android.music.remoteclient.generated;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/apple/android/music/remoteclient/generated/SetVolumeMutedMessageProtobufKt;", "", "<init>", "()V", "Dsl", "SV_RemoteClient_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SetVolumeMutedMessageProtobufKt {
    public static final com.apple.android.music.remoteclient.generated.SetVolumeMutedMessageProtobufKt INSTANCE = null;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u0000 %2\u00020\u0001:\u0001%B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u0011\u001a\u00020\tJ\u0006\u0010\u0018\u001a\u00020\u0010J\u0006\u0010\u0019\u001a\u00020\tJ\u0006\u0010 \u001a\u00020\u0010J\u0006\u0010!\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR$\u0010\u0013\u001a\u00020\u00122\u0006\u0010\b\u001a\u00020\u00128G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R$\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\b\u001a\u00020\u001a8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u0017\u0010\"\u001a\u0004\u0018\u00010\u001a*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b#\u0010$¨\u0006&"}, d2 = {"Lcom/apple/android/music/remoteclient/generated/SetVolumeMutedMessageProtobufKt$Dsl;", "", "_builder", "Lcom/apple/android/music/remoteclient/generated/SetVolumeMutedMessageProtobuf$Builder;", "<init>", "(Lcom/apple/android/music/remoteclient/generated/SetVolumeMutedMessageProtobuf$Builder;)V", "_build", "Lcom/apple/android/music/remoteclient/generated/SetVolumeMutedMessageProtobuf;", "value", "", "isMuted", "getIsMuted", "()Z", "setIsMuted", "(Z)V", "clearIsMuted", "", "hasIsMuted", "", "outputDeviceUID", "getOutputDeviceUID", "()Ljava/lang/String;", "setOutputDeviceUID", "(Ljava/lang/String;)V", "clearOutputDeviceUID", "hasOutputDeviceUID", "Lcom/apple/android/music/remoteclient/generated/RequestDetailsProtobuf;", "details", "getDetails", "()Lcom/apple/android/music/remoteclient/generated/RequestDetailsProtobuf;", "setDetails", "(Lcom/apple/android/music/remoteclient/generated/RequestDetailsProtobuf;)V", "clearDetails", "hasDetails", "detailsOrNull", "getDetailsOrNull", "(Lcom/apple/android/music/remoteclient/generated/SetVolumeMutedMessageProtobufKt$Dsl;)Lcom/apple/android/music/remoteclient/generated/RequestDetailsProtobuf;", "Companion", "SV_RemoteClient_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Dsl {
        public static final com.apple.android.music.remoteclient.generated.SetVolumeMutedMessageProtobufKt.Dsl.Companion Companion = null;
        private final com.apple.android.music.remoteclient.generated.SetVolumeMutedMessageProtobuf.Builder _builder;

        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¨\u0006\b"}, d2 = {"Lcom/apple/android/music/remoteclient/generated/SetVolumeMutedMessageProtobufKt$Dsl$Companion;", "", "<init>", "()V", "_create", "Lcom/apple/android/music/remoteclient/generated/SetVolumeMutedMessageProtobufKt$Dsl;", "builder", "Lcom/apple/android/music/remoteclient/generated/SetVolumeMutedMessageProtobuf$Builder;", "SV_RemoteClient_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

            public final /* synthetic */ com.apple.android.music.remoteclient.generated.SetVolumeMutedMessageProtobufKt.Dsl _create(com.apple.android.music.remoteclient.generated.SetVolumeMutedMessageProtobuf.Builder r2) {
                    r1 = this;
                    java.lang.String r1 = "builder"
                    kotlin.jvm.internal.l.g(r2, r1)
                    com.apple.android.music.remoteclient.generated.SetVolumeMutedMessageProtobufKt$Dsl r1 = new com.apple.android.music.remoteclient.generated.SetVolumeMutedMessageProtobufKt$Dsl
                    r0 = 0
                    r1.<init>(r2, r0)
                    return r1
            }
        }

        static {
                com.apple.android.music.remoteclient.generated.SetVolumeMutedMessageProtobufKt$Dsl$Companion r0 = new com.apple.android.music.remoteclient.generated.SetVolumeMutedMessageProtobufKt$Dsl$Companion
                r1 = 0
                r0.<init>(r1)
                com.apple.android.music.remoteclient.generated.SetVolumeMutedMessageProtobufKt.Dsl.Companion = r0
                return
        }

        private Dsl(com.apple.android.music.remoteclient.generated.SetVolumeMutedMessageProtobuf.Builder r1) {
                r0 = this;
                r0.<init>()
                r0._builder = r1
                return
        }

        public /* synthetic */ Dsl(com.apple.android.music.remoteclient.generated.SetVolumeMutedMessageProtobuf.Builder r1, kotlin.jvm.internal.C5263g r2) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        public final /* synthetic */ com.apple.android.music.remoteclient.generated.SetVolumeMutedMessageProtobuf _build() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.SetVolumeMutedMessageProtobuf$Builder r1 = r1._builder
                com.apple.android.music.remoteclient.generated.SetVolumeMutedMessageProtobuf r1 = r1.build()
                java.lang.String r0 = "build(...)"
                kotlin.jvm.internal.l.f(r1, r0)
                return r1
        }

        public final void clearDetails() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SetVolumeMutedMessageProtobuf$Builder r0 = r0._builder
                r0.clearDetails()
                return
        }

        public final void clearIsMuted() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SetVolumeMutedMessageProtobuf$Builder r0 = r0._builder
                r0.clearIsMuted()
                return
        }

        public final void clearOutputDeviceUID() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SetVolumeMutedMessageProtobuf$Builder r0 = r0._builder
                r0.clearOutputDeviceUID()
                return
        }

        public final com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf getDetails() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.SetVolumeMutedMessageProtobuf$Builder r1 = r1._builder
                com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf r1 = r1.getDetails()
                java.lang.String r0 = "getDetails(...)"
                kotlin.jvm.internal.l.f(r1, r0)
                return r1
        }

        public final com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf getDetailsOrNull(com.apple.android.music.remoteclient.generated.SetVolumeMutedMessageProtobufKt.Dsl r1) {
                r0 = this;
                java.lang.String r0 = "<this>"
                kotlin.jvm.internal.l.g(r1, r0)
                com.apple.android.music.remoteclient.generated.SetVolumeMutedMessageProtobuf$Builder r0 = r1._builder
                com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf r0 = com.apple.android.music.remoteclient.generated.SetVolumeMutedMessageProtobufKtKt.getDetailsOrNull(r0)
                return r0
        }

        public final boolean getIsMuted() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SetVolumeMutedMessageProtobuf$Builder r0 = r0._builder
                boolean r0 = r0.getIsMuted()
                return r0
        }

        public final java.lang.String getOutputDeviceUID() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.SetVolumeMutedMessageProtobuf$Builder r1 = r1._builder
                java.lang.String r1 = r1.getOutputDeviceUID()
                java.lang.String r0 = "getOutputDeviceUID(...)"
                kotlin.jvm.internal.l.f(r1, r0)
                return r1
        }

        public final boolean hasDetails() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SetVolumeMutedMessageProtobuf$Builder r0 = r0._builder
                boolean r0 = r0.hasDetails()
                return r0
        }

        public final boolean hasIsMuted() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SetVolumeMutedMessageProtobuf$Builder r0 = r0._builder
                boolean r0 = r0.hasIsMuted()
                return r0
        }

        public final boolean hasOutputDeviceUID() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SetVolumeMutedMessageProtobuf$Builder r0 = r0._builder
                boolean r0 = r0.hasOutputDeviceUID()
                return r0
        }

        public final void setDetails(com.apple.android.music.remoteclient.generated.RequestDetailsProtobuf r2) {
                r1 = this;
                java.lang.String r0 = "value"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.android.music.remoteclient.generated.SetVolumeMutedMessageProtobuf$Builder r1 = r1._builder
                r1.setDetails(r2)
                return
        }

        public final void setIsMuted(boolean r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SetVolumeMutedMessageProtobuf$Builder r0 = r0._builder
                r0.setIsMuted(r1)
                return
        }

        public final void setOutputDeviceUID(java.lang.String r2) {
                r1 = this;
                java.lang.String r0 = "value"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.android.music.remoteclient.generated.SetVolumeMutedMessageProtobuf$Builder r1 = r1._builder
                r1.setOutputDeviceUID(r2)
                return
        }
    }

    static {
            com.apple.android.music.remoteclient.generated.SetVolumeMutedMessageProtobufKt r0 = new com.apple.android.music.remoteclient.generated.SetVolumeMutedMessageProtobufKt
            r0.<init>()
            com.apple.android.music.remoteclient.generated.SetVolumeMutedMessageProtobufKt.INSTANCE = r0
            return
    }

    private SetVolumeMutedMessageProtobufKt() {
            r0 = this;
            r0.<init>()
            return
    }
}
