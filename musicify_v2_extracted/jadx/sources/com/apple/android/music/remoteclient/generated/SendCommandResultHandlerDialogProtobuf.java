package com.apple.android.music.remoteclient.generated;

import H4.b;
import com.google.protobuf.AbstractC4876a;
import com.google.protobuf.AbstractC4878b;
import com.google.protobuf.AbstractC4880c;
import com.google.protobuf.AbstractC4890h;
import com.google.protobuf.AbstractC4892i;
import com.google.protobuf.AbstractC4896k;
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
public final class SendCommandResultHandlerDialogProtobuf extends I implements SendCommandResultHandlerDialogProtobufOrBuilder {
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
    public static final InterfaceC4912s0<SendCommandResultHandlerDialogProtobuf> PARSER = new AbstractC4880c<SendCommandResultHandlerDialogProtobuf>() { // from class: com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobuf.1
        @Override // com.google.protobuf.InterfaceC4912s0
        public SendCommandResultHandlerDialogProtobuf parsePartialFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws L {
            Builder builderNewBuilder = SendCommandResultHandlerDialogProtobuf.newBuilder();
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
    public static final class Builder extends I.b<Builder> implements SendCommandResultHandlerDialogProtobufOrBuilder {
        private z0<SendCommandResultHandlerDialogActionProtobuf, SendCommandResultHandlerDialogActionProtobuf.Builder, SendCommandResultHandlerDialogActionProtobufOrBuilder> actionsBuilder_;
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
            z0<SendCommandResultHandlerDialogActionProtobuf, SendCommandResultHandlerDialogActionProtobuf.Builder, SendCommandResultHandlerDialogActionProtobufOrBuilder> z0Var = this.actionsBuilder_;
            if (z0Var != null) {
                sendCommandResultHandlerDialogProtobuf.actions_ = z0Var.g();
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

        private z0<SendCommandResultHandlerDialogActionProtobuf, SendCommandResultHandlerDialogActionProtobuf.Builder, SendCommandResultHandlerDialogActionProtobufOrBuilder> getActionsFieldBuilder() {
            if (this.actionsBuilder_ == null) {
                this.actionsBuilder_ = new z0<>(this.actions_, (this.bitField0_ & 1) != 0, getParentForChildren(), isClean());
                this.actions_ = null;
            }
            return this.actionsBuilder_;
        }

        public static final C4908q.b getDescriptor() {
            return MRSendCommandResultMessageProtobuf.internal_static_SendCommandResultHandlerDialogProtobuf_descriptor;
        }

        public Builder addActions(SendCommandResultHandlerDialogActionProtobuf sendCommandResultHandlerDialogActionProtobuf) {
            z0<SendCommandResultHandlerDialogActionProtobuf, SendCommandResultHandlerDialogActionProtobuf.Builder, SendCommandResultHandlerDialogActionProtobufOrBuilder> z0Var = this.actionsBuilder_;
            if (z0Var != null) {
                z0Var.f(sendCommandResultHandlerDialogActionProtobuf);
                return this;
            }
            sendCommandResultHandlerDialogActionProtobuf.getClass();
            ensureActionsIsMutable();
            this.actions_.add(sendCommandResultHandlerDialogActionProtobuf);
            onChanged();
            return this;
        }

        public SendCommandResultHandlerDialogActionProtobuf.Builder addActionsBuilder() {
            return (SendCommandResultHandlerDialogActionProtobuf.Builder) getActionsFieldBuilder().d(SendCommandResultHandlerDialogActionProtobuf.getDefaultInstance());
        }

        public Builder addAllActions(Iterable<? extends SendCommandResultHandlerDialogActionProtobuf> iterable) {
            z0<SendCommandResultHandlerDialogActionProtobuf, SendCommandResultHandlerDialogActionProtobuf.Builder, SendCommandResultHandlerDialogActionProtobufOrBuilder> z0Var = this.actionsBuilder_;
            if (z0Var != null) {
                z0Var.b(iterable);
                return this;
            }
            ensureActionsIsMutable();
            AbstractC4878b.a.addAll((Iterable) iterable, (List) this.actions_);
            onChanged();
            return this;
        }

        public Builder clearActions() {
            z0<SendCommandResultHandlerDialogActionProtobuf, SendCommandResultHandlerDialogActionProtobuf.Builder, SendCommandResultHandlerDialogActionProtobufOrBuilder> z0Var = this.actionsBuilder_;
            if (z0Var != null) {
                z0Var.h();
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
            z0<SendCommandResultHandlerDialogActionProtobuf, SendCommandResultHandlerDialogActionProtobuf.Builder, SendCommandResultHandlerDialogActionProtobufOrBuilder> z0Var = this.actionsBuilder_;
            return z0Var == null ? this.actions_.get(i10) : (SendCommandResultHandlerDialogActionProtobuf) z0Var.m(i10, false);
        }

        public SendCommandResultHandlerDialogActionProtobuf.Builder getActionsBuilder(int i10) {
            return (SendCommandResultHandlerDialogActionProtobuf.Builder) getActionsFieldBuilder().k(i10);
        }

        public List<SendCommandResultHandlerDialogActionProtobuf.Builder> getActionsBuilderList() {
            return getActionsFieldBuilder().l();
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobufOrBuilder
        public int getActionsCount() {
            z0<SendCommandResultHandlerDialogActionProtobuf, SendCommandResultHandlerDialogActionProtobuf.Builder, SendCommandResultHandlerDialogActionProtobufOrBuilder> z0Var = this.actionsBuilder_;
            return z0Var == null ? this.actions_.size() : z0Var.f56488b.size();
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobufOrBuilder
        public List<SendCommandResultHandlerDialogActionProtobuf> getActionsList() {
            z0<SendCommandResultHandlerDialogActionProtobuf, SendCommandResultHandlerDialogActionProtobuf.Builder, SendCommandResultHandlerDialogActionProtobufOrBuilder> z0Var = this.actionsBuilder_;
            return z0Var == null ? Collections.unmodifiableList(this.actions_) : z0Var.n();
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobufOrBuilder
        public SendCommandResultHandlerDialogActionProtobufOrBuilder getActionsOrBuilder(int i10) {
            z0<SendCommandResultHandlerDialogActionProtobuf, SendCommandResultHandlerDialogActionProtobuf.Builder, SendCommandResultHandlerDialogActionProtobufOrBuilder> z0Var = this.actionsBuilder_;
            return z0Var == null ? this.actions_.get(i10) : (SendCommandResultHandlerDialogActionProtobufOrBuilder) z0Var.o(i10);
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobufOrBuilder
        public List<? extends SendCommandResultHandlerDialogActionProtobufOrBuilder> getActionsOrBuilderList() {
            z0<SendCommandResultHandlerDialogActionProtobuf, SendCommandResultHandlerDialogActionProtobuf.Builder, SendCommandResultHandlerDialogActionProtobufOrBuilder> z0Var = this.actionsBuilder_;
            return z0Var != null ? z0Var.p() : Collections.unmodifiableList(this.actions_);
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public C4908q.b getDescriptorForType() {
            return MRSendCommandResultMessageProtobuf.internal_static_SendCommandResultHandlerDialogProtobuf_descriptor;
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobufOrBuilder
        public String getLocalizedMessage() {
            Object obj = this.localizedMessage_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.localizedMessage_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobufOrBuilder
        public AbstractC4890h getLocalizedMessageBytes() {
            Object obj = this.localizedMessage_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.localizedMessage_ = c0647hG;
            return c0647hG;
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobufOrBuilder
        public String getLocalizedTitle() {
            Object obj = this.localizedTitle_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.localizedTitle_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobufOrBuilder
        public AbstractC4890h getLocalizedTitleBytes() {
            Object obj = this.localizedTitle_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.localizedTitle_ = c0647hG;
            return c0647hG;
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobufOrBuilder
        public boolean hasLocalizedMessage() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobufOrBuilder
        public boolean hasLocalizedTitle() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.google.protobuf.I.b
        public I.f internalGetFieldAccessorTable() {
            I.f fVar = MRSendCommandResultMessageProtobuf.internal_static_SendCommandResultHandlerDialogProtobuf_fieldAccessorTable;
            fVar.c(SendCommandResultHandlerDialogProtobuf.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            for (int i10 = 0; i10 < getActionsCount(); i10++) {
                if (!getActions(i10).isInitialized()) {
                    return false;
                }
            }
            return true;
        }

        public Builder removeActions(int i10) {
            z0<SendCommandResultHandlerDialogActionProtobuf, SendCommandResultHandlerDialogActionProtobuf.Builder, SendCommandResultHandlerDialogActionProtobufOrBuilder> z0Var = this.actionsBuilder_;
            if (z0Var != null) {
                z0Var.s(i10);
                return this;
            }
            ensureActionsIsMutable();
            this.actions_.remove(i10);
            onChanged();
            return this;
        }

        public Builder setActions(int i10, SendCommandResultHandlerDialogActionProtobuf sendCommandResultHandlerDialogActionProtobuf) {
            z0<SendCommandResultHandlerDialogActionProtobuf, SendCommandResultHandlerDialogActionProtobuf.Builder, SendCommandResultHandlerDialogActionProtobufOrBuilder> z0Var = this.actionsBuilder_;
            if (z0Var != null) {
                z0Var.t(i10, sendCommandResultHandlerDialogActionProtobuf);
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

        public Builder setLocalizedMessageBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            this.localizedMessage_ = abstractC4890h;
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

        public Builder setLocalizedTitleBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            this.localizedTitle_ = abstractC4890h;
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public /* synthetic */ Builder(I.c cVar, int i10) {
            this(cVar);
        }

        private Builder() {
            this.actions_ = Collections.EMPTY_LIST;
            this.localizedTitle_ = "";
            this.localizedMessage_ = "";
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder addRepeatedField(C4908q.g gVar, Object obj) {
            return (Builder) super.addRepeatedField(gVar, obj);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public SendCommandResultHandlerDialogProtobuf build() {
            SendCommandResultHandlerDialogProtobuf sendCommandResultHandlerDialogProtobufBuildPartial = buildPartial();
            if (sendCommandResultHandlerDialogProtobufBuildPartial.isInitialized()) {
                return sendCommandResultHandlerDialogProtobufBuildPartial;
            }
            throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) sendCommandResultHandlerDialogProtobufBuildPartial);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public SendCommandResultHandlerDialogProtobuf buildPartial() {
            SendCommandResultHandlerDialogProtobuf sendCommandResultHandlerDialogProtobuf = new SendCommandResultHandlerDialogProtobuf(this);
            buildPartialRepeatedFields(sendCommandResultHandlerDialogProtobuf);
            if (this.bitField0_ != 0) {
                buildPartial0(sendCommandResultHandlerDialogProtobuf);
            }
            onBuilt();
            return sendCommandResultHandlerDialogProtobuf;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder clearField(C4908q.g gVar) {
            return (Builder) super.clearField(gVar);
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public SendCommandResultHandlerDialogProtobuf getDefaultInstanceForType() {
            return SendCommandResultHandlerDialogProtobuf.getDefaultInstance();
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

        public SendCommandResultHandlerDialogActionProtobuf.Builder addActionsBuilder(int i10) {
            return (SendCommandResultHandlerDialogActionProtobuf.Builder) getActionsFieldBuilder().c(i10, SendCommandResultHandlerDialogActionProtobuf.getDefaultInstance());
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
            z0<SendCommandResultHandlerDialogActionProtobuf, SendCommandResultHandlerDialogActionProtobuf.Builder, SendCommandResultHandlerDialogActionProtobufOrBuilder> z0Var = this.actionsBuilder_;
            if (z0Var == null) {
                this.actions_ = Collections.EMPTY_LIST;
            } else {
                this.actions_ = null;
                z0Var.h();
            }
            this.bitField0_ &= -2;
            this.localizedTitle_ = "";
            this.localizedMessage_ = "";
            return this;
        }

        private Builder(I.c cVar) {
            super(cVar);
            this.actions_ = Collections.EMPTY_LIST;
            this.localizedTitle_ = "";
            this.localizedMessage_ = "";
        }

        public Builder addActions(int i10, SendCommandResultHandlerDialogActionProtobuf sendCommandResultHandlerDialogActionProtobuf) {
            z0<SendCommandResultHandlerDialogActionProtobuf, SendCommandResultHandlerDialogActionProtobuf.Builder, SendCommandResultHandlerDialogActionProtobufOrBuilder> z0Var = this.actionsBuilder_;
            if (z0Var == null) {
                sendCommandResultHandlerDialogActionProtobuf.getClass();
                ensureActionsIsMutable();
                this.actions_.add(i10, sendCommandResultHandlerDialogActionProtobuf);
                onChanged();
                return this;
            }
            z0Var.e(i10, sendCommandResultHandlerDialogActionProtobuf);
            return this;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public Builder mo29clone() {
            return (Builder) super.mo29clone();
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public Builder mergeFrom(InterfaceC4883d0 interfaceC4883d0) {
            if (interfaceC4883d0 instanceof SendCommandResultHandlerDialogProtobuf) {
                return mergeFrom((SendCommandResultHandlerDialogProtobuf) interfaceC4883d0);
            }
            super.mergeFrom(interfaceC4883d0);
            return this;
        }

        public Builder setActions(int i10, SendCommandResultHandlerDialogActionProtobuf.Builder builder) {
            z0<SendCommandResultHandlerDialogActionProtobuf, SendCommandResultHandlerDialogActionProtobuf.Builder, SendCommandResultHandlerDialogActionProtobufOrBuilder> z0Var = this.actionsBuilder_;
            if (z0Var == null) {
                ensureActionsIsMutable();
                this.actions_.set(i10, builder.build());
                onChanged();
                return this;
            }
            z0Var.t(i10, builder.build());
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
                if (!this.actionsBuilder_.f56488b.isEmpty()) {
                    this.actionsBuilder_.b(sendCommandResultHandlerDialogProtobuf.actions_);
                } else {
                    this.actionsBuilder_.f56487a = null;
                    this.actionsBuilder_ = null;
                    this.actions_ = sendCommandResultHandlerDialogProtobuf.actions_;
                    this.bitField0_ &= -2;
                    this.actionsBuilder_ = I.alwaysUseFieldBuilders ? getActionsFieldBuilder() : null;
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
            mo30mergeUnknownFields(sendCommandResultHandlerDialogProtobuf.getUnknownFields());
            onChanged();
            return this;
        }

        public Builder addActions(SendCommandResultHandlerDialogActionProtobuf.Builder builder) {
            z0<SendCommandResultHandlerDialogActionProtobuf, SendCommandResultHandlerDialogActionProtobuf.Builder, SendCommandResultHandlerDialogActionProtobufOrBuilder> z0Var = this.actionsBuilder_;
            if (z0Var == null) {
                ensureActionsIsMutable();
                this.actions_.add(builder.build());
                onChanged();
                return this;
            }
            z0Var.f(builder.build());
            return this;
        }

        public Builder addActions(int i10, SendCommandResultHandlerDialogActionProtobuf.Builder builder) {
            z0<SendCommandResultHandlerDialogActionProtobuf, SendCommandResultHandlerDialogActionProtobuf.Builder, SendCommandResultHandlerDialogActionProtobufOrBuilder> z0Var = this.actionsBuilder_;
            if (z0Var == null) {
                ensureActionsIsMutable();
                this.actions_.add(i10, builder.build());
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
                                SendCommandResultHandlerDialogActionProtobuf sendCommandResultHandlerDialogActionProtobuf = (SendCommandResultHandlerDialogActionProtobuf) abstractC4892i.v(SendCommandResultHandlerDialogActionProtobuf.PARSER, c4919x);
                                z0<SendCommandResultHandlerDialogActionProtobuf, SendCommandResultHandlerDialogActionProtobuf.Builder, SendCommandResultHandlerDialogActionProtobufOrBuilder> z0Var = this.actionsBuilder_;
                                if (z0Var == null) {
                                    ensureActionsIsMutable();
                                    this.actions_.add(sendCommandResultHandlerDialogActionProtobuf);
                                } else {
                                    z0Var.f(sendCommandResultHandlerDialogActionProtobuf);
                                }
                            } else if (iF == 18) {
                                this.localizedTitle_ = abstractC4892i.m();
                                this.bitField0_ |= 2;
                            } else if (iF != 26) {
                                if (!super.parseUnknownField(abstractC4892i, c4919x, iF)) {
                                }
                            } else {
                                this.localizedMessage_ = abstractC4892i.m();
                                this.bitField0_ |= 4;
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

    public /* synthetic */ SendCommandResultHandlerDialogProtobuf(Builder builder) {
        this((I.b<?>) builder);
    }

    public static SendCommandResultHandlerDialogProtobuf getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final C4908q.b getDescriptor() {
        return MRSendCommandResultMessageProtobuf.internal_static_SendCommandResultHandlerDialogProtobuf_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static SendCommandResultHandlerDialogProtobuf parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (SendCommandResultHandlerDialogProtobuf) I.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static SendCommandResultHandlerDialogProtobuf parseFrom(ByteBuffer byteBuffer) throws L {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InterfaceC4912s0<SendCommandResultHandlerDialogProtobuf> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC4876a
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
        AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
        abstractC4890h.getClass();
        String strB = abstractC4890h.B(K.f55772a);
        if (abstractC4890h.r()) {
            this.localizedMessage_ = strB;
        }
        return strB;
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobufOrBuilder
    public AbstractC4890h getLocalizedMessageBytes() {
        Object obj = this.localizedMessage_;
        if (!(obj instanceof String)) {
            return (AbstractC4890h) obj;
        }
        AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
        this.localizedMessage_ = c0647hG;
        return c0647hG;
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobufOrBuilder
    public String getLocalizedTitle() {
        Object obj = this.localizedTitle_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
        abstractC4890h.getClass();
        String strB = abstractC4890h.B(K.f55772a);
        if (abstractC4890h.r()) {
            this.localizedTitle_ = strB;
        }
        return strB;
    }

    @Override // com.apple.android.music.remoteclient.generated.SendCommandResultHandlerDialogProtobufOrBuilder
    public AbstractC4890h getLocalizedTitleBytes() {
        Object obj = this.localizedTitle_;
        if (!(obj instanceof String)) {
            return (AbstractC4890h) obj;
        }
        AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
        this.localizedTitle_ = c0647hG;
        return c0647hG;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
    public InterfaceC4912s0<SendCommandResultHandlerDialogProtobuf> getParserForType() {
        return PARSER;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public int getSerializedSize() {
        int i10 = this.memoizedSize;
        if (i10 != -1) {
            return i10;
        }
        int iComputeStringSize = 0;
        for (int i11 = 0; i11 < this.actions_.size(); i11++) {
            iComputeStringSize += AbstractC4896k.o(1, this.actions_.get(i11));
        }
        if ((this.bitField0_ & 1) != 0) {
            iComputeStringSize += I.computeStringSize(2, this.localizedTitle_);
        }
        if ((this.bitField0_ & 2) != 0) {
            iComputeStringSize += I.computeStringSize(3, this.localizedMessage_);
        }
        int serializedSize = getUnknownFields().getSerializedSize() + iComputeStringSize;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final M0 getUnknownFields() {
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

    @Override // com.google.protobuf.AbstractC4876a
    public int hashCode() {
        int i10 = this.memoizedHashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = getDescriptor().hashCode() + 779;
        if (getActionsCount() > 0) {
            iHashCode = b.a(iHashCode, 37, 1, 53) + getActionsList().hashCode();
        }
        if (hasLocalizedTitle()) {
            iHashCode = b.a(iHashCode, 37, 2, 53) + getLocalizedTitle().hashCode();
        }
        if (hasLocalizedMessage()) {
            iHashCode = b.a(iHashCode, 37, 3, 53) + getLocalizedMessage().hashCode();
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.I
    public I.f internalGetFieldAccessorTable() {
        I.f fVar = MRSendCommandResultMessageProtobuf.internal_static_SendCommandResultHandlerDialogProtobuf_fieldAccessorTable;
        fVar.c(SendCommandResultHandlerDialogProtobuf.class, Builder.class);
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
        for (int i10 = 0; i10 < getActionsCount(); i10++) {
            if (!getActions(i10).isInitialized()) {
                this.memoizedIsInitialized = (byte) 0;
                return false;
            }
        }
        this.memoizedIsInitialized = (byte) 1;
        return true;
    }

    @Override // com.google.protobuf.I
    public Object newInstance(I.g gVar) {
        return new SendCommandResultHandlerDialogProtobuf();
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public void writeTo(AbstractC4896k abstractC4896k) throws IOException {
        for (int i10 = 0; i10 < this.actions_.size(); i10++) {
            abstractC4896k.J(1, this.actions_.get(i10));
        }
        if ((this.bitField0_ & 1) != 0) {
            I.writeString(abstractC4896k, 2, this.localizedTitle_);
        }
        if ((this.bitField0_ & 2) != 0) {
            I.writeString(abstractC4896k, 3, this.localizedMessage_);
        }
        getUnknownFields().writeTo(abstractC4896k);
    }

    private SendCommandResultHandlerDialogProtobuf(I.b<?> bVar) {
        super(bVar);
        this.localizedTitle_ = "";
        this.localizedMessage_ = "";
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(SendCommandResultHandlerDialogProtobuf sendCommandResultHandlerDialogProtobuf) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(sendCommandResultHandlerDialogProtobuf);
    }

    public static SendCommandResultHandlerDialogProtobuf parseFrom(ByteBuffer byteBuffer, C4919x c4919x) throws L {
        return PARSER.parseFrom(byteBuffer, c4919x);
    }

    public static SendCommandResultHandlerDialogProtobuf parseDelimitedFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (SendCommandResultHandlerDialogProtobuf) I.parseDelimitedWithIOException(PARSER, inputStream, c4919x);
    }

    public static SendCommandResultHandlerDialogProtobuf parseFrom(AbstractC4890h abstractC4890h) throws L {
        return PARSER.parseFrom(abstractC4890h);
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public SendCommandResultHandlerDialogProtobuf getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder toBuilder() {
        int i10 = 0;
        return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
    }

    public static SendCommandResultHandlerDialogProtobuf parseFrom(AbstractC4890h abstractC4890h, C4919x c4919x) throws L {
        return PARSER.parseFrom(abstractC4890h, c4919x);
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static SendCommandResultHandlerDialogProtobuf parseFrom(byte[] bArr) throws L {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.I
    public Builder newBuilderForType(I.c cVar) {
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

    public static SendCommandResultHandlerDialogProtobuf parseFrom(byte[] bArr, C4919x c4919x) throws L {
        return PARSER.parseFrom(bArr, c4919x);
    }

    public static SendCommandResultHandlerDialogProtobuf parseFrom(InputStream inputStream) throws IOException {
        return (SendCommandResultHandlerDialogProtobuf) I.parseWithIOException(PARSER, inputStream);
    }

    public static SendCommandResultHandlerDialogProtobuf parseFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (SendCommandResultHandlerDialogProtobuf) I.parseWithIOException(PARSER, inputStream, c4919x);
    }

    public static SendCommandResultHandlerDialogProtobuf parseFrom(AbstractC4892i abstractC4892i) throws IOException {
        return (SendCommandResultHandlerDialogProtobuf) I.parseWithIOException(PARSER, abstractC4892i);
    }

    public static SendCommandResultHandlerDialogProtobuf parseFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
        return (SendCommandResultHandlerDialogProtobuf) I.parseWithIOException(PARSER, abstractC4892i, c4919x);
    }
}
