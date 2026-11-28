package com.apple.android.music.remoteclient.generated;

import com.apple.android.music.mediaapi.models.PersonalSocialProfile;
import com.apple.mediaservices.amskit.device.AMSStableIdentifier;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.C5263g;
import kotlin.jvm.internal.l;
import p085dh.a;
import p085dh.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobufKt;", "", "<init>", "()V", "Dsl", "SV_RemoteClient_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NowPlayingPlayerProtobufKt {
    public static final NowPlayingPlayerProtobufKt INSTANCE = new NowPlayingPlayerProtobufKt();

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u001c\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0007\u0018\u0000 I2\u00020\u0001:\u0002IJB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\u000bJ\r\u0010\u0010\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u000eJ\r\u0010\u0011\u001a\u00020\t¢\u0006\u0004\b\u0011\u0010\u000bJ\r\u0010\u0012\u001a\u00020\f¢\u0006\u0004\b\u0012\u0010\u000eJ'\u0010\u0019\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u00132\u0006\u0010\u0016\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u0017\u0010\u0018J(\u0010\u001b\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u00132\u0006\u0010\u0016\u001a\u00020\u0014H\u0087\n¢\u0006\u0004\b\u001a\u0010\u0018J-\u0010 \u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u00132\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00140\u001cH\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ.\u0010\u001b\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u00132\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00140\u001cH\u0087\n¢\u0006\u0004\b!\u0010\u001fJ0\u0010&\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u00132\u0006\u0010#\u001a\u00020\"2\u0006\u0010\u0016\u001a\u00020\u0014H\u0087\u0002¢\u0006\u0004\b$\u0010%J\u001f\u0010)\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u0013H\u0007¢\u0006\u0004\b'\u0010(J\r\u0010*\u001a\u00020\t¢\u0006\u0004\b*\u0010\u000bJ\r\u0010+\u001a\u00020\f¢\u0006\u0004\b+\u0010\u000eJ\r\u0010,\u001a\u00020\t¢\u0006\u0004\b,\u0010\u000bJ\r\u0010-\u001a\u00020\f¢\u0006\u0004\b-\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010.R$\u00104\u001a\u00020/2\u0006\u0010\u0016\u001a\u00020/8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b0\u00101\"\u0004\b2\u00103R$\u00107\u001a\u00020/2\u0006\u0010\u0016\u001a\u00020/8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b5\u00101\"\u0004\b6\u00103R$\u0010=\u001a\u0002082\u0006\u0010\u0016\u001a\u0002088G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\u001d\u0010@\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u00138F¢\u0006\u0006\u001a\u0004\b>\u0010?R$\u0010E\u001a\u00020\"2\u0006\u0010\u0016\u001a\u00020\"8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR$\u0010H\u001a\u00020/2\u0006\u0010\u0016\u001a\u00020/8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\bF\u00101\"\u0004\bG\u00103¨\u0006K"}, d2 = {"Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobufKt$Dsl;", "", "Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;", "_builder", "<init>", "(Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;)V", "Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf;", "_build", "()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf;", "", "clearIdentifier", "()V", "", "hasIdentifier", "()Z", "clearDisplayName", "hasDisplayName", "clearAudioSessionType", "hasAudioSessionType", "Ldh/a;", "", "Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobufKt$Dsl$MxSessionIDProxy;", "value", "addMxSessionID", "(Ldh/a;J)V", "add", "plusAssignMxSessionID", "plusAssign", "", "values", "addAllMxSessionID", "(Ldh/a;Ljava/lang/Iterable;)V", "addAll", "plusAssignAllMxSessionID", "", "index", "setMxSessionID", "(Ldh/a;IJ)V", "set", "clearMxSessionID", "(Ldh/a;)V", "clear", "clearAudioSessionID", "hasAudioSessionID", "clearIconURL", "hasIconURL", "Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;", "", "getIdentifier", "()Ljava/lang/String;", "setIdentifier", "(Ljava/lang/String;)V", AMSStableIdentifier.COLUMN_IDENTIFIER, "getDisplayName", "setDisplayName", PersonalSocialProfile.ACCEPTED_TERMS_DISPLAY_NAME, "Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$AudioSessionType;", "getAudioSessionType", "()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$AudioSessionType;", "setAudioSessionType", "(Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$AudioSessionType;)V", "audioSessionType", "getMxSessionID", "()Ldh/a;", "mxSessionID", "getAudioSessionID", "()I", "setAudioSessionID", "(I)V", "audioSessionID", "getIconURL", "setIconURL", "iconURL", "Companion", "MxSessionIDProxy", "SV_RemoteClient_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Dsl {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final NowPlayingPlayerProtobuf.Builder _builder;

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¨\u0006\b"}, d2 = {"Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobufKt$Dsl$Companion;", "", "<init>", "()V", "_create", "Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobufKt$Dsl;", "builder", "Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobuf$Builder;", "SV_RemoteClient_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(C5263g c5263g) {
                this();
            }

            public final /* synthetic */ Dsl _create(NowPlayingPlayerProtobuf.Builder builder) {
                l.g(builder, "builder");
                return new Dsl(builder, null);
            }

            private Companion() {
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerProtobufKt$Dsl$MxSessionIDProxy;", "Ldh/b;", "<init>", "()V", "SV_RemoteClient_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class MxSessionIDProxy extends b {
            private MxSessionIDProxy() {
            }
        }

        public /* synthetic */ Dsl(NowPlayingPlayerProtobuf.Builder builder, C5263g c5263g) {
            this(builder);
        }

        public final /* synthetic */ NowPlayingPlayerProtobuf _build() {
            NowPlayingPlayerProtobuf nowPlayingPlayerProtobufBuild = this._builder.build();
            l.f(nowPlayingPlayerProtobufBuild, "build(...)");
            return nowPlayingPlayerProtobufBuild;
        }

        public final /* synthetic */ void addAllMxSessionID(a aVar, Iterable values) {
            l.g(aVar, "<this>");
            l.g(values, "values");
            this._builder.addAllMxSessionID(values);
        }

        public final /* synthetic */ void addMxSessionID(a aVar, long j10) {
            l.g(aVar, "<this>");
            this._builder.addMxSessionID(j10);
        }

        public final void clearAudioSessionID() {
            this._builder.clearAudioSessionID();
        }

        public final void clearAudioSessionType() {
            this._builder.clearAudioSessionType();
        }

        public final void clearDisplayName() {
            this._builder.clearDisplayName();
        }

        public final void clearIconURL() {
            this._builder.clearIconURL();
        }

        public final void clearIdentifier() {
            this._builder.clearIdentifier();
        }

        public final /* synthetic */ void clearMxSessionID(a aVar) {
            l.g(aVar, "<this>");
            this._builder.clearMxSessionID();
        }

        public final int getAudioSessionID() {
            return this._builder.getAudioSessionID();
        }

        public final NowPlayingPlayerProtobuf.AudioSessionType getAudioSessionType() {
            NowPlayingPlayerProtobuf.AudioSessionType audioSessionType = this._builder.getAudioSessionType();
            l.f(audioSessionType, "getAudioSessionType(...)");
            return audioSessionType;
        }

        public final String getDisplayName() {
            String displayName = this._builder.getDisplayName();
            l.f(displayName, "getDisplayName(...)");
            return displayName;
        }

        public final String getIconURL() {
            String iconURL = this._builder.getIconURL();
            l.f(iconURL, "getIconURL(...)");
            return iconURL;
        }

        public final String getIdentifier() {
            String identifier = this._builder.getIdentifier();
            l.f(identifier, "getIdentifier(...)");
            return identifier;
        }

        public final /* synthetic */ a getMxSessionID() {
            List<Long> mxSessionIDList = this._builder.getMxSessionIDList();
            l.f(mxSessionIDList, "getMxSessionIDList(...)");
            return new a(mxSessionIDList);
        }

        public final boolean hasAudioSessionID() {
            return this._builder.hasAudioSessionID();
        }

        public final boolean hasAudioSessionType() {
            return this._builder.hasAudioSessionType();
        }

        public final boolean hasDisplayName() {
            return this._builder.hasDisplayName();
        }

        public final boolean hasIconURL() {
            return this._builder.hasIconURL();
        }

        public final boolean hasIdentifier() {
            return this._builder.hasIdentifier();
        }

        public final /* synthetic */ void plusAssignAllMxSessionID(a<Long, MxSessionIDProxy> aVar, Iterable<Long> values) {
            l.g(aVar, "<this>");
            l.g(values, "values");
            addAllMxSessionID(aVar, values);
        }

        public final /* synthetic */ void plusAssignMxSessionID(a<Long, MxSessionIDProxy> aVar, long j10) {
            l.g(aVar, "<this>");
            addMxSessionID(aVar, j10);
        }

        public final void setAudioSessionID(int i10) {
            this._builder.setAudioSessionID(i10);
        }

        public final void setAudioSessionType(NowPlayingPlayerProtobuf.AudioSessionType value) {
            l.g(value, "value");
            this._builder.setAudioSessionType(value);
        }

        public final void setDisplayName(String value) {
            l.g(value, "value");
            this._builder.setDisplayName(value);
        }

        public final void setIconURL(String value) {
            l.g(value, "value");
            this._builder.setIconURL(value);
        }

        public final void setIdentifier(String value) {
            l.g(value, "value");
            this._builder.setIdentifier(value);
        }

        public final /* synthetic */ void setMxSessionID(a aVar, int i10, long j10) {
            l.g(aVar, "<this>");
            this._builder.setMxSessionID(i10, j10);
        }

        private Dsl(NowPlayingPlayerProtobuf.Builder builder) {
            this._builder = builder;
        }
    }

    private NowPlayingPlayerProtobufKt() {
    }
}
