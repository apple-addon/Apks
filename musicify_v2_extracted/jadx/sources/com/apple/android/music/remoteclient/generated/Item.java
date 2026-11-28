package com.apple.android.music.remoteclient.generated;

import H4.b;
import com.google.protobuf.AbstractC4876a;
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
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class Item extends I implements ItemOrBuilder {
    public static final int EXCLUDEFROMSHUFFLE_FIELD_NUMBER = 3;
    public static final int IDENTIFIERSET_FIELD_NUMBER = 2;
    public static final int MEDIATYPE_FIELD_NUMBER = 1;
    private static final long serialVersionUID = 0;
    private int bitField0_;
    private boolean excludeFromShuffle_;
    private ItemIdentifierSet identifierSet_;
    private int mediaType_;
    private byte memoizedIsInitialized;
    private static final Item DEFAULT_INSTANCE = new Item();

    @Deprecated
    public static final InterfaceC4912s0<Item> PARSER = new AbstractC4880c<Item>() { // from class: com.apple.android.music.remoteclient.generated.Item.1
        @Override // com.google.protobuf.InterfaceC4912s0
        public Item parsePartialFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws L {
            Builder builderNewBuilder = Item.newBuilder();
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
    public static final class Builder extends I.b<Builder> implements ItemOrBuilder {
        private int bitField0_;
        private boolean excludeFromShuffle_;
        private C0<ItemIdentifierSet, ItemIdentifierSet.Builder, ItemIdentifierSetOrBuilder> identifierSetBuilder_;
        private ItemIdentifierSet identifierSet_;
        private int mediaType_;

        public /* synthetic */ Builder(int i10) {
            this();
        }

        private void buildPartial0(Item item) {
            int i10;
            int i11 = this.bitField0_;
            if ((i11 & 1) != 0) {
                item.mediaType_ = this.mediaType_;
                i10 = 1;
            } else {
                i10 = 0;
            }
            if ((i11 & 2) != 0) {
                C0<ItemIdentifierSet, ItemIdentifierSet.Builder, ItemIdentifierSetOrBuilder> c10 = this.identifierSetBuilder_;
                item.identifierSet_ = c10 == null ? this.identifierSet_ : (ItemIdentifierSet) c10.b();
                i10 |= 2;
            }
            if ((i11 & 4) != 0) {
                item.excludeFromShuffle_ = this.excludeFromShuffle_;
                i10 |= 4;
            }
            item.bitField0_ |= i10;
        }

        public static final C4908q.b getDescriptor() {
            return PlaybackQueueProto.internal_static_PlaybackQueue_Item_descriptor;
        }

        private C0<ItemIdentifierSet, ItemIdentifierSet.Builder, ItemIdentifierSetOrBuilder> getIdentifierSetFieldBuilder() {
            if (this.identifierSetBuilder_ == null) {
                this.identifierSetBuilder_ = new C0<>(getIdentifierSet(), getParentForChildren(), isClean());
                this.identifierSet_ = null;
            }
            return this.identifierSetBuilder_;
        }

        private void maybeForceBuilderInitialization() {
            if (I.alwaysUseFieldBuilders) {
                getIdentifierSetFieldBuilder();
            }
        }

        public Builder clearExcludeFromShuffle() {
            this.bitField0_ &= -5;
            this.excludeFromShuffle_ = false;
            onChanged();
            return this;
        }

        public Builder clearIdentifierSet() {
            this.bitField0_ &= -3;
            this.identifierSet_ = null;
            C0<ItemIdentifierSet, ItemIdentifierSet.Builder, ItemIdentifierSetOrBuilder> c10 = this.identifierSetBuilder_;
            if (c10 != null) {
                c10.f55632a = null;
                this.identifierSetBuilder_ = null;
            }
            onChanged();
            return this;
        }

        public Builder clearMediaType() {
            this.bitField0_ &= -2;
            this.mediaType_ = 0;
            onChanged();
            return this;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public C4908q.b getDescriptorForType() {
            return PlaybackQueueProto.internal_static_PlaybackQueue_Item_descriptor;
        }

        @Override // com.apple.android.music.remoteclient.generated.ItemOrBuilder
        public boolean getExcludeFromShuffle() {
            return this.excludeFromShuffle_;
        }

        @Override // com.apple.android.music.remoteclient.generated.ItemOrBuilder
        public ItemIdentifierSet getIdentifierSet() {
            C0<ItemIdentifierSet, ItemIdentifierSet.Builder, ItemIdentifierSetOrBuilder> c10 = this.identifierSetBuilder_;
            if (c10 != null) {
                return (ItemIdentifierSet) c10.e();
            }
            ItemIdentifierSet itemIdentifierSet = this.identifierSet_;
            return itemIdentifierSet == null ? ItemIdentifierSet.getDefaultInstance() : itemIdentifierSet;
        }

        public ItemIdentifierSet.Builder getIdentifierSetBuilder() {
            this.bitField0_ |= 2;
            onChanged();
            return (ItemIdentifierSet.Builder) getIdentifierSetFieldBuilder().d();
        }

        @Override // com.apple.android.music.remoteclient.generated.ItemOrBuilder
        public ItemIdentifierSetOrBuilder getIdentifierSetOrBuilder() {
            C0<ItemIdentifierSet, ItemIdentifierSet.Builder, ItemIdentifierSetOrBuilder> c10 = this.identifierSetBuilder_;
            if (c10 != null) {
                return (ItemIdentifierSetOrBuilder) c10.f();
            }
            ItemIdentifierSet itemIdentifierSet = this.identifierSet_;
            return itemIdentifierSet == null ? ItemIdentifierSet.getDefaultInstance() : itemIdentifierSet;
        }

        @Override // com.apple.android.music.remoteclient.generated.ItemOrBuilder
        public MediaType getMediaType() {
            MediaType mediaTypeForNumber = MediaType.forNumber(this.mediaType_);
            return mediaTypeForNumber == null ? MediaType.UNKNOWN : mediaTypeForNumber;
        }

        @Override // com.apple.android.music.remoteclient.generated.ItemOrBuilder
        public boolean hasExcludeFromShuffle() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ItemOrBuilder
        public boolean hasIdentifierSet() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ItemOrBuilder
        public boolean hasMediaType() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.google.protobuf.I.b
        public I.f internalGetFieldAccessorTable() {
            I.f fVar = PlaybackQueueProto.internal_static_PlaybackQueue_Item_fieldAccessorTable;
            fVar.c(Item.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder mergeIdentifierSet(ItemIdentifierSet itemIdentifierSet) {
            ItemIdentifierSet itemIdentifierSet2;
            C0<ItemIdentifierSet, ItemIdentifierSet.Builder, ItemIdentifierSetOrBuilder> c10 = this.identifierSetBuilder_;
            if (c10 != null) {
                c10.g(itemIdentifierSet);
            } else if ((this.bitField0_ & 2) == 0 || (itemIdentifierSet2 = this.identifierSet_) == null || itemIdentifierSet2 == ItemIdentifierSet.getDefaultInstance()) {
                this.identifierSet_ = itemIdentifierSet;
            } else {
                getIdentifierSetBuilder().mergeFrom(itemIdentifierSet);
            }
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder setExcludeFromShuffle(boolean z10) {
            this.excludeFromShuffle_ = z10;
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        public Builder setIdentifierSet(ItemIdentifierSet itemIdentifierSet) {
            C0<ItemIdentifierSet, ItemIdentifierSet.Builder, ItemIdentifierSetOrBuilder> c10 = this.identifierSetBuilder_;
            if (c10 == null) {
                itemIdentifierSet.getClass();
                this.identifierSet_ = itemIdentifierSet;
            } else {
                c10.i(itemIdentifierSet);
            }
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder setMediaType(MediaType mediaType) {
            mediaType.getClass();
            this.bitField0_ |= 1;
            this.mediaType_ = mediaType.getNumber();
            onChanged();
            return this;
        }

        public /* synthetic */ Builder(I.c cVar, int i10) {
            this(cVar);
        }

        private Builder() {
            this.mediaType_ = 0;
            maybeForceBuilderInitialization();
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder addRepeatedField(C4908q.g gVar, Object obj) {
            return (Builder) super.addRepeatedField(gVar, obj);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public Item build() {
            Item itemBuildPartial = buildPartial();
            if (itemBuildPartial.isInitialized()) {
                return itemBuildPartial;
            }
            throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) itemBuildPartial);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public Item buildPartial() {
            Item item = new Item(this);
            if (this.bitField0_ != 0) {
                buildPartial0(item);
            }
            onBuilt();
            return item;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder clearField(C4908q.g gVar) {
            return (Builder) super.clearField(gVar);
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public Item getDefaultInstanceForType() {
            return Item.getDefaultInstance();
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
            this.mediaType_ = 0;
            this.identifierSet_ = null;
            C0<ItemIdentifierSet, ItemIdentifierSet.Builder, ItemIdentifierSetOrBuilder> c10 = this.identifierSetBuilder_;
            if (c10 != null) {
                c10.f55632a = null;
                this.identifierSetBuilder_ = null;
            }
            this.excludeFromShuffle_ = false;
            return this;
        }

        private Builder(I.c cVar) {
            super(cVar);
            this.mediaType_ = 0;
            maybeForceBuilderInitialization();
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public Builder mo29clone() {
            return (Builder) super.mo29clone();
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public Builder mergeFrom(InterfaceC4883d0 interfaceC4883d0) {
            if (interfaceC4883d0 instanceof Item) {
                return mergeFrom((Item) interfaceC4883d0);
            }
            super.mergeFrom(interfaceC4883d0);
            return this;
        }

        public Builder setIdentifierSet(ItemIdentifierSet.Builder builder) {
            C0<ItemIdentifierSet, ItemIdentifierSet.Builder, ItemIdentifierSetOrBuilder> c10 = this.identifierSetBuilder_;
            if (c10 == null) {
                this.identifierSet_ = builder.build();
            } else {
                c10.i(builder.build());
            }
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder mergeFrom(Item item) {
            if (item == Item.getDefaultInstance()) {
                return this;
            }
            if (item.hasMediaType()) {
                setMediaType(item.getMediaType());
            }
            if (item.hasIdentifierSet()) {
                mergeIdentifierSet(item.getIdentifierSet());
            }
            if (item.hasExcludeFromShuffle()) {
                setExcludeFromShuffle(item.getExcludeFromShuffle());
            }
            mo30mergeUnknownFields(item.getUnknownFields());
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
                            if (iF == 8) {
                                int iO = abstractC4892i.o();
                                if (MediaType.forNumber(iO) == null) {
                                    mergeUnknownVarintField(1, iO);
                                } else {
                                    this.mediaType_ = iO;
                                    this.bitField0_ |= 1;
                                }
                            } else if (iF == 18) {
                                abstractC4892i.w(getIdentifierSetFieldBuilder().d(), c4919x);
                                this.bitField0_ |= 2;
                            } else if (iF != 24) {
                                if (!super.parseUnknownField(abstractC4892i, c4919x, iF)) {
                                }
                            } else {
                                this.excludeFromShuffle_ = abstractC4892i.l();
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

    /* JADX INFO: compiled from: MusicApp */
    public enum MediaType implements K.c {
        UNKNOWN(0),
        SONG(1),
        MUSIC_VIDEO(2),
        AUDIO_PODCAST(3),
        AUDIOBOOK(4),
        MOVIE(5),
        TV_EPISODE(6),
        VIDEO_PODCAST(7);

        public static final int AUDIOBOOK_VALUE = 4;
        public static final int AUDIO_PODCAST_VALUE = 3;
        public static final int MOVIE_VALUE = 5;
        public static final int MUSIC_VIDEO_VALUE = 2;
        public static final int SONG_VALUE = 1;
        public static final int TV_EPISODE_VALUE = 6;
        public static final int UNKNOWN_VALUE = 0;
        public static final int VIDEO_PODCAST_VALUE = 7;
        private final int value;
        private static final K.d<MediaType> internalValueMap = new K.d<MediaType>() { // from class: com.apple.android.music.remoteclient.generated.Item.MediaType.1
            /* JADX INFO: renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public MediaType m78findValueByNumber(int i10) {
                return MediaType.forNumber(i10);
            }
        };
        private static final MediaType[] VALUES = values();

        MediaType(int i10) {
            this.value = i10;
        }

        public static MediaType forNumber(int i10) {
            switch (i10) {
                case 0:
                    return UNKNOWN;
                case 1:
                    return SONG;
                case 2:
                    return MUSIC_VIDEO;
                case 3:
                    return AUDIO_PODCAST;
                case 4:
                    return AUDIOBOOK;
                case 5:
                    return MOVIE;
                case 6:
                    return TV_EPISODE;
                case 7:
                    return VIDEO_PODCAST;
                default:
                    return null;
            }
        }

        public static final C4908q.e getDescriptor() {
            return Item.getDescriptor().r().get(0);
        }

        public static K.d<MediaType> internalGetValueMap() {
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
        public static MediaType valueOf(int i10) {
            return forNumber(i10);
        }

        public static MediaType valueOf(C4908q.f fVar) {
            if (fVar.f56416d == getDescriptor()) {
                return VALUES[fVar.f56413a];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }
    }

    public /* synthetic */ Item(Builder builder) {
        this((I.b<?>) builder);
    }

    public static Item getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final C4908q.b getDescriptor() {
        return PlaybackQueueProto.internal_static_PlaybackQueue_Item_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static Item parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (Item) I.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static Item parseFrom(ByteBuffer byteBuffer) throws L {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InterfaceC4912s0<Item> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC4876a
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Item)) {
            return super.equals(obj);
        }
        Item item = (Item) obj;
        if (hasMediaType() != item.hasMediaType()) {
            return false;
        }
        if ((hasMediaType() && this.mediaType_ != item.mediaType_) || hasIdentifierSet() != item.hasIdentifierSet()) {
            return false;
        }
        if ((!hasIdentifierSet() || getIdentifierSet().equals(item.getIdentifierSet())) && hasExcludeFromShuffle() == item.hasExcludeFromShuffle()) {
            return (!hasExcludeFromShuffle() || getExcludeFromShuffle() == item.getExcludeFromShuffle()) && getUnknownFields().equals(item.getUnknownFields());
        }
        return false;
    }

    @Override // com.apple.android.music.remoteclient.generated.ItemOrBuilder
    public boolean getExcludeFromShuffle() {
        return this.excludeFromShuffle_;
    }

    @Override // com.apple.android.music.remoteclient.generated.ItemOrBuilder
    public ItemIdentifierSet getIdentifierSet() {
        ItemIdentifierSet itemIdentifierSet = this.identifierSet_;
        return itemIdentifierSet == null ? ItemIdentifierSet.getDefaultInstance() : itemIdentifierSet;
    }

    @Override // com.apple.android.music.remoteclient.generated.ItemOrBuilder
    public ItemIdentifierSetOrBuilder getIdentifierSetOrBuilder() {
        ItemIdentifierSet itemIdentifierSet = this.identifierSet_;
        return itemIdentifierSet == null ? ItemIdentifierSet.getDefaultInstance() : itemIdentifierSet;
    }

    @Override // com.apple.android.music.remoteclient.generated.ItemOrBuilder
    public MediaType getMediaType() {
        MediaType mediaTypeForNumber = MediaType.forNumber(this.mediaType_);
        return mediaTypeForNumber == null ? MediaType.UNKNOWN : mediaTypeForNumber;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
    public InterfaceC4912s0<Item> getParserForType() {
        return PARSER;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public int getSerializedSize() {
        int i10 = this.memoizedSize;
        if (i10 != -1) {
            return i10;
        }
        int iF = (this.bitField0_ & 1) != 0 ? AbstractC4896k.f(1, this.mediaType_) : 0;
        if ((this.bitField0_ & 2) != 0) {
            iF += AbstractC4896k.o(2, getIdentifierSet());
        }
        if ((this.bitField0_ & 4) != 0) {
            iF += AbstractC4896k.b(3);
        }
        int serializedSize = getUnknownFields().getSerializedSize() + iF;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final M0 getUnknownFields() {
        return this.unknownFields;
    }

    @Override // com.apple.android.music.remoteclient.generated.ItemOrBuilder
    public boolean hasExcludeFromShuffle() {
        return (this.bitField0_ & 4) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ItemOrBuilder
    public boolean hasIdentifierSet() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ItemOrBuilder
    public boolean hasMediaType() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.google.protobuf.AbstractC4876a
    public int hashCode() {
        int i10 = this.memoizedHashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = getDescriptor().hashCode() + 779;
        if (hasMediaType()) {
            iHashCode = b.a(iHashCode, 37, 1, 53) + this.mediaType_;
        }
        if (hasIdentifierSet()) {
            iHashCode = b.a(iHashCode, 37, 2, 53) + getIdentifierSet().hashCode();
        }
        if (hasExcludeFromShuffle()) {
            iHashCode = b.a(iHashCode, 37, 3, 53) + K.b(getExcludeFromShuffle());
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.I
    public I.f internalGetFieldAccessorTable() {
        I.f fVar = PlaybackQueueProto.internal_static_PlaybackQueue_Item_fieldAccessorTable;
        fVar.c(Item.class, Builder.class);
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
        return new Item();
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public void writeTo(AbstractC4896k abstractC4896k) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            abstractC4896k.H(1, this.mediaType_);
        }
        if ((this.bitField0_ & 2) != 0) {
            abstractC4896k.J(2, getIdentifierSet());
        }
        if ((this.bitField0_ & 4) != 0) {
            abstractC4896k.x(3, this.excludeFromShuffle_);
        }
        getUnknownFields().writeTo(abstractC4896k);
    }

    private Item(I.b<?> bVar) {
        super(bVar);
        this.mediaType_ = 0;
        this.excludeFromShuffle_ = false;
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(Item item) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(item);
    }

    public static Item parseFrom(ByteBuffer byteBuffer, C4919x c4919x) throws L {
        return PARSER.parseFrom(byteBuffer, c4919x);
    }

    public static Item parseDelimitedFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (Item) I.parseDelimitedWithIOException(PARSER, inputStream, c4919x);
    }

    public static Item parseFrom(AbstractC4890h abstractC4890h) throws L {
        return PARSER.parseFrom(abstractC4890h);
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public Item getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder toBuilder() {
        int i10 = 0;
        return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
    }

    public static Item parseFrom(AbstractC4890h abstractC4890h, C4919x c4919x) throws L {
        return PARSER.parseFrom(abstractC4890h, c4919x);
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static Item parseFrom(byte[] bArr) throws L {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.I
    public Builder newBuilderForType(I.c cVar) {
        return new Builder(cVar, 0);
    }

    private Item() {
        this.excludeFromShuffle_ = false;
        this.memoizedIsInitialized = (byte) -1;
        this.mediaType_ = 0;
    }

    public static Item parseFrom(byte[] bArr, C4919x c4919x) throws L {
        return PARSER.parseFrom(bArr, c4919x);
    }

    public static Item parseFrom(InputStream inputStream) throws IOException {
        return (Item) I.parseWithIOException(PARSER, inputStream);
    }

    public static Item parseFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (Item) I.parseWithIOException(PARSER, inputStream, c4919x);
    }

    public static Item parseFrom(AbstractC4892i abstractC4892i) throws IOException {
        return (Item) I.parseWithIOException(PARSER, abstractC4892i);
    }

    public static Item parseFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
        return (Item) I.parseWithIOException(PARSER, abstractC4892i, c4919x);
    }
}
