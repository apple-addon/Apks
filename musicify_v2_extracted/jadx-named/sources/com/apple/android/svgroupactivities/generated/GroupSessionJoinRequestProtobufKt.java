package com.apple.android.svgroupactivities.generated;

import com.apple.mediaservices.amskit.device.AMSStableIdentifier;
import com.google.protobuf.InterfaceC18020w0;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p607dh.AbstractC18156b;
import p607dh.C18155a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m26487d2 = {"Lcom/apple/android/svgroupactivities/generated/GroupSessionJoinRequestProtobufKt;", "", "<init>", "()V", "Dsl", "SV_GroupActivities_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class GroupSessionJoinRequestProtobufKt {
    public static final GroupSessionJoinRequestProtobufKt INSTANCE = new GroupSessionJoinRequestProtobufKt();

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u001c\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0007\u0018\u0000 72\u00020\u0001:\u000278B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0015\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f2\u0006\u0010\u0012\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0013\u0010\u0014J(\u0010\u0017\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f2\u0006\u0010\u0012\u001a\u00020\u0010H\u0087\n¢\u0006\u0004\b\u0016\u0010\u0014J-\u0010\u001c\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00100\u0018H\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ.\u0010\u0017\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00100\u0018H\u0087\n¢\u0006\u0004\b\u001d\u0010\u001bJ0\u0010\"\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0012\u001a\u00020\u0010H\u0087\u0002¢\u0006\u0004\b \u0010!J\u001f\u0010%\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000fH\u0007¢\u0006\u0004\b#\u0010$J\r\u0010&\u001a\u00020\t¢\u0006\u0004\b&\u0010\u000bJ\r\u0010'\u001a\u00020\f¢\u0006\u0004\b'\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010(R$\u0010.\u001a\u00020)2\u0006\u0010\u0012\u001a\u00020)8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u001d\u00101\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f8F¢\u0006\u0006\u001a\u0004\b/\u00100R$\u00106\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00108G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b2\u00103\"\u0004\b4\u00105¨\u00069"}, m26487d2 = {"Lcom/apple/android/svgroupactivities/generated/GroupSessionJoinRequestProtobufKt$Dsl;", "", "Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf$Builder;", "_builder", "<init>", "(Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf$Builder;)V", "Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;", "_build", "()Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf;", "", "clearIdentity", "()V", "", "hasIdentity", "()Z", "Ldh/a;", "", "Lcom/apple/android/svgroupactivities/generated/GroupSessionJoinRequestProtobufKt$Dsl$OobKeysProxy;", "value", "addOobKeys", "(Ldh/a;Ljava/lang/String;)V", "add", "plusAssignOobKeys", "plusAssign", "", "values", "addAllOobKeys", "(Ldh/a;Ljava/lang/Iterable;)V", "addAll", "plusAssignAllOobKeys", "", "index", "setOobKeys", "(Ldh/a;ILjava/lang/String;)V", "set", "clearOobKeys", "(Ldh/a;)V", "clear", "clearIdentifier", "hasIdentifier", "Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf$Builder;", "Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;", "getIdentity", "()Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;", "setIdentity", "(Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;)V", "identity", "getOobKeys", "()Ldh/a;", "oobKeys", "getIdentifier", "()Ljava/lang/String;", "setIdentifier", "(Ljava/lang/String;)V", AMSStableIdentifier.COLUMN_IDENTIFIER, "Companion", "OobKeysProxy", "SV_GroupActivities_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Dsl {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final MRGroupSessions.GroupSessionJoinRequestProtobuf.Builder _builder;

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/svgroupactivities/generated/GroupSessionJoinRequestProtobufKt$Dsl$Companion;", "", "<init>", "()V", "_create", "Lcom/apple/android/svgroupactivities/generated/GroupSessionJoinRequestProtobufKt$Dsl;", "builder", "Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionJoinRequestProtobuf$Builder;", "SV_GroupActivities_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(C19976g c19976g) {
                this();
            }

            public final /* synthetic */ Dsl _create(MRGroupSessions.GroupSessionJoinRequestProtobuf.Builder builder) {
                C19981l.m26525g(builder, "builder");
                return new Dsl(builder, null);
            }

            private Companion() {
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Lcom/apple/android/svgroupactivities/generated/GroupSessionJoinRequestProtobufKt$Dsl$OobKeysProxy;", "Ldh/b;", "<init>", "()V", "SV_GroupActivities_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class OobKeysProxy extends AbstractC18156b {
            private OobKeysProxy() {
            }
        }

        public /* synthetic */ Dsl(MRGroupSessions.GroupSessionJoinRequestProtobuf.Builder builder, C19976g c19976g) {
            this(builder);
        }

        public final /* synthetic */ MRGroupSessions.GroupSessionJoinRequestProtobuf _build() {
            MRGroupSessions.GroupSessionJoinRequestProtobuf groupSessionJoinRequestProtobufBuild = this._builder.build();
            C19981l.m26524f(groupSessionJoinRequestProtobufBuild, "build(...)");
            return groupSessionJoinRequestProtobufBuild;
        }

        public final /* synthetic */ void addAllOobKeys(C18155a c18155a, Iterable values) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(values, "values");
            this._builder.addAllOobKeys(values);
        }

        public final /* synthetic */ void addOobKeys(C18155a c18155a, String value) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(value, "value");
            this._builder.addOobKeys(value);
        }

        public final void clearIdentifier() {
            this._builder.clearIdentifier();
        }

        public final void clearIdentity() {
            this._builder.clearIdentity();
        }

        public final /* synthetic */ void clearOobKeys(C18155a c18155a) {
            C19981l.m26525g(c18155a, "<this>");
            this._builder.clearOobKeys();
        }

        public final String getIdentifier() {
            String identifier = this._builder.getIdentifier();
            C19981l.m26524f(identifier, "getIdentifier(...)");
            return identifier;
        }

        public final MRUserIdentity.UserIdentityProtobuf getIdentity() {
            MRUserIdentity.UserIdentityProtobuf identity = this._builder.getIdentity();
            C19981l.m26524f(identity, "getIdentity(...)");
            return identity;
        }

        public final /* synthetic */ C18155a getOobKeys() {
            InterfaceC18020w0 oobKeysList = this._builder.getOobKeysList();
            C19981l.m26524f(oobKeysList, "getOobKeysList(...)");
            return new C18155a(oobKeysList);
        }

        public final boolean hasIdentifier() {
            return this._builder.hasIdentifier();
        }

        public final boolean hasIdentity() {
            return this._builder.hasIdentity();
        }

        public final /* synthetic */ void plusAssignAllOobKeys(C18155a<String, OobKeysProxy> c18155a, Iterable<String> values) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(values, "values");
            addAllOobKeys(c18155a, values);
        }

        public final /* synthetic */ void plusAssignOobKeys(C18155a<String, OobKeysProxy> c18155a, String value) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(value, "value");
            addOobKeys(c18155a, value);
        }

        public final void setIdentifier(String value) {
            C19981l.m26525g(value, "value");
            this._builder.setIdentifier(value);
        }

        public final void setIdentity(MRUserIdentity.UserIdentityProtobuf value) {
            C19981l.m26525g(value, "value");
            this._builder.setIdentity(value);
        }

        public final /* synthetic */ void setOobKeys(C18155a c18155a, int i10, String value) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(value, "value");
            this._builder.setOobKeys(i10, value);
        }

        private Dsl(MRGroupSessions.GroupSessionJoinRequestProtobuf.Builder builder) {
            this._builder = builder;
        }
    }

    private GroupSessionJoinRequestProtobufKt() {
    }
}
