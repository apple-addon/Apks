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
public final class UpdateContentItemArtworkMessageProtobuf extends I implements UpdateContentItemArtworkMessageProtobufOrBuilder {
    public static final int CONTENTITEMS_FIELD_NUMBER = 1;
    private static final UpdateContentItemArtworkMessageProtobuf DEFAULT_INSTANCE = new UpdateContentItemArtworkMessageProtobuf();

    @Deprecated
    public static final InterfaceC4912s0<UpdateContentItemArtworkMessageProtobuf> PARSER = new AbstractC4880c<UpdateContentItemArtworkMessageProtobuf>() { // from class: com.apple.android.music.remoteclient.generated.UpdateContentItemArtworkMessageProtobuf.1
        @Override // com.google.protobuf.InterfaceC4912s0
        public UpdateContentItemArtworkMessageProtobuf parsePartialFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws L {
            Builder builderNewBuilder = UpdateContentItemArtworkMessageProtobuf.newBuilder();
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
    public static final int PLAYERPATH_FIELD_NUMBER = 2;
    private static final long serialVersionUID = 0;
    private int bitField0_;
    private List<ContentItemProtobuf> contentItems_;
    private byte memoizedIsInitialized;
    private NowPlayingPlayerPathProtobuf playerPath_;

    /* JADX INFO: compiled from: MusicApp */
    public static final class Builder extends I.b<Builder> implements UpdateContentItemArtworkMessageProtobufOrBuilder {
        private int bitField0_;
        private z0<ContentItemProtobuf, ContentItemProtobuf.Builder, ContentItemProtobufOrBuilder> contentItemsBuilder_;
        private List<ContentItemProtobuf> contentItems_;
        private C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> playerPathBuilder_;
        private NowPlayingPlayerPathProtobuf playerPath_;

        public /* synthetic */ Builder(int i10) {
            this();
        }

        private void buildPartial0(UpdateContentItemArtworkMessageProtobuf updateContentItemArtworkMessageProtobuf) {
            int i10;
            if ((this.bitField0_ & 2) != 0) {
                C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c10 = this.playerPathBuilder_;
                updateContentItemArtworkMessageProtobuf.playerPath_ = c10 == null ? this.playerPath_ : (NowPlayingPlayerPathProtobuf) c10.b();
                i10 = 1;
            } else {
                i10 = 0;
            }
            updateContentItemArtworkMessageProtobuf.bitField0_ = i10 | updateContentItemArtworkMessageProtobuf.bitField0_;
        }

        private void buildPartialRepeatedFields(UpdateContentItemArtworkMessageProtobuf updateContentItemArtworkMessageProtobuf) {
            z0<ContentItemProtobuf, ContentItemProtobuf.Builder, ContentItemProtobufOrBuilder> z0Var = this.contentItemsBuilder_;
            if (z0Var != null) {
                updateContentItemArtworkMessageProtobuf.contentItems_ = z0Var.g();
                return;
            }
            if ((this.bitField0_ & 1) != 0) {
                this.contentItems_ = Collections.unmodifiableList(this.contentItems_);
                this.bitField0_ &= -2;
            }
            updateContentItemArtworkMessageProtobuf.contentItems_ = this.contentItems_;
        }

        private void ensureContentItemsIsMutable() {
            if ((this.bitField0_ & 1) == 0) {
                this.contentItems_ = new ArrayList(this.contentItems_);
                this.bitField0_ |= 1;
            }
        }

        private z0<ContentItemProtobuf, ContentItemProtobuf.Builder, ContentItemProtobufOrBuilder> getContentItemsFieldBuilder() {
            if (this.contentItemsBuilder_ == null) {
                this.contentItemsBuilder_ = new z0<>(this.contentItems_, (this.bitField0_ & 1) != 0, getParentForChildren(), isClean());
                this.contentItems_ = null;
            }
            return this.contentItemsBuilder_;
        }

        public static final C4908q.b getDescriptor() {
            return MRSetStateMessageProto.internal_static_UpdateContentItemArtworkMessageProtobuf_descriptor;
        }

        private C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> getPlayerPathFieldBuilder() {
            if (this.playerPathBuilder_ == null) {
                this.playerPathBuilder_ = new C0<>(getPlayerPath(), getParentForChildren(), isClean());
                this.playerPath_ = null;
            }
            return this.playerPathBuilder_;
        }

        private void maybeForceBuilderInitialization() {
            if (I.alwaysUseFieldBuilders) {
                getContentItemsFieldBuilder();
                getPlayerPathFieldBuilder();
            }
        }

        public Builder addAllContentItems(Iterable<? extends ContentItemProtobuf> iterable) {
            z0<ContentItemProtobuf, ContentItemProtobuf.Builder, ContentItemProtobufOrBuilder> z0Var = this.contentItemsBuilder_;
            if (z0Var != null) {
                z0Var.b(iterable);
                return this;
            }
            ensureContentItemsIsMutable();
            AbstractC4878b.a.addAll((Iterable) iterable, (List) this.contentItems_);
            onChanged();
            return this;
        }

        public Builder addContentItems(ContentItemProtobuf contentItemProtobuf) {
            z0<ContentItemProtobuf, ContentItemProtobuf.Builder, ContentItemProtobufOrBuilder> z0Var = this.contentItemsBuilder_;
            if (z0Var != null) {
                z0Var.f(contentItemProtobuf);
                return this;
            }
            contentItemProtobuf.getClass();
            ensureContentItemsIsMutable();
            this.contentItems_.add(contentItemProtobuf);
            onChanged();
            return this;
        }

        public ContentItemProtobuf.Builder addContentItemsBuilder() {
            return (ContentItemProtobuf.Builder) getContentItemsFieldBuilder().d(ContentItemProtobuf.getDefaultInstance());
        }

        public Builder clearContentItems() {
            z0<ContentItemProtobuf, ContentItemProtobuf.Builder, ContentItemProtobufOrBuilder> z0Var = this.contentItemsBuilder_;
            if (z0Var != null) {
                z0Var.h();
                return this;
            }
            this.contentItems_ = Collections.EMPTY_LIST;
            this.bitField0_ &= -2;
            onChanged();
            return this;
        }

        public Builder clearPlayerPath() {
            this.bitField0_ &= -3;
            this.playerPath_ = null;
            C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c10 = this.playerPathBuilder_;
            if (c10 != null) {
                c10.f55632a = null;
                this.playerPathBuilder_ = null;
            }
            onChanged();
            return this;
        }

        @Override // com.apple.android.music.remoteclient.generated.UpdateContentItemArtworkMessageProtobufOrBuilder
        public ContentItemProtobuf getContentItems(int i10) {
            z0<ContentItemProtobuf, ContentItemProtobuf.Builder, ContentItemProtobufOrBuilder> z0Var = this.contentItemsBuilder_;
            return z0Var == null ? this.contentItems_.get(i10) : (ContentItemProtobuf) z0Var.m(i10, false);
        }

        public ContentItemProtobuf.Builder getContentItemsBuilder(int i10) {
            return (ContentItemProtobuf.Builder) getContentItemsFieldBuilder().k(i10);
        }

        public List<ContentItemProtobuf.Builder> getContentItemsBuilderList() {
            return getContentItemsFieldBuilder().l();
        }

        @Override // com.apple.android.music.remoteclient.generated.UpdateContentItemArtworkMessageProtobufOrBuilder
        public int getContentItemsCount() {
            z0<ContentItemProtobuf, ContentItemProtobuf.Builder, ContentItemProtobufOrBuilder> z0Var = this.contentItemsBuilder_;
            return z0Var == null ? this.contentItems_.size() : z0Var.f56488b.size();
        }

        @Override // com.apple.android.music.remoteclient.generated.UpdateContentItemArtworkMessageProtobufOrBuilder
        public List<ContentItemProtobuf> getContentItemsList() {
            z0<ContentItemProtobuf, ContentItemProtobuf.Builder, ContentItemProtobufOrBuilder> z0Var = this.contentItemsBuilder_;
            return z0Var == null ? Collections.unmodifiableList(this.contentItems_) : z0Var.n();
        }

        @Override // com.apple.android.music.remoteclient.generated.UpdateContentItemArtworkMessageProtobufOrBuilder
        public ContentItemProtobufOrBuilder getContentItemsOrBuilder(int i10) {
            z0<ContentItemProtobuf, ContentItemProtobuf.Builder, ContentItemProtobufOrBuilder> z0Var = this.contentItemsBuilder_;
            return z0Var == null ? this.contentItems_.get(i10) : (ContentItemProtobufOrBuilder) z0Var.o(i10);
        }

        @Override // com.apple.android.music.remoteclient.generated.UpdateContentItemArtworkMessageProtobufOrBuilder
        public List<? extends ContentItemProtobufOrBuilder> getContentItemsOrBuilderList() {
            z0<ContentItemProtobuf, ContentItemProtobuf.Builder, ContentItemProtobufOrBuilder> z0Var = this.contentItemsBuilder_;
            return z0Var != null ? z0Var.p() : Collections.unmodifiableList(this.contentItems_);
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public C4908q.b getDescriptorForType() {
            return MRSetStateMessageProto.internal_static_UpdateContentItemArtworkMessageProtobuf_descriptor;
        }

        @Override // com.apple.android.music.remoteclient.generated.UpdateContentItemArtworkMessageProtobufOrBuilder
        public NowPlayingPlayerPathProtobuf getPlayerPath() {
            C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c10 = this.playerPathBuilder_;
            if (c10 != null) {
                return (NowPlayingPlayerPathProtobuf) c10.e();
            }
            NowPlayingPlayerPathProtobuf nowPlayingPlayerPathProtobuf = this.playerPath_;
            return nowPlayingPlayerPathProtobuf == null ? NowPlayingPlayerPathProtobuf.getDefaultInstance() : nowPlayingPlayerPathProtobuf;
        }

        public NowPlayingPlayerPathProtobuf.Builder getPlayerPathBuilder() {
            this.bitField0_ |= 2;
            onChanged();
            return (NowPlayingPlayerPathProtobuf.Builder) getPlayerPathFieldBuilder().d();
        }

        @Override // com.apple.android.music.remoteclient.generated.UpdateContentItemArtworkMessageProtobufOrBuilder
        public NowPlayingPlayerPathProtobufOrBuilder getPlayerPathOrBuilder() {
            C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c10 = this.playerPathBuilder_;
            if (c10 != null) {
                return (NowPlayingPlayerPathProtobufOrBuilder) c10.f();
            }
            NowPlayingPlayerPathProtobuf nowPlayingPlayerPathProtobuf = this.playerPath_;
            return nowPlayingPlayerPathProtobuf == null ? NowPlayingPlayerPathProtobuf.getDefaultInstance() : nowPlayingPlayerPathProtobuf;
        }

        @Override // com.apple.android.music.remoteclient.generated.UpdateContentItemArtworkMessageProtobufOrBuilder
        public boolean hasPlayerPath() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.google.protobuf.I.b
        public I.f internalGetFieldAccessorTable() {
            I.f fVar = MRSetStateMessageProto.internal_static_UpdateContentItemArtworkMessageProtobuf_fieldAccessorTable;
            fVar.c(UpdateContentItemArtworkMessageProtobuf.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder mergePlayerPath(NowPlayingPlayerPathProtobuf nowPlayingPlayerPathProtobuf) {
            NowPlayingPlayerPathProtobuf nowPlayingPlayerPathProtobuf2;
            C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c10 = this.playerPathBuilder_;
            if (c10 != null) {
                c10.g(nowPlayingPlayerPathProtobuf);
            } else if ((this.bitField0_ & 2) == 0 || (nowPlayingPlayerPathProtobuf2 = this.playerPath_) == null || nowPlayingPlayerPathProtobuf2 == NowPlayingPlayerPathProtobuf.getDefaultInstance()) {
                this.playerPath_ = nowPlayingPlayerPathProtobuf;
            } else {
                getPlayerPathBuilder().mergeFrom(nowPlayingPlayerPathProtobuf);
            }
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder removeContentItems(int i10) {
            z0<ContentItemProtobuf, ContentItemProtobuf.Builder, ContentItemProtobufOrBuilder> z0Var = this.contentItemsBuilder_;
            if (z0Var != null) {
                z0Var.s(i10);
                return this;
            }
            ensureContentItemsIsMutable();
            this.contentItems_.remove(i10);
            onChanged();
            return this;
        }

        public Builder setContentItems(int i10, ContentItemProtobuf contentItemProtobuf) {
            z0<ContentItemProtobuf, ContentItemProtobuf.Builder, ContentItemProtobufOrBuilder> z0Var = this.contentItemsBuilder_;
            if (z0Var != null) {
                z0Var.t(i10, contentItemProtobuf);
                return this;
            }
            contentItemProtobuf.getClass();
            ensureContentItemsIsMutable();
            this.contentItems_.set(i10, contentItemProtobuf);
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
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public /* synthetic */ Builder(I.c cVar, int i10) {
            this(cVar);
        }

        private Builder() {
            this.contentItems_ = Collections.EMPTY_LIST;
            maybeForceBuilderInitialization();
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder addRepeatedField(C4908q.g gVar, Object obj) {
            return (Builder) super.addRepeatedField(gVar, obj);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public UpdateContentItemArtworkMessageProtobuf build() {
            UpdateContentItemArtworkMessageProtobuf updateContentItemArtworkMessageProtobufBuildPartial = buildPartial();
            if (updateContentItemArtworkMessageProtobufBuildPartial.isInitialized()) {
                return updateContentItemArtworkMessageProtobufBuildPartial;
            }
            throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) updateContentItemArtworkMessageProtobufBuildPartial);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public UpdateContentItemArtworkMessageProtobuf buildPartial() {
            UpdateContentItemArtworkMessageProtobuf updateContentItemArtworkMessageProtobuf = new UpdateContentItemArtworkMessageProtobuf(this);
            buildPartialRepeatedFields(updateContentItemArtworkMessageProtobuf);
            if (this.bitField0_ != 0) {
                buildPartial0(updateContentItemArtworkMessageProtobuf);
            }
            onBuilt();
            return updateContentItemArtworkMessageProtobuf;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder clearField(C4908q.g gVar) {
            return (Builder) super.clearField(gVar);
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public UpdateContentItemArtworkMessageProtobuf getDefaultInstanceForType() {
            return UpdateContentItemArtworkMessageProtobuf.getDefaultInstance();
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

        public ContentItemProtobuf.Builder addContentItemsBuilder(int i10) {
            return (ContentItemProtobuf.Builder) getContentItemsFieldBuilder().c(i10, ContentItemProtobuf.getDefaultInstance());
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
            z0<ContentItemProtobuf, ContentItemProtobuf.Builder, ContentItemProtobufOrBuilder> z0Var = this.contentItemsBuilder_;
            if (z0Var == null) {
                this.contentItems_ = Collections.EMPTY_LIST;
            } else {
                this.contentItems_ = null;
                z0Var.h();
            }
            this.bitField0_ &= -2;
            this.playerPath_ = null;
            C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c10 = this.playerPathBuilder_;
            if (c10 != null) {
                c10.f55632a = null;
                this.playerPathBuilder_ = null;
            }
            return this;
        }

        private Builder(I.c cVar) {
            super(cVar);
            this.contentItems_ = Collections.EMPTY_LIST;
            maybeForceBuilderInitialization();
        }

        public Builder addContentItems(int i10, ContentItemProtobuf contentItemProtobuf) {
            z0<ContentItemProtobuf, ContentItemProtobuf.Builder, ContentItemProtobufOrBuilder> z0Var = this.contentItemsBuilder_;
            if (z0Var == null) {
                contentItemProtobuf.getClass();
                ensureContentItemsIsMutable();
                this.contentItems_.add(i10, contentItemProtobuf);
                onChanged();
                return this;
            }
            z0Var.e(i10, contentItemProtobuf);
            return this;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public Builder mo29clone() {
            return (Builder) super.mo29clone();
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public Builder mergeFrom(InterfaceC4883d0 interfaceC4883d0) {
            if (interfaceC4883d0 instanceof UpdateContentItemArtworkMessageProtobuf) {
                return mergeFrom((UpdateContentItemArtworkMessageProtobuf) interfaceC4883d0);
            }
            super.mergeFrom(interfaceC4883d0);
            return this;
        }

        public Builder setContentItems(int i10, ContentItemProtobuf.Builder builder) {
            z0<ContentItemProtobuf, ContentItemProtobuf.Builder, ContentItemProtobufOrBuilder> z0Var = this.contentItemsBuilder_;
            if (z0Var == null) {
                ensureContentItemsIsMutable();
                this.contentItems_.set(i10, builder.build());
                onChanged();
                return this;
            }
            z0Var.t(i10, builder.build());
            return this;
        }

        public Builder setPlayerPath(NowPlayingPlayerPathProtobuf.Builder builder) {
            C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c10 = this.playerPathBuilder_;
            if (c10 == null) {
                this.playerPath_ = builder.build();
            } else {
                c10.i(builder.build());
            }
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder mergeFrom(UpdateContentItemArtworkMessageProtobuf updateContentItemArtworkMessageProtobuf) {
            if (updateContentItemArtworkMessageProtobuf == UpdateContentItemArtworkMessageProtobuf.getDefaultInstance()) {
                return this;
            }
            if (this.contentItemsBuilder_ == null) {
                if (!updateContentItemArtworkMessageProtobuf.contentItems_.isEmpty()) {
                    if (this.contentItems_.isEmpty()) {
                        this.contentItems_ = updateContentItemArtworkMessageProtobuf.contentItems_;
                        this.bitField0_ &= -2;
                    } else {
                        ensureContentItemsIsMutable();
                        this.contentItems_.addAll(updateContentItemArtworkMessageProtobuf.contentItems_);
                    }
                    onChanged();
                }
            } else if (!updateContentItemArtworkMessageProtobuf.contentItems_.isEmpty()) {
                if (!this.contentItemsBuilder_.f56488b.isEmpty()) {
                    this.contentItemsBuilder_.b(updateContentItemArtworkMessageProtobuf.contentItems_);
                } else {
                    this.contentItemsBuilder_.f56487a = null;
                    this.contentItemsBuilder_ = null;
                    this.contentItems_ = updateContentItemArtworkMessageProtobuf.contentItems_;
                    this.bitField0_ &= -2;
                    this.contentItemsBuilder_ = I.alwaysUseFieldBuilders ? getContentItemsFieldBuilder() : null;
                }
            }
            if (updateContentItemArtworkMessageProtobuf.hasPlayerPath()) {
                mergePlayerPath(updateContentItemArtworkMessageProtobuf.getPlayerPath());
            }
            mo30mergeUnknownFields(updateContentItemArtworkMessageProtobuf.getUnknownFields());
            onChanged();
            return this;
        }

        public Builder addContentItems(ContentItemProtobuf.Builder builder) {
            z0<ContentItemProtobuf, ContentItemProtobuf.Builder, ContentItemProtobufOrBuilder> z0Var = this.contentItemsBuilder_;
            if (z0Var == null) {
                ensureContentItemsIsMutable();
                this.contentItems_.add(builder.build());
                onChanged();
                return this;
            }
            z0Var.f(builder.build());
            return this;
        }

        public Builder addContentItems(int i10, ContentItemProtobuf.Builder builder) {
            z0<ContentItemProtobuf, ContentItemProtobuf.Builder, ContentItemProtobufOrBuilder> z0Var = this.contentItemsBuilder_;
            if (z0Var == null) {
                ensureContentItemsIsMutable();
                this.contentItems_.add(i10, builder.build());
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
                                ContentItemProtobuf contentItemProtobuf = (ContentItemProtobuf) abstractC4892i.v(ContentItemProtobuf.PARSER, c4919x);
                                z0<ContentItemProtobuf, ContentItemProtobuf.Builder, ContentItemProtobufOrBuilder> z0Var = this.contentItemsBuilder_;
                                if (z0Var == null) {
                                    ensureContentItemsIsMutable();
                                    this.contentItems_.add(contentItemProtobuf);
                                } else {
                                    z0Var.f(contentItemProtobuf);
                                }
                            } else if (iF != 18) {
                                if (!super.parseUnknownField(abstractC4892i, c4919x, iF)) {
                                }
                            } else {
                                abstractC4892i.w(getPlayerPathFieldBuilder().d(), c4919x);
                                this.bitField0_ |= 2;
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

    public /* synthetic */ UpdateContentItemArtworkMessageProtobuf(Builder builder) {
        this((I.b<?>) builder);
    }

    public static UpdateContentItemArtworkMessageProtobuf getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final C4908q.b getDescriptor() {
        return MRSetStateMessageProto.internal_static_UpdateContentItemArtworkMessageProtobuf_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static UpdateContentItemArtworkMessageProtobuf parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (UpdateContentItemArtworkMessageProtobuf) I.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static UpdateContentItemArtworkMessageProtobuf parseFrom(ByteBuffer byteBuffer) throws L {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InterfaceC4912s0<UpdateContentItemArtworkMessageProtobuf> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC4876a
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof UpdateContentItemArtworkMessageProtobuf)) {
            return super.equals(obj);
        }
        UpdateContentItemArtworkMessageProtobuf updateContentItemArtworkMessageProtobuf = (UpdateContentItemArtworkMessageProtobuf) obj;
        if (getContentItemsList().equals(updateContentItemArtworkMessageProtobuf.getContentItemsList()) && hasPlayerPath() == updateContentItemArtworkMessageProtobuf.hasPlayerPath()) {
            return (!hasPlayerPath() || getPlayerPath().equals(updateContentItemArtworkMessageProtobuf.getPlayerPath())) && getUnknownFields().equals(updateContentItemArtworkMessageProtobuf.getUnknownFields());
        }
        return false;
    }

    @Override // com.apple.android.music.remoteclient.generated.UpdateContentItemArtworkMessageProtobufOrBuilder
    public ContentItemProtobuf getContentItems(int i10) {
        return this.contentItems_.get(i10);
    }

    @Override // com.apple.android.music.remoteclient.generated.UpdateContentItemArtworkMessageProtobufOrBuilder
    public int getContentItemsCount() {
        return this.contentItems_.size();
    }

    @Override // com.apple.android.music.remoteclient.generated.UpdateContentItemArtworkMessageProtobufOrBuilder
    public List<ContentItemProtobuf> getContentItemsList() {
        return this.contentItems_;
    }

    @Override // com.apple.android.music.remoteclient.generated.UpdateContentItemArtworkMessageProtobufOrBuilder
    public ContentItemProtobufOrBuilder getContentItemsOrBuilder(int i10) {
        return this.contentItems_.get(i10);
    }

    @Override // com.apple.android.music.remoteclient.generated.UpdateContentItemArtworkMessageProtobufOrBuilder
    public List<? extends ContentItemProtobufOrBuilder> getContentItemsOrBuilderList() {
        return this.contentItems_;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
    public InterfaceC4912s0<UpdateContentItemArtworkMessageProtobuf> getParserForType() {
        return PARSER;
    }

    @Override // com.apple.android.music.remoteclient.generated.UpdateContentItemArtworkMessageProtobufOrBuilder
    public NowPlayingPlayerPathProtobuf getPlayerPath() {
        NowPlayingPlayerPathProtobuf nowPlayingPlayerPathProtobuf = this.playerPath_;
        return nowPlayingPlayerPathProtobuf == null ? NowPlayingPlayerPathProtobuf.getDefaultInstance() : nowPlayingPlayerPathProtobuf;
    }

    @Override // com.apple.android.music.remoteclient.generated.UpdateContentItemArtworkMessageProtobufOrBuilder
    public NowPlayingPlayerPathProtobufOrBuilder getPlayerPathOrBuilder() {
        NowPlayingPlayerPathProtobuf nowPlayingPlayerPathProtobuf = this.playerPath_;
        return nowPlayingPlayerPathProtobuf == null ? NowPlayingPlayerPathProtobuf.getDefaultInstance() : nowPlayingPlayerPathProtobuf;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public int getSerializedSize() {
        int i10 = this.memoizedSize;
        if (i10 != -1) {
            return i10;
        }
        int iO = 0;
        for (int i11 = 0; i11 < this.contentItems_.size(); i11++) {
            iO += AbstractC4896k.o(1, this.contentItems_.get(i11));
        }
        if ((this.bitField0_ & 1) != 0) {
            iO += AbstractC4896k.o(2, getPlayerPath());
        }
        int serializedSize = getUnknownFields().getSerializedSize() + iO;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final M0 getUnknownFields() {
        return this.unknownFields;
    }

    @Override // com.apple.android.music.remoteclient.generated.UpdateContentItemArtworkMessageProtobufOrBuilder
    public boolean hasPlayerPath() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.google.protobuf.AbstractC4876a
    public int hashCode() {
        int i10 = this.memoizedHashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = getDescriptor().hashCode() + 779;
        if (getContentItemsCount() > 0) {
            iHashCode = b.a(iHashCode, 37, 1, 53) + getContentItemsList().hashCode();
        }
        if (hasPlayerPath()) {
            iHashCode = b.a(iHashCode, 37, 2, 53) + getPlayerPath().hashCode();
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.I
    public I.f internalGetFieldAccessorTable() {
        I.f fVar = MRSetStateMessageProto.internal_static_UpdateContentItemArtworkMessageProtobuf_fieldAccessorTable;
        fVar.c(UpdateContentItemArtworkMessageProtobuf.class, Builder.class);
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
        return new UpdateContentItemArtworkMessageProtobuf();
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public void writeTo(AbstractC4896k abstractC4896k) throws IOException {
        for (int i10 = 0; i10 < this.contentItems_.size(); i10++) {
            abstractC4896k.J(1, this.contentItems_.get(i10));
        }
        if ((this.bitField0_ & 1) != 0) {
            abstractC4896k.J(2, getPlayerPath());
        }
        getUnknownFields().writeTo(abstractC4896k);
    }

    private UpdateContentItemArtworkMessageProtobuf(I.b<?> bVar) {
        super(bVar);
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(UpdateContentItemArtworkMessageProtobuf updateContentItemArtworkMessageProtobuf) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(updateContentItemArtworkMessageProtobuf);
    }

    public static UpdateContentItemArtworkMessageProtobuf parseFrom(ByteBuffer byteBuffer, C4919x c4919x) throws L {
        return PARSER.parseFrom(byteBuffer, c4919x);
    }

    public static UpdateContentItemArtworkMessageProtobuf parseDelimitedFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (UpdateContentItemArtworkMessageProtobuf) I.parseDelimitedWithIOException(PARSER, inputStream, c4919x);
    }

    public static UpdateContentItemArtworkMessageProtobuf parseFrom(AbstractC4890h abstractC4890h) throws L {
        return PARSER.parseFrom(abstractC4890h);
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public UpdateContentItemArtworkMessageProtobuf getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder toBuilder() {
        int i10 = 0;
        return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
    }

    private UpdateContentItemArtworkMessageProtobuf() {
        this.memoizedIsInitialized = (byte) -1;
        this.contentItems_ = Collections.EMPTY_LIST;
    }

    public static UpdateContentItemArtworkMessageProtobuf parseFrom(AbstractC4890h abstractC4890h, C4919x c4919x) throws L {
        return PARSER.parseFrom(abstractC4890h, c4919x);
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static UpdateContentItemArtworkMessageProtobuf parseFrom(byte[] bArr) throws L {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.I
    public Builder newBuilderForType(I.c cVar) {
        return new Builder(cVar, 0);
    }

    public static UpdateContentItemArtworkMessageProtobuf parseFrom(byte[] bArr, C4919x c4919x) throws L {
        return PARSER.parseFrom(bArr, c4919x);
    }

    public static UpdateContentItemArtworkMessageProtobuf parseFrom(InputStream inputStream) throws IOException {
        return (UpdateContentItemArtworkMessageProtobuf) I.parseWithIOException(PARSER, inputStream);
    }

    public static UpdateContentItemArtworkMessageProtobuf parseFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (UpdateContentItemArtworkMessageProtobuf) I.parseWithIOException(PARSER, inputStream, c4919x);
    }

    public static UpdateContentItemArtworkMessageProtobuf parseFrom(AbstractC4892i abstractC4892i) throws IOException {
        return (UpdateContentItemArtworkMessageProtobuf) I.parseWithIOException(PARSER, abstractC4892i);
    }

    public static UpdateContentItemArtworkMessageProtobuf parseFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
        return (UpdateContentItemArtworkMessageProtobuf) I.parseWithIOException(PARSER, abstractC4892i, c4919x);
    }
}
