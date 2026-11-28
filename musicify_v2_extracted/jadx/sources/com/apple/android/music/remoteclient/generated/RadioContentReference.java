package com.apple.android.music.remoteclient.generated;

import H4.b;
import com.apple.android.music.playback.BR;
import com.google.android.exoplayer2.C;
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
import com.google.protobuf.InterfaceC4889g0;
import com.google.protobuf.InterfaceC4895j0;
import com.google.protobuf.InterfaceC4912s0;
import com.google.protobuf.K;
import com.google.protobuf.K0;
import com.google.protobuf.L;
import com.google.protobuf.M0;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class RadioContentReference extends I implements RadioContentReferenceOrBuilder {
    public static final int LIBRARYALBUMCONTENTREFERENCE_FIELD_NUMBER = 1;
    public static final int LIBRARYARTISTCONTENTREFERENCE_FIELD_NUMBER = 2;
    public static final int LIBRARYITEMCONTENTREFERENCE_FIELD_NUMBER = 3;
    public static final int STORECONTENTREFERENCE_FIELD_NUMBER = 4;
    private static final long serialVersionUID = 0;
    private int bitField0_;
    private LibraryAlbumContentReference libraryAlbumContentReference_;
    private LibraryArtistContentReference libraryArtistContentReference_;
    private LibraryItemContentReference libraryItemContentReference_;
    private byte memoizedIsInitialized;
    private StoreContentReference storeContentReference_;
    private static final RadioContentReference DEFAULT_INSTANCE = new RadioContentReference();

    @Deprecated
    public static final InterfaceC4912s0<RadioContentReference> PARSER = new AbstractC4880c<RadioContentReference>() { // from class: com.apple.android.music.remoteclient.generated.RadioContentReference.1
        @Override // com.google.protobuf.InterfaceC4912s0
        public RadioContentReference parsePartialFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws L {
            Builder builderNewBuilder = RadioContentReference.newBuilder();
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
    public static final class Builder extends I.b<Builder> implements RadioContentReferenceOrBuilder {
        private int bitField0_;
        private C0<LibraryAlbumContentReference, LibraryAlbumContentReference.Builder, LibraryAlbumContentReferenceOrBuilder> libraryAlbumContentReferenceBuilder_;
        private LibraryAlbumContentReference libraryAlbumContentReference_;
        private C0<LibraryArtistContentReference, LibraryArtistContentReference.Builder, LibraryArtistContentReferenceOrBuilder> libraryArtistContentReferenceBuilder_;
        private LibraryArtistContentReference libraryArtistContentReference_;
        private C0<LibraryItemContentReference, LibraryItemContentReference.Builder, LibraryItemContentReferenceOrBuilder> libraryItemContentReferenceBuilder_;
        private LibraryItemContentReference libraryItemContentReference_;
        private C0<StoreContentReference, StoreContentReference.Builder, StoreContentReferenceOrBuilder> storeContentReferenceBuilder_;
        private StoreContentReference storeContentReference_;

        public /* synthetic */ Builder(int i10) {
            this();
        }

        private void buildPartial0(RadioContentReference radioContentReference) {
            int i10;
            int i11 = this.bitField0_;
            if ((i11 & 1) != 0) {
                C0<LibraryAlbumContentReference, LibraryAlbumContentReference.Builder, LibraryAlbumContentReferenceOrBuilder> c10 = this.libraryAlbumContentReferenceBuilder_;
                radioContentReference.libraryAlbumContentReference_ = c10 == null ? this.libraryAlbumContentReference_ : (LibraryAlbumContentReference) c10.b();
                i10 = 1;
            } else {
                i10 = 0;
            }
            if ((i11 & 2) != 0) {
                C0<LibraryArtistContentReference, LibraryArtistContentReference.Builder, LibraryArtistContentReferenceOrBuilder> c11 = this.libraryArtistContentReferenceBuilder_;
                radioContentReference.libraryArtistContentReference_ = c11 == null ? this.libraryArtistContentReference_ : (LibraryArtistContentReference) c11.b();
                i10 |= 2;
            }
            if ((i11 & 4) != 0) {
                C0<LibraryItemContentReference, LibraryItemContentReference.Builder, LibraryItemContentReferenceOrBuilder> c12 = this.libraryItemContentReferenceBuilder_;
                radioContentReference.libraryItemContentReference_ = c12 == null ? this.libraryItemContentReference_ : (LibraryItemContentReference) c12.b();
                i10 |= 4;
            }
            if ((i11 & 8) != 0) {
                C0<StoreContentReference, StoreContentReference.Builder, StoreContentReferenceOrBuilder> c13 = this.storeContentReferenceBuilder_;
                radioContentReference.storeContentReference_ = c13 == null ? this.storeContentReference_ : (StoreContentReference) c13.b();
                i10 |= 8;
            }
            radioContentReference.bitField0_ |= i10;
        }

        public static final C4908q.b getDescriptor() {
            return PlaybackQueueProto.internal_static_PlaybackQueue_RadioContentReference_descriptor;
        }

        private C0<LibraryAlbumContentReference, LibraryAlbumContentReference.Builder, LibraryAlbumContentReferenceOrBuilder> getLibraryAlbumContentReferenceFieldBuilder() {
            if (this.libraryAlbumContentReferenceBuilder_ == null) {
                this.libraryAlbumContentReferenceBuilder_ = new C0<>(getLibraryAlbumContentReference(), getParentForChildren(), isClean());
                this.libraryAlbumContentReference_ = null;
            }
            return this.libraryAlbumContentReferenceBuilder_;
        }

        private C0<LibraryArtistContentReference, LibraryArtistContentReference.Builder, LibraryArtistContentReferenceOrBuilder> getLibraryArtistContentReferenceFieldBuilder() {
            if (this.libraryArtistContentReferenceBuilder_ == null) {
                this.libraryArtistContentReferenceBuilder_ = new C0<>(getLibraryArtistContentReference(), getParentForChildren(), isClean());
                this.libraryArtistContentReference_ = null;
            }
            return this.libraryArtistContentReferenceBuilder_;
        }

        private C0<LibraryItemContentReference, LibraryItemContentReference.Builder, LibraryItemContentReferenceOrBuilder> getLibraryItemContentReferenceFieldBuilder() {
            if (this.libraryItemContentReferenceBuilder_ == null) {
                this.libraryItemContentReferenceBuilder_ = new C0<>(getLibraryItemContentReference(), getParentForChildren(), isClean());
                this.libraryItemContentReference_ = null;
            }
            return this.libraryItemContentReferenceBuilder_;
        }

        private C0<StoreContentReference, StoreContentReference.Builder, StoreContentReferenceOrBuilder> getStoreContentReferenceFieldBuilder() {
            if (this.storeContentReferenceBuilder_ == null) {
                this.storeContentReferenceBuilder_ = new C0<>(getStoreContentReference(), getParentForChildren(), isClean());
                this.storeContentReference_ = null;
            }
            return this.storeContentReferenceBuilder_;
        }

        private void maybeForceBuilderInitialization() {
            if (I.alwaysUseFieldBuilders) {
                getLibraryAlbumContentReferenceFieldBuilder();
                getLibraryArtistContentReferenceFieldBuilder();
                getLibraryItemContentReferenceFieldBuilder();
                getStoreContentReferenceFieldBuilder();
            }
        }

        public Builder clearLibraryAlbumContentReference() {
            this.bitField0_ &= -2;
            this.libraryAlbumContentReference_ = null;
            C0<LibraryAlbumContentReference, LibraryAlbumContentReference.Builder, LibraryAlbumContentReferenceOrBuilder> c10 = this.libraryAlbumContentReferenceBuilder_;
            if (c10 != null) {
                c10.f55632a = null;
                this.libraryAlbumContentReferenceBuilder_ = null;
            }
            onChanged();
            return this;
        }

        public Builder clearLibraryArtistContentReference() {
            this.bitField0_ &= -3;
            this.libraryArtistContentReference_ = null;
            C0<LibraryArtistContentReference, LibraryArtistContentReference.Builder, LibraryArtistContentReferenceOrBuilder> c10 = this.libraryArtistContentReferenceBuilder_;
            if (c10 != null) {
                c10.f55632a = null;
                this.libraryArtistContentReferenceBuilder_ = null;
            }
            onChanged();
            return this;
        }

        public Builder clearLibraryItemContentReference() {
            this.bitField0_ &= -5;
            this.libraryItemContentReference_ = null;
            C0<LibraryItemContentReference, LibraryItemContentReference.Builder, LibraryItemContentReferenceOrBuilder> c10 = this.libraryItemContentReferenceBuilder_;
            if (c10 != null) {
                c10.f55632a = null;
                this.libraryItemContentReferenceBuilder_ = null;
            }
            onChanged();
            return this;
        }

        public Builder clearStoreContentReference() {
            this.bitField0_ &= -9;
            this.storeContentReference_ = null;
            C0<StoreContentReference, StoreContentReference.Builder, StoreContentReferenceOrBuilder> c10 = this.storeContentReferenceBuilder_;
            if (c10 != null) {
                c10.f55632a = null;
                this.storeContentReferenceBuilder_ = null;
            }
            onChanged();
            return this;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public C4908q.b getDescriptorForType() {
            return PlaybackQueueProto.internal_static_PlaybackQueue_RadioContentReference_descriptor;
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReferenceOrBuilder
        public LibraryAlbumContentReference getLibraryAlbumContentReference() {
            C0<LibraryAlbumContentReference, LibraryAlbumContentReference.Builder, LibraryAlbumContentReferenceOrBuilder> c10 = this.libraryAlbumContentReferenceBuilder_;
            if (c10 != null) {
                return (LibraryAlbumContentReference) c10.e();
            }
            LibraryAlbumContentReference libraryAlbumContentReference = this.libraryAlbumContentReference_;
            return libraryAlbumContentReference == null ? LibraryAlbumContentReference.getDefaultInstance() : libraryAlbumContentReference;
        }

        public LibraryAlbumContentReference.Builder getLibraryAlbumContentReferenceBuilder() {
            this.bitField0_ |= 1;
            onChanged();
            return (LibraryAlbumContentReference.Builder) getLibraryAlbumContentReferenceFieldBuilder().d();
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReferenceOrBuilder
        public LibraryAlbumContentReferenceOrBuilder getLibraryAlbumContentReferenceOrBuilder() {
            C0<LibraryAlbumContentReference, LibraryAlbumContentReference.Builder, LibraryAlbumContentReferenceOrBuilder> c10 = this.libraryAlbumContentReferenceBuilder_;
            if (c10 != null) {
                return (LibraryAlbumContentReferenceOrBuilder) c10.f();
            }
            LibraryAlbumContentReference libraryAlbumContentReference = this.libraryAlbumContentReference_;
            return libraryAlbumContentReference == null ? LibraryAlbumContentReference.getDefaultInstance() : libraryAlbumContentReference;
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReferenceOrBuilder
        public LibraryArtistContentReference getLibraryArtistContentReference() {
            C0<LibraryArtistContentReference, LibraryArtistContentReference.Builder, LibraryArtistContentReferenceOrBuilder> c10 = this.libraryArtistContentReferenceBuilder_;
            if (c10 != null) {
                return (LibraryArtistContentReference) c10.e();
            }
            LibraryArtistContentReference libraryArtistContentReference = this.libraryArtistContentReference_;
            return libraryArtistContentReference == null ? LibraryArtistContentReference.getDefaultInstance() : libraryArtistContentReference;
        }

        public LibraryArtistContentReference.Builder getLibraryArtistContentReferenceBuilder() {
            this.bitField0_ |= 2;
            onChanged();
            return (LibraryArtistContentReference.Builder) getLibraryArtistContentReferenceFieldBuilder().d();
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReferenceOrBuilder
        public LibraryArtistContentReferenceOrBuilder getLibraryArtistContentReferenceOrBuilder() {
            C0<LibraryArtistContentReference, LibraryArtistContentReference.Builder, LibraryArtistContentReferenceOrBuilder> c10 = this.libraryArtistContentReferenceBuilder_;
            if (c10 != null) {
                return (LibraryArtistContentReferenceOrBuilder) c10.f();
            }
            LibraryArtistContentReference libraryArtistContentReference = this.libraryArtistContentReference_;
            return libraryArtistContentReference == null ? LibraryArtistContentReference.getDefaultInstance() : libraryArtistContentReference;
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReferenceOrBuilder
        public LibraryItemContentReference getLibraryItemContentReference() {
            C0<LibraryItemContentReference, LibraryItemContentReference.Builder, LibraryItemContentReferenceOrBuilder> c10 = this.libraryItemContentReferenceBuilder_;
            if (c10 != null) {
                return (LibraryItemContentReference) c10.e();
            }
            LibraryItemContentReference libraryItemContentReference = this.libraryItemContentReference_;
            return libraryItemContentReference == null ? LibraryItemContentReference.getDefaultInstance() : libraryItemContentReference;
        }

        public LibraryItemContentReference.Builder getLibraryItemContentReferenceBuilder() {
            this.bitField0_ |= 4;
            onChanged();
            return (LibraryItemContentReference.Builder) getLibraryItemContentReferenceFieldBuilder().d();
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReferenceOrBuilder
        public LibraryItemContentReferenceOrBuilder getLibraryItemContentReferenceOrBuilder() {
            C0<LibraryItemContentReference, LibraryItemContentReference.Builder, LibraryItemContentReferenceOrBuilder> c10 = this.libraryItemContentReferenceBuilder_;
            if (c10 != null) {
                return (LibraryItemContentReferenceOrBuilder) c10.f();
            }
            LibraryItemContentReference libraryItemContentReference = this.libraryItemContentReference_;
            return libraryItemContentReference == null ? LibraryItemContentReference.getDefaultInstance() : libraryItemContentReference;
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReferenceOrBuilder
        public StoreContentReference getStoreContentReference() {
            C0<StoreContentReference, StoreContentReference.Builder, StoreContentReferenceOrBuilder> c10 = this.storeContentReferenceBuilder_;
            if (c10 != null) {
                return (StoreContentReference) c10.e();
            }
            StoreContentReference storeContentReference = this.storeContentReference_;
            return storeContentReference == null ? StoreContentReference.getDefaultInstance() : storeContentReference;
        }

        public StoreContentReference.Builder getStoreContentReferenceBuilder() {
            this.bitField0_ |= 8;
            onChanged();
            return (StoreContentReference.Builder) getStoreContentReferenceFieldBuilder().d();
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReferenceOrBuilder
        public StoreContentReferenceOrBuilder getStoreContentReferenceOrBuilder() {
            C0<StoreContentReference, StoreContentReference.Builder, StoreContentReferenceOrBuilder> c10 = this.storeContentReferenceBuilder_;
            if (c10 != null) {
                return (StoreContentReferenceOrBuilder) c10.f();
            }
            StoreContentReference storeContentReference = this.storeContentReference_;
            return storeContentReference == null ? StoreContentReference.getDefaultInstance() : storeContentReference;
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReferenceOrBuilder
        public boolean hasLibraryAlbumContentReference() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReferenceOrBuilder
        public boolean hasLibraryArtistContentReference() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReferenceOrBuilder
        public boolean hasLibraryItemContentReference() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReferenceOrBuilder
        public boolean hasStoreContentReference() {
            return (this.bitField0_ & 8) != 0;
        }

        @Override // com.google.protobuf.I.b
        public I.f internalGetFieldAccessorTable() {
            I.f fVar = PlaybackQueueProto.internal_static_PlaybackQueue_RadioContentReference_fieldAccessorTable;
            fVar.c(RadioContentReference.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder mergeLibraryAlbumContentReference(LibraryAlbumContentReference libraryAlbumContentReference) {
            LibraryAlbumContentReference libraryAlbumContentReference2;
            C0<LibraryAlbumContentReference, LibraryAlbumContentReference.Builder, LibraryAlbumContentReferenceOrBuilder> c10 = this.libraryAlbumContentReferenceBuilder_;
            if (c10 != null) {
                c10.g(libraryAlbumContentReference);
            } else if ((this.bitField0_ & 1) == 0 || (libraryAlbumContentReference2 = this.libraryAlbumContentReference_) == null || libraryAlbumContentReference2 == LibraryAlbumContentReference.getDefaultInstance()) {
                this.libraryAlbumContentReference_ = libraryAlbumContentReference;
            } else {
                getLibraryAlbumContentReferenceBuilder().mergeFrom(libraryAlbumContentReference);
            }
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        public Builder mergeLibraryArtistContentReference(LibraryArtistContentReference libraryArtistContentReference) {
            LibraryArtistContentReference libraryArtistContentReference2;
            C0<LibraryArtistContentReference, LibraryArtistContentReference.Builder, LibraryArtistContentReferenceOrBuilder> c10 = this.libraryArtistContentReferenceBuilder_;
            if (c10 != null) {
                c10.g(libraryArtistContentReference);
            } else if ((this.bitField0_ & 2) == 0 || (libraryArtistContentReference2 = this.libraryArtistContentReference_) == null || libraryArtistContentReference2 == LibraryArtistContentReference.getDefaultInstance()) {
                this.libraryArtistContentReference_ = libraryArtistContentReference;
            } else {
                getLibraryArtistContentReferenceBuilder().mergeFrom(libraryArtistContentReference);
            }
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder mergeLibraryItemContentReference(LibraryItemContentReference libraryItemContentReference) {
            LibraryItemContentReference libraryItemContentReference2;
            C0<LibraryItemContentReference, LibraryItemContentReference.Builder, LibraryItemContentReferenceOrBuilder> c10 = this.libraryItemContentReferenceBuilder_;
            if (c10 != null) {
                c10.g(libraryItemContentReference);
            } else if ((this.bitField0_ & 4) == 0 || (libraryItemContentReference2 = this.libraryItemContentReference_) == null || libraryItemContentReference2 == LibraryItemContentReference.getDefaultInstance()) {
                this.libraryItemContentReference_ = libraryItemContentReference;
            } else {
                getLibraryItemContentReferenceBuilder().mergeFrom(libraryItemContentReference);
            }
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        public Builder mergeStoreContentReference(StoreContentReference storeContentReference) {
            StoreContentReference storeContentReference2;
            C0<StoreContentReference, StoreContentReference.Builder, StoreContentReferenceOrBuilder> c10 = this.storeContentReferenceBuilder_;
            if (c10 != null) {
                c10.g(storeContentReference);
            } else if ((this.bitField0_ & 8) == 0 || (storeContentReference2 = this.storeContentReference_) == null || storeContentReference2 == StoreContentReference.getDefaultInstance()) {
                this.storeContentReference_ = storeContentReference;
            } else {
                getStoreContentReferenceBuilder().mergeFrom(storeContentReference);
            }
            this.bitField0_ |= 8;
            onChanged();
            return this;
        }

        public Builder setLibraryAlbumContentReference(LibraryAlbumContentReference libraryAlbumContentReference) {
            C0<LibraryAlbumContentReference, LibraryAlbumContentReference.Builder, LibraryAlbumContentReferenceOrBuilder> c10 = this.libraryAlbumContentReferenceBuilder_;
            if (c10 == null) {
                libraryAlbumContentReference.getClass();
                this.libraryAlbumContentReference_ = libraryAlbumContentReference;
            } else {
                c10.i(libraryAlbumContentReference);
            }
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        public Builder setLibraryArtistContentReference(LibraryArtistContentReference libraryArtistContentReference) {
            C0<LibraryArtistContentReference, LibraryArtistContentReference.Builder, LibraryArtistContentReferenceOrBuilder> c10 = this.libraryArtistContentReferenceBuilder_;
            if (c10 == null) {
                libraryArtistContentReference.getClass();
                this.libraryArtistContentReference_ = libraryArtistContentReference;
            } else {
                c10.i(libraryArtistContentReference);
            }
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder setLibraryItemContentReference(LibraryItemContentReference libraryItemContentReference) {
            C0<LibraryItemContentReference, LibraryItemContentReference.Builder, LibraryItemContentReferenceOrBuilder> c10 = this.libraryItemContentReferenceBuilder_;
            if (c10 == null) {
                libraryItemContentReference.getClass();
                this.libraryItemContentReference_ = libraryItemContentReference;
            } else {
                c10.i(libraryItemContentReference);
            }
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        public Builder setStoreContentReference(StoreContentReference storeContentReference) {
            C0<StoreContentReference, StoreContentReference.Builder, StoreContentReferenceOrBuilder> c10 = this.storeContentReferenceBuilder_;
            if (c10 == null) {
                storeContentReference.getClass();
                this.storeContentReference_ = storeContentReference;
            } else {
                c10.i(storeContentReference);
            }
            this.bitField0_ |= 8;
            onChanged();
            return this;
        }

        public /* synthetic */ Builder(I.c cVar, int i10) {
            this(cVar);
        }

        private Builder() {
            maybeForceBuilderInitialization();
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder addRepeatedField(C4908q.g gVar, Object obj) {
            return (Builder) super.addRepeatedField(gVar, obj);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public RadioContentReference build() {
            RadioContentReference radioContentReferenceBuildPartial = buildPartial();
            if (radioContentReferenceBuildPartial.isInitialized()) {
                return radioContentReferenceBuildPartial;
            }
            throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) radioContentReferenceBuildPartial);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public RadioContentReference buildPartial() {
            RadioContentReference radioContentReference = new RadioContentReference(this);
            if (this.bitField0_ != 0) {
                buildPartial0(radioContentReference);
            }
            onBuilt();
            return radioContentReference;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder clearField(C4908q.g gVar) {
            return (Builder) super.clearField(gVar);
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public RadioContentReference getDefaultInstanceForType() {
            return RadioContentReference.getDefaultInstance();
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

        private Builder(I.c cVar) {
            super(cVar);
            maybeForceBuilderInitialization();
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clear */
        public Builder mo27clear() {
            super.mo27clear();
            this.bitField0_ = 0;
            this.libraryAlbumContentReference_ = null;
            C0<LibraryAlbumContentReference, LibraryAlbumContentReference.Builder, LibraryAlbumContentReferenceOrBuilder> c10 = this.libraryAlbumContentReferenceBuilder_;
            if (c10 != null) {
                c10.f55632a = null;
                this.libraryAlbumContentReferenceBuilder_ = null;
            }
            this.libraryArtistContentReference_ = null;
            C0<LibraryArtistContentReference, LibraryArtistContentReference.Builder, LibraryArtistContentReferenceOrBuilder> c11 = this.libraryArtistContentReferenceBuilder_;
            if (c11 != null) {
                c11.f55632a = null;
                this.libraryArtistContentReferenceBuilder_ = null;
            }
            this.libraryItemContentReference_ = null;
            C0<LibraryItemContentReference, LibraryItemContentReference.Builder, LibraryItemContentReferenceOrBuilder> c12 = this.libraryItemContentReferenceBuilder_;
            if (c12 != null) {
                c12.f55632a = null;
                this.libraryItemContentReferenceBuilder_ = null;
            }
            this.storeContentReference_ = null;
            C0<StoreContentReference, StoreContentReference.Builder, StoreContentReferenceOrBuilder> c13 = this.storeContentReferenceBuilder_;
            if (c13 != null) {
                c13.f55632a = null;
                this.storeContentReferenceBuilder_ = null;
            }
            return this;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public Builder mo29clone() {
            return (Builder) super.mo29clone();
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public Builder mergeFrom(InterfaceC4883d0 interfaceC4883d0) {
            if (interfaceC4883d0 instanceof RadioContentReference) {
                return mergeFrom((RadioContentReference) interfaceC4883d0);
            }
            super.mergeFrom(interfaceC4883d0);
            return this;
        }

        public Builder setLibraryAlbumContentReference(LibraryAlbumContentReference.Builder builder) {
            C0<LibraryAlbumContentReference, LibraryAlbumContentReference.Builder, LibraryAlbumContentReferenceOrBuilder> c10 = this.libraryAlbumContentReferenceBuilder_;
            if (c10 == null) {
                this.libraryAlbumContentReference_ = builder.build();
            } else {
                c10.i(builder.build());
            }
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        public Builder setLibraryArtistContentReference(LibraryArtistContentReference.Builder builder) {
            C0<LibraryArtistContentReference, LibraryArtistContentReference.Builder, LibraryArtistContentReferenceOrBuilder> c10 = this.libraryArtistContentReferenceBuilder_;
            if (c10 == null) {
                this.libraryArtistContentReference_ = builder.build();
            } else {
                c10.i(builder.build());
            }
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder setLibraryItemContentReference(LibraryItemContentReference.Builder builder) {
            C0<LibraryItemContentReference, LibraryItemContentReference.Builder, LibraryItemContentReferenceOrBuilder> c10 = this.libraryItemContentReferenceBuilder_;
            if (c10 == null) {
                this.libraryItemContentReference_ = builder.build();
            } else {
                c10.i(builder.build());
            }
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        public Builder setStoreContentReference(StoreContentReference.Builder builder) {
            C0<StoreContentReference, StoreContentReference.Builder, StoreContentReferenceOrBuilder> c10 = this.storeContentReferenceBuilder_;
            if (c10 == null) {
                this.storeContentReference_ = builder.build();
            } else {
                c10.i(builder.build());
            }
            this.bitField0_ |= 8;
            onChanged();
            return this;
        }

        public Builder mergeFrom(RadioContentReference radioContentReference) {
            if (radioContentReference == RadioContentReference.getDefaultInstance()) {
                return this;
            }
            if (radioContentReference.hasLibraryAlbumContentReference()) {
                mergeLibraryAlbumContentReference(radioContentReference.getLibraryAlbumContentReference());
            }
            if (radioContentReference.hasLibraryArtistContentReference()) {
                mergeLibraryArtistContentReference(radioContentReference.getLibraryArtistContentReference());
            }
            if (radioContentReference.hasLibraryItemContentReference()) {
                mergeLibraryItemContentReference(radioContentReference.getLibraryItemContentReference());
            }
            if (radioContentReference.hasStoreContentReference()) {
                mergeStoreContentReference(radioContentReference.getStoreContentReference());
            }
            mo30mergeUnknownFields(radioContentReference.getUnknownFields());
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
                                abstractC4892i.w(getLibraryAlbumContentReferenceFieldBuilder().d(), c4919x);
                                this.bitField0_ |= 1;
                            } else if (iF == 18) {
                                abstractC4892i.w(getLibraryArtistContentReferenceFieldBuilder().d(), c4919x);
                                this.bitField0_ |= 2;
                            } else if (iF == 26) {
                                abstractC4892i.w(getLibraryItemContentReferenceFieldBuilder().d(), c4919x);
                                this.bitField0_ |= 4;
                            } else if (iF != 34) {
                                if (!super.parseUnknownField(abstractC4892i, c4919x, iF)) {
                                }
                            } else {
                                abstractC4892i.w(getStoreContentReferenceFieldBuilder().d(), c4919x);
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

    /* JADX INFO: compiled from: MusicApp */
    public static final class LibraryAlbumContentReference extends I implements LibraryAlbumContentReferenceOrBuilder {
        public static final int ALBUMNAME_FIELD_NUMBER = 1;
        private static final LibraryAlbumContentReference DEFAULT_INSTANCE = new LibraryAlbumContentReference();

        @Deprecated
        public static final InterfaceC4912s0<LibraryAlbumContentReference> PARSER = new AbstractC4880c<LibraryAlbumContentReference>() { // from class: com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReference.1
            @Override // com.google.protobuf.InterfaceC4912s0
            public LibraryAlbumContentReference parsePartialFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws L {
                Builder builderNewBuilder = LibraryAlbumContentReference.newBuilder();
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
        public static final int PLAYBACKAUTHORIZATIONTOKEN_FIELD_NUMBER = 4;
        public static final int REPRESENTATIVEITEMCLOUDID_FIELD_NUMBER = 2;
        public static final int STOREADAMID_FIELD_NUMBER = 3;
        private static final long serialVersionUID = 0;
        private volatile Object albumName_;
        private int bitField0_;
        private byte memoizedIsInitialized;
        private volatile Object playbackAuthorizationToken_;
        private long representativeItemCloudID_;
        private long storeAdamID_;

        /* JADX INFO: compiled from: MusicApp */
        public static final class Builder extends I.b<Builder> implements LibraryAlbumContentReferenceOrBuilder {
            private Object albumName_;
            private int bitField0_;
            private Object playbackAuthorizationToken_;
            private long representativeItemCloudID_;
            private long storeAdamID_;

            public /* synthetic */ Builder(int i10) {
                this();
            }

            private void buildPartial0(LibraryAlbumContentReference libraryAlbumContentReference) {
                int i10;
                int i11 = this.bitField0_;
                if ((i11 & 1) != 0) {
                    libraryAlbumContentReference.albumName_ = this.albumName_;
                    i10 = 1;
                } else {
                    i10 = 0;
                }
                if ((i11 & 2) != 0) {
                    libraryAlbumContentReference.representativeItemCloudID_ = this.representativeItemCloudID_;
                    i10 |= 2;
                }
                if ((i11 & 4) != 0) {
                    libraryAlbumContentReference.storeAdamID_ = this.storeAdamID_;
                    i10 |= 4;
                }
                if ((i11 & 8) != 0) {
                    libraryAlbumContentReference.playbackAuthorizationToken_ = this.playbackAuthorizationToken_;
                    i10 |= 8;
                }
                libraryAlbumContentReference.bitField0_ |= i10;
            }

            public static final C4908q.b getDescriptor() {
                return PlaybackQueueProto.internal_static_PlaybackQueue_RadioContentReference_LibraryAlbumContentReference_descriptor;
            }

            public Builder clearAlbumName() {
                this.albumName_ = LibraryAlbumContentReference.getDefaultInstance().getAlbumName();
                this.bitField0_ &= -2;
                onChanged();
                return this;
            }

            public Builder clearPlaybackAuthorizationToken() {
                this.playbackAuthorizationToken_ = LibraryAlbumContentReference.getDefaultInstance().getPlaybackAuthorizationToken();
                this.bitField0_ &= -9;
                onChanged();
                return this;
            }

            public Builder clearRepresentativeItemCloudID() {
                this.bitField0_ &= -3;
                this.representativeItemCloudID_ = 0L;
                onChanged();
                return this;
            }

            public Builder clearStoreAdamID() {
                this.bitField0_ &= -5;
                this.storeAdamID_ = 0L;
                onChanged();
                return this;
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReferenceOrBuilder
            public String getAlbumName() {
                Object obj = this.albumName_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
                abstractC4890h.getClass();
                String strB = abstractC4890h.B(K.f55772a);
                if (abstractC4890h.r()) {
                    this.albumName_ = strB;
                }
                return strB;
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReferenceOrBuilder
            public AbstractC4890h getAlbumNameBytes() {
                Object obj = this.albumName_;
                if (!(obj instanceof String)) {
                    return (AbstractC4890h) obj;
                }
                AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
                this.albumName_ = c0647hG;
                return c0647hG;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public C4908q.b getDescriptorForType() {
                return PlaybackQueueProto.internal_static_PlaybackQueue_RadioContentReference_LibraryAlbumContentReference_descriptor;
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReferenceOrBuilder
            public String getPlaybackAuthorizationToken() {
                Object obj = this.playbackAuthorizationToken_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
                abstractC4890h.getClass();
                String strB = abstractC4890h.B(K.f55772a);
                if (abstractC4890h.r()) {
                    this.playbackAuthorizationToken_ = strB;
                }
                return strB;
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReferenceOrBuilder
            public AbstractC4890h getPlaybackAuthorizationTokenBytes() {
                Object obj = this.playbackAuthorizationToken_;
                if (!(obj instanceof String)) {
                    return (AbstractC4890h) obj;
                }
                AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
                this.playbackAuthorizationToken_ = c0647hG;
                return c0647hG;
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReferenceOrBuilder
            public long getRepresentativeItemCloudID() {
                return this.representativeItemCloudID_;
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReferenceOrBuilder
            public long getStoreAdamID() {
                return this.storeAdamID_;
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReferenceOrBuilder
            public boolean hasAlbumName() {
                return (this.bitField0_ & 1) != 0;
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReferenceOrBuilder
            public boolean hasPlaybackAuthorizationToken() {
                return (this.bitField0_ & 8) != 0;
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReferenceOrBuilder
            public boolean hasRepresentativeItemCloudID() {
                return (this.bitField0_ & 2) != 0;
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReferenceOrBuilder
            public boolean hasStoreAdamID() {
                return (this.bitField0_ & 4) != 0;
            }

            @Override // com.google.protobuf.I.b
            public I.f internalGetFieldAccessorTable() {
                I.f fVar = PlaybackQueueProto.internal_static_PlaybackQueue_RadioContentReference_LibraryAlbumContentReference_fieldAccessorTable;
                fVar.c(LibraryAlbumContentReference.class, Builder.class);
                return fVar;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public Builder setAlbumName(String str) {
                str.getClass();
                this.albumName_ = str;
                this.bitField0_ |= 1;
                onChanged();
                return this;
            }

            public Builder setAlbumNameBytes(AbstractC4890h abstractC4890h) {
                abstractC4890h.getClass();
                this.albumName_ = abstractC4890h;
                this.bitField0_ |= 1;
                onChanged();
                return this;
            }

            public Builder setPlaybackAuthorizationToken(String str) {
                str.getClass();
                this.playbackAuthorizationToken_ = str;
                this.bitField0_ |= 8;
                onChanged();
                return this;
            }

            public Builder setPlaybackAuthorizationTokenBytes(AbstractC4890h abstractC4890h) {
                abstractC4890h.getClass();
                this.playbackAuthorizationToken_ = abstractC4890h;
                this.bitField0_ |= 8;
                onChanged();
                return this;
            }

            public Builder setRepresentativeItemCloudID(long j10) {
                this.representativeItemCloudID_ = j10;
                this.bitField0_ |= 2;
                onChanged();
                return this;
            }

            public Builder setStoreAdamID(long j10) {
                this.storeAdamID_ = j10;
                this.bitField0_ |= 4;
                onChanged();
                return this;
            }

            public /* synthetic */ Builder(I.c cVar, int i10) {
                this(cVar);
            }

            private Builder() {
                this.albumName_ = "";
                this.playbackAuthorizationToken_ = "";
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public Builder addRepeatedField(C4908q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
            public LibraryAlbumContentReference build() {
                LibraryAlbumContentReference libraryAlbumContentReferenceBuildPartial = buildPartial();
                if (libraryAlbumContentReferenceBuildPartial.isInitialized()) {
                    return libraryAlbumContentReferenceBuildPartial;
                }
                throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) libraryAlbumContentReferenceBuildPartial);
            }

            @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
            public LibraryAlbumContentReference buildPartial() {
                LibraryAlbumContentReference libraryAlbumContentReference = new LibraryAlbumContentReference(this);
                if (this.bitField0_ != 0) {
                    buildPartial0(libraryAlbumContentReference);
                }
                onBuilt();
                return libraryAlbumContentReference;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public Builder clearField(C4908q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public LibraryAlbumContentReference getDefaultInstanceForType() {
                return LibraryAlbumContentReference.getDefaultInstance();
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
                this.albumName_ = "";
                this.representativeItemCloudID_ = 0L;
                this.storeAdamID_ = 0L;
                this.playbackAuthorizationToken_ = "";
                return this;
            }

            private Builder(I.c cVar) {
                super(cVar);
                this.albumName_ = "";
                this.playbackAuthorizationToken_ = "";
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public Builder mo29clone() {
                return (Builder) super.mo29clone();
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
            public Builder mergeFrom(InterfaceC4883d0 interfaceC4883d0) {
                if (interfaceC4883d0 instanceof LibraryAlbumContentReference) {
                    return mergeFrom((LibraryAlbumContentReference) interfaceC4883d0);
                }
                super.mergeFrom(interfaceC4883d0);
                return this;
            }

            public Builder mergeFrom(LibraryAlbumContentReference libraryAlbumContentReference) {
                if (libraryAlbumContentReference == LibraryAlbumContentReference.getDefaultInstance()) {
                    return this;
                }
                if (libraryAlbumContentReference.hasAlbumName()) {
                    this.albumName_ = libraryAlbumContentReference.albumName_;
                    this.bitField0_ |= 1;
                    onChanged();
                }
                if (libraryAlbumContentReference.hasRepresentativeItemCloudID()) {
                    setRepresentativeItemCloudID(libraryAlbumContentReference.getRepresentativeItemCloudID());
                }
                if (libraryAlbumContentReference.hasStoreAdamID()) {
                    setStoreAdamID(libraryAlbumContentReference.getStoreAdamID());
                }
                if (libraryAlbumContentReference.hasPlaybackAuthorizationToken()) {
                    this.playbackAuthorizationToken_ = libraryAlbumContentReference.playbackAuthorizationToken_;
                    this.bitField0_ |= 8;
                    onChanged();
                }
                mo30mergeUnknownFields(libraryAlbumContentReference.getUnknownFields());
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
                                    this.albumName_ = abstractC4892i.m();
                                    this.bitField0_ |= 1;
                                } else if (iF == 16) {
                                    this.representativeItemCloudID_ = abstractC4892i.u();
                                    this.bitField0_ |= 2;
                                } else if (iF == 24) {
                                    this.storeAdamID_ = abstractC4892i.u();
                                    this.bitField0_ |= 4;
                                } else if (iF != 34) {
                                    if (!super.parseUnknownField(abstractC4892i, c4919x, iF)) {
                                    }
                                } else {
                                    this.playbackAuthorizationToken_ = abstractC4892i.m();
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

        public /* synthetic */ LibraryAlbumContentReference(Builder builder) {
            this((I.b<?>) builder);
        }

        public static LibraryAlbumContentReference getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final C4908q.b getDescriptor() {
            return PlaybackQueueProto.internal_static_PlaybackQueue_RadioContentReference_LibraryAlbumContentReference_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static LibraryAlbumContentReference parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (LibraryAlbumContentReference) I.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static LibraryAlbumContentReference parseFrom(ByteBuffer byteBuffer) throws L {
            return PARSER.parseFrom(byteBuffer);
        }

        public static InterfaceC4912s0<LibraryAlbumContentReference> parser() {
            return PARSER;
        }

        @Override // com.google.protobuf.AbstractC4876a
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof LibraryAlbumContentReference)) {
                return super.equals(obj);
            }
            LibraryAlbumContentReference libraryAlbumContentReference = (LibraryAlbumContentReference) obj;
            if (hasAlbumName() != libraryAlbumContentReference.hasAlbumName()) {
                return false;
            }
            if ((hasAlbumName() && !getAlbumName().equals(libraryAlbumContentReference.getAlbumName())) || hasRepresentativeItemCloudID() != libraryAlbumContentReference.hasRepresentativeItemCloudID()) {
                return false;
            }
            if ((hasRepresentativeItemCloudID() && getRepresentativeItemCloudID() != libraryAlbumContentReference.getRepresentativeItemCloudID()) || hasStoreAdamID() != libraryAlbumContentReference.hasStoreAdamID()) {
                return false;
            }
            if ((!hasStoreAdamID() || getStoreAdamID() == libraryAlbumContentReference.getStoreAdamID()) && hasPlaybackAuthorizationToken() == libraryAlbumContentReference.hasPlaybackAuthorizationToken()) {
                return (!hasPlaybackAuthorizationToken() || getPlaybackAuthorizationToken().equals(libraryAlbumContentReference.getPlaybackAuthorizationToken())) && getUnknownFields().equals(libraryAlbumContentReference.getUnknownFields());
            }
            return false;
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReferenceOrBuilder
        public String getAlbumName() {
            Object obj = this.albumName_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.albumName_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReferenceOrBuilder
        public AbstractC4890h getAlbumNameBytes() {
            Object obj = this.albumName_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.albumName_ = c0647hG;
            return c0647hG;
        }

        @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
        public InterfaceC4912s0<LibraryAlbumContentReference> getParserForType() {
            return PARSER;
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReferenceOrBuilder
        public String getPlaybackAuthorizationToken() {
            Object obj = this.playbackAuthorizationToken_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.playbackAuthorizationToken_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReferenceOrBuilder
        public AbstractC4890h getPlaybackAuthorizationTokenBytes() {
            Object obj = this.playbackAuthorizationToken_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.playbackAuthorizationToken_ = c0647hG;
            return c0647hG;
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReferenceOrBuilder
        public long getRepresentativeItemCloudID() {
            return this.representativeItemCloudID_;
        }

        @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
        public int getSerializedSize() {
            int i10 = this.memoizedSize;
            if (i10 != -1) {
                return i10;
            }
            int iComputeStringSize = (this.bitField0_ & 1) != 0 ? I.computeStringSize(1, this.albumName_) : 0;
            if ((this.bitField0_ & 2) != 0) {
                iComputeStringSize += AbstractC4896k.m(2, this.representativeItemCloudID_);
            }
            if ((this.bitField0_ & 4) != 0) {
                iComputeStringSize += AbstractC4896k.m(3, this.storeAdamID_);
            }
            if ((this.bitField0_ & 8) != 0) {
                iComputeStringSize += I.computeStringSize(4, this.playbackAuthorizationToken_);
            }
            int serializedSize = getUnknownFields().getSerializedSize() + iComputeStringSize;
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReferenceOrBuilder
        public long getStoreAdamID() {
            return this.storeAdamID_;
        }

        @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final M0 getUnknownFields() {
            return this.unknownFields;
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReferenceOrBuilder
        public boolean hasAlbumName() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReferenceOrBuilder
        public boolean hasPlaybackAuthorizationToken() {
            return (this.bitField0_ & 8) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReferenceOrBuilder
        public boolean hasRepresentativeItemCloudID() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryAlbumContentReferenceOrBuilder
        public boolean hasStoreAdamID() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // com.google.protobuf.AbstractC4876a
        public int hashCode() {
            int i10 = this.memoizedHashCode;
            if (i10 != 0) {
                return i10;
            }
            int iHashCode = getDescriptor().hashCode() + 779;
            if (hasAlbumName()) {
                iHashCode = b.a(iHashCode, 37, 1, 53) + getAlbumName().hashCode();
            }
            if (hasRepresentativeItemCloudID()) {
                iHashCode = b.a(iHashCode, 37, 2, 53) + K.c(getRepresentativeItemCloudID());
            }
            if (hasStoreAdamID()) {
                iHashCode = b.a(iHashCode, 37, 3, 53) + K.c(getStoreAdamID());
            }
            if (hasPlaybackAuthorizationToken()) {
                iHashCode = b.a(iHashCode, 37, 4, 53) + getPlaybackAuthorizationToken().hashCode();
            }
            int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.google.protobuf.I
        public I.f internalGetFieldAccessorTable() {
            I.f fVar = PlaybackQueueProto.internal_static_PlaybackQueue_RadioContentReference_LibraryAlbumContentReference_fieldAccessorTable;
            fVar.c(LibraryAlbumContentReference.class, Builder.class);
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
            return new LibraryAlbumContentReference();
        }

        @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
        public void writeTo(AbstractC4896k abstractC4896k) throws IOException {
            if ((this.bitField0_ & 1) != 0) {
                I.writeString(abstractC4896k, 1, this.albumName_);
            }
            if ((this.bitField0_ & 2) != 0) {
                abstractC4896k.T(2, this.representativeItemCloudID_);
            }
            if ((this.bitField0_ & 4) != 0) {
                abstractC4896k.T(3, this.storeAdamID_);
            }
            if ((this.bitField0_ & 8) != 0) {
                I.writeString(abstractC4896k, 4, this.playbackAuthorizationToken_);
            }
            getUnknownFields().writeTo(abstractC4896k);
        }

        private LibraryAlbumContentReference(I.b<?> bVar) {
            super(bVar);
            this.albumName_ = "";
            this.representativeItemCloudID_ = 0L;
            this.storeAdamID_ = 0L;
            this.playbackAuthorizationToken_ = "";
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(LibraryAlbumContentReference libraryAlbumContentReference) {
            return DEFAULT_INSTANCE.toBuilder().mergeFrom(libraryAlbumContentReference);
        }

        public static LibraryAlbumContentReference parseFrom(ByteBuffer byteBuffer, C4919x c4919x) throws L {
            return PARSER.parseFrom(byteBuffer, c4919x);
        }

        public static LibraryAlbumContentReference parseDelimitedFrom(InputStream inputStream, C4919x c4919x) throws IOException {
            return (LibraryAlbumContentReference) I.parseDelimitedWithIOException(PARSER, inputStream, c4919x);
        }

        public static LibraryAlbumContentReference parseFrom(AbstractC4890h abstractC4890h) throws L {
            return PARSER.parseFrom(abstractC4890h);
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public LibraryAlbumContentReference getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
        public Builder toBuilder() {
            int i10 = 0;
            return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
        }

        public static LibraryAlbumContentReference parseFrom(AbstractC4890h abstractC4890h, C4919x c4919x) throws L {
            return PARSER.parseFrom(abstractC4890h, c4919x);
        }

        @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
        public Builder newBuilderForType() {
            return newBuilder();
        }

        public static LibraryAlbumContentReference parseFrom(byte[] bArr) throws L {
            return PARSER.parseFrom(bArr);
        }

        @Override // com.google.protobuf.I
        public Builder newBuilderForType(I.c cVar) {
            return new Builder(cVar, 0);
        }

        public static LibraryAlbumContentReference parseFrom(byte[] bArr, C4919x c4919x) throws L {
            return PARSER.parseFrom(bArr, c4919x);
        }

        public static LibraryAlbumContentReference parseFrom(InputStream inputStream) throws IOException {
            return (LibraryAlbumContentReference) I.parseWithIOException(PARSER, inputStream);
        }

        private LibraryAlbumContentReference() {
            this.albumName_ = "";
            this.representativeItemCloudID_ = 0L;
            this.storeAdamID_ = 0L;
            this.playbackAuthorizationToken_ = "";
            this.memoizedIsInitialized = (byte) -1;
            this.albumName_ = "";
            this.playbackAuthorizationToken_ = "";
        }

        public static LibraryAlbumContentReference parseFrom(InputStream inputStream, C4919x c4919x) throws IOException {
            return (LibraryAlbumContentReference) I.parseWithIOException(PARSER, inputStream, c4919x);
        }

        public static LibraryAlbumContentReference parseFrom(AbstractC4892i abstractC4892i) throws IOException {
            return (LibraryAlbumContentReference) I.parseWithIOException(PARSER, abstractC4892i);
        }

        public static LibraryAlbumContentReference parseFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
            return (LibraryAlbumContentReference) I.parseWithIOException(PARSER, abstractC4892i, c4919x);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface LibraryAlbumContentReferenceOrBuilder extends InterfaceC4895j0 {
        /* synthetic */ List findInitializationErrors();

        String getAlbumName();

        AbstractC4890h getAlbumNameBytes();

        @Override // com.google.protobuf.InterfaceC4895j0
        /* synthetic */ Map getAllFields();

        @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ InterfaceC4883d0 getDefaultInstanceForType();

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ InterfaceC4889g0 getDefaultInstanceForType();

        @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ C4908q.b getDescriptorForType();

        @Override // com.google.protobuf.InterfaceC4895j0
        /* synthetic */ Object getField(C4908q.g gVar);

        /* synthetic */ String getInitializationErrorString();

        /* synthetic */ C4908q.g getOneofFieldDescriptor(C4908q.k kVar);

        String getPlaybackAuthorizationToken();

        AbstractC4890h getPlaybackAuthorizationTokenBytes();

        /* synthetic */ Object getRepeatedField(C4908q.g gVar, int i10);

        /* synthetic */ int getRepeatedFieldCount(C4908q.g gVar);

        long getRepresentativeItemCloudID();

        long getStoreAdamID();

        @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ M0 getUnknownFields();

        boolean hasAlbumName();

        @Override // com.google.protobuf.InterfaceC4895j0
        /* synthetic */ boolean hasField(C4908q.g gVar);

        /* synthetic */ boolean hasOneof(C4908q.k kVar);

        boolean hasPlaybackAuthorizationToken();

        boolean hasRepresentativeItemCloudID();

        boolean hasStoreAdamID();

        @Override // com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ boolean isInitialized();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class LibraryArtistContentReference extends I implements LibraryArtistContentReferenceOrBuilder {
        public static final int ARTISTNAME_FIELD_NUMBER = 1;
        private static final LibraryArtistContentReference DEFAULT_INSTANCE = new LibraryArtistContentReference();

        @Deprecated
        public static final InterfaceC4912s0<LibraryArtistContentReference> PARSER = new AbstractC4880c<LibraryArtistContentReference>() { // from class: com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReference.1
            @Override // com.google.protobuf.InterfaceC4912s0
            public LibraryArtistContentReference parsePartialFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws L {
                Builder builderNewBuilder = LibraryArtistContentReference.newBuilder();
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
        public static final int PLAYBACKAUTHORIZATIONTOKEN_FIELD_NUMBER = 4;
        public static final int REPRESENTATIVEITEMCLOUDID_FIELD_NUMBER = 2;
        public static final int STOREADAMID_FIELD_NUMBER = 3;
        private static final long serialVersionUID = 0;
        private volatile Object artistName_;
        private int bitField0_;
        private byte memoizedIsInitialized;
        private volatile Object playbackAuthorizationToken_;
        private long representativeItemCloudID_;
        private long storeAdamID_;

        /* JADX INFO: compiled from: MusicApp */
        public static final class Builder extends I.b<Builder> implements LibraryArtistContentReferenceOrBuilder {
            private Object artistName_;
            private int bitField0_;
            private Object playbackAuthorizationToken_;
            private long representativeItemCloudID_;
            private long storeAdamID_;

            public /* synthetic */ Builder(int i10) {
                this();
            }

            private void buildPartial0(LibraryArtistContentReference libraryArtistContentReference) {
                int i10;
                int i11 = this.bitField0_;
                if ((i11 & 1) != 0) {
                    libraryArtistContentReference.artistName_ = this.artistName_;
                    i10 = 1;
                } else {
                    i10 = 0;
                }
                if ((i11 & 2) != 0) {
                    libraryArtistContentReference.representativeItemCloudID_ = this.representativeItemCloudID_;
                    i10 |= 2;
                }
                if ((i11 & 4) != 0) {
                    libraryArtistContentReference.storeAdamID_ = this.storeAdamID_;
                    i10 |= 4;
                }
                if ((i11 & 8) != 0) {
                    libraryArtistContentReference.playbackAuthorizationToken_ = this.playbackAuthorizationToken_;
                    i10 |= 8;
                }
                libraryArtistContentReference.bitField0_ |= i10;
            }

            public static final C4908q.b getDescriptor() {
                return PlaybackQueueProto.internal_static_PlaybackQueue_RadioContentReference_LibraryArtistContentReference_descriptor;
            }

            public Builder clearArtistName() {
                this.artistName_ = LibraryArtistContentReference.getDefaultInstance().getArtistName();
                this.bitField0_ &= -2;
                onChanged();
                return this;
            }

            public Builder clearPlaybackAuthorizationToken() {
                this.playbackAuthorizationToken_ = LibraryArtistContentReference.getDefaultInstance().getPlaybackAuthorizationToken();
                this.bitField0_ &= -9;
                onChanged();
                return this;
            }

            public Builder clearRepresentativeItemCloudID() {
                this.bitField0_ &= -3;
                this.representativeItemCloudID_ = 0L;
                onChanged();
                return this;
            }

            public Builder clearStoreAdamID() {
                this.bitField0_ &= -5;
                this.storeAdamID_ = 0L;
                onChanged();
                return this;
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReferenceOrBuilder
            public String getArtistName() {
                Object obj = this.artistName_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
                abstractC4890h.getClass();
                String strB = abstractC4890h.B(K.f55772a);
                if (abstractC4890h.r()) {
                    this.artistName_ = strB;
                }
                return strB;
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReferenceOrBuilder
            public AbstractC4890h getArtistNameBytes() {
                Object obj = this.artistName_;
                if (!(obj instanceof String)) {
                    return (AbstractC4890h) obj;
                }
                AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
                this.artistName_ = c0647hG;
                return c0647hG;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public C4908q.b getDescriptorForType() {
                return PlaybackQueueProto.internal_static_PlaybackQueue_RadioContentReference_LibraryArtistContentReference_descriptor;
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReferenceOrBuilder
            public String getPlaybackAuthorizationToken() {
                Object obj = this.playbackAuthorizationToken_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
                abstractC4890h.getClass();
                String strB = abstractC4890h.B(K.f55772a);
                if (abstractC4890h.r()) {
                    this.playbackAuthorizationToken_ = strB;
                }
                return strB;
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReferenceOrBuilder
            public AbstractC4890h getPlaybackAuthorizationTokenBytes() {
                Object obj = this.playbackAuthorizationToken_;
                if (!(obj instanceof String)) {
                    return (AbstractC4890h) obj;
                }
                AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
                this.playbackAuthorizationToken_ = c0647hG;
                return c0647hG;
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReferenceOrBuilder
            public long getRepresentativeItemCloudID() {
                return this.representativeItemCloudID_;
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReferenceOrBuilder
            public long getStoreAdamID() {
                return this.storeAdamID_;
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReferenceOrBuilder
            public boolean hasArtistName() {
                return (this.bitField0_ & 1) != 0;
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReferenceOrBuilder
            public boolean hasPlaybackAuthorizationToken() {
                return (this.bitField0_ & 8) != 0;
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReferenceOrBuilder
            public boolean hasRepresentativeItemCloudID() {
                return (this.bitField0_ & 2) != 0;
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReferenceOrBuilder
            public boolean hasStoreAdamID() {
                return (this.bitField0_ & 4) != 0;
            }

            @Override // com.google.protobuf.I.b
            public I.f internalGetFieldAccessorTable() {
                I.f fVar = PlaybackQueueProto.internal_static_PlaybackQueue_RadioContentReference_LibraryArtistContentReference_fieldAccessorTable;
                fVar.c(LibraryArtistContentReference.class, Builder.class);
                return fVar;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public Builder setArtistName(String str) {
                str.getClass();
                this.artistName_ = str;
                this.bitField0_ |= 1;
                onChanged();
                return this;
            }

            public Builder setArtistNameBytes(AbstractC4890h abstractC4890h) {
                abstractC4890h.getClass();
                this.artistName_ = abstractC4890h;
                this.bitField0_ |= 1;
                onChanged();
                return this;
            }

            public Builder setPlaybackAuthorizationToken(String str) {
                str.getClass();
                this.playbackAuthorizationToken_ = str;
                this.bitField0_ |= 8;
                onChanged();
                return this;
            }

            public Builder setPlaybackAuthorizationTokenBytes(AbstractC4890h abstractC4890h) {
                abstractC4890h.getClass();
                this.playbackAuthorizationToken_ = abstractC4890h;
                this.bitField0_ |= 8;
                onChanged();
                return this;
            }

            public Builder setRepresentativeItemCloudID(long j10) {
                this.representativeItemCloudID_ = j10;
                this.bitField0_ |= 2;
                onChanged();
                return this;
            }

            public Builder setStoreAdamID(long j10) {
                this.storeAdamID_ = j10;
                this.bitField0_ |= 4;
                onChanged();
                return this;
            }

            public /* synthetic */ Builder(I.c cVar, int i10) {
                this(cVar);
            }

            private Builder() {
                this.artistName_ = "";
                this.playbackAuthorizationToken_ = "";
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public Builder addRepeatedField(C4908q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
            public LibraryArtistContentReference build() {
                LibraryArtistContentReference libraryArtistContentReferenceBuildPartial = buildPartial();
                if (libraryArtistContentReferenceBuildPartial.isInitialized()) {
                    return libraryArtistContentReferenceBuildPartial;
                }
                throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) libraryArtistContentReferenceBuildPartial);
            }

            @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
            public LibraryArtistContentReference buildPartial() {
                LibraryArtistContentReference libraryArtistContentReference = new LibraryArtistContentReference(this);
                if (this.bitField0_ != 0) {
                    buildPartial0(libraryArtistContentReference);
                }
                onBuilt();
                return libraryArtistContentReference;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public Builder clearField(C4908q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public LibraryArtistContentReference getDefaultInstanceForType() {
                return LibraryArtistContentReference.getDefaultInstance();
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
                this.artistName_ = "";
                this.representativeItemCloudID_ = 0L;
                this.storeAdamID_ = 0L;
                this.playbackAuthorizationToken_ = "";
                return this;
            }

            private Builder(I.c cVar) {
                super(cVar);
                this.artistName_ = "";
                this.playbackAuthorizationToken_ = "";
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public Builder mo29clone() {
                return (Builder) super.mo29clone();
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
            public Builder mergeFrom(InterfaceC4883d0 interfaceC4883d0) {
                if (interfaceC4883d0 instanceof LibraryArtistContentReference) {
                    return mergeFrom((LibraryArtistContentReference) interfaceC4883d0);
                }
                super.mergeFrom(interfaceC4883d0);
                return this;
            }

            public Builder mergeFrom(LibraryArtistContentReference libraryArtistContentReference) {
                if (libraryArtistContentReference == LibraryArtistContentReference.getDefaultInstance()) {
                    return this;
                }
                if (libraryArtistContentReference.hasArtistName()) {
                    this.artistName_ = libraryArtistContentReference.artistName_;
                    this.bitField0_ |= 1;
                    onChanged();
                }
                if (libraryArtistContentReference.hasRepresentativeItemCloudID()) {
                    setRepresentativeItemCloudID(libraryArtistContentReference.getRepresentativeItemCloudID());
                }
                if (libraryArtistContentReference.hasStoreAdamID()) {
                    setStoreAdamID(libraryArtistContentReference.getStoreAdamID());
                }
                if (libraryArtistContentReference.hasPlaybackAuthorizationToken()) {
                    this.playbackAuthorizationToken_ = libraryArtistContentReference.playbackAuthorizationToken_;
                    this.bitField0_ |= 8;
                    onChanged();
                }
                mo30mergeUnknownFields(libraryArtistContentReference.getUnknownFields());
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
                                    this.artistName_ = abstractC4892i.m();
                                    this.bitField0_ |= 1;
                                } else if (iF == 16) {
                                    this.representativeItemCloudID_ = abstractC4892i.u();
                                    this.bitField0_ |= 2;
                                } else if (iF == 24) {
                                    this.storeAdamID_ = abstractC4892i.u();
                                    this.bitField0_ |= 4;
                                } else if (iF != 34) {
                                    if (!super.parseUnknownField(abstractC4892i, c4919x, iF)) {
                                    }
                                } else {
                                    this.playbackAuthorizationToken_ = abstractC4892i.m();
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

        public /* synthetic */ LibraryArtistContentReference(Builder builder) {
            this((I.b<?>) builder);
        }

        public static LibraryArtistContentReference getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final C4908q.b getDescriptor() {
            return PlaybackQueueProto.internal_static_PlaybackQueue_RadioContentReference_LibraryArtistContentReference_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static LibraryArtistContentReference parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (LibraryArtistContentReference) I.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static LibraryArtistContentReference parseFrom(ByteBuffer byteBuffer) throws L {
            return PARSER.parseFrom(byteBuffer);
        }

        public static InterfaceC4912s0<LibraryArtistContentReference> parser() {
            return PARSER;
        }

        @Override // com.google.protobuf.AbstractC4876a
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof LibraryArtistContentReference)) {
                return super.equals(obj);
            }
            LibraryArtistContentReference libraryArtistContentReference = (LibraryArtistContentReference) obj;
            if (hasArtistName() != libraryArtistContentReference.hasArtistName()) {
                return false;
            }
            if ((hasArtistName() && !getArtistName().equals(libraryArtistContentReference.getArtistName())) || hasRepresentativeItemCloudID() != libraryArtistContentReference.hasRepresentativeItemCloudID()) {
                return false;
            }
            if ((hasRepresentativeItemCloudID() && getRepresentativeItemCloudID() != libraryArtistContentReference.getRepresentativeItemCloudID()) || hasStoreAdamID() != libraryArtistContentReference.hasStoreAdamID()) {
                return false;
            }
            if ((!hasStoreAdamID() || getStoreAdamID() == libraryArtistContentReference.getStoreAdamID()) && hasPlaybackAuthorizationToken() == libraryArtistContentReference.hasPlaybackAuthorizationToken()) {
                return (!hasPlaybackAuthorizationToken() || getPlaybackAuthorizationToken().equals(libraryArtistContentReference.getPlaybackAuthorizationToken())) && getUnknownFields().equals(libraryArtistContentReference.getUnknownFields());
            }
            return false;
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReferenceOrBuilder
        public String getArtistName() {
            Object obj = this.artistName_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.artistName_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReferenceOrBuilder
        public AbstractC4890h getArtistNameBytes() {
            Object obj = this.artistName_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.artistName_ = c0647hG;
            return c0647hG;
        }

        @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
        public InterfaceC4912s0<LibraryArtistContentReference> getParserForType() {
            return PARSER;
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReferenceOrBuilder
        public String getPlaybackAuthorizationToken() {
            Object obj = this.playbackAuthorizationToken_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.playbackAuthorizationToken_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReferenceOrBuilder
        public AbstractC4890h getPlaybackAuthorizationTokenBytes() {
            Object obj = this.playbackAuthorizationToken_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.playbackAuthorizationToken_ = c0647hG;
            return c0647hG;
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReferenceOrBuilder
        public long getRepresentativeItemCloudID() {
            return this.representativeItemCloudID_;
        }

        @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
        public int getSerializedSize() {
            int i10 = this.memoizedSize;
            if (i10 != -1) {
                return i10;
            }
            int iComputeStringSize = (this.bitField0_ & 1) != 0 ? I.computeStringSize(1, this.artistName_) : 0;
            if ((this.bitField0_ & 2) != 0) {
                iComputeStringSize += AbstractC4896k.m(2, this.representativeItemCloudID_);
            }
            if ((this.bitField0_ & 4) != 0) {
                iComputeStringSize += AbstractC4896k.m(3, this.storeAdamID_);
            }
            if ((this.bitField0_ & 8) != 0) {
                iComputeStringSize += I.computeStringSize(4, this.playbackAuthorizationToken_);
            }
            int serializedSize = getUnknownFields().getSerializedSize() + iComputeStringSize;
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReferenceOrBuilder
        public long getStoreAdamID() {
            return this.storeAdamID_;
        }

        @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final M0 getUnknownFields() {
            return this.unknownFields;
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReferenceOrBuilder
        public boolean hasArtistName() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReferenceOrBuilder
        public boolean hasPlaybackAuthorizationToken() {
            return (this.bitField0_ & 8) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReferenceOrBuilder
        public boolean hasRepresentativeItemCloudID() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryArtistContentReferenceOrBuilder
        public boolean hasStoreAdamID() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // com.google.protobuf.AbstractC4876a
        public int hashCode() {
            int i10 = this.memoizedHashCode;
            if (i10 != 0) {
                return i10;
            }
            int iHashCode = getDescriptor().hashCode() + 779;
            if (hasArtistName()) {
                iHashCode = b.a(iHashCode, 37, 1, 53) + getArtistName().hashCode();
            }
            if (hasRepresentativeItemCloudID()) {
                iHashCode = b.a(iHashCode, 37, 2, 53) + K.c(getRepresentativeItemCloudID());
            }
            if (hasStoreAdamID()) {
                iHashCode = b.a(iHashCode, 37, 3, 53) + K.c(getStoreAdamID());
            }
            if (hasPlaybackAuthorizationToken()) {
                iHashCode = b.a(iHashCode, 37, 4, 53) + getPlaybackAuthorizationToken().hashCode();
            }
            int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.google.protobuf.I
        public I.f internalGetFieldAccessorTable() {
            I.f fVar = PlaybackQueueProto.internal_static_PlaybackQueue_RadioContentReference_LibraryArtistContentReference_fieldAccessorTable;
            fVar.c(LibraryArtistContentReference.class, Builder.class);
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
            return new LibraryArtistContentReference();
        }

        @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
        public void writeTo(AbstractC4896k abstractC4896k) throws IOException {
            if ((this.bitField0_ & 1) != 0) {
                I.writeString(abstractC4896k, 1, this.artistName_);
            }
            if ((this.bitField0_ & 2) != 0) {
                abstractC4896k.T(2, this.representativeItemCloudID_);
            }
            if ((this.bitField0_ & 4) != 0) {
                abstractC4896k.T(3, this.storeAdamID_);
            }
            if ((this.bitField0_ & 8) != 0) {
                I.writeString(abstractC4896k, 4, this.playbackAuthorizationToken_);
            }
            getUnknownFields().writeTo(abstractC4896k);
        }

        private LibraryArtistContentReference(I.b<?> bVar) {
            super(bVar);
            this.artistName_ = "";
            this.representativeItemCloudID_ = 0L;
            this.storeAdamID_ = 0L;
            this.playbackAuthorizationToken_ = "";
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(LibraryArtistContentReference libraryArtistContentReference) {
            return DEFAULT_INSTANCE.toBuilder().mergeFrom(libraryArtistContentReference);
        }

        public static LibraryArtistContentReference parseFrom(ByteBuffer byteBuffer, C4919x c4919x) throws L {
            return PARSER.parseFrom(byteBuffer, c4919x);
        }

        public static LibraryArtistContentReference parseDelimitedFrom(InputStream inputStream, C4919x c4919x) throws IOException {
            return (LibraryArtistContentReference) I.parseDelimitedWithIOException(PARSER, inputStream, c4919x);
        }

        public static LibraryArtistContentReference parseFrom(AbstractC4890h abstractC4890h) throws L {
            return PARSER.parseFrom(abstractC4890h);
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public LibraryArtistContentReference getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
        public Builder toBuilder() {
            int i10 = 0;
            return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
        }

        public static LibraryArtistContentReference parseFrom(AbstractC4890h abstractC4890h, C4919x c4919x) throws L {
            return PARSER.parseFrom(abstractC4890h, c4919x);
        }

        @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
        public Builder newBuilderForType() {
            return newBuilder();
        }

        public static LibraryArtistContentReference parseFrom(byte[] bArr) throws L {
            return PARSER.parseFrom(bArr);
        }

        @Override // com.google.protobuf.I
        public Builder newBuilderForType(I.c cVar) {
            return new Builder(cVar, 0);
        }

        public static LibraryArtistContentReference parseFrom(byte[] bArr, C4919x c4919x) throws L {
            return PARSER.parseFrom(bArr, c4919x);
        }

        public static LibraryArtistContentReference parseFrom(InputStream inputStream) throws IOException {
            return (LibraryArtistContentReference) I.parseWithIOException(PARSER, inputStream);
        }

        private LibraryArtistContentReference() {
            this.artistName_ = "";
            this.representativeItemCloudID_ = 0L;
            this.storeAdamID_ = 0L;
            this.playbackAuthorizationToken_ = "";
            this.memoizedIsInitialized = (byte) -1;
            this.artistName_ = "";
            this.playbackAuthorizationToken_ = "";
        }

        public static LibraryArtistContentReference parseFrom(InputStream inputStream, C4919x c4919x) throws IOException {
            return (LibraryArtistContentReference) I.parseWithIOException(PARSER, inputStream, c4919x);
        }

        public static LibraryArtistContentReference parseFrom(AbstractC4892i abstractC4892i) throws IOException {
            return (LibraryArtistContentReference) I.parseWithIOException(PARSER, abstractC4892i);
        }

        public static LibraryArtistContentReference parseFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
            return (LibraryArtistContentReference) I.parseWithIOException(PARSER, abstractC4892i, c4919x);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface LibraryArtistContentReferenceOrBuilder extends InterfaceC4895j0 {
        /* synthetic */ List findInitializationErrors();

        @Override // com.google.protobuf.InterfaceC4895j0
        /* synthetic */ Map getAllFields();

        String getArtistName();

        AbstractC4890h getArtistNameBytes();

        @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ InterfaceC4883d0 getDefaultInstanceForType();

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ InterfaceC4889g0 getDefaultInstanceForType();

        @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ C4908q.b getDescriptorForType();

        @Override // com.google.protobuf.InterfaceC4895j0
        /* synthetic */ Object getField(C4908q.g gVar);

        /* synthetic */ String getInitializationErrorString();

        /* synthetic */ C4908q.g getOneofFieldDescriptor(C4908q.k kVar);

        String getPlaybackAuthorizationToken();

        AbstractC4890h getPlaybackAuthorizationTokenBytes();

        /* synthetic */ Object getRepeatedField(C4908q.g gVar, int i10);

        /* synthetic */ int getRepeatedFieldCount(C4908q.g gVar);

        long getRepresentativeItemCloudID();

        long getStoreAdamID();

        @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ M0 getUnknownFields();

        boolean hasArtistName();

        @Override // com.google.protobuf.InterfaceC4895j0
        /* synthetic */ boolean hasField(C4908q.g gVar);

        /* synthetic */ boolean hasOneof(C4908q.k kVar);

        boolean hasPlaybackAuthorizationToken();

        boolean hasRepresentativeItemCloudID();

        boolean hasStoreAdamID();

        @Override // com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ boolean isInitialized();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class LibraryItemContentReference extends I implements LibraryItemContentReferenceOrBuilder {
        public static final int ALBUMARTISTNAME_FIELD_NUMBER = 1;
        public static final int ALBUMDISCCOUNT_FIELD_NUMBER = 7;
        public static final int ALBUMNAME_FIELD_NUMBER = 2;
        public static final int ALBUMTRACKCOUNT_FIELD_NUMBER = 17;
        public static final int ARTISTNAME_FIELD_NUMBER = 3;
        public static final int CLOUDID_FIELD_NUMBER = 16;
        public static final int COMPOSERNAME_FIELD_NUMBER = 4;
        public static final int CONTENTTYPE_FIELD_NUMBER = 5;
        public static final int COPYRIGHTTEXT_FIELD_NUMBER = 6;
        public static final int DISCNUMBER_FIELD_NUMBER = 8;
        public static final int DURATION_FIELD_NUMBER = 12;
        public static final int FILESIZE_FIELD_NUMBER = 9;
        public static final int GENRENAME_FIELD_NUMBER = 10;
        public static final int ISCOMPILATION_FIELD_NUMBER = 11;
        public static final int PLAYBACKAUTHORIZATIONTOKEN_FIELD_NUMBER = 20;
        public static final int STOREADAMID_FIELD_NUMBER = 14;
        public static final int TITLE_FIELD_NUMBER = 13;
        public static final int TRACKNUMBER_FIELD_NUMBER = 18;
        public static final int YEAR_FIELD_NUMBER = 19;
        private static final long serialVersionUID = 0;
        private volatile Object albumArtistName_;
        private int albumDiscCount_;
        private volatile Object albumName_;
        private int albumTrackCount_;
        private volatile Object artistName_;
        private int bitField0_;
        private long cloudID_;
        private volatile Object composerName_;
        private int contentType_;
        private volatile Object copyrightText_;
        private int discNumber_;
        private double duration_;
        private double fileSize_;
        private volatile Object genreName_;
        private boolean isCompilation_;
        private byte memoizedIsInitialized;
        private volatile Object playbackAuthorizationToken_;
        private long storeAdamID_;
        private volatile Object title_;
        private int trackNumber_;
        private int year_;
        private static final LibraryItemContentReference DEFAULT_INSTANCE = new LibraryItemContentReference();

        @Deprecated
        public static final InterfaceC4912s0<LibraryItemContentReference> PARSER = new AbstractC4880c<LibraryItemContentReference>() { // from class: com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.1
            @Override // com.google.protobuf.InterfaceC4912s0
            public LibraryItemContentReference parsePartialFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws L {
                Builder builderNewBuilder = LibraryItemContentReference.newBuilder();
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
        public static final class Builder extends I.b<Builder> implements LibraryItemContentReferenceOrBuilder {
            private Object albumArtistName_;
            private int albumDiscCount_;
            private Object albumName_;
            private int albumTrackCount_;
            private Object artistName_;
            private int bitField0_;
            private long cloudID_;
            private Object composerName_;
            private int contentType_;
            private Object copyrightText_;
            private int discNumber_;
            private double duration_;
            private double fileSize_;
            private Object genreName_;
            private boolean isCompilation_;
            private Object playbackAuthorizationToken_;
            private long storeAdamID_;
            private Object title_;
            private int trackNumber_;
            private int year_;

            public /* synthetic */ Builder(int i10) {
                this();
            }

            private void buildPartial0(LibraryItemContentReference libraryItemContentReference) {
                int i10;
                int i11 = this.bitField0_;
                if ((i11 & 1) != 0) {
                    libraryItemContentReference.albumArtistName_ = this.albumArtistName_;
                    i10 = 1;
                } else {
                    i10 = 0;
                }
                if ((i11 & 2) != 0) {
                    libraryItemContentReference.albumName_ = this.albumName_;
                    i10 |= 2;
                }
                if ((i11 & 4) != 0) {
                    libraryItemContentReference.artistName_ = this.artistName_;
                    i10 |= 4;
                }
                if ((i11 & 8) != 0) {
                    libraryItemContentReference.composerName_ = this.composerName_;
                    i10 |= 8;
                }
                if ((i11 & 16) != 0) {
                    libraryItemContentReference.contentType_ = this.contentType_;
                    i10 |= 16;
                }
                if ((i11 & 32) != 0) {
                    libraryItemContentReference.copyrightText_ = this.copyrightText_;
                    i10 |= 32;
                }
                if ((i11 & 64) != 0) {
                    libraryItemContentReference.albumDiscCount_ = this.albumDiscCount_;
                    i10 |= 64;
                }
                if ((i11 & 128) != 0) {
                    libraryItemContentReference.discNumber_ = this.discNumber_;
                    i10 |= 128;
                }
                if ((i11 & 256) != 0) {
                    libraryItemContentReference.fileSize_ = this.fileSize_;
                    i10 |= 256;
                }
                if ((i11 & 512) != 0) {
                    libraryItemContentReference.genreName_ = this.genreName_;
                    i10 |= 512;
                }
                if ((i11 & 1024) != 0) {
                    libraryItemContentReference.isCompilation_ = this.isCompilation_;
                    i10 |= 1024;
                }
                if ((i11 & C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0) {
                    libraryItemContentReference.duration_ = this.duration_;
                    i10 |= C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                }
                if ((i11 & 4096) != 0) {
                    libraryItemContentReference.title_ = this.title_;
                    i10 |= 4096;
                }
                if ((i11 & C.ROLE_FLAG_EASY_TO_READ) != 0) {
                    libraryItemContentReference.storeAdamID_ = this.storeAdamID_;
                    i10 |= C.ROLE_FLAG_EASY_TO_READ;
                }
                if ((i11 & C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
                    libraryItemContentReference.cloudID_ = this.cloudID_;
                    i10 |= C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                }
                if ((i11 & 32768) != 0) {
                    libraryItemContentReference.albumTrackCount_ = this.albumTrackCount_;
                    i10 |= 32768;
                }
                if ((i11 & C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0) {
                    libraryItemContentReference.trackNumber_ = this.trackNumber_;
                    i10 |= C.DEFAULT_BUFFER_SEGMENT_SIZE;
                }
                if ((i11 & 131072) != 0) {
                    libraryItemContentReference.year_ = this.year_;
                    i10 |= 131072;
                }
                if ((i11 & 262144) != 0) {
                    libraryItemContentReference.playbackAuthorizationToken_ = this.playbackAuthorizationToken_;
                    i10 |= 262144;
                }
                libraryItemContentReference.bitField0_ |= i10;
            }

            public static final C4908q.b getDescriptor() {
                return PlaybackQueueProto.internal_static_PlaybackQueue_RadioContentReference_LibraryItemContentReference_descriptor;
            }

            public Builder clearAlbumArtistName() {
                this.albumArtistName_ = LibraryItemContentReference.getDefaultInstance().getAlbumArtistName();
                this.bitField0_ &= -2;
                onChanged();
                return this;
            }

            public Builder clearAlbumDiscCount() {
                this.bitField0_ &= -65;
                this.albumDiscCount_ = 0;
                onChanged();
                return this;
            }

            public Builder clearAlbumName() {
                this.albumName_ = LibraryItemContentReference.getDefaultInstance().getAlbumName();
                this.bitField0_ &= -3;
                onChanged();
                return this;
            }

            public Builder clearAlbumTrackCount() {
                this.bitField0_ &= -32769;
                this.albumTrackCount_ = 0;
                onChanged();
                return this;
            }

            public Builder clearArtistName() {
                this.artistName_ = LibraryItemContentReference.getDefaultInstance().getArtistName();
                this.bitField0_ &= -5;
                onChanged();
                return this;
            }

            public Builder clearCloudID() {
                this.bitField0_ &= -16385;
                this.cloudID_ = 0L;
                onChanged();
                return this;
            }

            public Builder clearComposerName() {
                this.composerName_ = LibraryItemContentReference.getDefaultInstance().getComposerName();
                this.bitField0_ &= -9;
                onChanged();
                return this;
            }

            public Builder clearContentType() {
                this.bitField0_ &= -17;
                this.contentType_ = 0;
                onChanged();
                return this;
            }

            public Builder clearCopyrightText() {
                this.copyrightText_ = LibraryItemContentReference.getDefaultInstance().getCopyrightText();
                this.bitField0_ &= -33;
                onChanged();
                return this;
            }

            public Builder clearDiscNumber() {
                this.bitField0_ &= -129;
                this.discNumber_ = 0;
                onChanged();
                return this;
            }

            public Builder clearDuration() {
                this.bitField0_ &= -2049;
                this.duration_ = 0.0d;
                onChanged();
                return this;
            }

            public Builder clearFileSize() {
                this.bitField0_ &= -257;
                this.fileSize_ = 0.0d;
                onChanged();
                return this;
            }

            public Builder clearGenreName() {
                this.genreName_ = LibraryItemContentReference.getDefaultInstance().getGenreName();
                this.bitField0_ &= -513;
                onChanged();
                return this;
            }

            public Builder clearIsCompilation() {
                this.bitField0_ &= -1025;
                this.isCompilation_ = false;
                onChanged();
                return this;
            }

            public Builder clearPlaybackAuthorizationToken() {
                this.playbackAuthorizationToken_ = LibraryItemContentReference.getDefaultInstance().getPlaybackAuthorizationToken();
                this.bitField0_ &= -262145;
                onChanged();
                return this;
            }

            public Builder clearStoreAdamID() {
                this.bitField0_ &= -8193;
                this.storeAdamID_ = 0L;
                onChanged();
                return this;
            }

            public Builder clearTitle() {
                this.title_ = LibraryItemContentReference.getDefaultInstance().getTitle();
                this.bitField0_ &= -4097;
                onChanged();
                return this;
            }

            public Builder clearTrackNumber() {
                this.bitField0_ &= -65537;
                this.trackNumber_ = 0;
                onChanged();
                return this;
            }

            public Builder clearYear() {
                this.bitField0_ &= -131073;
                this.year_ = 0;
                onChanged();
                return this;
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
            public String getAlbumArtistName() {
                Object obj = this.albumArtistName_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
                abstractC4890h.getClass();
                String strB = abstractC4890h.B(K.f55772a);
                if (abstractC4890h.r()) {
                    this.albumArtistName_ = strB;
                }
                return strB;
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
            public AbstractC4890h getAlbumArtistNameBytes() {
                Object obj = this.albumArtistName_;
                if (!(obj instanceof String)) {
                    return (AbstractC4890h) obj;
                }
                AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
                this.albumArtistName_ = c0647hG;
                return c0647hG;
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
            public int getAlbumDiscCount() {
                return this.albumDiscCount_;
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
            public String getAlbumName() {
                Object obj = this.albumName_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
                abstractC4890h.getClass();
                String strB = abstractC4890h.B(K.f55772a);
                if (abstractC4890h.r()) {
                    this.albumName_ = strB;
                }
                return strB;
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
            public AbstractC4890h getAlbumNameBytes() {
                Object obj = this.albumName_;
                if (!(obj instanceof String)) {
                    return (AbstractC4890h) obj;
                }
                AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
                this.albumName_ = c0647hG;
                return c0647hG;
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
            public int getAlbumTrackCount() {
                return this.albumTrackCount_;
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
            public String getArtistName() {
                Object obj = this.artistName_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
                abstractC4890h.getClass();
                String strB = abstractC4890h.B(K.f55772a);
                if (abstractC4890h.r()) {
                    this.artistName_ = strB;
                }
                return strB;
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
            public AbstractC4890h getArtistNameBytes() {
                Object obj = this.artistName_;
                if (!(obj instanceof String)) {
                    return (AbstractC4890h) obj;
                }
                AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
                this.artistName_ = c0647hG;
                return c0647hG;
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
            public long getCloudID() {
                return this.cloudID_;
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
            public String getComposerName() {
                Object obj = this.composerName_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
                abstractC4890h.getClass();
                String strB = abstractC4890h.B(K.f55772a);
                if (abstractC4890h.r()) {
                    this.composerName_ = strB;
                }
                return strB;
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
            public AbstractC4890h getComposerNameBytes() {
                Object obj = this.composerName_;
                if (!(obj instanceof String)) {
                    return (AbstractC4890h) obj;
                }
                AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
                this.composerName_ = c0647hG;
                return c0647hG;
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
            public ContentType getContentType() {
                ContentType contentTypeForNumber = ContentType.forNumber(this.contentType_);
                return contentTypeForNumber == null ? ContentType.UNKNOWN : contentTypeForNumber;
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
            public String getCopyrightText() {
                Object obj = this.copyrightText_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
                abstractC4890h.getClass();
                String strB = abstractC4890h.B(K.f55772a);
                if (abstractC4890h.r()) {
                    this.copyrightText_ = strB;
                }
                return strB;
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
            public AbstractC4890h getCopyrightTextBytes() {
                Object obj = this.copyrightText_;
                if (!(obj instanceof String)) {
                    return (AbstractC4890h) obj;
                }
                AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
                this.copyrightText_ = c0647hG;
                return c0647hG;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public C4908q.b getDescriptorForType() {
                return PlaybackQueueProto.internal_static_PlaybackQueue_RadioContentReference_LibraryItemContentReference_descriptor;
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
            public int getDiscNumber() {
                return this.discNumber_;
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
            public double getDuration() {
                return this.duration_;
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
            public double getFileSize() {
                return this.fileSize_;
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
            public String getGenreName() {
                Object obj = this.genreName_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
                abstractC4890h.getClass();
                String strB = abstractC4890h.B(K.f55772a);
                if (abstractC4890h.r()) {
                    this.genreName_ = strB;
                }
                return strB;
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
            public AbstractC4890h getGenreNameBytes() {
                Object obj = this.genreName_;
                if (!(obj instanceof String)) {
                    return (AbstractC4890h) obj;
                }
                AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
                this.genreName_ = c0647hG;
                return c0647hG;
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
            public boolean getIsCompilation() {
                return this.isCompilation_;
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
            public String getPlaybackAuthorizationToken() {
                Object obj = this.playbackAuthorizationToken_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
                abstractC4890h.getClass();
                String strB = abstractC4890h.B(K.f55772a);
                if (abstractC4890h.r()) {
                    this.playbackAuthorizationToken_ = strB;
                }
                return strB;
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
            public AbstractC4890h getPlaybackAuthorizationTokenBytes() {
                Object obj = this.playbackAuthorizationToken_;
                if (!(obj instanceof String)) {
                    return (AbstractC4890h) obj;
                }
                AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
                this.playbackAuthorizationToken_ = c0647hG;
                return c0647hG;
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
            public long getStoreAdamID() {
                return this.storeAdamID_;
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
            public String getTitle() {
                Object obj = this.title_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
                abstractC4890h.getClass();
                String strB = abstractC4890h.B(K.f55772a);
                if (abstractC4890h.r()) {
                    this.title_ = strB;
                }
                return strB;
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
            public AbstractC4890h getTitleBytes() {
                Object obj = this.title_;
                if (!(obj instanceof String)) {
                    return (AbstractC4890h) obj;
                }
                AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
                this.title_ = c0647hG;
                return c0647hG;
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
            public int getTrackNumber() {
                return this.trackNumber_;
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
            public int getYear() {
                return this.year_;
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
            public boolean hasAlbumArtistName() {
                return (this.bitField0_ & 1) != 0;
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
            public boolean hasAlbumDiscCount() {
                return (this.bitField0_ & 64) != 0;
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
            public boolean hasAlbumName() {
                return (this.bitField0_ & 2) != 0;
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
            public boolean hasAlbumTrackCount() {
                return (this.bitField0_ & 32768) != 0;
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
            public boolean hasArtistName() {
                return (this.bitField0_ & 4) != 0;
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
            public boolean hasCloudID() {
                return (this.bitField0_ & C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0;
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
            public boolean hasComposerName() {
                return (this.bitField0_ & 8) != 0;
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
            public boolean hasContentType() {
                return (this.bitField0_ & 16) != 0;
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
            public boolean hasCopyrightText() {
                return (this.bitField0_ & 32) != 0;
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
            public boolean hasDiscNumber() {
                return (this.bitField0_ & 128) != 0;
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
            public boolean hasDuration() {
                return (this.bitField0_ & C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0;
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
            public boolean hasFileSize() {
                return (this.bitField0_ & 256) != 0;
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
            public boolean hasGenreName() {
                return (this.bitField0_ & 512) != 0;
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
            public boolean hasIsCompilation() {
                return (this.bitField0_ & 1024) != 0;
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
            public boolean hasPlaybackAuthorizationToken() {
                return (this.bitField0_ & 262144) != 0;
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
            public boolean hasStoreAdamID() {
                return (this.bitField0_ & C.ROLE_FLAG_EASY_TO_READ) != 0;
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
            public boolean hasTitle() {
                return (this.bitField0_ & 4096) != 0;
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
            public boolean hasTrackNumber() {
                return (this.bitField0_ & C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0;
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
            public boolean hasYear() {
                return (this.bitField0_ & 131072) != 0;
            }

            @Override // com.google.protobuf.I.b
            public I.f internalGetFieldAccessorTable() {
                I.f fVar = PlaybackQueueProto.internal_static_PlaybackQueue_RadioContentReference_LibraryItemContentReference_fieldAccessorTable;
                fVar.c(LibraryItemContentReference.class, Builder.class);
                return fVar;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public Builder setAlbumArtistName(String str) {
                str.getClass();
                this.albumArtistName_ = str;
                this.bitField0_ |= 1;
                onChanged();
                return this;
            }

            public Builder setAlbumArtistNameBytes(AbstractC4890h abstractC4890h) {
                abstractC4890h.getClass();
                this.albumArtistName_ = abstractC4890h;
                this.bitField0_ |= 1;
                onChanged();
                return this;
            }

            public Builder setAlbumDiscCount(int i10) {
                this.albumDiscCount_ = i10;
                this.bitField0_ |= 64;
                onChanged();
                return this;
            }

            public Builder setAlbumName(String str) {
                str.getClass();
                this.albumName_ = str;
                this.bitField0_ |= 2;
                onChanged();
                return this;
            }

            public Builder setAlbumNameBytes(AbstractC4890h abstractC4890h) {
                abstractC4890h.getClass();
                this.albumName_ = abstractC4890h;
                this.bitField0_ |= 2;
                onChanged();
                return this;
            }

            public Builder setAlbumTrackCount(int i10) {
                this.albumTrackCount_ = i10;
                this.bitField0_ |= 32768;
                onChanged();
                return this;
            }

            public Builder setArtistName(String str) {
                str.getClass();
                this.artistName_ = str;
                this.bitField0_ |= 4;
                onChanged();
                return this;
            }

            public Builder setArtistNameBytes(AbstractC4890h abstractC4890h) {
                abstractC4890h.getClass();
                this.artistName_ = abstractC4890h;
                this.bitField0_ |= 4;
                onChanged();
                return this;
            }

            public Builder setCloudID(long j10) {
                this.cloudID_ = j10;
                this.bitField0_ |= C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                onChanged();
                return this;
            }

            public Builder setComposerName(String str) {
                str.getClass();
                this.composerName_ = str;
                this.bitField0_ |= 8;
                onChanged();
                return this;
            }

            public Builder setComposerNameBytes(AbstractC4890h abstractC4890h) {
                abstractC4890h.getClass();
                this.composerName_ = abstractC4890h;
                this.bitField0_ |= 8;
                onChanged();
                return this;
            }

            public Builder setContentType(ContentType contentType) {
                contentType.getClass();
                this.bitField0_ |= 16;
                this.contentType_ = contentType.getNumber();
                onChanged();
                return this;
            }

            public Builder setCopyrightText(String str) {
                str.getClass();
                this.copyrightText_ = str;
                this.bitField0_ |= 32;
                onChanged();
                return this;
            }

            public Builder setCopyrightTextBytes(AbstractC4890h abstractC4890h) {
                abstractC4890h.getClass();
                this.copyrightText_ = abstractC4890h;
                this.bitField0_ |= 32;
                onChanged();
                return this;
            }

            public Builder setDiscNumber(int i10) {
                this.discNumber_ = i10;
                this.bitField0_ |= 128;
                onChanged();
                return this;
            }

            public Builder setDuration(double d10) {
                this.duration_ = d10;
                this.bitField0_ |= C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                onChanged();
                return this;
            }

            public Builder setFileSize(double d10) {
                this.fileSize_ = d10;
                this.bitField0_ |= 256;
                onChanged();
                return this;
            }

            public Builder setGenreName(String str) {
                str.getClass();
                this.genreName_ = str;
                this.bitField0_ |= 512;
                onChanged();
                return this;
            }

            public Builder setGenreNameBytes(AbstractC4890h abstractC4890h) {
                abstractC4890h.getClass();
                this.genreName_ = abstractC4890h;
                this.bitField0_ |= 512;
                onChanged();
                return this;
            }

            public Builder setIsCompilation(boolean z10) {
                this.isCompilation_ = z10;
                this.bitField0_ |= 1024;
                onChanged();
                return this;
            }

            public Builder setPlaybackAuthorizationToken(String str) {
                str.getClass();
                this.playbackAuthorizationToken_ = str;
                this.bitField0_ |= 262144;
                onChanged();
                return this;
            }

            public Builder setPlaybackAuthorizationTokenBytes(AbstractC4890h abstractC4890h) {
                abstractC4890h.getClass();
                this.playbackAuthorizationToken_ = abstractC4890h;
                this.bitField0_ |= 262144;
                onChanged();
                return this;
            }

            public Builder setStoreAdamID(long j10) {
                this.storeAdamID_ = j10;
                this.bitField0_ |= C.ROLE_FLAG_EASY_TO_READ;
                onChanged();
                return this;
            }

            public Builder setTitle(String str) {
                str.getClass();
                this.title_ = str;
                this.bitField0_ |= 4096;
                onChanged();
                return this;
            }

            public Builder setTitleBytes(AbstractC4890h abstractC4890h) {
                abstractC4890h.getClass();
                this.title_ = abstractC4890h;
                this.bitField0_ |= 4096;
                onChanged();
                return this;
            }

            public Builder setTrackNumber(int i10) {
                this.trackNumber_ = i10;
                this.bitField0_ |= C.DEFAULT_BUFFER_SEGMENT_SIZE;
                onChanged();
                return this;
            }

            public Builder setYear(int i10) {
                this.year_ = i10;
                this.bitField0_ |= 131072;
                onChanged();
                return this;
            }

            public /* synthetic */ Builder(I.c cVar, int i10) {
                this(cVar);
            }

            private Builder() {
                this.albumArtistName_ = "";
                this.albumName_ = "";
                this.artistName_ = "";
                this.composerName_ = "";
                this.contentType_ = 0;
                this.copyrightText_ = "";
                this.genreName_ = "";
                this.title_ = "";
                this.playbackAuthorizationToken_ = "";
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public Builder addRepeatedField(C4908q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
            public LibraryItemContentReference build() {
                LibraryItemContentReference libraryItemContentReferenceBuildPartial = buildPartial();
                if (libraryItemContentReferenceBuildPartial.isInitialized()) {
                    return libraryItemContentReferenceBuildPartial;
                }
                throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) libraryItemContentReferenceBuildPartial);
            }

            @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
            public LibraryItemContentReference buildPartial() {
                LibraryItemContentReference libraryItemContentReference = new LibraryItemContentReference(this);
                if (this.bitField0_ != 0) {
                    buildPartial0(libraryItemContentReference);
                }
                onBuilt();
                return libraryItemContentReference;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public Builder clearField(C4908q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public LibraryItemContentReference getDefaultInstanceForType() {
                return LibraryItemContentReference.getDefaultInstance();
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
                this.albumArtistName_ = "";
                this.albumName_ = "";
                this.artistName_ = "";
                this.composerName_ = "";
                this.contentType_ = 0;
                this.copyrightText_ = "";
                this.albumDiscCount_ = 0;
                this.discNumber_ = 0;
                this.fileSize_ = 0.0d;
                this.genreName_ = "";
                this.isCompilation_ = false;
                this.duration_ = 0.0d;
                this.title_ = "";
                this.storeAdamID_ = 0L;
                this.cloudID_ = 0L;
                this.albumTrackCount_ = 0;
                this.trackNumber_ = 0;
                this.year_ = 0;
                this.playbackAuthorizationToken_ = "";
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public Builder mo29clone() {
                return (Builder) super.mo29clone();
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
            public Builder mergeFrom(InterfaceC4883d0 interfaceC4883d0) {
                if (interfaceC4883d0 instanceof LibraryItemContentReference) {
                    return mergeFrom((LibraryItemContentReference) interfaceC4883d0);
                }
                super.mergeFrom(interfaceC4883d0);
                return this;
            }

            public Builder mergeFrom(LibraryItemContentReference libraryItemContentReference) {
                if (libraryItemContentReference == LibraryItemContentReference.getDefaultInstance()) {
                    return this;
                }
                if (libraryItemContentReference.hasAlbumArtistName()) {
                    this.albumArtistName_ = libraryItemContentReference.albumArtistName_;
                    this.bitField0_ |= 1;
                    onChanged();
                }
                if (libraryItemContentReference.hasAlbumName()) {
                    this.albumName_ = libraryItemContentReference.albumName_;
                    this.bitField0_ |= 2;
                    onChanged();
                }
                if (libraryItemContentReference.hasArtistName()) {
                    this.artistName_ = libraryItemContentReference.artistName_;
                    this.bitField0_ |= 4;
                    onChanged();
                }
                if (libraryItemContentReference.hasComposerName()) {
                    this.composerName_ = libraryItemContentReference.composerName_;
                    this.bitField0_ |= 8;
                    onChanged();
                }
                if (libraryItemContentReference.hasContentType()) {
                    setContentType(libraryItemContentReference.getContentType());
                }
                if (libraryItemContentReference.hasCopyrightText()) {
                    this.copyrightText_ = libraryItemContentReference.copyrightText_;
                    this.bitField0_ |= 32;
                    onChanged();
                }
                if (libraryItemContentReference.hasAlbumDiscCount()) {
                    setAlbumDiscCount(libraryItemContentReference.getAlbumDiscCount());
                }
                if (libraryItemContentReference.hasDiscNumber()) {
                    setDiscNumber(libraryItemContentReference.getDiscNumber());
                }
                if (libraryItemContentReference.hasFileSize()) {
                    setFileSize(libraryItemContentReference.getFileSize());
                }
                if (libraryItemContentReference.hasGenreName()) {
                    this.genreName_ = libraryItemContentReference.genreName_;
                    this.bitField0_ |= 512;
                    onChanged();
                }
                if (libraryItemContentReference.hasIsCompilation()) {
                    setIsCompilation(libraryItemContentReference.getIsCompilation());
                }
                if (libraryItemContentReference.hasDuration()) {
                    setDuration(libraryItemContentReference.getDuration());
                }
                if (libraryItemContentReference.hasTitle()) {
                    this.title_ = libraryItemContentReference.title_;
                    this.bitField0_ |= 4096;
                    onChanged();
                }
                if (libraryItemContentReference.hasStoreAdamID()) {
                    setStoreAdamID(libraryItemContentReference.getStoreAdamID());
                }
                if (libraryItemContentReference.hasCloudID()) {
                    setCloudID(libraryItemContentReference.getCloudID());
                }
                if (libraryItemContentReference.hasAlbumTrackCount()) {
                    setAlbumTrackCount(libraryItemContentReference.getAlbumTrackCount());
                }
                if (libraryItemContentReference.hasTrackNumber()) {
                    setTrackNumber(libraryItemContentReference.getTrackNumber());
                }
                if (libraryItemContentReference.hasYear()) {
                    setYear(libraryItemContentReference.getYear());
                }
                if (libraryItemContentReference.hasPlaybackAuthorizationToken()) {
                    this.playbackAuthorizationToken_ = libraryItemContentReference.playbackAuthorizationToken_;
                    this.bitField0_ |= 262144;
                    onChanged();
                }
                mo30mergeUnknownFields(libraryItemContentReference.getUnknownFields());
                onChanged();
                return this;
            }

            private Builder(I.c cVar) {
                super(cVar);
                this.albumArtistName_ = "";
                this.albumName_ = "";
                this.artistName_ = "";
                this.composerName_ = "";
                this.contentType_ = 0;
                this.copyrightText_ = "";
                this.genreName_ = "";
                this.title_ = "";
                this.playbackAuthorizationToken_ = "";
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
            public Builder mergeFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
                c4919x.getClass();
                boolean z10 = false;
                while (!z10) {
                    try {
                        try {
                            int iF = abstractC4892i.F();
                            switch (iF) {
                                case 0:
                                    break;
                                case 10:
                                    this.albumArtistName_ = abstractC4892i.m();
                                    this.bitField0_ |= 1;
                                    continue;
                                case 18:
                                    this.albumName_ = abstractC4892i.m();
                                    this.bitField0_ |= 2;
                                    continue;
                                case 26:
                                    this.artistName_ = abstractC4892i.m();
                                    this.bitField0_ |= 4;
                                    continue;
                                case 34:
                                    this.composerName_ = abstractC4892i.m();
                                    this.bitField0_ |= 8;
                                    continue;
                                case 40:
                                    int iO = abstractC4892i.o();
                                    if (ContentType.forNumber(iO) == null) {
                                        mergeUnknownVarintField(5, iO);
                                    } else {
                                        this.contentType_ = iO;
                                        this.bitField0_ |= 16;
                                        continue;
                                    }
                                    break;
                                case 50:
                                    this.copyrightText_ = abstractC4892i.m();
                                    this.bitField0_ |= 32;
                                    continue;
                                case 56:
                                    this.albumDiscCount_ = abstractC4892i.t();
                                    this.bitField0_ |= 64;
                                    continue;
                                case 64:
                                    this.discNumber_ = abstractC4892i.t();
                                    this.bitField0_ |= 128;
                                    continue;
                                case 73:
                                    this.fileSize_ = abstractC4892i.n();
                                    this.bitField0_ |= 256;
                                    continue;
                                case 82:
                                    this.genreName_ = abstractC4892i.m();
                                    this.bitField0_ |= 512;
                                    continue;
                                case 88:
                                    this.isCompilation_ = abstractC4892i.l();
                                    this.bitField0_ |= 1024;
                                    continue;
                                case 97:
                                    this.duration_ = abstractC4892i.n();
                                    this.bitField0_ |= C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                                    continue;
                                case 106:
                                    this.title_ = abstractC4892i.m();
                                    this.bitField0_ |= 4096;
                                    continue;
                                case 112:
                                    this.storeAdamID_ = abstractC4892i.u();
                                    this.bitField0_ |= C.ROLE_FLAG_EASY_TO_READ;
                                    continue;
                                case 128:
                                    this.cloudID_ = abstractC4892i.u();
                                    this.bitField0_ |= C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                                    continue;
                                case BR.explanation /* 136 */:
                                    this.albumTrackCount_ = abstractC4892i.t();
                                    this.bitField0_ |= 32768;
                                    continue;
                                case 144:
                                    this.trackNumber_ = abstractC4892i.t();
                                    this.bitField0_ |= C.DEFAULT_BUFFER_SEGMENT_SIZE;
                                    continue;
                                case BR.genre /* 152 */:
                                    this.year_ = abstractC4892i.t();
                                    this.bitField0_ |= 131072;
                                    continue;
                                case BR.heroArtwork /* 162 */:
                                    this.playbackAuthorizationToken_ = abstractC4892i.m();
                                    this.bitField0_ |= 262144;
                                    continue;
                                default:
                                    if (!super.parseUnknownField(abstractC4892i, c4919x, iF)) {
                                        break;
                                    }
                                    break;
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

        public /* synthetic */ LibraryItemContentReference(Builder builder) {
            this((I.b<?>) builder);
        }

        public static LibraryItemContentReference getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final C4908q.b getDescriptor() {
            return PlaybackQueueProto.internal_static_PlaybackQueue_RadioContentReference_LibraryItemContentReference_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static LibraryItemContentReference parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (LibraryItemContentReference) I.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static LibraryItemContentReference parseFrom(ByteBuffer byteBuffer) throws L {
            return PARSER.parseFrom(byteBuffer);
        }

        public static InterfaceC4912s0<LibraryItemContentReference> parser() {
            return PARSER;
        }

        @Override // com.google.protobuf.AbstractC4876a
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof LibraryItemContentReference)) {
                return super.equals(obj);
            }
            LibraryItemContentReference libraryItemContentReference = (LibraryItemContentReference) obj;
            if (hasAlbumArtistName() != libraryItemContentReference.hasAlbumArtistName()) {
                return false;
            }
            if ((hasAlbumArtistName() && !getAlbumArtistName().equals(libraryItemContentReference.getAlbumArtistName())) || hasAlbumName() != libraryItemContentReference.hasAlbumName()) {
                return false;
            }
            if ((hasAlbumName() && !getAlbumName().equals(libraryItemContentReference.getAlbumName())) || hasArtistName() != libraryItemContentReference.hasArtistName()) {
                return false;
            }
            if ((hasArtistName() && !getArtistName().equals(libraryItemContentReference.getArtistName())) || hasComposerName() != libraryItemContentReference.hasComposerName()) {
                return false;
            }
            if ((hasComposerName() && !getComposerName().equals(libraryItemContentReference.getComposerName())) || hasContentType() != libraryItemContentReference.hasContentType()) {
                return false;
            }
            if ((hasContentType() && this.contentType_ != libraryItemContentReference.contentType_) || hasCopyrightText() != libraryItemContentReference.hasCopyrightText()) {
                return false;
            }
            if ((hasCopyrightText() && !getCopyrightText().equals(libraryItemContentReference.getCopyrightText())) || hasAlbumDiscCount() != libraryItemContentReference.hasAlbumDiscCount()) {
                return false;
            }
            if ((hasAlbumDiscCount() && getAlbumDiscCount() != libraryItemContentReference.getAlbumDiscCount()) || hasDiscNumber() != libraryItemContentReference.hasDiscNumber()) {
                return false;
            }
            if ((hasDiscNumber() && getDiscNumber() != libraryItemContentReference.getDiscNumber()) || hasFileSize() != libraryItemContentReference.hasFileSize()) {
                return false;
            }
            if ((hasFileSize() && Double.doubleToLongBits(getFileSize()) != Double.doubleToLongBits(libraryItemContentReference.getFileSize())) || hasGenreName() != libraryItemContentReference.hasGenreName()) {
                return false;
            }
            if ((hasGenreName() && !getGenreName().equals(libraryItemContentReference.getGenreName())) || hasIsCompilation() != libraryItemContentReference.hasIsCompilation()) {
                return false;
            }
            if ((hasIsCompilation() && getIsCompilation() != libraryItemContentReference.getIsCompilation()) || hasDuration() != libraryItemContentReference.hasDuration()) {
                return false;
            }
            if ((hasDuration() && Double.doubleToLongBits(getDuration()) != Double.doubleToLongBits(libraryItemContentReference.getDuration())) || hasTitle() != libraryItemContentReference.hasTitle()) {
                return false;
            }
            if ((hasTitle() && !getTitle().equals(libraryItemContentReference.getTitle())) || hasStoreAdamID() != libraryItemContentReference.hasStoreAdamID()) {
                return false;
            }
            if ((hasStoreAdamID() && getStoreAdamID() != libraryItemContentReference.getStoreAdamID()) || hasCloudID() != libraryItemContentReference.hasCloudID()) {
                return false;
            }
            if ((hasCloudID() && getCloudID() != libraryItemContentReference.getCloudID()) || hasAlbumTrackCount() != libraryItemContentReference.hasAlbumTrackCount()) {
                return false;
            }
            if ((hasAlbumTrackCount() && getAlbumTrackCount() != libraryItemContentReference.getAlbumTrackCount()) || hasTrackNumber() != libraryItemContentReference.hasTrackNumber()) {
                return false;
            }
            if ((hasTrackNumber() && getTrackNumber() != libraryItemContentReference.getTrackNumber()) || hasYear() != libraryItemContentReference.hasYear()) {
                return false;
            }
            if ((!hasYear() || getYear() == libraryItemContentReference.getYear()) && hasPlaybackAuthorizationToken() == libraryItemContentReference.hasPlaybackAuthorizationToken()) {
                return (!hasPlaybackAuthorizationToken() || getPlaybackAuthorizationToken().equals(libraryItemContentReference.getPlaybackAuthorizationToken())) && getUnknownFields().equals(libraryItemContentReference.getUnknownFields());
            }
            return false;
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
        public String getAlbumArtistName() {
            Object obj = this.albumArtistName_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.albumArtistName_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
        public AbstractC4890h getAlbumArtistNameBytes() {
            Object obj = this.albumArtistName_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.albumArtistName_ = c0647hG;
            return c0647hG;
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
        public int getAlbumDiscCount() {
            return this.albumDiscCount_;
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
        public String getAlbumName() {
            Object obj = this.albumName_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.albumName_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
        public AbstractC4890h getAlbumNameBytes() {
            Object obj = this.albumName_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.albumName_ = c0647hG;
            return c0647hG;
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
        public int getAlbumTrackCount() {
            return this.albumTrackCount_;
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
        public String getArtistName() {
            Object obj = this.artistName_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.artistName_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
        public AbstractC4890h getArtistNameBytes() {
            Object obj = this.artistName_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.artistName_ = c0647hG;
            return c0647hG;
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
        public long getCloudID() {
            return this.cloudID_;
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
        public String getComposerName() {
            Object obj = this.composerName_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.composerName_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
        public AbstractC4890h getComposerNameBytes() {
            Object obj = this.composerName_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.composerName_ = c0647hG;
            return c0647hG;
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
        public ContentType getContentType() {
            ContentType contentTypeForNumber = ContentType.forNumber(this.contentType_);
            return contentTypeForNumber == null ? ContentType.UNKNOWN : contentTypeForNumber;
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
        public String getCopyrightText() {
            Object obj = this.copyrightText_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.copyrightText_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
        public AbstractC4890h getCopyrightTextBytes() {
            Object obj = this.copyrightText_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.copyrightText_ = c0647hG;
            return c0647hG;
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
        public int getDiscNumber() {
            return this.discNumber_;
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
        public double getDuration() {
            return this.duration_;
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
        public double getFileSize() {
            return this.fileSize_;
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
        public String getGenreName() {
            Object obj = this.genreName_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.genreName_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
        public AbstractC4890h getGenreNameBytes() {
            Object obj = this.genreName_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.genreName_ = c0647hG;
            return c0647hG;
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
        public boolean getIsCompilation() {
            return this.isCompilation_;
        }

        @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
        public InterfaceC4912s0<LibraryItemContentReference> getParserForType() {
            return PARSER;
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
        public String getPlaybackAuthorizationToken() {
            Object obj = this.playbackAuthorizationToken_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.playbackAuthorizationToken_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
        public AbstractC4890h getPlaybackAuthorizationTokenBytes() {
            Object obj = this.playbackAuthorizationToken_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.playbackAuthorizationToken_ = c0647hG;
            return c0647hG;
        }

        @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
        public int getSerializedSize() {
            int i10 = this.memoizedSize;
            if (i10 != -1) {
                return i10;
            }
            int iComputeStringSize = (this.bitField0_ & 1) != 0 ? I.computeStringSize(1, this.albumArtistName_) : 0;
            if ((this.bitField0_ & 2) != 0) {
                iComputeStringSize += I.computeStringSize(2, this.albumName_);
            }
            if ((this.bitField0_ & 4) != 0) {
                iComputeStringSize += I.computeStringSize(3, this.artistName_);
            }
            if ((this.bitField0_ & 8) != 0) {
                iComputeStringSize += I.computeStringSize(4, this.composerName_);
            }
            if ((this.bitField0_ & 16) != 0) {
                iComputeStringSize += AbstractC4896k.f(5, this.contentType_);
            }
            if ((this.bitField0_ & 32) != 0) {
                iComputeStringSize += I.computeStringSize(6, this.copyrightText_);
            }
            if ((this.bitField0_ & 64) != 0) {
                iComputeStringSize += AbstractC4896k.k(7, this.albumDiscCount_);
            }
            if ((this.bitField0_ & 128) != 0) {
                iComputeStringSize += AbstractC4896k.k(8, this.discNumber_);
            }
            if ((this.bitField0_ & 256) != 0) {
                iComputeStringSize += AbstractC4896k.e(9);
            }
            if ((this.bitField0_ & 512) != 0) {
                iComputeStringSize += I.computeStringSize(10, this.genreName_);
            }
            if ((this.bitField0_ & 1024) != 0) {
                iComputeStringSize += AbstractC4896k.b(11);
            }
            if ((this.bitField0_ & C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0) {
                iComputeStringSize += AbstractC4896k.e(12);
            }
            if ((this.bitField0_ & 4096) != 0) {
                iComputeStringSize += I.computeStringSize(13, this.title_);
            }
            if ((this.bitField0_ & C.ROLE_FLAG_EASY_TO_READ) != 0) {
                iComputeStringSize += AbstractC4896k.m(14, this.storeAdamID_);
            }
            if ((this.bitField0_ & C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
                iComputeStringSize += AbstractC4896k.m(16, this.cloudID_);
            }
            if ((this.bitField0_ & 32768) != 0) {
                iComputeStringSize += AbstractC4896k.k(17, this.albumTrackCount_);
            }
            if ((this.bitField0_ & C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0) {
                iComputeStringSize += AbstractC4896k.k(18, this.trackNumber_);
            }
            if ((this.bitField0_ & 131072) != 0) {
                iComputeStringSize += AbstractC4896k.k(19, this.year_);
            }
            if ((this.bitField0_ & 262144) != 0) {
                iComputeStringSize += I.computeStringSize(20, this.playbackAuthorizationToken_);
            }
            int serializedSize = getUnknownFields().getSerializedSize() + iComputeStringSize;
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
        public long getStoreAdamID() {
            return this.storeAdamID_;
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
        public String getTitle() {
            Object obj = this.title_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.title_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
        public AbstractC4890h getTitleBytes() {
            Object obj = this.title_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.title_ = c0647hG;
            return c0647hG;
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
        public int getTrackNumber() {
            return this.trackNumber_;
        }

        @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final M0 getUnknownFields() {
            return this.unknownFields;
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
        public int getYear() {
            return this.year_;
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
        public boolean hasAlbumArtistName() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
        public boolean hasAlbumDiscCount() {
            return (this.bitField0_ & 64) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
        public boolean hasAlbumName() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
        public boolean hasAlbumTrackCount() {
            return (this.bitField0_ & 32768) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
        public boolean hasArtistName() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
        public boolean hasCloudID() {
            return (this.bitField0_ & C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
        public boolean hasComposerName() {
            return (this.bitField0_ & 8) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
        public boolean hasContentType() {
            return (this.bitField0_ & 16) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
        public boolean hasCopyrightText() {
            return (this.bitField0_ & 32) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
        public boolean hasDiscNumber() {
            return (this.bitField0_ & 128) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
        public boolean hasDuration() {
            return (this.bitField0_ & C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
        public boolean hasFileSize() {
            return (this.bitField0_ & 256) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
        public boolean hasGenreName() {
            return (this.bitField0_ & 512) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
        public boolean hasIsCompilation() {
            return (this.bitField0_ & 1024) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
        public boolean hasPlaybackAuthorizationToken() {
            return (this.bitField0_ & 262144) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
        public boolean hasStoreAdamID() {
            return (this.bitField0_ & C.ROLE_FLAG_EASY_TO_READ) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
        public boolean hasTitle() {
            return (this.bitField0_ & 4096) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
        public boolean hasTrackNumber() {
            return (this.bitField0_ & C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReferenceOrBuilder
        public boolean hasYear() {
            return (this.bitField0_ & 131072) != 0;
        }

        @Override // com.google.protobuf.AbstractC4876a
        public int hashCode() {
            int i10 = this.memoizedHashCode;
            if (i10 != 0) {
                return i10;
            }
            int iHashCode = getDescriptor().hashCode() + 779;
            if (hasAlbumArtistName()) {
                iHashCode = b.a(iHashCode, 37, 1, 53) + getAlbumArtistName().hashCode();
            }
            if (hasAlbumName()) {
                iHashCode = b.a(iHashCode, 37, 2, 53) + getAlbumName().hashCode();
            }
            if (hasArtistName()) {
                iHashCode = b.a(iHashCode, 37, 3, 53) + getArtistName().hashCode();
            }
            if (hasComposerName()) {
                iHashCode = b.a(iHashCode, 37, 4, 53) + getComposerName().hashCode();
            }
            if (hasContentType()) {
                iHashCode = b.a(iHashCode, 37, 5, 53) + this.contentType_;
            }
            if (hasCopyrightText()) {
                iHashCode = b.a(iHashCode, 37, 6, 53) + getCopyrightText().hashCode();
            }
            if (hasAlbumDiscCount()) {
                iHashCode = b.a(iHashCode, 37, 7, 53) + getAlbumDiscCount();
            }
            if (hasDiscNumber()) {
                iHashCode = b.a(iHashCode, 37, 8, 53) + getDiscNumber();
            }
            if (hasFileSize()) {
                iHashCode = b.a(iHashCode, 37, 9, 53) + K.c(Double.doubleToLongBits(getFileSize()));
            }
            if (hasGenreName()) {
                iHashCode = b.a(iHashCode, 37, 10, 53) + getGenreName().hashCode();
            }
            if (hasIsCompilation()) {
                iHashCode = b.a(iHashCode, 37, 11, 53) + K.b(getIsCompilation());
            }
            if (hasDuration()) {
                iHashCode = b.a(iHashCode, 37, 12, 53) + K.c(Double.doubleToLongBits(getDuration()));
            }
            if (hasTitle()) {
                iHashCode = b.a(iHashCode, 37, 13, 53) + getTitle().hashCode();
            }
            if (hasStoreAdamID()) {
                iHashCode = b.a(iHashCode, 37, 14, 53) + K.c(getStoreAdamID());
            }
            if (hasCloudID()) {
                iHashCode = b.a(iHashCode, 37, 16, 53) + K.c(getCloudID());
            }
            if (hasAlbumTrackCount()) {
                iHashCode = b.a(iHashCode, 37, 17, 53) + getAlbumTrackCount();
            }
            if (hasTrackNumber()) {
                iHashCode = b.a(iHashCode, 37, 18, 53) + getTrackNumber();
            }
            if (hasYear()) {
                iHashCode = b.a(iHashCode, 37, 19, 53) + getYear();
            }
            if (hasPlaybackAuthorizationToken()) {
                iHashCode = b.a(iHashCode, 37, 20, 53) + getPlaybackAuthorizationToken().hashCode();
            }
            int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.google.protobuf.I
        public I.f internalGetFieldAccessorTable() {
            I.f fVar = PlaybackQueueProto.internal_static_PlaybackQueue_RadioContentReference_LibraryItemContentReference_fieldAccessorTable;
            fVar.c(LibraryItemContentReference.class, Builder.class);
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
            return new LibraryItemContentReference();
        }

        @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
        public void writeTo(AbstractC4896k abstractC4896k) throws IOException {
            if ((this.bitField0_ & 1) != 0) {
                I.writeString(abstractC4896k, 1, this.albumArtistName_);
            }
            if ((this.bitField0_ & 2) != 0) {
                I.writeString(abstractC4896k, 2, this.albumName_);
            }
            if ((this.bitField0_ & 4) != 0) {
                I.writeString(abstractC4896k, 3, this.artistName_);
            }
            if ((this.bitField0_ & 8) != 0) {
                I.writeString(abstractC4896k, 4, this.composerName_);
            }
            if ((this.bitField0_ & 16) != 0) {
                abstractC4896k.H(5, this.contentType_);
            }
            if ((this.bitField0_ & 32) != 0) {
                I.writeString(abstractC4896k, 6, this.copyrightText_);
            }
            if ((this.bitField0_ & 64) != 0) {
                abstractC4896k.H(7, this.albumDiscCount_);
            }
            if ((this.bitField0_ & 128) != 0) {
                abstractC4896k.H(8, this.discNumber_);
            }
            if ((this.bitField0_ & 256) != 0) {
                abstractC4896k.B(9, this.fileSize_);
            }
            if ((this.bitField0_ & 512) != 0) {
                I.writeString(abstractC4896k, 10, this.genreName_);
            }
            if ((this.bitField0_ & 1024) != 0) {
                abstractC4896k.x(11, this.isCompilation_);
            }
            if ((this.bitField0_ & C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0) {
                abstractC4896k.B(12, this.duration_);
            }
            if ((this.bitField0_ & 4096) != 0) {
                I.writeString(abstractC4896k, 13, this.title_);
            }
            if ((this.bitField0_ & C.ROLE_FLAG_EASY_TO_READ) != 0) {
                abstractC4896k.T(14, this.storeAdamID_);
            }
            if ((this.bitField0_ & C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
                abstractC4896k.T(16, this.cloudID_);
            }
            if ((this.bitField0_ & 32768) != 0) {
                abstractC4896k.H(17, this.albumTrackCount_);
            }
            if ((this.bitField0_ & C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0) {
                abstractC4896k.H(18, this.trackNumber_);
            }
            if ((this.bitField0_ & 131072) != 0) {
                abstractC4896k.H(19, this.year_);
            }
            if ((this.bitField0_ & 262144) != 0) {
                I.writeString(abstractC4896k, 20, this.playbackAuthorizationToken_);
            }
            getUnknownFields().writeTo(abstractC4896k);
        }

        private LibraryItemContentReference(I.b<?> bVar) {
            super(bVar);
            this.albumArtistName_ = "";
            this.albumName_ = "";
            this.artistName_ = "";
            this.composerName_ = "";
            this.contentType_ = 0;
            this.copyrightText_ = "";
            this.albumDiscCount_ = 0;
            this.discNumber_ = 0;
            this.fileSize_ = 0.0d;
            this.genreName_ = "";
            this.isCompilation_ = false;
            this.duration_ = 0.0d;
            this.title_ = "";
            this.storeAdamID_ = 0L;
            this.cloudID_ = 0L;
            this.albumTrackCount_ = 0;
            this.trackNumber_ = 0;
            this.year_ = 0;
            this.playbackAuthorizationToken_ = "";
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(LibraryItemContentReference libraryItemContentReference) {
            return DEFAULT_INSTANCE.toBuilder().mergeFrom(libraryItemContentReference);
        }

        public static LibraryItemContentReference parseFrom(ByteBuffer byteBuffer, C4919x c4919x) throws L {
            return PARSER.parseFrom(byteBuffer, c4919x);
        }

        public static LibraryItemContentReference parseDelimitedFrom(InputStream inputStream, C4919x c4919x) throws IOException {
            return (LibraryItemContentReference) I.parseDelimitedWithIOException(PARSER, inputStream, c4919x);
        }

        public static LibraryItemContentReference parseFrom(AbstractC4890h abstractC4890h) throws L {
            return PARSER.parseFrom(abstractC4890h);
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public LibraryItemContentReference getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
        public Builder toBuilder() {
            int i10 = 0;
            return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
        }

        public static LibraryItemContentReference parseFrom(AbstractC4890h abstractC4890h, C4919x c4919x) throws L {
            return PARSER.parseFrom(abstractC4890h, c4919x);
        }

        @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
        public Builder newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: compiled from: MusicApp */
        public enum ContentType implements K.c {
            UNKNOWN(0),
            SONG(1),
            MUSIC_VIDEO(2),
            UPLOADED_AUDIO(3),
            UPLOADED_VIDEO(4);

            public static final int MUSIC_VIDEO_VALUE = 2;
            public static final int SONG_VALUE = 1;
            public static final int UNKNOWN_VALUE = 0;
            public static final int UPLOADED_AUDIO_VALUE = 3;
            public static final int UPLOADED_VIDEO_VALUE = 4;
            private final int value;
            private static final K.d<ContentType> internalValueMap = new K.d<ContentType>() { // from class: com.apple.android.music.remoteclient.generated.RadioContentReference.LibraryItemContentReference.ContentType.1
                /* JADX INFO: renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
                public ContentType m108findValueByNumber(int i10) {
                    return ContentType.forNumber(i10);
                }
            };
            private static final ContentType[] VALUES = values();

            ContentType(int i10) {
                this.value = i10;
            }

            public static ContentType forNumber(int i10) {
                if (i10 == 0) {
                    return UNKNOWN;
                }
                if (i10 == 1) {
                    return SONG;
                }
                if (i10 == 2) {
                    return MUSIC_VIDEO;
                }
                if (i10 == 3) {
                    return UPLOADED_AUDIO;
                }
                if (i10 != 4) {
                    return null;
                }
                return UPLOADED_VIDEO;
            }

            public static final C4908q.e getDescriptor() {
                return LibraryItemContentReference.getDescriptor().r().get(0);
            }

            public static K.d<ContentType> internalGetValueMap() {
                return internalValueMap;
            }

            public static ContentType valueOf(C4908q.f fVar) {
                if (fVar.f56416d == getDescriptor()) {
                    return VALUES[fVar.f56413a];
                }
                throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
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
            public static ContentType valueOf(int i10) {
                return forNumber(i10);
            }
        }

        public static LibraryItemContentReference parseFrom(byte[] bArr) throws L {
            return PARSER.parseFrom(bArr);
        }

        @Override // com.google.protobuf.I
        public Builder newBuilderForType(I.c cVar) {
            return new Builder(cVar, 0);
        }

        public static LibraryItemContentReference parseFrom(byte[] bArr, C4919x c4919x) throws L {
            return PARSER.parseFrom(bArr, c4919x);
        }

        public static LibraryItemContentReference parseFrom(InputStream inputStream) throws IOException {
            return (LibraryItemContentReference) I.parseWithIOException(PARSER, inputStream);
        }

        public static LibraryItemContentReference parseFrom(InputStream inputStream, C4919x c4919x) throws IOException {
            return (LibraryItemContentReference) I.parseWithIOException(PARSER, inputStream, c4919x);
        }

        public static LibraryItemContentReference parseFrom(AbstractC4892i abstractC4892i) throws IOException {
            return (LibraryItemContentReference) I.parseWithIOException(PARSER, abstractC4892i);
        }

        public static LibraryItemContentReference parseFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
            return (LibraryItemContentReference) I.parseWithIOException(PARSER, abstractC4892i, c4919x);
        }

        private LibraryItemContentReference() {
            this.albumArtistName_ = "";
            this.albumName_ = "";
            this.artistName_ = "";
            this.composerName_ = "";
            this.contentType_ = 0;
            this.copyrightText_ = "";
            this.albumDiscCount_ = 0;
            this.discNumber_ = 0;
            this.fileSize_ = 0.0d;
            this.genreName_ = "";
            this.isCompilation_ = false;
            this.duration_ = 0.0d;
            this.title_ = "";
            this.storeAdamID_ = 0L;
            this.cloudID_ = 0L;
            this.albumTrackCount_ = 0;
            this.trackNumber_ = 0;
            this.year_ = 0;
            this.playbackAuthorizationToken_ = "";
            this.memoizedIsInitialized = (byte) -1;
            this.albumArtistName_ = "";
            this.albumName_ = "";
            this.artistName_ = "";
            this.composerName_ = "";
            this.contentType_ = 0;
            this.copyrightText_ = "";
            this.genreName_ = "";
            this.title_ = "";
            this.playbackAuthorizationToken_ = "";
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface LibraryItemContentReferenceOrBuilder extends InterfaceC4895j0 {
        /* synthetic */ List findInitializationErrors();

        String getAlbumArtistName();

        AbstractC4890h getAlbumArtistNameBytes();

        int getAlbumDiscCount();

        String getAlbumName();

        AbstractC4890h getAlbumNameBytes();

        int getAlbumTrackCount();

        @Override // com.google.protobuf.InterfaceC4895j0
        /* synthetic */ Map getAllFields();

        String getArtistName();

        AbstractC4890h getArtistNameBytes();

        long getCloudID();

        String getComposerName();

        AbstractC4890h getComposerNameBytes();

        LibraryItemContentReference.ContentType getContentType();

        String getCopyrightText();

        AbstractC4890h getCopyrightTextBytes();

        @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ InterfaceC4883d0 getDefaultInstanceForType();

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ InterfaceC4889g0 getDefaultInstanceForType();

        @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ C4908q.b getDescriptorForType();

        int getDiscNumber();

        double getDuration();

        @Override // com.google.protobuf.InterfaceC4895j0
        /* synthetic */ Object getField(C4908q.g gVar);

        double getFileSize();

        String getGenreName();

        AbstractC4890h getGenreNameBytes();

        /* synthetic */ String getInitializationErrorString();

        boolean getIsCompilation();

        /* synthetic */ C4908q.g getOneofFieldDescriptor(C4908q.k kVar);

        String getPlaybackAuthorizationToken();

        AbstractC4890h getPlaybackAuthorizationTokenBytes();

        /* synthetic */ Object getRepeatedField(C4908q.g gVar, int i10);

        /* synthetic */ int getRepeatedFieldCount(C4908q.g gVar);

        long getStoreAdamID();

        String getTitle();

        AbstractC4890h getTitleBytes();

        int getTrackNumber();

        @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ M0 getUnknownFields();

        int getYear();

        boolean hasAlbumArtistName();

        boolean hasAlbumDiscCount();

        boolean hasAlbumName();

        boolean hasAlbumTrackCount();

        boolean hasArtistName();

        boolean hasCloudID();

        boolean hasComposerName();

        boolean hasContentType();

        boolean hasCopyrightText();

        boolean hasDiscNumber();

        boolean hasDuration();

        @Override // com.google.protobuf.InterfaceC4895j0
        /* synthetic */ boolean hasField(C4908q.g gVar);

        boolean hasFileSize();

        boolean hasGenreName();

        boolean hasIsCompilation();

        /* synthetic */ boolean hasOneof(C4908q.k kVar);

        boolean hasPlaybackAuthorizationToken();

        boolean hasStoreAdamID();

        boolean hasTitle();

        boolean hasTrackNumber();

        boolean hasYear();

        @Override // com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ boolean isInitialized();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class StoreContentReference extends I implements StoreContentReferenceOrBuilder {
        private static final StoreContentReference DEFAULT_INSTANCE = new StoreContentReference();

        @Deprecated
        public static final InterfaceC4912s0<StoreContentReference> PARSER = new AbstractC4880c<StoreContentReference>() { // from class: com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReference.1
            @Override // com.google.protobuf.InterfaceC4912s0
            public StoreContentReference parsePartialFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws L {
                Builder builderNewBuilder = StoreContentReference.newBuilder();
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
        public static final int STOREADAMID_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private int bitField0_;
        private byte memoizedIsInitialized;
        private long storeAdamID_;

        /* JADX INFO: compiled from: MusicApp */
        public static final class Builder extends I.b<Builder> implements StoreContentReferenceOrBuilder {
            private int bitField0_;
            private long storeAdamID_;

            public /* synthetic */ Builder(int i10) {
                this();
            }

            private void buildPartial0(StoreContentReference storeContentReference) {
                int i10 = 1;
                if ((this.bitField0_ & 1) != 0) {
                    storeContentReference.storeAdamID_ = this.storeAdamID_;
                } else {
                    i10 = 0;
                }
                storeContentReference.bitField0_ |= i10;
            }

            public static final C4908q.b getDescriptor() {
                return PlaybackQueueProto.internal_static_PlaybackQueue_RadioContentReference_StoreContentReference_descriptor;
            }

            public Builder clearStoreAdamID() {
                this.bitField0_ &= -2;
                this.storeAdamID_ = 0L;
                onChanged();
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public C4908q.b getDescriptorForType() {
                return PlaybackQueueProto.internal_static_PlaybackQueue_RadioContentReference_StoreContentReference_descriptor;
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReferenceOrBuilder
            public long getStoreAdamID() {
                return this.storeAdamID_;
            }

            @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReferenceOrBuilder
            public boolean hasStoreAdamID() {
                return (this.bitField0_ & 1) != 0;
            }

            @Override // com.google.protobuf.I.b
            public I.f internalGetFieldAccessorTable() {
                I.f fVar = PlaybackQueueProto.internal_static_PlaybackQueue_RadioContentReference_StoreContentReference_fieldAccessorTable;
                fVar.c(StoreContentReference.class, Builder.class);
                return fVar;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public Builder setStoreAdamID(long j10) {
                this.storeAdamID_ = j10;
                this.bitField0_ |= 1;
                onChanged();
                return this;
            }

            public /* synthetic */ Builder(I.c cVar, int i10) {
                this(cVar);
            }

            private Builder() {
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public Builder addRepeatedField(C4908q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
            public StoreContentReference build() {
                StoreContentReference storeContentReferenceBuildPartial = buildPartial();
                if (storeContentReferenceBuildPartial.isInitialized()) {
                    return storeContentReferenceBuildPartial;
                }
                throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) storeContentReferenceBuildPartial);
            }

            @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
            public StoreContentReference buildPartial() {
                StoreContentReference storeContentReference = new StoreContentReference(this);
                if (this.bitField0_ != 0) {
                    buildPartial0(storeContentReference);
                }
                onBuilt();
                return storeContentReference;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public Builder clearField(C4908q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public StoreContentReference getDefaultInstanceForType() {
                return StoreContentReference.getDefaultInstance();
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

            private Builder(I.c cVar) {
                super(cVar);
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
                this.storeAdamID_ = 0L;
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public Builder mo29clone() {
                return (Builder) super.mo29clone();
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
            public Builder mergeFrom(InterfaceC4883d0 interfaceC4883d0) {
                if (interfaceC4883d0 instanceof StoreContentReference) {
                    return mergeFrom((StoreContentReference) interfaceC4883d0);
                }
                super.mergeFrom(interfaceC4883d0);
                return this;
            }

            public Builder mergeFrom(StoreContentReference storeContentReference) {
                if (storeContentReference == StoreContentReference.getDefaultInstance()) {
                    return this;
                }
                if (storeContentReference.hasStoreAdamID()) {
                    setStoreAdamID(storeContentReference.getStoreAdamID());
                }
                mo30mergeUnknownFields(storeContentReference.getUnknownFields());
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
                                if (iF != 8) {
                                    if (!super.parseUnknownField(abstractC4892i, c4919x, iF)) {
                                    }
                                } else {
                                    this.storeAdamID_ = abstractC4892i.u();
                                    this.bitField0_ |= 1;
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

        public /* synthetic */ StoreContentReference(Builder builder) {
            this((I.b<?>) builder);
        }

        public static StoreContentReference getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final C4908q.b getDescriptor() {
            return PlaybackQueueProto.internal_static_PlaybackQueue_RadioContentReference_StoreContentReference_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static StoreContentReference parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (StoreContentReference) I.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static StoreContentReference parseFrom(ByteBuffer byteBuffer) throws L {
            return PARSER.parseFrom(byteBuffer);
        }

        public static InterfaceC4912s0<StoreContentReference> parser() {
            return PARSER;
        }

        @Override // com.google.protobuf.AbstractC4876a
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof StoreContentReference)) {
                return super.equals(obj);
            }
            StoreContentReference storeContentReference = (StoreContentReference) obj;
            if (hasStoreAdamID() != storeContentReference.hasStoreAdamID()) {
                return false;
            }
            return (!hasStoreAdamID() || getStoreAdamID() == storeContentReference.getStoreAdamID()) && getUnknownFields().equals(storeContentReference.getUnknownFields());
        }

        @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
        public InterfaceC4912s0<StoreContentReference> getParserForType() {
            return PARSER;
        }

        @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
        public int getSerializedSize() {
            int i10 = this.memoizedSize;
            if (i10 != -1) {
                return i10;
            }
            int serializedSize = getUnknownFields().getSerializedSize() + ((this.bitField0_ & 1) != 0 ? AbstractC4896k.m(1, this.storeAdamID_) : 0);
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReferenceOrBuilder
        public long getStoreAdamID() {
            return this.storeAdamID_;
        }

        @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final M0 getUnknownFields() {
            return this.unknownFields;
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioContentReference.StoreContentReferenceOrBuilder
        public boolean hasStoreAdamID() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.google.protobuf.AbstractC4876a
        public int hashCode() {
            int i10 = this.memoizedHashCode;
            if (i10 != 0) {
                return i10;
            }
            int iHashCode = getDescriptor().hashCode() + 779;
            if (hasStoreAdamID()) {
                iHashCode = b.a(iHashCode, 37, 1, 53) + K.c(getStoreAdamID());
            }
            int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.google.protobuf.I
        public I.f internalGetFieldAccessorTable() {
            I.f fVar = PlaybackQueueProto.internal_static_PlaybackQueue_RadioContentReference_StoreContentReference_fieldAccessorTable;
            fVar.c(StoreContentReference.class, Builder.class);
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
            return new StoreContentReference();
        }

        @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
        public void writeTo(AbstractC4896k abstractC4896k) throws IOException {
            if ((this.bitField0_ & 1) != 0) {
                abstractC4896k.T(1, this.storeAdamID_);
            }
            getUnknownFields().writeTo(abstractC4896k);
        }

        private StoreContentReference(I.b<?> bVar) {
            super(bVar);
            this.storeAdamID_ = 0L;
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(StoreContentReference storeContentReference) {
            return DEFAULT_INSTANCE.toBuilder().mergeFrom(storeContentReference);
        }

        public static StoreContentReference parseFrom(ByteBuffer byteBuffer, C4919x c4919x) throws L {
            return PARSER.parseFrom(byteBuffer, c4919x);
        }

        public static StoreContentReference parseDelimitedFrom(InputStream inputStream, C4919x c4919x) throws IOException {
            return (StoreContentReference) I.parseDelimitedWithIOException(PARSER, inputStream, c4919x);
        }

        public static StoreContentReference parseFrom(AbstractC4890h abstractC4890h) throws L {
            return PARSER.parseFrom(abstractC4890h);
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public StoreContentReference getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
        public Builder toBuilder() {
            int i10 = 0;
            return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
        }

        public static StoreContentReference parseFrom(AbstractC4890h abstractC4890h, C4919x c4919x) throws L {
            return PARSER.parseFrom(abstractC4890h, c4919x);
        }

        @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
        public Builder newBuilderForType() {
            return newBuilder();
        }

        private StoreContentReference() {
            this.storeAdamID_ = 0L;
            this.memoizedIsInitialized = (byte) -1;
        }

        public static StoreContentReference parseFrom(byte[] bArr) throws L {
            return PARSER.parseFrom(bArr);
        }

        @Override // com.google.protobuf.I
        public Builder newBuilderForType(I.c cVar) {
            return new Builder(cVar, 0);
        }

        public static StoreContentReference parseFrom(byte[] bArr, C4919x c4919x) throws L {
            return PARSER.parseFrom(bArr, c4919x);
        }

        public static StoreContentReference parseFrom(InputStream inputStream) throws IOException {
            return (StoreContentReference) I.parseWithIOException(PARSER, inputStream);
        }

        public static StoreContentReference parseFrom(InputStream inputStream, C4919x c4919x) throws IOException {
            return (StoreContentReference) I.parseWithIOException(PARSER, inputStream, c4919x);
        }

        public static StoreContentReference parseFrom(AbstractC4892i abstractC4892i) throws IOException {
            return (StoreContentReference) I.parseWithIOException(PARSER, abstractC4892i);
        }

        public static StoreContentReference parseFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
            return (StoreContentReference) I.parseWithIOException(PARSER, abstractC4892i, c4919x);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface StoreContentReferenceOrBuilder extends InterfaceC4895j0 {
        /* synthetic */ List findInitializationErrors();

        @Override // com.google.protobuf.InterfaceC4895j0
        /* synthetic */ Map getAllFields();

        @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ InterfaceC4883d0 getDefaultInstanceForType();

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ InterfaceC4889g0 getDefaultInstanceForType();

        @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ C4908q.b getDescriptorForType();

        @Override // com.google.protobuf.InterfaceC4895j0
        /* synthetic */ Object getField(C4908q.g gVar);

        /* synthetic */ String getInitializationErrorString();

        /* synthetic */ C4908q.g getOneofFieldDescriptor(C4908q.k kVar);

        /* synthetic */ Object getRepeatedField(C4908q.g gVar, int i10);

        /* synthetic */ int getRepeatedFieldCount(C4908q.g gVar);

        long getStoreAdamID();

        @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ M0 getUnknownFields();

        @Override // com.google.protobuf.InterfaceC4895j0
        /* synthetic */ boolean hasField(C4908q.g gVar);

        /* synthetic */ boolean hasOneof(C4908q.k kVar);

        boolean hasStoreAdamID();

        @Override // com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ boolean isInitialized();
    }

    public /* synthetic */ RadioContentReference(Builder builder) {
        this((I.b<?>) builder);
    }

    public static RadioContentReference getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final C4908q.b getDescriptor() {
        return PlaybackQueueProto.internal_static_PlaybackQueue_RadioContentReference_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static RadioContentReference parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (RadioContentReference) I.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static RadioContentReference parseFrom(ByteBuffer byteBuffer) throws L {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InterfaceC4912s0<RadioContentReference> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC4876a
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RadioContentReference)) {
            return super.equals(obj);
        }
        RadioContentReference radioContentReference = (RadioContentReference) obj;
        if (hasLibraryAlbumContentReference() != radioContentReference.hasLibraryAlbumContentReference()) {
            return false;
        }
        if ((hasLibraryAlbumContentReference() && !getLibraryAlbumContentReference().equals(radioContentReference.getLibraryAlbumContentReference())) || hasLibraryArtistContentReference() != radioContentReference.hasLibraryArtistContentReference()) {
            return false;
        }
        if ((hasLibraryArtistContentReference() && !getLibraryArtistContentReference().equals(radioContentReference.getLibraryArtistContentReference())) || hasLibraryItemContentReference() != radioContentReference.hasLibraryItemContentReference()) {
            return false;
        }
        if ((!hasLibraryItemContentReference() || getLibraryItemContentReference().equals(radioContentReference.getLibraryItemContentReference())) && hasStoreContentReference() == radioContentReference.hasStoreContentReference()) {
            return (!hasStoreContentReference() || getStoreContentReference().equals(radioContentReference.getStoreContentReference())) && getUnknownFields().equals(radioContentReference.getUnknownFields());
        }
        return false;
    }

    @Override // com.apple.android.music.remoteclient.generated.RadioContentReferenceOrBuilder
    public LibraryAlbumContentReference getLibraryAlbumContentReference() {
        LibraryAlbumContentReference libraryAlbumContentReference = this.libraryAlbumContentReference_;
        return libraryAlbumContentReference == null ? LibraryAlbumContentReference.getDefaultInstance() : libraryAlbumContentReference;
    }

    @Override // com.apple.android.music.remoteclient.generated.RadioContentReferenceOrBuilder
    public LibraryAlbumContentReferenceOrBuilder getLibraryAlbumContentReferenceOrBuilder() {
        LibraryAlbumContentReference libraryAlbumContentReference = this.libraryAlbumContentReference_;
        return libraryAlbumContentReference == null ? LibraryAlbumContentReference.getDefaultInstance() : libraryAlbumContentReference;
    }

    @Override // com.apple.android.music.remoteclient.generated.RadioContentReferenceOrBuilder
    public LibraryArtistContentReference getLibraryArtistContentReference() {
        LibraryArtistContentReference libraryArtistContentReference = this.libraryArtistContentReference_;
        return libraryArtistContentReference == null ? LibraryArtistContentReference.getDefaultInstance() : libraryArtistContentReference;
    }

    @Override // com.apple.android.music.remoteclient.generated.RadioContentReferenceOrBuilder
    public LibraryArtistContentReferenceOrBuilder getLibraryArtistContentReferenceOrBuilder() {
        LibraryArtistContentReference libraryArtistContentReference = this.libraryArtistContentReference_;
        return libraryArtistContentReference == null ? LibraryArtistContentReference.getDefaultInstance() : libraryArtistContentReference;
    }

    @Override // com.apple.android.music.remoteclient.generated.RadioContentReferenceOrBuilder
    public LibraryItemContentReference getLibraryItemContentReference() {
        LibraryItemContentReference libraryItemContentReference = this.libraryItemContentReference_;
        return libraryItemContentReference == null ? LibraryItemContentReference.getDefaultInstance() : libraryItemContentReference;
    }

    @Override // com.apple.android.music.remoteclient.generated.RadioContentReferenceOrBuilder
    public LibraryItemContentReferenceOrBuilder getLibraryItemContentReferenceOrBuilder() {
        LibraryItemContentReference libraryItemContentReference = this.libraryItemContentReference_;
        return libraryItemContentReference == null ? LibraryItemContentReference.getDefaultInstance() : libraryItemContentReference;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
    public InterfaceC4912s0<RadioContentReference> getParserForType() {
        return PARSER;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public int getSerializedSize() {
        int i10 = this.memoizedSize;
        if (i10 != -1) {
            return i10;
        }
        int iO = (this.bitField0_ & 1) != 0 ? AbstractC4896k.o(1, getLibraryAlbumContentReference()) : 0;
        if ((this.bitField0_ & 2) != 0) {
            iO += AbstractC4896k.o(2, getLibraryArtistContentReference());
        }
        if ((this.bitField0_ & 4) != 0) {
            iO += AbstractC4896k.o(3, getLibraryItemContentReference());
        }
        if ((this.bitField0_ & 8) != 0) {
            iO += AbstractC4896k.o(4, getStoreContentReference());
        }
        int serializedSize = getUnknownFields().getSerializedSize() + iO;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.apple.android.music.remoteclient.generated.RadioContentReferenceOrBuilder
    public StoreContentReference getStoreContentReference() {
        StoreContentReference storeContentReference = this.storeContentReference_;
        return storeContentReference == null ? StoreContentReference.getDefaultInstance() : storeContentReference;
    }

    @Override // com.apple.android.music.remoteclient.generated.RadioContentReferenceOrBuilder
    public StoreContentReferenceOrBuilder getStoreContentReferenceOrBuilder() {
        StoreContentReference storeContentReference = this.storeContentReference_;
        return storeContentReference == null ? StoreContentReference.getDefaultInstance() : storeContentReference;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final M0 getUnknownFields() {
        return this.unknownFields;
    }

    @Override // com.apple.android.music.remoteclient.generated.RadioContentReferenceOrBuilder
    public boolean hasLibraryAlbumContentReference() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.RadioContentReferenceOrBuilder
    public boolean hasLibraryArtistContentReference() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.RadioContentReferenceOrBuilder
    public boolean hasLibraryItemContentReference() {
        return (this.bitField0_ & 4) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.RadioContentReferenceOrBuilder
    public boolean hasStoreContentReference() {
        return (this.bitField0_ & 8) != 0;
    }

    @Override // com.google.protobuf.AbstractC4876a
    public int hashCode() {
        int i10 = this.memoizedHashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = getDescriptor().hashCode() + 779;
        if (hasLibraryAlbumContentReference()) {
            iHashCode = b.a(iHashCode, 37, 1, 53) + getLibraryAlbumContentReference().hashCode();
        }
        if (hasLibraryArtistContentReference()) {
            iHashCode = b.a(iHashCode, 37, 2, 53) + getLibraryArtistContentReference().hashCode();
        }
        if (hasLibraryItemContentReference()) {
            iHashCode = b.a(iHashCode, 37, 3, 53) + getLibraryItemContentReference().hashCode();
        }
        if (hasStoreContentReference()) {
            iHashCode = b.a(iHashCode, 37, 4, 53) + getStoreContentReference().hashCode();
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.I
    public I.f internalGetFieldAccessorTable() {
        I.f fVar = PlaybackQueueProto.internal_static_PlaybackQueue_RadioContentReference_fieldAccessorTable;
        fVar.c(RadioContentReference.class, Builder.class);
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
        return new RadioContentReference();
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public void writeTo(AbstractC4896k abstractC4896k) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            abstractC4896k.J(1, getLibraryAlbumContentReference());
        }
        if ((this.bitField0_ & 2) != 0) {
            abstractC4896k.J(2, getLibraryArtistContentReference());
        }
        if ((this.bitField0_ & 4) != 0) {
            abstractC4896k.J(3, getLibraryItemContentReference());
        }
        if ((this.bitField0_ & 8) != 0) {
            abstractC4896k.J(4, getStoreContentReference());
        }
        getUnknownFields().writeTo(abstractC4896k);
    }

    private RadioContentReference(I.b<?> bVar) {
        super(bVar);
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(RadioContentReference radioContentReference) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(radioContentReference);
    }

    public static RadioContentReference parseFrom(ByteBuffer byteBuffer, C4919x c4919x) throws L {
        return PARSER.parseFrom(byteBuffer, c4919x);
    }

    public static RadioContentReference parseDelimitedFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (RadioContentReference) I.parseDelimitedWithIOException(PARSER, inputStream, c4919x);
    }

    public static RadioContentReference parseFrom(AbstractC4890h abstractC4890h) throws L {
        return PARSER.parseFrom(abstractC4890h);
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public RadioContentReference getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder toBuilder() {
        int i10 = 0;
        return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
    }

    private RadioContentReference() {
        this.memoizedIsInitialized = (byte) -1;
    }

    public static RadioContentReference parseFrom(AbstractC4890h abstractC4890h, C4919x c4919x) throws L {
        return PARSER.parseFrom(abstractC4890h, c4919x);
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static RadioContentReference parseFrom(byte[] bArr) throws L {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.I
    public Builder newBuilderForType(I.c cVar) {
        return new Builder(cVar, 0);
    }

    public static RadioContentReference parseFrom(byte[] bArr, C4919x c4919x) throws L {
        return PARSER.parseFrom(bArr, c4919x);
    }

    public static RadioContentReference parseFrom(InputStream inputStream) throws IOException {
        return (RadioContentReference) I.parseWithIOException(PARSER, inputStream);
    }

    public static RadioContentReference parseFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (RadioContentReference) I.parseWithIOException(PARSER, inputStream, c4919x);
    }

    public static RadioContentReference parseFrom(AbstractC4892i abstractC4892i) throws IOException {
        return (RadioContentReference) I.parseWithIOException(PARSER, abstractC4892i);
    }

    public static RadioContentReference parseFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
        return (RadioContentReference) I.parseWithIOException(PARSER, abstractC4892i, c4919x);
    }
}
