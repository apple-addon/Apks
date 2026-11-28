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
import com.google.protobuf.C18007q;
import com.google.protobuf.C18021x;
import com.google.protobuf.C18026z0;
import com.google.protobuf.InterfaceC17982d0;
import com.google.protobuf.InterfaceC18012s0;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p155H4.C1894b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class SendCommandResultProtobuf extends AbstractC17945I implements SendCommandResultProtobufOrBuilder {
    private static final SendCommandResultProtobuf DEFAULT_INSTANCE = new SendCommandResultProtobuf();

    @Deprecated
    public static final InterfaceC18012s0<SendCommandResultProtobuf> PARSER = new AbstractC17979c<SendCommandResultProtobuf>() { // from class: com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf.1
        @Override // com.google.protobuf.InterfaceC18012s0
        public SendCommandResultProtobuf parsePartialFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws C17951L {
            Builder builderNewBuilder = SendCommandResultProtobuf.newBuilder();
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
    public static final class Builder extends AbstractC17945I.b<Builder> implements SendCommandResultProtobufOrBuilder {
        private int bitField0_;
        private C17934C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> playerPathBuilder_;
        private NowPlayingPlayerPathProtobuf playerPath_;
        private Object sendErrorDescription_;
        private int sendError_;
        private C18026z0<SendCommandResultStatusProtobuf, SendCommandResultStatusProtobuf.Builder, SendCommandResultStatusProtobufOrBuilder> statusesBuilder_;
        private List<SendCommandResultStatusProtobuf> statuses_;

        public /* synthetic */ Builder(int i10) {
            this();
        }

        private void buildPartial0(SendCommandResultProtobuf sendCommandResultProtobuf) {
            int i10;
            int i11 = this.bitField0_;
            if ((i11 & 1) != 0) {
                C17934C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c17934c0 = this.playerPathBuilder_;
                sendCommandResultProtobuf.playerPath_ = c17934c0 == null ? this.playerPath_ : (NowPlayingPlayerPathProtobuf) c17934c0.m23146b();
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
            C18026z0<SendCommandResultStatusProtobuf, SendCommandResultStatusProtobuf.Builder, SendCommandResultStatusProtobufOrBuilder> c18026z0 = this.statusesBuilder_;
            if (c18026z0 != null) {
                sendCommandResultProtobuf.statuses_ = c18026z0.m23998g();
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

        public static final C18007q.b getDescriptor() {
            return MRSendCommandResultMessageProtobuf.internal_static_SendCommandResultProtobuf_descriptor;
        }

        private C17934C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> getPlayerPathFieldBuilder() {
            if (this.playerPathBuilder_ == null) {
                this.playerPathBuilder_ = new C17934C0<>(getPlayerPath(), getParentForChildren(), isClean());
                this.playerPath_ = null;
            }
            return this.playerPathBuilder_;
        }

        private C18026z0<SendCommandResultStatusProtobuf, SendCommandResultStatusProtobuf.Builder, SendCommandResultStatusProtobufOrBuilder> getStatusesFieldBuilder() {
            if (this.statusesBuilder_ == null) {
                this.statusesBuilder_ = new C18026z0<>(this.statuses_, (this.bitField0_ & 4) != 0, getParentForChildren(), isClean());
                this.statuses_ = null;
            }
            return this.statusesBuilder_;
        }

        private void maybeForceBuilderInitialization() {
            if (AbstractC17945I.alwaysUseFieldBuilders) {
                getPlayerPathFieldBuilder();
                getStatusesFieldBuilder();
            }
        }

        public Builder addAllStatuses(Iterable<? extends SendCommandResultStatusProtobuf> iterable) {
            C18026z0<SendCommandResultStatusProtobuf, SendCommandResultStatusProtobuf.Builder, SendCommandResultStatusProtobufOrBuilder> c18026z0 = this.statusesBuilder_;
            if (c18026z0 != null) {
                c18026z0.m23993b(iterable);
                return this;
            }
            ensureStatusesIsMutable();
            AbstractC17977b.a.addAll((Iterable) iterable, (List) this.statuses_);
            onChanged();
            return this;
        }

        public Builder addStatuses(SendCommandResultStatusProtobuf sendCommandResultStatusProtobuf) {
            C18026z0<SendCommandResultStatusProtobuf, SendCommandResultStatusProtobuf.Builder, SendCommandResultStatusProtobufOrBuilder> c18026z0 = this.statusesBuilder_;
            if (c18026z0 != null) {
                c18026z0.m23997f(sendCommandResultStatusProtobuf);
                return this;
            }
            sendCommandResultStatusProtobuf.getClass();
            ensureStatusesIsMutable();
            this.statuses_.add(sendCommandResultStatusProtobuf);
            onChanged();
            return this;
        }

        public SendCommandResultStatusProtobuf.Builder addStatusesBuilder() {
            return (SendCommandResultStatusProtobuf.Builder) getStatusesFieldBuilder().m23995d(SendCommandResultStatusProtobuf.getDefaultInstance());
        }

        public Builder clearPlayerPath() {
            this.bitField0_ &= -2;
            this.playerPath_ = null;
            C17934C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c17934c0 = this.playerPathBuilder_;
            if (c17934c0 != null) {
                c17934c0.f57109a = null;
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
            C18026z0<SendCommandResultStatusProtobuf, SendCommandResultStatusProtobuf.Builder, SendCommandResultStatusProtobufOrBuilder> c18026z0 = this.statusesBuilder_;
            if (c18026z0 != null) {
                c18026z0.m23999h();
                return this;
            }
            this.statuses_ = Collections.EMPTY_LIST;
            this.bitField0_ &= -5;
            onChanged();
            return this;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public C18007q.b getDescriptorForType() {
            return MRSendCommandResultMessageProtobuf.internal_static_SendCommandResultProtobuf_descriptor;
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultProtobufOrBuilder
        public NowPlayingPlayerPathProtobuf getPlayerPath() {
            C17934C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c17934c0 = this.playerPathBuilder_;
            if (c17934c0 != null) {
                return (NowPlayingPlayerPathProtobuf) c17934c0.m23149e();
            }
            NowPlayingPlayerPathProtobuf nowPlayingPlayerPathProtobuf = this.playerPath_;
            return nowPlayingPlayerPathProtobuf == null ? NowPlayingPlayerPathProtobuf.getDefaultInstance() : nowPlayingPlayerPathProtobuf;
        }

        public NowPlayingPlayerPathProtobuf.Builder getPlayerPathBuilder() {
            this.bitField0_ |= 1;
            onChanged();
            return (NowPlayingPlayerPathProtobuf.Builder) getPlayerPathFieldBuilder().m23148d();
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultProtobufOrBuilder
        public NowPlayingPlayerPathProtobufOrBuilder getPlayerPathOrBuilder() {
            C17934C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c17934c0 = this.playerPathBuilder_;
            if (c17934c0 != null) {
                return (NowPlayingPlayerPathProtobufOrBuilder) c17934c0.m23150f();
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
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.sendErrorDescription_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultProtobufOrBuilder
        public AbstractC17989h getSendErrorDescriptionBytes() {
            Object obj = this.sendErrorDescription_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.sendErrorDescription_ = hVarM23436g;
            return hVarM23436g;
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultProtobufOrBuilder
        public SendCommandResultStatusProtobuf getStatuses(int i10) {
            C18026z0<SendCommandResultStatusProtobuf, SendCommandResultStatusProtobuf.Builder, SendCommandResultStatusProtobufOrBuilder> c18026z0 = this.statusesBuilder_;
            return c18026z0 == null ? this.statuses_.get(i10) : (SendCommandResultStatusProtobuf) c18026z0.m24004m(i10, false);
        }

        public SendCommandResultStatusProtobuf.Builder getStatusesBuilder(int i10) {
            return (SendCommandResultStatusProtobuf.Builder) getStatusesFieldBuilder().m24002k(i10);
        }

        public List<SendCommandResultStatusProtobuf.Builder> getStatusesBuilderList() {
            return getStatusesFieldBuilder().m24003l();
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultProtobufOrBuilder
        public int getStatusesCount() {
            C18026z0<SendCommandResultStatusProtobuf, SendCommandResultStatusProtobuf.Builder, SendCommandResultStatusProtobufOrBuilder> c18026z0 = this.statusesBuilder_;
            return c18026z0 == null ? this.statuses_.size() : c18026z0.f57985b.size();
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultProtobufOrBuilder
        public List<SendCommandResultStatusProtobuf> getStatusesList() {
            C18026z0<SendCommandResultStatusProtobuf, SendCommandResultStatusProtobuf.Builder, SendCommandResultStatusProtobufOrBuilder> c18026z0 = this.statusesBuilder_;
            return c18026z0 == null ? Collections.unmodifiableList(this.statuses_) : c18026z0.m24005n();
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultProtobufOrBuilder
        public SendCommandResultStatusProtobufOrBuilder getStatusesOrBuilder(int i10) {
            C18026z0<SendCommandResultStatusProtobuf, SendCommandResultStatusProtobuf.Builder, SendCommandResultStatusProtobufOrBuilder> c18026z0 = this.statusesBuilder_;
            return c18026z0 == null ? this.statuses_.get(i10) : (SendCommandResultStatusProtobufOrBuilder) c18026z0.m24006o(i10);
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultProtobufOrBuilder
        public List<? extends SendCommandResultStatusProtobufOrBuilder> getStatusesOrBuilderList() {
            C18026z0<SendCommandResultStatusProtobuf, SendCommandResultStatusProtobuf.Builder, SendCommandResultStatusProtobufOrBuilder> c18026z0 = this.statusesBuilder_;
            return c18026z0 != null ? c18026z0.m24007p() : Collections.unmodifiableList(this.statuses_);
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

        @Override // com.google.protobuf.AbstractC17945I.b
        public AbstractC17945I.f internalGetFieldAccessorTable() {
            AbstractC17945I.f fVar = MRSendCommandResultMessageProtobuf.internal_static_SendCommandResultProtobuf_fieldAccessorTable;
            fVar.m23256c(SendCommandResultProtobuf.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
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
            C17934C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c17934c0 = this.playerPathBuilder_;
            if (c17934c0 != null) {
                c17934c0.m23151g(nowPlayingPlayerPathProtobuf);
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
            C18026z0<SendCommandResultStatusProtobuf, SendCommandResultStatusProtobuf.Builder, SendCommandResultStatusProtobufOrBuilder> c18026z0 = this.statusesBuilder_;
            if (c18026z0 != null) {
                c18026z0.m24010s(i10);
                return this;
            }
            ensureStatusesIsMutable();
            this.statuses_.remove(i10);
            onChanged();
            return this;
        }

        public Builder setPlayerPath(NowPlayingPlayerPathProtobuf nowPlayingPlayerPathProtobuf) {
            C17934C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c17934c0 = this.playerPathBuilder_;
            if (c17934c0 == null) {
                nowPlayingPlayerPathProtobuf.getClass();
                this.playerPath_ = nowPlayingPlayerPathProtobuf;
            } else {
                c17934c0.m23153i(nowPlayingPlayerPathProtobuf);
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

        public Builder setSendErrorDescriptionBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.sendErrorDescription_ = abstractC17989h;
            this.bitField0_ |= 8;
            onChanged();
            return this;
        }

        public Builder setStatuses(int i10, SendCommandResultStatusProtobuf sendCommandResultStatusProtobuf) {
            C18026z0<SendCommandResultStatusProtobuf, SendCommandResultStatusProtobuf.Builder, SendCommandResultStatusProtobufOrBuilder> c18026z0 = this.statusesBuilder_;
            if (c18026z0 != null) {
                c18026z0.m24011t(i10, sendCommandResultStatusProtobuf);
                return this;
            }
            sendCommandResultStatusProtobuf.getClass();
            ensureStatusesIsMutable();
            this.statuses_.set(i10, sendCommandResultStatusProtobuf);
            onChanged();
            return this;
        }

        public /* synthetic */ Builder(AbstractC17945I.c cVar, int i10) {
            this(cVar);
        }

        private Builder() {
            this.sendError_ = 0;
            this.statuses_ = Collections.EMPTY_LIST;
            this.sendErrorDescription_ = "";
            maybeForceBuilderInitialization();
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
        public Builder addRepeatedField(C18007q.g gVar, Object obj) {
            return (Builder) super.addRepeatedField(gVar, obj);
        }

        @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
        public SendCommandResultProtobuf build() {
            SendCommandResultProtobuf sendCommandResultProtobufBuildPartial = buildPartial();
            if (sendCommandResultProtobufBuildPartial.isInitialized()) {
                return sendCommandResultProtobufBuildPartial;
            }
            throw AbstractC17975a.a.newUninitializedMessageException((InterfaceC17982d0) sendCommandResultProtobufBuildPartial);
        }

        @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
        public SendCommandResultProtobuf buildPartial() {
            SendCommandResultProtobuf sendCommandResultProtobuf = new SendCommandResultProtobuf(this);
            buildPartialRepeatedFields(sendCommandResultProtobuf);
            if (this.bitField0_ != 0) {
                buildPartial0(sendCommandResultProtobuf);
            }
            onBuilt();
            return sendCommandResultProtobuf;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
        public Builder clearField(C18007q.g gVar) {
            return (Builder) super.clearField(gVar);
        }

        @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public SendCommandResultProtobuf getDefaultInstanceForType() {
            return SendCommandResultProtobuf.getDefaultInstance();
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

        public SendCommandResultStatusProtobuf.Builder addStatusesBuilder(int i10) {
            return (SendCommandResultStatusProtobuf.Builder) getStatusesFieldBuilder().m23994c(i10, SendCommandResultStatusProtobuf.getDefaultInstance());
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
            this.playerPath_ = null;
            C17934C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c17934c0 = this.playerPathBuilder_;
            if (c17934c0 != null) {
                c17934c0.f57109a = null;
                this.playerPathBuilder_ = null;
            }
            this.sendError_ = 0;
            C18026z0<SendCommandResultStatusProtobuf, SendCommandResultStatusProtobuf.Builder, SendCommandResultStatusProtobufOrBuilder> c18026z0 = this.statusesBuilder_;
            if (c18026z0 == null) {
                this.statuses_ = Collections.EMPTY_LIST;
            } else {
                this.statuses_ = null;
                c18026z0.m23999h();
            }
            this.bitField0_ &= -5;
            this.sendErrorDescription_ = "";
            return this;
        }

        public Builder addStatuses(int i10, SendCommandResultStatusProtobuf sendCommandResultStatusProtobuf) {
            C18026z0<SendCommandResultStatusProtobuf, SendCommandResultStatusProtobuf.Builder, SendCommandResultStatusProtobufOrBuilder> c18026z0 = this.statusesBuilder_;
            if (c18026z0 == null) {
                sendCommandResultStatusProtobuf.getClass();
                ensureStatusesIsMutable();
                this.statuses_.add(i10, sendCommandResultStatusProtobuf);
                onChanged();
                return this;
            }
            c18026z0.m23996e(i10, sendCommandResultStatusProtobuf);
            return this;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a, com.google.protobuf.AbstractC17977b.a
        /* JADX INFO: renamed from: clone */
        public Builder mo32334clone() {
            return (Builder) super.mo32334clone();
        }

        @Override // com.google.protobuf.AbstractC17975a.a, com.google.protobuf.InterfaceC17982d0.a
        public Builder mergeFrom(InterfaceC17982d0 interfaceC17982d0) {
            if (interfaceC17982d0 instanceof SendCommandResultProtobuf) {
                return mergeFrom((SendCommandResultProtobuf) interfaceC17982d0);
            }
            super.mergeFrom(interfaceC17982d0);
            return this;
        }

        public Builder setPlayerPath(NowPlayingPlayerPathProtobuf.Builder builder) {
            C17934C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c17934c0 = this.playerPathBuilder_;
            if (c17934c0 == null) {
                this.playerPath_ = builder.build();
            } else {
                c17934c0.m23153i(builder.build());
            }
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        public Builder setStatuses(int i10, SendCommandResultStatusProtobuf.Builder builder) {
            C18026z0<SendCommandResultStatusProtobuf, SendCommandResultStatusProtobuf.Builder, SendCommandResultStatusProtobufOrBuilder> c18026z0 = this.statusesBuilder_;
            if (c18026z0 == null) {
                ensureStatusesIsMutable();
                this.statuses_.set(i10, builder.build());
                onChanged();
                return this;
            }
            c18026z0.m24011t(i10, builder.build());
            return this;
        }

        private Builder(AbstractC17945I.c cVar) {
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
                if (!this.statusesBuilder_.f57985b.isEmpty()) {
                    this.statusesBuilder_.m23993b(sendCommandResultProtobuf.statuses_);
                } else {
                    this.statusesBuilder_.f57984a = null;
                    this.statusesBuilder_ = null;
                    this.statuses_ = sendCommandResultProtobuf.statuses_;
                    this.bitField0_ &= -5;
                    this.statusesBuilder_ = AbstractC17945I.alwaysUseFieldBuilders ? getStatusesFieldBuilder() : null;
                }
            }
            if (sendCommandResultProtobuf.hasSendErrorDescription()) {
                this.sendErrorDescription_ = sendCommandResultProtobuf.sendErrorDescription_;
                this.bitField0_ |= 8;
                onChanged();
            }
            mo32335mergeUnknownFields(sendCommandResultProtobuf.getUnknownFields());
            onChanged();
            return this;
        }

        public Builder addStatuses(SendCommandResultStatusProtobuf.Builder builder) {
            C18026z0<SendCommandResultStatusProtobuf, SendCommandResultStatusProtobuf.Builder, SendCommandResultStatusProtobufOrBuilder> c18026z0 = this.statusesBuilder_;
            if (c18026z0 == null) {
                ensureStatusesIsMutable();
                this.statuses_.add(builder.build());
                onChanged();
                return this;
            }
            c18026z0.m23997f(builder.build());
            return this;
        }

        public Builder addStatuses(int i10, SendCommandResultStatusProtobuf.Builder builder) {
            C18026z0<SendCommandResultStatusProtobuf, SendCommandResultStatusProtobuf.Builder, SendCommandResultStatusProtobufOrBuilder> c18026z0 = this.statusesBuilder_;
            if (c18026z0 == null) {
                ensureStatusesIsMutable();
                this.statuses_.add(i10, builder.build());
                onChanged();
                return this;
            }
            c18026z0.m23996e(i10, builder.build());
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
                                abstractC17991i.mo23483w(getPlayerPathFieldBuilder().m23148d(), c18021x);
                                this.bitField0_ |= 1;
                            } else if (iMo23461F == 16) {
                                int iMo23475o = abstractC17991i.mo23475o();
                                if (SendCommandResultMessageProtobuf.SendError.forNumber(iMo23475o) == null) {
                                    mergeUnknownVarintField(2, iMo23475o);
                                } else {
                                    this.sendError_ = iMo23475o;
                                    this.bitField0_ |= 2;
                                }
                            } else if (iMo23461F == 26) {
                                SendCommandResultStatusProtobuf sendCommandResultStatusProtobuf = (SendCommandResultStatusProtobuf) abstractC17991i.mo23482v(SendCommandResultStatusProtobuf.PARSER, c18021x);
                                C18026z0<SendCommandResultStatusProtobuf, SendCommandResultStatusProtobuf.Builder, SendCommandResultStatusProtobufOrBuilder> c18026z0 = this.statusesBuilder_;
                                if (c18026z0 == null) {
                                    ensureStatusesIsMutable();
                                    this.statuses_.add(sendCommandResultStatusProtobuf);
                                } else {
                                    c18026z0.m23997f(sendCommandResultStatusProtobuf);
                                }
                            } else if (iMo23461F != 34) {
                                if (!super.parseUnknownField(abstractC17991i, c18021x, iMo23461F)) {
                                }
                            } else {
                                this.sendErrorDescription_ = abstractC17991i.mo23473m();
                                this.bitField0_ |= 8;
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

    public /* synthetic */ SendCommandResultProtobuf(Builder builder) {
        this((AbstractC17945I.b<?>) builder);
    }

    public static SendCommandResultProtobuf getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final C18007q.b getDescriptor() {
        return MRSendCommandResultMessageProtobuf.internal_static_SendCommandResultProtobuf_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static SendCommandResultProtobuf parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (SendCommandResultProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static SendCommandResultProtobuf parseFrom(ByteBuffer byteBuffer) throws C17951L {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InterfaceC18012s0<SendCommandResultProtobuf> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC17975a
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

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17988g0
    public InterfaceC18012s0<SendCommandResultProtobuf> getParserForType() {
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
        AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
        abstractC17989h.getClass();
        String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
        if (abstractC17989h.mo23444r()) {
            this.sendErrorDescription_ = strM23438B;
        }
        return strM23438B;
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultProtobufOrBuilder
    public AbstractC17989h getSendErrorDescriptionBytes() {
        Object obj = this.sendErrorDescription_;
        if (!(obj instanceof String)) {
            return (AbstractC17989h) obj;
        }
        AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
        this.sendErrorDescription_ = hVarM23436g;
        return hVarM23436g;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
    public int getSerializedSize() {
        int i10 = this.memoizedSize;
        if (i10 != -1) {
            return i10;
        }
        int iM23572o = (this.bitField0_ & 1) != 0 ? AbstractC17995k.m23572o(1, getPlayerPath()) : 0;
        if ((this.bitField0_ & 2) != 0) {
            iM23572o += AbstractC17995k.m23563f(2, this.sendError_);
        }
        for (int i11 = 0; i11 < this.statuses_.size(); i11++) {
            iM23572o += AbstractC17995k.m23572o(3, this.statuses_.get(i11));
        }
        if ((this.bitField0_ & 4) != 0) {
            iM23572o += AbstractC17945I.computeStringSize(4, this.sendErrorDescription_);
        }
        int serializedSize = getUnknownFields().getSerializedSize() + iM23572o;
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

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final C17954M0 getUnknownFields() {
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

    @Override // com.google.protobuf.AbstractC17975a
    public int hashCode() {
        int i10 = this.memoizedHashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = getDescriptor().hashCode() + 779;
        if (hasPlayerPath()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 1, 53) + getPlayerPath().hashCode();
        }
        if (hasSendError()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 2, 53) + this.sendError_;
        }
        if (getStatusesCount() > 0) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 3, 53) + getStatusesList().hashCode();
        }
        if (hasSendErrorDescription()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 4, 53) + getSendErrorDescription().hashCode();
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.AbstractC17945I
    public AbstractC17945I.f internalGetFieldAccessorTable() {
        AbstractC17945I.f fVar = MRSendCommandResultMessageProtobuf.internal_static_SendCommandResultProtobuf_fieldAccessorTable;
        fVar.m23256c(SendCommandResultProtobuf.class, Builder.class);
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
        for (int i10 = 0; i10 < getStatusesCount(); i10++) {
            if (!getStatuses(i10).isInitialized()) {
                this.memoizedIsInitialized = (byte) 0;
                return false;
            }
        }
        this.memoizedIsInitialized = (byte) 1;
        return true;
    }

    @Override // com.google.protobuf.AbstractC17945I
    public Object newInstance(AbstractC17945I.g gVar) {
        return new SendCommandResultProtobuf();
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
    public void writeTo(AbstractC17995k abstractC17995k) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            abstractC17995k.mo23588J(1, getPlayerPath());
        }
        if ((this.bitField0_ & 2) != 0) {
            abstractC17995k.mo23586H(2, this.sendError_);
        }
        for (int i10 = 0; i10 < this.statuses_.size(); i10++) {
            abstractC17995k.mo23588J(3, this.statuses_.get(i10));
        }
        if ((this.bitField0_ & 4) != 0) {
            AbstractC17945I.writeString(abstractC17995k, 4, this.sendErrorDescription_);
        }
        getUnknownFields().writeTo(abstractC17995k);
    }

    private SendCommandResultProtobuf(AbstractC17945I.b<?> bVar) {
        super(bVar);
        this.sendError_ = 0;
        this.sendErrorDescription_ = "";
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(SendCommandResultProtobuf sendCommandResultProtobuf) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(sendCommandResultProtobuf);
    }

    public static SendCommandResultProtobuf parseFrom(ByteBuffer byteBuffer, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(byteBuffer, c18021x);
    }

    public static SendCommandResultProtobuf parseDelimitedFrom(InputStream inputStream, C18021x c18021x) throws IOException {
        return (SendCommandResultProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream, c18021x);
    }

    public static SendCommandResultProtobuf parseFrom(AbstractC17989h abstractC17989h) throws C17951L {
        return PARSER.parseFrom(abstractC17989h);
    }

    @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public SendCommandResultProtobuf getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
    public Builder toBuilder() {
        int i10 = 0;
        return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
    }

    public static SendCommandResultProtobuf parseFrom(AbstractC17989h abstractC17989h, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(abstractC17989h, c18021x);
    }

    @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static SendCommandResultProtobuf parseFrom(byte[] bArr) throws C17951L {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.AbstractC17945I
    public Builder newBuilderForType(AbstractC17945I.c cVar) {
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

    public static SendCommandResultProtobuf parseFrom(byte[] bArr, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(bArr, c18021x);
    }

    public static SendCommandResultProtobuf parseFrom(InputStream inputStream) throws IOException {
        return (SendCommandResultProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream);
    }

    public static SendCommandResultProtobuf parseFrom(InputStream inputStream, C18021x c18021x) throws IOException {
        return (SendCommandResultProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream, c18021x);
    }

    public static SendCommandResultProtobuf parseFrom(AbstractC17991i abstractC17991i) throws IOException {
        return (SendCommandResultProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i);
    }

    public static SendCommandResultProtobuf parseFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws IOException {
        return (SendCommandResultProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i, c18021x);
    }
}
