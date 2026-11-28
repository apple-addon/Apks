package com.apple.android.svgroupactivities.generated;

import com.google.protobuf.AbstractC17945I;
import com.google.protobuf.AbstractC17975a;
import com.google.protobuf.AbstractC17977b;
import com.google.protobuf.AbstractC17979c;
import com.google.protobuf.AbstractC17989h;
import com.google.protobuf.AbstractC17991i;
import com.google.protobuf.AbstractC17995k;
import com.google.protobuf.C17934C0;
import com.google.protobuf.C17949K;
import com.google.protobuf.C17951L;
import com.google.protobuf.C17954M0;
import com.google.protobuf.C17959P;
import com.google.protobuf.C18007q;
import com.google.protobuf.C18017v;
import com.google.protobuf.C18021x;
import com.google.protobuf.C18026z0;
import com.google.protobuf.InterfaceC17961Q;
import com.google.protobuf.InterfaceC17982d0;
import com.google.protobuf.InterfaceC17988g0;
import com.google.protobuf.InterfaceC17994j0;
import com.google.protobuf.InterfaceC18012s0;
import com.google.protobuf.InterfaceC18020w0;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import p155H4.C1894b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class MRGroupSessions {
    private static C18007q.h descriptor = C18007q.h.m23973s(new String[]{"\n\u0015MRGroupSessions.proto\u001a\u0014MRUserIdentity.proto\"\u008e\u0003\n#GroupSessionFastSyncMessageProtobuf\u0012Y\n\u000bmessageType\u0018\u0001 \u0001(\u000e2D.GroupSessionFastSyncMessageProtobuf.GroupSessionFastSyncMessageType\u0012\u000f\n\u0007payload\u0018\u0002 \u0001(\f\"ú\u0001\n\u001fGroupSessionFastSyncMessageType\u0012\u0013\n\u000fLeaderDiscovery\u0010\u0000\u0012\u0011\n\rIdentityShare\u0010\u0001\u0012\u0016\n\u0012IdentityShareReply\u0010\u0002\u0012\u000e\n\nMemberSync\u0010\u0003\u0012\u000e\n\nSessionEnd\u0010\u0004\u0012\u0011\n\rRemoteControl\u0010\u0005\u0012\u0016\n\u0012TransportMigration\u0010\u0006\u0012\u001b\n\u0017TransportMigrationReply\u0010\u0007\u0012\u0016\n\u0012RemoteJoinResponse\u0010\b\u0012\u0017\n\u0013RemoteRemoveRequest\u0010\t\"\u0090\u0001\n\u001fGroupSessionParticipantProtobuf\u0012\u0012\n\nidentifier\u0018\u0001 \u0001(\t\u0012'\n\bidentity\u0018\u0002 \u0001(\u000b2\u0015.UserIdentityProtobuf\u0012\u0011\n\tconnected\u0018\u0003 \u0001(\b\u0012\r\n\u0005guest\u0018\u0004 \u0001(\b\u0012\u000e\n\u0006hidden\u0018\u0005 \u0001(\b\"Z\n'GroupSessionJoinResponseMessageProtobuf\u0012\u001d\n\u0015participantIdentifier\u0018\u0001 \u0002(\t\u0012\u0010\n\bapproved\u0018\u0002 \u0002(\b\"B\n!GroupSessionRemoveRequestProtobuf\u0012\u001d\n\u0015participantIdentifier\u0018\u0001 \u0002(\t\"?\n*GroupSessionLeaderDiscoveryMessageProtobuf\u0012\u0011\n\tsignature\u0018\u0001 \u0001(\f\"Æ\u0001\n%GroupSessionMemberSyncMessageProtobuf\u00126\n\fparticipants\u0018\u0001 \u0003(\u000b2 .GroupSessionParticipantProtobuf\u0012&\n\u0007members\u0018\u0002 \u0003(\u000b2\u0015.UserIdentityProtobuf\u0012=\n\u0013pendingParticipants\u0018\u0003 \u0003(\u000b2 .GroupSessionParticipantProtobuf\"S\n(GroupSessionIdentityShareMessageProtobuf\u0012'\n\bidentity\u0018\u0001 \u0001(\u000b2\u0015.UserIdentityProtobuf\"¨\u0001\n-GroupSessionIdentityShareReplyMessageProtobuf\u0012:\n\u0010localParticipant\u0018\u0001 \u0001(\u000b2 .GroupSessionParticipantProtobuf\u0012;\n\u0011leaderParticipant\u0018\u0002 \u0001(\u000b2 .GroupSessionParticipantProtobuf\"=\n%GroupSessionErrorReplyMessageProtobuf\u0012\u0014\n\ferrorMessage\u0018\u0001 \u0001(\t\"o\n\u001fGroupSessionJoinRequestProtobuf\u0012'\n\bidentity\u0018\u0001 \u0001(\u000b2\u0015.UserIdentityProtobuf\u0012\u000f\n\u0007oobKeys\u0018\u0002 \u0003(\t\u0012\u0012\n\nidentifier\u0018\u0003 \u0001(\t\"@\n GroupSessionJoinResponseProtobuf\u0012\u001c\n\u0014publicSigningKeyData\u0018\u0001 \u0001(\f\"¥\u0001\n\u0018GroupSessionInfoProtobuf\u0012\u0012\n\nidentifier\u0018\u0001 \u0002(\t\u0012\u0017\n\u000fhostDisplayName\u0018\u0002 \u0002(\t\u0012)\n\trouteType\u0018\u0003 \u0002(\u000e2\u0016.GroupSessionRouteType\u0012\u000e\n\u0006hosted\u0018\u0004 \u0002(\b\u0012!\n\u0019equivalentMediaIdentifier\u0018\u0005 \u0001(\t\"Ç\u0001\n\u0019GroupSessionTokenProtobuf\u0012\u0016\n\u000einvitationData\u0018\u0001 \u0002(\f\u0012)\n\trouteType\u0018\u0002 \u0002(\u000e2\u0016.GroupSessionRouteType\u0012\u0013\n\u000bdisplayName\u0018\u0003 \u0001(\t\u0012\u0019\n\u0011sessionIdentifier\u0018\u0004 \u0001(\t\u0012\u0014\n\fsharedSecret\u0018\u0005 \u0001(\t\u0012!\n\u0019equivalentMediaIdentifier\u0018\u0006 \u0001(\t*\u0088\u0002\n\u0015GroupSessionRouteType\u0012 \n\u001cGroupSessionRouteTypeUnknown\u0010\u0000\u0012\u001f\n\u001bGroupSessionRouteTypeCarKit\u0010\u0001\u0012 \n\u001cGroupSessionRouteTypeCarPlay\u0010\u0002\u0012 \n\u001cGroupSessionRouteTypeSpeaker\u0010\u0005\u0012 \n\u001cGroupSessionRouteTypeHomePod\u0010\b\u0012$\n GroupSessionRouteTypeHomePodMini\u0010\t\u0012 \n\u001cGroupSessionRouteTypeAppleTV\u0010\u000bB/\n-com.apple.android.svgroupactivities.generated"}, new C18007q.h[]{MRUserIdentity.getDescriptor()});
    private static final C18007q.b internal_static_GroupSessionErrorReplyMessageProtobuf_descriptor;

    /* JADX INFO: renamed from: internal_static_GroupSessionErrorReplyMessageProtobuf_fieldAccessorTable */
    private static final AbstractC17945I.f f53126x85997902;
    private static final C18007q.b internal_static_GroupSessionFastSyncMessageProtobuf_descriptor;

    /* JADX INFO: renamed from: internal_static_GroupSessionFastSyncMessageProtobuf_fieldAccessorTable */
    private static final AbstractC17945I.f f53127x81983097;

    /* JADX INFO: renamed from: internal_static_GroupSessionIdentityShareMessageProtobuf_descriptor */
    private static final C18007q.b f53128x3e7253f7;

    /* JADX INFO: renamed from: internal_static_GroupSessionIdentityShareMessageProtobuf_fieldAccessorTable */
    private static final AbstractC17945I.f f53129xde59375;

    /* JADX INFO: renamed from: internal_static_GroupSessionIdentityShareReplyMessageProtobuf_descriptor */
    private static final C18007q.b f53130x2a1995ab;

    /* JADX INFO: renamed from: internal_static_GroupSessionIdentityShareReplyMessageProtobuf_fieldAccessorTable */
    private static final AbstractC17945I.f f53131x2d9e129;
    private static final C18007q.b internal_static_GroupSessionInfoProtobuf_descriptor;
    private static final AbstractC17945I.f internal_static_GroupSessionInfoProtobuf_fieldAccessorTable;
    private static final C18007q.b internal_static_GroupSessionJoinRequestProtobuf_descriptor;

    /* JADX INFO: renamed from: internal_static_GroupSessionJoinRequestProtobuf_fieldAccessorTable */
    private static final AbstractC17945I.f f53132x40f1db62;

    /* JADX INFO: renamed from: internal_static_GroupSessionJoinResponseMessageProtobuf_descriptor */
    private static final C18007q.b f53133xbf73c98d;

    /* JADX INFO: renamed from: internal_static_GroupSessionJoinResponseMessageProtobuf_fieldAccessorTable */
    private static final AbstractC17945I.f f53134x24bb130b;
    private static final C18007q.b internal_static_GroupSessionJoinResponseProtobuf_descriptor;

    /* JADX INFO: renamed from: internal_static_GroupSessionJoinResponseProtobuf_fieldAccessorTable */
    private static final AbstractC17945I.f f53135xb004dd0;

    /* JADX INFO: renamed from: internal_static_GroupSessionLeaderDiscoveryMessageProtobuf_descriptor */
    private static final C18007q.b f53136xa3587edd;

    /* JADX INFO: renamed from: internal_static_GroupSessionLeaderDiscoveryMessageProtobuf_fieldAccessorTable */
    private static final AbstractC17945I.f f53137x9c7d785b;
    private static final C18007q.b internal_static_GroupSessionMemberSyncMessageProtobuf_descriptor;

    /* JADX INFO: renamed from: internal_static_GroupSessionMemberSyncMessageProtobuf_fieldAccessorTable */
    private static final AbstractC17945I.f f53138x4e1cfad5;
    private static final C18007q.b internal_static_GroupSessionParticipantProtobuf_descriptor;

    /* JADX INFO: renamed from: internal_static_GroupSessionParticipantProtobuf_fieldAccessorTable */
    private static final AbstractC17945I.f f53139xfbdc8974;
    private static final C18007q.b internal_static_GroupSessionRemoveRequestProtobuf_descriptor;

    /* JADX INFO: renamed from: internal_static_GroupSessionRemoveRequestProtobuf_fieldAccessorTable */
    private static final AbstractC17945I.f f53140xae296bc;
    private static final C18007q.b internal_static_GroupSessionTokenProtobuf_descriptor;
    private static final AbstractC17945I.f internal_static_GroupSessionTokenProtobuf_fieldAccessorTable;

    /* JADX INFO: compiled from: MusicApp */
    public static final class GroupSessionErrorReplyMessageProtobuf extends AbstractC17945I implements GroupSessionErrorReplyMessageProtobufOrBuilder {
        public static final int ERRORMESSAGE_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private int bitField0_;
        private volatile Object errorMessage_;
        private byte memoizedIsInitialized;
        private static final GroupSessionErrorReplyMessageProtobuf DEFAULT_INSTANCE = new GroupSessionErrorReplyMessageProtobuf();

        @Deprecated
        public static final InterfaceC18012s0<GroupSessionErrorReplyMessageProtobuf> PARSER = new AbstractC17979c<GroupSessionErrorReplyMessageProtobuf>() { // from class: com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionErrorReplyMessageProtobuf.1
            @Override // com.google.protobuf.InterfaceC18012s0
            public GroupSessionErrorReplyMessageProtobuf parsePartialFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws C17951L {
                return new GroupSessionErrorReplyMessageProtobuf(abstractC17991i, c18021x, 0);
            }
        };

        /* JADX INFO: compiled from: MusicApp */
        public static final class Builder extends AbstractC17945I.b<Builder> implements GroupSessionErrorReplyMessageProtobufOrBuilder {
            private int bitField0_;
            private Object errorMessage_;

            public /* synthetic */ Builder(int i10) {
                this();
            }

            public static final C18007q.b getDescriptor() {
                return MRGroupSessions.internal_static_GroupSessionErrorReplyMessageProtobuf_descriptor;
            }

            private void maybeForceBuilderInitialization() {
                boolean unused = AbstractC17945I.alwaysUseFieldBuilders;
            }

            public Builder clearErrorMessage() {
                this.bitField0_ &= -2;
                this.errorMessage_ = GroupSessionErrorReplyMessageProtobuf.getDefaultInstance().getErrorMessage();
                onChanged();
                return this;
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public C18007q.b getDescriptorForType() {
                return MRGroupSessions.internal_static_GroupSessionErrorReplyMessageProtobuf_descriptor;
            }

            @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionErrorReplyMessageProtobufOrBuilder
            public String getErrorMessage() {
                Object obj = this.errorMessage_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
                abstractC17989h.getClass();
                String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
                if (abstractC17989h.mo23444r()) {
                    this.errorMessage_ = strM23438B;
                }
                return strM23438B;
            }

            @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionErrorReplyMessageProtobufOrBuilder
            public AbstractC17989h getErrorMessageBytes() {
                Object obj = this.errorMessage_;
                if (!(obj instanceof String)) {
                    return (AbstractC17989h) obj;
                }
                AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
                this.errorMessage_ = hVarM23436g;
                return hVarM23436g;
            }

            @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionErrorReplyMessageProtobufOrBuilder
            public boolean hasErrorMessage() {
                return (this.bitField0_ & 1) != 0;
            }

            @Override // com.google.protobuf.AbstractC17945I.b
            public AbstractC17945I.f internalGetFieldAccessorTable() {
                AbstractC17945I.f fVar = MRGroupSessions.f53126x85997902;
                fVar.m23256c(GroupSessionErrorReplyMessageProtobuf.class, Builder.class);
                return fVar;
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public Builder setErrorMessage(String str) {
                str.getClass();
                this.bitField0_ |= 1;
                this.errorMessage_ = str;
                onChanged();
                return this;
            }

            public Builder setErrorMessageBytes(AbstractC17989h abstractC17989h) {
                abstractC17989h.getClass();
                this.bitField0_ |= 1;
                this.errorMessage_ = abstractC17989h;
                onChanged();
                return this;
            }

            public /* synthetic */ Builder(AbstractC17945I.c cVar, int i10) {
                this(cVar);
            }

            private Builder() {
                this.errorMessage_ = "";
                maybeForceBuilderInitialization();
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
            public Builder addRepeatedField(C18007q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
            public GroupSessionErrorReplyMessageProtobuf build() {
                GroupSessionErrorReplyMessageProtobuf groupSessionErrorReplyMessageProtobufBuildPartial = buildPartial();
                if (groupSessionErrorReplyMessageProtobufBuildPartial.isInitialized()) {
                    return groupSessionErrorReplyMessageProtobufBuildPartial;
                }
                throw AbstractC17975a.a.newUninitializedMessageException((InterfaceC17982d0) groupSessionErrorReplyMessageProtobufBuildPartial);
            }

            @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
            public GroupSessionErrorReplyMessageProtobuf buildPartial() {
                GroupSessionErrorReplyMessageProtobuf groupSessionErrorReplyMessageProtobuf = new GroupSessionErrorReplyMessageProtobuf(this);
                int i10 = (this.bitField0_ & 1) == 0 ? 0 : 1;
                groupSessionErrorReplyMessageProtobuf.errorMessage_ = this.errorMessage_;
                groupSessionErrorReplyMessageProtobuf.bitField0_ = i10;
                onBuilt();
                return groupSessionErrorReplyMessageProtobuf;
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
            public Builder clearField(C18007q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public GroupSessionErrorReplyMessageProtobuf getDefaultInstanceForType() {
                return GroupSessionErrorReplyMessageProtobuf.getDefaultInstance();
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
            public Builder setField(C18007q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            @Override // com.google.protobuf.AbstractC17945I.b
            /* JADX INFO: renamed from: setRepeatedField */
            public Builder mo32336setRepeatedField(C18007q.g gVar, int i10, Object obj) {
                return (Builder) super.mo32336setRepeatedField(gVar, i10, obj);
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
            public final Builder setUnknownFields(C17954M0 c17954m0) {
                return (Builder) super.setUnknownFields(c17954m0);
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a
            /* JADX INFO: renamed from: clearOneof */
            public Builder mo32333clearOneof(C18007q.k kVar) {
                return (Builder) super.mo32333clearOneof(kVar);
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a
            /* JADX INFO: renamed from: mergeUnknownFields */
            public final Builder mo32335mergeUnknownFields(C17954M0 c17954m0) {
                return (Builder) super.mo32335mergeUnknownFields(c17954m0);
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a
            /* JADX INFO: renamed from: clear */
            public Builder mo32332clear() {
                super.mo32332clear();
                this.errorMessage_ = "";
                this.bitField0_ &= -2;
                return this;
            }

            private Builder(AbstractC17945I.c cVar) {
                super(cVar);
                this.errorMessage_ = "";
                maybeForceBuilderInitialization();
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a, com.google.protobuf.AbstractC17977b.a
            /* JADX INFO: renamed from: clone */
            public Builder mo32334clone() {
                return (Builder) super.mo32334clone();
            }

            @Override // com.google.protobuf.AbstractC17975a.a, com.google.protobuf.InterfaceC17982d0.a
            public Builder mergeFrom(InterfaceC17982d0 interfaceC17982d0) {
                if (interfaceC17982d0 instanceof GroupSessionErrorReplyMessageProtobuf) {
                    return mergeFrom((GroupSessionErrorReplyMessageProtobuf) interfaceC17982d0);
                }
                super.mergeFrom(interfaceC17982d0);
                return this;
            }

            public Builder mergeFrom(GroupSessionErrorReplyMessageProtobuf groupSessionErrorReplyMessageProtobuf) {
                if (groupSessionErrorReplyMessageProtobuf == GroupSessionErrorReplyMessageProtobuf.getDefaultInstance()) {
                    return this;
                }
                if (groupSessionErrorReplyMessageProtobuf.hasErrorMessage()) {
                    this.bitField0_ |= 1;
                    this.errorMessage_ = groupSessionErrorReplyMessageProtobuf.errorMessage_;
                    onChanged();
                }
                mo32335mergeUnknownFields(((AbstractC17945I) groupSessionErrorReplyMessageProtobuf).unknownFields);
                onChanged();
                return this;
            }

            /* JADX WARN: Code duplicated, block: B:16:0x001f  */
            @Override // com.google.protobuf.AbstractC17975a.a, com.google.protobuf.AbstractC17977b.a, com.google.protobuf.InterfaceC17988g0.a
            public Builder mergeFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws Throwable {
                GroupSessionErrorReplyMessageProtobuf groupSessionErrorReplyMessageProtobuf = null;
                try {
                    try {
                        GroupSessionErrorReplyMessageProtobuf partialFrom = GroupSessionErrorReplyMessageProtobuf.PARSER.parsePartialFrom(abstractC17991i, c18021x);
                        if (partialFrom != null) {
                            mergeFrom(partialFrom);
                        }
                        return this;
                    } catch (C17951L e10) {
                        GroupSessionErrorReplyMessageProtobuf groupSessionErrorReplyMessageProtobuf2 = (GroupSessionErrorReplyMessageProtobuf) e10.f57255a;
                        try {
                            throw e10.m23291i();
                        } catch (Throwable th2) {
                            th = th2;
                            groupSessionErrorReplyMessageProtobuf = groupSessionErrorReplyMessageProtobuf2;
                            if (groupSessionErrorReplyMessageProtobuf != null) {
                                mergeFrom(groupSessionErrorReplyMessageProtobuf);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    if (groupSessionErrorReplyMessageProtobuf != null) {
                        mergeFrom(groupSessionErrorReplyMessageProtobuf);
                    }
                    throw th;
                }
            }
        }

        public /* synthetic */ GroupSessionErrorReplyMessageProtobuf(Builder builder) {
            this((AbstractC17945I.b<?>) builder);
        }

        public static GroupSessionErrorReplyMessageProtobuf getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final C18007q.b getDescriptor() {
            return MRGroupSessions.internal_static_GroupSessionErrorReplyMessageProtobuf_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static GroupSessionErrorReplyMessageProtobuf parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (GroupSessionErrorReplyMessageProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static GroupSessionErrorReplyMessageProtobuf parseFrom(ByteBuffer byteBuffer) throws C17951L {
            return PARSER.parseFrom(byteBuffer);
        }

        public static InterfaceC18012s0<GroupSessionErrorReplyMessageProtobuf> parser() {
            return PARSER;
        }

        @Override // com.google.protobuf.AbstractC17975a
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof GroupSessionErrorReplyMessageProtobuf)) {
                return super.equals(obj);
            }
            GroupSessionErrorReplyMessageProtobuf groupSessionErrorReplyMessageProtobuf = (GroupSessionErrorReplyMessageProtobuf) obj;
            if (hasErrorMessage() != groupSessionErrorReplyMessageProtobuf.hasErrorMessage()) {
                return false;
            }
            return (!hasErrorMessage() || getErrorMessage().equals(groupSessionErrorReplyMessageProtobuf.getErrorMessage())) && this.unknownFields.equals(groupSessionErrorReplyMessageProtobuf.unknownFields);
        }

        @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionErrorReplyMessageProtobufOrBuilder
        public String getErrorMessage() {
            Object obj = this.errorMessage_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.errorMessage_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionErrorReplyMessageProtobufOrBuilder
        public AbstractC17989h getErrorMessageBytes() {
            Object obj = this.errorMessage_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.errorMessage_ = hVarM23436g;
            return hVarM23436g;
        }

        @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17988g0
        public InterfaceC18012s0<GroupSessionErrorReplyMessageProtobuf> getParserForType() {
            return PARSER;
        }

        @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
        public int getSerializedSize() {
            int i10 = this.memoizedSize;
            if (i10 != -1) {
                return i10;
            }
            int serializedSize = this.unknownFields.getSerializedSize() + ((this.bitField0_ & 1) != 0 ? AbstractC17945I.computeStringSize(1, this.errorMessage_) : 0);
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final C17954M0 getUnknownFields() {
            return this.unknownFields;
        }

        @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionErrorReplyMessageProtobufOrBuilder
        public boolean hasErrorMessage() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.google.protobuf.AbstractC17975a
        public int hashCode() {
            int i10 = this.memoizedHashCode;
            if (i10 != 0) {
                return i10;
            }
            int iHashCode = getDescriptor().hashCode() + 779;
            if (hasErrorMessage()) {
                iHashCode = C1894b.m3196a(iHashCode, 37, 1, 53) + getErrorMessage().hashCode();
            }
            int iHashCode2 = this.unknownFields.hashCode() + (iHashCode * 29);
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.google.protobuf.AbstractC17945I
        public AbstractC17945I.f internalGetFieldAccessorTable() {
            AbstractC17945I.f fVar = MRGroupSessions.f53126x85997902;
            fVar.m23256c(GroupSessionErrorReplyMessageProtobuf.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            byte b10 = this.memoizedIsInitialized;
            if (b10 == 1) {
                return true;
            }
            if (b10 == 0) {
                return false;
            }
            this.memoizedIsInitialized = (byte) 1;
            return true;
        }

        @Override // com.google.protobuf.AbstractC17945I
        public Object newInstance(AbstractC17945I.g gVar) {
            return new GroupSessionErrorReplyMessageProtobuf();
        }

        @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
        public void writeTo(AbstractC17995k abstractC17995k) throws IOException {
            if ((this.bitField0_ & 1) != 0) {
                AbstractC17945I.writeString(abstractC17995k, 1, this.errorMessage_);
            }
            this.unknownFields.writeTo(abstractC17995k);
        }

        public /* synthetic */ GroupSessionErrorReplyMessageProtobuf(AbstractC17991i abstractC17991i, C18021x c18021x, int i10) {
            this(abstractC17991i, c18021x);
        }

        public static Builder newBuilder(GroupSessionErrorReplyMessageProtobuf groupSessionErrorReplyMessageProtobuf) {
            return DEFAULT_INSTANCE.toBuilder().mergeFrom(groupSessionErrorReplyMessageProtobuf);
        }

        public static GroupSessionErrorReplyMessageProtobuf parseFrom(ByteBuffer byteBuffer, C18021x c18021x) throws C17951L {
            return PARSER.parseFrom(byteBuffer, c18021x);
        }

        private GroupSessionErrorReplyMessageProtobuf(AbstractC17945I.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static GroupSessionErrorReplyMessageProtobuf parseDelimitedFrom(InputStream inputStream, C18021x c18021x) throws IOException {
            return (GroupSessionErrorReplyMessageProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream, c18021x);
        }

        public static GroupSessionErrorReplyMessageProtobuf parseFrom(AbstractC17989h abstractC17989h) throws C17951L {
            return PARSER.parseFrom(abstractC17989h);
        }

        @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public GroupSessionErrorReplyMessageProtobuf getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
        public Builder toBuilder() {
            int i10 = 0;
            return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
        }

        public static GroupSessionErrorReplyMessageProtobuf parseFrom(AbstractC17989h abstractC17989h, C18021x c18021x) throws C17951L {
            return PARSER.parseFrom(abstractC17989h, c18021x);
        }

        @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
        public Builder newBuilderForType() {
            return newBuilder();
        }

        private GroupSessionErrorReplyMessageProtobuf() {
            this.memoizedIsInitialized = (byte) -1;
            this.errorMessage_ = "";
        }

        public static GroupSessionErrorReplyMessageProtobuf parseFrom(byte[] bArr) throws C17951L {
            return PARSER.parseFrom(bArr);
        }

        @Override // com.google.protobuf.AbstractC17945I
        public Builder newBuilderForType(AbstractC17945I.c cVar) {
            return new Builder(cVar, 0);
        }

        public static GroupSessionErrorReplyMessageProtobuf parseFrom(byte[] bArr, C18021x c18021x) throws C17951L {
            return PARSER.parseFrom(bArr, c18021x);
        }

        public static GroupSessionErrorReplyMessageProtobuf parseFrom(InputStream inputStream) throws IOException {
            return (GroupSessionErrorReplyMessageProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream);
        }

        private GroupSessionErrorReplyMessageProtobuf(AbstractC17991i abstractC17991i, C18021x c18021x) throws C17951L {
            this();
            c18021x.getClass();
            C17954M0 c17954m0 = C17954M0.f57256b;
            C17954M0.a aVar = new C17954M0.a();
            boolean z10 = false;
            while (!z10) {
                try {
                    try {
                        try {
                            int iMo23461F = abstractC17991i.mo23461F();
                            if (iMo23461F != 0) {
                                if (iMo23461F != 10) {
                                    if (!parseUnknownField(abstractC17991i, aVar, c18021x, iMo23461F)) {
                                    }
                                } else {
                                    AbstractC17989h.h hVarMo23473m = abstractC17991i.mo23473m();
                                    this.bitField0_ = 1 | this.bitField0_;
                                    this.errorMessage_ = hVarMo23473m;
                                }
                            }
                            z10 = true;
                        } catch (IOException e10) {
                            C17951L c17951l = new C17951L(e10);
                            c17951l.f57255a = this;
                            throw c17951l;
                        }
                    } catch (C17951L e11) {
                        e11.f57255a = this;
                        throw e11;
                    }
                } catch (Throwable th2) {
                    this.unknownFields = aVar.build();
                    makeExtensionsImmutable();
                    throw th2;
                }
            }
            this.unknownFields = aVar.build();
            makeExtensionsImmutable();
        }

        public static GroupSessionErrorReplyMessageProtobuf parseFrom(InputStream inputStream, C18021x c18021x) throws IOException {
            return (GroupSessionErrorReplyMessageProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream, c18021x);
        }

        public static GroupSessionErrorReplyMessageProtobuf parseFrom(AbstractC17991i abstractC17991i) throws IOException {
            return (GroupSessionErrorReplyMessageProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i);
        }

        public static GroupSessionErrorReplyMessageProtobuf parseFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws IOException {
            return (GroupSessionErrorReplyMessageProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i, c18021x);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface GroupSessionErrorReplyMessageProtobufOrBuilder extends InterfaceC17994j0 {
        /* synthetic */ List findInitializationErrors();

        @Override // com.google.protobuf.InterfaceC17994j0
        /* synthetic */ Map getAllFields();

        @Override // com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ InterfaceC17982d0 getDefaultInstanceForType();

        @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ InterfaceC17988g0 getDefaultInstanceForType();

        @Override // com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ C18007q.b getDescriptorForType();

        String getErrorMessage();

        AbstractC17989h getErrorMessageBytes();

        @Override // com.google.protobuf.InterfaceC17994j0
        /* synthetic */ Object getField(C18007q.g gVar);

        /* synthetic */ String getInitializationErrorString();

        /* synthetic */ C18007q.g getOneofFieldDescriptor(C18007q.k kVar);

        /* synthetic */ Object getRepeatedField(C18007q.g gVar, int i10);

        /* synthetic */ int getRepeatedFieldCount(C18007q.g gVar);

        @Override // com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ C17954M0 getUnknownFields();

        boolean hasErrorMessage();

        @Override // com.google.protobuf.InterfaceC17994j0
        /* synthetic */ boolean hasField(C18007q.g gVar);

        /* synthetic */ boolean hasOneof(C18007q.k kVar);

        @Override // com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ boolean isInitialized();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class GroupSessionFastSyncMessageProtobuf extends AbstractC17945I implements GroupSessionFastSyncMessageProtobufOrBuilder {
        public static final int MESSAGETYPE_FIELD_NUMBER = 1;
        public static final int PAYLOAD_FIELD_NUMBER = 2;
        private static final long serialVersionUID = 0;
        private int bitField0_;
        private byte memoizedIsInitialized;
        private int messageType_;
        private AbstractC17989h payload_;
        private static final GroupSessionFastSyncMessageProtobuf DEFAULT_INSTANCE = new GroupSessionFastSyncMessageProtobuf();

        @Deprecated
        public static final InterfaceC18012s0<GroupSessionFastSyncMessageProtobuf> PARSER = new AbstractC17979c<GroupSessionFastSyncMessageProtobuf>() { // from class: com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionFastSyncMessageProtobuf.1
            @Override // com.google.protobuf.InterfaceC18012s0
            public GroupSessionFastSyncMessageProtobuf parsePartialFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws C17951L {
                return new GroupSessionFastSyncMessageProtobuf(abstractC17991i, c18021x, 0);
            }
        };

        /* JADX INFO: compiled from: MusicApp */
        public static final class Builder extends AbstractC17945I.b<Builder> implements GroupSessionFastSyncMessageProtobufOrBuilder {
            private int bitField0_;
            private int messageType_;
            private AbstractC17989h payload_;

            public /* synthetic */ Builder(int i10) {
                this();
            }

            public static final C18007q.b getDescriptor() {
                return MRGroupSessions.internal_static_GroupSessionFastSyncMessageProtobuf_descriptor;
            }

            private void maybeForceBuilderInitialization() {
                boolean unused = AbstractC17945I.alwaysUseFieldBuilders;
            }

            public Builder clearMessageType() {
                this.bitField0_ &= -2;
                this.messageType_ = 0;
                onChanged();
                return this;
            }

            public Builder clearPayload() {
                this.bitField0_ &= -3;
                this.payload_ = GroupSessionFastSyncMessageProtobuf.getDefaultInstance().getPayload();
                onChanged();
                return this;
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public C18007q.b getDescriptorForType() {
                return MRGroupSessions.internal_static_GroupSessionFastSyncMessageProtobuf_descriptor;
            }

            @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionFastSyncMessageProtobufOrBuilder
            public GroupSessionFastSyncMessageType getMessageType() {
                GroupSessionFastSyncMessageType groupSessionFastSyncMessageTypeValueOf = GroupSessionFastSyncMessageType.valueOf(this.messageType_);
                return groupSessionFastSyncMessageTypeValueOf == null ? GroupSessionFastSyncMessageType.LeaderDiscovery : groupSessionFastSyncMessageTypeValueOf;
            }

            @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionFastSyncMessageProtobufOrBuilder
            public AbstractC17989h getPayload() {
                return this.payload_;
            }

            @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionFastSyncMessageProtobufOrBuilder
            public boolean hasMessageType() {
                return (this.bitField0_ & 1) != 0;
            }

            @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionFastSyncMessageProtobufOrBuilder
            public boolean hasPayload() {
                return (this.bitField0_ & 2) != 0;
            }

            @Override // com.google.protobuf.AbstractC17945I.b
            public AbstractC17945I.f internalGetFieldAccessorTable() {
                AbstractC17945I.f fVar = MRGroupSessions.f53127x81983097;
                fVar.m23256c(GroupSessionFastSyncMessageProtobuf.class, Builder.class);
                return fVar;
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public Builder setMessageType(GroupSessionFastSyncMessageType groupSessionFastSyncMessageType) {
                groupSessionFastSyncMessageType.getClass();
                this.bitField0_ |= 1;
                this.messageType_ = groupSessionFastSyncMessageType.getNumber();
                onChanged();
                return this;
            }

            public Builder setPayload(AbstractC17989h abstractC17989h) {
                abstractC17989h.getClass();
                this.bitField0_ |= 2;
                this.payload_ = abstractC17989h;
                onChanged();
                return this;
            }

            public /* synthetic */ Builder(AbstractC17945I.c cVar, int i10) {
                this(cVar);
            }

            private Builder() {
                this.messageType_ = 0;
                this.payload_ = AbstractC17989h.f57332b;
                maybeForceBuilderInitialization();
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
            public Builder addRepeatedField(C18007q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
            public GroupSessionFastSyncMessageProtobuf build() {
                GroupSessionFastSyncMessageProtobuf groupSessionFastSyncMessageProtobufBuildPartial = buildPartial();
                if (groupSessionFastSyncMessageProtobufBuildPartial.isInitialized()) {
                    return groupSessionFastSyncMessageProtobufBuildPartial;
                }
                throw AbstractC17975a.a.newUninitializedMessageException((InterfaceC17982d0) groupSessionFastSyncMessageProtobufBuildPartial);
            }

            @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
            public GroupSessionFastSyncMessageProtobuf buildPartial() {
                GroupSessionFastSyncMessageProtobuf groupSessionFastSyncMessageProtobuf = new GroupSessionFastSyncMessageProtobuf(this);
                int i10 = this.bitField0_;
                int i11 = (i10 & 1) != 0 ? 1 : 0;
                groupSessionFastSyncMessageProtobuf.messageType_ = this.messageType_;
                if ((i10 & 2) != 0) {
                    i11 |= 2;
                }
                groupSessionFastSyncMessageProtobuf.payload_ = this.payload_;
                groupSessionFastSyncMessageProtobuf.bitField0_ = i11;
                onBuilt();
                return groupSessionFastSyncMessageProtobuf;
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
            public Builder clearField(C18007q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public GroupSessionFastSyncMessageProtobuf getDefaultInstanceForType() {
                return GroupSessionFastSyncMessageProtobuf.getDefaultInstance();
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
            public Builder setField(C18007q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            @Override // com.google.protobuf.AbstractC17945I.b
            /* JADX INFO: renamed from: setRepeatedField */
            public Builder mo32336setRepeatedField(C18007q.g gVar, int i10, Object obj) {
                return (Builder) super.mo32336setRepeatedField(gVar, i10, obj);
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
            public final Builder setUnknownFields(C17954M0 c17954m0) {
                return (Builder) super.setUnknownFields(c17954m0);
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a
            /* JADX INFO: renamed from: clearOneof */
            public Builder mo32333clearOneof(C18007q.k kVar) {
                return (Builder) super.mo32333clearOneof(kVar);
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a
            /* JADX INFO: renamed from: mergeUnknownFields */
            public final Builder mo32335mergeUnknownFields(C17954M0 c17954m0) {
                return (Builder) super.mo32335mergeUnknownFields(c17954m0);
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a
            /* JADX INFO: renamed from: clear */
            public Builder mo32332clear() {
                super.mo32332clear();
                this.messageType_ = 0;
                int i10 = this.bitField0_;
                this.bitField0_ = i10 & (-2);
                this.payload_ = AbstractC17989h.f57332b;
                this.bitField0_ = i10 & (-4);
                return this;
            }

            private Builder(AbstractC17945I.c cVar) {
                super(cVar);
                this.messageType_ = 0;
                this.payload_ = AbstractC17989h.f57332b;
                maybeForceBuilderInitialization();
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a, com.google.protobuf.AbstractC17977b.a
            /* JADX INFO: renamed from: clone */
            public Builder mo32334clone() {
                return (Builder) super.mo32334clone();
            }

            @Override // com.google.protobuf.AbstractC17975a.a, com.google.protobuf.InterfaceC17982d0.a
            public Builder mergeFrom(InterfaceC17982d0 interfaceC17982d0) {
                if (interfaceC17982d0 instanceof GroupSessionFastSyncMessageProtobuf) {
                    return mergeFrom((GroupSessionFastSyncMessageProtobuf) interfaceC17982d0);
                }
                super.mergeFrom(interfaceC17982d0);
                return this;
            }

            public Builder mergeFrom(GroupSessionFastSyncMessageProtobuf groupSessionFastSyncMessageProtobuf) {
                if (groupSessionFastSyncMessageProtobuf == GroupSessionFastSyncMessageProtobuf.getDefaultInstance()) {
                    return this;
                }
                if (groupSessionFastSyncMessageProtobuf.hasMessageType()) {
                    setMessageType(groupSessionFastSyncMessageProtobuf.getMessageType());
                }
                if (groupSessionFastSyncMessageProtobuf.hasPayload()) {
                    setPayload(groupSessionFastSyncMessageProtobuf.getPayload());
                }
                mo32335mergeUnknownFields(((AbstractC17945I) groupSessionFastSyncMessageProtobuf).unknownFields);
                onChanged();
                return this;
            }

            /* JADX WARN: Code duplicated, block: B:16:0x001f  */
            @Override // com.google.protobuf.AbstractC17975a.a, com.google.protobuf.AbstractC17977b.a, com.google.protobuf.InterfaceC17988g0.a
            public Builder mergeFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws Throwable {
                GroupSessionFastSyncMessageProtobuf groupSessionFastSyncMessageProtobuf = null;
                try {
                    try {
                        GroupSessionFastSyncMessageProtobuf partialFrom = GroupSessionFastSyncMessageProtobuf.PARSER.parsePartialFrom(abstractC17991i, c18021x);
                        if (partialFrom != null) {
                            mergeFrom(partialFrom);
                        }
                        return this;
                    } catch (C17951L e10) {
                        GroupSessionFastSyncMessageProtobuf groupSessionFastSyncMessageProtobuf2 = (GroupSessionFastSyncMessageProtobuf) e10.f57255a;
                        try {
                            throw e10.m23291i();
                        } catch (Throwable th2) {
                            th = th2;
                            groupSessionFastSyncMessageProtobuf = groupSessionFastSyncMessageProtobuf2;
                            if (groupSessionFastSyncMessageProtobuf != null) {
                                mergeFrom(groupSessionFastSyncMessageProtobuf);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    if (groupSessionFastSyncMessageProtobuf != null) {
                        mergeFrom(groupSessionFastSyncMessageProtobuf);
                    }
                    throw th;
                }
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public enum GroupSessionFastSyncMessageType implements C17949K.c {
            LeaderDiscovery(0),
            IdentityShare(1),
            IdentityShareReply(2),
            MemberSync(3),
            SessionEnd(4),
            RemoteControl(5),
            TransportMigration(6),
            TransportMigrationReply(7),
            RemoteJoinResponse(8),
            RemoteRemoveRequest(9);

            public static final int IdentityShareReply_VALUE = 2;
            public static final int IdentityShare_VALUE = 1;
            public static final int LeaderDiscovery_VALUE = 0;
            public static final int MemberSync_VALUE = 3;
            public static final int RemoteControl_VALUE = 5;
            public static final int RemoteJoinResponse_VALUE = 8;
            public static final int RemoteRemoveRequest_VALUE = 9;
            public static final int SessionEnd_VALUE = 4;
            public static final int TransportMigrationReply_VALUE = 7;
            public static final int TransportMigration_VALUE = 6;
            private final int value;
            private static final C17949K.d<GroupSessionFastSyncMessageType> internalValueMap = new C17949K.d<GroupSessionFastSyncMessageType>() { // from class: com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionFastSyncMessageProtobuf.GroupSessionFastSyncMessageType.1
                /* JADX INFO: renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
                public GroupSessionFastSyncMessageType m32472findValueByNumber(int i10) {
                    return GroupSessionFastSyncMessageType.forNumber(i10);
                }
            };
            private static final GroupSessionFastSyncMessageType[] VALUES = values();

            GroupSessionFastSyncMessageType(int i10) {
                this.value = i10;
            }

            public static GroupSessionFastSyncMessageType forNumber(int i10) {
                switch (i10) {
                    case 0:
                        return LeaderDiscovery;
                    case 1:
                        return IdentityShare;
                    case 2:
                        return IdentityShareReply;
                    case 3:
                        return MemberSync;
                    case 4:
                        return SessionEnd;
                    case 5:
                        return RemoteControl;
                    case 6:
                        return TransportMigration;
                    case 7:
                        return TransportMigrationReply;
                    case 8:
                        return RemoteJoinResponse;
                    case 9:
                        return RemoteRemoveRequest;
                    default:
                        return null;
                }
            }

            public static final C18007q.e getDescriptor() {
                return GroupSessionFastSyncMessageProtobuf.getDescriptor().m23947r().get(0);
            }

            public static C17949K.d<GroupSessionFastSyncMessageType> internalGetValueMap() {
                return internalValueMap;
            }

            public final C18007q.e getDescriptorForType() {
                return getDescriptor();
            }

            @Override // com.google.protobuf.C17949K.c
            public final int getNumber() {
                return this.value;
            }

            public final C18007q.f getValueDescriptor() {
                return getDescriptor().m23958q().get(ordinal());
            }

            @Deprecated
            public static GroupSessionFastSyncMessageType valueOf(int i10) {
                return forNumber(i10);
            }

            public static GroupSessionFastSyncMessageType valueOf(C18007q.f fVar) {
                if (fVar.f57912d == getDescriptor()) {
                    return VALUES[fVar.f57909a];
                }
                throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
            }
        }

        public /* synthetic */ GroupSessionFastSyncMessageProtobuf(Builder builder) {
            this((AbstractC17945I.b<?>) builder);
        }

        public static GroupSessionFastSyncMessageProtobuf getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final C18007q.b getDescriptor() {
            return MRGroupSessions.internal_static_GroupSessionFastSyncMessageProtobuf_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static GroupSessionFastSyncMessageProtobuf parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (GroupSessionFastSyncMessageProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static GroupSessionFastSyncMessageProtobuf parseFrom(ByteBuffer byteBuffer) throws C17951L {
            return PARSER.parseFrom(byteBuffer);
        }

        public static InterfaceC18012s0<GroupSessionFastSyncMessageProtobuf> parser() {
            return PARSER;
        }

        @Override // com.google.protobuf.AbstractC17975a
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof GroupSessionFastSyncMessageProtobuf)) {
                return super.equals(obj);
            }
            GroupSessionFastSyncMessageProtobuf groupSessionFastSyncMessageProtobuf = (GroupSessionFastSyncMessageProtobuf) obj;
            if (hasMessageType() != groupSessionFastSyncMessageProtobuf.hasMessageType()) {
                return false;
            }
            if ((!hasMessageType() || this.messageType_ == groupSessionFastSyncMessageProtobuf.messageType_) && hasPayload() == groupSessionFastSyncMessageProtobuf.hasPayload()) {
                return (!hasPayload() || getPayload().equals(groupSessionFastSyncMessageProtobuf.getPayload())) && this.unknownFields.equals(groupSessionFastSyncMessageProtobuf.unknownFields);
            }
            return false;
        }

        @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionFastSyncMessageProtobufOrBuilder
        public GroupSessionFastSyncMessageType getMessageType() {
            GroupSessionFastSyncMessageType groupSessionFastSyncMessageTypeValueOf = GroupSessionFastSyncMessageType.valueOf(this.messageType_);
            return groupSessionFastSyncMessageTypeValueOf == null ? GroupSessionFastSyncMessageType.LeaderDiscovery : groupSessionFastSyncMessageTypeValueOf;
        }

        @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17988g0
        public InterfaceC18012s0<GroupSessionFastSyncMessageProtobuf> getParserForType() {
            return PARSER;
        }

        @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionFastSyncMessageProtobufOrBuilder
        public AbstractC17989h getPayload() {
            return this.payload_;
        }

        @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
        public int getSerializedSize() {
            int i10 = this.memoizedSize;
            if (i10 != -1) {
                return i10;
            }
            int iM23563f = (this.bitField0_ & 1) != 0 ? AbstractC17995k.m23563f(1, this.messageType_) : 0;
            if ((this.bitField0_ & 2) != 0) {
                iM23563f += AbstractC17995k.m23560c(2, this.payload_);
            }
            int serializedSize = this.unknownFields.getSerializedSize() + iM23563f;
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final C17954M0 getUnknownFields() {
            return this.unknownFields;
        }

        @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionFastSyncMessageProtobufOrBuilder
        public boolean hasMessageType() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionFastSyncMessageProtobufOrBuilder
        public boolean hasPayload() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.google.protobuf.AbstractC17975a
        public int hashCode() {
            int i10 = this.memoizedHashCode;
            if (i10 != 0) {
                return i10;
            }
            int iHashCode = getDescriptor().hashCode() + 779;
            if (hasMessageType()) {
                iHashCode = C1894b.m3196a(iHashCode, 37, 1, 53) + this.messageType_;
            }
            if (hasPayload()) {
                iHashCode = C1894b.m3196a(iHashCode, 37, 2, 53) + getPayload().hashCode();
            }
            int iHashCode2 = this.unknownFields.hashCode() + (iHashCode * 29);
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.google.protobuf.AbstractC17945I
        public AbstractC17945I.f internalGetFieldAccessorTable() {
            AbstractC17945I.f fVar = MRGroupSessions.f53127x81983097;
            fVar.m23256c(GroupSessionFastSyncMessageProtobuf.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            byte b10 = this.memoizedIsInitialized;
            if (b10 == 1) {
                return true;
            }
            if (b10 == 0) {
                return false;
            }
            this.memoizedIsInitialized = (byte) 1;
            return true;
        }

        @Override // com.google.protobuf.AbstractC17945I
        public Object newInstance(AbstractC17945I.g gVar) {
            return new GroupSessionFastSyncMessageProtobuf();
        }

        @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
        public void writeTo(AbstractC17995k abstractC17995k) throws IOException {
            if ((this.bitField0_ & 1) != 0) {
                abstractC17995k.mo23586H(1, this.messageType_);
            }
            if ((this.bitField0_ & 2) != 0) {
                abstractC17995k.mo23604z(2, this.payload_);
            }
            this.unknownFields.writeTo(abstractC17995k);
        }

        public /* synthetic */ GroupSessionFastSyncMessageProtobuf(AbstractC17991i abstractC17991i, C18021x c18021x, int i10) {
            this(abstractC17991i, c18021x);
        }

        public static Builder newBuilder(GroupSessionFastSyncMessageProtobuf groupSessionFastSyncMessageProtobuf) {
            return DEFAULT_INSTANCE.toBuilder().mergeFrom(groupSessionFastSyncMessageProtobuf);
        }

        public static GroupSessionFastSyncMessageProtobuf parseFrom(ByteBuffer byteBuffer, C18021x c18021x) throws C17951L {
            return PARSER.parseFrom(byteBuffer, c18021x);
        }

        private GroupSessionFastSyncMessageProtobuf(AbstractC17945I.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static GroupSessionFastSyncMessageProtobuf parseDelimitedFrom(InputStream inputStream, C18021x c18021x) throws IOException {
            return (GroupSessionFastSyncMessageProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream, c18021x);
        }

        public static GroupSessionFastSyncMessageProtobuf parseFrom(AbstractC17989h abstractC17989h) throws C17951L {
            return PARSER.parseFrom(abstractC17989h);
        }

        @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public GroupSessionFastSyncMessageProtobuf getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
        public Builder toBuilder() {
            int i10 = 0;
            return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
        }

        public static GroupSessionFastSyncMessageProtobuf parseFrom(AbstractC17989h abstractC17989h, C18021x c18021x) throws C17951L {
            return PARSER.parseFrom(abstractC17989h, c18021x);
        }

        @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
        public Builder newBuilderForType() {
            return newBuilder();
        }

        private GroupSessionFastSyncMessageProtobuf() {
            this.memoizedIsInitialized = (byte) -1;
            this.messageType_ = 0;
            this.payload_ = AbstractC17989h.f57332b;
        }

        public static GroupSessionFastSyncMessageProtobuf parseFrom(byte[] bArr) throws C17951L {
            return PARSER.parseFrom(bArr);
        }

        @Override // com.google.protobuf.AbstractC17945I
        public Builder newBuilderForType(AbstractC17945I.c cVar) {
            return new Builder(cVar, 0);
        }

        public static GroupSessionFastSyncMessageProtobuf parseFrom(byte[] bArr, C18021x c18021x) throws C17951L {
            return PARSER.parseFrom(bArr, c18021x);
        }

        public static GroupSessionFastSyncMessageProtobuf parseFrom(InputStream inputStream) throws IOException {
            return (GroupSessionFastSyncMessageProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream);
        }

        private GroupSessionFastSyncMessageProtobuf(AbstractC17991i abstractC17991i, C18021x c18021x) throws C17951L {
            this();
            c18021x.getClass();
            C17954M0 c17954m0 = C17954M0.f57256b;
            C17954M0.a aVar = new C17954M0.a();
            boolean z10 = false;
            while (!z10) {
                try {
                    try {
                        int iMo23461F = abstractC17991i.mo23461F();
                        if (iMo23461F != 0) {
                            if (iMo23461F == 8) {
                                int iMo23475o = abstractC17991i.mo23475o();
                                if (GroupSessionFastSyncMessageType.valueOf(iMo23475o) == null) {
                                    aVar.m23321h(1, iMo23475o);
                                } else {
                                    this.bitField0_ = 1 | this.bitField0_;
                                    this.messageType_ = iMo23475o;
                                }
                            } else if (iMo23461F != 18) {
                                if (!parseUnknownField(abstractC17991i, aVar, c18021x, iMo23461F)) {
                                }
                            } else {
                                this.bitField0_ |= 2;
                                this.payload_ = abstractC17991i.mo23473m();
                            }
                        }
                        z10 = true;
                    } catch (C17951L e10) {
                        e10.f57255a = this;
                        throw e10;
                    } catch (IOException e11) {
                        C17951L c17951l = new C17951L(e11);
                        c17951l.f57255a = this;
                        throw c17951l;
                    }
                } catch (Throwable th2) {
                    this.unknownFields = aVar.build();
                    makeExtensionsImmutable();
                    throw th2;
                }
            }
            this.unknownFields = aVar.build();
            makeExtensionsImmutable();
        }

        public static GroupSessionFastSyncMessageProtobuf parseFrom(InputStream inputStream, C18021x c18021x) throws IOException {
            return (GroupSessionFastSyncMessageProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream, c18021x);
        }

        public static GroupSessionFastSyncMessageProtobuf parseFrom(AbstractC17991i abstractC17991i) throws IOException {
            return (GroupSessionFastSyncMessageProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i);
        }

        public static GroupSessionFastSyncMessageProtobuf parseFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws IOException {
            return (GroupSessionFastSyncMessageProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i, c18021x);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface GroupSessionFastSyncMessageProtobufOrBuilder extends InterfaceC17994j0 {
        /* synthetic */ List findInitializationErrors();

        @Override // com.google.protobuf.InterfaceC17994j0
        /* synthetic */ Map getAllFields();

        @Override // com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ InterfaceC17982d0 getDefaultInstanceForType();

        @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ InterfaceC17988g0 getDefaultInstanceForType();

        @Override // com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ C18007q.b getDescriptorForType();

        @Override // com.google.protobuf.InterfaceC17994j0
        /* synthetic */ Object getField(C18007q.g gVar);

        /* synthetic */ String getInitializationErrorString();

        GroupSessionFastSyncMessageProtobuf.GroupSessionFastSyncMessageType getMessageType();

        /* synthetic */ C18007q.g getOneofFieldDescriptor(C18007q.k kVar);

        AbstractC17989h getPayload();

        /* synthetic */ Object getRepeatedField(C18007q.g gVar, int i10);

        /* synthetic */ int getRepeatedFieldCount(C18007q.g gVar);

        @Override // com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ C17954M0 getUnknownFields();

        @Override // com.google.protobuf.InterfaceC17994j0
        /* synthetic */ boolean hasField(C18007q.g gVar);

        boolean hasMessageType();

        /* synthetic */ boolean hasOneof(C18007q.k kVar);

        boolean hasPayload();

        @Override // com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ boolean isInitialized();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class GroupSessionIdentityShareMessageProtobuf extends AbstractC17945I implements GroupSessionIdentityShareMessageProtobufOrBuilder {
        public static final int IDENTITY_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private int bitField0_;
        private MRUserIdentity.UserIdentityProtobuf identity_;
        private byte memoizedIsInitialized;
        private static final GroupSessionIdentityShareMessageProtobuf DEFAULT_INSTANCE = new GroupSessionIdentityShareMessageProtobuf();

        @Deprecated
        public static final InterfaceC18012s0<GroupSessionIdentityShareMessageProtobuf> PARSER = new AbstractC17979c<GroupSessionIdentityShareMessageProtobuf>() { // from class: com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionIdentityShareMessageProtobuf.1
            @Override // com.google.protobuf.InterfaceC18012s0
            public GroupSessionIdentityShareMessageProtobuf parsePartialFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws C17951L {
                return new GroupSessionIdentityShareMessageProtobuf(abstractC17991i, c18021x, 0);
            }
        };

        /* JADX INFO: compiled from: MusicApp */
        public static final class Builder extends AbstractC17945I.b<Builder> implements GroupSessionIdentityShareMessageProtobufOrBuilder {
            private int bitField0_;
            private C17934C0<MRUserIdentity.UserIdentityProtobuf, MRUserIdentity.UserIdentityProtobuf.Builder, MRUserIdentity.UserIdentityProtobufOrBuilder> identityBuilder_;
            private MRUserIdentity.UserIdentityProtobuf identity_;

            public /* synthetic */ Builder(int i10) {
                this();
            }

            public static final C18007q.b getDescriptor() {
                return MRGroupSessions.f53128x3e7253f7;
            }

            private C17934C0<MRUserIdentity.UserIdentityProtobuf, MRUserIdentity.UserIdentityProtobuf.Builder, MRUserIdentity.UserIdentityProtobufOrBuilder> getIdentityFieldBuilder() {
                if (this.identityBuilder_ == null) {
                    this.identityBuilder_ = new C17934C0<>(getIdentity(), getParentForChildren(), isClean());
                    this.identity_ = null;
                }
                return this.identityBuilder_;
            }

            private void maybeForceBuilderInitialization() {
                if (AbstractC17945I.alwaysUseFieldBuilders) {
                    getIdentityFieldBuilder();
                }
            }

            public Builder clearIdentity() {
                C17934C0<MRUserIdentity.UserIdentityProtobuf, MRUserIdentity.UserIdentityProtobuf.Builder, MRUserIdentity.UserIdentityProtobufOrBuilder> c17934c0 = this.identityBuilder_;
                if (c17934c0 == null) {
                    this.identity_ = null;
                    onChanged();
                } else {
                    c17934c0.m23147c();
                }
                this.bitField0_ &= -2;
                return this;
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public C18007q.b getDescriptorForType() {
                return MRGroupSessions.f53128x3e7253f7;
            }

            @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionIdentityShareMessageProtobufOrBuilder
            public MRUserIdentity.UserIdentityProtobuf getIdentity() {
                C17934C0<MRUserIdentity.UserIdentityProtobuf, MRUserIdentity.UserIdentityProtobuf.Builder, MRUserIdentity.UserIdentityProtobufOrBuilder> c17934c0 = this.identityBuilder_;
                if (c17934c0 != null) {
                    return (MRUserIdentity.UserIdentityProtobuf) c17934c0.m23149e();
                }
                MRUserIdentity.UserIdentityProtobuf userIdentityProtobuf = this.identity_;
                return userIdentityProtobuf == null ? MRUserIdentity.UserIdentityProtobuf.getDefaultInstance() : userIdentityProtobuf;
            }

            public MRUserIdentity.UserIdentityProtobuf.Builder getIdentityBuilder() {
                this.bitField0_ |= 1;
                onChanged();
                return (MRUserIdentity.UserIdentityProtobuf.Builder) getIdentityFieldBuilder().m23148d();
            }

            @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionIdentityShareMessageProtobufOrBuilder
            public MRUserIdentity.UserIdentityProtobufOrBuilder getIdentityOrBuilder() {
                C17934C0<MRUserIdentity.UserIdentityProtobuf, MRUserIdentity.UserIdentityProtobuf.Builder, MRUserIdentity.UserIdentityProtobufOrBuilder> c17934c0 = this.identityBuilder_;
                if (c17934c0 != null) {
                    return (MRUserIdentity.UserIdentityProtobufOrBuilder) c17934c0.m23150f();
                }
                MRUserIdentity.UserIdentityProtobuf userIdentityProtobuf = this.identity_;
                return userIdentityProtobuf == null ? MRUserIdentity.UserIdentityProtobuf.getDefaultInstance() : userIdentityProtobuf;
            }

            @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionIdentityShareMessageProtobufOrBuilder
            public boolean hasIdentity() {
                return (this.bitField0_ & 1) != 0;
            }

            @Override // com.google.protobuf.AbstractC17945I.b
            public AbstractC17945I.f internalGetFieldAccessorTable() {
                AbstractC17945I.f fVar = MRGroupSessions.f53129xde59375;
                fVar.m23256c(GroupSessionIdentityShareMessageProtobuf.class, Builder.class);
                return fVar;
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public Builder mergeIdentity(MRUserIdentity.UserIdentityProtobuf userIdentityProtobuf) {
                MRUserIdentity.UserIdentityProtobuf userIdentityProtobuf2;
                C17934C0<MRUserIdentity.UserIdentityProtobuf, MRUserIdentity.UserIdentityProtobuf.Builder, MRUserIdentity.UserIdentityProtobufOrBuilder> c17934c0 = this.identityBuilder_;
                if (c17934c0 == null) {
                    if ((this.bitField0_ & 1) == 0 || (userIdentityProtobuf2 = this.identity_) == null || userIdentityProtobuf2 == MRUserIdentity.UserIdentityProtobuf.getDefaultInstance()) {
                        this.identity_ = userIdentityProtobuf;
                    } else {
                        this.identity_ = MRUserIdentity.UserIdentityProtobuf.newBuilder(this.identity_).mergeFrom(userIdentityProtobuf).buildPartial();
                    }
                    onChanged();
                } else {
                    c17934c0.m23151g(userIdentityProtobuf);
                }
                this.bitField0_ |= 1;
                return this;
            }

            public Builder setIdentity(MRUserIdentity.UserIdentityProtobuf userIdentityProtobuf) {
                C17934C0<MRUserIdentity.UserIdentityProtobuf, MRUserIdentity.UserIdentityProtobuf.Builder, MRUserIdentity.UserIdentityProtobufOrBuilder> c17934c0 = this.identityBuilder_;
                if (c17934c0 == null) {
                    userIdentityProtobuf.getClass();
                    this.identity_ = userIdentityProtobuf;
                    onChanged();
                } else {
                    c17934c0.m23153i(userIdentityProtobuf);
                }
                this.bitField0_ |= 1;
                return this;
            }

            public /* synthetic */ Builder(AbstractC17945I.c cVar, int i10) {
                this(cVar);
            }

            private Builder() {
                maybeForceBuilderInitialization();
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
            public Builder addRepeatedField(C18007q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
            public GroupSessionIdentityShareMessageProtobuf build() {
                GroupSessionIdentityShareMessageProtobuf groupSessionIdentityShareMessageProtobufBuildPartial = buildPartial();
                if (groupSessionIdentityShareMessageProtobufBuildPartial.isInitialized()) {
                    return groupSessionIdentityShareMessageProtobufBuildPartial;
                }
                throw AbstractC17975a.a.newUninitializedMessageException((InterfaceC17982d0) groupSessionIdentityShareMessageProtobufBuildPartial);
            }

            @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
            public GroupSessionIdentityShareMessageProtobuf buildPartial() {
                GroupSessionIdentityShareMessageProtobuf groupSessionIdentityShareMessageProtobuf = new GroupSessionIdentityShareMessageProtobuf(this);
                int i10 = 1;
                if ((this.bitField0_ & 1) != 0) {
                    C17934C0<MRUserIdentity.UserIdentityProtobuf, MRUserIdentity.UserIdentityProtobuf.Builder, MRUserIdentity.UserIdentityProtobufOrBuilder> c17934c0 = this.identityBuilder_;
                    if (c17934c0 == null) {
                        groupSessionIdentityShareMessageProtobuf.identity_ = this.identity_;
                    } else {
                        groupSessionIdentityShareMessageProtobuf.identity_ = (MRUserIdentity.UserIdentityProtobuf) c17934c0.m23146b();
                    }
                } else {
                    i10 = 0;
                }
                groupSessionIdentityShareMessageProtobuf.bitField0_ = i10;
                onBuilt();
                return groupSessionIdentityShareMessageProtobuf;
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
            public Builder clearField(C18007q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public GroupSessionIdentityShareMessageProtobuf getDefaultInstanceForType() {
                return GroupSessionIdentityShareMessageProtobuf.getDefaultInstance();
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
            public Builder setField(C18007q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            @Override // com.google.protobuf.AbstractC17945I.b
            /* JADX INFO: renamed from: setRepeatedField */
            public Builder mo32336setRepeatedField(C18007q.g gVar, int i10, Object obj) {
                return (Builder) super.mo32336setRepeatedField(gVar, i10, obj);
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
            public final Builder setUnknownFields(C17954M0 c17954m0) {
                return (Builder) super.setUnknownFields(c17954m0);
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a
            /* JADX INFO: renamed from: clearOneof */
            public Builder mo32333clearOneof(C18007q.k kVar) {
                return (Builder) super.mo32333clearOneof(kVar);
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a
            /* JADX INFO: renamed from: mergeUnknownFields */
            public final Builder mo32335mergeUnknownFields(C17954M0 c17954m0) {
                return (Builder) super.mo32335mergeUnknownFields(c17954m0);
            }

            private Builder(AbstractC17945I.c cVar) {
                super(cVar);
                maybeForceBuilderInitialization();
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a
            /* JADX INFO: renamed from: clear */
            public Builder mo32332clear() {
                super.mo32332clear();
                C17934C0<MRUserIdentity.UserIdentityProtobuf, MRUserIdentity.UserIdentityProtobuf.Builder, MRUserIdentity.UserIdentityProtobufOrBuilder> c17934c0 = this.identityBuilder_;
                if (c17934c0 == null) {
                    this.identity_ = null;
                } else {
                    c17934c0.m23147c();
                }
                this.bitField0_ &= -2;
                return this;
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a, com.google.protobuf.AbstractC17977b.a
            /* JADX INFO: renamed from: clone */
            public Builder mo32334clone() {
                return (Builder) super.mo32334clone();
            }

            @Override // com.google.protobuf.AbstractC17975a.a, com.google.protobuf.InterfaceC17982d0.a
            public Builder mergeFrom(InterfaceC17982d0 interfaceC17982d0) {
                if (interfaceC17982d0 instanceof GroupSessionIdentityShareMessageProtobuf) {
                    return mergeFrom((GroupSessionIdentityShareMessageProtobuf) interfaceC17982d0);
                }
                super.mergeFrom(interfaceC17982d0);
                return this;
            }

            public Builder setIdentity(MRUserIdentity.UserIdentityProtobuf.Builder builder) {
                C17934C0<MRUserIdentity.UserIdentityProtobuf, MRUserIdentity.UserIdentityProtobuf.Builder, MRUserIdentity.UserIdentityProtobufOrBuilder> c17934c0 = this.identityBuilder_;
                if (c17934c0 == null) {
                    this.identity_ = builder.build();
                    onChanged();
                } else {
                    c17934c0.m23153i(builder.build());
                }
                this.bitField0_ |= 1;
                return this;
            }

            public Builder mergeFrom(GroupSessionIdentityShareMessageProtobuf groupSessionIdentityShareMessageProtobuf) {
                if (groupSessionIdentityShareMessageProtobuf == GroupSessionIdentityShareMessageProtobuf.getDefaultInstance()) {
                    return this;
                }
                if (groupSessionIdentityShareMessageProtobuf.hasIdentity()) {
                    mergeIdentity(groupSessionIdentityShareMessageProtobuf.getIdentity());
                }
                mo32335mergeUnknownFields(((AbstractC17945I) groupSessionIdentityShareMessageProtobuf).unknownFields);
                onChanged();
                return this;
            }

            /* JADX WARN: Code duplicated, block: B:16:0x001f  */
            @Override // com.google.protobuf.AbstractC17975a.a, com.google.protobuf.AbstractC17977b.a, com.google.protobuf.InterfaceC17988g0.a
            public Builder mergeFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws Throwable {
                GroupSessionIdentityShareMessageProtobuf groupSessionIdentityShareMessageProtobuf = null;
                try {
                    try {
                        GroupSessionIdentityShareMessageProtobuf partialFrom = GroupSessionIdentityShareMessageProtobuf.PARSER.parsePartialFrom(abstractC17991i, c18021x);
                        if (partialFrom != null) {
                            mergeFrom(partialFrom);
                        }
                        return this;
                    } catch (C17951L e10) {
                        GroupSessionIdentityShareMessageProtobuf groupSessionIdentityShareMessageProtobuf2 = (GroupSessionIdentityShareMessageProtobuf) e10.f57255a;
                        try {
                            throw e10.m23291i();
                        } catch (Throwable th2) {
                            th = th2;
                            groupSessionIdentityShareMessageProtobuf = groupSessionIdentityShareMessageProtobuf2;
                            if (groupSessionIdentityShareMessageProtobuf != null) {
                                mergeFrom(groupSessionIdentityShareMessageProtobuf);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    if (groupSessionIdentityShareMessageProtobuf != null) {
                        mergeFrom(groupSessionIdentityShareMessageProtobuf);
                    }
                    throw th;
                }
            }
        }

        public /* synthetic */ GroupSessionIdentityShareMessageProtobuf(Builder builder) {
            this((AbstractC17945I.b<?>) builder);
        }

        public static GroupSessionIdentityShareMessageProtobuf getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final C18007q.b getDescriptor() {
            return MRGroupSessions.f53128x3e7253f7;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static GroupSessionIdentityShareMessageProtobuf parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (GroupSessionIdentityShareMessageProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static GroupSessionIdentityShareMessageProtobuf parseFrom(ByteBuffer byteBuffer) throws C17951L {
            return PARSER.parseFrom(byteBuffer);
        }

        public static InterfaceC18012s0<GroupSessionIdentityShareMessageProtobuf> parser() {
            return PARSER;
        }

        @Override // com.google.protobuf.AbstractC17975a
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof GroupSessionIdentityShareMessageProtobuf)) {
                return super.equals(obj);
            }
            GroupSessionIdentityShareMessageProtobuf groupSessionIdentityShareMessageProtobuf = (GroupSessionIdentityShareMessageProtobuf) obj;
            if (hasIdentity() != groupSessionIdentityShareMessageProtobuf.hasIdentity()) {
                return false;
            }
            return (!hasIdentity() || getIdentity().equals(groupSessionIdentityShareMessageProtobuf.getIdentity())) && this.unknownFields.equals(groupSessionIdentityShareMessageProtobuf.unknownFields);
        }

        @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionIdentityShareMessageProtobufOrBuilder
        public MRUserIdentity.UserIdentityProtobuf getIdentity() {
            MRUserIdentity.UserIdentityProtobuf userIdentityProtobuf = this.identity_;
            return userIdentityProtobuf == null ? MRUserIdentity.UserIdentityProtobuf.getDefaultInstance() : userIdentityProtobuf;
        }

        @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionIdentityShareMessageProtobufOrBuilder
        public MRUserIdentity.UserIdentityProtobufOrBuilder getIdentityOrBuilder() {
            MRUserIdentity.UserIdentityProtobuf userIdentityProtobuf = this.identity_;
            return userIdentityProtobuf == null ? MRUserIdentity.UserIdentityProtobuf.getDefaultInstance() : userIdentityProtobuf;
        }

        @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17988g0
        public InterfaceC18012s0<GroupSessionIdentityShareMessageProtobuf> getParserForType() {
            return PARSER;
        }

        @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
        public int getSerializedSize() {
            int i10 = this.memoizedSize;
            if (i10 != -1) {
                return i10;
            }
            int serializedSize = this.unknownFields.getSerializedSize() + ((this.bitField0_ & 1) != 0 ? AbstractC17995k.m23572o(1, getIdentity()) : 0);
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final C17954M0 getUnknownFields() {
            return this.unknownFields;
        }

        @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionIdentityShareMessageProtobufOrBuilder
        public boolean hasIdentity() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.google.protobuf.AbstractC17975a
        public int hashCode() {
            int i10 = this.memoizedHashCode;
            if (i10 != 0) {
                return i10;
            }
            int iHashCode = getDescriptor().hashCode() + 779;
            if (hasIdentity()) {
                iHashCode = C1894b.m3196a(iHashCode, 37, 1, 53) + getIdentity().hashCode();
            }
            int iHashCode2 = this.unknownFields.hashCode() + (iHashCode * 29);
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.google.protobuf.AbstractC17945I
        public AbstractC17945I.f internalGetFieldAccessorTable() {
            AbstractC17945I.f fVar = MRGroupSessions.f53129xde59375;
            fVar.m23256c(GroupSessionIdentityShareMessageProtobuf.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            byte b10 = this.memoizedIsInitialized;
            if (b10 == 1) {
                return true;
            }
            if (b10 == 0) {
                return false;
            }
            this.memoizedIsInitialized = (byte) 1;
            return true;
        }

        @Override // com.google.protobuf.AbstractC17945I
        public Object newInstance(AbstractC17945I.g gVar) {
            return new GroupSessionIdentityShareMessageProtobuf();
        }

        @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
        public void writeTo(AbstractC17995k abstractC17995k) throws IOException {
            if ((this.bitField0_ & 1) != 0) {
                abstractC17995k.mo23588J(1, getIdentity());
            }
            this.unknownFields.writeTo(abstractC17995k);
        }

        public /* synthetic */ GroupSessionIdentityShareMessageProtobuf(AbstractC17991i abstractC17991i, C18021x c18021x, int i10) {
            this(abstractC17991i, c18021x);
        }

        public static Builder newBuilder(GroupSessionIdentityShareMessageProtobuf groupSessionIdentityShareMessageProtobuf) {
            return DEFAULT_INSTANCE.toBuilder().mergeFrom(groupSessionIdentityShareMessageProtobuf);
        }

        public static GroupSessionIdentityShareMessageProtobuf parseFrom(ByteBuffer byteBuffer, C18021x c18021x) throws C17951L {
            return PARSER.parseFrom(byteBuffer, c18021x);
        }

        private GroupSessionIdentityShareMessageProtobuf(AbstractC17945I.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static GroupSessionIdentityShareMessageProtobuf parseDelimitedFrom(InputStream inputStream, C18021x c18021x) throws IOException {
            return (GroupSessionIdentityShareMessageProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream, c18021x);
        }

        public static GroupSessionIdentityShareMessageProtobuf parseFrom(AbstractC17989h abstractC17989h) throws C17951L {
            return PARSER.parseFrom(abstractC17989h);
        }

        @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public GroupSessionIdentityShareMessageProtobuf getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
        public Builder toBuilder() {
            int i10 = 0;
            return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
        }

        public static GroupSessionIdentityShareMessageProtobuf parseFrom(AbstractC17989h abstractC17989h, C18021x c18021x) throws C17951L {
            return PARSER.parseFrom(abstractC17989h, c18021x);
        }

        @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
        public Builder newBuilderForType() {
            return newBuilder();
        }

        private GroupSessionIdentityShareMessageProtobuf() {
            this.memoizedIsInitialized = (byte) -1;
        }

        public static GroupSessionIdentityShareMessageProtobuf parseFrom(byte[] bArr) throws C17951L {
            return PARSER.parseFrom(bArr);
        }

        @Override // com.google.protobuf.AbstractC17945I
        public Builder newBuilderForType(AbstractC17945I.c cVar) {
            return new Builder(cVar, 0);
        }

        public static GroupSessionIdentityShareMessageProtobuf parseFrom(byte[] bArr, C18021x c18021x) throws C17951L {
            return PARSER.parseFrom(bArr, c18021x);
        }

        private GroupSessionIdentityShareMessageProtobuf(AbstractC17991i abstractC17991i, C18021x c18021x) throws C17951L {
            this();
            c18021x.getClass();
            C17954M0 c17954m0 = C17954M0.f57256b;
            C17954M0.a aVar = new C17954M0.a();
            boolean z10 = false;
            while (!z10) {
                try {
                    try {
                        try {
                            int iMo23461F = abstractC17991i.mo23461F();
                            if (iMo23461F != 0) {
                                if (iMo23461F != 10) {
                                    if (!parseUnknownField(abstractC17991i, aVar, c18021x, iMo23461F)) {
                                    }
                                } else {
                                    MRUserIdentity.UserIdentityProtobuf.Builder builder = (this.bitField0_ & 1) != 0 ? this.identity_.toBuilder() : null;
                                    MRUserIdentity.UserIdentityProtobuf userIdentityProtobuf = (MRUserIdentity.UserIdentityProtobuf) abstractC17991i.mo23482v(MRUserIdentity.UserIdentityProtobuf.PARSER, c18021x);
                                    this.identity_ = userIdentityProtobuf;
                                    if (builder != null) {
                                        builder.mergeFrom(userIdentityProtobuf);
                                        this.identity_ = builder.buildPartial();
                                    }
                                    this.bitField0_ |= 1;
                                }
                            }
                            z10 = true;
                        } catch (IOException e10) {
                            C17951L c17951l = new C17951L(e10);
                            c17951l.f57255a = this;
                            throw c17951l;
                        }
                    } catch (C17951L e11) {
                        e11.f57255a = this;
                        throw e11;
                    }
                } catch (Throwable th2) {
                    this.unknownFields = aVar.build();
                    makeExtensionsImmutable();
                    throw th2;
                }
            }
            this.unknownFields = aVar.build();
            makeExtensionsImmutable();
        }

        public static GroupSessionIdentityShareMessageProtobuf parseFrom(InputStream inputStream) throws IOException {
            return (GroupSessionIdentityShareMessageProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream);
        }

        public static GroupSessionIdentityShareMessageProtobuf parseFrom(InputStream inputStream, C18021x c18021x) throws IOException {
            return (GroupSessionIdentityShareMessageProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream, c18021x);
        }

        public static GroupSessionIdentityShareMessageProtobuf parseFrom(AbstractC17991i abstractC17991i) throws IOException {
            return (GroupSessionIdentityShareMessageProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i);
        }

        public static GroupSessionIdentityShareMessageProtobuf parseFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws IOException {
            return (GroupSessionIdentityShareMessageProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i, c18021x);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface GroupSessionIdentityShareMessageProtobufOrBuilder extends InterfaceC17994j0 {
        /* synthetic */ List findInitializationErrors();

        @Override // com.google.protobuf.InterfaceC17994j0
        /* synthetic */ Map getAllFields();

        @Override // com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ InterfaceC17982d0 getDefaultInstanceForType();

        @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ InterfaceC17988g0 getDefaultInstanceForType();

        @Override // com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ C18007q.b getDescriptorForType();

        @Override // com.google.protobuf.InterfaceC17994j0
        /* synthetic */ Object getField(C18007q.g gVar);

        MRUserIdentity.UserIdentityProtobuf getIdentity();

        MRUserIdentity.UserIdentityProtobufOrBuilder getIdentityOrBuilder();

        /* synthetic */ String getInitializationErrorString();

        /* synthetic */ C18007q.g getOneofFieldDescriptor(C18007q.k kVar);

        /* synthetic */ Object getRepeatedField(C18007q.g gVar, int i10);

        /* synthetic */ int getRepeatedFieldCount(C18007q.g gVar);

        @Override // com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ C17954M0 getUnknownFields();

        @Override // com.google.protobuf.InterfaceC17994j0
        /* synthetic */ boolean hasField(C18007q.g gVar);

        boolean hasIdentity();

        /* synthetic */ boolean hasOneof(C18007q.k kVar);

        @Override // com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ boolean isInitialized();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class GroupSessionIdentityShareReplyMessageProtobuf extends AbstractC17945I implements GroupSessionIdentityShareReplyMessageProtobufOrBuilder {
        public static final int LEADERPARTICIPANT_FIELD_NUMBER = 2;
        public static final int LOCALPARTICIPANT_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private int bitField0_;
        private GroupSessionParticipantProtobuf leaderParticipant_;
        private GroupSessionParticipantProtobuf localParticipant_;
        private byte memoizedIsInitialized;
        private static final GroupSessionIdentityShareReplyMessageProtobuf DEFAULT_INSTANCE = new GroupSessionIdentityShareReplyMessageProtobuf();

        @Deprecated
        public static final InterfaceC18012s0<GroupSessionIdentityShareReplyMessageProtobuf> PARSER = new AbstractC17979c<GroupSessionIdentityShareReplyMessageProtobuf>() { // from class: com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionIdentityShareReplyMessageProtobuf.1
            @Override // com.google.protobuf.InterfaceC18012s0
            public GroupSessionIdentityShareReplyMessageProtobuf parsePartialFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws C17951L {
                return new GroupSessionIdentityShareReplyMessageProtobuf(abstractC17991i, c18021x, 0);
            }
        };

        /* JADX INFO: compiled from: MusicApp */
        public static final class Builder extends AbstractC17945I.b<Builder> implements GroupSessionIdentityShareReplyMessageProtobufOrBuilder {
            private int bitField0_;
            private C17934C0<GroupSessionParticipantProtobuf, GroupSessionParticipantProtobuf.Builder, GroupSessionParticipantProtobufOrBuilder> leaderParticipantBuilder_;
            private GroupSessionParticipantProtobuf leaderParticipant_;
            private C17934C0<GroupSessionParticipantProtobuf, GroupSessionParticipantProtobuf.Builder, GroupSessionParticipantProtobufOrBuilder> localParticipantBuilder_;
            private GroupSessionParticipantProtobuf localParticipant_;

            public /* synthetic */ Builder(int i10) {
                this();
            }

            public static final C18007q.b getDescriptor() {
                return MRGroupSessions.f53130x2a1995ab;
            }

            private C17934C0<GroupSessionParticipantProtobuf, GroupSessionParticipantProtobuf.Builder, GroupSessionParticipantProtobufOrBuilder> getLeaderParticipantFieldBuilder() {
                if (this.leaderParticipantBuilder_ == null) {
                    this.leaderParticipantBuilder_ = new C17934C0<>(getLeaderParticipant(), getParentForChildren(), isClean());
                    this.leaderParticipant_ = null;
                }
                return this.leaderParticipantBuilder_;
            }

            private C17934C0<GroupSessionParticipantProtobuf, GroupSessionParticipantProtobuf.Builder, GroupSessionParticipantProtobufOrBuilder> getLocalParticipantFieldBuilder() {
                if (this.localParticipantBuilder_ == null) {
                    this.localParticipantBuilder_ = new C17934C0<>(getLocalParticipant(), getParentForChildren(), isClean());
                    this.localParticipant_ = null;
                }
                return this.localParticipantBuilder_;
            }

            private void maybeForceBuilderInitialization() {
                if (AbstractC17945I.alwaysUseFieldBuilders) {
                    getLocalParticipantFieldBuilder();
                    getLeaderParticipantFieldBuilder();
                }
            }

            public Builder clearLeaderParticipant() {
                C17934C0<GroupSessionParticipantProtobuf, GroupSessionParticipantProtobuf.Builder, GroupSessionParticipantProtobufOrBuilder> c17934c0 = this.leaderParticipantBuilder_;
                if (c17934c0 == null) {
                    this.leaderParticipant_ = null;
                    onChanged();
                } else {
                    c17934c0.m23147c();
                }
                this.bitField0_ &= -3;
                return this;
            }

            public Builder clearLocalParticipant() {
                C17934C0<GroupSessionParticipantProtobuf, GroupSessionParticipantProtobuf.Builder, GroupSessionParticipantProtobufOrBuilder> c17934c0 = this.localParticipantBuilder_;
                if (c17934c0 == null) {
                    this.localParticipant_ = null;
                    onChanged();
                } else {
                    c17934c0.m23147c();
                }
                this.bitField0_ &= -2;
                return this;
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public C18007q.b getDescriptorForType() {
                return MRGroupSessions.f53130x2a1995ab;
            }

            @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionIdentityShareReplyMessageProtobufOrBuilder
            public GroupSessionParticipantProtobuf getLeaderParticipant() {
                C17934C0<GroupSessionParticipantProtobuf, GroupSessionParticipantProtobuf.Builder, GroupSessionParticipantProtobufOrBuilder> c17934c0 = this.leaderParticipantBuilder_;
                if (c17934c0 != null) {
                    return (GroupSessionParticipantProtobuf) c17934c0.m23149e();
                }
                GroupSessionParticipantProtobuf groupSessionParticipantProtobuf = this.leaderParticipant_;
                return groupSessionParticipantProtobuf == null ? GroupSessionParticipantProtobuf.getDefaultInstance() : groupSessionParticipantProtobuf;
            }

            public GroupSessionParticipantProtobuf.Builder getLeaderParticipantBuilder() {
                this.bitField0_ |= 2;
                onChanged();
                return (GroupSessionParticipantProtobuf.Builder) getLeaderParticipantFieldBuilder().m23148d();
            }

            @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionIdentityShareReplyMessageProtobufOrBuilder
            public GroupSessionParticipantProtobufOrBuilder getLeaderParticipantOrBuilder() {
                C17934C0<GroupSessionParticipantProtobuf, GroupSessionParticipantProtobuf.Builder, GroupSessionParticipantProtobufOrBuilder> c17934c0 = this.leaderParticipantBuilder_;
                if (c17934c0 != null) {
                    return (GroupSessionParticipantProtobufOrBuilder) c17934c0.m23150f();
                }
                GroupSessionParticipantProtobuf groupSessionParticipantProtobuf = this.leaderParticipant_;
                return groupSessionParticipantProtobuf == null ? GroupSessionParticipantProtobuf.getDefaultInstance() : groupSessionParticipantProtobuf;
            }

            @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionIdentityShareReplyMessageProtobufOrBuilder
            public GroupSessionParticipantProtobuf getLocalParticipant() {
                C17934C0<GroupSessionParticipantProtobuf, GroupSessionParticipantProtobuf.Builder, GroupSessionParticipantProtobufOrBuilder> c17934c0 = this.localParticipantBuilder_;
                if (c17934c0 != null) {
                    return (GroupSessionParticipantProtobuf) c17934c0.m23149e();
                }
                GroupSessionParticipantProtobuf groupSessionParticipantProtobuf = this.localParticipant_;
                return groupSessionParticipantProtobuf == null ? GroupSessionParticipantProtobuf.getDefaultInstance() : groupSessionParticipantProtobuf;
            }

            public GroupSessionParticipantProtobuf.Builder getLocalParticipantBuilder() {
                this.bitField0_ |= 1;
                onChanged();
                return (GroupSessionParticipantProtobuf.Builder) getLocalParticipantFieldBuilder().m23148d();
            }

            @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionIdentityShareReplyMessageProtobufOrBuilder
            public GroupSessionParticipantProtobufOrBuilder getLocalParticipantOrBuilder() {
                C17934C0<GroupSessionParticipantProtobuf, GroupSessionParticipantProtobuf.Builder, GroupSessionParticipantProtobufOrBuilder> c17934c0 = this.localParticipantBuilder_;
                if (c17934c0 != null) {
                    return (GroupSessionParticipantProtobufOrBuilder) c17934c0.m23150f();
                }
                GroupSessionParticipantProtobuf groupSessionParticipantProtobuf = this.localParticipant_;
                return groupSessionParticipantProtobuf == null ? GroupSessionParticipantProtobuf.getDefaultInstance() : groupSessionParticipantProtobuf;
            }

            @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionIdentityShareReplyMessageProtobufOrBuilder
            public boolean hasLeaderParticipant() {
                return (this.bitField0_ & 2) != 0;
            }

            @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionIdentityShareReplyMessageProtobufOrBuilder
            public boolean hasLocalParticipant() {
                return (this.bitField0_ & 1) != 0;
            }

            @Override // com.google.protobuf.AbstractC17945I.b
            public AbstractC17945I.f internalGetFieldAccessorTable() {
                AbstractC17945I.f fVar = MRGroupSessions.f53131x2d9e129;
                fVar.m23256c(GroupSessionIdentityShareReplyMessageProtobuf.class, Builder.class);
                return fVar;
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public Builder mergeLeaderParticipant(GroupSessionParticipantProtobuf groupSessionParticipantProtobuf) {
                GroupSessionParticipantProtobuf groupSessionParticipantProtobuf2;
                C17934C0<GroupSessionParticipantProtobuf, GroupSessionParticipantProtobuf.Builder, GroupSessionParticipantProtobufOrBuilder> c17934c0 = this.leaderParticipantBuilder_;
                if (c17934c0 == null) {
                    if ((this.bitField0_ & 2) == 0 || (groupSessionParticipantProtobuf2 = this.leaderParticipant_) == null || groupSessionParticipantProtobuf2 == GroupSessionParticipantProtobuf.getDefaultInstance()) {
                        this.leaderParticipant_ = groupSessionParticipantProtobuf;
                    } else {
                        this.leaderParticipant_ = GroupSessionParticipantProtobuf.newBuilder(this.leaderParticipant_).mergeFrom(groupSessionParticipantProtobuf).buildPartial();
                    }
                    onChanged();
                } else {
                    c17934c0.m23151g(groupSessionParticipantProtobuf);
                }
                this.bitField0_ |= 2;
                return this;
            }

            public Builder mergeLocalParticipant(GroupSessionParticipantProtobuf groupSessionParticipantProtobuf) {
                GroupSessionParticipantProtobuf groupSessionParticipantProtobuf2;
                C17934C0<GroupSessionParticipantProtobuf, GroupSessionParticipantProtobuf.Builder, GroupSessionParticipantProtobufOrBuilder> c17934c0 = this.localParticipantBuilder_;
                if (c17934c0 == null) {
                    if ((this.bitField0_ & 1) == 0 || (groupSessionParticipantProtobuf2 = this.localParticipant_) == null || groupSessionParticipantProtobuf2 == GroupSessionParticipantProtobuf.getDefaultInstance()) {
                        this.localParticipant_ = groupSessionParticipantProtobuf;
                    } else {
                        this.localParticipant_ = GroupSessionParticipantProtobuf.newBuilder(this.localParticipant_).mergeFrom(groupSessionParticipantProtobuf).buildPartial();
                    }
                    onChanged();
                } else {
                    c17934c0.m23151g(groupSessionParticipantProtobuf);
                }
                this.bitField0_ |= 1;
                return this;
            }

            public Builder setLeaderParticipant(GroupSessionParticipantProtobuf groupSessionParticipantProtobuf) {
                C17934C0<GroupSessionParticipantProtobuf, GroupSessionParticipantProtobuf.Builder, GroupSessionParticipantProtobufOrBuilder> c17934c0 = this.leaderParticipantBuilder_;
                if (c17934c0 == null) {
                    groupSessionParticipantProtobuf.getClass();
                    this.leaderParticipant_ = groupSessionParticipantProtobuf;
                    onChanged();
                } else {
                    c17934c0.m23153i(groupSessionParticipantProtobuf);
                }
                this.bitField0_ |= 2;
                return this;
            }

            public Builder setLocalParticipant(GroupSessionParticipantProtobuf groupSessionParticipantProtobuf) {
                C17934C0<GroupSessionParticipantProtobuf, GroupSessionParticipantProtobuf.Builder, GroupSessionParticipantProtobufOrBuilder> c17934c0 = this.localParticipantBuilder_;
                if (c17934c0 == null) {
                    groupSessionParticipantProtobuf.getClass();
                    this.localParticipant_ = groupSessionParticipantProtobuf;
                    onChanged();
                } else {
                    c17934c0.m23153i(groupSessionParticipantProtobuf);
                }
                this.bitField0_ |= 1;
                return this;
            }

            public /* synthetic */ Builder(AbstractC17945I.c cVar, int i10) {
                this(cVar);
            }

            private Builder() {
                maybeForceBuilderInitialization();
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
            public Builder addRepeatedField(C18007q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
            public GroupSessionIdentityShareReplyMessageProtobuf build() {
                GroupSessionIdentityShareReplyMessageProtobuf groupSessionIdentityShareReplyMessageProtobufBuildPartial = buildPartial();
                if (groupSessionIdentityShareReplyMessageProtobufBuildPartial.isInitialized()) {
                    return groupSessionIdentityShareReplyMessageProtobufBuildPartial;
                }
                throw AbstractC17975a.a.newUninitializedMessageException((InterfaceC17982d0) groupSessionIdentityShareReplyMessageProtobufBuildPartial);
            }

            @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
            public GroupSessionIdentityShareReplyMessageProtobuf buildPartial() {
                int i10;
                GroupSessionIdentityShareReplyMessageProtobuf groupSessionIdentityShareReplyMessageProtobuf = new GroupSessionIdentityShareReplyMessageProtobuf(this);
                int i11 = this.bitField0_;
                if ((i11 & 1) != 0) {
                    C17934C0<GroupSessionParticipantProtobuf, GroupSessionParticipantProtobuf.Builder, GroupSessionParticipantProtobufOrBuilder> c17934c0 = this.localParticipantBuilder_;
                    if (c17934c0 == null) {
                        groupSessionIdentityShareReplyMessageProtobuf.localParticipant_ = this.localParticipant_;
                    } else {
                        groupSessionIdentityShareReplyMessageProtobuf.localParticipant_ = (GroupSessionParticipantProtobuf) c17934c0.m23146b();
                    }
                    i10 = 1;
                } else {
                    i10 = 0;
                }
                if ((i11 & 2) != 0) {
                    C17934C0<GroupSessionParticipantProtobuf, GroupSessionParticipantProtobuf.Builder, GroupSessionParticipantProtobufOrBuilder> c17934c1 = this.leaderParticipantBuilder_;
                    if (c17934c1 == null) {
                        groupSessionIdentityShareReplyMessageProtobuf.leaderParticipant_ = this.leaderParticipant_;
                    } else {
                        groupSessionIdentityShareReplyMessageProtobuf.leaderParticipant_ = (GroupSessionParticipantProtobuf) c17934c1.m23146b();
                    }
                    i10 |= 2;
                }
                groupSessionIdentityShareReplyMessageProtobuf.bitField0_ = i10;
                onBuilt();
                return groupSessionIdentityShareReplyMessageProtobuf;
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
            public Builder clearField(C18007q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public GroupSessionIdentityShareReplyMessageProtobuf getDefaultInstanceForType() {
                return GroupSessionIdentityShareReplyMessageProtobuf.getDefaultInstance();
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
            public Builder setField(C18007q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            @Override // com.google.protobuf.AbstractC17945I.b
            /* JADX INFO: renamed from: setRepeatedField */
            public Builder mo32336setRepeatedField(C18007q.g gVar, int i10, Object obj) {
                return (Builder) super.mo32336setRepeatedField(gVar, i10, obj);
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
            public final Builder setUnknownFields(C17954M0 c17954m0) {
                return (Builder) super.setUnknownFields(c17954m0);
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a
            /* JADX INFO: renamed from: clearOneof */
            public Builder mo32333clearOneof(C18007q.k kVar) {
                return (Builder) super.mo32333clearOneof(kVar);
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a
            /* JADX INFO: renamed from: mergeUnknownFields */
            public final Builder mo32335mergeUnknownFields(C17954M0 c17954m0) {
                return (Builder) super.mo32335mergeUnknownFields(c17954m0);
            }

            private Builder(AbstractC17945I.c cVar) {
                super(cVar);
                maybeForceBuilderInitialization();
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a
            /* JADX INFO: renamed from: clear */
            public Builder mo32332clear() {
                super.mo32332clear();
                C17934C0<GroupSessionParticipantProtobuf, GroupSessionParticipantProtobuf.Builder, GroupSessionParticipantProtobufOrBuilder> c17934c0 = this.localParticipantBuilder_;
                if (c17934c0 == null) {
                    this.localParticipant_ = null;
                } else {
                    c17934c0.m23147c();
                }
                this.bitField0_ &= -2;
                C17934C0<GroupSessionParticipantProtobuf, GroupSessionParticipantProtobuf.Builder, GroupSessionParticipantProtobufOrBuilder> c17934c1 = this.leaderParticipantBuilder_;
                if (c17934c1 == null) {
                    this.leaderParticipant_ = null;
                } else {
                    c17934c1.m23147c();
                }
                this.bitField0_ &= -3;
                return this;
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a, com.google.protobuf.AbstractC17977b.a
            /* JADX INFO: renamed from: clone */
            public Builder mo32334clone() {
                return (Builder) super.mo32334clone();
            }

            @Override // com.google.protobuf.AbstractC17975a.a, com.google.protobuf.InterfaceC17982d0.a
            public Builder mergeFrom(InterfaceC17982d0 interfaceC17982d0) {
                if (interfaceC17982d0 instanceof GroupSessionIdentityShareReplyMessageProtobuf) {
                    return mergeFrom((GroupSessionIdentityShareReplyMessageProtobuf) interfaceC17982d0);
                }
                super.mergeFrom(interfaceC17982d0);
                return this;
            }

            public Builder setLeaderParticipant(GroupSessionParticipantProtobuf.Builder builder) {
                C17934C0<GroupSessionParticipantProtobuf, GroupSessionParticipantProtobuf.Builder, GroupSessionParticipantProtobufOrBuilder> c17934c0 = this.leaderParticipantBuilder_;
                if (c17934c0 == null) {
                    this.leaderParticipant_ = builder.build();
                    onChanged();
                } else {
                    c17934c0.m23153i(builder.build());
                }
                this.bitField0_ |= 2;
                return this;
            }

            public Builder setLocalParticipant(GroupSessionParticipantProtobuf.Builder builder) {
                C17934C0<GroupSessionParticipantProtobuf, GroupSessionParticipantProtobuf.Builder, GroupSessionParticipantProtobufOrBuilder> c17934c0 = this.localParticipantBuilder_;
                if (c17934c0 == null) {
                    this.localParticipant_ = builder.build();
                    onChanged();
                } else {
                    c17934c0.m23153i(builder.build());
                }
                this.bitField0_ |= 1;
                return this;
            }

            public Builder mergeFrom(GroupSessionIdentityShareReplyMessageProtobuf groupSessionIdentityShareReplyMessageProtobuf) {
                if (groupSessionIdentityShareReplyMessageProtobuf == GroupSessionIdentityShareReplyMessageProtobuf.getDefaultInstance()) {
                    return this;
                }
                if (groupSessionIdentityShareReplyMessageProtobuf.hasLocalParticipant()) {
                    mergeLocalParticipant(groupSessionIdentityShareReplyMessageProtobuf.getLocalParticipant());
                }
                if (groupSessionIdentityShareReplyMessageProtobuf.hasLeaderParticipant()) {
                    mergeLeaderParticipant(groupSessionIdentityShareReplyMessageProtobuf.getLeaderParticipant());
                }
                mo32335mergeUnknownFields(((AbstractC17945I) groupSessionIdentityShareReplyMessageProtobuf).unknownFields);
                onChanged();
                return this;
            }

            /* JADX WARN: Code duplicated, block: B:16:0x001f  */
            @Override // com.google.protobuf.AbstractC17975a.a, com.google.protobuf.AbstractC17977b.a, com.google.protobuf.InterfaceC17988g0.a
            public Builder mergeFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws Throwable {
                GroupSessionIdentityShareReplyMessageProtobuf groupSessionIdentityShareReplyMessageProtobuf = null;
                try {
                    try {
                        GroupSessionIdentityShareReplyMessageProtobuf partialFrom = GroupSessionIdentityShareReplyMessageProtobuf.PARSER.parsePartialFrom(abstractC17991i, c18021x);
                        if (partialFrom != null) {
                            mergeFrom(partialFrom);
                        }
                        return this;
                    } catch (C17951L e10) {
                        GroupSessionIdentityShareReplyMessageProtobuf groupSessionIdentityShareReplyMessageProtobuf2 = (GroupSessionIdentityShareReplyMessageProtobuf) e10.f57255a;
                        try {
                            throw e10.m23291i();
                        } catch (Throwable th2) {
                            th = th2;
                            groupSessionIdentityShareReplyMessageProtobuf = groupSessionIdentityShareReplyMessageProtobuf2;
                            if (groupSessionIdentityShareReplyMessageProtobuf != null) {
                                mergeFrom(groupSessionIdentityShareReplyMessageProtobuf);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    if (groupSessionIdentityShareReplyMessageProtobuf != null) {
                        mergeFrom(groupSessionIdentityShareReplyMessageProtobuf);
                    }
                    throw th;
                }
            }
        }

        public /* synthetic */ GroupSessionIdentityShareReplyMessageProtobuf(Builder builder) {
            this((AbstractC17945I.b<?>) builder);
        }

        public static GroupSessionIdentityShareReplyMessageProtobuf getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final C18007q.b getDescriptor() {
            return MRGroupSessions.f53130x2a1995ab;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static GroupSessionIdentityShareReplyMessageProtobuf parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (GroupSessionIdentityShareReplyMessageProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static GroupSessionIdentityShareReplyMessageProtobuf parseFrom(ByteBuffer byteBuffer) throws C17951L {
            return PARSER.parseFrom(byteBuffer);
        }

        public static InterfaceC18012s0<GroupSessionIdentityShareReplyMessageProtobuf> parser() {
            return PARSER;
        }

        @Override // com.google.protobuf.AbstractC17975a
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof GroupSessionIdentityShareReplyMessageProtobuf)) {
                return super.equals(obj);
            }
            GroupSessionIdentityShareReplyMessageProtobuf groupSessionIdentityShareReplyMessageProtobuf = (GroupSessionIdentityShareReplyMessageProtobuf) obj;
            if (hasLocalParticipant() != groupSessionIdentityShareReplyMessageProtobuf.hasLocalParticipant()) {
                return false;
            }
            if ((!hasLocalParticipant() || getLocalParticipant().equals(groupSessionIdentityShareReplyMessageProtobuf.getLocalParticipant())) && hasLeaderParticipant() == groupSessionIdentityShareReplyMessageProtobuf.hasLeaderParticipant()) {
                return (!hasLeaderParticipant() || getLeaderParticipant().equals(groupSessionIdentityShareReplyMessageProtobuf.getLeaderParticipant())) && this.unknownFields.equals(groupSessionIdentityShareReplyMessageProtobuf.unknownFields);
            }
            return false;
        }

        @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionIdentityShareReplyMessageProtobufOrBuilder
        public GroupSessionParticipantProtobuf getLeaderParticipant() {
            GroupSessionParticipantProtobuf groupSessionParticipantProtobuf = this.leaderParticipant_;
            return groupSessionParticipantProtobuf == null ? GroupSessionParticipantProtobuf.getDefaultInstance() : groupSessionParticipantProtobuf;
        }

        @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionIdentityShareReplyMessageProtobufOrBuilder
        public GroupSessionParticipantProtobufOrBuilder getLeaderParticipantOrBuilder() {
            GroupSessionParticipantProtobuf groupSessionParticipantProtobuf = this.leaderParticipant_;
            return groupSessionParticipantProtobuf == null ? GroupSessionParticipantProtobuf.getDefaultInstance() : groupSessionParticipantProtobuf;
        }

        @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionIdentityShareReplyMessageProtobufOrBuilder
        public GroupSessionParticipantProtobuf getLocalParticipant() {
            GroupSessionParticipantProtobuf groupSessionParticipantProtobuf = this.localParticipant_;
            return groupSessionParticipantProtobuf == null ? GroupSessionParticipantProtobuf.getDefaultInstance() : groupSessionParticipantProtobuf;
        }

        @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionIdentityShareReplyMessageProtobufOrBuilder
        public GroupSessionParticipantProtobufOrBuilder getLocalParticipantOrBuilder() {
            GroupSessionParticipantProtobuf groupSessionParticipantProtobuf = this.localParticipant_;
            return groupSessionParticipantProtobuf == null ? GroupSessionParticipantProtobuf.getDefaultInstance() : groupSessionParticipantProtobuf;
        }

        @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17988g0
        public InterfaceC18012s0<GroupSessionIdentityShareReplyMessageProtobuf> getParserForType() {
            return PARSER;
        }

        @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
        public int getSerializedSize() {
            int i10 = this.memoizedSize;
            if (i10 != -1) {
                return i10;
            }
            int iM23572o = (this.bitField0_ & 1) != 0 ? AbstractC17995k.m23572o(1, getLocalParticipant()) : 0;
            if ((this.bitField0_ & 2) != 0) {
                iM23572o += AbstractC17995k.m23572o(2, getLeaderParticipant());
            }
            int serializedSize = this.unknownFields.getSerializedSize() + iM23572o;
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final C17954M0 getUnknownFields() {
            return this.unknownFields;
        }

        @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionIdentityShareReplyMessageProtobufOrBuilder
        public boolean hasLeaderParticipant() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionIdentityShareReplyMessageProtobufOrBuilder
        public boolean hasLocalParticipant() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.google.protobuf.AbstractC17975a
        public int hashCode() {
            int i10 = this.memoizedHashCode;
            if (i10 != 0) {
                return i10;
            }
            int iHashCode = getDescriptor().hashCode() + 779;
            if (hasLocalParticipant()) {
                iHashCode = C1894b.m3196a(iHashCode, 37, 1, 53) + getLocalParticipant().hashCode();
            }
            if (hasLeaderParticipant()) {
                iHashCode = C1894b.m3196a(iHashCode, 37, 2, 53) + getLeaderParticipant().hashCode();
            }
            int iHashCode2 = this.unknownFields.hashCode() + (iHashCode * 29);
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.google.protobuf.AbstractC17945I
        public AbstractC17945I.f internalGetFieldAccessorTable() {
            AbstractC17945I.f fVar = MRGroupSessions.f53131x2d9e129;
            fVar.m23256c(GroupSessionIdentityShareReplyMessageProtobuf.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            byte b10 = this.memoizedIsInitialized;
            if (b10 == 1) {
                return true;
            }
            if (b10 == 0) {
                return false;
            }
            this.memoizedIsInitialized = (byte) 1;
            return true;
        }

        @Override // com.google.protobuf.AbstractC17945I
        public Object newInstance(AbstractC17945I.g gVar) {
            return new GroupSessionIdentityShareReplyMessageProtobuf();
        }

        @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
        public void writeTo(AbstractC17995k abstractC17995k) throws IOException {
            if ((this.bitField0_ & 1) != 0) {
                abstractC17995k.mo23588J(1, getLocalParticipant());
            }
            if ((this.bitField0_ & 2) != 0) {
                abstractC17995k.mo23588J(2, getLeaderParticipant());
            }
            this.unknownFields.writeTo(abstractC17995k);
        }

        public /* synthetic */ GroupSessionIdentityShareReplyMessageProtobuf(AbstractC17991i abstractC17991i, C18021x c18021x, int i10) {
            this(abstractC17991i, c18021x);
        }

        public static Builder newBuilder(GroupSessionIdentityShareReplyMessageProtobuf groupSessionIdentityShareReplyMessageProtobuf) {
            return DEFAULT_INSTANCE.toBuilder().mergeFrom(groupSessionIdentityShareReplyMessageProtobuf);
        }

        public static GroupSessionIdentityShareReplyMessageProtobuf parseFrom(ByteBuffer byteBuffer, C18021x c18021x) throws C17951L {
            return PARSER.parseFrom(byteBuffer, c18021x);
        }

        private GroupSessionIdentityShareReplyMessageProtobuf(AbstractC17945I.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static GroupSessionIdentityShareReplyMessageProtobuf parseDelimitedFrom(InputStream inputStream, C18021x c18021x) throws IOException {
            return (GroupSessionIdentityShareReplyMessageProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream, c18021x);
        }

        public static GroupSessionIdentityShareReplyMessageProtobuf parseFrom(AbstractC17989h abstractC17989h) throws C17951L {
            return PARSER.parseFrom(abstractC17989h);
        }

        @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public GroupSessionIdentityShareReplyMessageProtobuf getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
        public Builder toBuilder() {
            int i10 = 0;
            return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
        }

        public static GroupSessionIdentityShareReplyMessageProtobuf parseFrom(AbstractC17989h abstractC17989h, C18021x c18021x) throws C17951L {
            return PARSER.parseFrom(abstractC17989h, c18021x);
        }

        @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
        public Builder newBuilderForType() {
            return newBuilder();
        }

        private GroupSessionIdentityShareReplyMessageProtobuf() {
            this.memoizedIsInitialized = (byte) -1;
        }

        public static GroupSessionIdentityShareReplyMessageProtobuf parseFrom(byte[] bArr) throws C17951L {
            return PARSER.parseFrom(bArr);
        }

        @Override // com.google.protobuf.AbstractC17945I
        public Builder newBuilderForType(AbstractC17945I.c cVar) {
            return new Builder(cVar, 0);
        }

        public static GroupSessionIdentityShareReplyMessageProtobuf parseFrom(byte[] bArr, C18021x c18021x) throws C17951L {
            return PARSER.parseFrom(bArr, c18021x);
        }

        private GroupSessionIdentityShareReplyMessageProtobuf(AbstractC17991i abstractC17991i, C18021x c18021x) throws C17951L {
            GroupSessionParticipantProtobuf.Builder builder;
            this();
            c18021x.getClass();
            C17954M0 c17954m0 = C17954M0.f57256b;
            C17954M0.a aVar = new C17954M0.a();
            boolean z10 = false;
            while (!z10) {
                try {
                    try {
                        int iMo23461F = abstractC17991i.mo23461F();
                        if (iMo23461F != 0) {
                            if (iMo23461F == 10) {
                                builder = (this.bitField0_ & 1) != 0 ? this.localParticipant_.toBuilder() : null;
                                GroupSessionParticipantProtobuf groupSessionParticipantProtobuf = (GroupSessionParticipantProtobuf) abstractC17991i.mo23482v(GroupSessionParticipantProtobuf.PARSER, c18021x);
                                this.localParticipant_ = groupSessionParticipantProtobuf;
                                if (builder != null) {
                                    builder.mergeFrom(groupSessionParticipantProtobuf);
                                    this.localParticipant_ = builder.buildPartial();
                                }
                                this.bitField0_ |= 1;
                            } else if (iMo23461F != 18) {
                                if (!parseUnknownField(abstractC17991i, aVar, c18021x, iMo23461F)) {
                                }
                            } else {
                                builder = (this.bitField0_ & 2) != 0 ? this.leaderParticipant_.toBuilder() : null;
                                GroupSessionParticipantProtobuf groupSessionParticipantProtobuf2 = (GroupSessionParticipantProtobuf) abstractC17991i.mo23482v(GroupSessionParticipantProtobuf.PARSER, c18021x);
                                this.leaderParticipant_ = groupSessionParticipantProtobuf2;
                                if (builder != null) {
                                    builder.mergeFrom(groupSessionParticipantProtobuf2);
                                    this.leaderParticipant_ = builder.buildPartial();
                                }
                                this.bitField0_ |= 2;
                            }
                        }
                        z10 = true;
                    } catch (C17951L e10) {
                        e10.f57255a = this;
                        throw e10;
                    } catch (IOException e11) {
                        C17951L c17951l = new C17951L(e11);
                        c17951l.f57255a = this;
                        throw c17951l;
                    }
                } catch (Throwable th2) {
                    this.unknownFields = aVar.build();
                    makeExtensionsImmutable();
                    throw th2;
                }
            }
            this.unknownFields = aVar.build();
            makeExtensionsImmutable();
        }

        public static GroupSessionIdentityShareReplyMessageProtobuf parseFrom(InputStream inputStream) throws IOException {
            return (GroupSessionIdentityShareReplyMessageProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream);
        }

        public static GroupSessionIdentityShareReplyMessageProtobuf parseFrom(InputStream inputStream, C18021x c18021x) throws IOException {
            return (GroupSessionIdentityShareReplyMessageProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream, c18021x);
        }

        public static GroupSessionIdentityShareReplyMessageProtobuf parseFrom(AbstractC17991i abstractC17991i) throws IOException {
            return (GroupSessionIdentityShareReplyMessageProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i);
        }

        public static GroupSessionIdentityShareReplyMessageProtobuf parseFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws IOException {
            return (GroupSessionIdentityShareReplyMessageProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i, c18021x);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface GroupSessionIdentityShareReplyMessageProtobufOrBuilder extends InterfaceC17994j0 {
        /* synthetic */ List findInitializationErrors();

        @Override // com.google.protobuf.InterfaceC17994j0
        /* synthetic */ Map getAllFields();

        @Override // com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ InterfaceC17982d0 getDefaultInstanceForType();

        @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ InterfaceC17988g0 getDefaultInstanceForType();

        @Override // com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ C18007q.b getDescriptorForType();

        @Override // com.google.protobuf.InterfaceC17994j0
        /* synthetic */ Object getField(C18007q.g gVar);

        /* synthetic */ String getInitializationErrorString();

        GroupSessionParticipantProtobuf getLeaderParticipant();

        GroupSessionParticipantProtobufOrBuilder getLeaderParticipantOrBuilder();

        GroupSessionParticipantProtobuf getLocalParticipant();

        GroupSessionParticipantProtobufOrBuilder getLocalParticipantOrBuilder();

        /* synthetic */ C18007q.g getOneofFieldDescriptor(C18007q.k kVar);

        /* synthetic */ Object getRepeatedField(C18007q.g gVar, int i10);

        /* synthetic */ int getRepeatedFieldCount(C18007q.g gVar);

        @Override // com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ C17954M0 getUnknownFields();

        @Override // com.google.protobuf.InterfaceC17994j0
        /* synthetic */ boolean hasField(C18007q.g gVar);

        boolean hasLeaderParticipant();

        boolean hasLocalParticipant();

        /* synthetic */ boolean hasOneof(C18007q.k kVar);

        @Override // com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ boolean isInitialized();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class GroupSessionInfoProtobuf extends AbstractC17945I implements GroupSessionInfoProtobufOrBuilder {
        public static final int EQUIVALENTMEDIAIDENTIFIER_FIELD_NUMBER = 5;
        public static final int HOSTDISPLAYNAME_FIELD_NUMBER = 2;
        public static final int HOSTED_FIELD_NUMBER = 4;
        public static final int IDENTIFIER_FIELD_NUMBER = 1;
        public static final int ROUTETYPE_FIELD_NUMBER = 3;
        private static final long serialVersionUID = 0;
        private int bitField0_;
        private volatile Object equivalentMediaIdentifier_;
        private volatile Object hostDisplayName_;
        private boolean hosted_;
        private volatile Object identifier_;
        private byte memoizedIsInitialized;
        private int routeType_;
        private static final GroupSessionInfoProtobuf DEFAULT_INSTANCE = new GroupSessionInfoProtobuf();

        @Deprecated
        public static final InterfaceC18012s0<GroupSessionInfoProtobuf> PARSER = new AbstractC17979c<GroupSessionInfoProtobuf>() { // from class: com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionInfoProtobuf.1
            @Override // com.google.protobuf.InterfaceC18012s0
            public GroupSessionInfoProtobuf parsePartialFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws C17951L {
                return new GroupSessionInfoProtobuf(abstractC17991i, c18021x, 0);
            }
        };

        /* JADX INFO: compiled from: MusicApp */
        public static final class Builder extends AbstractC17945I.b<Builder> implements GroupSessionInfoProtobufOrBuilder {
            private int bitField0_;
            private Object equivalentMediaIdentifier_;
            private Object hostDisplayName_;
            private boolean hosted_;
            private Object identifier_;
            private int routeType_;

            public /* synthetic */ Builder(int i10) {
                this();
            }

            public static final C18007q.b getDescriptor() {
                return MRGroupSessions.internal_static_GroupSessionInfoProtobuf_descriptor;
            }

            private void maybeForceBuilderInitialization() {
                boolean unused = AbstractC17945I.alwaysUseFieldBuilders;
            }

            public Builder clearEquivalentMediaIdentifier() {
                this.bitField0_ &= -17;
                this.equivalentMediaIdentifier_ = GroupSessionInfoProtobuf.getDefaultInstance().getEquivalentMediaIdentifier();
                onChanged();
                return this;
            }

            public Builder clearHostDisplayName() {
                this.bitField0_ &= -3;
                this.hostDisplayName_ = GroupSessionInfoProtobuf.getDefaultInstance().getHostDisplayName();
                onChanged();
                return this;
            }

            public Builder clearHosted() {
                this.bitField0_ &= -9;
                this.hosted_ = false;
                onChanged();
                return this;
            }

            public Builder clearIdentifier() {
                this.bitField0_ &= -2;
                this.identifier_ = GroupSessionInfoProtobuf.getDefaultInstance().getIdentifier();
                onChanged();
                return this;
            }

            public Builder clearRouteType() {
                this.bitField0_ &= -5;
                this.routeType_ = 0;
                onChanged();
                return this;
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public C18007q.b getDescriptorForType() {
                return MRGroupSessions.internal_static_GroupSessionInfoProtobuf_descriptor;
            }

            @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionInfoProtobufOrBuilder
            public String getEquivalentMediaIdentifier() {
                Object obj = this.equivalentMediaIdentifier_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
                abstractC17989h.getClass();
                String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
                if (abstractC17989h.mo23444r()) {
                    this.equivalentMediaIdentifier_ = strM23438B;
                }
                return strM23438B;
            }

            @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionInfoProtobufOrBuilder
            public AbstractC17989h getEquivalentMediaIdentifierBytes() {
                Object obj = this.equivalentMediaIdentifier_;
                if (!(obj instanceof String)) {
                    return (AbstractC17989h) obj;
                }
                AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
                this.equivalentMediaIdentifier_ = hVarM23436g;
                return hVarM23436g;
            }

            @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionInfoProtobufOrBuilder
            public String getHostDisplayName() {
                Object obj = this.hostDisplayName_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
                abstractC17989h.getClass();
                String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
                if (abstractC17989h.mo23444r()) {
                    this.hostDisplayName_ = strM23438B;
                }
                return strM23438B;
            }

            @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionInfoProtobufOrBuilder
            public AbstractC17989h getHostDisplayNameBytes() {
                Object obj = this.hostDisplayName_;
                if (!(obj instanceof String)) {
                    return (AbstractC17989h) obj;
                }
                AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
                this.hostDisplayName_ = hVarM23436g;
                return hVarM23436g;
            }

            @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionInfoProtobufOrBuilder
            public boolean getHosted() {
                return this.hosted_;
            }

            @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionInfoProtobufOrBuilder
            public String getIdentifier() {
                Object obj = this.identifier_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
                abstractC17989h.getClass();
                String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
                if (abstractC17989h.mo23444r()) {
                    this.identifier_ = strM23438B;
                }
                return strM23438B;
            }

            @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionInfoProtobufOrBuilder
            public AbstractC17989h getIdentifierBytes() {
                Object obj = this.identifier_;
                if (!(obj instanceof String)) {
                    return (AbstractC17989h) obj;
                }
                AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
                this.identifier_ = hVarM23436g;
                return hVarM23436g;
            }

            @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionInfoProtobufOrBuilder
            public GroupSessionRouteType getRouteType() {
                GroupSessionRouteType groupSessionRouteTypeValueOf = GroupSessionRouteType.valueOf(this.routeType_);
                return groupSessionRouteTypeValueOf == null ? GroupSessionRouteType.GroupSessionRouteTypeUnknown : groupSessionRouteTypeValueOf;
            }

            @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionInfoProtobufOrBuilder
            public boolean hasEquivalentMediaIdentifier() {
                return (this.bitField0_ & 16) != 0;
            }

            @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionInfoProtobufOrBuilder
            public boolean hasHostDisplayName() {
                return (this.bitField0_ & 2) != 0;
            }

            @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionInfoProtobufOrBuilder
            public boolean hasHosted() {
                return (this.bitField0_ & 8) != 0;
            }

            @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionInfoProtobufOrBuilder
            public boolean hasIdentifier() {
                return (this.bitField0_ & 1) != 0;
            }

            @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionInfoProtobufOrBuilder
            public boolean hasRouteType() {
                return (this.bitField0_ & 4) != 0;
            }

            @Override // com.google.protobuf.AbstractC17945I.b
            public AbstractC17945I.f internalGetFieldAccessorTable() {
                AbstractC17945I.f fVar = MRGroupSessions.internal_static_GroupSessionInfoProtobuf_fieldAccessorTable;
                fVar.m23256c(GroupSessionInfoProtobuf.class, Builder.class);
                return fVar;
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final boolean isInitialized() {
                return hasIdentifier() && hasHostDisplayName() && hasRouteType() && hasHosted();
            }

            public Builder setEquivalentMediaIdentifier(String str) {
                str.getClass();
                this.bitField0_ |= 16;
                this.equivalentMediaIdentifier_ = str;
                onChanged();
                return this;
            }

            public Builder setEquivalentMediaIdentifierBytes(AbstractC17989h abstractC17989h) {
                abstractC17989h.getClass();
                this.bitField0_ |= 16;
                this.equivalentMediaIdentifier_ = abstractC17989h;
                onChanged();
                return this;
            }

            public Builder setHostDisplayName(String str) {
                str.getClass();
                this.bitField0_ |= 2;
                this.hostDisplayName_ = str;
                onChanged();
                return this;
            }

            public Builder setHostDisplayNameBytes(AbstractC17989h abstractC17989h) {
                abstractC17989h.getClass();
                this.bitField0_ |= 2;
                this.hostDisplayName_ = abstractC17989h;
                onChanged();
                return this;
            }

            public Builder setHosted(boolean z10) {
                this.bitField0_ |= 8;
                this.hosted_ = z10;
                onChanged();
                return this;
            }

            public Builder setIdentifier(String str) {
                str.getClass();
                this.bitField0_ |= 1;
                this.identifier_ = str;
                onChanged();
                return this;
            }

            public Builder setIdentifierBytes(AbstractC17989h abstractC17989h) {
                abstractC17989h.getClass();
                this.bitField0_ |= 1;
                this.identifier_ = abstractC17989h;
                onChanged();
                return this;
            }

            public Builder setRouteType(GroupSessionRouteType groupSessionRouteType) {
                groupSessionRouteType.getClass();
                this.bitField0_ |= 4;
                this.routeType_ = groupSessionRouteType.getNumber();
                onChanged();
                return this;
            }

            public /* synthetic */ Builder(AbstractC17945I.c cVar, int i10) {
                this(cVar);
            }

            private Builder() {
                this.identifier_ = "";
                this.hostDisplayName_ = "";
                this.routeType_ = 0;
                this.equivalentMediaIdentifier_ = "";
                maybeForceBuilderInitialization();
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
            public Builder addRepeatedField(C18007q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
            public GroupSessionInfoProtobuf build() {
                GroupSessionInfoProtobuf groupSessionInfoProtobufBuildPartial = buildPartial();
                if (groupSessionInfoProtobufBuildPartial.isInitialized()) {
                    return groupSessionInfoProtobufBuildPartial;
                }
                throw AbstractC17975a.a.newUninitializedMessageException((InterfaceC17982d0) groupSessionInfoProtobufBuildPartial);
            }

            @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
            public GroupSessionInfoProtobuf buildPartial() {
                GroupSessionInfoProtobuf groupSessionInfoProtobuf = new GroupSessionInfoProtobuf(this);
                int i10 = this.bitField0_;
                int i11 = (i10 & 1) != 0 ? 1 : 0;
                groupSessionInfoProtobuf.identifier_ = this.identifier_;
                if ((i10 & 2) != 0) {
                    i11 |= 2;
                }
                groupSessionInfoProtobuf.hostDisplayName_ = this.hostDisplayName_;
                if ((i10 & 4) != 0) {
                    i11 |= 4;
                }
                groupSessionInfoProtobuf.routeType_ = this.routeType_;
                if ((i10 & 8) != 0) {
                    groupSessionInfoProtobuf.hosted_ = this.hosted_;
                    i11 |= 8;
                }
                if ((i10 & 16) != 0) {
                    i11 |= 16;
                }
                groupSessionInfoProtobuf.equivalentMediaIdentifier_ = this.equivalentMediaIdentifier_;
                groupSessionInfoProtobuf.bitField0_ = i11;
                onBuilt();
                return groupSessionInfoProtobuf;
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
            public Builder clearField(C18007q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public GroupSessionInfoProtobuf getDefaultInstanceForType() {
                return GroupSessionInfoProtobuf.getDefaultInstance();
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
            public Builder setField(C18007q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            @Override // com.google.protobuf.AbstractC17945I.b
            /* JADX INFO: renamed from: setRepeatedField */
            public Builder mo32336setRepeatedField(C18007q.g gVar, int i10, Object obj) {
                return (Builder) super.mo32336setRepeatedField(gVar, i10, obj);
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
            public final Builder setUnknownFields(C17954M0 c17954m0) {
                return (Builder) super.setUnknownFields(c17954m0);
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a
            /* JADX INFO: renamed from: clearOneof */
            public Builder mo32333clearOneof(C18007q.k kVar) {
                return (Builder) super.mo32333clearOneof(kVar);
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a
            /* JADX INFO: renamed from: mergeUnknownFields */
            public final Builder mo32335mergeUnknownFields(C17954M0 c17954m0) {
                return (Builder) super.mo32335mergeUnknownFields(c17954m0);
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a
            /* JADX INFO: renamed from: clear */
            public Builder mo32332clear() {
                super.mo32332clear();
                this.identifier_ = "";
                int i10 = this.bitField0_;
                this.hostDisplayName_ = "";
                this.routeType_ = 0;
                this.hosted_ = false;
                this.equivalentMediaIdentifier_ = "";
                this.bitField0_ = i10 & (-32);
                return this;
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a, com.google.protobuf.AbstractC17977b.a
            /* JADX INFO: renamed from: clone */
            public Builder mo32334clone() {
                return (Builder) super.mo32334clone();
            }

            @Override // com.google.protobuf.AbstractC17975a.a, com.google.protobuf.InterfaceC17982d0.a
            public Builder mergeFrom(InterfaceC17982d0 interfaceC17982d0) {
                if (interfaceC17982d0 instanceof GroupSessionInfoProtobuf) {
                    return mergeFrom((GroupSessionInfoProtobuf) interfaceC17982d0);
                }
                super.mergeFrom(interfaceC17982d0);
                return this;
            }

            private Builder(AbstractC17945I.c cVar) {
                super(cVar);
                this.identifier_ = "";
                this.hostDisplayName_ = "";
                this.routeType_ = 0;
                this.equivalentMediaIdentifier_ = "";
                maybeForceBuilderInitialization();
            }

            public Builder mergeFrom(GroupSessionInfoProtobuf groupSessionInfoProtobuf) {
                if (groupSessionInfoProtobuf == GroupSessionInfoProtobuf.getDefaultInstance()) {
                    return this;
                }
                if (groupSessionInfoProtobuf.hasIdentifier()) {
                    this.bitField0_ |= 1;
                    this.identifier_ = groupSessionInfoProtobuf.identifier_;
                    onChanged();
                }
                if (groupSessionInfoProtobuf.hasHostDisplayName()) {
                    this.bitField0_ |= 2;
                    this.hostDisplayName_ = groupSessionInfoProtobuf.hostDisplayName_;
                    onChanged();
                }
                if (groupSessionInfoProtobuf.hasRouteType()) {
                    setRouteType(groupSessionInfoProtobuf.getRouteType());
                }
                if (groupSessionInfoProtobuf.hasHosted()) {
                    setHosted(groupSessionInfoProtobuf.getHosted());
                }
                if (groupSessionInfoProtobuf.hasEquivalentMediaIdentifier()) {
                    this.bitField0_ |= 16;
                    this.equivalentMediaIdentifier_ = groupSessionInfoProtobuf.equivalentMediaIdentifier_;
                    onChanged();
                }
                mo32335mergeUnknownFields(((AbstractC17945I) groupSessionInfoProtobuf).unknownFields);
                onChanged();
                return this;
            }

            /* JADX WARN: Code duplicated, block: B:16:0x001f  */
            @Override // com.google.protobuf.AbstractC17975a.a, com.google.protobuf.AbstractC17977b.a, com.google.protobuf.InterfaceC17988g0.a
            public Builder mergeFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws Throwable {
                GroupSessionInfoProtobuf groupSessionInfoProtobuf = null;
                try {
                    try {
                        GroupSessionInfoProtobuf partialFrom = GroupSessionInfoProtobuf.PARSER.parsePartialFrom(abstractC17991i, c18021x);
                        if (partialFrom != null) {
                            mergeFrom(partialFrom);
                        }
                        return this;
                    } catch (C17951L e10) {
                        GroupSessionInfoProtobuf groupSessionInfoProtobuf2 = (GroupSessionInfoProtobuf) e10.f57255a;
                        try {
                            throw e10.m23291i();
                        } catch (Throwable th2) {
                            th = th2;
                            groupSessionInfoProtobuf = groupSessionInfoProtobuf2;
                            if (groupSessionInfoProtobuf != null) {
                                mergeFrom(groupSessionInfoProtobuf);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    if (groupSessionInfoProtobuf != null) {
                        mergeFrom(groupSessionInfoProtobuf);
                    }
                    throw th;
                }
            }
        }

        public /* synthetic */ GroupSessionInfoProtobuf(Builder builder) {
            this((AbstractC17945I.b<?>) builder);
        }

        public static GroupSessionInfoProtobuf getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final C18007q.b getDescriptor() {
            return MRGroupSessions.internal_static_GroupSessionInfoProtobuf_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static GroupSessionInfoProtobuf parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (GroupSessionInfoProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static GroupSessionInfoProtobuf parseFrom(ByteBuffer byteBuffer) throws C17951L {
            return PARSER.parseFrom(byteBuffer);
        }

        public static InterfaceC18012s0<GroupSessionInfoProtobuf> parser() {
            return PARSER;
        }

        @Override // com.google.protobuf.AbstractC17975a
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof GroupSessionInfoProtobuf)) {
                return super.equals(obj);
            }
            GroupSessionInfoProtobuf groupSessionInfoProtobuf = (GroupSessionInfoProtobuf) obj;
            if (hasIdentifier() != groupSessionInfoProtobuf.hasIdentifier()) {
                return false;
            }
            if ((hasIdentifier() && !getIdentifier().equals(groupSessionInfoProtobuf.getIdentifier())) || hasHostDisplayName() != groupSessionInfoProtobuf.hasHostDisplayName()) {
                return false;
            }
            if ((hasHostDisplayName() && !getHostDisplayName().equals(groupSessionInfoProtobuf.getHostDisplayName())) || hasRouteType() != groupSessionInfoProtobuf.hasRouteType()) {
                return false;
            }
            if ((hasRouteType() && this.routeType_ != groupSessionInfoProtobuf.routeType_) || hasHosted() != groupSessionInfoProtobuf.hasHosted()) {
                return false;
            }
            if ((!hasHosted() || getHosted() == groupSessionInfoProtobuf.getHosted()) && hasEquivalentMediaIdentifier() == groupSessionInfoProtobuf.hasEquivalentMediaIdentifier()) {
                return (!hasEquivalentMediaIdentifier() || getEquivalentMediaIdentifier().equals(groupSessionInfoProtobuf.getEquivalentMediaIdentifier())) && this.unknownFields.equals(groupSessionInfoProtobuf.unknownFields);
            }
            return false;
        }

        @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionInfoProtobufOrBuilder
        public String getEquivalentMediaIdentifier() {
            Object obj = this.equivalentMediaIdentifier_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.equivalentMediaIdentifier_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionInfoProtobufOrBuilder
        public AbstractC17989h getEquivalentMediaIdentifierBytes() {
            Object obj = this.equivalentMediaIdentifier_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.equivalentMediaIdentifier_ = hVarM23436g;
            return hVarM23436g;
        }

        @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionInfoProtobufOrBuilder
        public String getHostDisplayName() {
            Object obj = this.hostDisplayName_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.hostDisplayName_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionInfoProtobufOrBuilder
        public AbstractC17989h getHostDisplayNameBytes() {
            Object obj = this.hostDisplayName_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.hostDisplayName_ = hVarM23436g;
            return hVarM23436g;
        }

        @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionInfoProtobufOrBuilder
        public boolean getHosted() {
            return this.hosted_;
        }

        @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionInfoProtobufOrBuilder
        public String getIdentifier() {
            Object obj = this.identifier_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.identifier_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionInfoProtobufOrBuilder
        public AbstractC17989h getIdentifierBytes() {
            Object obj = this.identifier_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.identifier_ = hVarM23436g;
            return hVarM23436g;
        }

        @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17988g0
        public InterfaceC18012s0<GroupSessionInfoProtobuf> getParserForType() {
            return PARSER;
        }

        @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionInfoProtobufOrBuilder
        public GroupSessionRouteType getRouteType() {
            GroupSessionRouteType groupSessionRouteTypeValueOf = GroupSessionRouteType.valueOf(this.routeType_);
            return groupSessionRouteTypeValueOf == null ? GroupSessionRouteType.GroupSessionRouteTypeUnknown : groupSessionRouteTypeValueOf;
        }

        @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
        public int getSerializedSize() {
            int i10 = this.memoizedSize;
            if (i10 != -1) {
                return i10;
            }
            int iComputeStringSize = (this.bitField0_ & 1) != 0 ? AbstractC17945I.computeStringSize(1, this.identifier_) : 0;
            if ((this.bitField0_ & 2) != 0) {
                iComputeStringSize += AbstractC17945I.computeStringSize(2, this.hostDisplayName_);
            }
            if ((this.bitField0_ & 4) != 0) {
                iComputeStringSize += AbstractC17995k.m23563f(3, this.routeType_);
            }
            if ((this.bitField0_ & 8) != 0) {
                iComputeStringSize += AbstractC17995k.m23559b(4);
            }
            if ((this.bitField0_ & 16) != 0) {
                iComputeStringSize += AbstractC17945I.computeStringSize(5, this.equivalentMediaIdentifier_);
            }
            int serializedSize = this.unknownFields.getSerializedSize() + iComputeStringSize;
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final C17954M0 getUnknownFields() {
            return this.unknownFields;
        }

        @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionInfoProtobufOrBuilder
        public boolean hasEquivalentMediaIdentifier() {
            return (this.bitField0_ & 16) != 0;
        }

        @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionInfoProtobufOrBuilder
        public boolean hasHostDisplayName() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionInfoProtobufOrBuilder
        public boolean hasHosted() {
            return (this.bitField0_ & 8) != 0;
        }

        @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionInfoProtobufOrBuilder
        public boolean hasIdentifier() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionInfoProtobufOrBuilder
        public boolean hasRouteType() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // com.google.protobuf.AbstractC17975a
        public int hashCode() {
            int i10 = this.memoizedHashCode;
            if (i10 != 0) {
                return i10;
            }
            int iHashCode = getDescriptor().hashCode() + 779;
            if (hasIdentifier()) {
                iHashCode = C1894b.m3196a(iHashCode, 37, 1, 53) + getIdentifier().hashCode();
            }
            if (hasHostDisplayName()) {
                iHashCode = C1894b.m3196a(iHashCode, 37, 2, 53) + getHostDisplayName().hashCode();
            }
            if (hasRouteType()) {
                iHashCode = C1894b.m3196a(iHashCode, 37, 3, 53) + this.routeType_;
            }
            if (hasHosted()) {
                iHashCode = C1894b.m3196a(iHashCode, 37, 4, 53) + C17949K.m23277b(getHosted());
            }
            if (hasEquivalentMediaIdentifier()) {
                iHashCode = C1894b.m3196a(iHashCode, 37, 5, 53) + getEquivalentMediaIdentifier().hashCode();
            }
            int iHashCode2 = this.unknownFields.hashCode() + (iHashCode * 29);
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.google.protobuf.AbstractC17945I
        public AbstractC17945I.f internalGetFieldAccessorTable() {
            AbstractC17945I.f fVar = MRGroupSessions.internal_static_GroupSessionInfoProtobuf_fieldAccessorTable;
            fVar.m23256c(GroupSessionInfoProtobuf.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            byte b10 = this.memoizedIsInitialized;
            if (b10 == 1) {
                return true;
            }
            if (b10 == 0) {
                return false;
            }
            if (!hasIdentifier()) {
                this.memoizedIsInitialized = (byte) 0;
                return false;
            }
            if (!hasHostDisplayName()) {
                this.memoizedIsInitialized = (byte) 0;
                return false;
            }
            if (!hasRouteType()) {
                this.memoizedIsInitialized = (byte) 0;
                return false;
            }
            if (hasHosted()) {
                this.memoizedIsInitialized = (byte) 1;
                return true;
            }
            this.memoizedIsInitialized = (byte) 0;
            return false;
        }

        @Override // com.google.protobuf.AbstractC17945I
        public Object newInstance(AbstractC17945I.g gVar) {
            return new GroupSessionInfoProtobuf();
        }

        @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
        public void writeTo(AbstractC17995k abstractC17995k) throws IOException {
            if ((this.bitField0_ & 1) != 0) {
                AbstractC17945I.writeString(abstractC17995k, 1, this.identifier_);
            }
            if ((this.bitField0_ & 2) != 0) {
                AbstractC17945I.writeString(abstractC17995k, 2, this.hostDisplayName_);
            }
            if ((this.bitField0_ & 4) != 0) {
                abstractC17995k.mo23586H(3, this.routeType_);
            }
            if ((this.bitField0_ & 8) != 0) {
                abstractC17995k.mo23602x(4, this.hosted_);
            }
            if ((this.bitField0_ & 16) != 0) {
                AbstractC17945I.writeString(abstractC17995k, 5, this.equivalentMediaIdentifier_);
            }
            this.unknownFields.writeTo(abstractC17995k);
        }

        public /* synthetic */ GroupSessionInfoProtobuf(AbstractC17991i abstractC17991i, C18021x c18021x, int i10) {
            this(abstractC17991i, c18021x);
        }

        public static Builder newBuilder(GroupSessionInfoProtobuf groupSessionInfoProtobuf) {
            return DEFAULT_INSTANCE.toBuilder().mergeFrom(groupSessionInfoProtobuf);
        }

        public static GroupSessionInfoProtobuf parseFrom(ByteBuffer byteBuffer, C18021x c18021x) throws C17951L {
            return PARSER.parseFrom(byteBuffer, c18021x);
        }

        private GroupSessionInfoProtobuf(AbstractC17945I.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static GroupSessionInfoProtobuf parseDelimitedFrom(InputStream inputStream, C18021x c18021x) throws IOException {
            return (GroupSessionInfoProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream, c18021x);
        }

        public static GroupSessionInfoProtobuf parseFrom(AbstractC17989h abstractC17989h) throws C17951L {
            return PARSER.parseFrom(abstractC17989h);
        }

        @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public GroupSessionInfoProtobuf getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
        public Builder toBuilder() {
            int i10 = 0;
            return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
        }

        public static GroupSessionInfoProtobuf parseFrom(AbstractC17989h abstractC17989h, C18021x c18021x) throws C17951L {
            return PARSER.parseFrom(abstractC17989h, c18021x);
        }

        @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
        public Builder newBuilderForType() {
            return newBuilder();
        }

        private GroupSessionInfoProtobuf() {
            this.memoizedIsInitialized = (byte) -1;
            this.identifier_ = "";
            this.hostDisplayName_ = "";
            this.routeType_ = 0;
            this.equivalentMediaIdentifier_ = "";
        }

        public static GroupSessionInfoProtobuf parseFrom(byte[] bArr) throws C17951L {
            return PARSER.parseFrom(bArr);
        }

        @Override // com.google.protobuf.AbstractC17945I
        public Builder newBuilderForType(AbstractC17945I.c cVar) {
            return new Builder(cVar, 0);
        }

        public static GroupSessionInfoProtobuf parseFrom(byte[] bArr, C18021x c18021x) throws C17951L {
            return PARSER.parseFrom(bArr, c18021x);
        }

        public static GroupSessionInfoProtobuf parseFrom(InputStream inputStream) throws IOException {
            return (GroupSessionInfoProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream);
        }

        public static GroupSessionInfoProtobuf parseFrom(InputStream inputStream, C18021x c18021x) throws IOException {
            return (GroupSessionInfoProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream, c18021x);
        }

        private GroupSessionInfoProtobuf(AbstractC17991i abstractC17991i, C18021x c18021x) throws C17951L {
            this();
            c18021x.getClass();
            C17954M0 c17954m0 = C17954M0.f57256b;
            C17954M0.a aVar = new C17954M0.a();
            boolean z10 = false;
            while (!z10) {
                try {
                    try {
                        try {
                            int iMo23461F = abstractC17991i.mo23461F();
                            if (iMo23461F != 0) {
                                if (iMo23461F == 10) {
                                    AbstractC17989h.h hVarMo23473m = abstractC17991i.mo23473m();
                                    this.bitField0_ = 1 | this.bitField0_;
                                    this.identifier_ = hVarMo23473m;
                                } else if (iMo23461F == 18) {
                                    AbstractC17989h.h hVarMo23473m2 = abstractC17991i.mo23473m();
                                    this.bitField0_ |= 2;
                                    this.hostDisplayName_ = hVarMo23473m2;
                                } else if (iMo23461F == 24) {
                                    int iMo23475o = abstractC17991i.mo23475o();
                                    if (GroupSessionRouteType.valueOf(iMo23475o) == null) {
                                        aVar.m23321h(3, iMo23475o);
                                    } else {
                                        this.bitField0_ |= 4;
                                        this.routeType_ = iMo23475o;
                                    }
                                } else if (iMo23461F == 32) {
                                    this.bitField0_ |= 8;
                                    this.hosted_ = abstractC17991i.mo23472l();
                                } else if (iMo23461F != 42) {
                                    if (!parseUnknownField(abstractC17991i, aVar, c18021x, iMo23461F)) {
                                    }
                                } else {
                                    AbstractC17989h.h hVarMo23473m3 = abstractC17991i.mo23473m();
                                    this.bitField0_ |= 16;
                                    this.equivalentMediaIdentifier_ = hVarMo23473m3;
                                }
                            }
                            z10 = true;
                        } catch (IOException e10) {
                            C17951L c17951l = new C17951L(e10);
                            c17951l.f57255a = this;
                            throw c17951l;
                        }
                    } catch (C17951L e11) {
                        e11.f57255a = this;
                        throw e11;
                    }
                } catch (Throwable th2) {
                    this.unknownFields = aVar.build();
                    makeExtensionsImmutable();
                    throw th2;
                }
            }
            this.unknownFields = aVar.build();
            makeExtensionsImmutable();
        }

        public static GroupSessionInfoProtobuf parseFrom(AbstractC17991i abstractC17991i) throws IOException {
            return (GroupSessionInfoProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i);
        }

        public static GroupSessionInfoProtobuf parseFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws IOException {
            return (GroupSessionInfoProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i, c18021x);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface GroupSessionInfoProtobufOrBuilder extends InterfaceC17994j0 {
        /* synthetic */ List findInitializationErrors();

        @Override // com.google.protobuf.InterfaceC17994j0
        /* synthetic */ Map getAllFields();

        @Override // com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ InterfaceC17982d0 getDefaultInstanceForType();

        @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ InterfaceC17988g0 getDefaultInstanceForType();

        @Override // com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ C18007q.b getDescriptorForType();

        String getEquivalentMediaIdentifier();

        AbstractC17989h getEquivalentMediaIdentifierBytes();

        @Override // com.google.protobuf.InterfaceC17994j0
        /* synthetic */ Object getField(C18007q.g gVar);

        String getHostDisplayName();

        AbstractC17989h getHostDisplayNameBytes();

        boolean getHosted();

        String getIdentifier();

        AbstractC17989h getIdentifierBytes();

        /* synthetic */ String getInitializationErrorString();

        /* synthetic */ C18007q.g getOneofFieldDescriptor(C18007q.k kVar);

        /* synthetic */ Object getRepeatedField(C18007q.g gVar, int i10);

        /* synthetic */ int getRepeatedFieldCount(C18007q.g gVar);

        GroupSessionRouteType getRouteType();

        @Override // com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ C17954M0 getUnknownFields();

        boolean hasEquivalentMediaIdentifier();

        @Override // com.google.protobuf.InterfaceC17994j0
        /* synthetic */ boolean hasField(C18007q.g gVar);

        boolean hasHostDisplayName();

        boolean hasHosted();

        boolean hasIdentifier();

        /* synthetic */ boolean hasOneof(C18007q.k kVar);

        boolean hasRouteType();

        @Override // com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ boolean isInitialized();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class GroupSessionJoinRequestProtobuf extends AbstractC17945I implements GroupSessionJoinRequestProtobufOrBuilder {
        public static final int IDENTIFIER_FIELD_NUMBER = 3;
        public static final int IDENTITY_FIELD_NUMBER = 1;
        public static final int OOBKEYS_FIELD_NUMBER = 2;
        private static final long serialVersionUID = 0;
        private int bitField0_;
        private volatile Object identifier_;
        private MRUserIdentity.UserIdentityProtobuf identity_;
        private byte memoizedIsInitialized;
        private InterfaceC17961Q oobKeys_;
        private static final GroupSessionJoinRequestProtobuf DEFAULT_INSTANCE = new GroupSessionJoinRequestProtobuf();

        @Deprecated
        public static final InterfaceC18012s0<GroupSessionJoinRequestProtobuf> PARSER = new AbstractC17979c<GroupSessionJoinRequestProtobuf>() { // from class: com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionJoinRequestProtobuf.1
            @Override // com.google.protobuf.InterfaceC18012s0
            public GroupSessionJoinRequestProtobuf parsePartialFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws C17951L {
                return new GroupSessionJoinRequestProtobuf(abstractC17991i, c18021x, 0);
            }
        };

        /* JADX INFO: compiled from: MusicApp */
        public static final class Builder extends AbstractC17945I.b<Builder> implements GroupSessionJoinRequestProtobufOrBuilder {
            private int bitField0_;
            private Object identifier_;
            private C17934C0<MRUserIdentity.UserIdentityProtobuf, MRUserIdentity.UserIdentityProtobuf.Builder, MRUserIdentity.UserIdentityProtobufOrBuilder> identityBuilder_;
            private MRUserIdentity.UserIdentityProtobuf identity_;
            private InterfaceC17961Q oobKeys_;

            public /* synthetic */ Builder(int i10) {
                this();
            }

            private void ensureOobKeysIsMutable() {
                if ((this.bitField0_ & 2) == 0) {
                    this.oobKeys_ = new C17959P(this.oobKeys_);
                    this.bitField0_ |= 2;
                }
            }

            public static final C18007q.b getDescriptor() {
                return MRGroupSessions.internal_static_GroupSessionJoinRequestProtobuf_descriptor;
            }

            private C17934C0<MRUserIdentity.UserIdentityProtobuf, MRUserIdentity.UserIdentityProtobuf.Builder, MRUserIdentity.UserIdentityProtobufOrBuilder> getIdentityFieldBuilder() {
                if (this.identityBuilder_ == null) {
                    this.identityBuilder_ = new C17934C0<>(getIdentity(), getParentForChildren(), isClean());
                    this.identity_ = null;
                }
                return this.identityBuilder_;
            }

            private void maybeForceBuilderInitialization() {
                if (AbstractC17945I.alwaysUseFieldBuilders) {
                    getIdentityFieldBuilder();
                }
            }

            public Builder addAllOobKeys(Iterable<String> iterable) {
                ensureOobKeysIsMutable();
                AbstractC17977b.a.addAll((Iterable) iterable, (List) this.oobKeys_);
                onChanged();
                return this;
            }

            public Builder addOobKeys(String str) {
                str.getClass();
                ensureOobKeysIsMutable();
                this.oobKeys_.add(str);
                onChanged();
                return this;
            }

            public Builder addOobKeysBytes(AbstractC17989h abstractC17989h) {
                abstractC17989h.getClass();
                ensureOobKeysIsMutable();
                this.oobKeys_.mo23336G(abstractC17989h);
                onChanged();
                return this;
            }

            public Builder clearIdentifier() {
                this.bitField0_ &= -5;
                this.identifier_ = GroupSessionJoinRequestProtobuf.getDefaultInstance().getIdentifier();
                onChanged();
                return this;
            }

            public Builder clearIdentity() {
                C17934C0<MRUserIdentity.UserIdentityProtobuf, MRUserIdentity.UserIdentityProtobuf.Builder, MRUserIdentity.UserIdentityProtobufOrBuilder> c17934c0 = this.identityBuilder_;
                if (c17934c0 == null) {
                    this.identity_ = null;
                    onChanged();
                } else {
                    c17934c0.m23147c();
                }
                this.bitField0_ &= -2;
                return this;
            }

            public Builder clearOobKeys() {
                this.oobKeys_ = C17959P.f57279c;
                this.bitField0_ &= -3;
                onChanged();
                return this;
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public C18007q.b getDescriptorForType() {
                return MRGroupSessions.internal_static_GroupSessionJoinRequestProtobuf_descriptor;
            }

            @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionJoinRequestProtobufOrBuilder
            public String getIdentifier() {
                Object obj = this.identifier_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
                abstractC17989h.getClass();
                String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
                if (abstractC17989h.mo23444r()) {
                    this.identifier_ = strM23438B;
                }
                return strM23438B;
            }

            @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionJoinRequestProtobufOrBuilder
            public AbstractC17989h getIdentifierBytes() {
                Object obj = this.identifier_;
                if (!(obj instanceof String)) {
                    return (AbstractC17989h) obj;
                }
                AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
                this.identifier_ = hVarM23436g;
                return hVarM23436g;
            }

            @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionJoinRequestProtobufOrBuilder
            public MRUserIdentity.UserIdentityProtobuf getIdentity() {
                C17934C0<MRUserIdentity.UserIdentityProtobuf, MRUserIdentity.UserIdentityProtobuf.Builder, MRUserIdentity.UserIdentityProtobufOrBuilder> c17934c0 = this.identityBuilder_;
                if (c17934c0 != null) {
                    return (MRUserIdentity.UserIdentityProtobuf) c17934c0.m23149e();
                }
                MRUserIdentity.UserIdentityProtobuf userIdentityProtobuf = this.identity_;
                return userIdentityProtobuf == null ? MRUserIdentity.UserIdentityProtobuf.getDefaultInstance() : userIdentityProtobuf;
            }

            public MRUserIdentity.UserIdentityProtobuf.Builder getIdentityBuilder() {
                this.bitField0_ |= 1;
                onChanged();
                return (MRUserIdentity.UserIdentityProtobuf.Builder) getIdentityFieldBuilder().m23148d();
            }

            @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionJoinRequestProtobufOrBuilder
            public MRUserIdentity.UserIdentityProtobufOrBuilder getIdentityOrBuilder() {
                C17934C0<MRUserIdentity.UserIdentityProtobuf, MRUserIdentity.UserIdentityProtobuf.Builder, MRUserIdentity.UserIdentityProtobufOrBuilder> c17934c0 = this.identityBuilder_;
                if (c17934c0 != null) {
                    return (MRUserIdentity.UserIdentityProtobufOrBuilder) c17934c0.m23150f();
                }
                MRUserIdentity.UserIdentityProtobuf userIdentityProtobuf = this.identity_;
                return userIdentityProtobuf == null ? MRUserIdentity.UserIdentityProtobuf.getDefaultInstance() : userIdentityProtobuf;
            }

            @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionJoinRequestProtobufOrBuilder
            public String getOobKeys(int i10) {
                return this.oobKeys_.get(i10);
            }

            @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionJoinRequestProtobufOrBuilder
            public AbstractC17989h getOobKeysBytes(int i10) {
                return this.oobKeys_.mo23339t(i10);
            }

            @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionJoinRequestProtobufOrBuilder
            public int getOobKeysCount() {
                return this.oobKeys_.size();
            }

            @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionJoinRequestProtobufOrBuilder
            public boolean hasIdentifier() {
                return (this.bitField0_ & 4) != 0;
            }

            @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionJoinRequestProtobufOrBuilder
            public boolean hasIdentity() {
                return (this.bitField0_ & 1) != 0;
            }

            @Override // com.google.protobuf.AbstractC17945I.b
            public AbstractC17945I.f internalGetFieldAccessorTable() {
                AbstractC17945I.f fVar = MRGroupSessions.f53132x40f1db62;
                fVar.m23256c(GroupSessionJoinRequestProtobuf.class, Builder.class);
                return fVar;
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public Builder mergeIdentity(MRUserIdentity.UserIdentityProtobuf userIdentityProtobuf) {
                MRUserIdentity.UserIdentityProtobuf userIdentityProtobuf2;
                C17934C0<MRUserIdentity.UserIdentityProtobuf, MRUserIdentity.UserIdentityProtobuf.Builder, MRUserIdentity.UserIdentityProtobufOrBuilder> c17934c0 = this.identityBuilder_;
                if (c17934c0 == null) {
                    if ((this.bitField0_ & 1) == 0 || (userIdentityProtobuf2 = this.identity_) == null || userIdentityProtobuf2 == MRUserIdentity.UserIdentityProtobuf.getDefaultInstance()) {
                        this.identity_ = userIdentityProtobuf;
                    } else {
                        this.identity_ = MRUserIdentity.UserIdentityProtobuf.newBuilder(this.identity_).mergeFrom(userIdentityProtobuf).buildPartial();
                    }
                    onChanged();
                } else {
                    c17934c0.m23151g(userIdentityProtobuf);
                }
                this.bitField0_ |= 1;
                return this;
            }

            public Builder setIdentifier(String str) {
                str.getClass();
                this.bitField0_ |= 4;
                this.identifier_ = str;
                onChanged();
                return this;
            }

            public Builder setIdentifierBytes(AbstractC17989h abstractC17989h) {
                abstractC17989h.getClass();
                this.bitField0_ |= 4;
                this.identifier_ = abstractC17989h;
                onChanged();
                return this;
            }

            public Builder setIdentity(MRUserIdentity.UserIdentityProtobuf userIdentityProtobuf) {
                C17934C0<MRUserIdentity.UserIdentityProtobuf, MRUserIdentity.UserIdentityProtobuf.Builder, MRUserIdentity.UserIdentityProtobufOrBuilder> c17934c0 = this.identityBuilder_;
                if (c17934c0 == null) {
                    userIdentityProtobuf.getClass();
                    this.identity_ = userIdentityProtobuf;
                    onChanged();
                } else {
                    c17934c0.m23153i(userIdentityProtobuf);
                }
                this.bitField0_ |= 1;
                return this;
            }

            public Builder setOobKeys(int i10, String str) {
                str.getClass();
                ensureOobKeysIsMutable();
                this.oobKeys_.set(i10, str);
                onChanged();
                return this;
            }

            public /* synthetic */ Builder(AbstractC17945I.c cVar, int i10) {
                this(cVar);
            }

            @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionJoinRequestProtobufOrBuilder
            public InterfaceC18020w0 getOobKeysList() {
                return this.oobKeys_.mo23338o();
            }

            private Builder() {
                this.oobKeys_ = C17959P.f57279c;
                this.identifier_ = "";
                maybeForceBuilderInitialization();
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
            public Builder addRepeatedField(C18007q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
            public GroupSessionJoinRequestProtobuf build() {
                GroupSessionJoinRequestProtobuf groupSessionJoinRequestProtobufBuildPartial = buildPartial();
                if (groupSessionJoinRequestProtobufBuildPartial.isInitialized()) {
                    return groupSessionJoinRequestProtobufBuildPartial;
                }
                throw AbstractC17975a.a.newUninitializedMessageException((InterfaceC17982d0) groupSessionJoinRequestProtobufBuildPartial);
            }

            @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
            public GroupSessionJoinRequestProtobuf buildPartial() {
                int i10;
                GroupSessionJoinRequestProtobuf groupSessionJoinRequestProtobuf = new GroupSessionJoinRequestProtobuf(this);
                int i11 = this.bitField0_;
                if ((i11 & 1) != 0) {
                    C17934C0<MRUserIdentity.UserIdentityProtobuf, MRUserIdentity.UserIdentityProtobuf.Builder, MRUserIdentity.UserIdentityProtobufOrBuilder> c17934c0 = this.identityBuilder_;
                    if (c17934c0 == null) {
                        groupSessionJoinRequestProtobuf.identity_ = this.identity_;
                    } else {
                        groupSessionJoinRequestProtobuf.identity_ = (MRUserIdentity.UserIdentityProtobuf) c17934c0.m23146b();
                    }
                    i10 = 1;
                } else {
                    i10 = 0;
                }
                if ((this.bitField0_ & 2) != 0) {
                    this.oobKeys_ = this.oobKeys_.mo23338o();
                    this.bitField0_ &= -3;
                }
                groupSessionJoinRequestProtobuf.oobKeys_ = this.oobKeys_;
                if ((i11 & 4) != 0) {
                    i10 |= 2;
                }
                groupSessionJoinRequestProtobuf.identifier_ = this.identifier_;
                groupSessionJoinRequestProtobuf.bitField0_ = i10;
                onBuilt();
                return groupSessionJoinRequestProtobuf;
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
            public Builder clearField(C18007q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public GroupSessionJoinRequestProtobuf getDefaultInstanceForType() {
                return GroupSessionJoinRequestProtobuf.getDefaultInstance();
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
            public Builder setField(C18007q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            @Override // com.google.protobuf.AbstractC17945I.b
            /* JADX INFO: renamed from: setRepeatedField */
            public Builder mo32336setRepeatedField(C18007q.g gVar, int i10, Object obj) {
                return (Builder) super.mo32336setRepeatedField(gVar, i10, obj);
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
            public final Builder setUnknownFields(C17954M0 c17954m0) {
                return (Builder) super.setUnknownFields(c17954m0);
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a
            /* JADX INFO: renamed from: clearOneof */
            public Builder mo32333clearOneof(C18007q.k kVar) {
                return (Builder) super.mo32333clearOneof(kVar);
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a
            /* JADX INFO: renamed from: mergeUnknownFields */
            public final Builder mo32335mergeUnknownFields(C17954M0 c17954m0) {
                return (Builder) super.mo32335mergeUnknownFields(c17954m0);
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a
            /* JADX INFO: renamed from: clear */
            public Builder mo32332clear() {
                super.mo32332clear();
                C17934C0<MRUserIdentity.UserIdentityProtobuf, MRUserIdentity.UserIdentityProtobuf.Builder, MRUserIdentity.UserIdentityProtobufOrBuilder> c17934c0 = this.identityBuilder_;
                if (c17934c0 == null) {
                    this.identity_ = null;
                } else {
                    c17934c0.m23147c();
                }
                int i10 = this.bitField0_;
                this.bitField0_ = i10 & (-2);
                this.oobKeys_ = C17959P.f57279c;
                this.identifier_ = "";
                this.bitField0_ = i10 & (-8);
                return this;
            }

            private Builder(AbstractC17945I.c cVar) {
                super(cVar);
                this.oobKeys_ = C17959P.f57279c;
                this.identifier_ = "";
                maybeForceBuilderInitialization();
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a, com.google.protobuf.AbstractC17977b.a
            /* JADX INFO: renamed from: clone */
            public Builder mo32334clone() {
                return (Builder) super.mo32334clone();
            }

            @Override // com.google.protobuf.AbstractC17975a.a, com.google.protobuf.InterfaceC17982d0.a
            public Builder mergeFrom(InterfaceC17982d0 interfaceC17982d0) {
                if (interfaceC17982d0 instanceof GroupSessionJoinRequestProtobuf) {
                    return mergeFrom((GroupSessionJoinRequestProtobuf) interfaceC17982d0);
                }
                super.mergeFrom(interfaceC17982d0);
                return this;
            }

            public Builder setIdentity(MRUserIdentity.UserIdentityProtobuf.Builder builder) {
                C17934C0<MRUserIdentity.UserIdentityProtobuf, MRUserIdentity.UserIdentityProtobuf.Builder, MRUserIdentity.UserIdentityProtobufOrBuilder> c17934c0 = this.identityBuilder_;
                if (c17934c0 == null) {
                    this.identity_ = builder.build();
                    onChanged();
                } else {
                    c17934c0.m23153i(builder.build());
                }
                this.bitField0_ |= 1;
                return this;
            }

            public Builder mergeFrom(GroupSessionJoinRequestProtobuf groupSessionJoinRequestProtobuf) {
                if (groupSessionJoinRequestProtobuf == GroupSessionJoinRequestProtobuf.getDefaultInstance()) {
                    return this;
                }
                if (groupSessionJoinRequestProtobuf.hasIdentity()) {
                    mergeIdentity(groupSessionJoinRequestProtobuf.getIdentity());
                }
                if (!groupSessionJoinRequestProtobuf.oobKeys_.isEmpty()) {
                    if (this.oobKeys_.isEmpty()) {
                        this.oobKeys_ = groupSessionJoinRequestProtobuf.oobKeys_;
                        this.bitField0_ &= -3;
                    } else {
                        ensureOobKeysIsMutable();
                        this.oobKeys_.addAll(groupSessionJoinRequestProtobuf.oobKeys_);
                    }
                    onChanged();
                }
                if (groupSessionJoinRequestProtobuf.hasIdentifier()) {
                    this.bitField0_ |= 4;
                    this.identifier_ = groupSessionJoinRequestProtobuf.identifier_;
                    onChanged();
                }
                mo32335mergeUnknownFields(((AbstractC17945I) groupSessionJoinRequestProtobuf).unknownFields);
                onChanged();
                return this;
            }

            /* JADX WARN: Code duplicated, block: B:16:0x001f  */
            @Override // com.google.protobuf.AbstractC17975a.a, com.google.protobuf.AbstractC17977b.a, com.google.protobuf.InterfaceC17988g0.a
            public Builder mergeFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws Throwable {
                GroupSessionJoinRequestProtobuf groupSessionJoinRequestProtobuf = null;
                try {
                    try {
                        GroupSessionJoinRequestProtobuf partialFrom = GroupSessionJoinRequestProtobuf.PARSER.parsePartialFrom(abstractC17991i, c18021x);
                        if (partialFrom != null) {
                            mergeFrom(partialFrom);
                        }
                        return this;
                    } catch (C17951L e10) {
                        GroupSessionJoinRequestProtobuf groupSessionJoinRequestProtobuf2 = (GroupSessionJoinRequestProtobuf) e10.f57255a;
                        try {
                            throw e10.m23291i();
                        } catch (Throwable th2) {
                            th = th2;
                            groupSessionJoinRequestProtobuf = groupSessionJoinRequestProtobuf2;
                            if (groupSessionJoinRequestProtobuf != null) {
                                mergeFrom(groupSessionJoinRequestProtobuf);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    if (groupSessionJoinRequestProtobuf != null) {
                        mergeFrom(groupSessionJoinRequestProtobuf);
                    }
                    throw th;
                }
            }
        }

        public /* synthetic */ GroupSessionJoinRequestProtobuf(Builder builder) {
            this((AbstractC17945I.b<?>) builder);
        }

        public static GroupSessionJoinRequestProtobuf getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final C18007q.b getDescriptor() {
            return MRGroupSessions.internal_static_GroupSessionJoinRequestProtobuf_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static GroupSessionJoinRequestProtobuf parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (GroupSessionJoinRequestProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static GroupSessionJoinRequestProtobuf parseFrom(ByteBuffer byteBuffer) throws C17951L {
            return PARSER.parseFrom(byteBuffer);
        }

        public static InterfaceC18012s0<GroupSessionJoinRequestProtobuf> parser() {
            return PARSER;
        }

        @Override // com.google.protobuf.AbstractC17975a
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof GroupSessionJoinRequestProtobuf)) {
                return super.equals(obj);
            }
            GroupSessionJoinRequestProtobuf groupSessionJoinRequestProtobuf = (GroupSessionJoinRequestProtobuf) obj;
            if (hasIdentity() != groupSessionJoinRequestProtobuf.hasIdentity()) {
                return false;
            }
            if ((!hasIdentity() || getIdentity().equals(groupSessionJoinRequestProtobuf.getIdentity())) && getOobKeysList().equals(groupSessionJoinRequestProtobuf.getOobKeysList()) && hasIdentifier() == groupSessionJoinRequestProtobuf.hasIdentifier()) {
                return (!hasIdentifier() || getIdentifier().equals(groupSessionJoinRequestProtobuf.getIdentifier())) && this.unknownFields.equals(groupSessionJoinRequestProtobuf.unknownFields);
            }
            return false;
        }

        @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionJoinRequestProtobufOrBuilder
        public String getIdentifier() {
            Object obj = this.identifier_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.identifier_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionJoinRequestProtobufOrBuilder
        public AbstractC17989h getIdentifierBytes() {
            Object obj = this.identifier_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.identifier_ = hVarM23436g;
            return hVarM23436g;
        }

        @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionJoinRequestProtobufOrBuilder
        public MRUserIdentity.UserIdentityProtobuf getIdentity() {
            MRUserIdentity.UserIdentityProtobuf userIdentityProtobuf = this.identity_;
            return userIdentityProtobuf == null ? MRUserIdentity.UserIdentityProtobuf.getDefaultInstance() : userIdentityProtobuf;
        }

        @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionJoinRequestProtobufOrBuilder
        public MRUserIdentity.UserIdentityProtobufOrBuilder getIdentityOrBuilder() {
            MRUserIdentity.UserIdentityProtobuf userIdentityProtobuf = this.identity_;
            return userIdentityProtobuf == null ? MRUserIdentity.UserIdentityProtobuf.getDefaultInstance() : userIdentityProtobuf;
        }

        @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionJoinRequestProtobufOrBuilder
        public String getOobKeys(int i10) {
            return this.oobKeys_.get(i10);
        }

        @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionJoinRequestProtobufOrBuilder
        public AbstractC17989h getOobKeysBytes(int i10) {
            return this.oobKeys_.mo23339t(i10);
        }

        @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionJoinRequestProtobufOrBuilder
        public int getOobKeysCount() {
            return this.oobKeys_.size();
        }

        @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17988g0
        public InterfaceC18012s0<GroupSessionJoinRequestProtobuf> getParserForType() {
            return PARSER;
        }

        @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
        public int getSerializedSize() {
            int i10 = this.memoizedSize;
            if (i10 != -1) {
                return i10;
            }
            int iM23572o = (this.bitField0_ & 1) != 0 ? AbstractC17995k.m23572o(1, getIdentity()) : 0;
            int iComputeStringSizeNoTag = 0;
            for (int i11 = 0; i11 < this.oobKeys_.size(); i11++) {
                iComputeStringSizeNoTag += AbstractC17945I.computeStringSizeNoTag(this.oobKeys_.mo23335C(i11));
            }
            int size = getOobKeysList().size() + iM23572o + iComputeStringSizeNoTag;
            if ((this.bitField0_ & 2) != 0) {
                size += AbstractC17945I.computeStringSize(3, this.identifier_);
            }
            int serializedSize = this.unknownFields.getSerializedSize() + size;
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final C17954M0 getUnknownFields() {
            return this.unknownFields;
        }

        @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionJoinRequestProtobufOrBuilder
        public boolean hasIdentifier() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionJoinRequestProtobufOrBuilder
        public boolean hasIdentity() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.google.protobuf.AbstractC17975a
        public int hashCode() {
            int i10 = this.memoizedHashCode;
            if (i10 != 0) {
                return i10;
            }
            int iHashCode = getDescriptor().hashCode() + 779;
            if (hasIdentity()) {
                iHashCode = C1894b.m3196a(iHashCode, 37, 1, 53) + getIdentity().hashCode();
            }
            if (getOobKeysCount() > 0) {
                iHashCode = C1894b.m3196a(iHashCode, 37, 2, 53) + getOobKeysList().hashCode();
            }
            if (hasIdentifier()) {
                iHashCode = C1894b.m3196a(iHashCode, 37, 3, 53) + getIdentifier().hashCode();
            }
            int iHashCode2 = this.unknownFields.hashCode() + (iHashCode * 29);
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.google.protobuf.AbstractC17945I
        public AbstractC17945I.f internalGetFieldAccessorTable() {
            AbstractC17945I.f fVar = MRGroupSessions.f53132x40f1db62;
            fVar.m23256c(GroupSessionJoinRequestProtobuf.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            byte b10 = this.memoizedIsInitialized;
            if (b10 == 1) {
                return true;
            }
            if (b10 == 0) {
                return false;
            }
            this.memoizedIsInitialized = (byte) 1;
            return true;
        }

        @Override // com.google.protobuf.AbstractC17945I
        public Object newInstance(AbstractC17945I.g gVar) {
            return new GroupSessionJoinRequestProtobuf();
        }

        @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
        public void writeTo(AbstractC17995k abstractC17995k) throws IOException {
            if ((this.bitField0_ & 1) != 0) {
                abstractC17995k.mo23588J(1, getIdentity());
            }
            for (int i10 = 0; i10 < this.oobKeys_.size(); i10++) {
                AbstractC17945I.writeString(abstractC17995k, 2, this.oobKeys_.mo23335C(i10));
            }
            if ((this.bitField0_ & 2) != 0) {
                AbstractC17945I.writeString(abstractC17995k, 3, this.identifier_);
            }
            this.unknownFields.writeTo(abstractC17995k);
        }

        public /* synthetic */ GroupSessionJoinRequestProtobuf(AbstractC17991i abstractC17991i, C18021x c18021x, int i10) {
            this(abstractC17991i, c18021x);
        }

        public static Builder newBuilder(GroupSessionJoinRequestProtobuf groupSessionJoinRequestProtobuf) {
            return DEFAULT_INSTANCE.toBuilder().mergeFrom(groupSessionJoinRequestProtobuf);
        }

        public static GroupSessionJoinRequestProtobuf parseFrom(ByteBuffer byteBuffer, C18021x c18021x) throws C17951L {
            return PARSER.parseFrom(byteBuffer, c18021x);
        }

        @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionJoinRequestProtobufOrBuilder
        public InterfaceC18020w0 getOobKeysList() {
            return this.oobKeys_;
        }

        private GroupSessionJoinRequestProtobuf(AbstractC17945I.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static GroupSessionJoinRequestProtobuf parseDelimitedFrom(InputStream inputStream, C18021x c18021x) throws IOException {
            return (GroupSessionJoinRequestProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream, c18021x);
        }

        public static GroupSessionJoinRequestProtobuf parseFrom(AbstractC17989h abstractC17989h) throws C17951L {
            return PARSER.parseFrom(abstractC17989h);
        }

        @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public GroupSessionJoinRequestProtobuf getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
        public Builder toBuilder() {
            int i10 = 0;
            return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
        }

        public static GroupSessionJoinRequestProtobuf parseFrom(AbstractC17989h abstractC17989h, C18021x c18021x) throws C17951L {
            return PARSER.parseFrom(abstractC17989h, c18021x);
        }

        @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
        public Builder newBuilderForType() {
            return newBuilder();
        }

        private GroupSessionJoinRequestProtobuf() {
            this.memoizedIsInitialized = (byte) -1;
            this.oobKeys_ = C17959P.f57279c;
            this.identifier_ = "";
        }

        public static GroupSessionJoinRequestProtobuf parseFrom(byte[] bArr) throws C17951L {
            return PARSER.parseFrom(bArr);
        }

        @Override // com.google.protobuf.AbstractC17945I
        public Builder newBuilderForType(AbstractC17945I.c cVar) {
            return new Builder(cVar, 0);
        }

        public static GroupSessionJoinRequestProtobuf parseFrom(byte[] bArr, C18021x c18021x) throws C17951L {
            return PARSER.parseFrom(bArr, c18021x);
        }

        public static GroupSessionJoinRequestProtobuf parseFrom(InputStream inputStream) throws IOException {
            return (GroupSessionJoinRequestProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream);
        }

        private GroupSessionJoinRequestProtobuf(AbstractC17991i abstractC17991i, C18021x c18021x) throws C17951L {
            this();
            c18021x.getClass();
            C17954M0 c17954m0 = C17954M0.f57256b;
            C17954M0.a aVar = new C17954M0.a();
            boolean z10 = false;
            char c10 = 0;
            while (!z10) {
                try {
                    try {
                        int iMo23461F = abstractC17991i.mo23461F();
                        if (iMo23461F != 0) {
                            if (iMo23461F == 10) {
                                MRUserIdentity.UserIdentityProtobuf.Builder builder = (this.bitField0_ & 1) != 0 ? this.identity_.toBuilder() : null;
                                MRUserIdentity.UserIdentityProtobuf userIdentityProtobuf = (MRUserIdentity.UserIdentityProtobuf) abstractC17991i.mo23482v(MRUserIdentity.UserIdentityProtobuf.PARSER, c18021x);
                                this.identity_ = userIdentityProtobuf;
                                if (builder != null) {
                                    builder.mergeFrom(userIdentityProtobuf);
                                    this.identity_ = builder.buildPartial();
                                }
                                this.bitField0_ |= 1;
                            } else if (iMo23461F == 18) {
                                AbstractC17989h.h hVarMo23473m = abstractC17991i.mo23473m();
                                if ((c10 & 2) == 0) {
                                    this.oobKeys_ = new C17959P();
                                    c10 = 2;
                                }
                                this.oobKeys_.mo23336G(hVarMo23473m);
                            } else if (iMo23461F != 26) {
                                if (!parseUnknownField(abstractC17991i, aVar, c18021x, iMo23461F)) {
                                }
                            } else {
                                AbstractC17989h.h hVarMo23473m2 = abstractC17991i.mo23473m();
                                this.bitField0_ |= 2;
                                this.identifier_ = hVarMo23473m2;
                            }
                        }
                        z10 = true;
                    } catch (C17951L e10) {
                        e10.f57255a = this;
                        throw e10;
                    } catch (IOException e11) {
                        C17951L c17951l = new C17951L(e11);
                        c17951l.f57255a = this;
                        throw c17951l;
                    }
                } catch (Throwable th2) {
                    if ((c10 & 2) != 0) {
                        this.oobKeys_ = this.oobKeys_.mo23338o();
                    }
                    this.unknownFields = aVar.build();
                    makeExtensionsImmutable();
                    throw th2;
                }
            }
            if ((c10 & 2) != 0) {
                this.oobKeys_ = this.oobKeys_.mo23338o();
            }
            this.unknownFields = aVar.build();
            makeExtensionsImmutable();
        }

        public static GroupSessionJoinRequestProtobuf parseFrom(InputStream inputStream, C18021x c18021x) throws IOException {
            return (GroupSessionJoinRequestProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream, c18021x);
        }

        public static GroupSessionJoinRequestProtobuf parseFrom(AbstractC17991i abstractC17991i) throws IOException {
            return (GroupSessionJoinRequestProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i);
        }

        public static GroupSessionJoinRequestProtobuf parseFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws IOException {
            return (GroupSessionJoinRequestProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i, c18021x);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface GroupSessionJoinRequestProtobufOrBuilder extends InterfaceC17994j0 {
        /* synthetic */ List findInitializationErrors();

        @Override // com.google.protobuf.InterfaceC17994j0
        /* synthetic */ Map getAllFields();

        @Override // com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ InterfaceC17982d0 getDefaultInstanceForType();

        @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ InterfaceC17988g0 getDefaultInstanceForType();

        @Override // com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ C18007q.b getDescriptorForType();

        @Override // com.google.protobuf.InterfaceC17994j0
        /* synthetic */ Object getField(C18007q.g gVar);

        String getIdentifier();

        AbstractC17989h getIdentifierBytes();

        MRUserIdentity.UserIdentityProtobuf getIdentity();

        MRUserIdentity.UserIdentityProtobufOrBuilder getIdentityOrBuilder();

        /* synthetic */ String getInitializationErrorString();

        /* synthetic */ C18007q.g getOneofFieldDescriptor(C18007q.k kVar);

        String getOobKeys(int i10);

        AbstractC17989h getOobKeysBytes(int i10);

        int getOobKeysCount();

        List<String> getOobKeysList();

        /* synthetic */ Object getRepeatedField(C18007q.g gVar, int i10);

        /* synthetic */ int getRepeatedFieldCount(C18007q.g gVar);

        @Override // com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ C17954M0 getUnknownFields();

        @Override // com.google.protobuf.InterfaceC17994j0
        /* synthetic */ boolean hasField(C18007q.g gVar);

        boolean hasIdentifier();

        boolean hasIdentity();

        /* synthetic */ boolean hasOneof(C18007q.k kVar);

        @Override // com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ boolean isInitialized();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class GroupSessionJoinResponseMessageProtobuf extends AbstractC17945I implements GroupSessionJoinResponseMessageProtobufOrBuilder {
        public static final int APPROVED_FIELD_NUMBER = 2;
        private static final GroupSessionJoinResponseMessageProtobuf DEFAULT_INSTANCE = new GroupSessionJoinResponseMessageProtobuf();

        @Deprecated
        public static final InterfaceC18012s0<GroupSessionJoinResponseMessageProtobuf> PARSER = new AbstractC17979c<GroupSessionJoinResponseMessageProtobuf>() { // from class: com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionJoinResponseMessageProtobuf.1
            @Override // com.google.protobuf.InterfaceC18012s0
            public GroupSessionJoinResponseMessageProtobuf parsePartialFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws C17951L {
                return new GroupSessionJoinResponseMessageProtobuf(abstractC17991i, c18021x, 0);
            }
        };
        public static final int PARTICIPANTIDENTIFIER_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private boolean approved_;
        private int bitField0_;
        private byte memoizedIsInitialized;
        private volatile Object participantIdentifier_;

        /* JADX INFO: compiled from: MusicApp */
        public static final class Builder extends AbstractC17945I.b<Builder> implements GroupSessionJoinResponseMessageProtobufOrBuilder {
            private boolean approved_;
            private int bitField0_;
            private Object participantIdentifier_;

            public /* synthetic */ Builder(int i10) {
                this();
            }

            public static final C18007q.b getDescriptor() {
                return MRGroupSessions.f53133xbf73c98d;
            }

            private void maybeForceBuilderInitialization() {
                boolean unused = AbstractC17945I.alwaysUseFieldBuilders;
            }

            public Builder clearApproved() {
                this.bitField0_ &= -3;
                this.approved_ = false;
                onChanged();
                return this;
            }

            public Builder clearParticipantIdentifier() {
                this.bitField0_ &= -2;
                this.participantIdentifier_ = GroupSessionJoinResponseMessageProtobuf.getDefaultInstance().getParticipantIdentifier();
                onChanged();
                return this;
            }

            @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionJoinResponseMessageProtobufOrBuilder
            public boolean getApproved() {
                return this.approved_;
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public C18007q.b getDescriptorForType() {
                return MRGroupSessions.f53133xbf73c98d;
            }

            @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionJoinResponseMessageProtobufOrBuilder
            public String getParticipantIdentifier() {
                Object obj = this.participantIdentifier_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
                abstractC17989h.getClass();
                String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
                if (abstractC17989h.mo23444r()) {
                    this.participantIdentifier_ = strM23438B;
                }
                return strM23438B;
            }

            @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionJoinResponseMessageProtobufOrBuilder
            public AbstractC17989h getParticipantIdentifierBytes() {
                Object obj = this.participantIdentifier_;
                if (!(obj instanceof String)) {
                    return (AbstractC17989h) obj;
                }
                AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
                this.participantIdentifier_ = hVarM23436g;
                return hVarM23436g;
            }

            @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionJoinResponseMessageProtobufOrBuilder
            public boolean hasApproved() {
                return (this.bitField0_ & 2) != 0;
            }

            @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionJoinResponseMessageProtobufOrBuilder
            public boolean hasParticipantIdentifier() {
                return (this.bitField0_ & 1) != 0;
            }

            @Override // com.google.protobuf.AbstractC17945I.b
            public AbstractC17945I.f internalGetFieldAccessorTable() {
                AbstractC17945I.f fVar = MRGroupSessions.f53134x24bb130b;
                fVar.m23256c(GroupSessionJoinResponseMessageProtobuf.class, Builder.class);
                return fVar;
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final boolean isInitialized() {
                return hasParticipantIdentifier() && hasApproved();
            }

            public Builder setApproved(boolean z10) {
                this.bitField0_ |= 2;
                this.approved_ = z10;
                onChanged();
                return this;
            }

            public Builder setParticipantIdentifier(String str) {
                str.getClass();
                this.bitField0_ |= 1;
                this.participantIdentifier_ = str;
                onChanged();
                return this;
            }

            public Builder setParticipantIdentifierBytes(AbstractC17989h abstractC17989h) {
                abstractC17989h.getClass();
                this.bitField0_ |= 1;
                this.participantIdentifier_ = abstractC17989h;
                onChanged();
                return this;
            }

            public /* synthetic */ Builder(AbstractC17945I.c cVar, int i10) {
                this(cVar);
            }

            private Builder() {
                this.participantIdentifier_ = "";
                maybeForceBuilderInitialization();
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
            public Builder addRepeatedField(C18007q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
            public GroupSessionJoinResponseMessageProtobuf build() {
                GroupSessionJoinResponseMessageProtobuf groupSessionJoinResponseMessageProtobufBuildPartial = buildPartial();
                if (groupSessionJoinResponseMessageProtobufBuildPartial.isInitialized()) {
                    return groupSessionJoinResponseMessageProtobufBuildPartial;
                }
                throw AbstractC17975a.a.newUninitializedMessageException((InterfaceC17982d0) groupSessionJoinResponseMessageProtobufBuildPartial);
            }

            @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
            public GroupSessionJoinResponseMessageProtobuf buildPartial() {
                GroupSessionJoinResponseMessageProtobuf groupSessionJoinResponseMessageProtobuf = new GroupSessionJoinResponseMessageProtobuf(this);
                int i10 = this.bitField0_;
                int i11 = (i10 & 1) != 0 ? 1 : 0;
                groupSessionJoinResponseMessageProtobuf.participantIdentifier_ = this.participantIdentifier_;
                if ((i10 & 2) != 0) {
                    groupSessionJoinResponseMessageProtobuf.approved_ = this.approved_;
                    i11 |= 2;
                }
                groupSessionJoinResponseMessageProtobuf.bitField0_ = i11;
                onBuilt();
                return groupSessionJoinResponseMessageProtobuf;
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
            public Builder clearField(C18007q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public GroupSessionJoinResponseMessageProtobuf getDefaultInstanceForType() {
                return GroupSessionJoinResponseMessageProtobuf.getDefaultInstance();
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
            public Builder setField(C18007q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            @Override // com.google.protobuf.AbstractC17945I.b
            /* JADX INFO: renamed from: setRepeatedField */
            public Builder mo32336setRepeatedField(C18007q.g gVar, int i10, Object obj) {
                return (Builder) super.mo32336setRepeatedField(gVar, i10, obj);
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
            public final Builder setUnknownFields(C17954M0 c17954m0) {
                return (Builder) super.setUnknownFields(c17954m0);
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a
            /* JADX INFO: renamed from: clearOneof */
            public Builder mo32333clearOneof(C18007q.k kVar) {
                return (Builder) super.mo32333clearOneof(kVar);
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a
            /* JADX INFO: renamed from: mergeUnknownFields */
            public final Builder mo32335mergeUnknownFields(C17954M0 c17954m0) {
                return (Builder) super.mo32335mergeUnknownFields(c17954m0);
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a
            /* JADX INFO: renamed from: clear */
            public Builder mo32332clear() {
                super.mo32332clear();
                this.participantIdentifier_ = "";
                int i10 = this.bitField0_;
                this.approved_ = false;
                this.bitField0_ = i10 & (-4);
                return this;
            }

            private Builder(AbstractC17945I.c cVar) {
                super(cVar);
                this.participantIdentifier_ = "";
                maybeForceBuilderInitialization();
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a, com.google.protobuf.AbstractC17977b.a
            /* JADX INFO: renamed from: clone */
            public Builder mo32334clone() {
                return (Builder) super.mo32334clone();
            }

            @Override // com.google.protobuf.AbstractC17975a.a, com.google.protobuf.InterfaceC17982d0.a
            public Builder mergeFrom(InterfaceC17982d0 interfaceC17982d0) {
                if (interfaceC17982d0 instanceof GroupSessionJoinResponseMessageProtobuf) {
                    return mergeFrom((GroupSessionJoinResponseMessageProtobuf) interfaceC17982d0);
                }
                super.mergeFrom(interfaceC17982d0);
                return this;
            }

            public Builder mergeFrom(GroupSessionJoinResponseMessageProtobuf groupSessionJoinResponseMessageProtobuf) {
                if (groupSessionJoinResponseMessageProtobuf == GroupSessionJoinResponseMessageProtobuf.getDefaultInstance()) {
                    return this;
                }
                if (groupSessionJoinResponseMessageProtobuf.hasParticipantIdentifier()) {
                    this.bitField0_ |= 1;
                    this.participantIdentifier_ = groupSessionJoinResponseMessageProtobuf.participantIdentifier_;
                    onChanged();
                }
                if (groupSessionJoinResponseMessageProtobuf.hasApproved()) {
                    setApproved(groupSessionJoinResponseMessageProtobuf.getApproved());
                }
                mo32335mergeUnknownFields(((AbstractC17945I) groupSessionJoinResponseMessageProtobuf).unknownFields);
                onChanged();
                return this;
            }

            /* JADX WARN: Code duplicated, block: B:16:0x001f  */
            @Override // com.google.protobuf.AbstractC17975a.a, com.google.protobuf.AbstractC17977b.a, com.google.protobuf.InterfaceC17988g0.a
            public Builder mergeFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws Throwable {
                GroupSessionJoinResponseMessageProtobuf groupSessionJoinResponseMessageProtobuf = null;
                try {
                    try {
                        GroupSessionJoinResponseMessageProtobuf partialFrom = GroupSessionJoinResponseMessageProtobuf.PARSER.parsePartialFrom(abstractC17991i, c18021x);
                        if (partialFrom != null) {
                            mergeFrom(partialFrom);
                        }
                        return this;
                    } catch (C17951L e10) {
                        GroupSessionJoinResponseMessageProtobuf groupSessionJoinResponseMessageProtobuf2 = (GroupSessionJoinResponseMessageProtobuf) e10.f57255a;
                        try {
                            throw e10.m23291i();
                        } catch (Throwable th2) {
                            th = th2;
                            groupSessionJoinResponseMessageProtobuf = groupSessionJoinResponseMessageProtobuf2;
                            if (groupSessionJoinResponseMessageProtobuf != null) {
                                mergeFrom(groupSessionJoinResponseMessageProtobuf);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    if (groupSessionJoinResponseMessageProtobuf != null) {
                        mergeFrom(groupSessionJoinResponseMessageProtobuf);
                    }
                    throw th;
                }
            }
        }

        public /* synthetic */ GroupSessionJoinResponseMessageProtobuf(Builder builder) {
            this((AbstractC17945I.b<?>) builder);
        }

        public static GroupSessionJoinResponseMessageProtobuf getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final C18007q.b getDescriptor() {
            return MRGroupSessions.f53133xbf73c98d;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static GroupSessionJoinResponseMessageProtobuf parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (GroupSessionJoinResponseMessageProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static GroupSessionJoinResponseMessageProtobuf parseFrom(ByteBuffer byteBuffer) throws C17951L {
            return PARSER.parseFrom(byteBuffer);
        }

        public static InterfaceC18012s0<GroupSessionJoinResponseMessageProtobuf> parser() {
            return PARSER;
        }

        @Override // com.google.protobuf.AbstractC17975a
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof GroupSessionJoinResponseMessageProtobuf)) {
                return super.equals(obj);
            }
            GroupSessionJoinResponseMessageProtobuf groupSessionJoinResponseMessageProtobuf = (GroupSessionJoinResponseMessageProtobuf) obj;
            if (hasParticipantIdentifier() != groupSessionJoinResponseMessageProtobuf.hasParticipantIdentifier()) {
                return false;
            }
            if ((!hasParticipantIdentifier() || getParticipantIdentifier().equals(groupSessionJoinResponseMessageProtobuf.getParticipantIdentifier())) && hasApproved() == groupSessionJoinResponseMessageProtobuf.hasApproved()) {
                return (!hasApproved() || getApproved() == groupSessionJoinResponseMessageProtobuf.getApproved()) && this.unknownFields.equals(groupSessionJoinResponseMessageProtobuf.unknownFields);
            }
            return false;
        }

        @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionJoinResponseMessageProtobufOrBuilder
        public boolean getApproved() {
            return this.approved_;
        }

        @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17988g0
        public InterfaceC18012s0<GroupSessionJoinResponseMessageProtobuf> getParserForType() {
            return PARSER;
        }

        @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionJoinResponseMessageProtobufOrBuilder
        public String getParticipantIdentifier() {
            Object obj = this.participantIdentifier_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.participantIdentifier_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionJoinResponseMessageProtobufOrBuilder
        public AbstractC17989h getParticipantIdentifierBytes() {
            Object obj = this.participantIdentifier_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.participantIdentifier_ = hVarM23436g;
            return hVarM23436g;
        }

        @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
        public int getSerializedSize() {
            int i10 = this.memoizedSize;
            if (i10 != -1) {
                return i10;
            }
            int iComputeStringSize = (this.bitField0_ & 1) != 0 ? AbstractC17945I.computeStringSize(1, this.participantIdentifier_) : 0;
            if ((this.bitField0_ & 2) != 0) {
                iComputeStringSize += AbstractC17995k.m23559b(2);
            }
            int serializedSize = this.unknownFields.getSerializedSize() + iComputeStringSize;
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final C17954M0 getUnknownFields() {
            return this.unknownFields;
        }

        @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionJoinResponseMessageProtobufOrBuilder
        public boolean hasApproved() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionJoinResponseMessageProtobufOrBuilder
        public boolean hasParticipantIdentifier() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.google.protobuf.AbstractC17975a
        public int hashCode() {
            int i10 = this.memoizedHashCode;
            if (i10 != 0) {
                return i10;
            }
            int iHashCode = getDescriptor().hashCode() + 779;
            if (hasParticipantIdentifier()) {
                iHashCode = C1894b.m3196a(iHashCode, 37, 1, 53) + getParticipantIdentifier().hashCode();
            }
            if (hasApproved()) {
                iHashCode = C1894b.m3196a(iHashCode, 37, 2, 53) + C17949K.m23277b(getApproved());
            }
            int iHashCode2 = this.unknownFields.hashCode() + (iHashCode * 29);
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.google.protobuf.AbstractC17945I
        public AbstractC17945I.f internalGetFieldAccessorTable() {
            AbstractC17945I.f fVar = MRGroupSessions.f53134x24bb130b;
            fVar.m23256c(GroupSessionJoinResponseMessageProtobuf.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            byte b10 = this.memoizedIsInitialized;
            if (b10 == 1) {
                return true;
            }
            if (b10 == 0) {
                return false;
            }
            if (!hasParticipantIdentifier()) {
                this.memoizedIsInitialized = (byte) 0;
                return false;
            }
            if (hasApproved()) {
                this.memoizedIsInitialized = (byte) 1;
                return true;
            }
            this.memoizedIsInitialized = (byte) 0;
            return false;
        }

        @Override // com.google.protobuf.AbstractC17945I
        public Object newInstance(AbstractC17945I.g gVar) {
            return new GroupSessionJoinResponseMessageProtobuf();
        }

        @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
        public void writeTo(AbstractC17995k abstractC17995k) throws IOException {
            if ((this.bitField0_ & 1) != 0) {
                AbstractC17945I.writeString(abstractC17995k, 1, this.participantIdentifier_);
            }
            if ((this.bitField0_ & 2) != 0) {
                abstractC17995k.mo23602x(2, this.approved_);
            }
            this.unknownFields.writeTo(abstractC17995k);
        }

        public /* synthetic */ GroupSessionJoinResponseMessageProtobuf(AbstractC17991i abstractC17991i, C18021x c18021x, int i10) {
            this(abstractC17991i, c18021x);
        }

        public static Builder newBuilder(GroupSessionJoinResponseMessageProtobuf groupSessionJoinResponseMessageProtobuf) {
            return DEFAULT_INSTANCE.toBuilder().mergeFrom(groupSessionJoinResponseMessageProtobuf);
        }

        public static GroupSessionJoinResponseMessageProtobuf parseFrom(ByteBuffer byteBuffer, C18021x c18021x) throws C17951L {
            return PARSER.parseFrom(byteBuffer, c18021x);
        }

        private GroupSessionJoinResponseMessageProtobuf(AbstractC17945I.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static GroupSessionJoinResponseMessageProtobuf parseDelimitedFrom(InputStream inputStream, C18021x c18021x) throws IOException {
            return (GroupSessionJoinResponseMessageProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream, c18021x);
        }

        public static GroupSessionJoinResponseMessageProtobuf parseFrom(AbstractC17989h abstractC17989h) throws C17951L {
            return PARSER.parseFrom(abstractC17989h);
        }

        @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public GroupSessionJoinResponseMessageProtobuf getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
        public Builder toBuilder() {
            int i10 = 0;
            return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
        }

        public static GroupSessionJoinResponseMessageProtobuf parseFrom(AbstractC17989h abstractC17989h, C18021x c18021x) throws C17951L {
            return PARSER.parseFrom(abstractC17989h, c18021x);
        }

        @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
        public Builder newBuilderForType() {
            return newBuilder();
        }

        private GroupSessionJoinResponseMessageProtobuf() {
            this.memoizedIsInitialized = (byte) -1;
            this.participantIdentifier_ = "";
        }

        public static GroupSessionJoinResponseMessageProtobuf parseFrom(byte[] bArr) throws C17951L {
            return PARSER.parseFrom(bArr);
        }

        @Override // com.google.protobuf.AbstractC17945I
        public Builder newBuilderForType(AbstractC17945I.c cVar) {
            return new Builder(cVar, 0);
        }

        public static GroupSessionJoinResponseMessageProtobuf parseFrom(byte[] bArr, C18021x c18021x) throws C17951L {
            return PARSER.parseFrom(bArr, c18021x);
        }

        public static GroupSessionJoinResponseMessageProtobuf parseFrom(InputStream inputStream) throws IOException {
            return (GroupSessionJoinResponseMessageProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream);
        }

        private GroupSessionJoinResponseMessageProtobuf(AbstractC17991i abstractC17991i, C18021x c18021x) throws C17951L {
            this();
            c18021x.getClass();
            C17954M0 c17954m0 = C17954M0.f57256b;
            C17954M0.a aVar = new C17954M0.a();
            boolean z10 = false;
            while (!z10) {
                try {
                    try {
                        int iMo23461F = abstractC17991i.mo23461F();
                        if (iMo23461F != 0) {
                            if (iMo23461F == 10) {
                                AbstractC17989h.h hVarMo23473m = abstractC17991i.mo23473m();
                                this.bitField0_ = 1 | this.bitField0_;
                                this.participantIdentifier_ = hVarMo23473m;
                            } else if (iMo23461F != 16) {
                                if (!parseUnknownField(abstractC17991i, aVar, c18021x, iMo23461F)) {
                                }
                            } else {
                                this.bitField0_ |= 2;
                                this.approved_ = abstractC17991i.mo23472l();
                            }
                        }
                        z10 = true;
                    } catch (C17951L e10) {
                        e10.f57255a = this;
                        throw e10;
                    } catch (IOException e11) {
                        C17951L c17951l = new C17951L(e11);
                        c17951l.f57255a = this;
                        throw c17951l;
                    }
                } catch (Throwable th2) {
                    this.unknownFields = aVar.build();
                    makeExtensionsImmutable();
                    throw th2;
                }
            }
            this.unknownFields = aVar.build();
            makeExtensionsImmutable();
        }

        public static GroupSessionJoinResponseMessageProtobuf parseFrom(InputStream inputStream, C18021x c18021x) throws IOException {
            return (GroupSessionJoinResponseMessageProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream, c18021x);
        }

        public static GroupSessionJoinResponseMessageProtobuf parseFrom(AbstractC17991i abstractC17991i) throws IOException {
            return (GroupSessionJoinResponseMessageProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i);
        }

        public static GroupSessionJoinResponseMessageProtobuf parseFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws IOException {
            return (GroupSessionJoinResponseMessageProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i, c18021x);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface GroupSessionJoinResponseMessageProtobufOrBuilder extends InterfaceC17994j0 {
        /* synthetic */ List findInitializationErrors();

        @Override // com.google.protobuf.InterfaceC17994j0
        /* synthetic */ Map getAllFields();

        boolean getApproved();

        @Override // com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ InterfaceC17982d0 getDefaultInstanceForType();

        @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ InterfaceC17988g0 getDefaultInstanceForType();

        @Override // com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ C18007q.b getDescriptorForType();

        @Override // com.google.protobuf.InterfaceC17994j0
        /* synthetic */ Object getField(C18007q.g gVar);

        /* synthetic */ String getInitializationErrorString();

        /* synthetic */ C18007q.g getOneofFieldDescriptor(C18007q.k kVar);

        String getParticipantIdentifier();

        AbstractC17989h getParticipantIdentifierBytes();

        /* synthetic */ Object getRepeatedField(C18007q.g gVar, int i10);

        /* synthetic */ int getRepeatedFieldCount(C18007q.g gVar);

        @Override // com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ C17954M0 getUnknownFields();

        boolean hasApproved();

        @Override // com.google.protobuf.InterfaceC17994j0
        /* synthetic */ boolean hasField(C18007q.g gVar);

        /* synthetic */ boolean hasOneof(C18007q.k kVar);

        boolean hasParticipantIdentifier();

        @Override // com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ boolean isInitialized();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class GroupSessionJoinResponseProtobuf extends AbstractC17945I implements GroupSessionJoinResponseProtobufOrBuilder {
        private static final GroupSessionJoinResponseProtobuf DEFAULT_INSTANCE = new GroupSessionJoinResponseProtobuf();

        @Deprecated
        public static final InterfaceC18012s0<GroupSessionJoinResponseProtobuf> PARSER = new AbstractC17979c<GroupSessionJoinResponseProtobuf>() { // from class: com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionJoinResponseProtobuf.1
            @Override // com.google.protobuf.InterfaceC18012s0
            public GroupSessionJoinResponseProtobuf parsePartialFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws C17951L {
                return new GroupSessionJoinResponseProtobuf(abstractC17991i, c18021x, 0);
            }
        };
        public static final int PUBLICSIGNINGKEYDATA_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private int bitField0_;
        private byte memoizedIsInitialized;
        private AbstractC17989h publicSigningKeyData_;

        /* JADX INFO: compiled from: MusicApp */
        public static final class Builder extends AbstractC17945I.b<Builder> implements GroupSessionJoinResponseProtobufOrBuilder {
            private int bitField0_;
            private AbstractC17989h publicSigningKeyData_;

            public /* synthetic */ Builder(int i10) {
                this();
            }

            public static final C18007q.b getDescriptor() {
                return MRGroupSessions.internal_static_GroupSessionJoinResponseProtobuf_descriptor;
            }

            private void maybeForceBuilderInitialization() {
                boolean unused = AbstractC17945I.alwaysUseFieldBuilders;
            }

            public Builder clearPublicSigningKeyData() {
                this.bitField0_ &= -2;
                this.publicSigningKeyData_ = GroupSessionJoinResponseProtobuf.getDefaultInstance().getPublicSigningKeyData();
                onChanged();
                return this;
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public C18007q.b getDescriptorForType() {
                return MRGroupSessions.internal_static_GroupSessionJoinResponseProtobuf_descriptor;
            }

            @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionJoinResponseProtobufOrBuilder
            public AbstractC17989h getPublicSigningKeyData() {
                return this.publicSigningKeyData_;
            }

            @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionJoinResponseProtobufOrBuilder
            public boolean hasPublicSigningKeyData() {
                return (this.bitField0_ & 1) != 0;
            }

            @Override // com.google.protobuf.AbstractC17945I.b
            public AbstractC17945I.f internalGetFieldAccessorTable() {
                AbstractC17945I.f fVar = MRGroupSessions.f53135xb004dd0;
                fVar.m23256c(GroupSessionJoinResponseProtobuf.class, Builder.class);
                return fVar;
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public Builder setPublicSigningKeyData(AbstractC17989h abstractC17989h) {
                abstractC17989h.getClass();
                this.bitField0_ |= 1;
                this.publicSigningKeyData_ = abstractC17989h;
                onChanged();
                return this;
            }

            public /* synthetic */ Builder(AbstractC17945I.c cVar, int i10) {
                this(cVar);
            }

            private Builder() {
                this.publicSigningKeyData_ = AbstractC17989h.f57332b;
                maybeForceBuilderInitialization();
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
            public Builder addRepeatedField(C18007q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
            public GroupSessionJoinResponseProtobuf build() {
                GroupSessionJoinResponseProtobuf groupSessionJoinResponseProtobufBuildPartial = buildPartial();
                if (groupSessionJoinResponseProtobufBuildPartial.isInitialized()) {
                    return groupSessionJoinResponseProtobufBuildPartial;
                }
                throw AbstractC17975a.a.newUninitializedMessageException((InterfaceC17982d0) groupSessionJoinResponseProtobufBuildPartial);
            }

            @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
            public GroupSessionJoinResponseProtobuf buildPartial() {
                GroupSessionJoinResponseProtobuf groupSessionJoinResponseProtobuf = new GroupSessionJoinResponseProtobuf(this);
                int i10 = (this.bitField0_ & 1) == 0 ? 0 : 1;
                groupSessionJoinResponseProtobuf.publicSigningKeyData_ = this.publicSigningKeyData_;
                groupSessionJoinResponseProtobuf.bitField0_ = i10;
                onBuilt();
                return groupSessionJoinResponseProtobuf;
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
            public Builder clearField(C18007q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public GroupSessionJoinResponseProtobuf getDefaultInstanceForType() {
                return GroupSessionJoinResponseProtobuf.getDefaultInstance();
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
            public Builder setField(C18007q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            @Override // com.google.protobuf.AbstractC17945I.b
            /* JADX INFO: renamed from: setRepeatedField */
            public Builder mo32336setRepeatedField(C18007q.g gVar, int i10, Object obj) {
                return (Builder) super.mo32336setRepeatedField(gVar, i10, obj);
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
            public final Builder setUnknownFields(C17954M0 c17954m0) {
                return (Builder) super.setUnknownFields(c17954m0);
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a
            /* JADX INFO: renamed from: clearOneof */
            public Builder mo32333clearOneof(C18007q.k kVar) {
                return (Builder) super.mo32333clearOneof(kVar);
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a
            /* JADX INFO: renamed from: mergeUnknownFields */
            public final Builder mo32335mergeUnknownFields(C17954M0 c17954m0) {
                return (Builder) super.mo32335mergeUnknownFields(c17954m0);
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a
            /* JADX INFO: renamed from: clear */
            public Builder mo32332clear() {
                super.mo32332clear();
                this.publicSigningKeyData_ = AbstractC17989h.f57332b;
                this.bitField0_ &= -2;
                return this;
            }

            private Builder(AbstractC17945I.c cVar) {
                super(cVar);
                this.publicSigningKeyData_ = AbstractC17989h.f57332b;
                maybeForceBuilderInitialization();
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a, com.google.protobuf.AbstractC17977b.a
            /* JADX INFO: renamed from: clone */
            public Builder mo32334clone() {
                return (Builder) super.mo32334clone();
            }

            @Override // com.google.protobuf.AbstractC17975a.a, com.google.protobuf.InterfaceC17982d0.a
            public Builder mergeFrom(InterfaceC17982d0 interfaceC17982d0) {
                if (interfaceC17982d0 instanceof GroupSessionJoinResponseProtobuf) {
                    return mergeFrom((GroupSessionJoinResponseProtobuf) interfaceC17982d0);
                }
                super.mergeFrom(interfaceC17982d0);
                return this;
            }

            public Builder mergeFrom(GroupSessionJoinResponseProtobuf groupSessionJoinResponseProtobuf) {
                if (groupSessionJoinResponseProtobuf == GroupSessionJoinResponseProtobuf.getDefaultInstance()) {
                    return this;
                }
                if (groupSessionJoinResponseProtobuf.hasPublicSigningKeyData()) {
                    setPublicSigningKeyData(groupSessionJoinResponseProtobuf.getPublicSigningKeyData());
                }
                mo32335mergeUnknownFields(((AbstractC17945I) groupSessionJoinResponseProtobuf).unknownFields);
                onChanged();
                return this;
            }

            /* JADX WARN: Code duplicated, block: B:16:0x001f  */
            @Override // com.google.protobuf.AbstractC17975a.a, com.google.protobuf.AbstractC17977b.a, com.google.protobuf.InterfaceC17988g0.a
            public Builder mergeFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws Throwable {
                GroupSessionJoinResponseProtobuf groupSessionJoinResponseProtobuf = null;
                try {
                    try {
                        GroupSessionJoinResponseProtobuf partialFrom = GroupSessionJoinResponseProtobuf.PARSER.parsePartialFrom(abstractC17991i, c18021x);
                        if (partialFrom != null) {
                            mergeFrom(partialFrom);
                        }
                        return this;
                    } catch (C17951L e10) {
                        GroupSessionJoinResponseProtobuf groupSessionJoinResponseProtobuf2 = (GroupSessionJoinResponseProtobuf) e10.f57255a;
                        try {
                            throw e10.m23291i();
                        } catch (Throwable th2) {
                            th = th2;
                            groupSessionJoinResponseProtobuf = groupSessionJoinResponseProtobuf2;
                            if (groupSessionJoinResponseProtobuf != null) {
                                mergeFrom(groupSessionJoinResponseProtobuf);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    if (groupSessionJoinResponseProtobuf != null) {
                        mergeFrom(groupSessionJoinResponseProtobuf);
                    }
                    throw th;
                }
            }
        }

        public /* synthetic */ GroupSessionJoinResponseProtobuf(Builder builder) {
            this((AbstractC17945I.b<?>) builder);
        }

        public static GroupSessionJoinResponseProtobuf getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final C18007q.b getDescriptor() {
            return MRGroupSessions.internal_static_GroupSessionJoinResponseProtobuf_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static GroupSessionJoinResponseProtobuf parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (GroupSessionJoinResponseProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static GroupSessionJoinResponseProtobuf parseFrom(ByteBuffer byteBuffer) throws C17951L {
            return PARSER.parseFrom(byteBuffer);
        }

        public static InterfaceC18012s0<GroupSessionJoinResponseProtobuf> parser() {
            return PARSER;
        }

        @Override // com.google.protobuf.AbstractC17975a
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof GroupSessionJoinResponseProtobuf)) {
                return super.equals(obj);
            }
            GroupSessionJoinResponseProtobuf groupSessionJoinResponseProtobuf = (GroupSessionJoinResponseProtobuf) obj;
            if (hasPublicSigningKeyData() != groupSessionJoinResponseProtobuf.hasPublicSigningKeyData()) {
                return false;
            }
            return (!hasPublicSigningKeyData() || getPublicSigningKeyData().equals(groupSessionJoinResponseProtobuf.getPublicSigningKeyData())) && this.unknownFields.equals(groupSessionJoinResponseProtobuf.unknownFields);
        }

        @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17988g0
        public InterfaceC18012s0<GroupSessionJoinResponseProtobuf> getParserForType() {
            return PARSER;
        }

        @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionJoinResponseProtobufOrBuilder
        public AbstractC17989h getPublicSigningKeyData() {
            return this.publicSigningKeyData_;
        }

        @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
        public int getSerializedSize() {
            int i10 = this.memoizedSize;
            if (i10 != -1) {
                return i10;
            }
            int serializedSize = this.unknownFields.getSerializedSize() + ((this.bitField0_ & 1) != 0 ? AbstractC17995k.m23560c(1, this.publicSigningKeyData_) : 0);
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final C17954M0 getUnknownFields() {
            return this.unknownFields;
        }

        @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionJoinResponseProtobufOrBuilder
        public boolean hasPublicSigningKeyData() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.google.protobuf.AbstractC17975a
        public int hashCode() {
            int i10 = this.memoizedHashCode;
            if (i10 != 0) {
                return i10;
            }
            int iHashCode = getDescriptor().hashCode() + 779;
            if (hasPublicSigningKeyData()) {
                iHashCode = C1894b.m3196a(iHashCode, 37, 1, 53) + getPublicSigningKeyData().hashCode();
            }
            int iHashCode2 = this.unknownFields.hashCode() + (iHashCode * 29);
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.google.protobuf.AbstractC17945I
        public AbstractC17945I.f internalGetFieldAccessorTable() {
            AbstractC17945I.f fVar = MRGroupSessions.f53135xb004dd0;
            fVar.m23256c(GroupSessionJoinResponseProtobuf.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            byte b10 = this.memoizedIsInitialized;
            if (b10 == 1) {
                return true;
            }
            if (b10 == 0) {
                return false;
            }
            this.memoizedIsInitialized = (byte) 1;
            return true;
        }

        @Override // com.google.protobuf.AbstractC17945I
        public Object newInstance(AbstractC17945I.g gVar) {
            return new GroupSessionJoinResponseProtobuf();
        }

        @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
        public void writeTo(AbstractC17995k abstractC17995k) throws IOException {
            if ((this.bitField0_ & 1) != 0) {
                abstractC17995k.mo23604z(1, this.publicSigningKeyData_);
            }
            this.unknownFields.writeTo(abstractC17995k);
        }

        public /* synthetic */ GroupSessionJoinResponseProtobuf(AbstractC17991i abstractC17991i, C18021x c18021x, int i10) {
            this(abstractC17991i, c18021x);
        }

        public static Builder newBuilder(GroupSessionJoinResponseProtobuf groupSessionJoinResponseProtobuf) {
            return DEFAULT_INSTANCE.toBuilder().mergeFrom(groupSessionJoinResponseProtobuf);
        }

        public static GroupSessionJoinResponseProtobuf parseFrom(ByteBuffer byteBuffer, C18021x c18021x) throws C17951L {
            return PARSER.parseFrom(byteBuffer, c18021x);
        }

        private GroupSessionJoinResponseProtobuf(AbstractC17945I.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static GroupSessionJoinResponseProtobuf parseDelimitedFrom(InputStream inputStream, C18021x c18021x) throws IOException {
            return (GroupSessionJoinResponseProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream, c18021x);
        }

        public static GroupSessionJoinResponseProtobuf parseFrom(AbstractC17989h abstractC17989h) throws C17951L {
            return PARSER.parseFrom(abstractC17989h);
        }

        @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public GroupSessionJoinResponseProtobuf getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
        public Builder toBuilder() {
            int i10 = 0;
            return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
        }

        public static GroupSessionJoinResponseProtobuf parseFrom(AbstractC17989h abstractC17989h, C18021x c18021x) throws C17951L {
            return PARSER.parseFrom(abstractC17989h, c18021x);
        }

        @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
        public Builder newBuilderForType() {
            return newBuilder();
        }

        private GroupSessionJoinResponseProtobuf() {
            this.memoizedIsInitialized = (byte) -1;
            this.publicSigningKeyData_ = AbstractC17989h.f57332b;
        }

        public static GroupSessionJoinResponseProtobuf parseFrom(byte[] bArr) throws C17951L {
            return PARSER.parseFrom(bArr);
        }

        @Override // com.google.protobuf.AbstractC17945I
        public Builder newBuilderForType(AbstractC17945I.c cVar) {
            return new Builder(cVar, 0);
        }

        public static GroupSessionJoinResponseProtobuf parseFrom(byte[] bArr, C18021x c18021x) throws C17951L {
            return PARSER.parseFrom(bArr, c18021x);
        }

        public static GroupSessionJoinResponseProtobuf parseFrom(InputStream inputStream) throws IOException {
            return (GroupSessionJoinResponseProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream);
        }

        private GroupSessionJoinResponseProtobuf(AbstractC17991i abstractC17991i, C18021x c18021x) throws C17951L {
            this();
            c18021x.getClass();
            C17954M0 c17954m0 = C17954M0.f57256b;
            C17954M0.a aVar = new C17954M0.a();
            boolean z10 = false;
            while (!z10) {
                try {
                    try {
                        try {
                            int iMo23461F = abstractC17991i.mo23461F();
                            if (iMo23461F != 0) {
                                if (iMo23461F != 10) {
                                    if (!parseUnknownField(abstractC17991i, aVar, c18021x, iMo23461F)) {
                                    }
                                } else {
                                    this.bitField0_ |= 1;
                                    this.publicSigningKeyData_ = abstractC17991i.mo23473m();
                                }
                            }
                            z10 = true;
                        } catch (IOException e10) {
                            C17951L c17951l = new C17951L(e10);
                            c17951l.f57255a = this;
                            throw c17951l;
                        }
                    } catch (C17951L e11) {
                        e11.f57255a = this;
                        throw e11;
                    }
                } catch (Throwable th2) {
                    this.unknownFields = aVar.build();
                    makeExtensionsImmutable();
                    throw th2;
                }
            }
            this.unknownFields = aVar.build();
            makeExtensionsImmutable();
        }

        public static GroupSessionJoinResponseProtobuf parseFrom(InputStream inputStream, C18021x c18021x) throws IOException {
            return (GroupSessionJoinResponseProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream, c18021x);
        }

        public static GroupSessionJoinResponseProtobuf parseFrom(AbstractC17991i abstractC17991i) throws IOException {
            return (GroupSessionJoinResponseProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i);
        }

        public static GroupSessionJoinResponseProtobuf parseFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws IOException {
            return (GroupSessionJoinResponseProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i, c18021x);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface GroupSessionJoinResponseProtobufOrBuilder extends InterfaceC17994j0 {
        /* synthetic */ List findInitializationErrors();

        @Override // com.google.protobuf.InterfaceC17994j0
        /* synthetic */ Map getAllFields();

        @Override // com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ InterfaceC17982d0 getDefaultInstanceForType();

        @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ InterfaceC17988g0 getDefaultInstanceForType();

        @Override // com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ C18007q.b getDescriptorForType();

        @Override // com.google.protobuf.InterfaceC17994j0
        /* synthetic */ Object getField(C18007q.g gVar);

        /* synthetic */ String getInitializationErrorString();

        /* synthetic */ C18007q.g getOneofFieldDescriptor(C18007q.k kVar);

        AbstractC17989h getPublicSigningKeyData();

        /* synthetic */ Object getRepeatedField(C18007q.g gVar, int i10);

        /* synthetic */ int getRepeatedFieldCount(C18007q.g gVar);

        @Override // com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ C17954M0 getUnknownFields();

        @Override // com.google.protobuf.InterfaceC17994j0
        /* synthetic */ boolean hasField(C18007q.g gVar);

        /* synthetic */ boolean hasOneof(C18007q.k kVar);

        boolean hasPublicSigningKeyData();

        @Override // com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ boolean isInitialized();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class GroupSessionLeaderDiscoveryMessageProtobuf extends AbstractC17945I implements GroupSessionLeaderDiscoveryMessageProtobufOrBuilder {
        private static final GroupSessionLeaderDiscoveryMessageProtobuf DEFAULT_INSTANCE = new GroupSessionLeaderDiscoveryMessageProtobuf();

        @Deprecated
        public static final InterfaceC18012s0<GroupSessionLeaderDiscoveryMessageProtobuf> PARSER = new AbstractC17979c<GroupSessionLeaderDiscoveryMessageProtobuf>() { // from class: com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionLeaderDiscoveryMessageProtobuf.1
            @Override // com.google.protobuf.InterfaceC18012s0
            public GroupSessionLeaderDiscoveryMessageProtobuf parsePartialFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws C17951L {
                return new GroupSessionLeaderDiscoveryMessageProtobuf(abstractC17991i, c18021x, 0);
            }
        };
        public static final int SIGNATURE_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private int bitField0_;
        private byte memoizedIsInitialized;
        private AbstractC17989h signature_;

        /* JADX INFO: compiled from: MusicApp */
        public static final class Builder extends AbstractC17945I.b<Builder> implements GroupSessionLeaderDiscoveryMessageProtobufOrBuilder {
            private int bitField0_;
            private AbstractC17989h signature_;

            public /* synthetic */ Builder(int i10) {
                this();
            }

            public static final C18007q.b getDescriptor() {
                return MRGroupSessions.f53136xa3587edd;
            }

            private void maybeForceBuilderInitialization() {
                boolean unused = AbstractC17945I.alwaysUseFieldBuilders;
            }

            public Builder clearSignature() {
                this.bitField0_ &= -2;
                this.signature_ = GroupSessionLeaderDiscoveryMessageProtobuf.getDefaultInstance().getSignature();
                onChanged();
                return this;
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public C18007q.b getDescriptorForType() {
                return MRGroupSessions.f53136xa3587edd;
            }

            @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionLeaderDiscoveryMessageProtobufOrBuilder
            public AbstractC17989h getSignature() {
                return this.signature_;
            }

            @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionLeaderDiscoveryMessageProtobufOrBuilder
            public boolean hasSignature() {
                return (this.bitField0_ & 1) != 0;
            }

            @Override // com.google.protobuf.AbstractC17945I.b
            public AbstractC17945I.f internalGetFieldAccessorTable() {
                AbstractC17945I.f fVar = MRGroupSessions.f53137x9c7d785b;
                fVar.m23256c(GroupSessionLeaderDiscoveryMessageProtobuf.class, Builder.class);
                return fVar;
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public Builder setSignature(AbstractC17989h abstractC17989h) {
                abstractC17989h.getClass();
                this.bitField0_ |= 1;
                this.signature_ = abstractC17989h;
                onChanged();
                return this;
            }

            public /* synthetic */ Builder(AbstractC17945I.c cVar, int i10) {
                this(cVar);
            }

            private Builder() {
                this.signature_ = AbstractC17989h.f57332b;
                maybeForceBuilderInitialization();
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
            public Builder addRepeatedField(C18007q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
            public GroupSessionLeaderDiscoveryMessageProtobuf build() {
                GroupSessionLeaderDiscoveryMessageProtobuf groupSessionLeaderDiscoveryMessageProtobufBuildPartial = buildPartial();
                if (groupSessionLeaderDiscoveryMessageProtobufBuildPartial.isInitialized()) {
                    return groupSessionLeaderDiscoveryMessageProtobufBuildPartial;
                }
                throw AbstractC17975a.a.newUninitializedMessageException((InterfaceC17982d0) groupSessionLeaderDiscoveryMessageProtobufBuildPartial);
            }

            @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
            public GroupSessionLeaderDiscoveryMessageProtobuf buildPartial() {
                GroupSessionLeaderDiscoveryMessageProtobuf groupSessionLeaderDiscoveryMessageProtobuf = new GroupSessionLeaderDiscoveryMessageProtobuf(this);
                int i10 = (this.bitField0_ & 1) == 0 ? 0 : 1;
                groupSessionLeaderDiscoveryMessageProtobuf.signature_ = this.signature_;
                groupSessionLeaderDiscoveryMessageProtobuf.bitField0_ = i10;
                onBuilt();
                return groupSessionLeaderDiscoveryMessageProtobuf;
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
            public Builder clearField(C18007q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public GroupSessionLeaderDiscoveryMessageProtobuf getDefaultInstanceForType() {
                return GroupSessionLeaderDiscoveryMessageProtobuf.getDefaultInstance();
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
            public Builder setField(C18007q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            @Override // com.google.protobuf.AbstractC17945I.b
            /* JADX INFO: renamed from: setRepeatedField */
            public Builder mo32336setRepeatedField(C18007q.g gVar, int i10, Object obj) {
                return (Builder) super.mo32336setRepeatedField(gVar, i10, obj);
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
            public final Builder setUnknownFields(C17954M0 c17954m0) {
                return (Builder) super.setUnknownFields(c17954m0);
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a
            /* JADX INFO: renamed from: clearOneof */
            public Builder mo32333clearOneof(C18007q.k kVar) {
                return (Builder) super.mo32333clearOneof(kVar);
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a
            /* JADX INFO: renamed from: mergeUnknownFields */
            public final Builder mo32335mergeUnknownFields(C17954M0 c17954m0) {
                return (Builder) super.mo32335mergeUnknownFields(c17954m0);
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a
            /* JADX INFO: renamed from: clear */
            public Builder mo32332clear() {
                super.mo32332clear();
                this.signature_ = AbstractC17989h.f57332b;
                this.bitField0_ &= -2;
                return this;
            }

            private Builder(AbstractC17945I.c cVar) {
                super(cVar);
                this.signature_ = AbstractC17989h.f57332b;
                maybeForceBuilderInitialization();
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a, com.google.protobuf.AbstractC17977b.a
            /* JADX INFO: renamed from: clone */
            public Builder mo32334clone() {
                return (Builder) super.mo32334clone();
            }

            @Override // com.google.protobuf.AbstractC17975a.a, com.google.protobuf.InterfaceC17982d0.a
            public Builder mergeFrom(InterfaceC17982d0 interfaceC17982d0) {
                if (interfaceC17982d0 instanceof GroupSessionLeaderDiscoveryMessageProtobuf) {
                    return mergeFrom((GroupSessionLeaderDiscoveryMessageProtobuf) interfaceC17982d0);
                }
                super.mergeFrom(interfaceC17982d0);
                return this;
            }

            public Builder mergeFrom(GroupSessionLeaderDiscoveryMessageProtobuf groupSessionLeaderDiscoveryMessageProtobuf) {
                if (groupSessionLeaderDiscoveryMessageProtobuf == GroupSessionLeaderDiscoveryMessageProtobuf.getDefaultInstance()) {
                    return this;
                }
                if (groupSessionLeaderDiscoveryMessageProtobuf.hasSignature()) {
                    setSignature(groupSessionLeaderDiscoveryMessageProtobuf.getSignature());
                }
                mo32335mergeUnknownFields(((AbstractC17945I) groupSessionLeaderDiscoveryMessageProtobuf).unknownFields);
                onChanged();
                return this;
            }

            /* JADX WARN: Code duplicated, block: B:16:0x001f  */
            @Override // com.google.protobuf.AbstractC17975a.a, com.google.protobuf.AbstractC17977b.a, com.google.protobuf.InterfaceC17988g0.a
            public Builder mergeFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws Throwable {
                GroupSessionLeaderDiscoveryMessageProtobuf groupSessionLeaderDiscoveryMessageProtobuf = null;
                try {
                    try {
                        GroupSessionLeaderDiscoveryMessageProtobuf partialFrom = GroupSessionLeaderDiscoveryMessageProtobuf.PARSER.parsePartialFrom(abstractC17991i, c18021x);
                        if (partialFrom != null) {
                            mergeFrom(partialFrom);
                        }
                        return this;
                    } catch (C17951L e10) {
                        GroupSessionLeaderDiscoveryMessageProtobuf groupSessionLeaderDiscoveryMessageProtobuf2 = (GroupSessionLeaderDiscoveryMessageProtobuf) e10.f57255a;
                        try {
                            throw e10.m23291i();
                        } catch (Throwable th2) {
                            th = th2;
                            groupSessionLeaderDiscoveryMessageProtobuf = groupSessionLeaderDiscoveryMessageProtobuf2;
                            if (groupSessionLeaderDiscoveryMessageProtobuf != null) {
                                mergeFrom(groupSessionLeaderDiscoveryMessageProtobuf);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    if (groupSessionLeaderDiscoveryMessageProtobuf != null) {
                        mergeFrom(groupSessionLeaderDiscoveryMessageProtobuf);
                    }
                    throw th;
                }
            }
        }

        public /* synthetic */ GroupSessionLeaderDiscoveryMessageProtobuf(Builder builder) {
            this((AbstractC17945I.b<?>) builder);
        }

        public static GroupSessionLeaderDiscoveryMessageProtobuf getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final C18007q.b getDescriptor() {
            return MRGroupSessions.f53136xa3587edd;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static GroupSessionLeaderDiscoveryMessageProtobuf parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (GroupSessionLeaderDiscoveryMessageProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static GroupSessionLeaderDiscoveryMessageProtobuf parseFrom(ByteBuffer byteBuffer) throws C17951L {
            return PARSER.parseFrom(byteBuffer);
        }

        public static InterfaceC18012s0<GroupSessionLeaderDiscoveryMessageProtobuf> parser() {
            return PARSER;
        }

        @Override // com.google.protobuf.AbstractC17975a
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof GroupSessionLeaderDiscoveryMessageProtobuf)) {
                return super.equals(obj);
            }
            GroupSessionLeaderDiscoveryMessageProtobuf groupSessionLeaderDiscoveryMessageProtobuf = (GroupSessionLeaderDiscoveryMessageProtobuf) obj;
            if (hasSignature() != groupSessionLeaderDiscoveryMessageProtobuf.hasSignature()) {
                return false;
            }
            return (!hasSignature() || getSignature().equals(groupSessionLeaderDiscoveryMessageProtobuf.getSignature())) && this.unknownFields.equals(groupSessionLeaderDiscoveryMessageProtobuf.unknownFields);
        }

        @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17988g0
        public InterfaceC18012s0<GroupSessionLeaderDiscoveryMessageProtobuf> getParserForType() {
            return PARSER;
        }

        @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
        public int getSerializedSize() {
            int i10 = this.memoizedSize;
            if (i10 != -1) {
                return i10;
            }
            int serializedSize = this.unknownFields.getSerializedSize() + ((this.bitField0_ & 1) != 0 ? AbstractC17995k.m23560c(1, this.signature_) : 0);
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionLeaderDiscoveryMessageProtobufOrBuilder
        public AbstractC17989h getSignature() {
            return this.signature_;
        }

        @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final C17954M0 getUnknownFields() {
            return this.unknownFields;
        }

        @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionLeaderDiscoveryMessageProtobufOrBuilder
        public boolean hasSignature() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.google.protobuf.AbstractC17975a
        public int hashCode() {
            int i10 = this.memoizedHashCode;
            if (i10 != 0) {
                return i10;
            }
            int iHashCode = getDescriptor().hashCode() + 779;
            if (hasSignature()) {
                iHashCode = C1894b.m3196a(iHashCode, 37, 1, 53) + getSignature().hashCode();
            }
            int iHashCode2 = this.unknownFields.hashCode() + (iHashCode * 29);
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.google.protobuf.AbstractC17945I
        public AbstractC17945I.f internalGetFieldAccessorTable() {
            AbstractC17945I.f fVar = MRGroupSessions.f53137x9c7d785b;
            fVar.m23256c(GroupSessionLeaderDiscoveryMessageProtobuf.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            byte b10 = this.memoizedIsInitialized;
            if (b10 == 1) {
                return true;
            }
            if (b10 == 0) {
                return false;
            }
            this.memoizedIsInitialized = (byte) 1;
            return true;
        }

        @Override // com.google.protobuf.AbstractC17945I
        public Object newInstance(AbstractC17945I.g gVar) {
            return new GroupSessionLeaderDiscoveryMessageProtobuf();
        }

        @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
        public void writeTo(AbstractC17995k abstractC17995k) throws IOException {
            if ((this.bitField0_ & 1) != 0) {
                abstractC17995k.mo23604z(1, this.signature_);
            }
            this.unknownFields.writeTo(abstractC17995k);
        }

        public /* synthetic */ GroupSessionLeaderDiscoveryMessageProtobuf(AbstractC17991i abstractC17991i, C18021x c18021x, int i10) {
            this(abstractC17991i, c18021x);
        }

        public static Builder newBuilder(GroupSessionLeaderDiscoveryMessageProtobuf groupSessionLeaderDiscoveryMessageProtobuf) {
            return DEFAULT_INSTANCE.toBuilder().mergeFrom(groupSessionLeaderDiscoveryMessageProtobuf);
        }

        public static GroupSessionLeaderDiscoveryMessageProtobuf parseFrom(ByteBuffer byteBuffer, C18021x c18021x) throws C17951L {
            return PARSER.parseFrom(byteBuffer, c18021x);
        }

        private GroupSessionLeaderDiscoveryMessageProtobuf(AbstractC17945I.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static GroupSessionLeaderDiscoveryMessageProtobuf parseDelimitedFrom(InputStream inputStream, C18021x c18021x) throws IOException {
            return (GroupSessionLeaderDiscoveryMessageProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream, c18021x);
        }

        public static GroupSessionLeaderDiscoveryMessageProtobuf parseFrom(AbstractC17989h abstractC17989h) throws C17951L {
            return PARSER.parseFrom(abstractC17989h);
        }

        @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public GroupSessionLeaderDiscoveryMessageProtobuf getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
        public Builder toBuilder() {
            int i10 = 0;
            return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
        }

        public static GroupSessionLeaderDiscoveryMessageProtobuf parseFrom(AbstractC17989h abstractC17989h, C18021x c18021x) throws C17951L {
            return PARSER.parseFrom(abstractC17989h, c18021x);
        }

        @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
        public Builder newBuilderForType() {
            return newBuilder();
        }

        private GroupSessionLeaderDiscoveryMessageProtobuf() {
            this.memoizedIsInitialized = (byte) -1;
            this.signature_ = AbstractC17989h.f57332b;
        }

        public static GroupSessionLeaderDiscoveryMessageProtobuf parseFrom(byte[] bArr) throws C17951L {
            return PARSER.parseFrom(bArr);
        }

        @Override // com.google.protobuf.AbstractC17945I
        public Builder newBuilderForType(AbstractC17945I.c cVar) {
            return new Builder(cVar, 0);
        }

        public static GroupSessionLeaderDiscoveryMessageProtobuf parseFrom(byte[] bArr, C18021x c18021x) throws C17951L {
            return PARSER.parseFrom(bArr, c18021x);
        }

        public static GroupSessionLeaderDiscoveryMessageProtobuf parseFrom(InputStream inputStream) throws IOException {
            return (GroupSessionLeaderDiscoveryMessageProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream);
        }

        private GroupSessionLeaderDiscoveryMessageProtobuf(AbstractC17991i abstractC17991i, C18021x c18021x) throws C17951L {
            this();
            c18021x.getClass();
            C17954M0 c17954m0 = C17954M0.f57256b;
            C17954M0.a aVar = new C17954M0.a();
            boolean z10 = false;
            while (!z10) {
                try {
                    try {
                        try {
                            int iMo23461F = abstractC17991i.mo23461F();
                            if (iMo23461F != 0) {
                                if (iMo23461F != 10) {
                                    if (!parseUnknownField(abstractC17991i, aVar, c18021x, iMo23461F)) {
                                    }
                                } else {
                                    this.bitField0_ |= 1;
                                    this.signature_ = abstractC17991i.mo23473m();
                                }
                            }
                            z10 = true;
                        } catch (IOException e10) {
                            C17951L c17951l = new C17951L(e10);
                            c17951l.f57255a = this;
                            throw c17951l;
                        }
                    } catch (C17951L e11) {
                        e11.f57255a = this;
                        throw e11;
                    }
                } catch (Throwable th2) {
                    this.unknownFields = aVar.build();
                    makeExtensionsImmutable();
                    throw th2;
                }
            }
            this.unknownFields = aVar.build();
            makeExtensionsImmutable();
        }

        public static GroupSessionLeaderDiscoveryMessageProtobuf parseFrom(InputStream inputStream, C18021x c18021x) throws IOException {
            return (GroupSessionLeaderDiscoveryMessageProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream, c18021x);
        }

        public static GroupSessionLeaderDiscoveryMessageProtobuf parseFrom(AbstractC17991i abstractC17991i) throws IOException {
            return (GroupSessionLeaderDiscoveryMessageProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i);
        }

        public static GroupSessionLeaderDiscoveryMessageProtobuf parseFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws IOException {
            return (GroupSessionLeaderDiscoveryMessageProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i, c18021x);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface GroupSessionLeaderDiscoveryMessageProtobufOrBuilder extends InterfaceC17994j0 {
        /* synthetic */ List findInitializationErrors();

        @Override // com.google.protobuf.InterfaceC17994j0
        /* synthetic */ Map getAllFields();

        @Override // com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ InterfaceC17982d0 getDefaultInstanceForType();

        @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ InterfaceC17988g0 getDefaultInstanceForType();

        @Override // com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ C18007q.b getDescriptorForType();

        @Override // com.google.protobuf.InterfaceC17994j0
        /* synthetic */ Object getField(C18007q.g gVar);

        /* synthetic */ String getInitializationErrorString();

        /* synthetic */ C18007q.g getOneofFieldDescriptor(C18007q.k kVar);

        /* synthetic */ Object getRepeatedField(C18007q.g gVar, int i10);

        /* synthetic */ int getRepeatedFieldCount(C18007q.g gVar);

        AbstractC17989h getSignature();

        @Override // com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ C17954M0 getUnknownFields();

        @Override // com.google.protobuf.InterfaceC17994j0
        /* synthetic */ boolean hasField(C18007q.g gVar);

        /* synthetic */ boolean hasOneof(C18007q.k kVar);

        boolean hasSignature();

        @Override // com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ boolean isInitialized();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class GroupSessionMemberSyncMessageProtobuf extends AbstractC17945I implements GroupSessionMemberSyncMessageProtobufOrBuilder {
        public static final int MEMBERS_FIELD_NUMBER = 2;
        public static final int PARTICIPANTS_FIELD_NUMBER = 1;
        public static final int PENDINGPARTICIPANTS_FIELD_NUMBER = 3;
        private static final long serialVersionUID = 0;
        private List<MRUserIdentity.UserIdentityProtobuf> members_;
        private byte memoizedIsInitialized;
        private List<GroupSessionParticipantProtobuf> participants_;
        private List<GroupSessionParticipantProtobuf> pendingParticipants_;
        private static final GroupSessionMemberSyncMessageProtobuf DEFAULT_INSTANCE = new GroupSessionMemberSyncMessageProtobuf();

        @Deprecated
        public static final InterfaceC18012s0<GroupSessionMemberSyncMessageProtobuf> PARSER = new AbstractC17979c<GroupSessionMemberSyncMessageProtobuf>() { // from class: com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionMemberSyncMessageProtobuf.1
            @Override // com.google.protobuf.InterfaceC18012s0
            public GroupSessionMemberSyncMessageProtobuf parsePartialFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws C17951L {
                return new GroupSessionMemberSyncMessageProtobuf(abstractC17991i, c18021x, 0);
            }
        };

        /* JADX INFO: compiled from: MusicApp */
        public static final class Builder extends AbstractC17945I.b<Builder> implements GroupSessionMemberSyncMessageProtobufOrBuilder {
            private int bitField0_;
            private C18026z0<MRUserIdentity.UserIdentityProtobuf, MRUserIdentity.UserIdentityProtobuf.Builder, MRUserIdentity.UserIdentityProtobufOrBuilder> membersBuilder_;
            private List<MRUserIdentity.UserIdentityProtobuf> members_;
            private C18026z0<GroupSessionParticipantProtobuf, GroupSessionParticipantProtobuf.Builder, GroupSessionParticipantProtobufOrBuilder> participantsBuilder_;
            private List<GroupSessionParticipantProtobuf> participants_;
            private C18026z0<GroupSessionParticipantProtobuf, GroupSessionParticipantProtobuf.Builder, GroupSessionParticipantProtobufOrBuilder> pendingParticipantsBuilder_;
            private List<GroupSessionParticipantProtobuf> pendingParticipants_;

            public /* synthetic */ Builder(int i10) {
                this();
            }

            private void ensureMembersIsMutable() {
                if ((this.bitField0_ & 2) == 0) {
                    this.members_ = new ArrayList(this.members_);
                    this.bitField0_ |= 2;
                }
            }

            private void ensureParticipantsIsMutable() {
                if ((this.bitField0_ & 1) == 0) {
                    this.participants_ = new ArrayList(this.participants_);
                    this.bitField0_ |= 1;
                }
            }

            private void ensurePendingParticipantsIsMutable() {
                if ((this.bitField0_ & 4) == 0) {
                    this.pendingParticipants_ = new ArrayList(this.pendingParticipants_);
                    this.bitField0_ |= 4;
                }
            }

            public static final C18007q.b getDescriptor() {
                return MRGroupSessions.internal_static_GroupSessionMemberSyncMessageProtobuf_descriptor;
            }

            private C18026z0<MRUserIdentity.UserIdentityProtobuf, MRUserIdentity.UserIdentityProtobuf.Builder, MRUserIdentity.UserIdentityProtobufOrBuilder> getMembersFieldBuilder() {
                if (this.membersBuilder_ == null) {
                    this.membersBuilder_ = new C18026z0<>(this.members_, (this.bitField0_ & 2) != 0, getParentForChildren(), isClean());
                    this.members_ = null;
                }
                return this.membersBuilder_;
            }

            private C18026z0<GroupSessionParticipantProtobuf, GroupSessionParticipantProtobuf.Builder, GroupSessionParticipantProtobufOrBuilder> getParticipantsFieldBuilder() {
                if (this.participantsBuilder_ == null) {
                    this.participantsBuilder_ = new C18026z0<>(this.participants_, (this.bitField0_ & 1) != 0, getParentForChildren(), isClean());
                    this.participants_ = null;
                }
                return this.participantsBuilder_;
            }

            private C18026z0<GroupSessionParticipantProtobuf, GroupSessionParticipantProtobuf.Builder, GroupSessionParticipantProtobufOrBuilder> getPendingParticipantsFieldBuilder() {
                if (this.pendingParticipantsBuilder_ == null) {
                    this.pendingParticipantsBuilder_ = new C18026z0<>(this.pendingParticipants_, (this.bitField0_ & 4) != 0, getParentForChildren(), isClean());
                    this.pendingParticipants_ = null;
                }
                return this.pendingParticipantsBuilder_;
            }

            private void maybeForceBuilderInitialization() {
                if (AbstractC17945I.alwaysUseFieldBuilders) {
                    getParticipantsFieldBuilder();
                    getMembersFieldBuilder();
                    getPendingParticipantsFieldBuilder();
                }
            }

            public Builder addAllMembers(Iterable<? extends MRUserIdentity.UserIdentityProtobuf> iterable) {
                C18026z0<MRUserIdentity.UserIdentityProtobuf, MRUserIdentity.UserIdentityProtobuf.Builder, MRUserIdentity.UserIdentityProtobufOrBuilder> c18026z0 = this.membersBuilder_;
                if (c18026z0 != null) {
                    c18026z0.m23993b(iterable);
                    return this;
                }
                ensureMembersIsMutable();
                AbstractC17977b.a.addAll((Iterable) iterable, (List) this.members_);
                onChanged();
                return this;
            }

            public Builder addAllParticipants(Iterable<? extends GroupSessionParticipantProtobuf> iterable) {
                C18026z0<GroupSessionParticipantProtobuf, GroupSessionParticipantProtobuf.Builder, GroupSessionParticipantProtobufOrBuilder> c18026z0 = this.participantsBuilder_;
                if (c18026z0 != null) {
                    c18026z0.m23993b(iterable);
                    return this;
                }
                ensureParticipantsIsMutable();
                AbstractC17977b.a.addAll((Iterable) iterable, (List) this.participants_);
                onChanged();
                return this;
            }

            public Builder addAllPendingParticipants(Iterable<? extends GroupSessionParticipantProtobuf> iterable) {
                C18026z0<GroupSessionParticipantProtobuf, GroupSessionParticipantProtobuf.Builder, GroupSessionParticipantProtobufOrBuilder> c18026z0 = this.pendingParticipantsBuilder_;
                if (c18026z0 != null) {
                    c18026z0.m23993b(iterable);
                    return this;
                }
                ensurePendingParticipantsIsMutable();
                AbstractC17977b.a.addAll((Iterable) iterable, (List) this.pendingParticipants_);
                onChanged();
                return this;
            }

            public Builder addMembers(MRUserIdentity.UserIdentityProtobuf userIdentityProtobuf) {
                C18026z0<MRUserIdentity.UserIdentityProtobuf, MRUserIdentity.UserIdentityProtobuf.Builder, MRUserIdentity.UserIdentityProtobufOrBuilder> c18026z0 = this.membersBuilder_;
                if (c18026z0 != null) {
                    c18026z0.m23997f(userIdentityProtobuf);
                    return this;
                }
                userIdentityProtobuf.getClass();
                ensureMembersIsMutable();
                this.members_.add(userIdentityProtobuf);
                onChanged();
                return this;
            }

            public MRUserIdentity.UserIdentityProtobuf.Builder addMembersBuilder() {
                return (MRUserIdentity.UserIdentityProtobuf.Builder) getMembersFieldBuilder().m23995d(MRUserIdentity.UserIdentityProtobuf.getDefaultInstance());
            }

            public Builder addParticipants(GroupSessionParticipantProtobuf groupSessionParticipantProtobuf) {
                C18026z0<GroupSessionParticipantProtobuf, GroupSessionParticipantProtobuf.Builder, GroupSessionParticipantProtobufOrBuilder> c18026z0 = this.participantsBuilder_;
                if (c18026z0 != null) {
                    c18026z0.m23997f(groupSessionParticipantProtobuf);
                    return this;
                }
                groupSessionParticipantProtobuf.getClass();
                ensureParticipantsIsMutable();
                this.participants_.add(groupSessionParticipantProtobuf);
                onChanged();
                return this;
            }

            public GroupSessionParticipantProtobuf.Builder addParticipantsBuilder() {
                return (GroupSessionParticipantProtobuf.Builder) getParticipantsFieldBuilder().m23995d(GroupSessionParticipantProtobuf.getDefaultInstance());
            }

            public Builder addPendingParticipants(GroupSessionParticipantProtobuf groupSessionParticipantProtobuf) {
                C18026z0<GroupSessionParticipantProtobuf, GroupSessionParticipantProtobuf.Builder, GroupSessionParticipantProtobufOrBuilder> c18026z0 = this.pendingParticipantsBuilder_;
                if (c18026z0 != null) {
                    c18026z0.m23997f(groupSessionParticipantProtobuf);
                    return this;
                }
                groupSessionParticipantProtobuf.getClass();
                ensurePendingParticipantsIsMutable();
                this.pendingParticipants_.add(groupSessionParticipantProtobuf);
                onChanged();
                return this;
            }

            public GroupSessionParticipantProtobuf.Builder addPendingParticipantsBuilder() {
                return (GroupSessionParticipantProtobuf.Builder) getPendingParticipantsFieldBuilder().m23995d(GroupSessionParticipantProtobuf.getDefaultInstance());
            }

            public Builder clearMembers() {
                C18026z0<MRUserIdentity.UserIdentityProtobuf, MRUserIdentity.UserIdentityProtobuf.Builder, MRUserIdentity.UserIdentityProtobufOrBuilder> c18026z0 = this.membersBuilder_;
                if (c18026z0 != null) {
                    c18026z0.m23999h();
                    return this;
                }
                this.members_ = Collections.EMPTY_LIST;
                this.bitField0_ &= -3;
                onChanged();
                return this;
            }

            public Builder clearParticipants() {
                C18026z0<GroupSessionParticipantProtobuf, GroupSessionParticipantProtobuf.Builder, GroupSessionParticipantProtobufOrBuilder> c18026z0 = this.participantsBuilder_;
                if (c18026z0 != null) {
                    c18026z0.m23999h();
                    return this;
                }
                this.participants_ = Collections.EMPTY_LIST;
                this.bitField0_ &= -2;
                onChanged();
                return this;
            }

            public Builder clearPendingParticipants() {
                C18026z0<GroupSessionParticipantProtobuf, GroupSessionParticipantProtobuf.Builder, GroupSessionParticipantProtobufOrBuilder> c18026z0 = this.pendingParticipantsBuilder_;
                if (c18026z0 != null) {
                    c18026z0.m23999h();
                    return this;
                }
                this.pendingParticipants_ = Collections.EMPTY_LIST;
                this.bitField0_ &= -5;
                onChanged();
                return this;
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public C18007q.b getDescriptorForType() {
                return MRGroupSessions.internal_static_GroupSessionMemberSyncMessageProtobuf_descriptor;
            }

            @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionMemberSyncMessageProtobufOrBuilder
            public MRUserIdentity.UserIdentityProtobuf getMembers(int i10) {
                C18026z0<MRUserIdentity.UserIdentityProtobuf, MRUserIdentity.UserIdentityProtobuf.Builder, MRUserIdentity.UserIdentityProtobufOrBuilder> c18026z0 = this.membersBuilder_;
                return c18026z0 == null ? this.members_.get(i10) : (MRUserIdentity.UserIdentityProtobuf) c18026z0.m24004m(i10, false);
            }

            public MRUserIdentity.UserIdentityProtobuf.Builder getMembersBuilder(int i10) {
                return (MRUserIdentity.UserIdentityProtobuf.Builder) getMembersFieldBuilder().m24002k(i10);
            }

            public List<MRUserIdentity.UserIdentityProtobuf.Builder> getMembersBuilderList() {
                return getMembersFieldBuilder().m24003l();
            }

            @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionMemberSyncMessageProtobufOrBuilder
            public int getMembersCount() {
                C18026z0<MRUserIdentity.UserIdentityProtobuf, MRUserIdentity.UserIdentityProtobuf.Builder, MRUserIdentity.UserIdentityProtobufOrBuilder> c18026z0 = this.membersBuilder_;
                return c18026z0 == null ? this.members_.size() : c18026z0.f57985b.size();
            }

            @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionMemberSyncMessageProtobufOrBuilder
            public List<MRUserIdentity.UserIdentityProtobuf> getMembersList() {
                C18026z0<MRUserIdentity.UserIdentityProtobuf, MRUserIdentity.UserIdentityProtobuf.Builder, MRUserIdentity.UserIdentityProtobufOrBuilder> c18026z0 = this.membersBuilder_;
                return c18026z0 == null ? Collections.unmodifiableList(this.members_) : c18026z0.m24005n();
            }

            @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionMemberSyncMessageProtobufOrBuilder
            public MRUserIdentity.UserIdentityProtobufOrBuilder getMembersOrBuilder(int i10) {
                C18026z0<MRUserIdentity.UserIdentityProtobuf, MRUserIdentity.UserIdentityProtobuf.Builder, MRUserIdentity.UserIdentityProtobufOrBuilder> c18026z0 = this.membersBuilder_;
                return c18026z0 == null ? this.members_.get(i10) : (MRUserIdentity.UserIdentityProtobufOrBuilder) c18026z0.m24006o(i10);
            }

            @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionMemberSyncMessageProtobufOrBuilder
            public List<? extends MRUserIdentity.UserIdentityProtobufOrBuilder> getMembersOrBuilderList() {
                C18026z0<MRUserIdentity.UserIdentityProtobuf, MRUserIdentity.UserIdentityProtobuf.Builder, MRUserIdentity.UserIdentityProtobufOrBuilder> c18026z0 = this.membersBuilder_;
                return c18026z0 != null ? c18026z0.m24007p() : Collections.unmodifiableList(this.members_);
            }

            @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionMemberSyncMessageProtobufOrBuilder
            public GroupSessionParticipantProtobuf getParticipants(int i10) {
                C18026z0<GroupSessionParticipantProtobuf, GroupSessionParticipantProtobuf.Builder, GroupSessionParticipantProtobufOrBuilder> c18026z0 = this.participantsBuilder_;
                return c18026z0 == null ? this.participants_.get(i10) : (GroupSessionParticipantProtobuf) c18026z0.m24004m(i10, false);
            }

            public GroupSessionParticipantProtobuf.Builder getParticipantsBuilder(int i10) {
                return (GroupSessionParticipantProtobuf.Builder) getParticipantsFieldBuilder().m24002k(i10);
            }

            public List<GroupSessionParticipantProtobuf.Builder> getParticipantsBuilderList() {
                return getParticipantsFieldBuilder().m24003l();
            }

            @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionMemberSyncMessageProtobufOrBuilder
            public int getParticipantsCount() {
                C18026z0<GroupSessionParticipantProtobuf, GroupSessionParticipantProtobuf.Builder, GroupSessionParticipantProtobufOrBuilder> c18026z0 = this.participantsBuilder_;
                return c18026z0 == null ? this.participants_.size() : c18026z0.f57985b.size();
            }

            @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionMemberSyncMessageProtobufOrBuilder
            public List<GroupSessionParticipantProtobuf> getParticipantsList() {
                C18026z0<GroupSessionParticipantProtobuf, GroupSessionParticipantProtobuf.Builder, GroupSessionParticipantProtobufOrBuilder> c18026z0 = this.participantsBuilder_;
                return c18026z0 == null ? Collections.unmodifiableList(this.participants_) : c18026z0.m24005n();
            }

            @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionMemberSyncMessageProtobufOrBuilder
            public GroupSessionParticipantProtobufOrBuilder getParticipantsOrBuilder(int i10) {
                C18026z0<GroupSessionParticipantProtobuf, GroupSessionParticipantProtobuf.Builder, GroupSessionParticipantProtobufOrBuilder> c18026z0 = this.participantsBuilder_;
                return c18026z0 == null ? this.participants_.get(i10) : (GroupSessionParticipantProtobufOrBuilder) c18026z0.m24006o(i10);
            }

            @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionMemberSyncMessageProtobufOrBuilder
            public List<? extends GroupSessionParticipantProtobufOrBuilder> getParticipantsOrBuilderList() {
                C18026z0<GroupSessionParticipantProtobuf, GroupSessionParticipantProtobuf.Builder, GroupSessionParticipantProtobufOrBuilder> c18026z0 = this.participantsBuilder_;
                return c18026z0 != null ? c18026z0.m24007p() : Collections.unmodifiableList(this.participants_);
            }

            @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionMemberSyncMessageProtobufOrBuilder
            public GroupSessionParticipantProtobuf getPendingParticipants(int i10) {
                C18026z0<GroupSessionParticipantProtobuf, GroupSessionParticipantProtobuf.Builder, GroupSessionParticipantProtobufOrBuilder> c18026z0 = this.pendingParticipantsBuilder_;
                return c18026z0 == null ? this.pendingParticipants_.get(i10) : (GroupSessionParticipantProtobuf) c18026z0.m24004m(i10, false);
            }

            public GroupSessionParticipantProtobuf.Builder getPendingParticipantsBuilder(int i10) {
                return (GroupSessionParticipantProtobuf.Builder) getPendingParticipantsFieldBuilder().m24002k(i10);
            }

            public List<GroupSessionParticipantProtobuf.Builder> getPendingParticipantsBuilderList() {
                return getPendingParticipantsFieldBuilder().m24003l();
            }

            @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionMemberSyncMessageProtobufOrBuilder
            public int getPendingParticipantsCount() {
                C18026z0<GroupSessionParticipantProtobuf, GroupSessionParticipantProtobuf.Builder, GroupSessionParticipantProtobufOrBuilder> c18026z0 = this.pendingParticipantsBuilder_;
                return c18026z0 == null ? this.pendingParticipants_.size() : c18026z0.f57985b.size();
            }

            @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionMemberSyncMessageProtobufOrBuilder
            public List<GroupSessionParticipantProtobuf> getPendingParticipantsList() {
                C18026z0<GroupSessionParticipantProtobuf, GroupSessionParticipantProtobuf.Builder, GroupSessionParticipantProtobufOrBuilder> c18026z0 = this.pendingParticipantsBuilder_;
                return c18026z0 == null ? Collections.unmodifiableList(this.pendingParticipants_) : c18026z0.m24005n();
            }

            @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionMemberSyncMessageProtobufOrBuilder
            public GroupSessionParticipantProtobufOrBuilder getPendingParticipantsOrBuilder(int i10) {
                C18026z0<GroupSessionParticipantProtobuf, GroupSessionParticipantProtobuf.Builder, GroupSessionParticipantProtobufOrBuilder> c18026z0 = this.pendingParticipantsBuilder_;
                return c18026z0 == null ? this.pendingParticipants_.get(i10) : (GroupSessionParticipantProtobufOrBuilder) c18026z0.m24006o(i10);
            }

            @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionMemberSyncMessageProtobufOrBuilder
            public List<? extends GroupSessionParticipantProtobufOrBuilder> getPendingParticipantsOrBuilderList() {
                C18026z0<GroupSessionParticipantProtobuf, GroupSessionParticipantProtobuf.Builder, GroupSessionParticipantProtobufOrBuilder> c18026z0 = this.pendingParticipantsBuilder_;
                return c18026z0 != null ? c18026z0.m24007p() : Collections.unmodifiableList(this.pendingParticipants_);
            }

            @Override // com.google.protobuf.AbstractC17945I.b
            public AbstractC17945I.f internalGetFieldAccessorTable() {
                AbstractC17945I.f fVar = MRGroupSessions.f53138x4e1cfad5;
                fVar.m23256c(GroupSessionMemberSyncMessageProtobuf.class, Builder.class);
                return fVar;
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public Builder removeMembers(int i10) {
                C18026z0<MRUserIdentity.UserIdentityProtobuf, MRUserIdentity.UserIdentityProtobuf.Builder, MRUserIdentity.UserIdentityProtobufOrBuilder> c18026z0 = this.membersBuilder_;
                if (c18026z0 != null) {
                    c18026z0.m24010s(i10);
                    return this;
                }
                ensureMembersIsMutable();
                this.members_.remove(i10);
                onChanged();
                return this;
            }

            public Builder removeParticipants(int i10) {
                C18026z0<GroupSessionParticipantProtobuf, GroupSessionParticipantProtobuf.Builder, GroupSessionParticipantProtobufOrBuilder> c18026z0 = this.participantsBuilder_;
                if (c18026z0 != null) {
                    c18026z0.m24010s(i10);
                    return this;
                }
                ensureParticipantsIsMutable();
                this.participants_.remove(i10);
                onChanged();
                return this;
            }

            public Builder removePendingParticipants(int i10) {
                C18026z0<GroupSessionParticipantProtobuf, GroupSessionParticipantProtobuf.Builder, GroupSessionParticipantProtobufOrBuilder> c18026z0 = this.pendingParticipantsBuilder_;
                if (c18026z0 != null) {
                    c18026z0.m24010s(i10);
                    return this;
                }
                ensurePendingParticipantsIsMutable();
                this.pendingParticipants_.remove(i10);
                onChanged();
                return this;
            }

            public Builder setMembers(int i10, MRUserIdentity.UserIdentityProtobuf userIdentityProtobuf) {
                C18026z0<MRUserIdentity.UserIdentityProtobuf, MRUserIdentity.UserIdentityProtobuf.Builder, MRUserIdentity.UserIdentityProtobufOrBuilder> c18026z0 = this.membersBuilder_;
                if (c18026z0 != null) {
                    c18026z0.m24011t(i10, userIdentityProtobuf);
                    return this;
                }
                userIdentityProtobuf.getClass();
                ensureMembersIsMutable();
                this.members_.set(i10, userIdentityProtobuf);
                onChanged();
                return this;
            }

            public Builder setParticipants(int i10, GroupSessionParticipantProtobuf groupSessionParticipantProtobuf) {
                C18026z0<GroupSessionParticipantProtobuf, GroupSessionParticipantProtobuf.Builder, GroupSessionParticipantProtobufOrBuilder> c18026z0 = this.participantsBuilder_;
                if (c18026z0 != null) {
                    c18026z0.m24011t(i10, groupSessionParticipantProtobuf);
                    return this;
                }
                groupSessionParticipantProtobuf.getClass();
                ensureParticipantsIsMutable();
                this.participants_.set(i10, groupSessionParticipantProtobuf);
                onChanged();
                return this;
            }

            public Builder setPendingParticipants(int i10, GroupSessionParticipantProtobuf groupSessionParticipantProtobuf) {
                C18026z0<GroupSessionParticipantProtobuf, GroupSessionParticipantProtobuf.Builder, GroupSessionParticipantProtobufOrBuilder> c18026z0 = this.pendingParticipantsBuilder_;
                if (c18026z0 != null) {
                    c18026z0.m24011t(i10, groupSessionParticipantProtobuf);
                    return this;
                }
                groupSessionParticipantProtobuf.getClass();
                ensurePendingParticipantsIsMutable();
                this.pendingParticipants_.set(i10, groupSessionParticipantProtobuf);
                onChanged();
                return this;
            }

            public /* synthetic */ Builder(AbstractC17945I.c cVar, int i10) {
                this(cVar);
            }

            private Builder() {
                List list = Collections.EMPTY_LIST;
                this.participants_ = list;
                this.members_ = list;
                this.pendingParticipants_ = list;
                maybeForceBuilderInitialization();
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
            public Builder addRepeatedField(C18007q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
            public GroupSessionMemberSyncMessageProtobuf build() {
                GroupSessionMemberSyncMessageProtobuf groupSessionMemberSyncMessageProtobufBuildPartial = buildPartial();
                if (groupSessionMemberSyncMessageProtobufBuildPartial.isInitialized()) {
                    return groupSessionMemberSyncMessageProtobufBuildPartial;
                }
                throw AbstractC17975a.a.newUninitializedMessageException((InterfaceC17982d0) groupSessionMemberSyncMessageProtobufBuildPartial);
            }

            @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
            public GroupSessionMemberSyncMessageProtobuf buildPartial() {
                GroupSessionMemberSyncMessageProtobuf groupSessionMemberSyncMessageProtobuf = new GroupSessionMemberSyncMessageProtobuf(this);
                int i10 = this.bitField0_;
                C18026z0<GroupSessionParticipantProtobuf, GroupSessionParticipantProtobuf.Builder, GroupSessionParticipantProtobufOrBuilder> c18026z0 = this.participantsBuilder_;
                if (c18026z0 == null) {
                    if ((i10 & 1) != 0) {
                        this.participants_ = Collections.unmodifiableList(this.participants_);
                        this.bitField0_ &= -2;
                    }
                    groupSessionMemberSyncMessageProtobuf.participants_ = this.participants_;
                } else {
                    groupSessionMemberSyncMessageProtobuf.participants_ = c18026z0.m23998g();
                }
                C18026z0<MRUserIdentity.UserIdentityProtobuf, MRUserIdentity.UserIdentityProtobuf.Builder, MRUserIdentity.UserIdentityProtobufOrBuilder> c18026z1 = this.membersBuilder_;
                if (c18026z1 != null) {
                    groupSessionMemberSyncMessageProtobuf.members_ = c18026z1.m23998g();
                } else {
                    if ((this.bitField0_ & 2) != 0) {
                        this.members_ = Collections.unmodifiableList(this.members_);
                        this.bitField0_ &= -3;
                    }
                    groupSessionMemberSyncMessageProtobuf.members_ = this.members_;
                }
                C18026z0<GroupSessionParticipantProtobuf, GroupSessionParticipantProtobuf.Builder, GroupSessionParticipantProtobufOrBuilder> c18026z2 = this.pendingParticipantsBuilder_;
                if (c18026z2 != null) {
                    groupSessionMemberSyncMessageProtobuf.pendingParticipants_ = c18026z2.m23998g();
                } else {
                    if ((this.bitField0_ & 4) != 0) {
                        this.pendingParticipants_ = Collections.unmodifiableList(this.pendingParticipants_);
                        this.bitField0_ &= -5;
                    }
                    groupSessionMemberSyncMessageProtobuf.pendingParticipants_ = this.pendingParticipants_;
                }
                onBuilt();
                return groupSessionMemberSyncMessageProtobuf;
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
            public Builder clearField(C18007q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public GroupSessionMemberSyncMessageProtobuf getDefaultInstanceForType() {
                return GroupSessionMemberSyncMessageProtobuf.getDefaultInstance();
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
            public Builder setField(C18007q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            @Override // com.google.protobuf.AbstractC17945I.b
            /* JADX INFO: renamed from: setRepeatedField */
            public Builder mo32336setRepeatedField(C18007q.g gVar, int i10, Object obj) {
                return (Builder) super.mo32336setRepeatedField(gVar, i10, obj);
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
            public final Builder setUnknownFields(C17954M0 c17954m0) {
                return (Builder) super.setUnknownFields(c17954m0);
            }

            public MRUserIdentity.UserIdentityProtobuf.Builder addMembersBuilder(int i10) {
                return (MRUserIdentity.UserIdentityProtobuf.Builder) getMembersFieldBuilder().m23994c(i10, MRUserIdentity.UserIdentityProtobuf.getDefaultInstance());
            }

            public GroupSessionParticipantProtobuf.Builder addParticipantsBuilder(int i10) {
                return (GroupSessionParticipantProtobuf.Builder) getParticipantsFieldBuilder().m23994c(i10, GroupSessionParticipantProtobuf.getDefaultInstance());
            }

            public GroupSessionParticipantProtobuf.Builder addPendingParticipantsBuilder(int i10) {
                return (GroupSessionParticipantProtobuf.Builder) getPendingParticipantsFieldBuilder().m23994c(i10, GroupSessionParticipantProtobuf.getDefaultInstance());
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a
            /* JADX INFO: renamed from: clearOneof */
            public Builder mo32333clearOneof(C18007q.k kVar) {
                return (Builder) super.mo32333clearOneof(kVar);
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a
            /* JADX INFO: renamed from: mergeUnknownFields */
            public final Builder mo32335mergeUnknownFields(C17954M0 c17954m0) {
                return (Builder) super.mo32335mergeUnknownFields(c17954m0);
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a
            /* JADX INFO: renamed from: clear */
            public Builder mo32332clear() {
                super.mo32332clear();
                C18026z0<GroupSessionParticipantProtobuf, GroupSessionParticipantProtobuf.Builder, GroupSessionParticipantProtobufOrBuilder> c18026z0 = this.participantsBuilder_;
                if (c18026z0 == null) {
                    this.participants_ = Collections.EMPTY_LIST;
                    this.bitField0_ &= -2;
                } else {
                    c18026z0.m23999h();
                }
                C18026z0<MRUserIdentity.UserIdentityProtobuf, MRUserIdentity.UserIdentityProtobuf.Builder, MRUserIdentity.UserIdentityProtobufOrBuilder> c18026z1 = this.membersBuilder_;
                if (c18026z1 == null) {
                    this.members_ = Collections.EMPTY_LIST;
                    this.bitField0_ &= -3;
                } else {
                    c18026z1.m23999h();
                }
                C18026z0<GroupSessionParticipantProtobuf, GroupSessionParticipantProtobuf.Builder, GroupSessionParticipantProtobufOrBuilder> c18026z2 = this.pendingParticipantsBuilder_;
                if (c18026z2 == null) {
                    this.pendingParticipants_ = Collections.EMPTY_LIST;
                    this.bitField0_ &= -5;
                    return this;
                }
                c18026z2.m23999h();
                return this;
            }

            public Builder addMembers(int i10, MRUserIdentity.UserIdentityProtobuf userIdentityProtobuf) {
                C18026z0<MRUserIdentity.UserIdentityProtobuf, MRUserIdentity.UserIdentityProtobuf.Builder, MRUserIdentity.UserIdentityProtobufOrBuilder> c18026z0 = this.membersBuilder_;
                if (c18026z0 == null) {
                    userIdentityProtobuf.getClass();
                    ensureMembersIsMutable();
                    this.members_.add(i10, userIdentityProtobuf);
                    onChanged();
                    return this;
                }
                c18026z0.m23996e(i10, userIdentityProtobuf);
                return this;
            }

            public Builder addParticipants(int i10, GroupSessionParticipantProtobuf groupSessionParticipantProtobuf) {
                C18026z0<GroupSessionParticipantProtobuf, GroupSessionParticipantProtobuf.Builder, GroupSessionParticipantProtobufOrBuilder> c18026z0 = this.participantsBuilder_;
                if (c18026z0 == null) {
                    groupSessionParticipantProtobuf.getClass();
                    ensureParticipantsIsMutable();
                    this.participants_.add(i10, groupSessionParticipantProtobuf);
                    onChanged();
                    return this;
                }
                c18026z0.m23996e(i10, groupSessionParticipantProtobuf);
                return this;
            }

            public Builder addPendingParticipants(int i10, GroupSessionParticipantProtobuf groupSessionParticipantProtobuf) {
                C18026z0<GroupSessionParticipantProtobuf, GroupSessionParticipantProtobuf.Builder, GroupSessionParticipantProtobufOrBuilder> c18026z0 = this.pendingParticipantsBuilder_;
                if (c18026z0 == null) {
                    groupSessionParticipantProtobuf.getClass();
                    ensurePendingParticipantsIsMutable();
                    this.pendingParticipants_.add(i10, groupSessionParticipantProtobuf);
                    onChanged();
                    return this;
                }
                c18026z0.m23996e(i10, groupSessionParticipantProtobuf);
                return this;
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a, com.google.protobuf.AbstractC17977b.a
            /* JADX INFO: renamed from: clone */
            public Builder mo32334clone() {
                return (Builder) super.mo32334clone();
            }

            @Override // com.google.protobuf.AbstractC17975a.a, com.google.protobuf.InterfaceC17982d0.a
            public Builder mergeFrom(InterfaceC17982d0 interfaceC17982d0) {
                if (interfaceC17982d0 instanceof GroupSessionMemberSyncMessageProtobuf) {
                    return mergeFrom((GroupSessionMemberSyncMessageProtobuf) interfaceC17982d0);
                }
                super.mergeFrom(interfaceC17982d0);
                return this;
            }

            public Builder setMembers(int i10, MRUserIdentity.UserIdentityProtobuf.Builder builder) {
                C18026z0<MRUserIdentity.UserIdentityProtobuf, MRUserIdentity.UserIdentityProtobuf.Builder, MRUserIdentity.UserIdentityProtobufOrBuilder> c18026z0 = this.membersBuilder_;
                if (c18026z0 == null) {
                    ensureMembersIsMutable();
                    this.members_.set(i10, builder.build());
                    onChanged();
                    return this;
                }
                c18026z0.m24011t(i10, builder.build());
                return this;
            }

            public Builder setParticipants(int i10, GroupSessionParticipantProtobuf.Builder builder) {
                C18026z0<GroupSessionParticipantProtobuf, GroupSessionParticipantProtobuf.Builder, GroupSessionParticipantProtobufOrBuilder> c18026z0 = this.participantsBuilder_;
                if (c18026z0 == null) {
                    ensureParticipantsIsMutable();
                    this.participants_.set(i10, builder.build());
                    onChanged();
                    return this;
                }
                c18026z0.m24011t(i10, builder.build());
                return this;
            }

            public Builder setPendingParticipants(int i10, GroupSessionParticipantProtobuf.Builder builder) {
                C18026z0<GroupSessionParticipantProtobuf, GroupSessionParticipantProtobuf.Builder, GroupSessionParticipantProtobufOrBuilder> c18026z0 = this.pendingParticipantsBuilder_;
                if (c18026z0 == null) {
                    ensurePendingParticipantsIsMutable();
                    this.pendingParticipants_.set(i10, builder.build());
                    onChanged();
                    return this;
                }
                c18026z0.m24011t(i10, builder.build());
                return this;
            }

            private Builder(AbstractC17945I.c cVar) {
                super(cVar);
                List list = Collections.EMPTY_LIST;
                this.participants_ = list;
                this.members_ = list;
                this.pendingParticipants_ = list;
                maybeForceBuilderInitialization();
            }

            public Builder mergeFrom(GroupSessionMemberSyncMessageProtobuf groupSessionMemberSyncMessageProtobuf) {
                if (groupSessionMemberSyncMessageProtobuf == GroupSessionMemberSyncMessageProtobuf.getDefaultInstance()) {
                    return this;
                }
                if (this.participantsBuilder_ == null) {
                    if (!groupSessionMemberSyncMessageProtobuf.participants_.isEmpty()) {
                        if (this.participants_.isEmpty()) {
                            this.participants_ = groupSessionMemberSyncMessageProtobuf.participants_;
                            this.bitField0_ &= -2;
                        } else {
                            ensureParticipantsIsMutable();
                            this.participants_.addAll(groupSessionMemberSyncMessageProtobuf.participants_);
                        }
                        onChanged();
                    }
                } else if (!groupSessionMemberSyncMessageProtobuf.participants_.isEmpty()) {
                    if (!this.participantsBuilder_.f57985b.isEmpty()) {
                        this.participantsBuilder_.m23993b(groupSessionMemberSyncMessageProtobuf.participants_);
                    } else {
                        this.participantsBuilder_.f57984a = null;
                        this.participantsBuilder_ = null;
                        this.participants_ = groupSessionMemberSyncMessageProtobuf.participants_;
                        this.bitField0_ &= -2;
                        this.participantsBuilder_ = AbstractC17945I.alwaysUseFieldBuilders ? getParticipantsFieldBuilder() : null;
                    }
                }
                if (this.membersBuilder_ == null) {
                    if (!groupSessionMemberSyncMessageProtobuf.members_.isEmpty()) {
                        if (this.members_.isEmpty()) {
                            this.members_ = groupSessionMemberSyncMessageProtobuf.members_;
                            this.bitField0_ &= -3;
                        } else {
                            ensureMembersIsMutable();
                            this.members_.addAll(groupSessionMemberSyncMessageProtobuf.members_);
                        }
                        onChanged();
                    }
                } else if (!groupSessionMemberSyncMessageProtobuf.members_.isEmpty()) {
                    if (!this.membersBuilder_.f57985b.isEmpty()) {
                        this.membersBuilder_.m23993b(groupSessionMemberSyncMessageProtobuf.members_);
                    } else {
                        this.membersBuilder_.f57984a = null;
                        this.membersBuilder_ = null;
                        this.members_ = groupSessionMemberSyncMessageProtobuf.members_;
                        this.bitField0_ &= -3;
                        this.membersBuilder_ = AbstractC17945I.alwaysUseFieldBuilders ? getMembersFieldBuilder() : null;
                    }
                }
                if (this.pendingParticipantsBuilder_ == null) {
                    if (!groupSessionMemberSyncMessageProtobuf.pendingParticipants_.isEmpty()) {
                        if (this.pendingParticipants_.isEmpty()) {
                            this.pendingParticipants_ = groupSessionMemberSyncMessageProtobuf.pendingParticipants_;
                            this.bitField0_ &= -5;
                        } else {
                            ensurePendingParticipantsIsMutable();
                            this.pendingParticipants_.addAll(groupSessionMemberSyncMessageProtobuf.pendingParticipants_);
                        }
                        onChanged();
                    }
                } else if (!groupSessionMemberSyncMessageProtobuf.pendingParticipants_.isEmpty()) {
                    if (!this.pendingParticipantsBuilder_.f57985b.isEmpty()) {
                        this.pendingParticipantsBuilder_.m23993b(groupSessionMemberSyncMessageProtobuf.pendingParticipants_);
                    } else {
                        this.pendingParticipantsBuilder_.f57984a = null;
                        this.pendingParticipantsBuilder_ = null;
                        this.pendingParticipants_ = groupSessionMemberSyncMessageProtobuf.pendingParticipants_;
                        this.bitField0_ &= -5;
                        this.pendingParticipantsBuilder_ = AbstractC17945I.alwaysUseFieldBuilders ? getPendingParticipantsFieldBuilder() : null;
                    }
                }
                mo32335mergeUnknownFields(((AbstractC17945I) groupSessionMemberSyncMessageProtobuf).unknownFields);
                onChanged();
                return this;
            }

            public Builder addMembers(MRUserIdentity.UserIdentityProtobuf.Builder builder) {
                C18026z0<MRUserIdentity.UserIdentityProtobuf, MRUserIdentity.UserIdentityProtobuf.Builder, MRUserIdentity.UserIdentityProtobufOrBuilder> c18026z0 = this.membersBuilder_;
                if (c18026z0 == null) {
                    ensureMembersIsMutable();
                    this.members_.add(builder.build());
                    onChanged();
                    return this;
                }
                c18026z0.m23997f(builder.build());
                return this;
            }

            public Builder addParticipants(GroupSessionParticipantProtobuf.Builder builder) {
                C18026z0<GroupSessionParticipantProtobuf, GroupSessionParticipantProtobuf.Builder, GroupSessionParticipantProtobufOrBuilder> c18026z0 = this.participantsBuilder_;
                if (c18026z0 == null) {
                    ensureParticipantsIsMutable();
                    this.participants_.add(builder.build());
                    onChanged();
                    return this;
                }
                c18026z0.m23997f(builder.build());
                return this;
            }

            public Builder addPendingParticipants(GroupSessionParticipantProtobuf.Builder builder) {
                C18026z0<GroupSessionParticipantProtobuf, GroupSessionParticipantProtobuf.Builder, GroupSessionParticipantProtobufOrBuilder> c18026z0 = this.pendingParticipantsBuilder_;
                if (c18026z0 == null) {
                    ensurePendingParticipantsIsMutable();
                    this.pendingParticipants_.add(builder.build());
                    onChanged();
                    return this;
                }
                c18026z0.m23997f(builder.build());
                return this;
            }

            public Builder addMembers(int i10, MRUserIdentity.UserIdentityProtobuf.Builder builder) {
                C18026z0<MRUserIdentity.UserIdentityProtobuf, MRUserIdentity.UserIdentityProtobuf.Builder, MRUserIdentity.UserIdentityProtobufOrBuilder> c18026z0 = this.membersBuilder_;
                if (c18026z0 == null) {
                    ensureMembersIsMutable();
                    this.members_.add(i10, builder.build());
                    onChanged();
                    return this;
                }
                c18026z0.m23996e(i10, builder.build());
                return this;
            }

            public Builder addParticipants(int i10, GroupSessionParticipantProtobuf.Builder builder) {
                C18026z0<GroupSessionParticipantProtobuf, GroupSessionParticipantProtobuf.Builder, GroupSessionParticipantProtobufOrBuilder> c18026z0 = this.participantsBuilder_;
                if (c18026z0 == null) {
                    ensureParticipantsIsMutable();
                    this.participants_.add(i10, builder.build());
                    onChanged();
                    return this;
                }
                c18026z0.m23996e(i10, builder.build());
                return this;
            }

            public Builder addPendingParticipants(int i10, GroupSessionParticipantProtobuf.Builder builder) {
                C18026z0<GroupSessionParticipantProtobuf, GroupSessionParticipantProtobuf.Builder, GroupSessionParticipantProtobufOrBuilder> c18026z0 = this.pendingParticipantsBuilder_;
                if (c18026z0 == null) {
                    ensurePendingParticipantsIsMutable();
                    this.pendingParticipants_.add(i10, builder.build());
                    onChanged();
                    return this;
                }
                c18026z0.m23996e(i10, builder.build());
                return this;
            }

            /* JADX WARN: Code duplicated, block: B:16:0x001f  */
            @Override // com.google.protobuf.AbstractC17975a.a, com.google.protobuf.AbstractC17977b.a, com.google.protobuf.InterfaceC17988g0.a
            public Builder mergeFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws Throwable {
                GroupSessionMemberSyncMessageProtobuf groupSessionMemberSyncMessageProtobuf = null;
                try {
                    try {
                        GroupSessionMemberSyncMessageProtobuf partialFrom = GroupSessionMemberSyncMessageProtobuf.PARSER.parsePartialFrom(abstractC17991i, c18021x);
                        if (partialFrom != null) {
                            mergeFrom(partialFrom);
                        }
                        return this;
                    } catch (C17951L e10) {
                        GroupSessionMemberSyncMessageProtobuf groupSessionMemberSyncMessageProtobuf2 = (GroupSessionMemberSyncMessageProtobuf) e10.f57255a;
                        try {
                            throw e10.m23291i();
                        } catch (Throwable th2) {
                            th = th2;
                            groupSessionMemberSyncMessageProtobuf = groupSessionMemberSyncMessageProtobuf2;
                            if (groupSessionMemberSyncMessageProtobuf != null) {
                                mergeFrom(groupSessionMemberSyncMessageProtobuf);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    if (groupSessionMemberSyncMessageProtobuf != null) {
                        mergeFrom(groupSessionMemberSyncMessageProtobuf);
                    }
                    throw th;
                }
            }
        }

        public /* synthetic */ GroupSessionMemberSyncMessageProtobuf(Builder builder) {
            this((AbstractC17945I.b<?>) builder);
        }

        public static GroupSessionMemberSyncMessageProtobuf getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final C18007q.b getDescriptor() {
            return MRGroupSessions.internal_static_GroupSessionMemberSyncMessageProtobuf_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static GroupSessionMemberSyncMessageProtobuf parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (GroupSessionMemberSyncMessageProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static GroupSessionMemberSyncMessageProtobuf parseFrom(ByteBuffer byteBuffer) throws C17951L {
            return PARSER.parseFrom(byteBuffer);
        }

        public static InterfaceC18012s0<GroupSessionMemberSyncMessageProtobuf> parser() {
            return PARSER;
        }

        @Override // com.google.protobuf.AbstractC17975a
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof GroupSessionMemberSyncMessageProtobuf)) {
                return super.equals(obj);
            }
            GroupSessionMemberSyncMessageProtobuf groupSessionMemberSyncMessageProtobuf = (GroupSessionMemberSyncMessageProtobuf) obj;
            return getParticipantsList().equals(groupSessionMemberSyncMessageProtobuf.getParticipantsList()) && getMembersList().equals(groupSessionMemberSyncMessageProtobuf.getMembersList()) && getPendingParticipantsList().equals(groupSessionMemberSyncMessageProtobuf.getPendingParticipantsList()) && this.unknownFields.equals(groupSessionMemberSyncMessageProtobuf.unknownFields);
        }

        @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionMemberSyncMessageProtobufOrBuilder
        public MRUserIdentity.UserIdentityProtobuf getMembers(int i10) {
            return this.members_.get(i10);
        }

        @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionMemberSyncMessageProtobufOrBuilder
        public int getMembersCount() {
            return this.members_.size();
        }

        @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionMemberSyncMessageProtobufOrBuilder
        public List<MRUserIdentity.UserIdentityProtobuf> getMembersList() {
            return this.members_;
        }

        @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionMemberSyncMessageProtobufOrBuilder
        public MRUserIdentity.UserIdentityProtobufOrBuilder getMembersOrBuilder(int i10) {
            return this.members_.get(i10);
        }

        @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionMemberSyncMessageProtobufOrBuilder
        public List<? extends MRUserIdentity.UserIdentityProtobufOrBuilder> getMembersOrBuilderList() {
            return this.members_;
        }

        @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17988g0
        public InterfaceC18012s0<GroupSessionMemberSyncMessageProtobuf> getParserForType() {
            return PARSER;
        }

        @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionMemberSyncMessageProtobufOrBuilder
        public GroupSessionParticipantProtobuf getParticipants(int i10) {
            return this.participants_.get(i10);
        }

        @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionMemberSyncMessageProtobufOrBuilder
        public int getParticipantsCount() {
            return this.participants_.size();
        }

        @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionMemberSyncMessageProtobufOrBuilder
        public List<GroupSessionParticipantProtobuf> getParticipantsList() {
            return this.participants_;
        }

        @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionMemberSyncMessageProtobufOrBuilder
        public GroupSessionParticipantProtobufOrBuilder getParticipantsOrBuilder(int i10) {
            return this.participants_.get(i10);
        }

        @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionMemberSyncMessageProtobufOrBuilder
        public List<? extends GroupSessionParticipantProtobufOrBuilder> getParticipantsOrBuilderList() {
            return this.participants_;
        }

        @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionMemberSyncMessageProtobufOrBuilder
        public GroupSessionParticipantProtobuf getPendingParticipants(int i10) {
            return this.pendingParticipants_.get(i10);
        }

        @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionMemberSyncMessageProtobufOrBuilder
        public int getPendingParticipantsCount() {
            return this.pendingParticipants_.size();
        }

        @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionMemberSyncMessageProtobufOrBuilder
        public List<GroupSessionParticipantProtobuf> getPendingParticipantsList() {
            return this.pendingParticipants_;
        }

        @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionMemberSyncMessageProtobufOrBuilder
        public GroupSessionParticipantProtobufOrBuilder getPendingParticipantsOrBuilder(int i10) {
            return this.pendingParticipants_.get(i10);
        }

        @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionMemberSyncMessageProtobufOrBuilder
        public List<? extends GroupSessionParticipantProtobufOrBuilder> getPendingParticipantsOrBuilderList() {
            return this.pendingParticipants_;
        }

        @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
        public int getSerializedSize() {
            int i10 = this.memoizedSize;
            if (i10 != -1) {
                return i10;
            }
            int iM23572o = 0;
            for (int i11 = 0; i11 < this.participants_.size(); i11++) {
                iM23572o += AbstractC17995k.m23572o(1, this.participants_.get(i11));
            }
            for (int i12 = 0; i12 < this.members_.size(); i12++) {
                iM23572o += AbstractC17995k.m23572o(2, this.members_.get(i12));
            }
            for (int i13 = 0; i13 < this.pendingParticipants_.size(); i13++) {
                iM23572o += AbstractC17995k.m23572o(3, this.pendingParticipants_.get(i13));
            }
            int serializedSize = this.unknownFields.getSerializedSize() + iM23572o;
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final C17954M0 getUnknownFields() {
            return this.unknownFields;
        }

        @Override // com.google.protobuf.AbstractC17975a
        public int hashCode() {
            int i10 = this.memoizedHashCode;
            if (i10 != 0) {
                return i10;
            }
            int iHashCode = getDescriptor().hashCode() + 779;
            if (getParticipantsCount() > 0) {
                iHashCode = C1894b.m3196a(iHashCode, 37, 1, 53) + getParticipantsList().hashCode();
            }
            if (getMembersCount() > 0) {
                iHashCode = C1894b.m3196a(iHashCode, 37, 2, 53) + getMembersList().hashCode();
            }
            if (getPendingParticipantsCount() > 0) {
                iHashCode = C1894b.m3196a(iHashCode, 37, 3, 53) + getPendingParticipantsList().hashCode();
            }
            int iHashCode2 = this.unknownFields.hashCode() + (iHashCode * 29);
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.google.protobuf.AbstractC17945I
        public AbstractC17945I.f internalGetFieldAccessorTable() {
            AbstractC17945I.f fVar = MRGroupSessions.f53138x4e1cfad5;
            fVar.m23256c(GroupSessionMemberSyncMessageProtobuf.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            byte b10 = this.memoizedIsInitialized;
            if (b10 == 1) {
                return true;
            }
            if (b10 == 0) {
                return false;
            }
            this.memoizedIsInitialized = (byte) 1;
            return true;
        }

        @Override // com.google.protobuf.AbstractC17945I
        public Object newInstance(AbstractC17945I.g gVar) {
            return new GroupSessionMemberSyncMessageProtobuf();
        }

        @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
        public void writeTo(AbstractC17995k abstractC17995k) throws IOException {
            for (int i10 = 0; i10 < this.participants_.size(); i10++) {
                abstractC17995k.mo23588J(1, this.participants_.get(i10));
            }
            for (int i11 = 0; i11 < this.members_.size(); i11++) {
                abstractC17995k.mo23588J(2, this.members_.get(i11));
            }
            for (int i12 = 0; i12 < this.pendingParticipants_.size(); i12++) {
                abstractC17995k.mo23588J(3, this.pendingParticipants_.get(i12));
            }
            this.unknownFields.writeTo(abstractC17995k);
        }

        public /* synthetic */ GroupSessionMemberSyncMessageProtobuf(AbstractC17991i abstractC17991i, C18021x c18021x, int i10) {
            this(abstractC17991i, c18021x);
        }

        public static Builder newBuilder(GroupSessionMemberSyncMessageProtobuf groupSessionMemberSyncMessageProtobuf) {
            return DEFAULT_INSTANCE.toBuilder().mergeFrom(groupSessionMemberSyncMessageProtobuf);
        }

        public static GroupSessionMemberSyncMessageProtobuf parseFrom(ByteBuffer byteBuffer, C18021x c18021x) throws C17951L {
            return PARSER.parseFrom(byteBuffer, c18021x);
        }

        private GroupSessionMemberSyncMessageProtobuf(AbstractC17945I.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static GroupSessionMemberSyncMessageProtobuf parseDelimitedFrom(InputStream inputStream, C18021x c18021x) throws IOException {
            return (GroupSessionMemberSyncMessageProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream, c18021x);
        }

        public static GroupSessionMemberSyncMessageProtobuf parseFrom(AbstractC17989h abstractC17989h) throws C17951L {
            return PARSER.parseFrom(abstractC17989h);
        }

        @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public GroupSessionMemberSyncMessageProtobuf getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
        public Builder toBuilder() {
            int i10 = 0;
            return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
        }

        public static GroupSessionMemberSyncMessageProtobuf parseFrom(AbstractC17989h abstractC17989h, C18021x c18021x) throws C17951L {
            return PARSER.parseFrom(abstractC17989h, c18021x);
        }

        @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
        public Builder newBuilderForType() {
            return newBuilder();
        }

        private GroupSessionMemberSyncMessageProtobuf() {
            this.memoizedIsInitialized = (byte) -1;
            List list = Collections.EMPTY_LIST;
            this.participants_ = list;
            this.members_ = list;
            this.pendingParticipants_ = list;
        }

        public static GroupSessionMemberSyncMessageProtobuf parseFrom(byte[] bArr) throws C17951L {
            return PARSER.parseFrom(bArr);
        }

        @Override // com.google.protobuf.AbstractC17945I
        public Builder newBuilderForType(AbstractC17945I.c cVar) {
            return new Builder(cVar, 0);
        }

        public static GroupSessionMemberSyncMessageProtobuf parseFrom(byte[] bArr, C18021x c18021x) throws C17951L {
            return PARSER.parseFrom(bArr, c18021x);
        }

        public static GroupSessionMemberSyncMessageProtobuf parseFrom(InputStream inputStream) throws IOException {
            return (GroupSessionMemberSyncMessageProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream);
        }

        public static GroupSessionMemberSyncMessageProtobuf parseFrom(InputStream inputStream, C18021x c18021x) throws IOException {
            return (GroupSessionMemberSyncMessageProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream, c18021x);
        }

        private GroupSessionMemberSyncMessageProtobuf(AbstractC17991i abstractC17991i, C18021x c18021x) throws C17951L {
            this();
            c18021x.getClass();
            C17954M0 c17954m0 = C17954M0.f57256b;
            C17954M0.a aVar = new C17954M0.a();
            boolean z10 = false;
            int i10 = 0;
            while (!z10) {
                try {
                    try {
                        int iMo23461F = abstractC17991i.mo23461F();
                        if (iMo23461F != 0) {
                            if (iMo23461F == 10) {
                                if ((i10 & 1) == 0) {
                                    this.participants_ = new ArrayList();
                                    i10 |= 1;
                                }
                                this.participants_.add((GroupSessionParticipantProtobuf) abstractC17991i.mo23482v(GroupSessionParticipantProtobuf.PARSER, c18021x));
                            } else if (iMo23461F == 18) {
                                if ((i10 & 2) == 0) {
                                    this.members_ = new ArrayList();
                                    i10 |= 2;
                                }
                                this.members_.add((MRUserIdentity.UserIdentityProtobuf) abstractC17991i.mo23482v(MRUserIdentity.UserIdentityProtobuf.PARSER, c18021x));
                            } else if (iMo23461F != 26) {
                                if (!parseUnknownField(abstractC17991i, aVar, c18021x, iMo23461F)) {
                                }
                            } else {
                                if ((i10 & 4) == 0) {
                                    this.pendingParticipants_ = new ArrayList();
                                    i10 |= 4;
                                }
                                this.pendingParticipants_.add((GroupSessionParticipantProtobuf) abstractC17991i.mo23482v(GroupSessionParticipantProtobuf.PARSER, c18021x));
                            }
                        }
                        z10 = true;
                    } catch (C17951L e10) {
                        e10.f57255a = this;
                        throw e10;
                    } catch (IOException e11) {
                        C17951L c17951l = new C17951L(e11);
                        c17951l.f57255a = this;
                        throw c17951l;
                    }
                } catch (Throwable th2) {
                    if ((i10 & 1) != 0) {
                        this.participants_ = Collections.unmodifiableList(this.participants_);
                    }
                    if ((i10 & 2) != 0) {
                        this.members_ = Collections.unmodifiableList(this.members_);
                    }
                    if ((i10 & 4) != 0) {
                        this.pendingParticipants_ = Collections.unmodifiableList(this.pendingParticipants_);
                    }
                    this.unknownFields = aVar.build();
                    makeExtensionsImmutable();
                    throw th2;
                }
            }
            if ((i10 & 1) != 0) {
                this.participants_ = Collections.unmodifiableList(this.participants_);
            }
            if ((i10 & 2) != 0) {
                this.members_ = Collections.unmodifiableList(this.members_);
            }
            if ((i10 & 4) != 0) {
                this.pendingParticipants_ = Collections.unmodifiableList(this.pendingParticipants_);
            }
            this.unknownFields = aVar.build();
            makeExtensionsImmutable();
        }

        public static GroupSessionMemberSyncMessageProtobuf parseFrom(AbstractC17991i abstractC17991i) throws IOException {
            return (GroupSessionMemberSyncMessageProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i);
        }

        public static GroupSessionMemberSyncMessageProtobuf parseFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws IOException {
            return (GroupSessionMemberSyncMessageProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i, c18021x);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface GroupSessionMemberSyncMessageProtobufOrBuilder extends InterfaceC17994j0 {
        /* synthetic */ List findInitializationErrors();

        @Override // com.google.protobuf.InterfaceC17994j0
        /* synthetic */ Map getAllFields();

        @Override // com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ InterfaceC17982d0 getDefaultInstanceForType();

        @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ InterfaceC17988g0 getDefaultInstanceForType();

        @Override // com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ C18007q.b getDescriptorForType();

        @Override // com.google.protobuf.InterfaceC17994j0
        /* synthetic */ Object getField(C18007q.g gVar);

        /* synthetic */ String getInitializationErrorString();

        MRUserIdentity.UserIdentityProtobuf getMembers(int i10);

        int getMembersCount();

        List<MRUserIdentity.UserIdentityProtobuf> getMembersList();

        MRUserIdentity.UserIdentityProtobufOrBuilder getMembersOrBuilder(int i10);

        List<? extends MRUserIdentity.UserIdentityProtobufOrBuilder> getMembersOrBuilderList();

        /* synthetic */ C18007q.g getOneofFieldDescriptor(C18007q.k kVar);

        GroupSessionParticipantProtobuf getParticipants(int i10);

        int getParticipantsCount();

        List<GroupSessionParticipantProtobuf> getParticipantsList();

        GroupSessionParticipantProtobufOrBuilder getParticipantsOrBuilder(int i10);

        List<? extends GroupSessionParticipantProtobufOrBuilder> getParticipantsOrBuilderList();

        GroupSessionParticipantProtobuf getPendingParticipants(int i10);

        int getPendingParticipantsCount();

        List<GroupSessionParticipantProtobuf> getPendingParticipantsList();

        GroupSessionParticipantProtobufOrBuilder getPendingParticipantsOrBuilder(int i10);

        List<? extends GroupSessionParticipantProtobufOrBuilder> getPendingParticipantsOrBuilderList();

        /* synthetic */ Object getRepeatedField(C18007q.g gVar, int i10);

        /* synthetic */ int getRepeatedFieldCount(C18007q.g gVar);

        @Override // com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ C17954M0 getUnknownFields();

        @Override // com.google.protobuf.InterfaceC17994j0
        /* synthetic */ boolean hasField(C18007q.g gVar);

        /* synthetic */ boolean hasOneof(C18007q.k kVar);

        @Override // com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ boolean isInitialized();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class GroupSessionParticipantProtobuf extends AbstractC17945I implements GroupSessionParticipantProtobufOrBuilder {
        public static final int CONNECTED_FIELD_NUMBER = 3;
        public static final int GUEST_FIELD_NUMBER = 4;
        public static final int HIDDEN_FIELD_NUMBER = 5;
        public static final int IDENTIFIER_FIELD_NUMBER = 1;
        public static final int IDENTITY_FIELD_NUMBER = 2;
        private static final long serialVersionUID = 0;
        private int bitField0_;
        private boolean connected_;
        private boolean guest_;
        private boolean hidden_;
        private volatile Object identifier_;
        private MRUserIdentity.UserIdentityProtobuf identity_;
        private byte memoizedIsInitialized;
        private static final GroupSessionParticipantProtobuf DEFAULT_INSTANCE = new GroupSessionParticipantProtobuf();

        @Deprecated
        public static final InterfaceC18012s0<GroupSessionParticipantProtobuf> PARSER = new AbstractC17979c<GroupSessionParticipantProtobuf>() { // from class: com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionParticipantProtobuf.1
            @Override // com.google.protobuf.InterfaceC18012s0
            public GroupSessionParticipantProtobuf parsePartialFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws C17951L {
                return new GroupSessionParticipantProtobuf(abstractC17991i, c18021x, 0);
            }
        };

        /* JADX INFO: compiled from: MusicApp */
        public static final class Builder extends AbstractC17945I.b<Builder> implements GroupSessionParticipantProtobufOrBuilder {
            private int bitField0_;
            private boolean connected_;
            private boolean guest_;
            private boolean hidden_;
            private Object identifier_;
            private C17934C0<MRUserIdentity.UserIdentityProtobuf, MRUserIdentity.UserIdentityProtobuf.Builder, MRUserIdentity.UserIdentityProtobufOrBuilder> identityBuilder_;
            private MRUserIdentity.UserIdentityProtobuf identity_;

            public /* synthetic */ Builder(int i10) {
                this();
            }

            public static final C18007q.b getDescriptor() {
                return MRGroupSessions.internal_static_GroupSessionParticipantProtobuf_descriptor;
            }

            private C17934C0<MRUserIdentity.UserIdentityProtobuf, MRUserIdentity.UserIdentityProtobuf.Builder, MRUserIdentity.UserIdentityProtobufOrBuilder> getIdentityFieldBuilder() {
                if (this.identityBuilder_ == null) {
                    this.identityBuilder_ = new C17934C0<>(getIdentity(), getParentForChildren(), isClean());
                    this.identity_ = null;
                }
                return this.identityBuilder_;
            }

            private void maybeForceBuilderInitialization() {
                if (AbstractC17945I.alwaysUseFieldBuilders) {
                    getIdentityFieldBuilder();
                }
            }

            public Builder clearConnected() {
                this.bitField0_ &= -5;
                this.connected_ = false;
                onChanged();
                return this;
            }

            public Builder clearGuest() {
                this.bitField0_ &= -9;
                this.guest_ = false;
                onChanged();
                return this;
            }

            public Builder clearHidden() {
                this.bitField0_ &= -17;
                this.hidden_ = false;
                onChanged();
                return this;
            }

            public Builder clearIdentifier() {
                this.bitField0_ &= -2;
                this.identifier_ = GroupSessionParticipantProtobuf.getDefaultInstance().getIdentifier();
                onChanged();
                return this;
            }

            public Builder clearIdentity() {
                C17934C0<MRUserIdentity.UserIdentityProtobuf, MRUserIdentity.UserIdentityProtobuf.Builder, MRUserIdentity.UserIdentityProtobufOrBuilder> c17934c0 = this.identityBuilder_;
                if (c17934c0 == null) {
                    this.identity_ = null;
                    onChanged();
                } else {
                    c17934c0.m23147c();
                }
                this.bitField0_ &= -3;
                return this;
            }

            @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionParticipantProtobufOrBuilder
            public boolean getConnected() {
                return this.connected_;
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public C18007q.b getDescriptorForType() {
                return MRGroupSessions.internal_static_GroupSessionParticipantProtobuf_descriptor;
            }

            @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionParticipantProtobufOrBuilder
            public boolean getGuest() {
                return this.guest_;
            }

            @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionParticipantProtobufOrBuilder
            public boolean getHidden() {
                return this.hidden_;
            }

            @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionParticipantProtobufOrBuilder
            public String getIdentifier() {
                Object obj = this.identifier_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
                abstractC17989h.getClass();
                String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
                if (abstractC17989h.mo23444r()) {
                    this.identifier_ = strM23438B;
                }
                return strM23438B;
            }

            @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionParticipantProtobufOrBuilder
            public AbstractC17989h getIdentifierBytes() {
                Object obj = this.identifier_;
                if (!(obj instanceof String)) {
                    return (AbstractC17989h) obj;
                }
                AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
                this.identifier_ = hVarM23436g;
                return hVarM23436g;
            }

            @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionParticipantProtobufOrBuilder
            public MRUserIdentity.UserIdentityProtobuf getIdentity() {
                C17934C0<MRUserIdentity.UserIdentityProtobuf, MRUserIdentity.UserIdentityProtobuf.Builder, MRUserIdentity.UserIdentityProtobufOrBuilder> c17934c0 = this.identityBuilder_;
                if (c17934c0 != null) {
                    return (MRUserIdentity.UserIdentityProtobuf) c17934c0.m23149e();
                }
                MRUserIdentity.UserIdentityProtobuf userIdentityProtobuf = this.identity_;
                return userIdentityProtobuf == null ? MRUserIdentity.UserIdentityProtobuf.getDefaultInstance() : userIdentityProtobuf;
            }

            public MRUserIdentity.UserIdentityProtobuf.Builder getIdentityBuilder() {
                this.bitField0_ |= 2;
                onChanged();
                return (MRUserIdentity.UserIdentityProtobuf.Builder) getIdentityFieldBuilder().m23148d();
            }

            @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionParticipantProtobufOrBuilder
            public MRUserIdentity.UserIdentityProtobufOrBuilder getIdentityOrBuilder() {
                C17934C0<MRUserIdentity.UserIdentityProtobuf, MRUserIdentity.UserIdentityProtobuf.Builder, MRUserIdentity.UserIdentityProtobufOrBuilder> c17934c0 = this.identityBuilder_;
                if (c17934c0 != null) {
                    return (MRUserIdentity.UserIdentityProtobufOrBuilder) c17934c0.m23150f();
                }
                MRUserIdentity.UserIdentityProtobuf userIdentityProtobuf = this.identity_;
                return userIdentityProtobuf == null ? MRUserIdentity.UserIdentityProtobuf.getDefaultInstance() : userIdentityProtobuf;
            }

            @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionParticipantProtobufOrBuilder
            public boolean hasConnected() {
                return (this.bitField0_ & 4) != 0;
            }

            @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionParticipantProtobufOrBuilder
            public boolean hasGuest() {
                return (this.bitField0_ & 8) != 0;
            }

            @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionParticipantProtobufOrBuilder
            public boolean hasHidden() {
                return (this.bitField0_ & 16) != 0;
            }

            @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionParticipantProtobufOrBuilder
            public boolean hasIdentifier() {
                return (this.bitField0_ & 1) != 0;
            }

            @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionParticipantProtobufOrBuilder
            public boolean hasIdentity() {
                return (this.bitField0_ & 2) != 0;
            }

            @Override // com.google.protobuf.AbstractC17945I.b
            public AbstractC17945I.f internalGetFieldAccessorTable() {
                AbstractC17945I.f fVar = MRGroupSessions.f53139xfbdc8974;
                fVar.m23256c(GroupSessionParticipantProtobuf.class, Builder.class);
                return fVar;
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public Builder mergeIdentity(MRUserIdentity.UserIdentityProtobuf userIdentityProtobuf) {
                MRUserIdentity.UserIdentityProtobuf userIdentityProtobuf2;
                C17934C0<MRUserIdentity.UserIdentityProtobuf, MRUserIdentity.UserIdentityProtobuf.Builder, MRUserIdentity.UserIdentityProtobufOrBuilder> c17934c0 = this.identityBuilder_;
                if (c17934c0 == null) {
                    if ((this.bitField0_ & 2) == 0 || (userIdentityProtobuf2 = this.identity_) == null || userIdentityProtobuf2 == MRUserIdentity.UserIdentityProtobuf.getDefaultInstance()) {
                        this.identity_ = userIdentityProtobuf;
                    } else {
                        this.identity_ = MRUserIdentity.UserIdentityProtobuf.newBuilder(this.identity_).mergeFrom(userIdentityProtobuf).buildPartial();
                    }
                    onChanged();
                } else {
                    c17934c0.m23151g(userIdentityProtobuf);
                }
                this.bitField0_ |= 2;
                return this;
            }

            public Builder setConnected(boolean z10) {
                this.bitField0_ |= 4;
                this.connected_ = z10;
                onChanged();
                return this;
            }

            public Builder setGuest(boolean z10) {
                this.bitField0_ |= 8;
                this.guest_ = z10;
                onChanged();
                return this;
            }

            public Builder setHidden(boolean z10) {
                this.bitField0_ |= 16;
                this.hidden_ = z10;
                onChanged();
                return this;
            }

            public Builder setIdentifier(String str) {
                str.getClass();
                this.bitField0_ |= 1;
                this.identifier_ = str;
                onChanged();
                return this;
            }

            public Builder setIdentifierBytes(AbstractC17989h abstractC17989h) {
                abstractC17989h.getClass();
                this.bitField0_ |= 1;
                this.identifier_ = abstractC17989h;
                onChanged();
                return this;
            }

            public Builder setIdentity(MRUserIdentity.UserIdentityProtobuf userIdentityProtobuf) {
                C17934C0<MRUserIdentity.UserIdentityProtobuf, MRUserIdentity.UserIdentityProtobuf.Builder, MRUserIdentity.UserIdentityProtobufOrBuilder> c17934c0 = this.identityBuilder_;
                if (c17934c0 == null) {
                    userIdentityProtobuf.getClass();
                    this.identity_ = userIdentityProtobuf;
                    onChanged();
                } else {
                    c17934c0.m23153i(userIdentityProtobuf);
                }
                this.bitField0_ |= 2;
                return this;
            }

            public /* synthetic */ Builder(AbstractC17945I.c cVar, int i10) {
                this(cVar);
            }

            private Builder() {
                this.identifier_ = "";
                maybeForceBuilderInitialization();
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
            public Builder addRepeatedField(C18007q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
            public GroupSessionParticipantProtobuf build() {
                GroupSessionParticipantProtobuf groupSessionParticipantProtobufBuildPartial = buildPartial();
                if (groupSessionParticipantProtobufBuildPartial.isInitialized()) {
                    return groupSessionParticipantProtobufBuildPartial;
                }
                throw AbstractC17975a.a.newUninitializedMessageException((InterfaceC17982d0) groupSessionParticipantProtobufBuildPartial);
            }

            @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
            public GroupSessionParticipantProtobuf buildPartial() {
                GroupSessionParticipantProtobuf groupSessionParticipantProtobuf = new GroupSessionParticipantProtobuf(this);
                int i10 = this.bitField0_;
                int i11 = (i10 & 1) != 0 ? 1 : 0;
                groupSessionParticipantProtobuf.identifier_ = this.identifier_;
                if ((i10 & 2) != 0) {
                    C17934C0<MRUserIdentity.UserIdentityProtobuf, MRUserIdentity.UserIdentityProtobuf.Builder, MRUserIdentity.UserIdentityProtobufOrBuilder> c17934c0 = this.identityBuilder_;
                    if (c17934c0 == null) {
                        groupSessionParticipantProtobuf.identity_ = this.identity_;
                    } else {
                        groupSessionParticipantProtobuf.identity_ = (MRUserIdentity.UserIdentityProtobuf) c17934c0.m23146b();
                    }
                    i11 |= 2;
                }
                if ((i10 & 4) != 0) {
                    groupSessionParticipantProtobuf.connected_ = this.connected_;
                    i11 |= 4;
                }
                if ((i10 & 8) != 0) {
                    groupSessionParticipantProtobuf.guest_ = this.guest_;
                    i11 |= 8;
                }
                if ((i10 & 16) != 0) {
                    groupSessionParticipantProtobuf.hidden_ = this.hidden_;
                    i11 |= 16;
                }
                groupSessionParticipantProtobuf.bitField0_ = i11;
                onBuilt();
                return groupSessionParticipantProtobuf;
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
            public Builder clearField(C18007q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public GroupSessionParticipantProtobuf getDefaultInstanceForType() {
                return GroupSessionParticipantProtobuf.getDefaultInstance();
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
            public Builder setField(C18007q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            @Override // com.google.protobuf.AbstractC17945I.b
            /* JADX INFO: renamed from: setRepeatedField */
            public Builder mo32336setRepeatedField(C18007q.g gVar, int i10, Object obj) {
                return (Builder) super.mo32336setRepeatedField(gVar, i10, obj);
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
            public final Builder setUnknownFields(C17954M0 c17954m0) {
                return (Builder) super.setUnknownFields(c17954m0);
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a
            /* JADX INFO: renamed from: clearOneof */
            public Builder mo32333clearOneof(C18007q.k kVar) {
                return (Builder) super.mo32333clearOneof(kVar);
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a
            /* JADX INFO: renamed from: mergeUnknownFields */
            public final Builder mo32335mergeUnknownFields(C17954M0 c17954m0) {
                return (Builder) super.mo32335mergeUnknownFields(c17954m0);
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a
            /* JADX INFO: renamed from: clear */
            public Builder mo32332clear() {
                super.mo32332clear();
                this.identifier_ = "";
                this.bitField0_ &= -2;
                C17934C0<MRUserIdentity.UserIdentityProtobuf, MRUserIdentity.UserIdentityProtobuf.Builder, MRUserIdentity.UserIdentityProtobufOrBuilder> c17934c0 = this.identityBuilder_;
                if (c17934c0 == null) {
                    this.identity_ = null;
                } else {
                    c17934c0.m23147c();
                }
                int i10 = this.bitField0_;
                this.connected_ = false;
                this.guest_ = false;
                this.hidden_ = false;
                this.bitField0_ = i10 & (-31);
                return this;
            }

            private Builder(AbstractC17945I.c cVar) {
                super(cVar);
                this.identifier_ = "";
                maybeForceBuilderInitialization();
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a, com.google.protobuf.AbstractC17977b.a
            /* JADX INFO: renamed from: clone */
            public Builder mo32334clone() {
                return (Builder) super.mo32334clone();
            }

            @Override // com.google.protobuf.AbstractC17975a.a, com.google.protobuf.InterfaceC17982d0.a
            public Builder mergeFrom(InterfaceC17982d0 interfaceC17982d0) {
                if (interfaceC17982d0 instanceof GroupSessionParticipantProtobuf) {
                    return mergeFrom((GroupSessionParticipantProtobuf) interfaceC17982d0);
                }
                super.mergeFrom(interfaceC17982d0);
                return this;
            }

            public Builder setIdentity(MRUserIdentity.UserIdentityProtobuf.Builder builder) {
                C17934C0<MRUserIdentity.UserIdentityProtobuf, MRUserIdentity.UserIdentityProtobuf.Builder, MRUserIdentity.UserIdentityProtobufOrBuilder> c17934c0 = this.identityBuilder_;
                if (c17934c0 == null) {
                    this.identity_ = builder.build();
                    onChanged();
                } else {
                    c17934c0.m23153i(builder.build());
                }
                this.bitField0_ |= 2;
                return this;
            }

            public Builder mergeFrom(GroupSessionParticipantProtobuf groupSessionParticipantProtobuf) {
                if (groupSessionParticipantProtobuf == GroupSessionParticipantProtobuf.getDefaultInstance()) {
                    return this;
                }
                if (groupSessionParticipantProtobuf.hasIdentifier()) {
                    this.bitField0_ |= 1;
                    this.identifier_ = groupSessionParticipantProtobuf.identifier_;
                    onChanged();
                }
                if (groupSessionParticipantProtobuf.hasIdentity()) {
                    mergeIdentity(groupSessionParticipantProtobuf.getIdentity());
                }
                if (groupSessionParticipantProtobuf.hasConnected()) {
                    setConnected(groupSessionParticipantProtobuf.getConnected());
                }
                if (groupSessionParticipantProtobuf.hasGuest()) {
                    setGuest(groupSessionParticipantProtobuf.getGuest());
                }
                if (groupSessionParticipantProtobuf.hasHidden()) {
                    setHidden(groupSessionParticipantProtobuf.getHidden());
                }
                mo32335mergeUnknownFields(((AbstractC17945I) groupSessionParticipantProtobuf).unknownFields);
                onChanged();
                return this;
            }

            /* JADX WARN: Code duplicated, block: B:16:0x001f  */
            @Override // com.google.protobuf.AbstractC17975a.a, com.google.protobuf.AbstractC17977b.a, com.google.protobuf.InterfaceC17988g0.a
            public Builder mergeFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws Throwable {
                GroupSessionParticipantProtobuf groupSessionParticipantProtobuf = null;
                try {
                    try {
                        GroupSessionParticipantProtobuf partialFrom = GroupSessionParticipantProtobuf.PARSER.parsePartialFrom(abstractC17991i, c18021x);
                        if (partialFrom != null) {
                            mergeFrom(partialFrom);
                        }
                        return this;
                    } catch (C17951L e10) {
                        GroupSessionParticipantProtobuf groupSessionParticipantProtobuf2 = (GroupSessionParticipantProtobuf) e10.f57255a;
                        try {
                            throw e10.m23291i();
                        } catch (Throwable th2) {
                            th = th2;
                            groupSessionParticipantProtobuf = groupSessionParticipantProtobuf2;
                            if (groupSessionParticipantProtobuf != null) {
                                mergeFrom(groupSessionParticipantProtobuf);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    if (groupSessionParticipantProtobuf != null) {
                        mergeFrom(groupSessionParticipantProtobuf);
                    }
                    throw th;
                }
            }
        }

        public /* synthetic */ GroupSessionParticipantProtobuf(Builder builder) {
            this((AbstractC17945I.b<?>) builder);
        }

        public static GroupSessionParticipantProtobuf getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final C18007q.b getDescriptor() {
            return MRGroupSessions.internal_static_GroupSessionParticipantProtobuf_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static GroupSessionParticipantProtobuf parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (GroupSessionParticipantProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static GroupSessionParticipantProtobuf parseFrom(ByteBuffer byteBuffer) throws C17951L {
            return PARSER.parseFrom(byteBuffer);
        }

        public static InterfaceC18012s0<GroupSessionParticipantProtobuf> parser() {
            return PARSER;
        }

        @Override // com.google.protobuf.AbstractC17975a
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof GroupSessionParticipantProtobuf)) {
                return super.equals(obj);
            }
            GroupSessionParticipantProtobuf groupSessionParticipantProtobuf = (GroupSessionParticipantProtobuf) obj;
            if (hasIdentifier() != groupSessionParticipantProtobuf.hasIdentifier()) {
                return false;
            }
            if ((hasIdentifier() && !getIdentifier().equals(groupSessionParticipantProtobuf.getIdentifier())) || hasIdentity() != groupSessionParticipantProtobuf.hasIdentity()) {
                return false;
            }
            if ((hasIdentity() && !getIdentity().equals(groupSessionParticipantProtobuf.getIdentity())) || hasConnected() != groupSessionParticipantProtobuf.hasConnected()) {
                return false;
            }
            if ((hasConnected() && getConnected() != groupSessionParticipantProtobuf.getConnected()) || hasGuest() != groupSessionParticipantProtobuf.hasGuest()) {
                return false;
            }
            if ((!hasGuest() || getGuest() == groupSessionParticipantProtobuf.getGuest()) && hasHidden() == groupSessionParticipantProtobuf.hasHidden()) {
                return (!hasHidden() || getHidden() == groupSessionParticipantProtobuf.getHidden()) && this.unknownFields.equals(groupSessionParticipantProtobuf.unknownFields);
            }
            return false;
        }

        @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionParticipantProtobufOrBuilder
        public boolean getConnected() {
            return this.connected_;
        }

        @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionParticipantProtobufOrBuilder
        public boolean getGuest() {
            return this.guest_;
        }

        @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionParticipantProtobufOrBuilder
        public boolean getHidden() {
            return this.hidden_;
        }

        @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionParticipantProtobufOrBuilder
        public String getIdentifier() {
            Object obj = this.identifier_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.identifier_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionParticipantProtobufOrBuilder
        public AbstractC17989h getIdentifierBytes() {
            Object obj = this.identifier_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.identifier_ = hVarM23436g;
            return hVarM23436g;
        }

        @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionParticipantProtobufOrBuilder
        public MRUserIdentity.UserIdentityProtobuf getIdentity() {
            MRUserIdentity.UserIdentityProtobuf userIdentityProtobuf = this.identity_;
            return userIdentityProtobuf == null ? MRUserIdentity.UserIdentityProtobuf.getDefaultInstance() : userIdentityProtobuf;
        }

        @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionParticipantProtobufOrBuilder
        public MRUserIdentity.UserIdentityProtobufOrBuilder getIdentityOrBuilder() {
            MRUserIdentity.UserIdentityProtobuf userIdentityProtobuf = this.identity_;
            return userIdentityProtobuf == null ? MRUserIdentity.UserIdentityProtobuf.getDefaultInstance() : userIdentityProtobuf;
        }

        @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17988g0
        public InterfaceC18012s0<GroupSessionParticipantProtobuf> getParserForType() {
            return PARSER;
        }

        @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
        public int getSerializedSize() {
            int i10 = this.memoizedSize;
            if (i10 != -1) {
                return i10;
            }
            int iComputeStringSize = (this.bitField0_ & 1) != 0 ? AbstractC17945I.computeStringSize(1, this.identifier_) : 0;
            if ((this.bitField0_ & 2) != 0) {
                iComputeStringSize += AbstractC17995k.m23572o(2, getIdentity());
            }
            if ((this.bitField0_ & 4) != 0) {
                iComputeStringSize += AbstractC17995k.m23559b(3);
            }
            if ((this.bitField0_ & 8) != 0) {
                iComputeStringSize += AbstractC17995k.m23559b(4);
            }
            if ((this.bitField0_ & 16) != 0) {
                iComputeStringSize += AbstractC17995k.m23559b(5);
            }
            int serializedSize = this.unknownFields.getSerializedSize() + iComputeStringSize;
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final C17954M0 getUnknownFields() {
            return this.unknownFields;
        }

        @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionParticipantProtobufOrBuilder
        public boolean hasConnected() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionParticipantProtobufOrBuilder
        public boolean hasGuest() {
            return (this.bitField0_ & 8) != 0;
        }

        @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionParticipantProtobufOrBuilder
        public boolean hasHidden() {
            return (this.bitField0_ & 16) != 0;
        }

        @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionParticipantProtobufOrBuilder
        public boolean hasIdentifier() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionParticipantProtobufOrBuilder
        public boolean hasIdentity() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.google.protobuf.AbstractC17975a
        public int hashCode() {
            int i10 = this.memoizedHashCode;
            if (i10 != 0) {
                return i10;
            }
            int iHashCode = getDescriptor().hashCode() + 779;
            if (hasIdentifier()) {
                iHashCode = C1894b.m3196a(iHashCode, 37, 1, 53) + getIdentifier().hashCode();
            }
            if (hasIdentity()) {
                iHashCode = C1894b.m3196a(iHashCode, 37, 2, 53) + getIdentity().hashCode();
            }
            if (hasConnected()) {
                iHashCode = C1894b.m3196a(iHashCode, 37, 3, 53) + C17949K.m23277b(getConnected());
            }
            if (hasGuest()) {
                iHashCode = C1894b.m3196a(iHashCode, 37, 4, 53) + C17949K.m23277b(getGuest());
            }
            if (hasHidden()) {
                iHashCode = C1894b.m3196a(iHashCode, 37, 5, 53) + C17949K.m23277b(getHidden());
            }
            int iHashCode2 = this.unknownFields.hashCode() + (iHashCode * 29);
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.google.protobuf.AbstractC17945I
        public AbstractC17945I.f internalGetFieldAccessorTable() {
            AbstractC17945I.f fVar = MRGroupSessions.f53139xfbdc8974;
            fVar.m23256c(GroupSessionParticipantProtobuf.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            byte b10 = this.memoizedIsInitialized;
            if (b10 == 1) {
                return true;
            }
            if (b10 == 0) {
                return false;
            }
            this.memoizedIsInitialized = (byte) 1;
            return true;
        }

        @Override // com.google.protobuf.AbstractC17945I
        public Object newInstance(AbstractC17945I.g gVar) {
            return new GroupSessionParticipantProtobuf();
        }

        @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
        public void writeTo(AbstractC17995k abstractC17995k) throws IOException {
            if ((this.bitField0_ & 1) != 0) {
                AbstractC17945I.writeString(abstractC17995k, 1, this.identifier_);
            }
            if ((this.bitField0_ & 2) != 0) {
                abstractC17995k.mo23588J(2, getIdentity());
            }
            if ((this.bitField0_ & 4) != 0) {
                abstractC17995k.mo23602x(3, this.connected_);
            }
            if ((this.bitField0_ & 8) != 0) {
                abstractC17995k.mo23602x(4, this.guest_);
            }
            if ((this.bitField0_ & 16) != 0) {
                abstractC17995k.mo23602x(5, this.hidden_);
            }
            this.unknownFields.writeTo(abstractC17995k);
        }

        public /* synthetic */ GroupSessionParticipantProtobuf(AbstractC17991i abstractC17991i, C18021x c18021x, int i10) {
            this(abstractC17991i, c18021x);
        }

        public static Builder newBuilder(GroupSessionParticipantProtobuf groupSessionParticipantProtobuf) {
            return DEFAULT_INSTANCE.toBuilder().mergeFrom(groupSessionParticipantProtobuf);
        }

        public static GroupSessionParticipantProtobuf parseFrom(ByteBuffer byteBuffer, C18021x c18021x) throws C17951L {
            return PARSER.parseFrom(byteBuffer, c18021x);
        }

        private GroupSessionParticipantProtobuf(AbstractC17945I.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static GroupSessionParticipantProtobuf parseDelimitedFrom(InputStream inputStream, C18021x c18021x) throws IOException {
            return (GroupSessionParticipantProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream, c18021x);
        }

        public static GroupSessionParticipantProtobuf parseFrom(AbstractC17989h abstractC17989h) throws C17951L {
            return PARSER.parseFrom(abstractC17989h);
        }

        @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public GroupSessionParticipantProtobuf getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
        public Builder toBuilder() {
            int i10 = 0;
            return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
        }

        public static GroupSessionParticipantProtobuf parseFrom(AbstractC17989h abstractC17989h, C18021x c18021x) throws C17951L {
            return PARSER.parseFrom(abstractC17989h, c18021x);
        }

        @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
        public Builder newBuilderForType() {
            return newBuilder();
        }

        private GroupSessionParticipantProtobuf() {
            this.memoizedIsInitialized = (byte) -1;
            this.identifier_ = "";
        }

        public static GroupSessionParticipantProtobuf parseFrom(byte[] bArr) throws C17951L {
            return PARSER.parseFrom(bArr);
        }

        @Override // com.google.protobuf.AbstractC17945I
        public Builder newBuilderForType(AbstractC17945I.c cVar) {
            return new Builder(cVar, 0);
        }

        public static GroupSessionParticipantProtobuf parseFrom(byte[] bArr, C18021x c18021x) throws C17951L {
            return PARSER.parseFrom(bArr, c18021x);
        }

        public static GroupSessionParticipantProtobuf parseFrom(InputStream inputStream) throws IOException {
            return (GroupSessionParticipantProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream);
        }

        private GroupSessionParticipantProtobuf(AbstractC17991i abstractC17991i, C18021x c18021x) throws C17951L {
            this();
            c18021x.getClass();
            C17954M0 c17954m0 = C17954M0.f57256b;
            C17954M0.a aVar = new C17954M0.a();
            boolean z10 = false;
            while (!z10) {
                try {
                    try {
                        try {
                            int iMo23461F = abstractC17991i.mo23461F();
                            if (iMo23461F != 0) {
                                if (iMo23461F == 10) {
                                    AbstractC17989h.h hVarMo23473m = abstractC17991i.mo23473m();
                                    this.bitField0_ = 1 | this.bitField0_;
                                    this.identifier_ = hVarMo23473m;
                                } else if (iMo23461F == 18) {
                                    MRUserIdentity.UserIdentityProtobuf.Builder builder = (this.bitField0_ & 2) != 0 ? this.identity_.toBuilder() : null;
                                    MRUserIdentity.UserIdentityProtobuf userIdentityProtobuf = (MRUserIdentity.UserIdentityProtobuf) abstractC17991i.mo23482v(MRUserIdentity.UserIdentityProtobuf.PARSER, c18021x);
                                    this.identity_ = userIdentityProtobuf;
                                    if (builder != null) {
                                        builder.mergeFrom(userIdentityProtobuf);
                                        this.identity_ = builder.buildPartial();
                                    }
                                    this.bitField0_ |= 2;
                                } else if (iMo23461F == 24) {
                                    this.bitField0_ |= 4;
                                    this.connected_ = abstractC17991i.mo23472l();
                                } else if (iMo23461F == 32) {
                                    this.bitField0_ |= 8;
                                    this.guest_ = abstractC17991i.mo23472l();
                                } else if (iMo23461F != 40) {
                                    if (!parseUnknownField(abstractC17991i, aVar, c18021x, iMo23461F)) {
                                    }
                                } else {
                                    this.bitField0_ |= 16;
                                    this.hidden_ = abstractC17991i.mo23472l();
                                }
                            }
                            z10 = true;
                        } catch (IOException e10) {
                            C17951L c17951l = new C17951L(e10);
                            c17951l.f57255a = this;
                            throw c17951l;
                        }
                    } catch (C17951L e11) {
                        e11.f57255a = this;
                        throw e11;
                    }
                } catch (Throwable th2) {
                    this.unknownFields = aVar.build();
                    makeExtensionsImmutable();
                    throw th2;
                }
            }
            this.unknownFields = aVar.build();
            makeExtensionsImmutable();
        }

        public static GroupSessionParticipantProtobuf parseFrom(InputStream inputStream, C18021x c18021x) throws IOException {
            return (GroupSessionParticipantProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream, c18021x);
        }

        public static GroupSessionParticipantProtobuf parseFrom(AbstractC17991i abstractC17991i) throws IOException {
            return (GroupSessionParticipantProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i);
        }

        public static GroupSessionParticipantProtobuf parseFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws IOException {
            return (GroupSessionParticipantProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i, c18021x);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface GroupSessionParticipantProtobufOrBuilder extends InterfaceC17994j0 {
        /* synthetic */ List findInitializationErrors();

        @Override // com.google.protobuf.InterfaceC17994j0
        /* synthetic */ Map getAllFields();

        boolean getConnected();

        @Override // com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ InterfaceC17982d0 getDefaultInstanceForType();

        @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ InterfaceC17988g0 getDefaultInstanceForType();

        @Override // com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ C18007q.b getDescriptorForType();

        @Override // com.google.protobuf.InterfaceC17994j0
        /* synthetic */ Object getField(C18007q.g gVar);

        boolean getGuest();

        boolean getHidden();

        String getIdentifier();

        AbstractC17989h getIdentifierBytes();

        MRUserIdentity.UserIdentityProtobuf getIdentity();

        MRUserIdentity.UserIdentityProtobufOrBuilder getIdentityOrBuilder();

        /* synthetic */ String getInitializationErrorString();

        /* synthetic */ C18007q.g getOneofFieldDescriptor(C18007q.k kVar);

        /* synthetic */ Object getRepeatedField(C18007q.g gVar, int i10);

        /* synthetic */ int getRepeatedFieldCount(C18007q.g gVar);

        @Override // com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ C17954M0 getUnknownFields();

        boolean hasConnected();

        @Override // com.google.protobuf.InterfaceC17994j0
        /* synthetic */ boolean hasField(C18007q.g gVar);

        boolean hasGuest();

        boolean hasHidden();

        boolean hasIdentifier();

        boolean hasIdentity();

        /* synthetic */ boolean hasOneof(C18007q.k kVar);

        @Override // com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ boolean isInitialized();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class GroupSessionRemoveRequestProtobuf extends AbstractC17945I implements GroupSessionRemoveRequestProtobufOrBuilder {
        private static final GroupSessionRemoveRequestProtobuf DEFAULT_INSTANCE = new GroupSessionRemoveRequestProtobuf();

        @Deprecated
        public static final InterfaceC18012s0<GroupSessionRemoveRequestProtobuf> PARSER = new AbstractC17979c<GroupSessionRemoveRequestProtobuf>() { // from class: com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionRemoveRequestProtobuf.1
            @Override // com.google.protobuf.InterfaceC18012s0
            public GroupSessionRemoveRequestProtobuf parsePartialFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws C17951L {
                return new GroupSessionRemoveRequestProtobuf(abstractC17991i, c18021x, 0);
            }
        };
        public static final int PARTICIPANTIDENTIFIER_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private int bitField0_;
        private byte memoizedIsInitialized;
        private volatile Object participantIdentifier_;

        /* JADX INFO: compiled from: MusicApp */
        public static final class Builder extends AbstractC17945I.b<Builder> implements GroupSessionRemoveRequestProtobufOrBuilder {
            private int bitField0_;
            private Object participantIdentifier_;

            public /* synthetic */ Builder(int i10) {
                this();
            }

            public static final C18007q.b getDescriptor() {
                return MRGroupSessions.internal_static_GroupSessionRemoveRequestProtobuf_descriptor;
            }

            private void maybeForceBuilderInitialization() {
                boolean unused = AbstractC17945I.alwaysUseFieldBuilders;
            }

            public Builder clearParticipantIdentifier() {
                this.bitField0_ &= -2;
                this.participantIdentifier_ = GroupSessionRemoveRequestProtobuf.getDefaultInstance().getParticipantIdentifier();
                onChanged();
                return this;
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public C18007q.b getDescriptorForType() {
                return MRGroupSessions.internal_static_GroupSessionRemoveRequestProtobuf_descriptor;
            }

            @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionRemoveRequestProtobufOrBuilder
            public String getParticipantIdentifier() {
                Object obj = this.participantIdentifier_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
                abstractC17989h.getClass();
                String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
                if (abstractC17989h.mo23444r()) {
                    this.participantIdentifier_ = strM23438B;
                }
                return strM23438B;
            }

            @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionRemoveRequestProtobufOrBuilder
            public AbstractC17989h getParticipantIdentifierBytes() {
                Object obj = this.participantIdentifier_;
                if (!(obj instanceof String)) {
                    return (AbstractC17989h) obj;
                }
                AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
                this.participantIdentifier_ = hVarM23436g;
                return hVarM23436g;
            }

            @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionRemoveRequestProtobufOrBuilder
            public boolean hasParticipantIdentifier() {
                return (this.bitField0_ & 1) != 0;
            }

            @Override // com.google.protobuf.AbstractC17945I.b
            public AbstractC17945I.f internalGetFieldAccessorTable() {
                AbstractC17945I.f fVar = MRGroupSessions.f53140xae296bc;
                fVar.m23256c(GroupSessionRemoveRequestProtobuf.class, Builder.class);
                return fVar;
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final boolean isInitialized() {
                return hasParticipantIdentifier();
            }

            public Builder setParticipantIdentifier(String str) {
                str.getClass();
                this.bitField0_ |= 1;
                this.participantIdentifier_ = str;
                onChanged();
                return this;
            }

            public Builder setParticipantIdentifierBytes(AbstractC17989h abstractC17989h) {
                abstractC17989h.getClass();
                this.bitField0_ |= 1;
                this.participantIdentifier_ = abstractC17989h;
                onChanged();
                return this;
            }

            public /* synthetic */ Builder(AbstractC17945I.c cVar, int i10) {
                this(cVar);
            }

            private Builder() {
                this.participantIdentifier_ = "";
                maybeForceBuilderInitialization();
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
            public Builder addRepeatedField(C18007q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
            public GroupSessionRemoveRequestProtobuf build() {
                GroupSessionRemoveRequestProtobuf groupSessionRemoveRequestProtobufBuildPartial = buildPartial();
                if (groupSessionRemoveRequestProtobufBuildPartial.isInitialized()) {
                    return groupSessionRemoveRequestProtobufBuildPartial;
                }
                throw AbstractC17975a.a.newUninitializedMessageException((InterfaceC17982d0) groupSessionRemoveRequestProtobufBuildPartial);
            }

            @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
            public GroupSessionRemoveRequestProtobuf buildPartial() {
                GroupSessionRemoveRequestProtobuf groupSessionRemoveRequestProtobuf = new GroupSessionRemoveRequestProtobuf(this);
                int i10 = (this.bitField0_ & 1) == 0 ? 0 : 1;
                groupSessionRemoveRequestProtobuf.participantIdentifier_ = this.participantIdentifier_;
                groupSessionRemoveRequestProtobuf.bitField0_ = i10;
                onBuilt();
                return groupSessionRemoveRequestProtobuf;
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
            public Builder clearField(C18007q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public GroupSessionRemoveRequestProtobuf getDefaultInstanceForType() {
                return GroupSessionRemoveRequestProtobuf.getDefaultInstance();
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
            public Builder setField(C18007q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            @Override // com.google.protobuf.AbstractC17945I.b
            /* JADX INFO: renamed from: setRepeatedField */
            public Builder mo32336setRepeatedField(C18007q.g gVar, int i10, Object obj) {
                return (Builder) super.mo32336setRepeatedField(gVar, i10, obj);
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
            public final Builder setUnknownFields(C17954M0 c17954m0) {
                return (Builder) super.setUnknownFields(c17954m0);
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a
            /* JADX INFO: renamed from: clearOneof */
            public Builder mo32333clearOneof(C18007q.k kVar) {
                return (Builder) super.mo32333clearOneof(kVar);
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a
            /* JADX INFO: renamed from: mergeUnknownFields */
            public final Builder mo32335mergeUnknownFields(C17954M0 c17954m0) {
                return (Builder) super.mo32335mergeUnknownFields(c17954m0);
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a
            /* JADX INFO: renamed from: clear */
            public Builder mo32332clear() {
                super.mo32332clear();
                this.participantIdentifier_ = "";
                this.bitField0_ &= -2;
                return this;
            }

            private Builder(AbstractC17945I.c cVar) {
                super(cVar);
                this.participantIdentifier_ = "";
                maybeForceBuilderInitialization();
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a, com.google.protobuf.AbstractC17977b.a
            /* JADX INFO: renamed from: clone */
            public Builder mo32334clone() {
                return (Builder) super.mo32334clone();
            }

            @Override // com.google.protobuf.AbstractC17975a.a, com.google.protobuf.InterfaceC17982d0.a
            public Builder mergeFrom(InterfaceC17982d0 interfaceC17982d0) {
                if (interfaceC17982d0 instanceof GroupSessionRemoveRequestProtobuf) {
                    return mergeFrom((GroupSessionRemoveRequestProtobuf) interfaceC17982d0);
                }
                super.mergeFrom(interfaceC17982d0);
                return this;
            }

            public Builder mergeFrom(GroupSessionRemoveRequestProtobuf groupSessionRemoveRequestProtobuf) {
                if (groupSessionRemoveRequestProtobuf == GroupSessionRemoveRequestProtobuf.getDefaultInstance()) {
                    return this;
                }
                if (groupSessionRemoveRequestProtobuf.hasParticipantIdentifier()) {
                    this.bitField0_ |= 1;
                    this.participantIdentifier_ = groupSessionRemoveRequestProtobuf.participantIdentifier_;
                    onChanged();
                }
                mo32335mergeUnknownFields(((AbstractC17945I) groupSessionRemoveRequestProtobuf).unknownFields);
                onChanged();
                return this;
            }

            /* JADX WARN: Code duplicated, block: B:16:0x001f  */
            @Override // com.google.protobuf.AbstractC17975a.a, com.google.protobuf.AbstractC17977b.a, com.google.protobuf.InterfaceC17988g0.a
            public Builder mergeFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws Throwable {
                GroupSessionRemoveRequestProtobuf groupSessionRemoveRequestProtobuf = null;
                try {
                    try {
                        GroupSessionRemoveRequestProtobuf partialFrom = GroupSessionRemoveRequestProtobuf.PARSER.parsePartialFrom(abstractC17991i, c18021x);
                        if (partialFrom != null) {
                            mergeFrom(partialFrom);
                        }
                        return this;
                    } catch (C17951L e10) {
                        GroupSessionRemoveRequestProtobuf groupSessionRemoveRequestProtobuf2 = (GroupSessionRemoveRequestProtobuf) e10.f57255a;
                        try {
                            throw e10.m23291i();
                        } catch (Throwable th2) {
                            th = th2;
                            groupSessionRemoveRequestProtobuf = groupSessionRemoveRequestProtobuf2;
                            if (groupSessionRemoveRequestProtobuf != null) {
                                mergeFrom(groupSessionRemoveRequestProtobuf);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    if (groupSessionRemoveRequestProtobuf != null) {
                        mergeFrom(groupSessionRemoveRequestProtobuf);
                    }
                    throw th;
                }
            }
        }

        public /* synthetic */ GroupSessionRemoveRequestProtobuf(Builder builder) {
            this((AbstractC17945I.b<?>) builder);
        }

        public static GroupSessionRemoveRequestProtobuf getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final C18007q.b getDescriptor() {
            return MRGroupSessions.internal_static_GroupSessionRemoveRequestProtobuf_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static GroupSessionRemoveRequestProtobuf parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (GroupSessionRemoveRequestProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static GroupSessionRemoveRequestProtobuf parseFrom(ByteBuffer byteBuffer) throws C17951L {
            return PARSER.parseFrom(byteBuffer);
        }

        public static InterfaceC18012s0<GroupSessionRemoveRequestProtobuf> parser() {
            return PARSER;
        }

        @Override // com.google.protobuf.AbstractC17975a
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof GroupSessionRemoveRequestProtobuf)) {
                return super.equals(obj);
            }
            GroupSessionRemoveRequestProtobuf groupSessionRemoveRequestProtobuf = (GroupSessionRemoveRequestProtobuf) obj;
            if (hasParticipantIdentifier() != groupSessionRemoveRequestProtobuf.hasParticipantIdentifier()) {
                return false;
            }
            return (!hasParticipantIdentifier() || getParticipantIdentifier().equals(groupSessionRemoveRequestProtobuf.getParticipantIdentifier())) && this.unknownFields.equals(groupSessionRemoveRequestProtobuf.unknownFields);
        }

        @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17988g0
        public InterfaceC18012s0<GroupSessionRemoveRequestProtobuf> getParserForType() {
            return PARSER;
        }

        @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionRemoveRequestProtobufOrBuilder
        public String getParticipantIdentifier() {
            Object obj = this.participantIdentifier_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.participantIdentifier_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionRemoveRequestProtobufOrBuilder
        public AbstractC17989h getParticipantIdentifierBytes() {
            Object obj = this.participantIdentifier_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.participantIdentifier_ = hVarM23436g;
            return hVarM23436g;
        }

        @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
        public int getSerializedSize() {
            int i10 = this.memoizedSize;
            if (i10 != -1) {
                return i10;
            }
            int serializedSize = this.unknownFields.getSerializedSize() + ((this.bitField0_ & 1) != 0 ? AbstractC17945I.computeStringSize(1, this.participantIdentifier_) : 0);
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final C17954M0 getUnknownFields() {
            return this.unknownFields;
        }

        @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionRemoveRequestProtobufOrBuilder
        public boolean hasParticipantIdentifier() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.google.protobuf.AbstractC17975a
        public int hashCode() {
            int i10 = this.memoizedHashCode;
            if (i10 != 0) {
                return i10;
            }
            int iHashCode = getDescriptor().hashCode() + 779;
            if (hasParticipantIdentifier()) {
                iHashCode = C1894b.m3196a(iHashCode, 37, 1, 53) + getParticipantIdentifier().hashCode();
            }
            int iHashCode2 = this.unknownFields.hashCode() + (iHashCode * 29);
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.google.protobuf.AbstractC17945I
        public AbstractC17945I.f internalGetFieldAccessorTable() {
            AbstractC17945I.f fVar = MRGroupSessions.f53140xae296bc;
            fVar.m23256c(GroupSessionRemoveRequestProtobuf.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            byte b10 = this.memoizedIsInitialized;
            if (b10 == 1) {
                return true;
            }
            if (b10 == 0) {
                return false;
            }
            if (hasParticipantIdentifier()) {
                this.memoizedIsInitialized = (byte) 1;
                return true;
            }
            this.memoizedIsInitialized = (byte) 0;
            return false;
        }

        @Override // com.google.protobuf.AbstractC17945I
        public Object newInstance(AbstractC17945I.g gVar) {
            return new GroupSessionRemoveRequestProtobuf();
        }

        @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
        public void writeTo(AbstractC17995k abstractC17995k) throws IOException {
            if ((this.bitField0_ & 1) != 0) {
                AbstractC17945I.writeString(abstractC17995k, 1, this.participantIdentifier_);
            }
            this.unknownFields.writeTo(abstractC17995k);
        }

        public /* synthetic */ GroupSessionRemoveRequestProtobuf(AbstractC17991i abstractC17991i, C18021x c18021x, int i10) {
            this(abstractC17991i, c18021x);
        }

        public static Builder newBuilder(GroupSessionRemoveRequestProtobuf groupSessionRemoveRequestProtobuf) {
            return DEFAULT_INSTANCE.toBuilder().mergeFrom(groupSessionRemoveRequestProtobuf);
        }

        public static GroupSessionRemoveRequestProtobuf parseFrom(ByteBuffer byteBuffer, C18021x c18021x) throws C17951L {
            return PARSER.parseFrom(byteBuffer, c18021x);
        }

        private GroupSessionRemoveRequestProtobuf(AbstractC17945I.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static GroupSessionRemoveRequestProtobuf parseDelimitedFrom(InputStream inputStream, C18021x c18021x) throws IOException {
            return (GroupSessionRemoveRequestProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream, c18021x);
        }

        public static GroupSessionRemoveRequestProtobuf parseFrom(AbstractC17989h abstractC17989h) throws C17951L {
            return PARSER.parseFrom(abstractC17989h);
        }

        @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public GroupSessionRemoveRequestProtobuf getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
        public Builder toBuilder() {
            int i10 = 0;
            return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
        }

        public static GroupSessionRemoveRequestProtobuf parseFrom(AbstractC17989h abstractC17989h, C18021x c18021x) throws C17951L {
            return PARSER.parseFrom(abstractC17989h, c18021x);
        }

        @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
        public Builder newBuilderForType() {
            return newBuilder();
        }

        private GroupSessionRemoveRequestProtobuf() {
            this.memoizedIsInitialized = (byte) -1;
            this.participantIdentifier_ = "";
        }

        public static GroupSessionRemoveRequestProtobuf parseFrom(byte[] bArr) throws C17951L {
            return PARSER.parseFrom(bArr);
        }

        @Override // com.google.protobuf.AbstractC17945I
        public Builder newBuilderForType(AbstractC17945I.c cVar) {
            return new Builder(cVar, 0);
        }

        public static GroupSessionRemoveRequestProtobuf parseFrom(byte[] bArr, C18021x c18021x) throws C17951L {
            return PARSER.parseFrom(bArr, c18021x);
        }

        public static GroupSessionRemoveRequestProtobuf parseFrom(InputStream inputStream) throws IOException {
            return (GroupSessionRemoveRequestProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream);
        }

        private GroupSessionRemoveRequestProtobuf(AbstractC17991i abstractC17991i, C18021x c18021x) throws C17951L {
            this();
            c18021x.getClass();
            C17954M0 c17954m0 = C17954M0.f57256b;
            C17954M0.a aVar = new C17954M0.a();
            boolean z10 = false;
            while (!z10) {
                try {
                    try {
                        try {
                            int iMo23461F = abstractC17991i.mo23461F();
                            if (iMo23461F != 0) {
                                if (iMo23461F != 10) {
                                    if (!parseUnknownField(abstractC17991i, aVar, c18021x, iMo23461F)) {
                                    }
                                } else {
                                    AbstractC17989h.h hVarMo23473m = abstractC17991i.mo23473m();
                                    this.bitField0_ = 1 | this.bitField0_;
                                    this.participantIdentifier_ = hVarMo23473m;
                                }
                            }
                            z10 = true;
                        } catch (IOException e10) {
                            C17951L c17951l = new C17951L(e10);
                            c17951l.f57255a = this;
                            throw c17951l;
                        }
                    } catch (C17951L e11) {
                        e11.f57255a = this;
                        throw e11;
                    }
                } catch (Throwable th2) {
                    this.unknownFields = aVar.build();
                    makeExtensionsImmutable();
                    throw th2;
                }
            }
            this.unknownFields = aVar.build();
            makeExtensionsImmutable();
        }

        public static GroupSessionRemoveRequestProtobuf parseFrom(InputStream inputStream, C18021x c18021x) throws IOException {
            return (GroupSessionRemoveRequestProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream, c18021x);
        }

        public static GroupSessionRemoveRequestProtobuf parseFrom(AbstractC17991i abstractC17991i) throws IOException {
            return (GroupSessionRemoveRequestProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i);
        }

        public static GroupSessionRemoveRequestProtobuf parseFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws IOException {
            return (GroupSessionRemoveRequestProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i, c18021x);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface GroupSessionRemoveRequestProtobufOrBuilder extends InterfaceC17994j0 {
        /* synthetic */ List findInitializationErrors();

        @Override // com.google.protobuf.InterfaceC17994j0
        /* synthetic */ Map getAllFields();

        @Override // com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ InterfaceC17982d0 getDefaultInstanceForType();

        @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ InterfaceC17988g0 getDefaultInstanceForType();

        @Override // com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ C18007q.b getDescriptorForType();

        @Override // com.google.protobuf.InterfaceC17994j0
        /* synthetic */ Object getField(C18007q.g gVar);

        /* synthetic */ String getInitializationErrorString();

        /* synthetic */ C18007q.g getOneofFieldDescriptor(C18007q.k kVar);

        String getParticipantIdentifier();

        AbstractC17989h getParticipantIdentifierBytes();

        /* synthetic */ Object getRepeatedField(C18007q.g gVar, int i10);

        /* synthetic */ int getRepeatedFieldCount(C18007q.g gVar);

        @Override // com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ C17954M0 getUnknownFields();

        @Override // com.google.protobuf.InterfaceC17994j0
        /* synthetic */ boolean hasField(C18007q.g gVar);

        /* synthetic */ boolean hasOneof(C18007q.k kVar);

        boolean hasParticipantIdentifier();

        @Override // com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ boolean isInitialized();
    }

    /* JADX INFO: compiled from: MusicApp */
    public enum GroupSessionRouteType implements C17949K.c {
        GroupSessionRouteTypeUnknown(0),
        GroupSessionRouteTypeCarKit(1),
        GroupSessionRouteTypeCarPlay(2),
        GroupSessionRouteTypeSpeaker(5),
        GroupSessionRouteTypeHomePod(8),
        GroupSessionRouteTypeHomePodMini(9),
        GroupSessionRouteTypeAppleTV(11);

        public static final int GroupSessionRouteTypeAppleTV_VALUE = 11;
        public static final int GroupSessionRouteTypeCarKit_VALUE = 1;
        public static final int GroupSessionRouteTypeCarPlay_VALUE = 2;
        public static final int GroupSessionRouteTypeHomePodMini_VALUE = 9;
        public static final int GroupSessionRouteTypeHomePod_VALUE = 8;
        public static final int GroupSessionRouteTypeSpeaker_VALUE = 5;
        public static final int GroupSessionRouteTypeUnknown_VALUE = 0;
        private final int value;
        private static final C17949K.d<GroupSessionRouteType> internalValueMap = new C17949K.d<GroupSessionRouteType>() { // from class: com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionRouteType.1
            /* JADX INFO: renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public GroupSessionRouteType m32473findValueByNumber(int i10) {
                return GroupSessionRouteType.forNumber(i10);
            }
        };
        private static final GroupSessionRouteType[] VALUES = values();

        GroupSessionRouteType(int i10) {
            this.value = i10;
        }

        public static GroupSessionRouteType forNumber(int i10) {
            if (i10 == 0) {
                return GroupSessionRouteTypeUnknown;
            }
            if (i10 == 1) {
                return GroupSessionRouteTypeCarKit;
            }
            if (i10 == 2) {
                return GroupSessionRouteTypeCarPlay;
            }
            if (i10 == 5) {
                return GroupSessionRouteTypeSpeaker;
            }
            if (i10 == 11) {
                return GroupSessionRouteTypeAppleTV;
            }
            if (i10 == 8) {
                return GroupSessionRouteTypeHomePod;
            }
            if (i10 != 9) {
                return null;
            }
            return GroupSessionRouteTypeHomePodMini;
        }

        public static final C18007q.e getDescriptor() {
            return MRGroupSessions.getDescriptor().m23974p().get(0);
        }

        public static C17949K.d<GroupSessionRouteType> internalGetValueMap() {
            return internalValueMap;
        }

        public final C18007q.e getDescriptorForType() {
            return getDescriptor();
        }

        @Override // com.google.protobuf.C17949K.c
        public final int getNumber() {
            return this.value;
        }

        public final C18007q.f getValueDescriptor() {
            return getDescriptor().m23958q().get(ordinal());
        }

        @Deprecated
        public static GroupSessionRouteType valueOf(int i10) {
            return forNumber(i10);
        }

        public static GroupSessionRouteType valueOf(C18007q.f fVar) {
            if (fVar.f57912d == getDescriptor()) {
                return VALUES[fVar.f57909a];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class GroupSessionTokenProtobuf extends AbstractC17945I implements GroupSessionTokenProtobufOrBuilder {
        public static final int DISPLAYNAME_FIELD_NUMBER = 3;
        public static final int EQUIVALENTMEDIAIDENTIFIER_FIELD_NUMBER = 6;
        public static final int INVITATIONDATA_FIELD_NUMBER = 1;
        public static final int ROUTETYPE_FIELD_NUMBER = 2;
        public static final int SESSIONIDENTIFIER_FIELD_NUMBER = 4;
        public static final int SHAREDSECRET_FIELD_NUMBER = 5;
        private static final long serialVersionUID = 0;
        private int bitField0_;
        private volatile Object displayName_;
        private volatile Object equivalentMediaIdentifier_;
        private AbstractC17989h invitationData_;
        private byte memoizedIsInitialized;
        private int routeType_;
        private volatile Object sessionIdentifier_;
        private volatile Object sharedSecret_;
        private static final GroupSessionTokenProtobuf DEFAULT_INSTANCE = new GroupSessionTokenProtobuf();

        @Deprecated
        public static final InterfaceC18012s0<GroupSessionTokenProtobuf> PARSER = new AbstractC17979c<GroupSessionTokenProtobuf>() { // from class: com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionTokenProtobuf.1
            @Override // com.google.protobuf.InterfaceC18012s0
            public GroupSessionTokenProtobuf parsePartialFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws C17951L {
                return new GroupSessionTokenProtobuf(abstractC17991i, c18021x, 0);
            }
        };

        /* JADX INFO: compiled from: MusicApp */
        public static final class Builder extends AbstractC17945I.b<Builder> implements GroupSessionTokenProtobufOrBuilder {
            private int bitField0_;
            private Object displayName_;
            private Object equivalentMediaIdentifier_;
            private AbstractC17989h invitationData_;
            private int routeType_;
            private Object sessionIdentifier_;
            private Object sharedSecret_;

            public /* synthetic */ Builder(int i10) {
                this();
            }

            public static final C18007q.b getDescriptor() {
                return MRGroupSessions.internal_static_GroupSessionTokenProtobuf_descriptor;
            }

            private void maybeForceBuilderInitialization() {
                boolean unused = AbstractC17945I.alwaysUseFieldBuilders;
            }

            public Builder clearDisplayName() {
                this.bitField0_ &= -5;
                this.displayName_ = GroupSessionTokenProtobuf.getDefaultInstance().getDisplayName();
                onChanged();
                return this;
            }

            public Builder clearEquivalentMediaIdentifier() {
                this.bitField0_ &= -33;
                this.equivalentMediaIdentifier_ = GroupSessionTokenProtobuf.getDefaultInstance().getEquivalentMediaIdentifier();
                onChanged();
                return this;
            }

            public Builder clearInvitationData() {
                this.bitField0_ &= -2;
                this.invitationData_ = GroupSessionTokenProtobuf.getDefaultInstance().getInvitationData();
                onChanged();
                return this;
            }

            public Builder clearRouteType() {
                this.bitField0_ &= -3;
                this.routeType_ = 0;
                onChanged();
                return this;
            }

            public Builder clearSessionIdentifier() {
                this.bitField0_ &= -9;
                this.sessionIdentifier_ = GroupSessionTokenProtobuf.getDefaultInstance().getSessionIdentifier();
                onChanged();
                return this;
            }

            public Builder clearSharedSecret() {
                this.bitField0_ &= -17;
                this.sharedSecret_ = GroupSessionTokenProtobuf.getDefaultInstance().getSharedSecret();
                onChanged();
                return this;
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public C18007q.b getDescriptorForType() {
                return MRGroupSessions.internal_static_GroupSessionTokenProtobuf_descriptor;
            }

            @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionTokenProtobufOrBuilder
            public String getDisplayName() {
                Object obj = this.displayName_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
                abstractC17989h.getClass();
                String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
                if (abstractC17989h.mo23444r()) {
                    this.displayName_ = strM23438B;
                }
                return strM23438B;
            }

            @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionTokenProtobufOrBuilder
            public AbstractC17989h getDisplayNameBytes() {
                Object obj = this.displayName_;
                if (!(obj instanceof String)) {
                    return (AbstractC17989h) obj;
                }
                AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
                this.displayName_ = hVarM23436g;
                return hVarM23436g;
            }

            @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionTokenProtobufOrBuilder
            public String getEquivalentMediaIdentifier() {
                Object obj = this.equivalentMediaIdentifier_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
                abstractC17989h.getClass();
                String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
                if (abstractC17989h.mo23444r()) {
                    this.equivalentMediaIdentifier_ = strM23438B;
                }
                return strM23438B;
            }

            @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionTokenProtobufOrBuilder
            public AbstractC17989h getEquivalentMediaIdentifierBytes() {
                Object obj = this.equivalentMediaIdentifier_;
                if (!(obj instanceof String)) {
                    return (AbstractC17989h) obj;
                }
                AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
                this.equivalentMediaIdentifier_ = hVarM23436g;
                return hVarM23436g;
            }

            @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionTokenProtobufOrBuilder
            public AbstractC17989h getInvitationData() {
                return this.invitationData_;
            }

            @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionTokenProtobufOrBuilder
            public GroupSessionRouteType getRouteType() {
                GroupSessionRouteType groupSessionRouteTypeValueOf = GroupSessionRouteType.valueOf(this.routeType_);
                return groupSessionRouteTypeValueOf == null ? GroupSessionRouteType.GroupSessionRouteTypeUnknown : groupSessionRouteTypeValueOf;
            }

            @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionTokenProtobufOrBuilder
            public String getSessionIdentifier() {
                Object obj = this.sessionIdentifier_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
                abstractC17989h.getClass();
                String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
                if (abstractC17989h.mo23444r()) {
                    this.sessionIdentifier_ = strM23438B;
                }
                return strM23438B;
            }

            @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionTokenProtobufOrBuilder
            public AbstractC17989h getSessionIdentifierBytes() {
                Object obj = this.sessionIdentifier_;
                if (!(obj instanceof String)) {
                    return (AbstractC17989h) obj;
                }
                AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
                this.sessionIdentifier_ = hVarM23436g;
                return hVarM23436g;
            }

            @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionTokenProtobufOrBuilder
            public String getSharedSecret() {
                Object obj = this.sharedSecret_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
                abstractC17989h.getClass();
                String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
                if (abstractC17989h.mo23444r()) {
                    this.sharedSecret_ = strM23438B;
                }
                return strM23438B;
            }

            @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionTokenProtobufOrBuilder
            public AbstractC17989h getSharedSecretBytes() {
                Object obj = this.sharedSecret_;
                if (!(obj instanceof String)) {
                    return (AbstractC17989h) obj;
                }
                AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
                this.sharedSecret_ = hVarM23436g;
                return hVarM23436g;
            }

            @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionTokenProtobufOrBuilder
            public boolean hasDisplayName() {
                return (this.bitField0_ & 4) != 0;
            }

            @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionTokenProtobufOrBuilder
            public boolean hasEquivalentMediaIdentifier() {
                return (this.bitField0_ & 32) != 0;
            }

            @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionTokenProtobufOrBuilder
            public boolean hasInvitationData() {
                return (this.bitField0_ & 1) != 0;
            }

            @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionTokenProtobufOrBuilder
            public boolean hasRouteType() {
                return (this.bitField0_ & 2) != 0;
            }

            @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionTokenProtobufOrBuilder
            public boolean hasSessionIdentifier() {
                return (this.bitField0_ & 8) != 0;
            }

            @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionTokenProtobufOrBuilder
            public boolean hasSharedSecret() {
                return (this.bitField0_ & 16) != 0;
            }

            @Override // com.google.protobuf.AbstractC17945I.b
            public AbstractC17945I.f internalGetFieldAccessorTable() {
                AbstractC17945I.f fVar = MRGroupSessions.internal_static_GroupSessionTokenProtobuf_fieldAccessorTable;
                fVar.m23256c(GroupSessionTokenProtobuf.class, Builder.class);
                return fVar;
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final boolean isInitialized() {
                return hasInvitationData() && hasRouteType();
            }

            public Builder setDisplayName(String str) {
                str.getClass();
                this.bitField0_ |= 4;
                this.displayName_ = str;
                onChanged();
                return this;
            }

            public Builder setDisplayNameBytes(AbstractC17989h abstractC17989h) {
                abstractC17989h.getClass();
                this.bitField0_ |= 4;
                this.displayName_ = abstractC17989h;
                onChanged();
                return this;
            }

            public Builder setEquivalentMediaIdentifier(String str) {
                str.getClass();
                this.bitField0_ |= 32;
                this.equivalentMediaIdentifier_ = str;
                onChanged();
                return this;
            }

            public Builder setEquivalentMediaIdentifierBytes(AbstractC17989h abstractC17989h) {
                abstractC17989h.getClass();
                this.bitField0_ |= 32;
                this.equivalentMediaIdentifier_ = abstractC17989h;
                onChanged();
                return this;
            }

            public Builder setInvitationData(AbstractC17989h abstractC17989h) {
                abstractC17989h.getClass();
                this.bitField0_ |= 1;
                this.invitationData_ = abstractC17989h;
                onChanged();
                return this;
            }

            public Builder setRouteType(GroupSessionRouteType groupSessionRouteType) {
                groupSessionRouteType.getClass();
                this.bitField0_ |= 2;
                this.routeType_ = groupSessionRouteType.getNumber();
                onChanged();
                return this;
            }

            public Builder setSessionIdentifier(String str) {
                str.getClass();
                this.bitField0_ |= 8;
                this.sessionIdentifier_ = str;
                onChanged();
                return this;
            }

            public Builder setSessionIdentifierBytes(AbstractC17989h abstractC17989h) {
                abstractC17989h.getClass();
                this.bitField0_ |= 8;
                this.sessionIdentifier_ = abstractC17989h;
                onChanged();
                return this;
            }

            public Builder setSharedSecret(String str) {
                str.getClass();
                this.bitField0_ |= 16;
                this.sharedSecret_ = str;
                onChanged();
                return this;
            }

            public Builder setSharedSecretBytes(AbstractC17989h abstractC17989h) {
                abstractC17989h.getClass();
                this.bitField0_ |= 16;
                this.sharedSecret_ = abstractC17989h;
                onChanged();
                return this;
            }

            public /* synthetic */ Builder(AbstractC17945I.c cVar, int i10) {
                this(cVar);
            }

            private Builder() {
                this.invitationData_ = AbstractC17989h.f57332b;
                this.routeType_ = 0;
                this.displayName_ = "";
                this.sessionIdentifier_ = "";
                this.sharedSecret_ = "";
                this.equivalentMediaIdentifier_ = "";
                maybeForceBuilderInitialization();
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
            public Builder addRepeatedField(C18007q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
            public GroupSessionTokenProtobuf build() {
                GroupSessionTokenProtobuf groupSessionTokenProtobufBuildPartial = buildPartial();
                if (groupSessionTokenProtobufBuildPartial.isInitialized()) {
                    return groupSessionTokenProtobufBuildPartial;
                }
                throw AbstractC17975a.a.newUninitializedMessageException((InterfaceC17982d0) groupSessionTokenProtobufBuildPartial);
            }

            @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
            public GroupSessionTokenProtobuf buildPartial() {
                GroupSessionTokenProtobuf groupSessionTokenProtobuf = new GroupSessionTokenProtobuf(this);
                int i10 = this.bitField0_;
                int i11 = (i10 & 1) != 0 ? 1 : 0;
                groupSessionTokenProtobuf.invitationData_ = this.invitationData_;
                if ((i10 & 2) != 0) {
                    i11 |= 2;
                }
                groupSessionTokenProtobuf.routeType_ = this.routeType_;
                if ((i10 & 4) != 0) {
                    i11 |= 4;
                }
                groupSessionTokenProtobuf.displayName_ = this.displayName_;
                if ((i10 & 8) != 0) {
                    i11 |= 8;
                }
                groupSessionTokenProtobuf.sessionIdentifier_ = this.sessionIdentifier_;
                if ((i10 & 16) != 0) {
                    i11 |= 16;
                }
                groupSessionTokenProtobuf.sharedSecret_ = this.sharedSecret_;
                if ((i10 & 32) != 0) {
                    i11 |= 32;
                }
                groupSessionTokenProtobuf.equivalentMediaIdentifier_ = this.equivalentMediaIdentifier_;
                groupSessionTokenProtobuf.bitField0_ = i11;
                onBuilt();
                return groupSessionTokenProtobuf;
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
            public Builder clearField(C18007q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public GroupSessionTokenProtobuf getDefaultInstanceForType() {
                return GroupSessionTokenProtobuf.getDefaultInstance();
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
            public Builder setField(C18007q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            @Override // com.google.protobuf.AbstractC17945I.b
            /* JADX INFO: renamed from: setRepeatedField */
            public Builder mo32336setRepeatedField(C18007q.g gVar, int i10, Object obj) {
                return (Builder) super.mo32336setRepeatedField(gVar, i10, obj);
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
            public final Builder setUnknownFields(C17954M0 c17954m0) {
                return (Builder) super.setUnknownFields(c17954m0);
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a
            /* JADX INFO: renamed from: clearOneof */
            public Builder mo32333clearOneof(C18007q.k kVar) {
                return (Builder) super.mo32333clearOneof(kVar);
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a
            /* JADX INFO: renamed from: mergeUnknownFields */
            public final Builder mo32335mergeUnknownFields(C17954M0 c17954m0) {
                return (Builder) super.mo32335mergeUnknownFields(c17954m0);
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a
            /* JADX INFO: renamed from: clear */
            public Builder mo32332clear() {
                super.mo32332clear();
                this.invitationData_ = AbstractC17989h.f57332b;
                int i10 = this.bitField0_;
                this.routeType_ = 0;
                this.displayName_ = "";
                this.sessionIdentifier_ = "";
                this.sharedSecret_ = "";
                this.equivalentMediaIdentifier_ = "";
                this.bitField0_ = i10 & (-64);
                return this;
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a, com.google.protobuf.AbstractC17977b.a
            /* JADX INFO: renamed from: clone */
            public Builder mo32334clone() {
                return (Builder) super.mo32334clone();
            }

            @Override // com.google.protobuf.AbstractC17975a.a, com.google.protobuf.InterfaceC17982d0.a
            public Builder mergeFrom(InterfaceC17982d0 interfaceC17982d0) {
                if (interfaceC17982d0 instanceof GroupSessionTokenProtobuf) {
                    return mergeFrom((GroupSessionTokenProtobuf) interfaceC17982d0);
                }
                super.mergeFrom(interfaceC17982d0);
                return this;
            }

            public Builder mergeFrom(GroupSessionTokenProtobuf groupSessionTokenProtobuf) {
                if (groupSessionTokenProtobuf == GroupSessionTokenProtobuf.getDefaultInstance()) {
                    return this;
                }
                if (groupSessionTokenProtobuf.hasInvitationData()) {
                    setInvitationData(groupSessionTokenProtobuf.getInvitationData());
                }
                if (groupSessionTokenProtobuf.hasRouteType()) {
                    setRouteType(groupSessionTokenProtobuf.getRouteType());
                }
                if (groupSessionTokenProtobuf.hasDisplayName()) {
                    this.bitField0_ |= 4;
                    this.displayName_ = groupSessionTokenProtobuf.displayName_;
                    onChanged();
                }
                if (groupSessionTokenProtobuf.hasSessionIdentifier()) {
                    this.bitField0_ |= 8;
                    this.sessionIdentifier_ = groupSessionTokenProtobuf.sessionIdentifier_;
                    onChanged();
                }
                if (groupSessionTokenProtobuf.hasSharedSecret()) {
                    this.bitField0_ |= 16;
                    this.sharedSecret_ = groupSessionTokenProtobuf.sharedSecret_;
                    onChanged();
                }
                if (groupSessionTokenProtobuf.hasEquivalentMediaIdentifier()) {
                    this.bitField0_ |= 32;
                    this.equivalentMediaIdentifier_ = groupSessionTokenProtobuf.equivalentMediaIdentifier_;
                    onChanged();
                }
                mo32335mergeUnknownFields(((AbstractC17945I) groupSessionTokenProtobuf).unknownFields);
                onChanged();
                return this;
            }

            private Builder(AbstractC17945I.c cVar) {
                super(cVar);
                this.invitationData_ = AbstractC17989h.f57332b;
                this.routeType_ = 0;
                this.displayName_ = "";
                this.sessionIdentifier_ = "";
                this.sharedSecret_ = "";
                this.equivalentMediaIdentifier_ = "";
                maybeForceBuilderInitialization();
            }

            /* JADX WARN: Code duplicated, block: B:16:0x001f  */
            @Override // com.google.protobuf.AbstractC17975a.a, com.google.protobuf.AbstractC17977b.a, com.google.protobuf.InterfaceC17988g0.a
            public Builder mergeFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws Throwable {
                GroupSessionTokenProtobuf groupSessionTokenProtobuf = null;
                try {
                    try {
                        GroupSessionTokenProtobuf partialFrom = GroupSessionTokenProtobuf.PARSER.parsePartialFrom(abstractC17991i, c18021x);
                        if (partialFrom != null) {
                            mergeFrom(partialFrom);
                        }
                        return this;
                    } catch (C17951L e10) {
                        GroupSessionTokenProtobuf groupSessionTokenProtobuf2 = (GroupSessionTokenProtobuf) e10.f57255a;
                        try {
                            throw e10.m23291i();
                        } catch (Throwable th2) {
                            th = th2;
                            groupSessionTokenProtobuf = groupSessionTokenProtobuf2;
                            if (groupSessionTokenProtobuf != null) {
                                mergeFrom(groupSessionTokenProtobuf);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    if (groupSessionTokenProtobuf != null) {
                        mergeFrom(groupSessionTokenProtobuf);
                    }
                    throw th;
                }
            }
        }

        public /* synthetic */ GroupSessionTokenProtobuf(Builder builder) {
            this((AbstractC17945I.b<?>) builder);
        }

        public static GroupSessionTokenProtobuf getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final C18007q.b getDescriptor() {
            return MRGroupSessions.internal_static_GroupSessionTokenProtobuf_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static GroupSessionTokenProtobuf parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (GroupSessionTokenProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static GroupSessionTokenProtobuf parseFrom(ByteBuffer byteBuffer) throws C17951L {
            return PARSER.parseFrom(byteBuffer);
        }

        public static InterfaceC18012s0<GroupSessionTokenProtobuf> parser() {
            return PARSER;
        }

        @Override // com.google.protobuf.AbstractC17975a
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof GroupSessionTokenProtobuf)) {
                return super.equals(obj);
            }
            GroupSessionTokenProtobuf groupSessionTokenProtobuf = (GroupSessionTokenProtobuf) obj;
            if (hasInvitationData() != groupSessionTokenProtobuf.hasInvitationData()) {
                return false;
            }
            if ((hasInvitationData() && !getInvitationData().equals(groupSessionTokenProtobuf.getInvitationData())) || hasRouteType() != groupSessionTokenProtobuf.hasRouteType()) {
                return false;
            }
            if ((hasRouteType() && this.routeType_ != groupSessionTokenProtobuf.routeType_) || hasDisplayName() != groupSessionTokenProtobuf.hasDisplayName()) {
                return false;
            }
            if ((hasDisplayName() && !getDisplayName().equals(groupSessionTokenProtobuf.getDisplayName())) || hasSessionIdentifier() != groupSessionTokenProtobuf.hasSessionIdentifier()) {
                return false;
            }
            if ((hasSessionIdentifier() && !getSessionIdentifier().equals(groupSessionTokenProtobuf.getSessionIdentifier())) || hasSharedSecret() != groupSessionTokenProtobuf.hasSharedSecret()) {
                return false;
            }
            if ((!hasSharedSecret() || getSharedSecret().equals(groupSessionTokenProtobuf.getSharedSecret())) && hasEquivalentMediaIdentifier() == groupSessionTokenProtobuf.hasEquivalentMediaIdentifier()) {
                return (!hasEquivalentMediaIdentifier() || getEquivalentMediaIdentifier().equals(groupSessionTokenProtobuf.getEquivalentMediaIdentifier())) && this.unknownFields.equals(groupSessionTokenProtobuf.unknownFields);
            }
            return false;
        }

        @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionTokenProtobufOrBuilder
        public String getDisplayName() {
            Object obj = this.displayName_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.displayName_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionTokenProtobufOrBuilder
        public AbstractC17989h getDisplayNameBytes() {
            Object obj = this.displayName_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.displayName_ = hVarM23436g;
            return hVarM23436g;
        }

        @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionTokenProtobufOrBuilder
        public String getEquivalentMediaIdentifier() {
            Object obj = this.equivalentMediaIdentifier_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.equivalentMediaIdentifier_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionTokenProtobufOrBuilder
        public AbstractC17989h getEquivalentMediaIdentifierBytes() {
            Object obj = this.equivalentMediaIdentifier_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.equivalentMediaIdentifier_ = hVarM23436g;
            return hVarM23436g;
        }

        @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionTokenProtobufOrBuilder
        public AbstractC17989h getInvitationData() {
            return this.invitationData_;
        }

        @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17988g0
        public InterfaceC18012s0<GroupSessionTokenProtobuf> getParserForType() {
            return PARSER;
        }

        @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionTokenProtobufOrBuilder
        public GroupSessionRouteType getRouteType() {
            GroupSessionRouteType groupSessionRouteTypeValueOf = GroupSessionRouteType.valueOf(this.routeType_);
            return groupSessionRouteTypeValueOf == null ? GroupSessionRouteType.GroupSessionRouteTypeUnknown : groupSessionRouteTypeValueOf;
        }

        @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
        public int getSerializedSize() {
            int i10 = this.memoizedSize;
            if (i10 != -1) {
                return i10;
            }
            int iM23560c = (this.bitField0_ & 1) != 0 ? AbstractC17995k.m23560c(1, this.invitationData_) : 0;
            if ((this.bitField0_ & 2) != 0) {
                iM23560c += AbstractC17995k.m23563f(2, this.routeType_);
            }
            if ((this.bitField0_ & 4) != 0) {
                iM23560c += AbstractC17945I.computeStringSize(3, this.displayName_);
            }
            if ((this.bitField0_ & 8) != 0) {
                iM23560c += AbstractC17945I.computeStringSize(4, this.sessionIdentifier_);
            }
            if ((this.bitField0_ & 16) != 0) {
                iM23560c += AbstractC17945I.computeStringSize(5, this.sharedSecret_);
            }
            if ((this.bitField0_ & 32) != 0) {
                iM23560c += AbstractC17945I.computeStringSize(6, this.equivalentMediaIdentifier_);
            }
            int serializedSize = this.unknownFields.getSerializedSize() + iM23560c;
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionTokenProtobufOrBuilder
        public String getSessionIdentifier() {
            Object obj = this.sessionIdentifier_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.sessionIdentifier_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionTokenProtobufOrBuilder
        public AbstractC17989h getSessionIdentifierBytes() {
            Object obj = this.sessionIdentifier_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.sessionIdentifier_ = hVarM23436g;
            return hVarM23436g;
        }

        @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionTokenProtobufOrBuilder
        public String getSharedSecret() {
            Object obj = this.sharedSecret_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.sharedSecret_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionTokenProtobufOrBuilder
        public AbstractC17989h getSharedSecretBytes() {
            Object obj = this.sharedSecret_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.sharedSecret_ = hVarM23436g;
            return hVarM23436g;
        }

        @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final C17954M0 getUnknownFields() {
            return this.unknownFields;
        }

        @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionTokenProtobufOrBuilder
        public boolean hasDisplayName() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionTokenProtobufOrBuilder
        public boolean hasEquivalentMediaIdentifier() {
            return (this.bitField0_ & 32) != 0;
        }

        @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionTokenProtobufOrBuilder
        public boolean hasInvitationData() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionTokenProtobufOrBuilder
        public boolean hasRouteType() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionTokenProtobufOrBuilder
        public boolean hasSessionIdentifier() {
            return (this.bitField0_ & 8) != 0;
        }

        @Override // com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionTokenProtobufOrBuilder
        public boolean hasSharedSecret() {
            return (this.bitField0_ & 16) != 0;
        }

        @Override // com.google.protobuf.AbstractC17975a
        public int hashCode() {
            int i10 = this.memoizedHashCode;
            if (i10 != 0) {
                return i10;
            }
            int iHashCode = getDescriptor().hashCode() + 779;
            if (hasInvitationData()) {
                iHashCode = C1894b.m3196a(iHashCode, 37, 1, 53) + getInvitationData().hashCode();
            }
            if (hasRouteType()) {
                iHashCode = C1894b.m3196a(iHashCode, 37, 2, 53) + this.routeType_;
            }
            if (hasDisplayName()) {
                iHashCode = C1894b.m3196a(iHashCode, 37, 3, 53) + getDisplayName().hashCode();
            }
            if (hasSessionIdentifier()) {
                iHashCode = C1894b.m3196a(iHashCode, 37, 4, 53) + getSessionIdentifier().hashCode();
            }
            if (hasSharedSecret()) {
                iHashCode = C1894b.m3196a(iHashCode, 37, 5, 53) + getSharedSecret().hashCode();
            }
            if (hasEquivalentMediaIdentifier()) {
                iHashCode = C1894b.m3196a(iHashCode, 37, 6, 53) + getEquivalentMediaIdentifier().hashCode();
            }
            int iHashCode2 = this.unknownFields.hashCode() + (iHashCode * 29);
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.google.protobuf.AbstractC17945I
        public AbstractC17945I.f internalGetFieldAccessorTable() {
            AbstractC17945I.f fVar = MRGroupSessions.internal_static_GroupSessionTokenProtobuf_fieldAccessorTable;
            fVar.m23256c(GroupSessionTokenProtobuf.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            byte b10 = this.memoizedIsInitialized;
            if (b10 == 1) {
                return true;
            }
            if (b10 == 0) {
                return false;
            }
            if (!hasInvitationData()) {
                this.memoizedIsInitialized = (byte) 0;
                return false;
            }
            if (hasRouteType()) {
                this.memoizedIsInitialized = (byte) 1;
                return true;
            }
            this.memoizedIsInitialized = (byte) 0;
            return false;
        }

        @Override // com.google.protobuf.AbstractC17945I
        public Object newInstance(AbstractC17945I.g gVar) {
            return new GroupSessionTokenProtobuf();
        }

        @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
        public void writeTo(AbstractC17995k abstractC17995k) throws IOException {
            if ((this.bitField0_ & 1) != 0) {
                abstractC17995k.mo23604z(1, this.invitationData_);
            }
            if ((this.bitField0_ & 2) != 0) {
                abstractC17995k.mo23586H(2, this.routeType_);
            }
            if ((this.bitField0_ & 4) != 0) {
                AbstractC17945I.writeString(abstractC17995k, 3, this.displayName_);
            }
            if ((this.bitField0_ & 8) != 0) {
                AbstractC17945I.writeString(abstractC17995k, 4, this.sessionIdentifier_);
            }
            if ((this.bitField0_ & 16) != 0) {
                AbstractC17945I.writeString(abstractC17995k, 5, this.sharedSecret_);
            }
            if ((this.bitField0_ & 32) != 0) {
                AbstractC17945I.writeString(abstractC17995k, 6, this.equivalentMediaIdentifier_);
            }
            this.unknownFields.writeTo(abstractC17995k);
        }

        public /* synthetic */ GroupSessionTokenProtobuf(AbstractC17991i abstractC17991i, C18021x c18021x, int i10) {
            this(abstractC17991i, c18021x);
        }

        public static Builder newBuilder(GroupSessionTokenProtobuf groupSessionTokenProtobuf) {
            return DEFAULT_INSTANCE.toBuilder().mergeFrom(groupSessionTokenProtobuf);
        }

        public static GroupSessionTokenProtobuf parseFrom(ByteBuffer byteBuffer, C18021x c18021x) throws C17951L {
            return PARSER.parseFrom(byteBuffer, c18021x);
        }

        private GroupSessionTokenProtobuf(AbstractC17945I.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static GroupSessionTokenProtobuf parseDelimitedFrom(InputStream inputStream, C18021x c18021x) throws IOException {
            return (GroupSessionTokenProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream, c18021x);
        }

        public static GroupSessionTokenProtobuf parseFrom(AbstractC17989h abstractC17989h) throws C17951L {
            return PARSER.parseFrom(abstractC17989h);
        }

        @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public GroupSessionTokenProtobuf getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
        public Builder toBuilder() {
            int i10 = 0;
            return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
        }

        public static GroupSessionTokenProtobuf parseFrom(AbstractC17989h abstractC17989h, C18021x c18021x) throws C17951L {
            return PARSER.parseFrom(abstractC17989h, c18021x);
        }

        @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
        public Builder newBuilderForType() {
            return newBuilder();
        }

        private GroupSessionTokenProtobuf() {
            this.memoizedIsInitialized = (byte) -1;
            this.invitationData_ = AbstractC17989h.f57332b;
            this.routeType_ = 0;
            this.displayName_ = "";
            this.sessionIdentifier_ = "";
            this.sharedSecret_ = "";
            this.equivalentMediaIdentifier_ = "";
        }

        public static GroupSessionTokenProtobuf parseFrom(byte[] bArr) throws C17951L {
            return PARSER.parseFrom(bArr);
        }

        @Override // com.google.protobuf.AbstractC17945I
        public Builder newBuilderForType(AbstractC17945I.c cVar) {
            return new Builder(cVar, 0);
        }

        public static GroupSessionTokenProtobuf parseFrom(byte[] bArr, C18021x c18021x) throws C17951L {
            return PARSER.parseFrom(bArr, c18021x);
        }

        public static GroupSessionTokenProtobuf parseFrom(InputStream inputStream) throws IOException {
            return (GroupSessionTokenProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream);
        }

        public static GroupSessionTokenProtobuf parseFrom(InputStream inputStream, C18021x c18021x) throws IOException {
            return (GroupSessionTokenProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream, c18021x);
        }

        public static GroupSessionTokenProtobuf parseFrom(AbstractC17991i abstractC17991i) throws IOException {
            return (GroupSessionTokenProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i);
        }

        private GroupSessionTokenProtobuf(AbstractC17991i abstractC17991i, C18021x c18021x) throws C17951L {
            this();
            c18021x.getClass();
            C17954M0 c17954m0 = C17954M0.f57256b;
            C17954M0.a aVar = new C17954M0.a();
            boolean z10 = false;
            while (!z10) {
                try {
                    try {
                        int iMo23461F = abstractC17991i.mo23461F();
                        if (iMo23461F != 0) {
                            if (iMo23461F == 10) {
                                this.bitField0_ |= 1;
                                this.invitationData_ = abstractC17991i.mo23473m();
                            } else if (iMo23461F == 16) {
                                int iMo23475o = abstractC17991i.mo23475o();
                                if (GroupSessionRouteType.valueOf(iMo23475o) == null) {
                                    aVar.m23321h(2, iMo23475o);
                                } else {
                                    this.bitField0_ |= 2;
                                    this.routeType_ = iMo23475o;
                                }
                            } else if (iMo23461F == 26) {
                                AbstractC17989h.h hVarMo23473m = abstractC17991i.mo23473m();
                                this.bitField0_ |= 4;
                                this.displayName_ = hVarMo23473m;
                            } else if (iMo23461F == 34) {
                                AbstractC17989h.h hVarMo23473m2 = abstractC17991i.mo23473m();
                                this.bitField0_ |= 8;
                                this.sessionIdentifier_ = hVarMo23473m2;
                            } else if (iMo23461F == 42) {
                                AbstractC17989h.h hVarMo23473m3 = abstractC17991i.mo23473m();
                                this.bitField0_ |= 16;
                                this.sharedSecret_ = hVarMo23473m3;
                            } else if (iMo23461F != 50) {
                                if (!parseUnknownField(abstractC17991i, aVar, c18021x, iMo23461F)) {
                                }
                            } else {
                                AbstractC17989h.h hVarMo23473m4 = abstractC17991i.mo23473m();
                                this.bitField0_ |= 32;
                                this.equivalentMediaIdentifier_ = hVarMo23473m4;
                            }
                        }
                        z10 = true;
                    } catch (C17951L e10) {
                        e10.f57255a = this;
                        throw e10;
                    } catch (IOException e11) {
                        C17951L c17951l = new C17951L(e11);
                        c17951l.f57255a = this;
                        throw c17951l;
                    }
                } catch (Throwable th2) {
                    this.unknownFields = aVar.build();
                    makeExtensionsImmutable();
                    throw th2;
                }
            }
            this.unknownFields = aVar.build();
            makeExtensionsImmutable();
        }

        public static GroupSessionTokenProtobuf parseFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws IOException {
            return (GroupSessionTokenProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i, c18021x);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface GroupSessionTokenProtobufOrBuilder extends InterfaceC17994j0 {
        /* synthetic */ List findInitializationErrors();

        @Override // com.google.protobuf.InterfaceC17994j0
        /* synthetic */ Map getAllFields();

        @Override // com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ InterfaceC17982d0 getDefaultInstanceForType();

        @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ InterfaceC17988g0 getDefaultInstanceForType();

        @Override // com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ C18007q.b getDescriptorForType();

        String getDisplayName();

        AbstractC17989h getDisplayNameBytes();

        String getEquivalentMediaIdentifier();

        AbstractC17989h getEquivalentMediaIdentifierBytes();

        @Override // com.google.protobuf.InterfaceC17994j0
        /* synthetic */ Object getField(C18007q.g gVar);

        /* synthetic */ String getInitializationErrorString();

        AbstractC17989h getInvitationData();

        /* synthetic */ C18007q.g getOneofFieldDescriptor(C18007q.k kVar);

        /* synthetic */ Object getRepeatedField(C18007q.g gVar, int i10);

        /* synthetic */ int getRepeatedFieldCount(C18007q.g gVar);

        GroupSessionRouteType getRouteType();

        String getSessionIdentifier();

        AbstractC17989h getSessionIdentifierBytes();

        String getSharedSecret();

        AbstractC17989h getSharedSecretBytes();

        @Override // com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ C17954M0 getUnknownFields();

        boolean hasDisplayName();

        boolean hasEquivalentMediaIdentifier();

        @Override // com.google.protobuf.InterfaceC17994j0
        /* synthetic */ boolean hasField(C18007q.g gVar);

        boolean hasInvitationData();

        /* synthetic */ boolean hasOneof(C18007q.k kVar);

        boolean hasRouteType();

        boolean hasSessionIdentifier();

        boolean hasSharedSecret();

        @Override // com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ boolean isInitialized();
    }

    static {
        C18007q.b bVar = getDescriptor().m23975q().get(0);
        internal_static_GroupSessionFastSyncMessageProtobuf_descriptor = bVar;
        f53127x81983097 = new AbstractC17945I.f(bVar, new String[]{"MessageType", "Payload"});
        C18007q.b bVar2 = getDescriptor().m23975q().get(1);
        internal_static_GroupSessionParticipantProtobuf_descriptor = bVar2;
        f53139xfbdc8974 = new AbstractC17945I.f(bVar2, new String[]{"Identifier", "Identity", "Connected", "Guest", "Hidden"});
        C18007q.b bVar3 = getDescriptor().m23975q().get(2);
        f53133xbf73c98d = bVar3;
        f53134x24bb130b = new AbstractC17945I.f(bVar3, new String[]{"ParticipantIdentifier", "Approved"});
        C18007q.b bVar4 = getDescriptor().m23975q().get(3);
        internal_static_GroupSessionRemoveRequestProtobuf_descriptor = bVar4;
        f53140xae296bc = new AbstractC17945I.f(bVar4, new String[]{"ParticipantIdentifier"});
        C18007q.b bVar5 = getDescriptor().m23975q().get(4);
        f53136xa3587edd = bVar5;
        f53137x9c7d785b = new AbstractC17945I.f(bVar5, new String[]{"Signature"});
        C18007q.b bVar6 = getDescriptor().m23975q().get(5);
        internal_static_GroupSessionMemberSyncMessageProtobuf_descriptor = bVar6;
        f53138x4e1cfad5 = new AbstractC17945I.f(bVar6, new String[]{"Participants", "Members", "PendingParticipants"});
        C18007q.b bVar7 = getDescriptor().m23975q().get(6);
        f53128x3e7253f7 = bVar7;
        f53129xde59375 = new AbstractC17945I.f(bVar7, new String[]{"Identity"});
        C18007q.b bVar8 = getDescriptor().m23975q().get(7);
        f53130x2a1995ab = bVar8;
        f53131x2d9e129 = new AbstractC17945I.f(bVar8, new String[]{"LocalParticipant", "LeaderParticipant"});
        C18007q.b bVar9 = getDescriptor().m23975q().get(8);
        internal_static_GroupSessionErrorReplyMessageProtobuf_descriptor = bVar9;
        f53126x85997902 = new AbstractC17945I.f(bVar9, new String[]{"ErrorMessage"});
        C18007q.b bVar10 = getDescriptor().m23975q().get(9);
        internal_static_GroupSessionJoinRequestProtobuf_descriptor = bVar10;
        f53132x40f1db62 = new AbstractC17945I.f(bVar10, new String[]{"Identity", "OobKeys", "Identifier"});
        C18007q.b bVar11 = getDescriptor().m23975q().get(10);
        internal_static_GroupSessionJoinResponseProtobuf_descriptor = bVar11;
        f53135xb004dd0 = new AbstractC17945I.f(bVar11, new String[]{"PublicSigningKeyData"});
        C18007q.b bVar12 = getDescriptor().m23975q().get(11);
        internal_static_GroupSessionInfoProtobuf_descriptor = bVar12;
        internal_static_GroupSessionInfoProtobuf_fieldAccessorTable = new AbstractC17945I.f(bVar12, new String[]{"Identifier", "HostDisplayName", "RouteType", "Hosted", "EquivalentMediaIdentifier"});
        C18007q.b bVar13 = getDescriptor().m23975q().get(12);
        internal_static_GroupSessionTokenProtobuf_descriptor = bVar13;
        internal_static_GroupSessionTokenProtobuf_fieldAccessorTable = new AbstractC17945I.f(bVar13, new String[]{"InvitationData", "RouteType", "DisplayName", "SessionIdentifier", "SharedSecret", "EquivalentMediaIdentifier"});
        MRUserIdentity.getDescriptor();
    }

    private MRGroupSessions() {
    }

    public static C18007q.h getDescriptor() {
        return descriptor;
    }

    public static void registerAllExtensions(C18021x c18021x) {
    }

    public static void registerAllExtensions(C18017v c18017v) {
        registerAllExtensions((C18021x) c18017v);
    }
}
