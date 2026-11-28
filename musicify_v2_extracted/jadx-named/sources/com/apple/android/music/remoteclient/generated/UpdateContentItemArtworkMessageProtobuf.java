package com.apple.android.music.remoteclient.generated;

import com.google.protobuf.AbstractC17945I;
import com.google.protobuf.AbstractC17975a;
import com.google.protobuf.AbstractC17977b;
import com.google.protobuf.AbstractC17979c;
import com.google.protobuf.AbstractC17989h;
import com.google.protobuf.AbstractC17991i;
import com.google.protobuf.AbstractC17995k;
import com.google.protobuf.C17934C0;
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
public final class UpdateContentItemArtworkMessageProtobuf extends AbstractC17945I implements UpdateContentItemArtworkMessageProtobufOrBuilder {
    public static final int CONTENTITEMS_FIELD_NUMBER = 1;
    private static final UpdateContentItemArtworkMessageProtobuf DEFAULT_INSTANCE = new UpdateContentItemArtworkMessageProtobuf();

    @Deprecated
    public static final InterfaceC18012s0<UpdateContentItemArtworkMessageProtobuf> PARSER = new AbstractC17979c<UpdateContentItemArtworkMessageProtobuf>() { // from class: com.apple.android.music.remoteclient.generated.UpdateContentItemArtworkMessageProtobuf.1
        @Override // com.google.protobuf.InterfaceC18012s0
        public UpdateContentItemArtworkMessageProtobuf parsePartialFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws C17951L {
            Builder builderNewBuilder = UpdateContentItemArtworkMessageProtobuf.newBuilder();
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
    public static final int PLAYERPATH_FIELD_NUMBER = 2;
    private static final long serialVersionUID = 0;
    private int bitField0_;
    private List<ContentItemProtobuf> contentItems_;
    private byte memoizedIsInitialized;
    private NowPlayingPlayerPathProtobuf playerPath_;

    /* JADX INFO: compiled from: MusicApp */
    public static final class Builder extends AbstractC17945I.b<Builder> implements UpdateContentItemArtworkMessageProtobufOrBuilder {
        private int bitField0_;
        private C18026z0<ContentItemProtobuf, ContentItemProtobuf.Builder, ContentItemProtobufOrBuilder> contentItemsBuilder_;
        private List<ContentItemProtobuf> contentItems_;
        private C17934C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> playerPathBuilder_;
        private NowPlayingPlayerPathProtobuf playerPath_;

        public /* synthetic */ Builder(int i10) {
            this();
        }

        private void buildPartial0(UpdateContentItemArtworkMessageProtobuf updateContentItemArtworkMessageProtobuf) {
            int i10;
            if ((this.bitField0_ & 2) != 0) {
                C17934C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c17934c0 = this.playerPathBuilder_;
                updateContentItemArtworkMessageProtobuf.playerPath_ = c17934c0 == null ? this.playerPath_ : (NowPlayingPlayerPathProtobuf) c17934c0.m23146b();
                i10 = 1;
            } else {
                i10 = 0;
            }
            updateContentItemArtworkMessageProtobuf.bitField0_ = i10 | updateContentItemArtworkMessageProtobuf.bitField0_;
        }

        private void buildPartialRepeatedFields(UpdateContentItemArtworkMessageProtobuf updateContentItemArtworkMessageProtobuf) {
            C18026z0<ContentItemProtobuf, ContentItemProtobuf.Builder, ContentItemProtobufOrBuilder> c18026z0 = this.contentItemsBuilder_;
            if (c18026z0 != null) {
                updateContentItemArtworkMessageProtobuf.contentItems_ = c18026z0.m23998g();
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

        private C18026z0<ContentItemProtobuf, ContentItemProtobuf.Builder, ContentItemProtobufOrBuilder> getContentItemsFieldBuilder() {
            if (this.contentItemsBuilder_ == null) {
                this.contentItemsBuilder_ = new C18026z0<>(this.contentItems_, (this.bitField0_ & 1) != 0, getParentForChildren(), isClean());
                this.contentItems_ = null;
            }
            return this.contentItemsBuilder_;
        }

        public static final C18007q.b getDescriptor() {
            return MRSetStateMessageProto.f49662xa8e2045c;
        }

        private C17934C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> getPlayerPathFieldBuilder() {
            if (this.playerPathBuilder_ == null) {
                this.playerPathBuilder_ = new C17934C0<>(getPlayerPath(), getParentForChildren(), isClean());
                this.playerPath_ = null;
            }
            return this.playerPathBuilder_;
        }

        private void maybeForceBuilderInitialization() {
            if (AbstractC17945I.alwaysUseFieldBuilders) {
                getContentItemsFieldBuilder();
                getPlayerPathFieldBuilder();
            }
        }

        public Builder addAllContentItems(Iterable<? extends ContentItemProtobuf> iterable) {
            C18026z0<ContentItemProtobuf, ContentItemProtobuf.Builder, ContentItemProtobufOrBuilder> c18026z0 = this.contentItemsBuilder_;
            if (c18026z0 != null) {
                c18026z0.m23993b(iterable);
                return this;
            }
            ensureContentItemsIsMutable();
            AbstractC17977b.a.addAll((Iterable) iterable, (List) this.contentItems_);
            onChanged();
            return this;
        }

        public Builder addContentItems(ContentItemProtobuf contentItemProtobuf) {
            C18026z0<ContentItemProtobuf, ContentItemProtobuf.Builder, ContentItemProtobufOrBuilder> c18026z0 = this.contentItemsBuilder_;
            if (c18026z0 != null) {
                c18026z0.m23997f(contentItemProtobuf);
                return this;
            }
            contentItemProtobuf.getClass();
            ensureContentItemsIsMutable();
            this.contentItems_.add(contentItemProtobuf);
            onChanged();
            return this;
        }

        public ContentItemProtobuf.Builder addContentItemsBuilder() {
            return (ContentItemProtobuf.Builder) getContentItemsFieldBuilder().m23995d(ContentItemProtobuf.getDefaultInstance());
        }

        public Builder clearContentItems() {
            C18026z0<ContentItemProtobuf, ContentItemProtobuf.Builder, ContentItemProtobufOrBuilder> c18026z0 = this.contentItemsBuilder_;
            if (c18026z0 != null) {
                c18026z0.m23999h();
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
            C17934C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c17934c0 = this.playerPathBuilder_;
            if (c17934c0 != null) {
                c17934c0.f57109a = null;
                this.playerPathBuilder_ = null;
            }
            onChanged();
            return this;
        }

        @Override // com.apple.android.music.remoteclient.generated.UpdateContentItemArtworkMessageProtobufOrBuilder
        public ContentItemProtobuf getContentItems(int i10) {
            C18026z0<ContentItemProtobuf, ContentItemProtobuf.Builder, ContentItemProtobufOrBuilder> c18026z0 = this.contentItemsBuilder_;
            return c18026z0 == null ? this.contentItems_.get(i10) : (ContentItemProtobuf) c18026z0.m24004m(i10, false);
        }

        public ContentItemProtobuf.Builder getContentItemsBuilder(int i10) {
            return (ContentItemProtobuf.Builder) getContentItemsFieldBuilder().m24002k(i10);
        }

        public List<ContentItemProtobuf.Builder> getContentItemsBuilderList() {
            return getContentItemsFieldBuilder().m24003l();
        }

        @Override // com.apple.android.music.remoteclient.generated.UpdateContentItemArtworkMessageProtobufOrBuilder
        public int getContentItemsCount() {
            C18026z0<ContentItemProtobuf, ContentItemProtobuf.Builder, ContentItemProtobufOrBuilder> c18026z0 = this.contentItemsBuilder_;
            return c18026z0 == null ? this.contentItems_.size() : c18026z0.f57985b.size();
        }

        @Override // com.apple.android.music.remoteclient.generated.UpdateContentItemArtworkMessageProtobufOrBuilder
        public List<ContentItemProtobuf> getContentItemsList() {
            C18026z0<ContentItemProtobuf, ContentItemProtobuf.Builder, ContentItemProtobufOrBuilder> c18026z0 = this.contentItemsBuilder_;
            return c18026z0 == null ? Collections.unmodifiableList(this.contentItems_) : c18026z0.m24005n();
        }

        @Override // com.apple.android.music.remoteclient.generated.UpdateContentItemArtworkMessageProtobufOrBuilder
        public ContentItemProtobufOrBuilder getContentItemsOrBuilder(int i10) {
            C18026z0<ContentItemProtobuf, ContentItemProtobuf.Builder, ContentItemProtobufOrBuilder> c18026z0 = this.contentItemsBuilder_;
            return c18026z0 == null ? this.contentItems_.get(i10) : (ContentItemProtobufOrBuilder) c18026z0.m24006o(i10);
        }

        @Override // com.apple.android.music.remoteclient.generated.UpdateContentItemArtworkMessageProtobufOrBuilder
        public List<? extends ContentItemProtobufOrBuilder> getContentItemsOrBuilderList() {
            C18026z0<ContentItemProtobuf, ContentItemProtobuf.Builder, ContentItemProtobufOrBuilder> c18026z0 = this.contentItemsBuilder_;
            return c18026z0 != null ? c18026z0.m24007p() : Collections.unmodifiableList(this.contentItems_);
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public C18007q.b getDescriptorForType() {
            return MRSetStateMessageProto.f49662xa8e2045c;
        }

        @Override // com.apple.android.music.remoteclient.generated.UpdateContentItemArtworkMessageProtobufOrBuilder
        public NowPlayingPlayerPathProtobuf getPlayerPath() {
            C17934C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c17934c0 = this.playerPathBuilder_;
            if (c17934c0 != null) {
                return (NowPlayingPlayerPathProtobuf) c17934c0.m23149e();
            }
            NowPlayingPlayerPathProtobuf nowPlayingPlayerPathProtobuf = this.playerPath_;
            return nowPlayingPlayerPathProtobuf == null ? NowPlayingPlayerPathProtobuf.getDefaultInstance() : nowPlayingPlayerPathProtobuf;
        }

        public NowPlayingPlayerPathProtobuf.Builder getPlayerPathBuilder() {
            this.bitField0_ |= 2;
            onChanged();
            return (NowPlayingPlayerPathProtobuf.Builder) getPlayerPathFieldBuilder().m23148d();
        }

        @Override // com.apple.android.music.remoteclient.generated.UpdateContentItemArtworkMessageProtobufOrBuilder
        public NowPlayingPlayerPathProtobufOrBuilder getPlayerPathOrBuilder() {
            C17934C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c17934c0 = this.playerPathBuilder_;
            if (c17934c0 != null) {
                return (NowPlayingPlayerPathProtobufOrBuilder) c17934c0.m23150f();
            }
            NowPlayingPlayerPathProtobuf nowPlayingPlayerPathProtobuf = this.playerPath_;
            return nowPlayingPlayerPathProtobuf == null ? NowPlayingPlayerPathProtobuf.getDefaultInstance() : nowPlayingPlayerPathProtobuf;
        }

        @Override // com.apple.android.music.remoteclient.generated.UpdateContentItemArtworkMessageProtobufOrBuilder
        public boolean hasPlayerPath() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.google.protobuf.AbstractC17945I.b
        public AbstractC17945I.f internalGetFieldAccessorTable() {
            AbstractC17945I.f fVar = MRSetStateMessageProto.f49663x24a50eda;
            fVar.m23256c(UpdateContentItemArtworkMessageProtobuf.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder mergePlayerPath(NowPlayingPlayerPathProtobuf nowPlayingPlayerPathProtobuf) {
            NowPlayingPlayerPathProtobuf nowPlayingPlayerPathProtobuf2;
            C17934C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c17934c0 = this.playerPathBuilder_;
            if (c17934c0 != null) {
                c17934c0.m23151g(nowPlayingPlayerPathProtobuf);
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
            C18026z0<ContentItemProtobuf, ContentItemProtobuf.Builder, ContentItemProtobufOrBuilder> c18026z0 = this.contentItemsBuilder_;
            if (c18026z0 != null) {
                c18026z0.m24010s(i10);
                return this;
            }
            ensureContentItemsIsMutable();
            this.contentItems_.remove(i10);
            onChanged();
            return this;
        }

        public Builder setContentItems(int i10, ContentItemProtobuf contentItemProtobuf) {
            C18026z0<ContentItemProtobuf, ContentItemProtobuf.Builder, ContentItemProtobufOrBuilder> c18026z0 = this.contentItemsBuilder_;
            if (c18026z0 != null) {
                c18026z0.m24011t(i10, contentItemProtobuf);
                return this;
            }
            contentItemProtobuf.getClass();
            ensureContentItemsIsMutable();
            this.contentItems_.set(i10, contentItemProtobuf);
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
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public /* synthetic */ Builder(AbstractC17945I.c cVar, int i10) {
            this(cVar);
        }

        private Builder() {
            this.contentItems_ = Collections.EMPTY_LIST;
            maybeForceBuilderInitialization();
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
        public Builder addRepeatedField(C18007q.g gVar, Object obj) {
            return (Builder) super.addRepeatedField(gVar, obj);
        }

        @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
        public UpdateContentItemArtworkMessageProtobuf build() {
            UpdateContentItemArtworkMessageProtobuf updateContentItemArtworkMessageProtobufBuildPartial = buildPartial();
            if (updateContentItemArtworkMessageProtobufBuildPartial.isInitialized()) {
                return updateContentItemArtworkMessageProtobufBuildPartial;
            }
            throw AbstractC17975a.a.newUninitializedMessageException((InterfaceC17982d0) updateContentItemArtworkMessageProtobufBuildPartial);
        }

        @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
        public UpdateContentItemArtworkMessageProtobuf buildPartial() {
            UpdateContentItemArtworkMessageProtobuf updateContentItemArtworkMessageProtobuf = new UpdateContentItemArtworkMessageProtobuf(this);
            buildPartialRepeatedFields(updateContentItemArtworkMessageProtobuf);
            if (this.bitField0_ != 0) {
                buildPartial0(updateContentItemArtworkMessageProtobuf);
            }
            onBuilt();
            return updateContentItemArtworkMessageProtobuf;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
        public Builder clearField(C18007q.g gVar) {
            return (Builder) super.clearField(gVar);
        }

        @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public UpdateContentItemArtworkMessageProtobuf getDefaultInstanceForType() {
            return UpdateContentItemArtworkMessageProtobuf.getDefaultInstance();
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

        public ContentItemProtobuf.Builder addContentItemsBuilder(int i10) {
            return (ContentItemProtobuf.Builder) getContentItemsFieldBuilder().m23994c(i10, ContentItemProtobuf.getDefaultInstance());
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
            C18026z0<ContentItemProtobuf, ContentItemProtobuf.Builder, ContentItemProtobufOrBuilder> c18026z0 = this.contentItemsBuilder_;
            if (c18026z0 == null) {
                this.contentItems_ = Collections.EMPTY_LIST;
            } else {
                this.contentItems_ = null;
                c18026z0.m23999h();
            }
            this.bitField0_ &= -2;
            this.playerPath_ = null;
            C17934C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c17934c0 = this.playerPathBuilder_;
            if (c17934c0 != null) {
                c17934c0.f57109a = null;
                this.playerPathBuilder_ = null;
            }
            return this;
        }

        private Builder(AbstractC17945I.c cVar) {
            super(cVar);
            this.contentItems_ = Collections.EMPTY_LIST;
            maybeForceBuilderInitialization();
        }

        public Builder addContentItems(int i10, ContentItemProtobuf contentItemProtobuf) {
            C18026z0<ContentItemProtobuf, ContentItemProtobuf.Builder, ContentItemProtobufOrBuilder> c18026z0 = this.contentItemsBuilder_;
            if (c18026z0 == null) {
                contentItemProtobuf.getClass();
                ensureContentItemsIsMutable();
                this.contentItems_.add(i10, contentItemProtobuf);
                onChanged();
                return this;
            }
            c18026z0.m23996e(i10, contentItemProtobuf);
            return this;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a, com.google.protobuf.AbstractC17977b.a
        /* JADX INFO: renamed from: clone */
        public Builder mo32334clone() {
            return (Builder) super.mo32334clone();
        }

        @Override // com.google.protobuf.AbstractC17975a.a, com.google.protobuf.InterfaceC17982d0.a
        public Builder mergeFrom(InterfaceC17982d0 interfaceC17982d0) {
            if (interfaceC17982d0 instanceof UpdateContentItemArtworkMessageProtobuf) {
                return mergeFrom((UpdateContentItemArtworkMessageProtobuf) interfaceC17982d0);
            }
            super.mergeFrom(interfaceC17982d0);
            return this;
        }

        public Builder setContentItems(int i10, ContentItemProtobuf.Builder builder) {
            C18026z0<ContentItemProtobuf, ContentItemProtobuf.Builder, ContentItemProtobufOrBuilder> c18026z0 = this.contentItemsBuilder_;
            if (c18026z0 == null) {
                ensureContentItemsIsMutable();
                this.contentItems_.set(i10, builder.build());
                onChanged();
                return this;
            }
            c18026z0.m24011t(i10, builder.build());
            return this;
        }

        public Builder setPlayerPath(NowPlayingPlayerPathProtobuf.Builder builder) {
            C17934C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c17934c0 = this.playerPathBuilder_;
            if (c17934c0 == null) {
                this.playerPath_ = builder.build();
            } else {
                c17934c0.m23153i(builder.build());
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
                if (!this.contentItemsBuilder_.f57985b.isEmpty()) {
                    this.contentItemsBuilder_.m23993b(updateContentItemArtworkMessageProtobuf.contentItems_);
                } else {
                    this.contentItemsBuilder_.f57984a = null;
                    this.contentItemsBuilder_ = null;
                    this.contentItems_ = updateContentItemArtworkMessageProtobuf.contentItems_;
                    this.bitField0_ &= -2;
                    this.contentItemsBuilder_ = AbstractC17945I.alwaysUseFieldBuilders ? getContentItemsFieldBuilder() : null;
                }
            }
            if (updateContentItemArtworkMessageProtobuf.hasPlayerPath()) {
                mergePlayerPath(updateContentItemArtworkMessageProtobuf.getPlayerPath());
            }
            mo32335mergeUnknownFields(updateContentItemArtworkMessageProtobuf.getUnknownFields());
            onChanged();
            return this;
        }

        public Builder addContentItems(ContentItemProtobuf.Builder builder) {
            C18026z0<ContentItemProtobuf, ContentItemProtobuf.Builder, ContentItemProtobufOrBuilder> c18026z0 = this.contentItemsBuilder_;
            if (c18026z0 == null) {
                ensureContentItemsIsMutable();
                this.contentItems_.add(builder.build());
                onChanged();
                return this;
            }
            c18026z0.m23997f(builder.build());
            return this;
        }

        public Builder addContentItems(int i10, ContentItemProtobuf.Builder builder) {
            C18026z0<ContentItemProtobuf, ContentItemProtobuf.Builder, ContentItemProtobufOrBuilder> c18026z0 = this.contentItemsBuilder_;
            if (c18026z0 == null) {
                ensureContentItemsIsMutable();
                this.contentItems_.add(i10, builder.build());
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
                                ContentItemProtobuf contentItemProtobuf = (ContentItemProtobuf) abstractC17991i.mo23482v(ContentItemProtobuf.PARSER, c18021x);
                                C18026z0<ContentItemProtobuf, ContentItemProtobuf.Builder, ContentItemProtobufOrBuilder> c18026z0 = this.contentItemsBuilder_;
                                if (c18026z0 == null) {
                                    ensureContentItemsIsMutable();
                                    this.contentItems_.add(contentItemProtobuf);
                                } else {
                                    c18026z0.m23997f(contentItemProtobuf);
                                }
                            } else if (iMo23461F != 18) {
                                if (!super.parseUnknownField(abstractC17991i, c18021x, iMo23461F)) {
                                }
                            } else {
                                abstractC17991i.mo23483w(getPlayerPathFieldBuilder().m23148d(), c18021x);
                                this.bitField0_ |= 2;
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

    public /* synthetic */ UpdateContentItemArtworkMessageProtobuf(Builder builder) {
        this((AbstractC17945I.b<?>) builder);
    }

    public static UpdateContentItemArtworkMessageProtobuf getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final C18007q.b getDescriptor() {
        return MRSetStateMessageProto.f49662xa8e2045c;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static UpdateContentItemArtworkMessageProtobuf parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (UpdateContentItemArtworkMessageProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static UpdateContentItemArtworkMessageProtobuf parseFrom(ByteBuffer byteBuffer) throws C17951L {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InterfaceC18012s0<UpdateContentItemArtworkMessageProtobuf> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC17975a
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

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17988g0
    public InterfaceC18012s0<UpdateContentItemArtworkMessageProtobuf> getParserForType() {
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

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
    public int getSerializedSize() {
        int i10 = this.memoizedSize;
        if (i10 != -1) {
            return i10;
        }
        int iM23572o = 0;
        for (int i11 = 0; i11 < this.contentItems_.size(); i11++) {
            iM23572o += AbstractC17995k.m23572o(1, this.contentItems_.get(i11));
        }
        if ((this.bitField0_ & 1) != 0) {
            iM23572o += AbstractC17995k.m23572o(2, getPlayerPath());
        }
        int serializedSize = getUnknownFields().getSerializedSize() + iM23572o;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final C17954M0 getUnknownFields() {
        return this.unknownFields;
    }

    @Override // com.apple.android.music.remoteclient.generated.UpdateContentItemArtworkMessageProtobufOrBuilder
    public boolean hasPlayerPath() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.google.protobuf.AbstractC17975a
    public int hashCode() {
        int i10 = this.memoizedHashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = getDescriptor().hashCode() + 779;
        if (getContentItemsCount() > 0) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 1, 53) + getContentItemsList().hashCode();
        }
        if (hasPlayerPath()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 2, 53) + getPlayerPath().hashCode();
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.AbstractC17945I
    public AbstractC17945I.f internalGetFieldAccessorTable() {
        AbstractC17945I.f fVar = MRSetStateMessageProto.f49663x24a50eda;
        fVar.m23256c(UpdateContentItemArtworkMessageProtobuf.class, Builder.class);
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
        return new UpdateContentItemArtworkMessageProtobuf();
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
    public void writeTo(AbstractC17995k abstractC17995k) throws IOException {
        for (int i10 = 0; i10 < this.contentItems_.size(); i10++) {
            abstractC17995k.mo23588J(1, this.contentItems_.get(i10));
        }
        if ((this.bitField0_ & 1) != 0) {
            abstractC17995k.mo23588J(2, getPlayerPath());
        }
        getUnknownFields().writeTo(abstractC17995k);
    }

    private UpdateContentItemArtworkMessageProtobuf(AbstractC17945I.b<?> bVar) {
        super(bVar);
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(UpdateContentItemArtworkMessageProtobuf updateContentItemArtworkMessageProtobuf) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(updateContentItemArtworkMessageProtobuf);
    }

    public static UpdateContentItemArtworkMessageProtobuf parseFrom(ByteBuffer byteBuffer, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(byteBuffer, c18021x);
    }

    public static UpdateContentItemArtworkMessageProtobuf parseDelimitedFrom(InputStream inputStream, C18021x c18021x) throws IOException {
        return (UpdateContentItemArtworkMessageProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream, c18021x);
    }

    public static UpdateContentItemArtworkMessageProtobuf parseFrom(AbstractC17989h abstractC17989h) throws C17951L {
        return PARSER.parseFrom(abstractC17989h);
    }

    @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public UpdateContentItemArtworkMessageProtobuf getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
    public Builder toBuilder() {
        int i10 = 0;
        return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
    }

    private UpdateContentItemArtworkMessageProtobuf() {
        this.memoizedIsInitialized = (byte) -1;
        this.contentItems_ = Collections.EMPTY_LIST;
    }

    public static UpdateContentItemArtworkMessageProtobuf parseFrom(AbstractC17989h abstractC17989h, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(abstractC17989h, c18021x);
    }

    @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static UpdateContentItemArtworkMessageProtobuf parseFrom(byte[] bArr) throws C17951L {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.AbstractC17945I
    public Builder newBuilderForType(AbstractC17945I.c cVar) {
        return new Builder(cVar, 0);
    }

    public static UpdateContentItemArtworkMessageProtobuf parseFrom(byte[] bArr, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(bArr, c18021x);
    }

    public static UpdateContentItemArtworkMessageProtobuf parseFrom(InputStream inputStream) throws IOException {
        return (UpdateContentItemArtworkMessageProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream);
    }

    public static UpdateContentItemArtworkMessageProtobuf parseFrom(InputStream inputStream, C18021x c18021x) throws IOException {
        return (UpdateContentItemArtworkMessageProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream, c18021x);
    }

    public static UpdateContentItemArtworkMessageProtobuf parseFrom(AbstractC17991i abstractC17991i) throws IOException {
        return (UpdateContentItemArtworkMessageProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i);
    }

    public static UpdateContentItemArtworkMessageProtobuf parseFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws IOException {
        return (UpdateContentItemArtworkMessageProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i, c18021x);
    }
}
