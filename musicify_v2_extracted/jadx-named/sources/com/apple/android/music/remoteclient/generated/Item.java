package com.apple.android.music.remoteclient.generated;

import com.google.protobuf.AbstractC17945I;
import com.google.protobuf.AbstractC17975a;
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
import com.google.protobuf.InterfaceC17982d0;
import com.google.protobuf.InterfaceC18012s0;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import p155H4.C1894b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class Item extends AbstractC17945I implements ItemOrBuilder {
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
    public static final InterfaceC18012s0<Item> PARSER = new AbstractC17979c<Item>() { // from class: com.apple.android.music.remoteclient.generated.Item.1
        @Override // com.google.protobuf.InterfaceC18012s0
        public Item parsePartialFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws C17951L {
            Builder builderNewBuilder = Item.newBuilder();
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
    public static final class Builder extends AbstractC17945I.b<Builder> implements ItemOrBuilder {
        private int bitField0_;
        private boolean excludeFromShuffle_;
        private C17934C0<ItemIdentifierSet, ItemIdentifierSet.Builder, ItemIdentifierSetOrBuilder> identifierSetBuilder_;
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
                C17934C0<ItemIdentifierSet, ItemIdentifierSet.Builder, ItemIdentifierSetOrBuilder> c17934c0 = this.identifierSetBuilder_;
                item.identifierSet_ = c17934c0 == null ? this.identifierSet_ : (ItemIdentifierSet) c17934c0.m23146b();
                i10 |= 2;
            }
            if ((i11 & 4) != 0) {
                item.excludeFromShuffle_ = this.excludeFromShuffle_;
                i10 |= 4;
            }
            item.bitField0_ |= i10;
        }

        public static final C18007q.b getDescriptor() {
            return PlaybackQueueProto.internal_static_PlaybackQueue_Item_descriptor;
        }

        private C17934C0<ItemIdentifierSet, ItemIdentifierSet.Builder, ItemIdentifierSetOrBuilder> getIdentifierSetFieldBuilder() {
            if (this.identifierSetBuilder_ == null) {
                this.identifierSetBuilder_ = new C17934C0<>(getIdentifierSet(), getParentForChildren(), isClean());
                this.identifierSet_ = null;
            }
            return this.identifierSetBuilder_;
        }

        private void maybeForceBuilderInitialization() {
            if (AbstractC17945I.alwaysUseFieldBuilders) {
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
            C17934C0<ItemIdentifierSet, ItemIdentifierSet.Builder, ItemIdentifierSetOrBuilder> c17934c0 = this.identifierSetBuilder_;
            if (c17934c0 != null) {
                c17934c0.f57109a = null;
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

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public C18007q.b getDescriptorForType() {
            return PlaybackQueueProto.internal_static_PlaybackQueue_Item_descriptor;
        }

        @Override // com.apple.android.music.remoteclient.generated.ItemOrBuilder
        public boolean getExcludeFromShuffle() {
            return this.excludeFromShuffle_;
        }

        @Override // com.apple.android.music.remoteclient.generated.ItemOrBuilder
        public ItemIdentifierSet getIdentifierSet() {
            C17934C0<ItemIdentifierSet, ItemIdentifierSet.Builder, ItemIdentifierSetOrBuilder> c17934c0 = this.identifierSetBuilder_;
            if (c17934c0 != null) {
                return (ItemIdentifierSet) c17934c0.m23149e();
            }
            ItemIdentifierSet itemIdentifierSet = this.identifierSet_;
            return itemIdentifierSet == null ? ItemIdentifierSet.getDefaultInstance() : itemIdentifierSet;
        }

        public ItemIdentifierSet.Builder getIdentifierSetBuilder() {
            this.bitField0_ |= 2;
            onChanged();
            return (ItemIdentifierSet.Builder) getIdentifierSetFieldBuilder().m23148d();
        }

        @Override // com.apple.android.music.remoteclient.generated.ItemOrBuilder
        public ItemIdentifierSetOrBuilder getIdentifierSetOrBuilder() {
            C17934C0<ItemIdentifierSet, ItemIdentifierSet.Builder, ItemIdentifierSetOrBuilder> c17934c0 = this.identifierSetBuilder_;
            if (c17934c0 != null) {
                return (ItemIdentifierSetOrBuilder) c17934c0.m23150f();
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

        @Override // com.google.protobuf.AbstractC17945I.b
        public AbstractC17945I.f internalGetFieldAccessorTable() {
            AbstractC17945I.f fVar = PlaybackQueueProto.internal_static_PlaybackQueue_Item_fieldAccessorTable;
            fVar.m23256c(Item.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder mergeIdentifierSet(ItemIdentifierSet itemIdentifierSet) {
            ItemIdentifierSet itemIdentifierSet2;
            C17934C0<ItemIdentifierSet, ItemIdentifierSet.Builder, ItemIdentifierSetOrBuilder> c17934c0 = this.identifierSetBuilder_;
            if (c17934c0 != null) {
                c17934c0.m23151g(itemIdentifierSet);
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
            C17934C0<ItemIdentifierSet, ItemIdentifierSet.Builder, ItemIdentifierSetOrBuilder> c17934c0 = this.identifierSetBuilder_;
            if (c17934c0 == null) {
                itemIdentifierSet.getClass();
                this.identifierSet_ = itemIdentifierSet;
            } else {
                c17934c0.m23153i(itemIdentifierSet);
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

        public /* synthetic */ Builder(AbstractC17945I.c cVar, int i10) {
            this(cVar);
        }

        private Builder() {
            this.mediaType_ = 0;
            maybeForceBuilderInitialization();
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
        public Builder addRepeatedField(C18007q.g gVar, Object obj) {
            return (Builder) super.addRepeatedField(gVar, obj);
        }

        @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
        public Item build() {
            Item itemBuildPartial = buildPartial();
            if (itemBuildPartial.isInitialized()) {
                return itemBuildPartial;
            }
            throw AbstractC17975a.a.newUninitializedMessageException((InterfaceC17982d0) itemBuildPartial);
        }

        @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
        public Item buildPartial() {
            Item item = new Item(this);
            if (this.bitField0_ != 0) {
                buildPartial0(item);
            }
            onBuilt();
            return item;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
        public Builder clearField(C18007q.g gVar) {
            return (Builder) super.clearField(gVar);
        }

        @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public Item getDefaultInstanceForType() {
            return Item.getDefaultInstance();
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
            this.mediaType_ = 0;
            this.identifierSet_ = null;
            C17934C0<ItemIdentifierSet, ItemIdentifierSet.Builder, ItemIdentifierSetOrBuilder> c17934c0 = this.identifierSetBuilder_;
            if (c17934c0 != null) {
                c17934c0.f57109a = null;
                this.identifierSetBuilder_ = null;
            }
            this.excludeFromShuffle_ = false;
            return this;
        }

        private Builder(AbstractC17945I.c cVar) {
            super(cVar);
            this.mediaType_ = 0;
            maybeForceBuilderInitialization();
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a, com.google.protobuf.AbstractC17977b.a
        /* JADX INFO: renamed from: clone */
        public Builder mo32334clone() {
            return (Builder) super.mo32334clone();
        }

        @Override // com.google.protobuf.AbstractC17975a.a, com.google.protobuf.InterfaceC17982d0.a
        public Builder mergeFrom(InterfaceC17982d0 interfaceC17982d0) {
            if (interfaceC17982d0 instanceof Item) {
                return mergeFrom((Item) interfaceC17982d0);
            }
            super.mergeFrom(interfaceC17982d0);
            return this;
        }

        public Builder setIdentifierSet(ItemIdentifierSet.Builder builder) {
            C17934C0<ItemIdentifierSet, ItemIdentifierSet.Builder, ItemIdentifierSetOrBuilder> c17934c0 = this.identifierSetBuilder_;
            if (c17934c0 == null) {
                this.identifierSet_ = builder.build();
            } else {
                c17934c0.m23153i(builder.build());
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
            mo32335mergeUnknownFields(item.getUnknownFields());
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
                            if (iMo23461F == 8) {
                                int iMo23475o = abstractC17991i.mo23475o();
                                if (MediaType.forNumber(iMo23475o) == null) {
                                    mergeUnknownVarintField(1, iMo23475o);
                                } else {
                                    this.mediaType_ = iMo23475o;
                                    this.bitField0_ |= 1;
                                }
                            } else if (iMo23461F == 18) {
                                abstractC17991i.mo23483w(getIdentifierSetFieldBuilder().m23148d(), c18021x);
                                this.bitField0_ |= 2;
                            } else if (iMo23461F != 24) {
                                if (!super.parseUnknownField(abstractC17991i, c18021x, iMo23461F)) {
                                }
                            } else {
                                this.excludeFromShuffle_ = abstractC17991i.mo23472l();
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

    /* JADX INFO: compiled from: MusicApp */
    public enum MediaType implements C17949K.c {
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
        private static final C17949K.d<MediaType> internalValueMap = new C17949K.d<MediaType>() { // from class: com.apple.android.music.remoteclient.generated.Item.MediaType.1
            /* JADX INFO: renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public MediaType m32383findValueByNumber(int i10) {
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

        public static final C18007q.e getDescriptor() {
            return Item.getDescriptor().m23947r().get(0);
        }

        public static C17949K.d<MediaType> internalGetValueMap() {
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
        public static MediaType valueOf(int i10) {
            return forNumber(i10);
        }

        public static MediaType valueOf(C18007q.f fVar) {
            if (fVar.f57912d == getDescriptor()) {
                return VALUES[fVar.f57909a];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }
    }

    public /* synthetic */ Item(Builder builder) {
        this((AbstractC17945I.b<?>) builder);
    }

    public static Item getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final C18007q.b getDescriptor() {
        return PlaybackQueueProto.internal_static_PlaybackQueue_Item_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static Item parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (Item) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static Item parseFrom(ByteBuffer byteBuffer) throws C17951L {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InterfaceC18012s0<Item> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC17975a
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

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17988g0
    public InterfaceC18012s0<Item> getParserForType() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
    public int getSerializedSize() {
        int i10 = this.memoizedSize;
        if (i10 != -1) {
            return i10;
        }
        int iM23563f = (this.bitField0_ & 1) != 0 ? AbstractC17995k.m23563f(1, this.mediaType_) : 0;
        if ((this.bitField0_ & 2) != 0) {
            iM23563f += AbstractC17995k.m23572o(2, getIdentifierSet());
        }
        if ((this.bitField0_ & 4) != 0) {
            iM23563f += AbstractC17995k.m23559b(3);
        }
        int serializedSize = getUnknownFields().getSerializedSize() + iM23563f;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final C17954M0 getUnknownFields() {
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

    @Override // com.google.protobuf.AbstractC17975a
    public int hashCode() {
        int i10 = this.memoizedHashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = getDescriptor().hashCode() + 779;
        if (hasMediaType()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 1, 53) + this.mediaType_;
        }
        if (hasIdentifierSet()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 2, 53) + getIdentifierSet().hashCode();
        }
        if (hasExcludeFromShuffle()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 3, 53) + C17949K.m23277b(getExcludeFromShuffle());
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.AbstractC17945I
    public AbstractC17945I.f internalGetFieldAccessorTable() {
        AbstractC17945I.f fVar = PlaybackQueueProto.internal_static_PlaybackQueue_Item_fieldAccessorTable;
        fVar.m23256c(Item.class, Builder.class);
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
        return new Item();
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
    public void writeTo(AbstractC17995k abstractC17995k) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            abstractC17995k.mo23586H(1, this.mediaType_);
        }
        if ((this.bitField0_ & 2) != 0) {
            abstractC17995k.mo23588J(2, getIdentifierSet());
        }
        if ((this.bitField0_ & 4) != 0) {
            abstractC17995k.mo23602x(3, this.excludeFromShuffle_);
        }
        getUnknownFields().writeTo(abstractC17995k);
    }

    private Item(AbstractC17945I.b<?> bVar) {
        super(bVar);
        this.mediaType_ = 0;
        this.excludeFromShuffle_ = false;
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(Item item) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(item);
    }

    public static Item parseFrom(ByteBuffer byteBuffer, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(byteBuffer, c18021x);
    }

    public static Item parseDelimitedFrom(InputStream inputStream, C18021x c18021x) throws IOException {
        return (Item) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream, c18021x);
    }

    public static Item parseFrom(AbstractC17989h abstractC17989h) throws C17951L {
        return PARSER.parseFrom(abstractC17989h);
    }

    @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public Item getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
    public Builder toBuilder() {
        int i10 = 0;
        return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
    }

    public static Item parseFrom(AbstractC17989h abstractC17989h, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(abstractC17989h, c18021x);
    }

    @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static Item parseFrom(byte[] bArr) throws C17951L {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.AbstractC17945I
    public Builder newBuilderForType(AbstractC17945I.c cVar) {
        return new Builder(cVar, 0);
    }

    private Item() {
        this.excludeFromShuffle_ = false;
        this.memoizedIsInitialized = (byte) -1;
        this.mediaType_ = 0;
    }

    public static Item parseFrom(byte[] bArr, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(bArr, c18021x);
    }

    public static Item parseFrom(InputStream inputStream) throws IOException {
        return (Item) AbstractC17945I.parseWithIOException(PARSER, inputStream);
    }

    public static Item parseFrom(InputStream inputStream, C18021x c18021x) throws IOException {
        return (Item) AbstractC17945I.parseWithIOException(PARSER, inputStream, c18021x);
    }

    public static Item parseFrom(AbstractC17991i abstractC17991i) throws IOException {
        return (Item) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i);
    }

    public static Item parseFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws IOException {
        return (Item) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i, c18021x);
    }
}
