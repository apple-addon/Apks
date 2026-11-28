package com.apple.android.music.remoteclient.generated;

import kotlin.Metadata;
import kotlin.jvm.internal.C5263g;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/apple/android/music/remoteclient/generated/WakeDeviceMessageProtobufKt;", "", "<init>", "()V", "Dsl", "SV_RemoteClient_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WakeDeviceMessageProtobufKt {
    public static final WakeDeviceMessageProtobufKt INSTANCE = new WakeDeviceMessageProtobufKt();

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \b2\u00020\u0001:\u0001\bB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0001R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/apple/android/music/remoteclient/generated/WakeDeviceMessageProtobufKt$Dsl;", "", "_builder", "Lcom/apple/android/music/remoteclient/generated/WakeDeviceMessageProtobuf$Builder;", "<init>", "(Lcom/apple/android/music/remoteclient/generated/WakeDeviceMessageProtobuf$Builder;)V", "_build", "Lcom/apple/android/music/remoteclient/generated/WakeDeviceMessageProtobuf;", "Companion", "SV_RemoteClient_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Dsl {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final WakeDeviceMessageProtobuf.Builder _builder;

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¨\u0006\b"}, d2 = {"Lcom/apple/android/music/remoteclient/generated/WakeDeviceMessageProtobufKt$Dsl$Companion;", "", "<init>", "()V", "_create", "Lcom/apple/android/music/remoteclient/generated/WakeDeviceMessageProtobufKt$Dsl;", "builder", "Lcom/apple/android/music/remoteclient/generated/WakeDeviceMessageProtobuf$Builder;", "SV_RemoteClient_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(C5263g c5263g) {
                this();
            }

            public final /* synthetic */ Dsl _create(WakeDeviceMessageProtobuf.Builder builder) {
                l.g(builder, "builder");
                return new Dsl(builder, null);
            }

            private Companion() {
            }
        }

        public /* synthetic */ Dsl(WakeDeviceMessageProtobuf.Builder builder, C5263g c5263g) {
            this(builder);
        }

        public final /* synthetic */ WakeDeviceMessageProtobuf _build() {
            WakeDeviceMessageProtobuf wakeDeviceMessageProtobufBuild = this._builder.build();
            l.f(wakeDeviceMessageProtobufBuild, "build(...)");
            return wakeDeviceMessageProtobufBuild;
        }

        private Dsl(WakeDeviceMessageProtobuf.Builder builder) {
            this._builder = builder;
        }
    }

    private WakeDeviceMessageProtobufKt() {
    }
}
