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
import com.google.protobuf.z0;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class SendCommandResultProtobuf extends I implements SendCommandResultProtobufOrBuilder {
    private static final SendCommandResultProtobuf DEFAULT_INSTANCE = new SendCommandResultProtobuf();

    @Deprecated
    public static final InterfaceC4912s0<SendCommandResultProtobuf> PARSER = new AbstractC4880c<SendCommandResultProtobuf>() { // from class: com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf.1
        @Override // com.google.protobuf.InterfaceC4912s0
        public SendCommandResultProtobuf parsePartialFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws L {
            Builder builderNewBuilder = SendCommandResultProtobuf.newBuilder();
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
    public static final int PLAYERPATH_FIELD_NUMBER = 1;
    public static final int SENDERRORDESCRIPTION_FIELD_NUMBER = 4;
    public static final int SENDERROR_FIELD_NUMBER = 2;
    public static final int STATUSES_FIELD_NUMBER = 3;
    private static final long serialVersionUID = 0;
    private int bitField0_;
    private byte memoizedIsInitialized;
    private NowPlayingPlayerPathProtobuf playerPath_;
    private volatile Object sendErrorDescription_;
    private int sendError_;
    private List<SendCommandResultStatusProtobuf> statuses_;

    /* JADX INFO: compiled from: MusicApp */
    public static final class Builder extends I.b<Builder> implements SendCommandResultProtobufOrBuilder {
        private int bitField0_;
        private C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> playerPathBuilder_;
        private NowPlayingPlayerPathProtobuf playerPath_;
        private Object sendErrorDescription_;
        private int sendError_;
        private z0<SendCommandResultStatusProtobuf, SendCommandResultStatusProtobuf.Builder, SendCommandResultStatusProtobufOrBuilder> statusesBuilder_;
        private List<SendCommandResultStatusProtobuf> statuses_;

        public /* synthetic */ Builder(int i10) {
            this();
        }

        private void buildPartial0(SendCommandResultProtobuf sendCommandResultProtobuf) {
            int i10;
            int i11 = this.bitField0_;
            if ((i11 & 1) != 0) {
                C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c10 = this.playerPathBuilder_;
                sendCommandResultProtobuf.playerPath_ = c10 == null ? this.playerPath_ : (NowPlayingPlayerPathProtobuf) c10.b();
                i10 = 1;
            } else {
                i10 = 0;
            }
            if ((i11 & 2) != 0) {
                sendCommandResultProtobuf.sendError_ = this.sendError_;
                i10 |= 2;
            }
            if ((i11 & 8) != 0) {
                sendCommandResultProtobuf.sendErrorDescription_ = this.sendErrorDescription_;
                i10 |= 4;
            }
            sendCommandResultProtobuf.bitField0_ |= i10;
        }

        private void buildPartialRepeatedFields(SendCommandResultProtobuf sendCommandResultProtobuf) {
            z0<SendCommandResultStatusProtobuf, SendCommandResultStatusProtobuf.Builder, SendCommandResultStatusProtobufOrBuilder> z0Var = this.statusesBuilder_;
            if (z0Var != null) {
                sendCommandResultProtobuf.statuses_ = z0Var.g();
                return;
            }
            if ((this.bitField0_ & 4) != 0) {
                this.statuses_ = Collections.unmodifiableList(this.statuses_);
                this.bitField0_ &= -5;
            }
            sendCommandResultProtobuf.statuses_ = this.statuses_;
        }

        private void ensureStatusesIsMutable() {
            if ((this.bitField0_ & 4) == 0) {
                this.statuses_ = new ArrayList(this.statuses_);
                this.bitField0_ |= 4;
            }
        }

        public static final C4908q.b getDescriptor() {
            return MRSendCommandResultMessageProtobuf.internal_static_SendCommandResultProtobuf_descriptor;
        }

        private C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> getPlayerPathFieldBuilder() {
            if (this.playerPathBuilder_ == null) {
                this.playerPathBuilder_ = new C0<>(getPlayerPath(), getParentForChildren(), isClean());
                this.playerPath_ = null;
            }
            return this.playerPathBuilder_;
        }

        private z0<SendCommandResultStatusProtobuf, SendCommandResultStatusProtobuf.Builder, SendCommandResultStatusProtobufOrBuilder> getStatusesFieldBuilder() {
            if (this.statusesBuilder_ == null) {
                this.statusesBuilder_ = new z0<>(this.statuses_, (this.bitField0_ & 4) != 0, getParentForChildren(), isClean());
                this.statuses_ = null;
            }
            return this.statusesBuilder_;
        }

        private void maybeForceBuilderInitialization() {
            if (I.alwaysUseFieldBuilders) {
                getPlayerPathFieldBuilder();
                getStatusesFieldBuilder();
            }
        }

        public Builder addAllStatuses(Iterable<? extends SendCommandResultStatusProtobuf> iterable) {
            z0<SendCommandResultStatusProtobuf, SendCommandResultStatusProtobuf.Builder, SendCommandResultStatusProtobufOrBuilder> z0Var = this.statusesBuilder_;
            if (z0Var != null) {
                z0Var.b(iterable);
                return this;
            }
            ensureStatusesIsMutable();
            AbstractC4878b.a.addAll((Iterable) iterable, (List) this.statuses_);
            onChanged();
            return this;
        }

        public Builder addStatuses(SendCommandResultStatusProtobuf sendCommandResultStatusProtobuf) {
            z0<SendCommandResultStatusProtobuf, SendCommandResultStatusProtobuf.Builder, SendCommandResultStatusProtobufOrBuilder> z0Var = this.statusesBuilder_;
            if (z0Var != null) {
                z0Var.f(sendCommandResultStatusProtobuf);
                return this;
            }
            sendCommandResultStatusProtobuf.getClass();
            ensureStatusesIsMutable();
            this.statuses_.add(sendCommandResultStatusProtobuf);
            onChanged();
            return this;
        }

        public SendCommandResultStatusProtobuf.Builder addStatusesBuilder() {
            return (SendCommandResultStatusProtobuf.Builder) getStatusesFieldBuilder().d(SendCommandResultStatusProtobuf.getDefaultInstance());
        }

        public Builder clearPlayerPath() {
            this.bitField0_ &= -2;
            this.playerPath_ = null;
            C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c10 = this.playerPathBuilder_;
            if (c10 != null) {
                c10.f55632a = null;
                this.playerPathBuilder_ = null;
            }
            onChanged();
            return this;
        }

        public Builder clearSendError() {
            this.bitField0_ &= -3;
            this.sendError_ = 0;
            onChanged();
            return this;
        }

        public Builder clearSendErrorDescription() {
            this.sendErrorDescription_ = SendCommandResultProtobuf.getDefaultInstance().getSendErrorDescription();
            this.bitField0_ &= -9;
            onChanged();
            return this;
        }

        public Builder clearStatuses() {
            z0<SendCommandResultStatusProtobuf, SendCommandResultStatusProtobuf.Builder, SendCommandResultStatusProtobufOrBuilder> z0Var = this.statusesBuilder_;
            if (z0Var != null) {
                z0Var.h();
                return this;
            }
            this.statuses_ = Collections.EMPTY_LIST;
            this.bitField0_ &= -5;
            onChanged();
            return this;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public C4908q.b getDescriptorForType() {
            return MRSendCommandResultMessageProtobuf.internal_static_SendCommandResultProtobuf_descriptor;
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultProtobufOrBuilder
        public NowPlayingPlayerPathProtobuf getPlayerPath() {
            C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c10 = this.playerPathBuilder_;
            if (c10 != null) {
                return (NowPlayingPlayerPathProtobuf) c10.e();
            }
            NowPlayingPlayerPathProtobuf nowPlayingPlayerPathProtobuf = this.playerPath_;
            return nowPlayingPlayerPathProtobuf == null ? NowPlayingPlayerPathProtobuf.getDefaultInstance() : nowPlayingPlayerPathProtobuf;
        }

        public NowPlayingPlayerPathProtobuf.Builder getPlayerPathBuilder() {
            this.bitField0_ |= 1;
            onChanged();
            return (NowPlayingPlayerPathProtobuf.Builder) getPlayerPathFieldBuilder().d();
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultProtobufOrBuilder
        public NowPlayingPlayerPathProtobufOrBuilder getPlayerPathOrBuilder() {
            C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c10 = this.playerPathBuilder_;
            if (c10 != null) {
                return (NowPlayingPlayerPathProtobufOrBuilder) c10.f();
            }
            NowPlayingPlayerPathProtobuf nowPlayingPlayerPathProtobuf = this.playerPath_;
            return nowPlayingPlayerPathProtobuf == null ? NowPlayingPlayerPathProtobuf.getDefaultInstance() : nowPlayingPlayerPathProtobuf;
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultProtobufOrBuilder
        public SendCommandResultMessageProtobuf.SendError getSendError() {
            SendCommandResultMessageProtobuf.SendError sendErrorForNumber = SendCommandResultMessageProtobuf.SendError.forNumber(this.sendError_);
            return sendErrorForNumber == null ? SendCommandResultMessageProtobuf.SendError.SendError_None : sendErrorForNumber;
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultProtobufOrBuilder
        public String getSendErrorDescription() {
            Object obj = this.sendErrorDescription_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.sendErrorDescription_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultProtobufOrBuilder
        public AbstractC4890h getSendErrorDescriptionBytes() {
            Object obj = this.sendErrorDescription_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.sendErrorDescription_ = c0647hG;
            return c0647hG;
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultProtobufOrBuilder
        public SendCommandResultStatusProtobuf getStatuses(int i10) {
            z0<SendCommandResultStatusProtobuf, SendCommandResultStatusProtobuf.Builder, SendCommandResultStatusProtobufOrBuilder> z0Var = this.statusesBuilder_;
            return z0Var == null ? this.statuses_.get(i10) : (SendCommandResultStatusProtobuf) z0Var.m(i10, false);
        }

        public SendCommandResultStatusProtobuf.Builder getStatusesBuilder(int i10) {
            return (SendCommandResultStatusProtobuf.Builder) getStatusesFieldBuilder().k(i10);
        }

        public List<SendCommandResultStatusProtobuf.Builder> getStatusesBuilderList() {
            return getStatusesFieldBuilder().l();
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultProtobufOrBuilder
        public int getStatusesCount() {
            z0<SendCommandResultStatusProtobuf, SendCommandResultStatusProtobuf.Builder, SendCommandResultStatusProtobufOrBuilder> z0Var = this.statusesBuilder_;
            return z0Var == null ? this.statuses_.size() : z0Var.f56488b.size();
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultProtobufOrBuilder
        public List<SendCommandResultStatusProtobuf> getStatusesList() {
            z0<SendCommandResultStatusProtobuf, SendCommandResultStatusProtobuf.Builder, SendCommandResultStatusProtobufOrBuilder> z0Var = this.statusesBuilder_;
            return z0Var == null ? Collections.unmodifiableList(this.statuses_) : z0Var.n();
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultProtobufOrBuilder
        public SendCommandResultStatusProtobufOrBuilder getStatusesOrBuilder(int i10) {
            z0<SendCommandResultStatusProtobuf, SendCommandResultStatusProtobuf.Builder, SendCommandResultStatusProtobufOrBuilder> z0Var = this.statusesBuilder_;
            return z0Var == null ? this.statuses_.get(i10) : (SendCommandResultStatusProtobufOrBuilder) z0Var.o(i10);
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultProtobufOrBuilder
        public List<? extends SendCommandResultStatusProtobufOrBuilder> getStatusesOrBuilderList() {
            z0<SendCommandResultStatusProtobuf, SendCommandResultStatusProtobuf.Builder, SendCommandResultStatusProtobufOrBuilder> z0Var = this.statusesBuilder_;
            return z0Var != null ? z0Var.p() : Collections.unmodifiableList(this.statuses_);
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultProtobufOrBuilder
        public boolean hasPlayerPath() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultProtobufOrBuilder
        public boolean hasSendError() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultProtobufOrBuilder
        public boolean hasSendErrorDescription() {
            return (this.bitField0_ & 8) != 0;
        }

        @Override // com.google.protobuf.I.b
        public I.f internalGetFieldAccessorTable() {
            I.f fVar = MRSendCommandResultMessageProtobuf.internal_static_SendCommandResultProtobuf_fieldAccessorTable;
            fVar.c(SendCommandResultProtobuf.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            for (int i10 = 0; i10 < getStatusesCount(); i10++) {
                if (!getStatuses(i10).isInitialized()) {
                    return false;
                }
            }
            return true;
        }

        public Builder mergePlayerPath(NowPlayingPlayerPathProtobuf nowPlayingPlayerPathProtobuf) {
            NowPlayingPlayerPathProtobuf nowPlayingPlayerPathProtobuf2;
            C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c10 = this.playerPathBuilder_;
            if (c10 != null) {
                c10.g(nowPlayingPlayerPathProtobuf);
            } else if ((this.bitField0_ & 1) == 0 || (nowPlayingPlayerPathProtobuf2 = this.playerPath_) == null || nowPlayingPlayerPathProtobuf2 == NowPlayingPlayerPathProtobuf.getDefaultInstance()) {
                this.playerPath_ = nowPlayingPlayerPathProtobuf;
            } else {
                getPlayerPathBuilder().mergeFrom(nowPlayingPlayerPathProtobuf);
            }
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        public Builder removeStatuses(int i10) {
            z0<SendCommandResultStatusProtobuf, SendCommandResultStatusProtobuf.Builder, SendCommandResultStatusProtobufOrBuilder> z0Var = this.statusesBuilder_;
            if (z0Var != null) {
                z0Var.s(i10);
                return this;
            }
            ensureStatusesIsMutable();
            this.statuses_.remove(i10);
            onChanged();
            return this;
        }

        public Builder setPlayerPath(NowPlayingPlayerPathProtobuf nowPlayingPlayerPathProtobuf) {
            C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c10 = this.playerPathBuilder_;
            if (c10 == null) {
                nowPlayingPlayerPathProtobuf.getClass();
                this.playerPath_ = nowPlayingPlayerPathProtobuf;
            } else {
                c10.i(nowPlayingPlayerPathProtobuf);
            }
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        public Builder setSendError(SendCommandResultMessageProtobuf.SendError sendError) {
            sendError.getClass();
            this.bitField0_ |= 2;
            this.sendError_ = sendError.getNumber();
            onChanged();
            return this;
        }

        public Builder setSendErrorDescription(String str) {
            str.getClass();
            this.sendErrorDescription_ = str;
            this.bitField0_ |= 8;
            onChanged();
            return this;
        }

        public Builder setSendErrorDescriptionBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            this.sendErrorDescription_ = abstractC4890h;
            this.bitField0_ |= 8;
            onChanged();
            return this;
        }

        public Builder setStatuses(int i10, SendCommandResultStatusProtobuf sendCommandResultStatusProtobuf) {
            z0<SendCommandResultStatusProtobuf, SendCommandResultStatusProtobuf.Builder, SendCommandResultStatusProtobufOrBuilder> z0Var = this.statusesBuilder_;
            if (z0Var != null) {
                z0Var.t(i10, sendCommandResultStatusProtobuf);
                return this;
            }
            sendCommandResultStatusProtobuf.getClass();
            ensureStatusesIsMutable();
            this.statuses_.set(i10, sendCommandResultStatusProtobuf);
            onChanged();
            return this;
        }

        public /* synthetic */ Builder(I.c cVar, int i10) {
            this(cVar);
        }

        private Builder() {
            this.sendError_ = 0;
            this.statuses_ = Collections.EMPTY_LIST;
            this.sendErrorDescription_ = "";
            maybeForceBuilderInitialization();
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder addRepeatedField(C4908q.g gVar, Object obj) {
            return (Builder) super.addRepeatedField(gVar, obj);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public SendCommandResultProtobuf build() {
            SendCommandResultProtobuf sendCommandResultProtobufBuildPartial = buildPartial();
            if (sendCommandResultProtobufBuildPartial.isInitialized()) {
                return sendCommandResultProtobufBuildPartial;
            }
            throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) sendCommandResultProtobufBuildPartial);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public SendCommandResultProtobuf buildPartial() {
            SendCommandResultProtobuf sendCommandResultProtobuf = new SendCommandResultProtobuf(this);
            buildPartialRepeatedFields(sendCommandResultProtobuf);
            if (this.bitField0_ != 0) {
                buildPartial0(sendCommandResultProtobuf);
            }
            onBuilt();
            return sendCommandResultProtobuf;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder clearField(C4908q.g gVar) {
            return (Builder) super.clearField(gVar);
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public SendCommandResultProtobuf getDefaultInstanceForType() {
            return SendCommandResultProtobuf.getDefaultInstance();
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

        public SendCommandResultStatusProtobuf.Builder addStatusesBuilder(int i10) {
            return (SendCommandResultStatusProtobuf.Builder) getStatusesFieldBuilder().c(i10, SendCommandResultStatusProtobuf.getDefaultInstance());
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
            this.playerPath_ = null;
            C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c10 = this.playerPathBuilder_;
            if (c10 != null) {
                c10.f55632a = null;
                this.playerPathBuilder_ = null;
            }
            this.sendError_ = 0;
            z0<SendCommandResultStatusProtobuf, SendCommandResultStatusProtobuf.Builder, SendCommandResultStatusProtobufOrBuilder> z0Var = this.statusesBuilder_;
            if (z0Var == null) {
                this.statuses_ = Collections.EMPTY_LIST;
            } else {
                this.statuses_ = null;
                z0Var.h();
            }
            this.bitField0_ &= -5;
            this.sendErrorDescription_ = "";
            return this;
        }

        public Builder addStatuses(int i10, SendCommandResultStatusProtobuf sendCommandResultStatusProtobuf) {
            z0<SendCommandResultStatusProtobuf, SendCommandResultStatusProtobuf.Builder, SendCommandResultStatusProtobufOrBuilder> z0Var = this.statusesBuilder_;
            if (z0Var == null) {
                sendCommandResultStatusProtobuf.getClass();
                ensureStatusesIsMutable();
                this.statuses_.add(i10, sendCommandResultStatusProtobuf);
                onChanged();
                return this;
            }
            z0Var.e(i10, sendCommandResultStatusProtobuf);
            return this;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public Builder mo29clone() {
            return (Builder) super.mo29clone();
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public Builder mergeFrom(InterfaceC4883d0 interfaceC4883d0) {
            if (interfaceC4883d0 instanceof SendCommandResultProtobuf) {
                return mergeFrom((SendCommandResultProtobuf) interfaceC4883d0);
            }
            super.mergeFrom(interfaceC4883d0);
            return this;
        }

        public Builder setPlayerPath(NowPlayingPlayerPathProtobuf.Builder builder) {
            C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c10 = this.playerPathBuilder_;
            if (c10 == null) {
                this.playerPath_ = builder.build();
            } else {
                c10.i(builder.build());
            }
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        public Builder setStatuses(int i10, SendCommandResultStatusProtobuf.Builder builder) {
            z0<SendCommandResultStatusProtobuf, SendCommandResultStatusProtobuf.Builder, SendCommandResultStatusProtobufOrBuilder> z0Var = this.statusesBuilder_;
            if (z0Var == null) {
                ensureStatusesIsMutable();
                this.statuses_.set(i10, builder.build());
                onChanged();
                return this;
            }
            z0Var.t(i10, builder.build());
            return this;
        }

        private Builder(I.c cVar) {
            super(cVar);
            this.sendError_ = 0;
            this.statuses_ = Collections.EMPTY_LIST;
            this.sendErrorDescription_ = "";
            maybeForceBuilderInitialization();
        }

        public Builder mergeFrom(SendCommandResultProtobuf sendCommandResultProtobuf) {
            if (sendCommandResultProtobuf == SendCommandResultProtobuf.getDefaultInstance()) {
                return this;
            }
            if (sendCommandResultProtobuf.hasPlayerPath()) {
                mergePlayerPath(sendCommandResultProtobuf.getPlayerPath());
            }
            if (sendCommandResultProtobuf.hasSendError()) {
                setSendError(sendCommandResultProtobuf.getSendError());
            }
            if (this.statusesBuilder_ == null) {
                if (!sendCommandResultProtobuf.statuses_.isEmpty()) {
                    if (this.statuses_.isEmpty()) {
                        this.statuses_ = sendCommandResultProtobuf.statuses_;
                        this.bitField0_ &= -5;
                    } else {
                        ensureStatusesIsMutable();
                        this.statuses_.addAll(sendCommandResultProtobuf.statuses_);
                    }
                    onChanged();
                }
            } else if (!sendCommandResultProtobuf.statuses_.isEmpty()) {
                if (!this.statusesBuilder_.f56488b.isEmpty()) {
                    this.statusesBuilder_.b(sendCommandResultProtobuf.statuses_);
                } else {
                    this.statusesBuilder_.f56487a = null;
                    this.statusesBuilder_ = null;
                    this.statuses_ = sendCommandResultProtobuf.statuses_;
                    this.bitField0_ &= -5;
                    this.statusesBuilder_ = I.alwaysUseFieldBuilders ? getStatusesFieldBuilder() : null;
                }
            }
            if (sendCommandResultProtobuf.hasSendErrorDescription()) {
                this.sendErrorDescription_ = sendCommandResultProtobuf.sendErrorDescription_;
                this.bitField0_ |= 8;
                onChanged();
            }
            mo30mergeUnknownFields(sendCommandResultProtobuf.getUnknownFields());
            onChanged();
            return this;
        }

        public Builder addStatuses(SendCommandResultStatusProtobuf.Builder builder) {
            z0<SendCommandResultStatusProtobuf, SendCommandResultStatusProtobuf.Builder, SendCommandResultStatusProtobufOrBuilder> z0Var = this.statusesBuilder_;
            if (z0Var == null) {
                ensureStatusesIsMutable();
                this.statuses_.add(builder.build());
                onChanged();
                return this;
            }
            z0Var.f(builder.build());
            return this;
        }

        public Builder addStatuses(int i10, SendCommandResultStatusProtobuf.Builder builder) {
            z0<SendCommandResultStatusProtobuf, SendCommandResultStatusProtobuf.Builder, SendCommandResultStatusProtobufOrBuilder> z0Var = this.statusesBuilder_;
            if (z0Var == null) {
                ensureStatusesIsMutable();
                this.statuses_.add(i10, builder.build());
                onChanged();
                return this;
            }
            z0Var.e(i10, builder.build());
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
                                abstractC4892i.w(getPlayerPathFieldBuilder().d(), c4919x);
                                this.bitField0_ |= 1;
                            } else if (iF == 16) {
                                int iO = abstractC4892i.o();
                                if (SendCommandResultMessageProtobuf.SendError.forNumber(iO) == null) {
                                    mergeUnknownVarintField(2, iO);
                                } else {
                                    this.sendError_ = iO;
                                    this.bitField0_ |= 2;
                                }
                            } else if (iF == 26) {
                                SendCommandResultStatusProtobuf sendCommandResultStatusProtobuf = (SendCommandResultStatusProtobuf) abstractC4892i.v(SendCommandResultStatusProtobuf.PARSER, c4919x);
                                z0<SendCommandResultStatusProtobuf, SendCommandResultStatusProtobuf.Builder, SendCommandResultStatusProtobufOrBuilder> z0Var = this.statusesBuilder_;
                                if (z0Var == null) {
                                    ensureStatusesIsMutable();
                                    this.statuses_.add(sendCommandResultStatusProtobuf);
                                } else {
                                    z0Var.f(sendCommandResultStatusProtobuf);
                                }
                            } else if (iF != 34) {
                                if (!super.parseUnknownField(abstractC4892i, c4919x, iF)) {
                                }
                            } else {
                                this.sendErrorDescription_ = abstractC4892i.m();
                                this.bitField0_ |= 8;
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

    public /* synthetic */ SendCommandResultProtobuf(Builder builder) {
        this((I.b<?>) builder);
    }

    public static SendCommandResultProtobuf getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final C4908q.b getDescriptor() {
        return MRSendCommandResultMessageProtobuf.internal_static_SendCommandResultProtobuf_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static SendCommandResultProtobuf parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (SendCommandResultProtobuf) I.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static SendCommandResultProtobuf parseFrom(ByteBuffer byteBuffer) throws L {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InterfaceC4912s0<SendCommandResultProtobuf> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC4876a
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SendCommandResultProtobuf)) {
            return super.equals(obj);
        }
        SendCommandResultProtobuf sendCommandResultProtobuf = (SendCommandResultProtobuf) obj;
        if (hasPlayerPath() != sendCommandResultProtobuf.hasPlayerPath()) {
            return false;
        }
        if ((hasPlayerPath() && !getPlayerPath().equals(sendCommandResultProtobuf.getPlayerPath())) || hasSendError() != sendCommandResultProtobuf.hasSendError()) {
            return false;
        }
        if ((!hasSendError() || this.sendError_ == sendCommandResultProtobuf.sendError_) && getStatusesList().equals(sendCommandResultProtobuf.getStatusesList()) && hasSendErrorDescription() == sendCommandResultProtobuf.hasSendErrorDescription()) {
            return (!hasSendErrorDescription() || getSendErrorDescription().equals(sendCommandResultProtobuf.getSendErrorDescription())) && getUnknownFields().equals(sendCommandResultProtobuf.getUnknownFields());
        }
        return false;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
    public InterfaceC4912s0<SendCommandResultProtobuf> getParserForType() {
        return PARSER;
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultProtobufOrBuilder
    public NowPlayingPlayerPathProtobuf getPlayerPath() {
        NowPlayingPlayerPathProtobuf nowPlayingPlayerPathProtobuf = this.playerPath_;
        return nowPlayingPlayerPathProtobuf == null ? NowPlayingPlayerPathProtobuf.getDefaultInstance() : nowPlayingPlayerPathProtobuf;
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultProtobufOrBuilder
    public NowPlayingPlayerPathProtobufOrBuilder getPlayerPathOrBuilder() {
        NowPlayingPlayerPathProtobuf nowPlayingPlayerPathProtobuf = this.playerPath_;
        return nowPlayingPlayerPathProtobuf == null ? NowPlayingPlayerPathProtobuf.getDefaultInstance() : nowPlayingPlayerPathProtobuf;
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultProtobufOrBuilder
    public SendCommandResultMessageProtobuf.SendError getSendError() {
        SendCommandResultMessageProtobuf.SendError sendErrorForNumber = SendCommandResultMessageProtobuf.SendError.forNumber(this.sendError_);
        return sendErrorForNumber == null ? SendCommandResultMessageProtobuf.SendError.SendError_None : sendErrorForNumber;
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultProtobufOrBuilder
    public String getSendErrorDescription() {
        Object obj = this.sendErrorDescription_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
        abstractC4890h.getClass();
        String strB = abstractC4890h.B(K.f55772a);
        if (abstractC4890h.r()) {
            this.sendErrorDescription_ = strB;
        }
        return strB;
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultProtobufOrBuilder
    public AbstractC4890h getSendErrorDescriptionBytes() {
        Object obj = this.sendErrorDescription_;
        if (!(obj instanceof String)) {
            return (AbstractC4890h) obj;
        }
        AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
        this.sendErrorDescription_ = c0647hG;
        return c0647hG;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public int getSerializedSize() {
        int i10 = this.memoizedSize;
        if (i10 != -1) {
            return i10;
        }
        int iO = (this.bitField0_ & 1) != 0 ? AbstractC4896k.o(1, getPlayerPath()) : 0;
        if ((this.bitField0_ & 2) != 0) {
            iO += AbstractC4896k.f(2, this.sendError_);
        }
        for (int i11 = 0; i11 < this.statuses_.size(); i11++) {
            iO += AbstractC4896k.o(3, this.statuses_.get(i11));
        }
        if ((this.bitField0_ & 4) != 0) {
            iO += I.computeStringSize(4, this.sendErrorDescription_);
        }
        int serializedSize = getUnknownFields().getSerializedSize() + iO;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultProtobufOrBuilder
    public SendCommandResultStatusProtobuf getStatuses(int i10) {
        return this.statuses_.get(i10);
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultProtobufOrBuilder
    public int getStatusesCount() {
        return this.statuses_.size();
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultProtobufOrBuilder
    public List<SendCommandResultStatusProtobuf> getStatusesList() {
        return this.statuses_;
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultProtobufOrBuilder
    public SendCommandResultStatusProtobufOrBuilder getStatusesOrBuilder(int i10) {
        return this.statuses_.get(i10);
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultProtobufOrBuilder
    public List<? extends SendCommandResultStatusProtobufOrBuilder> getStatusesOrBuilderList() {
        return this.statuses_;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final M0 getUnknownFields() {
        return this.unknownFields;
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultProtobufOrBuilder
    public boolean hasPlayerPath() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultProtobufOrBuilder
    public boolean hasSendError() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultProtobufOrBuilder
    public boolean hasSendErrorDescription() {
        return (this.bitField0_ & 4) != 0;
    }

    @Override // com.google.protobuf.AbstractC4876a
    public int hashCode() {
        int i10 = this.memoizedHashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = getDescriptor().hashCode() + 779;
        if (hasPlayerPath()) {
            iHashCode = b.a(iHashCode, 37, 1, 53) + getPlayerPath().hashCode();
        }
        if (hasSendError()) {
            iHashCode = b.a(iHashCode, 37, 2, 53) + this.sendError_;
        }
        if (getStatusesCount() > 0) {
            iHashCode = b.a(iHashCode, 37, 3, 53) + getStatusesList().hashCode();
        }
        if (hasSendErrorDescription()) {
            iHashCode = b.a(iHashCode, 37, 4, 53) + getSendErrorDescription().hashCode();
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.I
    public I.f internalGetFieldAccessorTable() {
        I.f fVar = MRSendCommandResultMessageProtobuf.internal_static_SendCommandResultProtobuf_fieldAccessorTable;
        fVar.c(SendCommandResultProtobuf.class, Builder.class);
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
        for (int i10 = 0; i10 < getStatusesCount(); i10++) {
            if (!getStatuses(i10).isInitialized()) {
                this.memoizedIsInitialized = (byte) 0;
                return false;
            }
        }
        this.memoizedIsInitialized = (byte) 1;
        return true;
    }

    @Override // com.google.protobuf.I
    public Object newInstance(I.g gVar) {
        return new SendCommandResultProtobuf();
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public void writeTo(AbstractC4896k abstractC4896k) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            abstractC4896k.J(1, getPlayerPath());
        }
        if ((this.bitField0_ & 2) != 0) {
            abstractC4896k.H(2, this.sendError_);
        }
        for (int i10 = 0; i10 < this.statuses_.size(); i10++) {
            abstractC4896k.J(3, this.statuses_.get(i10));
        }
        if ((this.bitField0_ & 4) != 0) {
            I.writeString(abstractC4896k, 4, this.sendErrorDescription_);
        }
        getUnknownFields().writeTo(abstractC4896k);
    }

    private SendCommandResultProtobuf(I.b<?> bVar) {
        super(bVar);
        this.sendError_ = 0;
        this.sendErrorDescription_ = "";
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(SendCommandResultProtobuf sendCommandResultProtobuf) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(sendCommandResultProtobuf);
    }

    public static SendCommandResultProtobuf parseFrom(ByteBuffer byteBuffer, C4919x c4919x) throws L {
        return PARSER.parseFrom(byteBuffer, c4919x);
    }

    public static SendCommandResultProtobuf parseDelimitedFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (SendCommandResultProtobuf) I.parseDelimitedWithIOException(PARSER, inputStream, c4919x);
    }

    public static SendCommandResultProtobuf parseFrom(AbstractC4890h abstractC4890h) throws L {
        return PARSER.parseFrom(abstractC4890h);
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public SendCommandResultProtobuf getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder toBuilder() {
        int i10 = 0;
        return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
    }

    public static SendCommandResultProtobuf parseFrom(AbstractC4890h abstractC4890h, C4919x c4919x) throws L {
        return PARSER.parseFrom(abstractC4890h, c4919x);
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static SendCommandResultProtobuf parseFrom(byte[] bArr) throws L {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.I
    public Builder newBuilderForType(I.c cVar) {
        return new Builder(cVar, 0);
    }

    private SendCommandResultProtobuf() {
        this.sendError_ = 0;
        this.sendErrorDescription_ = "";
        this.memoizedIsInitialized = (byte) -1;
        this.sendError_ = 0;
        this.statuses_ = Collections.EMPTY_LIST;
        this.sendErrorDescription_ = "";
    }

    public static SendCommandResultProtobuf parseFrom(byte[] bArr, C4919x c4919x) throws L {
        return PARSER.parseFrom(bArr, c4919x);
    }

    public static SendCommandResultProtobuf parseFrom(InputStream inputStream) throws IOException {
        return (SendCommandResultProtobuf) I.parseWithIOException(PARSER, inputStream);
    }

    public static SendCommandResultProtobuf parseFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (SendCommandResultProtobuf) I.parseWithIOException(PARSER, inputStream, c4919x);
    }

    public static SendCommandResultProtobuf parseFrom(AbstractC4892i abstractC4892i) throws IOException {
        return (SendCommandResultProtobuf) I.parseWithIOException(PARSER, abstractC4892i);
    }

    public static SendCommandResultProtobuf parseFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
        return (SendCommandResultProtobuf) I.parseWithIOException(PARSER, abstractC4892i, c4919x);
    }
}
