package com.apple.android.music.remoteclient.generated;

import H4.b;
import com.google.protobuf.AbstractC4876a;
import com.google.protobuf.AbstractC4878b;
import com.google.protobuf.AbstractC4880c;
import com.google.protobuf.AbstractC4890h;
import com.google.protobuf.AbstractC4892i;
import com.google.protobuf.AbstractC4896k;
import com.google.protobuf.C0;
import com.google.protobuf.C4908q;
import com.google.protobuf.C4919x;
import com.google.protobuf.I;
import com.google.protobuf.InterfaceC4883d0;
import com.google.protobuf.InterfaceC4912s0;
import com.google.protobuf.K;
import com.google.protobuf.K0;
import com.google.protobuf.L;
import com.google.protobuf.M0;
import com.google.protobuf.P;
import com.google.protobuf.Q;
import com.google.protobuf.w0;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class GroupTopologyModificationRequestProtobuf extends I implements GroupTopologyModificationRequestProtobufOrBuilder {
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
    private Q outputDeviceUIDs_;
    private volatile Object password_;
    private boolean shouldNotPauseIfLastDeviceRemoved_;
    private boolean suppressErrorDialog_;
    private int type_;
    private static final GroupTopologyModificationRequestProtobuf DEFAULT_INSTANCE = new GroupTopologyModificationRequestProtobuf();

    @Deprecated
    public static final InterfaceC4912s0<GroupTopologyModificationRequestProtobuf> PARSER = new AbstractC4880c<GroupTopologyModificationRequestProtobuf>() { // from class: com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.1
        @Override // com.google.protobuf.InterfaceC4912s0
        public GroupTopologyModificationRequestProtobuf parsePartialFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws L {
            Builder builderNewBuilder = GroupTopologyModificationRequestProtobuf.newBuilder();
            try {
                builderNewBuilder.mergeFrom(abstractC4892i, c4919x);
                return builderNewBuilder.buildPartial();
            } catch (K0 e10) {
                L lA = e10.a();
                lA.f55777a = builderNewBuilder.buildPartial();
                throw lA;
            } catch (L e11) {
                e11.f55777a = builderNewBuilder.buildPartial();
                throw e11;
            } catch (IOException e12) {
                L l = new L(e12);
                l.f55777a = builderNewBuilder.buildPartial();
                throw l;
            }
        }
    };

    /* JADX INFO: compiled from: MusicApp */
    public static final class Builder extends I.b<Builder> implements GroupTopologyModificationRequestProtobufOrBuilder {
        private int bitField0_;
        private C0<RequestDetailsProtobuf, RequestDetailsProtobuf.Builder, RequestDetailsProtobufOrBuilder> detailsBuilder_;
        private RequestDetailsProtobuf details_;
        private boolean fadeAudio_;
        private boolean muteUntilFinished_;
        private Q outputDeviceUIDs_;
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
                C0<RequestDetailsProtobuf, RequestDetailsProtobuf.Builder, RequestDetailsProtobufOrBuilder> c10 = this.detailsBuilder_;
                groupTopologyModificationRequestProtobuf.details_ = c10 == null ? this.details_ : (RequestDetailsProtobuf) c10.b();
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
                this.outputDeviceUIDs_ = this.outputDeviceUIDs_.o();
                this.bitField0_ &= -5;
            }
            groupTopologyModificationRequestProtobuf.outputDeviceUIDs_ = this.outputDeviceUIDs_;
        }

        private void ensureOutputDeviceUIDsIsMutable() {
            if ((this.bitField0_ & 4) == 0) {
                this.outputDeviceUIDs_ = new P(this.outputDeviceUIDs_);
                this.bitField0_ |= 4;
            }
        }

        public static final C4908q.b getDescriptor() {
            return MRRequestDetailsProto.internal_static_GroupTopologyModificationRequestProtobuf_descriptor;
        }

        private C0<RequestDetailsProtobuf, RequestDetailsProtobuf.Builder, RequestDetailsProtobufOrBuilder> getDetailsFieldBuilder() {
            if (this.detailsBuilder_ == null) {
                this.detailsBuilder_ = new C0<>(getDetails(), getParentForChildren(), isClean());
                this.details_ = null;
            }
            return this.detailsBuilder_;
        }

        private void maybeForceBuilderInitialization() {
            if (I.alwaysUseFieldBuilders) {
                getDetailsFieldBuilder();
            }
        }

        public Builder addAllOutputDeviceUIDs(Iterable<String> iterable) {
            ensureOutputDeviceUIDsIsMutable();
            AbstractC4878b.a.addAll((Iterable) iterable, (List) this.outputDeviceUIDs_);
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

        public Builder addOutputDeviceUIDsBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            ensureOutputDeviceUIDsIsMutable();
            this.outputDeviceUIDs_.G(abstractC4890h);
            onChanged();
            return this;
        }

        public Builder clearDetails() {
            this.bitField0_ &= -2;
            this.details_ = null;
            C0<RequestDetailsProtobuf, RequestDetailsProtobuf.Builder, RequestDetailsProtobufOrBuilder> c10 = this.detailsBuilder_;
            if (c10 != null) {
                c10.f55632a = null;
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
            this.outputDeviceUIDs_ = P.f55801c;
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

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public C4908q.b getDescriptorForType() {
            return MRRequestDetailsProto.internal_static_GroupTopologyModificationRequestProtobuf_descriptor;
        }

        @Override // com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobufOrBuilder
        public RequestDetailsProtobuf getDetails() {
            C0<RequestDetailsProtobuf, RequestDetailsProtobuf.Builder, RequestDetailsProtobufOrBuilder> c10 = this.detailsBuilder_;
            if (c10 != null) {
                return (RequestDetailsProtobuf) c10.e();
            }
            RequestDetailsProtobuf requestDetailsProtobuf = this.details_;
            return requestDetailsProtobuf == null ? RequestDetailsProtobuf.getDefaultInstance() : requestDetailsProtobuf;
        }

        public RequestDetailsProtobuf.Builder getDetailsBuilder() {
            this.bitField0_ |= 1;
            onChanged();
            return (RequestDetailsProtobuf.Builder) getDetailsFieldBuilder().d();
        }

        @Override // com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobufOrBuilder
        public RequestDetailsProtobufOrBuilder getDetailsOrBuilder() {
            C0<RequestDetailsProtobuf, RequestDetailsProtobuf.Builder, RequestDetailsProtobufOrBuilder> c10 = this.detailsBuilder_;
            if (c10 != null) {
                return (RequestDetailsProtobufOrBuilder) c10.f();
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
        public AbstractC4890h getOutputDeviceUIDsBytes(int i10) {
            return this.outputDeviceUIDs_.t(i10);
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
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.password_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobufOrBuilder
        public AbstractC4890h getPasswordBytes() {
            Object obj = this.password_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.password_ = c0647hG;
            return c0647hG;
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

        @Override // com.google.protobuf.I.b
        public I.f internalGetFieldAccessorTable() {
            I.f fVar = MRRequestDetailsProto.internal_static_GroupTopologyModificationRequestProtobuf_fieldAccessorTable;
            fVar.c(GroupTopologyModificationRequestProtobuf.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder mergeDetails(RequestDetailsProtobuf requestDetailsProtobuf) {
            RequestDetailsProtobuf requestDetailsProtobuf2;
            C0<RequestDetailsProtobuf, RequestDetailsProtobuf.Builder, RequestDetailsProtobufOrBuilder> c10 = this.detailsBuilder_;
            if (c10 != null) {
                c10.g(requestDetailsProtobuf);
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
            C0<RequestDetailsProtobuf, RequestDetailsProtobuf.Builder, RequestDetailsProtobufOrBuilder> c10 = this.detailsBuilder_;
            if (c10 == null) {
                requestDetailsProtobuf.getClass();
                this.details_ = requestDetailsProtobuf;
            } else {
                c10.i(requestDetailsProtobuf);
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

        public Builder setPasswordBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            this.password_ = abstractC4890h;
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

        public /* synthetic */ Builder(I.c cVar, int i10) {
            this(cVar);
        }

        @Override // com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobufOrBuilder
        public w0 getOutputDeviceUIDsList() {
            return this.outputDeviceUIDs_.o();
        }

        private Builder() {
            this.type_ = 0;
            this.outputDeviceUIDs_ = P.f55801c;
            this.password_ = "";
            maybeForceBuilderInitialization();
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder addRepeatedField(C4908q.g gVar, Object obj) {
            return (Builder) super.addRepeatedField(gVar, obj);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public GroupTopologyModificationRequestProtobuf build() {
            GroupTopologyModificationRequestProtobuf groupTopologyModificationRequestProtobufBuildPartial = buildPartial();
            if (groupTopologyModificationRequestProtobufBuildPartial.isInitialized()) {
                return groupTopologyModificationRequestProtobufBuildPartial;
            }
            throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) groupTopologyModificationRequestProtobufBuildPartial);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public GroupTopologyModificationRequestProtobuf buildPartial() {
            GroupTopologyModificationRequestProtobuf groupTopologyModificationRequestProtobuf = new GroupTopologyModificationRequestProtobuf(this);
            buildPartialRepeatedFields(groupTopologyModificationRequestProtobuf);
            if (this.bitField0_ != 0) {
                buildPartial0(groupTopologyModificationRequestProtobuf);
            }
            onBuilt();
            return groupTopologyModificationRequestProtobuf;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder clearField(C4908q.g gVar) {
            return (Builder) super.clearField(gVar);
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public GroupTopologyModificationRequestProtobuf getDefaultInstanceForType() {
            return GroupTopologyModificationRequestProtobuf.getDefaultInstance();
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder setField(C4908q.g gVar, Object obj) {
            return (Builder) super.setField(gVar, obj);
        }

        @Override // com.google.protobuf.I.b
        /* JADX INFO: renamed from: setRepeatedField */
        public Builder mo31setRepeatedField(C4908q.g gVar, int i10, Object obj) {
            return (Builder) super.mo31setRepeatedField(gVar, i10, obj);
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public final Builder setUnknownFields(M0 m10) {
            return (Builder) super.setUnknownFields(m10);
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clearOneof */
        public Builder mo28clearOneof(C4908q.k kVar) {
            return (Builder) super.mo28clearOneof(kVar);
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: mergeUnknownFields */
        public final Builder mo30mergeUnknownFields(M0 m10) {
            return (Builder) super.mo30mergeUnknownFields(m10);
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clear */
        public Builder mo27clear() {
            super.mo27clear();
            this.bitField0_ = 0;
            this.details_ = null;
            C0<RequestDetailsProtobuf, RequestDetailsProtobuf.Builder, RequestDetailsProtobufOrBuilder> c10 = this.detailsBuilder_;
            if (c10 != null) {
                c10.f55632a = null;
                this.detailsBuilder_ = null;
            }
            this.type_ = 0;
            this.outputDeviceUIDs_ = P.f55801c;
            this.bitField0_ = 0;
            this.fadeAudio_ = false;
            this.password_ = "";
            this.suppressErrorDialog_ = false;
            this.shouldNotPauseIfLastDeviceRemoved_ = false;
            this.muteUntilFinished_ = false;
            return this;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public Builder mo29clone() {
            return (Builder) super.mo29clone();
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public Builder mergeFrom(InterfaceC4883d0 interfaceC4883d0) {
            if (interfaceC4883d0 instanceof GroupTopologyModificationRequestProtobuf) {
                return mergeFrom((GroupTopologyModificationRequestProtobuf) interfaceC4883d0);
            }
            super.mergeFrom(interfaceC4883d0);
            return this;
        }

        public Builder setDetails(RequestDetailsProtobuf.Builder builder) {
            C0<RequestDetailsProtobuf, RequestDetailsProtobuf.Builder, RequestDetailsProtobufOrBuilder> c10 = this.detailsBuilder_;
            if (c10 == null) {
                this.details_ = builder.build();
            } else {
                c10.i(builder.build());
            }
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        private Builder(I.c cVar) {
            super(cVar);
            this.type_ = 0;
            this.outputDeviceUIDs_ = P.f55801c;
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
            mo30mergeUnknownFields(groupTopologyModificationRequestProtobuf.getUnknownFields());
            onChanged();
            return this;
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public Builder mergeFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
            c4919x.getClass();
            boolean z10 = false;
            while (!z10) {
                try {
                    try {
                        int iF = abstractC4892i.F();
                        if (iF != 0) {
                            if (iF == 10) {
                                abstractC4892i.w(getDetailsFieldBuilder().d(), c4919x);
                                this.bitField0_ |= 1;
                            } else if (iF == 16) {
                                int iO = abstractC4892i.o();
                                if (GroupTopologyModificationRequestType.forNumber(iO) == null) {
                                    mergeUnknownVarintField(2, iO);
                                } else {
                                    this.type_ = iO;
                                    this.bitField0_ |= 2;
                                }
                            } else if (iF == 26) {
                                AbstractC4890h.C0647h c0647hM = abstractC4892i.m();
                                ensureOutputDeviceUIDsIsMutable();
                                this.outputDeviceUIDs_.G(c0647hM);
                            } else if (iF == 32) {
                                this.fadeAudio_ = abstractC4892i.l();
                                this.bitField0_ |= 8;
                            } else if (iF == 42) {
                                this.password_ = abstractC4892i.m();
                                this.bitField0_ |= 16;
                            } else if (iF == 48) {
                                this.suppressErrorDialog_ = abstractC4892i.l();
                                this.bitField0_ |= 32;
                            } else if (iF == 56) {
                                this.shouldNotPauseIfLastDeviceRemoved_ = abstractC4892i.l();
                                this.bitField0_ |= 64;
                            } else if (iF != 64) {
                                if (!super.parseUnknownField(abstractC4892i, c4919x, iF)) {
                                }
                            } else {
                                this.muteUntilFinished_ = abstractC4892i.l();
                                this.bitField0_ |= 128;
                            }
                        }
                        z10 = true;
                    } catch (L e10) {
                        throw e10.i();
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
    public enum GroupTopologyModificationRequestType implements K.c {
        Unknown(0),
        Add(1),
        Remove(2),
        Set(3);

        public static final int Add_VALUE = 1;
        public static final int Remove_VALUE = 2;
        public static final int Set_VALUE = 3;
        public static final int Unknown_VALUE = 0;
        private final int value;
        private static final K.d<GroupTopologyModificationRequestType> internalValueMap = new K.d<GroupTopologyModificationRequestType>() { // from class: com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobuf.GroupTopologyModificationRequestType.1
            /* JADX INFO: renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public GroupTopologyModificationRequestType m76findValueByNumber(int i10) {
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

        public static final C4908q.e getDescriptor() {
            return GroupTopologyModificationRequestProtobuf.getDescriptor().r().get(0);
        }

        public static K.d<GroupTopologyModificationRequestType> internalGetValueMap() {
            return internalValueMap;
        }

        public final C4908q.e getDescriptorForType() {
            return getDescriptor();
        }

        @Override // com.google.protobuf.K.c
        public final int getNumber() {
            return this.value;
        }

        public final C4908q.f getValueDescriptor() {
            return getDescriptor().q().get(ordinal());
        }

        @Deprecated
        public static GroupTopologyModificationRequestType valueOf(int i10) {
            return forNumber(i10);
        }

        public static GroupTopologyModificationRequestType valueOf(C4908q.f fVar) {
            if (fVar.f56416d == getDescriptor()) {
                return VALUES[fVar.f56413a];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }
    }

    public /* synthetic */ GroupTopologyModificationRequestProtobuf(Builder builder) {
        this((I.b<?>) builder);
    }

    public static GroupTopologyModificationRequestProtobuf getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final C4908q.b getDescriptor() {
        return MRRequestDetailsProto.internal_static_GroupTopologyModificationRequestProtobuf_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static GroupTopologyModificationRequestProtobuf parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (GroupTopologyModificationRequestProtobuf) I.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static GroupTopologyModificationRequestProtobuf parseFrom(ByteBuffer byteBuffer) throws L {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InterfaceC4912s0<GroupTopologyModificationRequestProtobuf> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC4876a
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
    public AbstractC4890h getOutputDeviceUIDsBytes(int i10) {
        return this.outputDeviceUIDs_.t(i10);
    }

    @Override // com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobufOrBuilder
    public int getOutputDeviceUIDsCount() {
        return this.outputDeviceUIDs_.size();
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
    public InterfaceC4912s0<GroupTopologyModificationRequestProtobuf> getParserForType() {
        return PARSER;
    }

    @Override // com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobufOrBuilder
    public String getPassword() {
        Object obj = this.password_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
        abstractC4890h.getClass();
        String strB = abstractC4890h.B(K.f55772a);
        if (abstractC4890h.r()) {
            this.password_ = strB;
        }
        return strB;
    }

    @Override // com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobufOrBuilder
    public AbstractC4890h getPasswordBytes() {
        Object obj = this.password_;
        if (!(obj instanceof String)) {
            return (AbstractC4890h) obj;
        }
        AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
        this.password_ = c0647hG;
        return c0647hG;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public int getSerializedSize() {
        int i10 = this.memoizedSize;
        if (i10 != -1) {
            return i10;
        }
        int iO = (this.bitField0_ & 1) != 0 ? AbstractC4896k.o(1, getDetails()) : 0;
        if ((this.bitField0_ & 2) != 0) {
            iO += AbstractC4896k.f(2, this.type_);
        }
        int iComputeStringSizeNoTag = 0;
        for (int i11 = 0; i11 < this.outputDeviceUIDs_.size(); i11++) {
            iComputeStringSizeNoTag += I.computeStringSizeNoTag(this.outputDeviceUIDs_.C(i11));
        }
        int size = getOutputDeviceUIDsList().size() + iO + iComputeStringSizeNoTag;
        if ((this.bitField0_ & 4) != 0) {
            size += AbstractC4896k.b(4);
        }
        if ((this.bitField0_ & 8) != 0) {
            size += I.computeStringSize(5, this.password_);
        }
        if ((this.bitField0_ & 16) != 0) {
            size += AbstractC4896k.b(6);
        }
        if ((this.bitField0_ & 32) != 0) {
            size += AbstractC4896k.b(7);
        }
        if ((this.bitField0_ & 64) != 0) {
            size += AbstractC4896k.b(8);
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

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final M0 getUnknownFields() {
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

    @Override // com.google.protobuf.AbstractC4876a
    public int hashCode() {
        int i10 = this.memoizedHashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = getDescriptor().hashCode() + 779;
        if (hasDetails()) {
            iHashCode = b.a(iHashCode, 37, 1, 53) + getDetails().hashCode();
        }
        if (hasType()) {
            iHashCode = b.a(iHashCode, 37, 2, 53) + this.type_;
        }
        if (getOutputDeviceUIDsCount() > 0) {
            iHashCode = b.a(iHashCode, 37, 3, 53) + getOutputDeviceUIDsList().hashCode();
        }
        if (hasFadeAudio()) {
            iHashCode = b.a(iHashCode, 37, 4, 53) + K.b(getFadeAudio());
        }
        if (hasPassword()) {
            iHashCode = b.a(iHashCode, 37, 5, 53) + getPassword().hashCode();
        }
        if (hasSuppressErrorDialog()) {
            iHashCode = b.a(iHashCode, 37, 6, 53) + K.b(getSuppressErrorDialog());
        }
        if (hasShouldNotPauseIfLastDeviceRemoved()) {
            iHashCode = b.a(iHashCode, 37, 7, 53) + K.b(getShouldNotPauseIfLastDeviceRemoved());
        }
        if (hasMuteUntilFinished()) {
            iHashCode = b.a(iHashCode, 37, 8, 53) + K.b(getMuteUntilFinished());
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.I
    public I.f internalGetFieldAccessorTable() {
        I.f fVar = MRRequestDetailsProto.internal_static_GroupTopologyModificationRequestProtobuf_fieldAccessorTable;
        fVar.c(GroupTopologyModificationRequestProtobuf.class, Builder.class);
        return fVar;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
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

    @Override // com.google.protobuf.I
    public Object newInstance(I.g gVar) {
        return new GroupTopologyModificationRequestProtobuf();
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public void writeTo(AbstractC4896k abstractC4896k) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            abstractC4896k.J(1, getDetails());
        }
        if ((this.bitField0_ & 2) != 0) {
            abstractC4896k.H(2, this.type_);
        }
        for (int i10 = 0; i10 < this.outputDeviceUIDs_.size(); i10++) {
            I.writeString(abstractC4896k, 3, this.outputDeviceUIDs_.C(i10));
        }
        if ((this.bitField0_ & 4) != 0) {
            abstractC4896k.x(4, this.fadeAudio_);
        }
        if ((this.bitField0_ & 8) != 0) {
            I.writeString(abstractC4896k, 5, this.password_);
        }
        if ((this.bitField0_ & 16) != 0) {
            abstractC4896k.x(6, this.suppressErrorDialog_);
        }
        if ((this.bitField0_ & 32) != 0) {
            abstractC4896k.x(7, this.shouldNotPauseIfLastDeviceRemoved_);
        }
        if ((this.bitField0_ & 64) != 0) {
            abstractC4896k.x(8, this.muteUntilFinished_);
        }
        getUnknownFields().writeTo(abstractC4896k);
    }

    private GroupTopologyModificationRequestProtobuf(I.b<?> bVar) {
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

    public static GroupTopologyModificationRequestProtobuf parseFrom(ByteBuffer byteBuffer, C4919x c4919x) throws L {
        return PARSER.parseFrom(byteBuffer, c4919x);
    }

    @Override // com.apple.android.music.remoteclient.generated.GroupTopologyModificationRequestProtobufOrBuilder
    public w0 getOutputDeviceUIDsList() {
        return this.outputDeviceUIDs_;
    }

    public static GroupTopologyModificationRequestProtobuf parseDelimitedFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (GroupTopologyModificationRequestProtobuf) I.parseDelimitedWithIOException(PARSER, inputStream, c4919x);
    }

    public static GroupTopologyModificationRequestProtobuf parseFrom(AbstractC4890h abstractC4890h) throws L {
        return PARSER.parseFrom(abstractC4890h);
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public GroupTopologyModificationRequestProtobuf getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder toBuilder() {
        int i10 = 0;
        return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
    }

    public static GroupTopologyModificationRequestProtobuf parseFrom(AbstractC4890h abstractC4890h, C4919x c4919x) throws L {
        return PARSER.parseFrom(abstractC4890h, c4919x);
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static GroupTopologyModificationRequestProtobuf parseFrom(byte[] bArr) throws L {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.I
    public Builder newBuilderForType(I.c cVar) {
        return new Builder(cVar, 0);
    }

    public static GroupTopologyModificationRequestProtobuf parseFrom(byte[] bArr, C4919x c4919x) throws L {
        return PARSER.parseFrom(bArr, c4919x);
    }

    public static GroupTopologyModificationRequestProtobuf parseFrom(InputStream inputStream) throws IOException {
        return (GroupTopologyModificationRequestProtobuf) I.parseWithIOException(PARSER, inputStream);
    }

    public static GroupTopologyModificationRequestProtobuf parseFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (GroupTopologyModificationRequestProtobuf) I.parseWithIOException(PARSER, inputStream, c4919x);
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
        this.outputDeviceUIDs_ = P.f55801c;
        this.password_ = "";
    }

    public static GroupTopologyModificationRequestProtobuf parseFrom(AbstractC4892i abstractC4892i) throws IOException {
        return (GroupTopologyModificationRequestProtobuf) I.parseWithIOException(PARSER, abstractC4892i);
    }

    public static GroupTopologyModificationRequestProtobuf parseFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
        return (GroupTopologyModificationRequestProtobuf) I.parseWithIOException(PARSER, abstractC4892i, c4919x);
    }
}
