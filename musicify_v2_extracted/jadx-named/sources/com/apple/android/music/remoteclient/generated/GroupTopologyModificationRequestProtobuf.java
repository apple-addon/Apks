package com.apple.android.music.remoteclient.generated;

import com.google.protobuf.AbstractC17945I;
import com.google.protobuf.AbstractC17975a;
import com.google.protobuf.AbstractC17977b;
import com.google.protobuf.AbstractC17979c;
import com.google.protobuf.AbstractC17989h;
import com.google.protobuf.AbstractC17991i;
import com.google.protobuf.AbstractC17995k;
import com.google.protobuf.C17934C0;
import com.google.protobuf.C17949K;
import com.google.protobuf.C17950K0;
import com.google.protobuf.C17951L;
import com.google.protobuf.C17954M0;
import com.google.protobuf.C17959P;
import com.google.protobuf.C18007q;
import com.google.protobuf.C18021x;
import com.google.protobuf.InterfaceC17961Q;
import com.google.protobuf.InterfaceC17982d0;
import com.google.protobuf.InterfaceC18012s0;
import com.google.protobuf.InterfaceC18020w0;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;
import p155H4.C1894b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class GroupTopologyModificationRequestProtobuf extends AbstractC17945I implements GroupTopologyModificationRequestProtobufOrBuilder {
    public static final int DETAILS_FIELD_NUMBER = 1;
    public static final int FADEAUDIO_FIELD_NUMBER = 4;
    public static final int MUTEUNTILFINISHED_FIELD_NUMBER = 8;
    public static final int OUTPUTDEVICEUIDS_FIELD_NUMBER = 3;
    public static final int PASSWORD_FIELD_NUMBER = 5;
    public static final int SHOULDNOTPAUSEIFLASTDEVICEREMOVED_FIELD_NUMBER = 7;
    public static final int SUPPRESSERRORDIALOG_FIELD_NUMBER = 6;
    public static final int TYPE_FIELD_NUMBER = 2;
    private static final long serialVersionUID = 0;
    private int bitField0_;
    private RequestDetailsProtobuf details_;
    private boolean fadeAudio_;
    private byte memoizedIsInitialized;
    private boolean muteUntilFinished_;
    private InterfaceC17961Q outputDeviceUIDs_;
    private volatile Object password_;
    private boolean shouldNotPauseIfLastDeviceRemoved_;
    private boolean suppressErrorDialog_;
    private int type_;
    private static final GroupTopologyModificationRequestProtobuf DEFAULT_INSTANCE = new GroupTopologyModificationRequestProtobuf();

    @Deprecated
    public static final InterfaceC18012s0<GroupTopologyModificationRequestProtobuf> PARSER = new AbstractC17979c<GroupTopologyModificationRequestProtobuf>() { // from class: com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.1
        @Override // com.google.protobuf.InterfaceC18012s0
        public GroupTopologyModificationRequestProtobuf parsePartialFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws C17951L {
            Builder builderNewBuilder = GroupTopologyModificationRequestProtobuf.newBuilder();
            try {
                builderNewBuilder.mergeFrom(abstractC17991i, c18021x);
                return builderNewBuilder.buildPartial();
            } catch (C17950K0 e10) {
                C17951L c17951lM23282a = e10.m23282a();
                c17951lM23282a.f57255a = builderNewBuilder.buildPartial();
                throw c17951lM23282a;
            } catch (C17951L e11) {
                e11.f57255a = builderNewBuilder.buildPartial();
                throw e11;
            } catch (IOException e12) {
                C17951L c17951l = new C17951L(e12);
                c17951l.f57255a = builderNewBuilder.buildPartial();
                throw c17951l;
            }
        }
    };

    /* JADX INFO: compiled from: MusicApp */
    public static final class Builder extends AbstractC17945I.b<Builder> implements GroupTopologyModificationRequestProtobufOrBuilder {
        private int bitField0_;
        private C17934C0<RequestDetailsProtobuf, RequestDetailsProtobuf.Builder, RequestDetailsProtobufOrBuilder> detailsBuilder_;
        private RequestDetailsProtobuf details_;
        private boolean fadeAudio_;
        private boolean muteUntilFinished_;
        private InterfaceC17961Q outputDeviceUIDs_;
        private Object password_;
        private boolean shouldNotPauseIfLastDeviceRemoved_;
        private boolean suppressErrorDialog_;
        private int type_;

        public /* synthetic */ Builder(int i10) {
            this();
        }

        private void buildPartial0(GroupTopologyModificationRequestProtobuf groupTopologyModificationRequestProtobuf) {
            int i10;
            int i11 = this.bitField0_;
            if ((i11 & 1) != 0) {
                C17934C0<RequestDetailsProtobuf, RequestDetailsProtobuf.Builder, RequestDetailsProtobufOrBuilder> c17934c0 = this.detailsBuilder_;
                groupTopologyModificationRequestProtobuf.details_ = c17934c0 == null ? this.details_ : (RequestDetailsProtobuf) c17934c0.m23146b();
                i10 = 1;
            } else {
                i10 = 0;
            }
            if ((i11 & 2) != 0) {
                groupTopologyModificationRequestProtobuf.type_ = this.type_;
                i10 |= 2;
            }
            if ((i11 & 8) != 0) {
                groupTopologyModificationRequestProtobuf.fadeAudio_ = this.fadeAudio_;
                i10 |= 4;
            }
            if ((i11 & 16) != 0) {
                groupTopologyModificationRequestProtobuf.password_ = this.password_;
                i10 |= 8;
            }
            if ((i11 & 32) != 0) {
                groupTopologyModificationRequestProtobuf.suppressErrorDialog_ = this.suppressErrorDialog_;
                i10 |= 16;
            }
            if ((i11 & 64) != 0) {
                groupTopologyModificationRequestProtobuf.shouldNotPauseIfLastDeviceRemoved_ = this.shouldNotPauseIfLastDeviceRemoved_;
                i10 |= 32;
            }
            if ((i11 & 128) != 0) {
                groupTopologyModificationRequestProtobuf.muteUntilFinished_ = this.muteUntilFinished_;
                i10 |= 64;
            }
            groupTopologyModificationRequestProtobuf.bitField0_ |= i10;
        }

        private void buildPartialRepeatedFields(GroupTopologyModificationRequestProtobuf groupTopologyModificationRequestProtobuf) {
            if ((this.bitField0_ & 4) != 0) {
                this.outputDeviceUIDs_ = this.outputDeviceUIDs_.mo23338o();
                this.bitField0_ &= -5;
            }
            groupTopologyModificationRequestProtobuf.outputDeviceUIDs_ = this.outputDeviceUIDs_;
        }

        private void ensureOutputDeviceUIDsIsMutable() {
            if ((this.bitField0_ & 4) == 0) {
                this.outputDeviceUIDs_ = new C17959P(this.outputDeviceUIDs_);
                this.bitField0_ |= 4;
            }
        }

        public static final C18007q.b getDescriptor() {
            return MRRequestDetailsProto.f49651x57981f4f;
        }

        private C17934C0<RequestDetailsProtobuf, RequestDetailsProtobuf.Builder, RequestDetailsProtobufOrBuilder> getDetailsFieldBuilder() {
            if (this.detailsBuilder_ == null) {
                this.detailsBuilder_ = new C17934C0<>(getDetails(), getParentForChildren(), isClean());
                this.details_ = null;
            }
            return this.detailsBuilder_;
        }

        private void maybeForceBuilderInitialization() {
            if (AbstractC17945I.alwaysUseFieldBuilders) {
                getDetailsFieldBuilder();
            }
        }

        public Builder addAllOutputDeviceUIDs(Iterable<String> iterable) {
            ensureOutputDeviceUIDsIsMutable();
            AbstractC17977b.a.addAll((Iterable) iterable, (List) this.outputDeviceUIDs_);
            onChanged();
            return this;
        }

        public Builder addOutputDeviceUIDs(String str) {
            str.getClass();
            ensureOutputDeviceUIDsIsMutable();
            this.outputDeviceUIDs_.add(str);
            onChanged();
            return this;
        }

        public Builder addOutputDeviceUIDsBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            ensureOutputDeviceUIDsIsMutable();
            this.outputDeviceUIDs_.mo23336G(abstractC17989h);
            onChanged();
            return this;
        }

        public Builder clearDetails() {
            this.bitField0_ &= -2;
            this.details_ = null;
            C17934C0<RequestDetailsProtobuf, RequestDetailsProtobuf.Builder, RequestDetailsProtobufOrBuilder> c17934c0 = this.detailsBuilder_;
            if (c17934c0 != null) {
                c17934c0.f57109a = null;
                this.detailsBuilder_ = null;
            }
            onChanged();
            return this;
        }

        public Builder clearFadeAudio() {
            this.bitField0_ &= -9;
            this.fadeAudio_ = false;
            onChanged();
            return this;
        }

        public Builder clearMuteUntilFinished() {
            this.bitField0_ &= -129;
            this.muteUntilFinished_ = false;
            onChanged();
            return this;
        }

        public Builder clearOutputDeviceUIDs() {
            this.outputDeviceUIDs_ = C17959P.f57279c;
            this.bitField0_ &= -5;
            onChanged();
            return this;
        }

        public Builder clearPassword() {
            this.password_ = GroupTopologyModificationRequestProtobuf.getDefaultInstance().getPassword();
            this.bitField0_ &= -17;
            onChanged();
            return this;
        }

        public Builder clearShouldNotPauseIfLastDeviceRemoved() {
            this.bitField0_ &= -65;
            this.shouldNotPauseIfLastDeviceRemoved_ = false;
            onChanged();
            return this;
        }

        public Builder clearSuppressErrorDialog() {
            this.bitField0_ &= -33;
            this.suppressErrorDialog_ = false;
            onChanged();
            return this;
        }

        public Builder clearType() {
            this.bitField0_ &= -3;
            this.type_ = 0;
            onChanged();
            return this;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public C18007q.b getDescriptorForType() {
            return MRRequestDetailsProto.f49651x57981f4f;
        }

        @Override // com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobufOrBuilder
        public RequestDetailsProtobuf getDetails() {
            C17934C0<RequestDetailsProtobuf, RequestDetailsProtobuf.Builder, RequestDetailsProtobufOrBuilder> c17934c0 = this.detailsBuilder_;
            if (c17934c0 != null) {
                return (RequestDetailsProtobuf) c17934c0.m23149e();
            }
            RequestDetailsProtobuf requestDetailsProtobuf = this.details_;
            return requestDetailsProtobuf == null ? RequestDetailsProtobuf.getDefaultInstance() : requestDetailsProtobuf;
        }

        public RequestDetailsProtobuf.Builder getDetailsBuilder() {
            this.bitField0_ |= 1;
            onChanged();
            return (RequestDetailsProtobuf.Builder) getDetailsFieldBuilder().m23148d();
        }

        @Override // com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobufOrBuilder
        public RequestDetailsProtobufOrBuilder getDetailsOrBuilder() {
            C17934C0<RequestDetailsProtobuf, RequestDetailsProtobuf.Builder, RequestDetailsProtobufOrBuilder> c17934c0 = this.detailsBuilder_;
            if (c17934c0 != null) {
                return (RequestDetailsProtobufOrBuilder) c17934c0.m23150f();
            }
            RequestDetailsProtobuf requestDetailsProtobuf = this.details_;
            return requestDetailsProtobuf == null ? RequestDetailsProtobuf.getDefaultInstance() : requestDetailsProtobuf;
        }

        @Override // com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobufOrBuilder
        public boolean getFadeAudio() {
            return this.fadeAudio_;
        }

        @Override // com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobufOrBuilder
        public boolean getMuteUntilFinished() {
            return this.muteUntilFinished_;
        }

        @Override // com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobufOrBuilder
        public String getOutputDeviceUIDs(int i10) {
            return this.outputDeviceUIDs_.get(i10);
        }

        @Override // com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobufOrBuilder
        public AbstractC17989h getOutputDeviceUIDsBytes(int i10) {
            return this.outputDeviceUIDs_.mo23339t(i10);
        }

        @Override // com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobufOrBuilder
        public int getOutputDeviceUIDsCount() {
            return this.outputDeviceUIDs_.size();
        }

        @Override // com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobufOrBuilder
        public String getPassword() {
            Object obj = this.password_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.password_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobufOrBuilder
        public AbstractC17989h getPasswordBytes() {
            Object obj = this.password_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.password_ = hVarM23436g;
            return hVarM23436g;
        }

        @Override // com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobufOrBuilder
        public boolean getShouldNotPauseIfLastDeviceRemoved() {
            return this.shouldNotPauseIfLastDeviceRemoved_;
        }

        @Override // com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobufOrBuilder
        public boolean getSuppressErrorDialog() {
            return this.suppressErrorDialog_;
        }

        @Override // com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobufOrBuilder
        public GroupTopologyModificationRequestType getType() {
            GroupTopologyModificationRequestType groupTopologyModificationRequestTypeForNumber = GroupTopologyModificationRequestType.forNumber(this.type_);
            return groupTopologyModificationRequestTypeForNumber == null ? GroupTopologyModificationRequestType.Unknown : groupTopologyModificationRequestTypeForNumber;
        }

        @Override // com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobufOrBuilder
        public boolean hasDetails() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobufOrBuilder
        public boolean hasFadeAudio() {
            return (this.bitField0_ & 8) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobufOrBuilder
        public boolean hasMuteUntilFinished() {
            return (this.bitField0_ & 128) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobufOrBuilder
        public boolean hasPassword() {
            return (this.bitField0_ & 16) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobufOrBuilder
        public boolean hasShouldNotPauseIfLastDeviceRemoved() {
            return (this.bitField0_ & 64) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobufOrBuilder
        public boolean hasSuppressErrorDialog() {
            return (this.bitField0_ & 32) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobufOrBuilder
        public boolean hasType() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.google.protobuf.AbstractC17945I.b
        public AbstractC17945I.f internalGetFieldAccessorTable() {
            AbstractC17945I.f fVar = MRRequestDetailsProto.f49652x6d9686cd;
            fVar.m23256c(GroupTopologyModificationRequestProtobuf.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder mergeDetails(RequestDetailsProtobuf requestDetailsProtobuf) {
            RequestDetailsProtobuf requestDetailsProtobuf2;
            C17934C0<RequestDetailsProtobuf, RequestDetailsProtobuf.Builder, RequestDetailsProtobufOrBuilder> c17934c0 = this.detailsBuilder_;
            if (c17934c0 != null) {
                c17934c0.m23151g(requestDetailsProtobuf);
            } else if ((this.bitField0_ & 1) == 0 || (requestDetailsProtobuf2 = this.details_) == null || requestDetailsProtobuf2 == RequestDetailsProtobuf.getDefaultInstance()) {
                this.details_ = requestDetailsProtobuf;
            } else {
                getDetailsBuilder().mergeFrom(requestDetailsProtobuf);
            }
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        public Builder setDetails(RequestDetailsProtobuf requestDetailsProtobuf) {
            C17934C0<RequestDetailsProtobuf, RequestDetailsProtobuf.Builder, RequestDetailsProtobufOrBuilder> c17934c0 = this.detailsBuilder_;
            if (c17934c0 == null) {
                requestDetailsProtobuf.getClass();
                this.details_ = requestDetailsProtobuf;
            } else {
                c17934c0.m23153i(requestDetailsProtobuf);
            }
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        public Builder setFadeAudio(boolean z10) {
            this.fadeAudio_ = z10;
            this.bitField0_ |= 8;
            onChanged();
            return this;
        }

        public Builder setMuteUntilFinished(boolean z10) {
            this.muteUntilFinished_ = z10;
            this.bitField0_ |= 128;
            onChanged();
            return this;
        }

        public Builder setOutputDeviceUIDs(int i10, String str) {
            str.getClass();
            ensureOutputDeviceUIDsIsMutable();
            this.outputDeviceUIDs_.set(i10, str);
            onChanged();
            return this;
        }

        public Builder setPassword(String str) {
            str.getClass();
            this.password_ = str;
            this.bitField0_ |= 16;
            onChanged();
            return this;
        }

        public Builder setPasswordBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.password_ = abstractC17989h;
            this.bitField0_ |= 16;
            onChanged();
            return this;
        }

        public Builder setShouldNotPauseIfLastDeviceRemoved(boolean z10) {
            this.shouldNotPauseIfLastDeviceRemoved_ = z10;
            this.bitField0_ |= 64;
            onChanged();
            return this;
        }

        public Builder setSuppressErrorDialog(boolean z10) {
            this.suppressErrorDialog_ = z10;
            this.bitField0_ |= 32;
            onChanged();
            return this;
        }

        public Builder setType(GroupTopologyModificationRequestType groupTopologyModificationRequestType) {
            groupTopologyModificationRequestType.getClass();
            this.bitField0_ |= 2;
            this.type_ = groupTopologyModificationRequestType.getNumber();
            onChanged();
            return this;
        }

        public /* synthetic */ Builder(AbstractC17945I.c cVar, int i10) {
            this(cVar);
        }

        @Override // com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobufOrBuilder
        public InterfaceC18020w0 getOutputDeviceUIDsList() {
            return this.outputDeviceUIDs_.mo23338o();
        }

        private Builder() {
            this.type_ = 0;
            this.outputDeviceUIDs_ = C17959P.f57279c;
            this.password_ = "";
            maybeForceBuilderInitialization();
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
        public Builder addRepeatedField(C18007q.g gVar, Object obj) {
            return (Builder) super.addRepeatedField(gVar, obj);
        }

        @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
        public GroupTopologyModificationRequestProtobuf build() {
            GroupTopologyModificationRequestProtobuf groupTopologyModificationRequestProtobufBuildPartial = buildPartial();
            if (groupTopologyModificationRequestProtobufBuildPartial.isInitialized()) {
                return groupTopologyModificationRequestProtobufBuildPartial;
            }
            throw AbstractC17975a.a.newUninitializedMessageException((InterfaceC17982d0) groupTopologyModificationRequestProtobufBuildPartial);
        }

        @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
        public GroupTopologyModificationRequestProtobuf buildPartial() {
            GroupTopologyModificationRequestProtobuf groupTopologyModificationRequestProtobuf = new GroupTopologyModificationRequestProtobuf(this);
            buildPartialRepeatedFields(groupTopologyModificationRequestProtobuf);
            if (this.bitField0_ != 0) {
                buildPartial0(groupTopologyModificationRequestProtobuf);
            }
            onBuilt();
            return groupTopologyModificationRequestProtobuf;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
        public Builder clearField(C18007q.g gVar) {
            return (Builder) super.clearField(gVar);
        }

        @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public GroupTopologyModificationRequestProtobuf getDefaultInstanceForType() {
            return GroupTopologyModificationRequestProtobuf.getDefaultInstance();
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
            this.bitField0_ = 0;
            this.details_ = null;
            C17934C0<RequestDetailsProtobuf, RequestDetailsProtobuf.Builder, RequestDetailsProtobufOrBuilder> c17934c0 = this.detailsBuilder_;
            if (c17934c0 != null) {
                c17934c0.f57109a = null;
                this.detailsBuilder_ = null;
            }
            this.type_ = 0;
            this.outputDeviceUIDs_ = C17959P.f57279c;
            this.bitField0_ = 0;
            this.fadeAudio_ = false;
            this.password_ = "";
            this.suppressErrorDialog_ = false;
            this.shouldNotPauseIfLastDeviceRemoved_ = false;
            this.muteUntilFinished_ = false;
            return this;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a, com.google.protobuf.AbstractC17977b.a
        /* JADX INFO: renamed from: clone */
        public Builder mo32334clone() {
            return (Builder) super.mo32334clone();
        }

        @Override // com.google.protobuf.AbstractC17975a.a, com.google.protobuf.InterfaceC17982d0.a
        public Builder mergeFrom(InterfaceC17982d0 interfaceC17982d0) {
            if (interfaceC17982d0 instanceof GroupTopologyModificationRequestProtobuf) {
                return mergeFrom((GroupTopologyModificationRequestProtobuf) interfaceC17982d0);
            }
            super.mergeFrom(interfaceC17982d0);
            return this;
        }

        public Builder setDetails(RequestDetailsProtobuf.Builder builder) {
            C17934C0<RequestDetailsProtobuf, RequestDetailsProtobuf.Builder, RequestDetailsProtobufOrBuilder> c17934c0 = this.detailsBuilder_;
            if (c17934c0 == null) {
                this.details_ = builder.build();
            } else {
                c17934c0.m23153i(builder.build());
            }
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        private Builder(AbstractC17945I.c cVar) {
            super(cVar);
            this.type_ = 0;
            this.outputDeviceUIDs_ = C17959P.f57279c;
            this.password_ = "";
            maybeForceBuilderInitialization();
        }

        public Builder mergeFrom(GroupTopologyModificationRequestProtobuf groupTopologyModificationRequestProtobuf) {
            if (groupTopologyModificationRequestProtobuf == GroupTopologyModificationRequestProtobuf.getDefaultInstance()) {
                return this;
            }
            if (groupTopologyModificationRequestProtobuf.hasDetails()) {
                mergeDetails(groupTopologyModificationRequestProtobuf.getDetails());
            }
            if (groupTopologyModificationRequestProtobuf.hasType()) {
                setType(groupTopologyModificationRequestProtobuf.getType());
            }
            if (!groupTopologyModificationRequestProtobuf.outputDeviceUIDs_.isEmpty()) {
                if (this.outputDeviceUIDs_.isEmpty()) {
                    this.outputDeviceUIDs_ = groupTopologyModificationRequestProtobuf.outputDeviceUIDs_;
                    this.bitField0_ &= -5;
                } else {
                    ensureOutputDeviceUIDsIsMutable();
                    this.outputDeviceUIDs_.addAll(groupTopologyModificationRequestProtobuf.outputDeviceUIDs_);
                }
                onChanged();
            }
            if (groupTopologyModificationRequestProtobuf.hasFadeAudio()) {
                setFadeAudio(groupTopologyModificationRequestProtobuf.getFadeAudio());
            }
            if (groupTopologyModificationRequestProtobuf.hasPassword()) {
                this.password_ = groupTopologyModificationRequestProtobuf.password_;
                this.bitField0_ |= 16;
                onChanged();
            }
            if (groupTopologyModificationRequestProtobuf.hasSuppressErrorDialog()) {
                setSuppressErrorDialog(groupTopologyModificationRequestProtobuf.getSuppressErrorDialog());
            }
            if (groupTopologyModificationRequestProtobuf.hasShouldNotPauseIfLastDeviceRemoved()) {
                setShouldNotPauseIfLastDeviceRemoved(groupTopologyModificationRequestProtobuf.getShouldNotPauseIfLastDeviceRemoved());
            }
            if (groupTopologyModificationRequestProtobuf.hasMuteUntilFinished()) {
                setMuteUntilFinished(groupTopologyModificationRequestProtobuf.getMuteUntilFinished());
            }
            mo32335mergeUnknownFields(groupTopologyModificationRequestProtobuf.getUnknownFields());
            onChanged();
            return this;
        }

        @Override // com.google.protobuf.AbstractC17975a.a, com.google.protobuf.AbstractC17977b.a, com.google.protobuf.InterfaceC17988g0.a
        public Builder mergeFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws IOException {
            c18021x.getClass();
            boolean z10 = false;
            while (!z10) {
                try {
                    try {
                        int iMo23461F = abstractC17991i.mo23461F();
                        if (iMo23461F != 0) {
                            if (iMo23461F == 10) {
                                abstractC17991i.mo23483w(getDetailsFieldBuilder().m23148d(), c18021x);
                                this.bitField0_ |= 1;
                            } else if (iMo23461F == 16) {
                                int iMo23475o = abstractC17991i.mo23475o();
                                if (GroupTopologyModificationRequestType.forNumber(iMo23475o) == null) {
                                    mergeUnknownVarintField(2, iMo23475o);
                                } else {
                                    this.type_ = iMo23475o;
                                    this.bitField0_ |= 2;
                                }
                            } else if (iMo23461F == 26) {
                                AbstractC17989h.h hVarMo23473m = abstractC17991i.mo23473m();
                                ensureOutputDeviceUIDsIsMutable();
                                this.outputDeviceUIDs_.mo23336G(hVarMo23473m);
                            } else if (iMo23461F == 32) {
                                this.fadeAudio_ = abstractC17991i.mo23472l();
                                this.bitField0_ |= 8;
                            } else if (iMo23461F == 42) {
                                this.password_ = abstractC17991i.mo23473m();
                                this.bitField0_ |= 16;
                            } else if (iMo23461F == 48) {
                                this.suppressErrorDialog_ = abstractC17991i.mo23472l();
                                this.bitField0_ |= 32;
                            } else if (iMo23461F == 56) {
                                this.shouldNotPauseIfLastDeviceRemoved_ = abstractC17991i.mo23472l();
                                this.bitField0_ |= 64;
                            } else if (iMo23461F != 64) {
                                if (!super.parseUnknownField(abstractC17991i, c18021x, iMo23461F)) {
                                }
                            } else {
                                this.muteUntilFinished_ = abstractC17991i.mo23472l();
                                this.bitField0_ |= 128;
                            }
                        }
                        z10 = true;
                    } catch (C17951L e10) {
                        throw e10.m23291i();
                    }
                } catch (Throwable th2) {
                    onChanged();
                    throw th2;
                }
            }
            onChanged();
            return this;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public enum GroupTopologyModificationRequestType implements C17949K.c {
        Unknown(0),
        Add(1),
        Remove(2),
        Set(3);

        public static final int Add_VALUE = 1;
        public static final int Remove_VALUE = 2;
        public static final int Set_VALUE = 3;
        public static final int Unknown_VALUE = 0;
        private final int value;
        private static final C17949K.d<GroupTopologyModificationRequestType> internalValueMap = new C17949K.d<GroupTopologyModificationRequestType>() { // from class: com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.GroupTopologyModificationRequestType.1
            /* JADX INFO: renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public GroupTopologyModificationRequestType m32381findValueByNumber(int i10) {
                return GroupTopologyModificationRequestType.forNumber(i10);
            }
        };
        private static final GroupTopologyModificationRequestType[] VALUES = values();

        GroupTopologyModificationRequestType(int i10) {
            this.value = i10;
        }

        public static GroupTopologyModificationRequestType forNumber(int i10) {
            if (i10 == 0) {
                return Unknown;
            }
            if (i10 == 1) {
                return Add;
            }
            if (i10 == 2) {
                return Remove;
            }
            if (i10 != 3) {
                return null;
            }
            return Set;
        }

        public static final C18007q.e getDescriptor() {
            return GroupTopologyModificationRequestProtobuf.getDescriptor().m23947r().get(0);
        }

        public static C17949K.d<GroupTopologyModificationRequestType> internalGetValueMap() {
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
        public static GroupTopologyModificationRequestType valueOf(int i10) {
            return forNumber(i10);
        }

        public static GroupTopologyModificationRequestType valueOf(C18007q.f fVar) {
            if (fVar.f57912d == getDescriptor()) {
                return VALUES[fVar.f57909a];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }
    }

    public /* synthetic */ GroupTopologyModificationRequestProtobuf(Builder builder) {
        this((AbstractC17945I.b<?>) builder);
    }

    public static GroupTopologyModificationRequestProtobuf getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final C18007q.b getDescriptor() {
        return MRRequestDetailsProto.f49651x57981f4f;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static GroupTopologyModificationRequestProtobuf parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (GroupTopologyModificationRequestProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static GroupTopologyModificationRequestProtobuf parseFrom(ByteBuffer byteBuffer) throws C17951L {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InterfaceC18012s0<GroupTopologyModificationRequestProtobuf> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC17975a
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GroupTopologyModificationRequestProtobuf)) {
            return super.equals(obj);
        }
        GroupTopologyModificationRequestProtobuf groupTopologyModificationRequestProtobuf = (GroupTopologyModificationRequestProtobuf) obj;
        if (hasDetails() != groupTopologyModificationRequestProtobuf.hasDetails()) {
            return false;
        }
        if ((hasDetails() && !getDetails().equals(groupTopologyModificationRequestProtobuf.getDetails())) || hasType() != groupTopologyModificationRequestProtobuf.hasType()) {
            return false;
        }
        if ((hasType() && this.type_ != groupTopologyModificationRequestProtobuf.type_) || !getOutputDeviceUIDsList().equals(groupTopologyModificationRequestProtobuf.getOutputDeviceUIDsList()) || hasFadeAudio() != groupTopologyModificationRequestProtobuf.hasFadeAudio()) {
            return false;
        }
        if ((hasFadeAudio() && getFadeAudio() != groupTopologyModificationRequestProtobuf.getFadeAudio()) || hasPassword() != groupTopologyModificationRequestProtobuf.hasPassword()) {
            return false;
        }
        if ((hasPassword() && !getPassword().equals(groupTopologyModificationRequestProtobuf.getPassword())) || hasSuppressErrorDialog() != groupTopologyModificationRequestProtobuf.hasSuppressErrorDialog()) {
            return false;
        }
        if ((hasSuppressErrorDialog() && getSuppressErrorDialog() != groupTopologyModificationRequestProtobuf.getSuppressErrorDialog()) || hasShouldNotPauseIfLastDeviceRemoved() != groupTopologyModificationRequestProtobuf.hasShouldNotPauseIfLastDeviceRemoved()) {
            return false;
        }
        if ((!hasShouldNotPauseIfLastDeviceRemoved() || getShouldNotPauseIfLastDeviceRemoved() == groupTopologyModificationRequestProtobuf.getShouldNotPauseIfLastDeviceRemoved()) && hasMuteUntilFinished() == groupTopologyModificationRequestProtobuf.hasMuteUntilFinished()) {
            return (!hasMuteUntilFinished() || getMuteUntilFinished() == groupTopologyModificationRequestProtobuf.getMuteUntilFinished()) && getUnknownFields().equals(groupTopologyModificationRequestProtobuf.getUnknownFields());
        }
        return false;
    }

    @Override // com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobufOrBuilder
    public RequestDetailsProtobuf getDetails() {
        RequestDetailsProtobuf requestDetailsProtobuf = this.details_;
        return requestDetailsProtobuf == null ? RequestDetailsProtobuf.getDefaultInstance() : requestDetailsProtobuf;
    }

    @Override // com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobufOrBuilder
    public RequestDetailsProtobufOrBuilder getDetailsOrBuilder() {
        RequestDetailsProtobuf requestDetailsProtobuf = this.details_;
        return requestDetailsProtobuf == null ? RequestDetailsProtobuf.getDefaultInstance() : requestDetailsProtobuf;
    }

    @Override // com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobufOrBuilder
    public boolean getFadeAudio() {
        return this.fadeAudio_;
    }

    @Override // com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobufOrBuilder
    public boolean getMuteUntilFinished() {
        return this.muteUntilFinished_;
    }

    @Override // com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobufOrBuilder
    public String getOutputDeviceUIDs(int i10) {
        return this.outputDeviceUIDs_.get(i10);
    }

    @Override // com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobufOrBuilder
    public AbstractC17989h getOutputDeviceUIDsBytes(int i10) {
        return this.outputDeviceUIDs_.mo23339t(i10);
    }

    @Override // com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobufOrBuilder
    public int getOutputDeviceUIDsCount() {
        return this.outputDeviceUIDs_.size();
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17988g0
    public InterfaceC18012s0<GroupTopologyModificationRequestProtobuf> getParserForType() {
        return PARSER;
    }

    @Override // com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobufOrBuilder
    public String getPassword() {
        Object obj = this.password_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
        abstractC17989h.getClass();
        String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
        if (abstractC17989h.mo23444r()) {
            this.password_ = strM23438B;
        }
        return strM23438B;
    }

    @Override // com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobufOrBuilder
    public AbstractC17989h getPasswordBytes() {
        Object obj = this.password_;
        if (!(obj instanceof String)) {
            return (AbstractC17989h) obj;
        }
        AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
        this.password_ = hVarM23436g;
        return hVarM23436g;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
    public int getSerializedSize() {
        int i10 = this.memoizedSize;
        if (i10 != -1) {
            return i10;
        }
        int iM23572o = (this.bitField0_ & 1) != 0 ? AbstractC17995k.m23572o(1, getDetails()) : 0;
        if ((this.bitField0_ & 2) != 0) {
            iM23572o += AbstractC17995k.m23563f(2, this.type_);
        }
        int iComputeStringSizeNoTag = 0;
        for (int i11 = 0; i11 < this.outputDeviceUIDs_.size(); i11++) {
            iComputeStringSizeNoTag += AbstractC17945I.computeStringSizeNoTag(this.outputDeviceUIDs_.mo23335C(i11));
        }
        int size = getOutputDeviceUIDsList().size() + iM23572o + iComputeStringSizeNoTag;
        if ((this.bitField0_ & 4) != 0) {
            size += AbstractC17995k.m23559b(4);
        }
        if ((this.bitField0_ & 8) != 0) {
            size += AbstractC17945I.computeStringSize(5, this.password_);
        }
        if ((this.bitField0_ & 16) != 0) {
            size += AbstractC17995k.m23559b(6);
        }
        if ((this.bitField0_ & 32) != 0) {
            size += AbstractC17995k.m23559b(7);
        }
        if ((this.bitField0_ & 64) != 0) {
            size += AbstractC17995k.m23559b(8);
        }
        int serializedSize = getUnknownFields().getSerializedSize() + size;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobufOrBuilder
    public boolean getShouldNotPauseIfLastDeviceRemoved() {
        return this.shouldNotPauseIfLastDeviceRemoved_;
    }

    @Override // com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobufOrBuilder
    public boolean getSuppressErrorDialog() {
        return this.suppressErrorDialog_;
    }

    @Override // com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobufOrBuilder
    public GroupTopologyModificationRequestType getType() {
        GroupTopologyModificationRequestType groupTopologyModificationRequestTypeForNumber = GroupTopologyModificationRequestType.forNumber(this.type_);
        return groupTopologyModificationRequestTypeForNumber == null ? GroupTopologyModificationRequestType.Unknown : groupTopologyModificationRequestTypeForNumber;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final C17954M0 getUnknownFields() {
        return this.unknownFields;
    }

    @Override // com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobufOrBuilder
    public boolean hasDetails() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobufOrBuilder
    public boolean hasFadeAudio() {
        return (this.bitField0_ & 4) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobufOrBuilder
    public boolean hasMuteUntilFinished() {
        return (this.bitField0_ & 64) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobufOrBuilder
    public boolean hasPassword() {
        return (this.bitField0_ & 8) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobufOrBuilder
    public boolean hasShouldNotPauseIfLastDeviceRemoved() {
        return (this.bitField0_ & 32) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobufOrBuilder
    public boolean hasSuppressErrorDialog() {
        return (this.bitField0_ & 16) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobufOrBuilder
    public boolean hasType() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // com.google.protobuf.AbstractC17975a
    public int hashCode() {
        int i10 = this.memoizedHashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = getDescriptor().hashCode() + 779;
        if (hasDetails()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 1, 53) + getDetails().hashCode();
        }
        if (hasType()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 2, 53) + this.type_;
        }
        if (getOutputDeviceUIDsCount() > 0) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 3, 53) + getOutputDeviceUIDsList().hashCode();
        }
        if (hasFadeAudio()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 4, 53) + C17949K.m23277b(getFadeAudio());
        }
        if (hasPassword()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 5, 53) + getPassword().hashCode();
        }
        if (hasSuppressErrorDialog()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 6, 53) + C17949K.m23277b(getSuppressErrorDialog());
        }
        if (hasShouldNotPauseIfLastDeviceRemoved()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 7, 53) + C17949K.m23277b(getShouldNotPauseIfLastDeviceRemoved());
        }
        if (hasMuteUntilFinished()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 8, 53) + C17949K.m23277b(getMuteUntilFinished());
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.AbstractC17945I
    public AbstractC17945I.f internalGetFieldAccessorTable() {
        AbstractC17945I.f fVar = MRRequestDetailsProto.f49652x6d9686cd;
        fVar.m23256c(GroupTopologyModificationRequestProtobuf.class, Builder.class);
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
        return new GroupTopologyModificationRequestProtobuf();
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
    public void writeTo(AbstractC17995k abstractC17995k) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            abstractC17995k.mo23588J(1, getDetails());
        }
        if ((this.bitField0_ & 2) != 0) {
            abstractC17995k.mo23586H(2, this.type_);
        }
        for (int i10 = 0; i10 < this.outputDeviceUIDs_.size(); i10++) {
            AbstractC17945I.writeString(abstractC17995k, 3, this.outputDeviceUIDs_.mo23335C(i10));
        }
        if ((this.bitField0_ & 4) != 0) {
            abstractC17995k.mo23602x(4, this.fadeAudio_);
        }
        if ((this.bitField0_ & 8) != 0) {
            AbstractC17945I.writeString(abstractC17995k, 5, this.password_);
        }
        if ((this.bitField0_ & 16) != 0) {
            abstractC17995k.mo23602x(6, this.suppressErrorDialog_);
        }
        if ((this.bitField0_ & 32) != 0) {
            abstractC17995k.mo23602x(7, this.shouldNotPauseIfLastDeviceRemoved_);
        }
        if ((this.bitField0_ & 64) != 0) {
            abstractC17995k.mo23602x(8, this.muteUntilFinished_);
        }
        getUnknownFields().writeTo(abstractC17995k);
    }

    private GroupTopologyModificationRequestProtobuf(AbstractC17945I.b<?> bVar) {
        super(bVar);
        this.type_ = 0;
        this.fadeAudio_ = false;
        this.password_ = "";
        this.suppressErrorDialog_ = false;
        this.shouldNotPauseIfLastDeviceRemoved_ = false;
        this.muteUntilFinished_ = false;
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(GroupTopologyModificationRequestProtobuf groupTopologyModificationRequestProtobuf) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(groupTopologyModificationRequestProtobuf);
    }

    public static GroupTopologyModificationRequestProtobuf parseFrom(ByteBuffer byteBuffer, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(byteBuffer, c18021x);
    }

    @Override // com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobufOrBuilder
    public InterfaceC18020w0 getOutputDeviceUIDsList() {
        return this.outputDeviceUIDs_;
    }

    public static GroupTopologyModificationRequestProtobuf parseDelimitedFrom(InputStream inputStream, C18021x c18021x) throws IOException {
        return (GroupTopologyModificationRequestProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream, c18021x);
    }

    public static GroupTopologyModificationRequestProtobuf parseFrom(AbstractC17989h abstractC17989h) throws C17951L {
        return PARSER.parseFrom(abstractC17989h);
    }

    @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public GroupTopologyModificationRequestProtobuf getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
    public Builder toBuilder() {
        int i10 = 0;
        return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
    }

    public static GroupTopologyModificationRequestProtobuf parseFrom(AbstractC17989h abstractC17989h, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(abstractC17989h, c18021x);
    }

    @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static GroupTopologyModificationRequestProtobuf parseFrom(byte[] bArr) throws C17951L {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.AbstractC17945I
    public Builder newBuilderForType(AbstractC17945I.c cVar) {
        return new Builder(cVar, 0);
    }

    public static GroupTopologyModificationRequestProtobuf parseFrom(byte[] bArr, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(bArr, c18021x);
    }

    public static GroupTopologyModificationRequestProtobuf parseFrom(InputStream inputStream) throws IOException {
        return (GroupTopologyModificationRequestProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream);
    }

    public static GroupTopologyModificationRequestProtobuf parseFrom(InputStream inputStream, C18021x c18021x) throws IOException {
        return (GroupTopologyModificationRequestProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream, c18021x);
    }

    private GroupTopologyModificationRequestProtobuf() {
        this.type_ = 0;
        this.fadeAudio_ = false;
        this.password_ = "";
        this.suppressErrorDialog_ = false;
        this.shouldNotPauseIfLastDeviceRemoved_ = false;
        this.muteUntilFinished_ = false;
        this.memoizedIsInitialized = (byte) -1;
        this.type_ = 0;
        this.outputDeviceUIDs_ = C17959P.f57279c;
        this.password_ = "";
    }

    public static GroupTopologyModificationRequestProtobuf parseFrom(AbstractC17991i abstractC17991i) throws IOException {
        return (GroupTopologyModificationRequestProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i);
    }

    public static GroupTopologyModificationRequestProtobuf parseFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws IOException {
        return (GroupTopologyModificationRequestProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i, c18021x);
    }
}
