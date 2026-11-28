package com.apple.android.music.remoteclient.generated;

import com.apple.mediaservices.amskit.device.AMSStableIdentifier;
import com.google.protobuf.AbstractC4890h;
import kotlin.Metadata;
import kotlin.jvm.internal.C5263g;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/apple/android/music/remoteclient/generated/LyricsTokenProtobufKt;", "", "<init>", "()V", "Dsl", "SV_RemoteClient_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LyricsTokenProtobufKt {
    public static final LyricsTokenProtobufKt INSTANCE = new LyricsTokenProtobufKt();

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\u000bJ\r\u0010\u0010\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R$\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00128G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R$\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u0013\u001a\u00020\u00198G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006 "}, d2 = {"Lcom/apple/android/music/remoteclient/generated/LyricsTokenProtobufKt$Dsl;", "", "Lcom/apple/android/music/remoteclient/generated/LyricsTokenProtobuf$Builder;", "_builder", "<init>", "(Lcom/apple/android/music/remoteclient/generated/LyricsTokenProtobuf$Builder;)V", "Lcom/apple/android/music/remoteclient/generated/LyricsTokenProtobuf;", "_build", "()Lcom/apple/android/music/remoteclient/generated/LyricsTokenProtobuf;", "", "clearIdentifier", "()V", "", "hasIdentifier", "()Z", "clearUserData", "hasUserData", "Lcom/apple/android/music/remoteclient/generated/LyricsTokenProtobuf$Builder;", "", "value", "getIdentifier", "()Ljava/lang/String;", "setIdentifier", "(Ljava/lang/String;)V", AMSStableIdentifier.COLUMN_IDENTIFIER, "Lcom/google/protobuf/h;", "getUserData", "()Lcom/google/protobuf/h;", "setUserData", "(Lcom/google/protobuf/h;)V", "userData", "Companion", "SV_RemoteClient_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Dsl {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final LyricsTokenProtobuf.Builder _builder;

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¨\u0006\b"}, d2 = {"Lcom/apple/android/music/remoteclient/generated/LyricsTokenProtobufKt$Dsl$Companion;", "", "<init>", "()V", "_create", "Lcom/apple/android/music/remoteclient/generated/LyricsTokenProtobufKt$Dsl;", "builder", "Lcom/apple/android/music/remoteclient/generated/LyricsTokenProtobuf$Builder;", "SV_RemoteClient_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(C5263g c5263g) {
                this();
            }

            public final /* synthetic */ Dsl _create(LyricsTokenProtobuf.Builder builder) {
                l.g(builder, "builder");
                return new Dsl(builder, null);
            }

            private Companion() {
            }
        }

        public /* synthetic */ Dsl(LyricsTokenProtobuf.Builder builder, C5263g c5263g) {
            this(builder);
        }

        public final /* synthetic */ LyricsTokenProtobuf _build() {
            LyricsTokenProtobuf lyricsTokenProtobufBuild = this._builder.build();
            l.f(lyricsTokenProtobufBuild, "build(...)");
            return lyricsTokenProtobufBuild;
        }

        public final void clearIdentifier() {
            this._builder.clearIdentifier();
        }

        public final void clearUserData() {
            this._builder.clearUserData();
        }

        public final String getIdentifier() {
            String identifier = this._builder.getIdentifier();
            l.f(identifier, "getIdentifier(...)");
            return identifier;
        }

        public final AbstractC4890h getUserData() {
            AbstractC4890h userData = this._builder.getUserData();
            l.f(userData, "getUserData(...)");
            return userData;
        }

        public final boolean hasIdentifier() {
            return this._builder.hasIdentifier();
        }

        public final boolean hasUserData() {
            return this._builder.hasUserData();
        }

        public final void setIdentifier(String value) {
            l.g(value, "value");
            this._builder.setIdentifier(value);
        }

        public final void setUserData(AbstractC4890h value) {
            l.g(value, "value");
            this._builder.setUserData(value);
        }

        private Dsl(LyricsTokenProtobuf.Builder builder) {
            this._builder = builder;
        }
    }

    private LyricsTokenProtobufKt() {
    }
}
