package com.apple.android.music.remoteclient.generated;

import com.google.protobuf.InterfaceC18020w0;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p607dh.AbstractC18156b;
import p607dh.C18155a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobufKt;", "", "<init>", "()V", "Dsl", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class GroupTopologyModificationRequestProtobufKt {
    public static final GroupTopologyModificationRequestProtobufKt INSTANCE = new GroupTopologyModificationRequestProtobufKt();

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u001c\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u001d\b\u0007\u0018\u0000 W2\u00020\u0001:\u0002WXB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\u000bJ\r\u0010\u0010\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u000eJ'\u0010\u0017\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u00112\u0006\u0010\u0014\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\u0015\u0010\u0016J(\u0010\u0019\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u00112\u0006\u0010\u0014\u001a\u00020\u0012H\u0087\n¢\u0006\u0004\b\u0018\u0010\u0016J-\u0010\u001e\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u00112\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00120\u001aH\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ.\u0010\u0019\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u00112\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00120\u001aH\u0087\n¢\u0006\u0004\b\u001f\u0010\u001dJ0\u0010$\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u00112\u0006\u0010!\u001a\u00020 2\u0006\u0010\u0014\u001a\u00020\u0012H\u0087\u0002¢\u0006\u0004\b\"\u0010#J\u001f\u0010'\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u0011H\u0007¢\u0006\u0004\b%\u0010&J\r\u0010(\u001a\u00020\t¢\u0006\u0004\b(\u0010\u000bJ\r\u0010)\u001a\u00020\f¢\u0006\u0004\b)\u0010\u000eJ\r\u0010*\u001a\u00020\t¢\u0006\u0004\b*\u0010\u000bJ\r\u0010+\u001a\u00020\f¢\u0006\u0004\b+\u0010\u000eJ\r\u0010,\u001a\u00020\t¢\u0006\u0004\b,\u0010\u000bJ\r\u0010-\u001a\u00020\f¢\u0006\u0004\b-\u0010\u000eJ\r\u0010.\u001a\u00020\t¢\u0006\u0004\b.\u0010\u000bJ\r\u0010/\u001a\u00020\f¢\u0006\u0004\b/\u0010\u000eJ\r\u00100\u001a\u00020\t¢\u0006\u0004\b0\u0010\u000bJ\r\u00101\u001a\u00020\f¢\u0006\u0004\b1\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00102R$\u00108\u001a\u0002032\u0006\u0010\u0014\u001a\u0002038G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\u0017\u0010;\u001a\u0004\u0018\u000103*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b9\u0010:R$\u0010A\u001a\u00020<2\u0006\u0010\u0014\u001a\u00020<8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\u001d\u0010D\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u00118F¢\u0006\u0006\u001a\u0004\bB\u0010CR$\u0010H\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\f8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\bE\u0010\u000e\"\u0004\bF\u0010GR$\u0010M\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00128G@GX\u0086\u000e¢\u0006\f\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR$\u0010P\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\f8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\bN\u0010\u000e\"\u0004\bO\u0010GR$\u0010S\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\f8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\bQ\u0010\u000e\"\u0004\bR\u0010GR$\u0010V\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\f8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\bT\u0010\u000e\"\u0004\bU\u0010G¨\u0006Y"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobufKt$Dsl;", "", "Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;", "_builder", "<init>", "(Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;)V", "Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;", "_build", "()Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf;", "", "clearDetails", "()V", "", "hasDetails", "()Z", "clearType", "hasType", "Ldh/a;", "", "Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobufKt$Dsl$OutputDeviceUIDsProxy;", "value", "addOutputDeviceUIDs", "(Ldh/a;Ljava/lang/String;)V", "add", "plusAssignOutputDeviceUIDs", "plusAssign", "", "values", "addAllOutputDeviceUIDs", "(Ldh/a;Ljava/lang/Iterable;)V", "addAll", "plusAssignAllOutputDeviceUIDs", "", "index", "setOutputDeviceUIDs", "(Ldh/a;ILjava/lang/String;)V", "set", "clearOutputDeviceUIDs", "(Ldh/a;)V", "clear", "clearFadeAudio", "hasFadeAudio", "clearPassword", "hasPassword", "clearSuppressErrorDialog", "hasSuppressErrorDialog", "clearShouldNotPauseIfLastDeviceRemoved", "hasShouldNotPauseIfLastDeviceRemoved", "clearMuteUntilFinished", "hasMuteUntilFinished", "Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;", "Lcom/apple/android/music/remoteclient/generated/RequestDetailsProtobuf;", "getDetails", "()Lcom/apple/android/music/remoteclient/generated/RequestDetailsProtobuf;", "setDetails", "(Lcom/apple/android/music/remoteclient/generated/RequestDetailsProtobuf;)V", "details", "getDetailsOrNull", "(Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobufKt$Dsl;)Lcom/apple/android/music/remoteclient/generated/RequestDetailsProtobuf;", "detailsOrNull", "Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$GroupTopologyModificationRequestType;", "getType", "()Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$GroupTopologyModificationRequestType;", "setType", "(Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$GroupTopologyModificationRequestType;)V", "type", "getOutputDeviceUIDs", "()Ldh/a;", "outputDeviceUIDs", "getFadeAudio", "setFadeAudio", "(Z)V", "fadeAudio", "getPassword", "()Ljava/lang/String;", "setPassword", "(Ljava/lang/String;)V", "password", "getSuppressErrorDialog", "setSuppressErrorDialog", "suppressErrorDialog", "getShouldNotPauseIfLastDeviceRemoved", "setShouldNotPauseIfLastDeviceRemoved", "shouldNotPauseIfLastDeviceRemoved", "getMuteUntilFinished", "setMuteUntilFinished", "muteUntilFinished", "Companion", "OutputDeviceUIDsProxy", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Dsl {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final GroupTopologyModificationRequestProtobuf.Builder _builder;

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobufKt$Dsl$Companion;", "", "<init>", "()V", "_create", "Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobufKt$Dsl;", "builder", "Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobuf$Builder;", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(C19976g c19976g) {
                this();
            }

            public final /* synthetic */ Dsl _create(GroupTopologyModificationRequestProtobuf.Builder builder) {
                C19981l.m26525g(builder, "builder");
                return new Dsl(builder, null);
            }

            private Companion() {
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/GroupTopologyModificationRequestProtobufKt$Dsl$OutputDeviceUIDsProxy;", "Ldh/b;", "<init>", "()V", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class OutputDeviceUIDsProxy extends AbstractC18156b {
            private OutputDeviceUIDsProxy() {
            }
        }

        public /* synthetic */ Dsl(GroupTopologyModificationRequestProtobuf.Builder builder, C19976g c19976g) {
            this(builder);
        }

        public final /* synthetic */ GroupTopologyModificationRequestProtobuf _build() {
            GroupTopologyModificationRequestProtobuf groupTopologyModificationRequestProtobufBuild = this._builder.build();
            C19981l.m26524f(groupTopologyModificationRequestProtobufBuild, "build(...)");
            return groupTopologyModificationRequestProtobufBuild;
        }

        public final /* synthetic */ void addAllOutputDeviceUIDs(C18155a c18155a, Iterable values) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(values, "values");
            this._builder.addAllOutputDeviceUIDs(values);
        }

        public final /* synthetic */ void addOutputDeviceUIDs(C18155a c18155a, String value) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(value, "value");
            this._builder.addOutputDeviceUIDs(value);
        }

        public final void clearDetails() {
            this._builder.clearDetails();
        }

        public final void clearFadeAudio() {
            this._builder.clearFadeAudio();
        }

        public final void clearMuteUntilFinished() {
            this._builder.clearMuteUntilFinished();
        }

        public final /* synthetic */ void clearOutputDeviceUIDs(C18155a c18155a) {
            C19981l.m26525g(c18155a, "<this>");
            this._builder.clearOutputDeviceUIDs();
        }

        public final void clearPassword() {
            this._builder.clearPassword();
        }

        public final void clearShouldNotPauseIfLastDeviceRemoved() {
            this._builder.clearShouldNotPauseIfLastDeviceRemoved();
        }

        public final void clearSuppressErrorDialog() {
            this._builder.clearSuppressErrorDialog();
        }

        public final void clearType() {
            this._builder.clearType();
        }

        public final RequestDetailsProtobuf getDetails() {
            RequestDetailsProtobuf details = this._builder.getDetails();
            C19981l.m26524f(details, "getDetails(...)");
            return details;
        }

        public final RequestDetailsProtobuf getDetailsOrNull(Dsl dsl) {
            C19981l.m26525g(dsl, "<this>");
            return GroupTopologyModificationRequestProtobufKtKt.getDetailsOrNull(dsl._builder);
        }

        public final boolean getFadeAudio() {
            return this._builder.getFadeAudio();
        }

        public final boolean getMuteUntilFinished() {
            return this._builder.getMuteUntilFinished();
        }

        public final /* synthetic */ C18155a getOutputDeviceUIDs() {
            InterfaceC18020w0 outputDeviceUIDsList = this._builder.getOutputDeviceUIDsList();
            C19981l.m26524f(outputDeviceUIDsList, "getOutputDeviceUIDsList(...)");
            return new C18155a(outputDeviceUIDsList);
        }

        public final String getPassword() {
            String password = this._builder.getPassword();
            C19981l.m26524f(password, "getPassword(...)");
            return password;
        }

        public final boolean getShouldNotPauseIfLastDeviceRemoved() {
            return this._builder.getShouldNotPauseIfLastDeviceRemoved();
        }

        public final boolean getSuppressErrorDialog() {
            return this._builder.getSuppressErrorDialog();
        }

        public final GroupTopologyModificationRequestProtobuf.GroupTopologyModificationRequestType getType() {
            GroupTopologyModificationRequestProtobuf.GroupTopologyModificationRequestType type = this._builder.getType();
            C19981l.m26524f(type, "getType(...)");
            return type;
        }

        public final boolean hasDetails() {
            return this._builder.hasDetails();
        }

        public final boolean hasFadeAudio() {
            return this._builder.hasFadeAudio();
        }

        public final boolean hasMuteUntilFinished() {
            return this._builder.hasMuteUntilFinished();
        }

        public final boolean hasPassword() {
            return this._builder.hasPassword();
        }

        public final boolean hasShouldNotPauseIfLastDeviceRemoved() {
            return this._builder.hasShouldNotPauseIfLastDeviceRemoved();
        }

        public final boolean hasSuppressErrorDialog() {
            return this._builder.hasSuppressErrorDialog();
        }

        public final boolean hasType() {
            return this._builder.hasType();
        }

        public final /* synthetic */ void plusAssignAllOutputDeviceUIDs(C18155a<String, OutputDeviceUIDsProxy> c18155a, Iterable<String> values) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(values, "values");
            addAllOutputDeviceUIDs(c18155a, values);
        }

        public final /* synthetic */ void plusAssignOutputDeviceUIDs(C18155a<String, OutputDeviceUIDsProxy> c18155a, String value) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(value, "value");
            addOutputDeviceUIDs(c18155a, value);
        }

        public final void setDetails(RequestDetailsProtobuf value) {
            C19981l.m26525g(value, "value");
            this._builder.setDetails(value);
        }

        public final void setFadeAudio(boolean z10) {
            this._builder.setFadeAudio(z10);
        }

        public final void setMuteUntilFinished(boolean z10) {
            this._builder.setMuteUntilFinished(z10);
        }

        public final /* synthetic */ void setOutputDeviceUIDs(C18155a c18155a, int i10, String value) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(value, "value");
            this._builder.setOutputDeviceUIDs(i10, value);
        }

        public final void setPassword(String value) {
            C19981l.m26525g(value, "value");
            this._builder.setPassword(value);
        }

        public final void setShouldNotPauseIfLastDeviceRemoved(boolean z10) {
            this._builder.setShouldNotPauseIfLastDeviceRemoved(z10);
        }

        public final void setSuppressErrorDialog(boolean z10) {
            this._builder.setSuppressErrorDialog(z10);
        }

        public final void setType(GroupTopologyModificationRequestProtobuf.GroupTopologyModificationRequestType value) {
            C19981l.m26525g(value, "value");
            this._builder.setType(value);
        }

        private Dsl(GroupTopologyModificationRequestProtobuf.Builder builder) {
            this._builder = builder;
        }
    }

    private GroupTopologyModificationRequestProtobufKt() {
    }
}
