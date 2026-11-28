package com.apple.android.music.remoteclient.generated;

import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/SetVolumeMessageProtobufKt;", "", "<init>", "()V", "Dsl", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class SetVolumeMessageProtobufKt {
    public static final SetVolumeMessageProtobufKt INSTANCE = new SetVolumeMessageProtobufKt();

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u0000 &2\u00020\u0001:\u0001&B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u0011\u001a\u00020\u0012J\u0006\u0010\u0019\u001a\u00020\u0010J\u0006\u0010\u001a\u001a\u00020\u0012J\u0006\u0010!\u001a\u00020\u0010J\u0006\u0010\"\u001a\u00020\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR$\u0010\u0014\u001a\u00020\u00132\u0006\u0010\b\u001a\u00020\u00138G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R$\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\b\u001a\u00020\u001b8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u0017\u0010#\u001a\u0004\u0018\u00010\u001b*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b$\u0010%¨\u0006'"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/SetVolumeMessageProtobufKt$Dsl;", "", "_builder", "Lcom/apple/android/music/remoteclient/generated/SetVolumeMessageProtobuf$Builder;", "<init>", "(Lcom/apple/android/music/remoteclient/generated/SetVolumeMessageProtobuf$Builder;)V", "_build", "Lcom/apple/android/music/remoteclient/generated/SetVolumeMessageProtobuf;", "value", "", "volume", "getVolume", "()F", "setVolume", "(F)V", "clearVolume", "", "hasVolume", "", "", "outputDeviceUID", "getOutputDeviceUID", "()Ljava/lang/String;", "setOutputDeviceUID", "(Ljava/lang/String;)V", "clearOutputDeviceUID", "hasOutputDeviceUID", "Lcom/apple/android/music/remoteclient/generated/RequestDetailsProtobuf;", "details", "getDetails", "()Lcom/apple/android/music/remoteclient/generated/RequestDetailsProtobuf;", "setDetails", "(Lcom/apple/android/music/remoteclient/generated/RequestDetailsProtobuf;)V", "clearDetails", "hasDetails", "detailsOrNull", "getDetailsOrNull", "(Lcom/apple/android/music/remoteclient/generated/SetVolumeMessageProtobufKt$Dsl;)Lcom/apple/android/music/remoteclient/generated/RequestDetailsProtobuf;", "Companion", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Dsl {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final SetVolumeMessageProtobuf.Builder _builder;

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/SetVolumeMessageProtobufKt$Dsl$Companion;", "", "<init>", "()V", "_create", "Lcom/apple/android/music/remoteclient/generated/SetVolumeMessageProtobufKt$Dsl;", "builder", "Lcom/apple/android/music/remoteclient/generated/SetVolumeMessageProtobuf$Builder;", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(C19976g c19976g) {
                this();
            }

            public final /* synthetic */ Dsl _create(SetVolumeMessageProtobuf.Builder builder) {
                C19981l.m26525g(builder, "builder");
                return new Dsl(builder, null);
            }

            private Companion() {
            }
        }

        public /* synthetic */ Dsl(SetVolumeMessageProtobuf.Builder builder, C19976g c19976g) {
            this(builder);
        }

        public final /* synthetic */ SetVolumeMessageProtobuf _build() {
            SetVolumeMessageProtobuf setVolumeMessageProtobufBuild = this._builder.build();
            C19981l.m26524f(setVolumeMessageProtobufBuild, "build(...)");
            return setVolumeMessageProtobufBuild;
        }

        public final void clearDetails() {
            this._builder.clearDetails();
        }

        public final void clearOutputDeviceUID() {
            this._builder.clearOutputDeviceUID();
        }

        public final void clearVolume() {
            this._builder.clearVolume();
        }

        public final RequestDetailsProtobuf getDetails() {
            RequestDetailsProtobuf details = this._builder.getDetails();
            C19981l.m26524f(details, "getDetails(...)");
            return details;
        }

        public final RequestDetailsProtobuf getDetailsOrNull(Dsl dsl) {
            C19981l.m26525g(dsl, "<this>");
            return SetVolumeMessageProtobufKtKt.getDetailsOrNull(dsl._builder);
        }

        public final String getOutputDeviceUID() {
            String outputDeviceUID = this._builder.getOutputDeviceUID();
            C19981l.m26524f(outputDeviceUID, "getOutputDeviceUID(...)");
            return outputDeviceUID;
        }

        public final float getVolume() {
            return this._builder.getVolume();
        }

        public final boolean hasDetails() {
            return this._builder.hasDetails();
        }

        public final boolean hasOutputDeviceUID() {
            return this._builder.hasOutputDeviceUID();
        }

        public final boolean hasVolume() {
            return this._builder.hasVolume();
        }

        public final void setDetails(RequestDetailsProtobuf value) {
            C19981l.m26525g(value, "value");
            this._builder.setDetails(value);
        }

        public final void setOutputDeviceUID(String value) {
            C19981l.m26525g(value, "value");
            this._builder.setOutputDeviceUID(value);
        }

        public final void setVolume(float f10) {
            this._builder.setVolume(f10);
        }

        private Dsl(SetVolumeMessageProtobuf.Builder builder) {
            this._builder = builder;
        }
    }

    private SetVolumeMessageProtobufKt() {
    }
}
