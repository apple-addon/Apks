package com.apple.android.music.remoteclient.generated;

import com.google.protobuf.AbstractC17945I;
import com.google.protobuf.AbstractC17975a;
import com.google.protobuf.AbstractC17977b;
import com.google.protobuf.AbstractC17979c;
import com.google.protobuf.AbstractC17989h;
import com.google.protobuf.AbstractC17991i;
import com.google.protobuf.AbstractC17995k;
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
public final class SendCommandResultHandlerDialogProtobuf extends AbstractC17945I implements SendCommandResultHandlerDialogProtobufOrBuilder {
    public static final int ACTIONS_FIELD_NUMBER = 1;
    public static final int LOCALIZEDMESSAGE_FIELD_NUMBER = 3;
    public static final int LOCALIZEDTITLE_FIELD_NUMBER = 2;
    private static final long serialVersionUID = 0;
    private List<SendCommandResultHandlerDialogActionProtobuf> actions_;
    private int bitField0_;
    private volatile Object localizedMessage_;
    private volatile Object localizedTitle_;
    private byte memoizedIsInitialized;
    private static final SendCommandResultHandlerDialogProtobuf DEFAULT_INSTANCE = new SendCommandResultHandlerDialogProtobuf();

    @Deprecated
    public static final InterfaceC18012s0<SendCommandResultHandlerDialogProtobuf> PARSER = new AbstractC17979c<SendCommandResultHandlerDialogProtobuf>() { // from class: com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf.1
        @Override // com.google.protobuf.InterfaceC18012s0
        public SendCommandResultHandlerDialogProtobuf parsePartialFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws C17951L {
            Builder builderNewBuilder = SendCommandResultHandlerDialogProtobuf.newBuilder();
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
    public static final class Builder extends AbstractC17945I.b<Builder> implements SendCommandResultHandlerDialogProtobufOrBuilder {
        private C18026z0<SendCommandResultHandlerDialogActionProtobuf, SendCommandResultHandlerDialogActionProtobuf.Builder, SendCommandResultHandlerDialogActionProtobufOrBuilder> actionsBuilder_;
        private List<SendCommandResultHandlerDialogActionProtobuf> actions_;
        private int bitField0_;
        private Object localizedMessage_;
        private Object localizedTitle_;

        public /* synthetic */ Builder(int i10) {
            this();
        }

        private void buildPartial0(SendCommandResultHandlerDialogProtobuf sendCommandResultHandlerDialogProtobuf) {
            int i10;
            int i11 = this.bitField0_;
            if ((i11 & 2) != 0) {
                sendCommandResultHandlerDialogProtobuf.localizedTitle_ = this.localizedTitle_;
                i10 = 1;
            } else {
                i10 = 0;
            }
            if ((i11 & 4) != 0) {
                sendCommandResultHandlerDialogProtobuf.localizedMessage_ = this.localizedMessage_;
                i10 |= 2;
            }
            sendCommandResultHandlerDialogProtobuf.bitField0_ |= i10;
        }

        private void buildPartialRepeatedFields(SendCommandResultHandlerDialogProtobuf sendCommandResultHandlerDialogProtobuf) {
            C18026z0<SendCommandResultHandlerDialogActionProtobuf, SendCommandResultHandlerDialogActionProtobuf.Builder, SendCommandResultHandlerDialogActionProtobufOrBuilder> c18026z0 = this.actionsBuilder_;
            if (c18026z0 != null) {
                sendCommandResultHandlerDialogProtobuf.actions_ = c18026z0.m23998g();
                return;
            }
            if ((this.bitField0_ & 1) != 0) {
                this.actions_ = Collections.unmodifiableList(this.actions_);
                this.bitField0_ &= -2;
            }
            sendCommandResultHandlerDialogProtobuf.actions_ = this.actions_;
        }

        private void ensureActionsIsMutable() {
            if ((this.bitField0_ & 1) == 0) {
                this.actions_ = new ArrayList(this.actions_);
                this.bitField0_ |= 1;
            }
        }

        private C18026z0<SendCommandResultHandlerDialogActionProtobuf, SendCommandResultHandlerDialogActionProtobuf.Builder, SendCommandResultHandlerDialogActionProtobufOrBuilder> getActionsFieldBuilder() {
            if (this.actionsBuilder_ == null) {
                this.actionsBuilder_ = new C18026z0<>(this.actions_, (this.bitField0_ & 1) != 0, getParentForChildren(), isClean());
                this.actions_ = null;
            }
            return this.actionsBuilder_;
        }

        public static final C18007q.b getDescriptor() {
            return MRSendCommandResultMessageProtobuf.f49655xec9e5e62;
        }

        public Builder addActions(SendCommandResultHandlerDialogActionProtobuf sendCommandResultHandlerDialogActionProtobuf) {
            C18026z0<SendCommandResultHandlerDialogActionProtobuf, SendCommandResultHandlerDialogActionProtobuf.Builder, SendCommandResultHandlerDialogActionProtobufOrBuilder> c18026z0 = this.actionsBuilder_;
            if (c18026z0 != null) {
                c18026z0.m23997f(sendCommandResultHandlerDialogActionProtobuf);
                return this;
            }
            sendCommandResultHandlerDialogActionProtobuf.getClass();
            ensureActionsIsMutable();
            this.actions_.add(sendCommandResultHandlerDialogActionProtobuf);
            onChanged();
            return this;
        }

        public SendCommandResultHandlerDialogActionProtobuf.Builder addActionsBuilder() {
            return (SendCommandResultHandlerDialogActionProtobuf.Builder) getActionsFieldBuilder().m23995d(SendCommandResultHandlerDialogActionProtobuf.getDefaultInstance());
        }

        public Builder addAllActions(Iterable<? extends SendCommandResultHandlerDialogActionProtobuf> iterable) {
            C18026z0<SendCommandResultHandlerDialogActionProtobuf, SendCommandResultHandlerDialogActionProtobuf.Builder, SendCommandResultHandlerDialogActionProtobufOrBuilder> c18026z0 = this.actionsBuilder_;
            if (c18026z0 != null) {
                c18026z0.m23993b(iterable);
                return this;
            }
            ensureActionsIsMutable();
            AbstractC17977b.a.addAll((Iterable) iterable, (List) this.actions_);
            onChanged();
            return this;
        }

        public Builder clearActions() {
            C18026z0<SendCommandResultHandlerDialogActionProtobuf, SendCommandResultHandlerDialogActionProtobuf.Builder, SendCommandResultHandlerDialogActionProtobufOrBuilder> c18026z0 = this.actionsBuilder_;
            if (c18026z0 != null) {
                c18026z0.m23999h();
                return this;
            }
            this.actions_ = Collections.EMPTY_LIST;
            this.bitField0_ &= -2;
            onChanged();
            return this;
        }

        public Builder clearLocalizedMessage() {
            this.localizedMessage_ = SendCommandResultHandlerDialogProtobuf.getDefaultInstance().getLocalizedMessage();
            this.bitField0_ &= -5;
            onChanged();
            return this;
        }

        public Builder clearLocalizedTitle() {
            this.localizedTitle_ = SendCommandResultHandlerDialogProtobuf.getDefaultInstance().getLocalizedTitle();
            this.bitField0_ &= -3;
            onChanged();
            return this;
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobufOrBuilder
        public SendCommandResultHandlerDialogActionProtobuf getActions(int i10) {
            C18026z0<SendCommandResultHandlerDialogActionProtobuf, SendCommandResultHandlerDialogActionProtobuf.Builder, SendCommandResultHandlerDialogActionProtobufOrBuilder> c18026z0 = this.actionsBuilder_;
            return c18026z0 == null ? this.actions_.get(i10) : (SendCommandResultHandlerDialogActionProtobuf) c18026z0.m24004m(i10, false);
        }

        public SendCommandResultHandlerDialogActionProtobuf.Builder getActionsBuilder(int i10) {
            return (SendCommandResultHandlerDialogActionProtobuf.Builder) getActionsFieldBuilder().m24002k(i10);
        }

        public List<SendCommandResultHandlerDialogActionProtobuf.Builder> getActionsBuilderList() {
            return getActionsFieldBuilder().m24003l();
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobufOrBuilder
        public int getActionsCount() {
            C18026z0<SendCommandResultHandlerDialogActionProtobuf, SendCommandResultHandlerDialogActionProtobuf.Builder, SendCommandResultHandlerDialogActionProtobufOrBuilder> c18026z0 = this.actionsBuilder_;
            return c18026z0 == null ? this.actions_.size() : c18026z0.f57985b.size();
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobufOrBuilder
        public List<SendCommandResultHandlerDialogActionProtobuf> getActionsList() {
            C18026z0<SendCommandResultHandlerDialogActionProtobuf, SendCommandResultHandlerDialogActionProtobuf.Builder, SendCommandResultHandlerDialogActionProtobufOrBuilder> c18026z0 = this.actionsBuilder_;
            return c18026z0 == null ? Collections.unmodifiableList(this.actions_) : c18026z0.m24005n();
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobufOrBuilder
        public SendCommandResultHandlerDialogActionProtobufOrBuilder getActionsOrBuilder(int i10) {
            C18026z0<SendCommandResultHandlerDialogActionProtobuf, SendCommandResultHandlerDialogActionProtobuf.Builder, SendCommandResultHandlerDialogActionProtobufOrBuilder> c18026z0 = this.actionsBuilder_;
            return c18026z0 == null ? this.actions_.get(i10) : (SendCommandResultHandlerDialogActionProtobufOrBuilder) c18026z0.m24006o(i10);
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobufOrBuilder
        public List<? extends SendCommandResultHandlerDialogActionProtobufOrBuilder> getActionsOrBuilderList() {
            C18026z0<SendCommandResultHandlerDialogActionProtobuf, SendCommandResultHandlerDialogActionProtobuf.Builder, SendCommandResultHandlerDialogActionProtobufOrBuilder> c18026z0 = this.actionsBuilder_;
            return c18026z0 != null ? c18026z0.m24007p() : Collections.unmodifiableList(this.actions_);
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public C18007q.b getDescriptorForType() {
            return MRSendCommandResultMessageProtobuf.f49655xec9e5e62;
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobufOrBuilder
        public String getLocalizedMessage() {
            Object obj = this.localizedMessage_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.localizedMessage_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobufOrBuilder
        public AbstractC17989h getLocalizedMessageBytes() {
            Object obj = this.localizedMessage_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.localizedMessage_ = hVarM23436g;
            return hVarM23436g;
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobufOrBuilder
        public String getLocalizedTitle() {
            Object obj = this.localizedTitle_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.localizedTitle_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobufOrBuilder
        public AbstractC17989h getLocalizedTitleBytes() {
            Object obj = this.localizedTitle_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.localizedTitle_ = hVarM23436g;
            return hVarM23436g;
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobufOrBuilder
        public boolean hasLocalizedMessage() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobufOrBuilder
        public boolean hasLocalizedTitle() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.google.protobuf.AbstractC17945I.b
        public AbstractC17945I.f internalGetFieldAccessorTable() {
            AbstractC17945I.f fVar = MRSendCommandResultMessageProtobuf.f49656x750202e0;
            fVar.m23256c(SendCommandResultHandlerDialogProtobuf.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            for (int i10 = 0; i10 < getActionsCount(); i10++) {
                if (!getActions(i10).isInitialized()) {
                    return false;
                }
            }
            return true;
        }

        public Builder removeActions(int i10) {
            C18026z0<SendCommandResultHandlerDialogActionProtobuf, SendCommandResultHandlerDialogActionProtobuf.Builder, SendCommandResultHandlerDialogActionProtobufOrBuilder> c18026z0 = this.actionsBuilder_;
            if (c18026z0 != null) {
                c18026z0.m24010s(i10);
                return this;
            }
            ensureActionsIsMutable();
            this.actions_.remove(i10);
            onChanged();
            return this;
        }

        public Builder setActions(int i10, SendCommandResultHandlerDialogActionProtobuf sendCommandResultHandlerDialogActionProtobuf) {
            C18026z0<SendCommandResultHandlerDialogActionProtobuf, SendCommandResultHandlerDialogActionProtobuf.Builder, SendCommandResultHandlerDialogActionProtobufOrBuilder> c18026z0 = this.actionsBuilder_;
            if (c18026z0 != null) {
                c18026z0.m24011t(i10, sendCommandResultHandlerDialogActionProtobuf);
                return this;
            }
            sendCommandResultHandlerDialogActionProtobuf.getClass();
            ensureActionsIsMutable();
            this.actions_.set(i10, sendCommandResultHandlerDialogActionProtobuf);
            onChanged();
            return this;
        }

        public Builder setLocalizedMessage(String str) {
            str.getClass();
            this.localizedMessage_ = str;
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        public Builder setLocalizedMessageBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.localizedMessage_ = abstractC17989h;
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        public Builder setLocalizedTitle(String str) {
            str.getClass();
            this.localizedTitle_ = str;
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder setLocalizedTitleBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.localizedTitle_ = abstractC17989h;
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public /* synthetic */ Builder(AbstractC17945I.c cVar, int i10) {
            this(cVar);
        }

        private Builder() {
            this.actions_ = Collections.EMPTY_LIST;
            this.localizedTitle_ = "";
            this.localizedMessage_ = "";
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
        public Builder addRepeatedField(C18007q.g gVar, Object obj) {
            return (Builder) super.addRepeatedField(gVar, obj);
        }

        @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
        public SendCommandResultHandlerDialogProtobuf build() {
            SendCommandResultHandlerDialogProtobuf sendCommandResultHandlerDialogProtobufBuildPartial = buildPartial();
            if (sendCommandResultHandlerDialogProtobufBuildPartial.isInitialized()) {
                return sendCommandResultHandlerDialogProtobufBuildPartial;
            }
            throw AbstractC17975a.a.newUninitializedMessageException((InterfaceC17982d0) sendCommandResultHandlerDialogProtobufBuildPartial);
        }

        @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
        public SendCommandResultHandlerDialogProtobuf buildPartial() {
            SendCommandResultHandlerDialogProtobuf sendCommandResultHandlerDialogProtobuf = new SendCommandResultHandlerDialogProtobuf(this);
            buildPartialRepeatedFields(sendCommandResultHandlerDialogProtobuf);
            if (this.bitField0_ != 0) {
                buildPartial0(sendCommandResultHandlerDialogProtobuf);
            }
            onBuilt();
            return sendCommandResultHandlerDialogProtobuf;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
        public Builder clearField(C18007q.g gVar) {
            return (Builder) super.clearField(gVar);
        }

        @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public SendCommandResultHandlerDialogProtobuf getDefaultInstanceForType() {
            return SendCommandResultHandlerDialogProtobuf.getDefaultInstance();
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

        public SendCommandResultHandlerDialogActionProtobuf.Builder addActionsBuilder(int i10) {
            return (SendCommandResultHandlerDialogActionProtobuf.Builder) getActionsFieldBuilder().m23994c(i10, SendCommandResultHandlerDialogActionProtobuf.getDefaultInstance());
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
            C18026z0<SendCommandResultHandlerDialogActionProtobuf, SendCommandResultHandlerDialogActionProtobuf.Builder, SendCommandResultHandlerDialogActionProtobufOrBuilder> c18026z0 = this.actionsBuilder_;
            if (c18026z0 == null) {
                this.actions_ = Collections.EMPTY_LIST;
            } else {
                this.actions_ = null;
                c18026z0.m23999h();
            }
            this.bitField0_ &= -2;
            this.localizedTitle_ = "";
            this.localizedMessage_ = "";
            return this;
        }

        private Builder(AbstractC17945I.c cVar) {
            super(cVar);
            this.actions_ = Collections.EMPTY_LIST;
            this.localizedTitle_ = "";
            this.localizedMessage_ = "";
        }

        public Builder addActions(int i10, SendCommandResultHandlerDialogActionProtobuf sendCommandResultHandlerDialogActionProtobuf) {
            C18026z0<SendCommandResultHandlerDialogActionProtobuf, SendCommandResultHandlerDialogActionProtobuf.Builder, SendCommandResultHandlerDialogActionProtobufOrBuilder> c18026z0 = this.actionsBuilder_;
            if (c18026z0 == null) {
                sendCommandResultHandlerDialogActionProtobuf.getClass();
                ensureActionsIsMutable();
                this.actions_.add(i10, sendCommandResultHandlerDialogActionProtobuf);
                onChanged();
                return this;
            }
            c18026z0.m23996e(i10, sendCommandResultHandlerDialogActionProtobuf);
            return this;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a, com.google.protobuf.AbstractC17977b.a
        /* JADX INFO: renamed from: clone */
        public Builder mo32334clone() {
            return (Builder) super.mo32334clone();
        }

        @Override // com.google.protobuf.AbstractC17975a.a, com.google.protobuf.InterfaceC17982d0.a
        public Builder mergeFrom(InterfaceC17982d0 interfaceC17982d0) {
            if (interfaceC17982d0 instanceof SendCommandResultHandlerDialogProtobuf) {
                return mergeFrom((SendCommandResultHandlerDialogProtobuf) interfaceC17982d0);
            }
            super.mergeFrom(interfaceC17982d0);
            return this;
        }

        public Builder setActions(int i10, SendCommandResultHandlerDialogActionProtobuf.Builder builder) {
            C18026z0<SendCommandResultHandlerDialogActionProtobuf, SendCommandResultHandlerDialogActionProtobuf.Builder, SendCommandResultHandlerDialogActionProtobufOrBuilder> c18026z0 = this.actionsBuilder_;
            if (c18026z0 == null) {
                ensureActionsIsMutable();
                this.actions_.set(i10, builder.build());
                onChanged();
                return this;
            }
            c18026z0.m24011t(i10, builder.build());
            return this;
        }

        public Builder mergeFrom(SendCommandResultHandlerDialogProtobuf sendCommandResultHandlerDialogProtobuf) {
            if (sendCommandResultHandlerDialogProtobuf == SendCommandResultHandlerDialogProtobuf.getDefaultInstance()) {
                return this;
            }
            if (this.actionsBuilder_ == null) {
                if (!sendCommandResultHandlerDialogProtobuf.actions_.isEmpty()) {
                    if (this.actions_.isEmpty()) {
                        this.actions_ = sendCommandResultHandlerDialogProtobuf.actions_;
                        this.bitField0_ &= -2;
                    } else {
                        ensureActionsIsMutable();
                        this.actions_.addAll(sendCommandResultHandlerDialogProtobuf.actions_);
                    }
                    onChanged();
                }
            } else if (!sendCommandResultHandlerDialogProtobuf.actions_.isEmpty()) {
                if (!this.actionsBuilder_.f57985b.isEmpty()) {
                    this.actionsBuilder_.m23993b(sendCommandResultHandlerDialogProtobuf.actions_);
                } else {
                    this.actionsBuilder_.f57984a = null;
                    this.actionsBuilder_ = null;
                    this.actions_ = sendCommandResultHandlerDialogProtobuf.actions_;
                    this.bitField0_ &= -2;
                    this.actionsBuilder_ = AbstractC17945I.alwaysUseFieldBuilders ? getActionsFieldBuilder() : null;
                }
            }
            if (sendCommandResultHandlerDialogProtobuf.hasLocalizedTitle()) {
                this.localizedTitle_ = sendCommandResultHandlerDialogProtobuf.localizedTitle_;
                this.bitField0_ |= 2;
                onChanged();
            }
            if (sendCommandResultHandlerDialogProtobuf.hasLocalizedMessage()) {
                this.localizedMessage_ = sendCommandResultHandlerDialogProtobuf.localizedMessage_;
                this.bitField0_ |= 4;
                onChanged();
            }
            mo32335mergeUnknownFields(sendCommandResultHandlerDialogProtobuf.getUnknownFields());
            onChanged();
            return this;
        }

        public Builder addActions(SendCommandResultHandlerDialogActionProtobuf.Builder builder) {
            C18026z0<SendCommandResultHandlerDialogActionProtobuf, SendCommandResultHandlerDialogActionProtobuf.Builder, SendCommandResultHandlerDialogActionProtobufOrBuilder> c18026z0 = this.actionsBuilder_;
            if (c18026z0 == null) {
                ensureActionsIsMutable();
                this.actions_.add(builder.build());
                onChanged();
                return this;
            }
            c18026z0.m23997f(builder.build());
            return this;
        }

        public Builder addActions(int i10, SendCommandResultHandlerDialogActionProtobuf.Builder builder) {
            C18026z0<SendCommandResultHandlerDialogActionProtobuf, SendCommandResultHandlerDialogActionProtobuf.Builder, SendCommandResultHandlerDialogActionProtobufOrBuilder> c18026z0 = this.actionsBuilder_;
            if (c18026z0 == null) {
                ensureActionsIsMutable();
                this.actions_.add(i10, builder.build());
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
                                SendCommandResultHandlerDialogActionProtobuf sendCommandResultHandlerDialogActionProtobuf = (SendCommandResultHandlerDialogActionProtobuf) abstractC17991i.mo23482v(SendCommandResultHandlerDialogActionProtobuf.PARSER, c18021x);
                                C18026z0<SendCommandResultHandlerDialogActionProtobuf, SendCommandResultHandlerDialogActionProtobuf.Builder, SendCommandResultHandlerDialogActionProtobufOrBuilder> c18026z0 = this.actionsBuilder_;
                                if (c18026z0 == null) {
                                    ensureActionsIsMutable();
                                    this.actions_.add(sendCommandResultHandlerDialogActionProtobuf);
                                } else {
                                    c18026z0.m23997f(sendCommandResultHandlerDialogActionProtobuf);
                                }
                            } else if (iMo23461F == 18) {
                                this.localizedTitle_ = abstractC17991i.mo23473m();
                                this.bitField0_ |= 2;
                            } else if (iMo23461F != 26) {
                                if (!super.parseUnknownField(abstractC17991i, c18021x, iMo23461F)) {
                                }
                            } else {
                                this.localizedMessage_ = abstractC17991i.mo23473m();
                                this.bitField0_ |= 4;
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

    public /* synthetic */ SendCommandResultHandlerDialogProtobuf(Builder builder) {
        this((AbstractC17945I.b<?>) builder);
    }

    public static SendCommandResultHandlerDialogProtobuf getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final C18007q.b getDescriptor() {
        return MRSendCommandResultMessageProtobuf.f49655xec9e5e62;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static SendCommandResultHandlerDialogProtobuf parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (SendCommandResultHandlerDialogProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static SendCommandResultHandlerDialogProtobuf parseFrom(ByteBuffer byteBuffer) throws C17951L {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InterfaceC18012s0<SendCommandResultHandlerDialogProtobuf> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC17975a
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SendCommandResultHandlerDialogProtobuf)) {
            return super.equals(obj);
        }
        SendCommandResultHandlerDialogProtobuf sendCommandResultHandlerDialogProtobuf = (SendCommandResultHandlerDialogProtobuf) obj;
        if (!getActionsList().equals(sendCommandResultHandlerDialogProtobuf.getActionsList()) || hasLocalizedTitle() != sendCommandResultHandlerDialogProtobuf.hasLocalizedTitle()) {
            return false;
        }
        if ((!hasLocalizedTitle() || getLocalizedTitle().equals(sendCommandResultHandlerDialogProtobuf.getLocalizedTitle())) && hasLocalizedMessage() == sendCommandResultHandlerDialogProtobuf.hasLocalizedMessage()) {
            return (!hasLocalizedMessage() || getLocalizedMessage().equals(sendCommandResultHandlerDialogProtobuf.getLocalizedMessage())) && getUnknownFields().equals(sendCommandResultHandlerDialogProtobuf.getUnknownFields());
        }
        return false;
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobufOrBuilder
    public SendCommandResultHandlerDialogActionProtobuf getActions(int i10) {
        return this.actions_.get(i10);
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobufOrBuilder
    public int getActionsCount() {
        return this.actions_.size();
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobufOrBuilder
    public List<SendCommandResultHandlerDialogActionProtobuf> getActionsList() {
        return this.actions_;
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobufOrBuilder
    public SendCommandResultHandlerDialogActionProtobufOrBuilder getActionsOrBuilder(int i10) {
        return this.actions_.get(i10);
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobufOrBuilder
    public List<? extends SendCommandResultHandlerDialogActionProtobufOrBuilder> getActionsOrBuilderList() {
        return this.actions_;
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobufOrBuilder
    public String getLocalizedMessage() {
        Object obj = this.localizedMessage_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
        abstractC17989h.getClass();
        String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
        if (abstractC17989h.mo23444r()) {
            this.localizedMessage_ = strM23438B;
        }
        return strM23438B;
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobufOrBuilder
    public AbstractC17989h getLocalizedMessageBytes() {
        Object obj = this.localizedMessage_;
        if (!(obj instanceof String)) {
            return (AbstractC17989h) obj;
        }
        AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
        this.localizedMessage_ = hVarM23436g;
        return hVarM23436g;
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobufOrBuilder
    public String getLocalizedTitle() {
        Object obj = this.localizedTitle_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
        abstractC17989h.getClass();
        String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
        if (abstractC17989h.mo23444r()) {
            this.localizedTitle_ = strM23438B;
        }
        return strM23438B;
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobufOrBuilder
    public AbstractC17989h getLocalizedTitleBytes() {
        Object obj = this.localizedTitle_;
        if (!(obj instanceof String)) {
            return (AbstractC17989h) obj;
        }
        AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
        this.localizedTitle_ = hVarM23436g;
        return hVarM23436g;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17988g0
    public InterfaceC18012s0<SendCommandResultHandlerDialogProtobuf> getParserForType() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
    public int getSerializedSize() {
        int i10 = this.memoizedSize;
        if (i10 != -1) {
            return i10;
        }
        int iComputeStringSize = 0;
        for (int i11 = 0; i11 < this.actions_.size(); i11++) {
            iComputeStringSize += AbstractC17995k.m23572o(1, this.actions_.get(i11));
        }
        if ((this.bitField0_ & 1) != 0) {
            iComputeStringSize += AbstractC17945I.computeStringSize(2, this.localizedTitle_);
        }
        if ((this.bitField0_ & 2) != 0) {
            iComputeStringSize += AbstractC17945I.computeStringSize(3, this.localizedMessage_);
        }
        int serializedSize = getUnknownFields().getSerializedSize() + iComputeStringSize;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final C17954M0 getUnknownFields() {
        return this.unknownFields;
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobufOrBuilder
    public boolean hasLocalizedMessage() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobufOrBuilder
    public boolean hasLocalizedTitle() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.google.protobuf.AbstractC17975a
    public int hashCode() {
        int i10 = this.memoizedHashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = getDescriptor().hashCode() + 779;
        if (getActionsCount() > 0) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 1, 53) + getActionsList().hashCode();
        }
        if (hasLocalizedTitle()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 2, 53) + getLocalizedTitle().hashCode();
        }
        if (hasLocalizedMessage()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 3, 53) + getLocalizedMessage().hashCode();
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.AbstractC17945I
    public AbstractC17945I.f internalGetFieldAccessorTable() {
        AbstractC17945I.f fVar = MRSendCommandResultMessageProtobuf.f49656x750202e0;
        fVar.m23256c(SendCommandResultHandlerDialogProtobuf.class, Builder.class);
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
        for (int i10 = 0; i10 < getActionsCount(); i10++) {
            if (!getActions(i10).isInitialized()) {
                this.memoizedIsInitialized = (byte) 0;
                return false;
            }
        }
        this.memoizedIsInitialized = (byte) 1;
        return true;
    }

    @Override // com.google.protobuf.AbstractC17945I
    public Object newInstance(AbstractC17945I.g gVar) {
        return new SendCommandResultHandlerDialogProtobuf();
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
    public void writeTo(AbstractC17995k abstractC17995k) throws IOException {
        for (int i10 = 0; i10 < this.actions_.size(); i10++) {
            abstractC17995k.mo23588J(1, this.actions_.get(i10));
        }
        if ((this.bitField0_ & 1) != 0) {
            AbstractC17945I.writeString(abstractC17995k, 2, this.localizedTitle_);
        }
        if ((this.bitField0_ & 2) != 0) {
            AbstractC17945I.writeString(abstractC17995k, 3, this.localizedMessage_);
        }
        getUnknownFields().writeTo(abstractC17995k);
    }

    private SendCommandResultHandlerDialogProtobuf(AbstractC17945I.b<?> bVar) {
        super(bVar);
        this.localizedTitle_ = "";
        this.localizedMessage_ = "";
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(SendCommandResultHandlerDialogProtobuf sendCommandResultHandlerDialogProtobuf) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(sendCommandResultHandlerDialogProtobuf);
    }

    public static SendCommandResultHandlerDialogProtobuf parseFrom(ByteBuffer byteBuffer, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(byteBuffer, c18021x);
    }

    public static SendCommandResultHandlerDialogProtobuf parseDelimitedFrom(InputStream inputStream, C18021x c18021x) throws IOException {
        return (SendCommandResultHandlerDialogProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream, c18021x);
    }

    public static SendCommandResultHandlerDialogProtobuf parseFrom(AbstractC17989h abstractC17989h) throws C17951L {
        return PARSER.parseFrom(abstractC17989h);
    }

    @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public SendCommandResultHandlerDialogProtobuf getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
    public Builder toBuilder() {
        int i10 = 0;
        return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
    }

    public static SendCommandResultHandlerDialogProtobuf parseFrom(AbstractC17989h abstractC17989h, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(abstractC17989h, c18021x);
    }

    @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static SendCommandResultHandlerDialogProtobuf parseFrom(byte[] bArr) throws C17951L {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.AbstractC17945I
    public Builder newBuilderForType(AbstractC17945I.c cVar) {
        return new Builder(cVar, 0);
    }

    private SendCommandResultHandlerDialogProtobuf() {
        this.localizedTitle_ = "";
        this.localizedMessage_ = "";
        this.memoizedIsInitialized = (byte) -1;
        this.actions_ = Collections.EMPTY_LIST;
        this.localizedTitle_ = "";
        this.localizedMessage_ = "";
    }

    public static SendCommandResultHandlerDialogProtobuf parseFrom(byte[] bArr, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(bArr, c18021x);
    }

    public static SendCommandResultHandlerDialogProtobuf parseFrom(InputStream inputStream) throws IOException {
        return (SendCommandResultHandlerDialogProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream);
    }

    public static SendCommandResultHandlerDialogProtobuf parseFrom(InputStream inputStream, C18021x c18021x) throws IOException {
        return (SendCommandResultHandlerDialogProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream, c18021x);
    }

    public static SendCommandResultHandlerDialogProtobuf parseFrom(AbstractC17991i abstractC17991i) throws IOException {
        return (SendCommandResultHandlerDialogProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i);
    }

    public static SendCommandResultHandlerDialogProtobuf parseFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws IOException {
        return (SendCommandResultHandlerDialogProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i, c18021x);
    }
}
