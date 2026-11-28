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
public final class RadioCreationProperties extends I implements RadioCreationPropertiesOrBuilder {
    public static final int ACCOUNTINFO_FIELD_NUMBER = 5;
    public static final int NOWPLAYINGCONTENTREFERENCE_FIELD_NUMBER = 4;
    public static final int PLAYACTIVITYFEATURENAME_FIELD_NUMBER = 6;
    public static final int PLAYACTIVITYQUEUEGROUPINGID_FIELD_NUMBER = 7;
    public static final int PLAYBACKAUTHORIZATIONTOKEN_FIELD_NUMBER = 8;
    public static final int RADIOSTATIONID_FIELD_NUMBER = 1;
    public static final int RADIOSTATIONURLSTRING_FIELD_NUMBER = 2;
    public static final int SEEDCONTENTREFERENCE_FIELD_NUMBER = 3;
    private static final long serialVersionUID = 0;
    private DelegateInfo accountInfo_;
    private int bitField0_;
    private byte memoizedIsInitialized;
    private RadioContentReference nowPlayingContentReference_;
    private volatile Object playActivityFeatureName_;
    private volatile Object playActivityQueueGroupingID_;
    private volatile Object playbackAuthorizationToken_;
    private volatile Object radioStationID_;
    private volatile Object radioStationURLString_;
    private RadioContentReference seedContentReference_;
    private static final RadioCreationProperties DEFAULT_INSTANCE = new RadioCreationProperties();

    @Deprecated
    public static final InterfaceC4912s0<RadioCreationProperties> PARSER = new AbstractC4880c<RadioCreationProperties>() { // from class: com.apple.android.music.remoteclient.generated.RadioCreationProperties.1
        @Override // com.google.protobuf.InterfaceC4912s0
        public RadioCreationProperties parsePartialFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws L {
            Builder builderNewBuilder = RadioCreationProperties.newBuilder();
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
    public static final class Builder extends I.b<Builder> implements RadioCreationPropertiesOrBuilder {
        private C0<DelegateInfo, DelegateInfo.Builder, DelegateInfoOrBuilder> accountInfoBuilder_;
        private DelegateInfo accountInfo_;
        private int bitField0_;
        private C0<RadioContentReference, RadioContentReference.Builder, RadioContentReferenceOrBuilder> nowPlayingContentReferenceBuilder_;
        private RadioContentReference nowPlayingContentReference_;
        private Object playActivityFeatureName_;
        private Object playActivityQueueGroupingID_;
        private Object playbackAuthorizationToken_;
        private Object radioStationID_;
        private Object radioStationURLString_;
        private C0<RadioContentReference, RadioContentReference.Builder, RadioContentReferenceOrBuilder> seedContentReferenceBuilder_;
        private RadioContentReference seedContentReference_;

        public /* synthetic */ Builder(int i10) {
            this();
        }

        private void buildPartial0(RadioCreationProperties radioCreationProperties) {
            int i10;
            int i11 = this.bitField0_;
            if ((i11 & 1) != 0) {
                radioCreationProperties.radioStationID_ = this.radioStationID_;
                i10 = 1;
            } else {
                i10 = 0;
            }
            if ((i11 & 2) != 0) {
                radioCreationProperties.radioStationURLString_ = this.radioStationURLString_;
                i10 |= 2;
            }
            if ((i11 & 4) != 0) {
                C0<RadioContentReference, RadioContentReference.Builder, RadioContentReferenceOrBuilder> c10 = this.seedContentReferenceBuilder_;
                radioCreationProperties.seedContentReference_ = c10 == null ? this.seedContentReference_ : (RadioContentReference) c10.b();
                i10 |= 4;
            }
            if ((i11 & 8) != 0) {
                C0<RadioContentReference, RadioContentReference.Builder, RadioContentReferenceOrBuilder> c11 = this.nowPlayingContentReferenceBuilder_;
                radioCreationProperties.nowPlayingContentReference_ = c11 == null ? this.nowPlayingContentReference_ : (RadioContentReference) c11.b();
                i10 |= 8;
            }
            if ((i11 & 16) != 0) {
                C0<DelegateInfo, DelegateInfo.Builder, DelegateInfoOrBuilder> c12 = this.accountInfoBuilder_;
                radioCreationProperties.accountInfo_ = c12 == null ? this.accountInfo_ : (DelegateInfo) c12.b();
                i10 |= 16;
            }
            if ((i11 & 32) != 0) {
                radioCreationProperties.playActivityFeatureName_ = this.playActivityFeatureName_;
                i10 |= 32;
            }
            if ((i11 & 64) != 0) {
                radioCreationProperties.playActivityQueueGroupingID_ = this.playActivityQueueGroupingID_;
                i10 |= 64;
            }
            if ((i11 & 128) != 0) {
                radioCreationProperties.playbackAuthorizationToken_ = this.playbackAuthorizationToken_;
                i10 |= 128;
            }
            radioCreationProperties.bitField0_ |= i10;
        }

        private C0<DelegateInfo, DelegateInfo.Builder, DelegateInfoOrBuilder> getAccountInfoFieldBuilder() {
            if (this.accountInfoBuilder_ == null) {
                this.accountInfoBuilder_ = new C0<>(getAccountInfo(), getParentForChildren(), isClean());
                this.accountInfo_ = null;
            }
            return this.accountInfoBuilder_;
        }

        public static final C4908q.b getDescriptor() {
            return PlaybackQueueProto.internal_static_PlaybackQueue_RadioCreationProperties_descriptor;
        }

        private C0<RadioContentReference, RadioContentReference.Builder, RadioContentReferenceOrBuilder> getNowPlayingContentReferenceFieldBuilder() {
            if (this.nowPlayingContentReferenceBuilder_ == null) {
                this.nowPlayingContentReferenceBuilder_ = new C0<>(getNowPlayingContentReference(), getParentForChildren(), isClean());
                this.nowPlayingContentReference_ = null;
            }
            return this.nowPlayingContentReferenceBuilder_;
        }

        private C0<RadioContentReference, RadioContentReference.Builder, RadioContentReferenceOrBuilder> getSeedContentReferenceFieldBuilder() {
            if (this.seedContentReferenceBuilder_ == null) {
                this.seedContentReferenceBuilder_ = new C0<>(getSeedContentReference(), getParentForChildren(), isClean());
                this.seedContentReference_ = null;
            }
            return this.seedContentReferenceBuilder_;
        }

        private void maybeForceBuilderInitialization() {
            if (I.alwaysUseFieldBuilders) {
                getSeedContentReferenceFieldBuilder();
                getNowPlayingContentReferenceFieldBuilder();
                getAccountInfoFieldBuilder();
            }
        }

        public Builder clearAccountInfo() {
            this.bitField0_ &= -17;
            this.accountInfo_ = null;
            C0<DelegateInfo, DelegateInfo.Builder, DelegateInfoOrBuilder> c10 = this.accountInfoBuilder_;
            if (c10 != null) {
                c10.f55632a = null;
                this.accountInfoBuilder_ = null;
            }
            onChanged();
            return this;
        }

        public Builder clearNowPlayingContentReference() {
            this.bitField0_ &= -9;
            this.nowPlayingContentReference_ = null;
            C0<RadioContentReference, RadioContentReference.Builder, RadioContentReferenceOrBuilder> c10 = this.nowPlayingContentReferenceBuilder_;
            if (c10 != null) {
                c10.f55632a = null;
                this.nowPlayingContentReferenceBuilder_ = null;
            }
            onChanged();
            return this;
        }

        public Builder clearPlayActivityFeatureName() {
            this.playActivityFeatureName_ = RadioCreationProperties.getDefaultInstance().getPlayActivityFeatureName();
            this.bitField0_ &= -33;
            onChanged();
            return this;
        }

        public Builder clearPlayActivityQueueGroupingID() {
            this.playActivityQueueGroupingID_ = RadioCreationProperties.getDefaultInstance().getPlayActivityQueueGroupingID();
            this.bitField0_ &= -65;
            onChanged();
            return this;
        }

        public Builder clearPlaybackAuthorizationToken() {
            this.playbackAuthorizationToken_ = RadioCreationProperties.getDefaultInstance().getPlaybackAuthorizationToken();
            this.bitField0_ &= -129;
            onChanged();
            return this;
        }

        public Builder clearRadioStationID() {
            this.radioStationID_ = RadioCreationProperties.getDefaultInstance().getRadioStationID();
            this.bitField0_ &= -2;
            onChanged();
            return this;
        }

        public Builder clearRadioStationURLString() {
            this.radioStationURLString_ = RadioCreationProperties.getDefaultInstance().getRadioStationURLString();
            this.bitField0_ &= -3;
            onChanged();
            return this;
        }

        public Builder clearSeedContentReference() {
            this.bitField0_ &= -5;
            this.seedContentReference_ = null;
            C0<RadioContentReference, RadioContentReference.Builder, RadioContentReferenceOrBuilder> c10 = this.seedContentReferenceBuilder_;
            if (c10 != null) {
                c10.f55632a = null;
                this.seedContentReferenceBuilder_ = null;
            }
            onChanged();
            return this;
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder
        public DelegateInfo getAccountInfo() {
            C0<DelegateInfo, DelegateInfo.Builder, DelegateInfoOrBuilder> c10 = this.accountInfoBuilder_;
            if (c10 != null) {
                return (DelegateInfo) c10.e();
            }
            DelegateInfo delegateInfo = this.accountInfo_;
            return delegateInfo == null ? DelegateInfo.getDefaultInstance() : delegateInfo;
        }

        public DelegateInfo.Builder getAccountInfoBuilder() {
            this.bitField0_ |= 16;
            onChanged();
            return (DelegateInfo.Builder) getAccountInfoFieldBuilder().d();
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder
        public DelegateInfoOrBuilder getAccountInfoOrBuilder() {
            C0<DelegateInfo, DelegateInfo.Builder, DelegateInfoOrBuilder> c10 = this.accountInfoBuilder_;
            if (c10 != null) {
                return (DelegateInfoOrBuilder) c10.f();
            }
            DelegateInfo delegateInfo = this.accountInfo_;
            return delegateInfo == null ? DelegateInfo.getDefaultInstance() : delegateInfo;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public C4908q.b getDescriptorForType() {
            return PlaybackQueueProto.internal_static_PlaybackQueue_RadioCreationProperties_descriptor;
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder
        public RadioContentReference getNowPlayingContentReference() {
            C0<RadioContentReference, RadioContentReference.Builder, RadioContentReferenceOrBuilder> c10 = this.nowPlayingContentReferenceBuilder_;
            if (c10 != null) {
                return (RadioContentReference) c10.e();
            }
            RadioContentReference radioContentReference = this.nowPlayingContentReference_;
            return radioContentReference == null ? RadioContentReference.getDefaultInstance() : radioContentReference;
        }

        public RadioContentReference.Builder getNowPlayingContentReferenceBuilder() {
            this.bitField0_ |= 8;
            onChanged();
            return (RadioContentReference.Builder) getNowPlayingContentReferenceFieldBuilder().d();
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder
        public RadioContentReferenceOrBuilder getNowPlayingContentReferenceOrBuilder() {
            C0<RadioContentReference, RadioContentReference.Builder, RadioContentReferenceOrBuilder> c10 = this.nowPlayingContentReferenceBuilder_;
            if (c10 != null) {
                return (RadioContentReferenceOrBuilder) c10.f();
            }
            RadioContentReference radioContentReference = this.nowPlayingContentReference_;
            return radioContentReference == null ? RadioContentReference.getDefaultInstance() : radioContentReference;
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder
        public String getPlayActivityFeatureName() {
            Object obj = this.playActivityFeatureName_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.playActivityFeatureName_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder
        public AbstractC4890h getPlayActivityFeatureNameBytes() {
            Object obj = this.playActivityFeatureName_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.playActivityFeatureName_ = c0647hG;
            return c0647hG;
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder
        public String getPlayActivityQueueGroupingID() {
            Object obj = this.playActivityQueueGroupingID_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.playActivityQueueGroupingID_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder
        public AbstractC4890h getPlayActivityQueueGroupingIDBytes() {
            Object obj = this.playActivityQueueGroupingID_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.playActivityQueueGroupingID_ = c0647hG;
            return c0647hG;
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder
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

        @Override // com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder
        public AbstractC4890h getPlaybackAuthorizationTokenBytes() {
            Object obj = this.playbackAuthorizationToken_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.playbackAuthorizationToken_ = c0647hG;
            return c0647hG;
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder
        public String getRadioStationID() {
            Object obj = this.radioStationID_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.radioStationID_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder
        public AbstractC4890h getRadioStationIDBytes() {
            Object obj = this.radioStationID_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.radioStationID_ = c0647hG;
            return c0647hG;
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder
        public String getRadioStationURLString() {
            Object obj = this.radioStationURLString_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.radioStationURLString_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder
        public AbstractC4890h getRadioStationURLStringBytes() {
            Object obj = this.radioStationURLString_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.radioStationURLString_ = c0647hG;
            return c0647hG;
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder
        public RadioContentReference getSeedContentReference() {
            C0<RadioContentReference, RadioContentReference.Builder, RadioContentReferenceOrBuilder> c10 = this.seedContentReferenceBuilder_;
            if (c10 != null) {
                return (RadioContentReference) c10.e();
            }
            RadioContentReference radioContentReference = this.seedContentReference_;
            return radioContentReference == null ? RadioContentReference.getDefaultInstance() : radioContentReference;
        }

        public RadioContentReference.Builder getSeedContentReferenceBuilder() {
            this.bitField0_ |= 4;
            onChanged();
            return (RadioContentReference.Builder) getSeedContentReferenceFieldBuilder().d();
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder
        public RadioContentReferenceOrBuilder getSeedContentReferenceOrBuilder() {
            C0<RadioContentReference, RadioContentReference.Builder, RadioContentReferenceOrBuilder> c10 = this.seedContentReferenceBuilder_;
            if (c10 != null) {
                return (RadioContentReferenceOrBuilder) c10.f();
            }
            RadioContentReference radioContentReference = this.seedContentReference_;
            return radioContentReference == null ? RadioContentReference.getDefaultInstance() : radioContentReference;
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder
        public boolean hasAccountInfo() {
            return (this.bitField0_ & 16) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder
        public boolean hasNowPlayingContentReference() {
            return (this.bitField0_ & 8) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder
        public boolean hasPlayActivityFeatureName() {
            return (this.bitField0_ & 32) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder
        public boolean hasPlayActivityQueueGroupingID() {
            return (this.bitField0_ & 64) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder
        public boolean hasPlaybackAuthorizationToken() {
            return (this.bitField0_ & 128) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder
        public boolean hasRadioStationID() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder
        public boolean hasRadioStationURLString() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder
        public boolean hasSeedContentReference() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // com.google.protobuf.I.b
        public I.f internalGetFieldAccessorTable() {
            I.f fVar = PlaybackQueueProto.internal_static_PlaybackQueue_RadioCreationProperties_fieldAccessorTable;
            fVar.c(RadioCreationProperties.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder mergeAccountInfo(DelegateInfo delegateInfo) {
            DelegateInfo delegateInfo2;
            C0<DelegateInfo, DelegateInfo.Builder, DelegateInfoOrBuilder> c10 = this.accountInfoBuilder_;
            if (c10 != null) {
                c10.g(delegateInfo);
            } else if ((this.bitField0_ & 16) == 0 || (delegateInfo2 = this.accountInfo_) == null || delegateInfo2 == DelegateInfo.getDefaultInstance()) {
                this.accountInfo_ = delegateInfo;
            } else {
                getAccountInfoBuilder().mergeFrom(delegateInfo);
            }
            this.bitField0_ |= 16;
            onChanged();
            return this;
        }

        public Builder mergeNowPlayingContentReference(RadioContentReference radioContentReference) {
            RadioContentReference radioContentReference2;
            C0<RadioContentReference, RadioContentReference.Builder, RadioContentReferenceOrBuilder> c10 = this.nowPlayingContentReferenceBuilder_;
            if (c10 != null) {
                c10.g(radioContentReference);
            } else if ((this.bitField0_ & 8) == 0 || (radioContentReference2 = this.nowPlayingContentReference_) == null || radioContentReference2 == RadioContentReference.getDefaultInstance()) {
                this.nowPlayingContentReference_ = radioContentReference;
            } else {
                getNowPlayingContentReferenceBuilder().mergeFrom(radioContentReference);
            }
            this.bitField0_ |= 8;
            onChanged();
            return this;
        }

        public Builder mergeSeedContentReference(RadioContentReference radioContentReference) {
            RadioContentReference radioContentReference2;
            C0<RadioContentReference, RadioContentReference.Builder, RadioContentReferenceOrBuilder> c10 = this.seedContentReferenceBuilder_;
            if (c10 != null) {
                c10.g(radioContentReference);
            } else if ((this.bitField0_ & 4) == 0 || (radioContentReference2 = this.seedContentReference_) == null || radioContentReference2 == RadioContentReference.getDefaultInstance()) {
                this.seedContentReference_ = radioContentReference;
            } else {
                getSeedContentReferenceBuilder().mergeFrom(radioContentReference);
            }
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        public Builder setAccountInfo(DelegateInfo delegateInfo) {
            C0<DelegateInfo, DelegateInfo.Builder, DelegateInfoOrBuilder> c10 = this.accountInfoBuilder_;
            if (c10 == null) {
                delegateInfo.getClass();
                this.accountInfo_ = delegateInfo;
            } else {
                c10.i(delegateInfo);
            }
            this.bitField0_ |= 16;
            onChanged();
            return this;
        }

        public Builder setNowPlayingContentReference(RadioContentReference radioContentReference) {
            C0<RadioContentReference, RadioContentReference.Builder, RadioContentReferenceOrBuilder> c10 = this.nowPlayingContentReferenceBuilder_;
            if (c10 == null) {
                radioContentReference.getClass();
                this.nowPlayingContentReference_ = radioContentReference;
            } else {
                c10.i(radioContentReference);
            }
            this.bitField0_ |= 8;
            onChanged();
            return this;
        }

        public Builder setPlayActivityFeatureName(String str) {
            str.getClass();
            this.playActivityFeatureName_ = str;
            this.bitField0_ |= 32;
            onChanged();
            return this;
        }

        public Builder setPlayActivityFeatureNameBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            this.playActivityFeatureName_ = abstractC4890h;
            this.bitField0_ |= 32;
            onChanged();
            return this;
        }

        public Builder setPlayActivityQueueGroupingID(String str) {
            str.getClass();
            this.playActivityQueueGroupingID_ = str;
            this.bitField0_ |= 64;
            onChanged();
            return this;
        }

        public Builder setPlayActivityQueueGroupingIDBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            this.playActivityQueueGroupingID_ = abstractC4890h;
            this.bitField0_ |= 64;
            onChanged();
            return this;
        }

        public Builder setPlaybackAuthorizationToken(String str) {
            str.getClass();
            this.playbackAuthorizationToken_ = str;
            this.bitField0_ |= 128;
            onChanged();
            return this;
        }

        public Builder setPlaybackAuthorizationTokenBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            this.playbackAuthorizationToken_ = abstractC4890h;
            this.bitField0_ |= 128;
            onChanged();
            return this;
        }

        public Builder setRadioStationID(String str) {
            str.getClass();
            this.radioStationID_ = str;
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        public Builder setRadioStationIDBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            this.radioStationID_ = abstractC4890h;
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        public Builder setRadioStationURLString(String str) {
            str.getClass();
            this.radioStationURLString_ = str;
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder setRadioStationURLStringBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            this.radioStationURLString_ = abstractC4890h;
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder setSeedContentReference(RadioContentReference radioContentReference) {
            C0<RadioContentReference, RadioContentReference.Builder, RadioContentReferenceOrBuilder> c10 = this.seedContentReferenceBuilder_;
            if (c10 == null) {
                radioContentReference.getClass();
                this.seedContentReference_ = radioContentReference;
            } else {
                c10.i(radioContentReference);
            }
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        public /* synthetic */ Builder(I.c cVar, int i10) {
            this(cVar);
        }

        private Builder() {
            this.radioStationID_ = "";
            this.radioStationURLString_ = "";
            this.playActivityFeatureName_ = "";
            this.playActivityQueueGroupingID_ = "";
            this.playbackAuthorizationToken_ = "";
            maybeForceBuilderInitialization();
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder addRepeatedField(C4908q.g gVar, Object obj) {
            return (Builder) super.addRepeatedField(gVar, obj);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public RadioCreationProperties build() {
            RadioCreationProperties radioCreationPropertiesBuildPartial = buildPartial();
            if (radioCreationPropertiesBuildPartial.isInitialized()) {
                return radioCreationPropertiesBuildPartial;
            }
            throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) radioCreationPropertiesBuildPartial);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public RadioCreationProperties buildPartial() {
            RadioCreationProperties radioCreationProperties = new RadioCreationProperties(this);
            if (this.bitField0_ != 0) {
                buildPartial0(radioCreationProperties);
            }
            onBuilt();
            return radioCreationProperties;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder clearField(C4908q.g gVar) {
            return (Builder) super.clearField(gVar);
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public RadioCreationProperties getDefaultInstanceForType() {
            return RadioCreationProperties.getDefaultInstance();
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
            this.radioStationID_ = "";
            this.radioStationURLString_ = "";
            this.seedContentReference_ = null;
            C0<RadioContentReference, RadioContentReference.Builder, RadioContentReferenceOrBuilder> c10 = this.seedContentReferenceBuilder_;
            if (c10 != null) {
                c10.f55632a = null;
                this.seedContentReferenceBuilder_ = null;
            }
            this.nowPlayingContentReference_ = null;
            C0<RadioContentReference, RadioContentReference.Builder, RadioContentReferenceOrBuilder> c11 = this.nowPlayingContentReferenceBuilder_;
            if (c11 != null) {
                c11.f55632a = null;
                this.nowPlayingContentReferenceBuilder_ = null;
            }
            this.accountInfo_ = null;
            C0<DelegateInfo, DelegateInfo.Builder, DelegateInfoOrBuilder> c12 = this.accountInfoBuilder_;
            if (c12 != null) {
                c12.f55632a = null;
                this.accountInfoBuilder_ = null;
            }
            this.playActivityFeatureName_ = "";
            this.playActivityQueueGroupingID_ = "";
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
            if (interfaceC4883d0 instanceof RadioCreationProperties) {
                return mergeFrom((RadioCreationProperties) interfaceC4883d0);
            }
            super.mergeFrom(interfaceC4883d0);
            return this;
        }

        public Builder setAccountInfo(DelegateInfo.Builder builder) {
            C0<DelegateInfo, DelegateInfo.Builder, DelegateInfoOrBuilder> c10 = this.accountInfoBuilder_;
            if (c10 == null) {
                this.accountInfo_ = builder.build();
            } else {
                c10.i(builder.build());
            }
            this.bitField0_ |= 16;
            onChanged();
            return this;
        }

        public Builder setNowPlayingContentReference(RadioContentReference.Builder builder) {
            C0<RadioContentReference, RadioContentReference.Builder, RadioContentReferenceOrBuilder> c10 = this.nowPlayingContentReferenceBuilder_;
            if (c10 == null) {
                this.nowPlayingContentReference_ = builder.build();
            } else {
                c10.i(builder.build());
            }
            this.bitField0_ |= 8;
            onChanged();
            return this;
        }

        public Builder setSeedContentReference(RadioContentReference.Builder builder) {
            C0<RadioContentReference, RadioContentReference.Builder, RadioContentReferenceOrBuilder> c10 = this.seedContentReferenceBuilder_;
            if (c10 == null) {
                this.seedContentReference_ = builder.build();
            } else {
                c10.i(builder.build());
            }
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        private Builder(I.c cVar) {
            super(cVar);
            this.radioStationID_ = "";
            this.radioStationURLString_ = "";
            this.playActivityFeatureName_ = "";
            this.playActivityQueueGroupingID_ = "";
            this.playbackAuthorizationToken_ = "";
            maybeForceBuilderInitialization();
        }

        public Builder mergeFrom(RadioCreationProperties radioCreationProperties) {
            if (radioCreationProperties == RadioCreationProperties.getDefaultInstance()) {
                return this;
            }
            if (radioCreationProperties.hasRadioStationID()) {
                this.radioStationID_ = radioCreationProperties.radioStationID_;
                this.bitField0_ |= 1;
                onChanged();
            }
            if (radioCreationProperties.hasRadioStationURLString()) {
                this.radioStationURLString_ = radioCreationProperties.radioStationURLString_;
                this.bitField0_ |= 2;
                onChanged();
            }
            if (radioCreationProperties.hasSeedContentReference()) {
                mergeSeedContentReference(radioCreationProperties.getSeedContentReference());
            }
            if (radioCreationProperties.hasNowPlayingContentReference()) {
                mergeNowPlayingContentReference(radioCreationProperties.getNowPlayingContentReference());
            }
            if (radioCreationProperties.hasAccountInfo()) {
                mergeAccountInfo(radioCreationProperties.getAccountInfo());
            }
            if (radioCreationProperties.hasPlayActivityFeatureName()) {
                this.playActivityFeatureName_ = radioCreationProperties.playActivityFeatureName_;
                this.bitField0_ |= 32;
                onChanged();
            }
            if (radioCreationProperties.hasPlayActivityQueueGroupingID()) {
                this.playActivityQueueGroupingID_ = radioCreationProperties.playActivityQueueGroupingID_;
                this.bitField0_ |= 64;
                onChanged();
            }
            if (radioCreationProperties.hasPlaybackAuthorizationToken()) {
                this.playbackAuthorizationToken_ = radioCreationProperties.playbackAuthorizationToken_;
                this.bitField0_ |= 128;
                onChanged();
            }
            mo30mergeUnknownFields(radioCreationProperties.getUnknownFields());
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
                                this.radioStationID_ = abstractC4892i.m();
                                this.bitField0_ |= 1;
                            } else if (iF == 18) {
                                this.radioStationURLString_ = abstractC4892i.m();
                                this.bitField0_ |= 2;
                            } else if (iF == 26) {
                                abstractC4892i.w(getSeedContentReferenceFieldBuilder().d(), c4919x);
                                this.bitField0_ |= 4;
                            } else if (iF == 34) {
                                abstractC4892i.w(getNowPlayingContentReferenceFieldBuilder().d(), c4919x);
                                this.bitField0_ |= 8;
                            } else if (iF == 42) {
                                abstractC4892i.w(getAccountInfoFieldBuilder().d(), c4919x);
                                this.bitField0_ |= 16;
                            } else if (iF == 50) {
                                this.playActivityFeatureName_ = abstractC4892i.m();
                                this.bitField0_ |= 32;
                            } else if (iF == 58) {
                                this.playActivityQueueGroupingID_ = abstractC4892i.m();
                                this.bitField0_ |= 64;
                            } else if (iF != 66) {
                                if (!super.parseUnknownField(abstractC4892i, c4919x, iF)) {
                                }
                            } else {
                                this.playbackAuthorizationToken_ = abstractC4892i.m();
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

    public /* synthetic */ RadioCreationProperties(Builder builder) {
        this((I.b<?>) builder);
    }

    public static RadioCreationProperties getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final C4908q.b getDescriptor() {
        return PlaybackQueueProto.internal_static_PlaybackQueue_RadioCreationProperties_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static RadioCreationProperties parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (RadioCreationProperties) I.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static RadioCreationProperties parseFrom(ByteBuffer byteBuffer) throws L {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InterfaceC4912s0<RadioCreationProperties> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC4876a
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RadioCreationProperties)) {
            return super.equals(obj);
        }
        RadioCreationProperties radioCreationProperties = (RadioCreationProperties) obj;
        if (hasRadioStationID() != radioCreationProperties.hasRadioStationID()) {
            return false;
        }
        if ((hasRadioStationID() && !getRadioStationID().equals(radioCreationProperties.getRadioStationID())) || hasRadioStationURLString() != radioCreationProperties.hasRadioStationURLString()) {
            return false;
        }
        if ((hasRadioStationURLString() && !getRadioStationURLString().equals(radioCreationProperties.getRadioStationURLString())) || hasSeedContentReference() != radioCreationProperties.hasSeedContentReference()) {
            return false;
        }
        if ((hasSeedContentReference() && !getSeedContentReference().equals(radioCreationProperties.getSeedContentReference())) || hasNowPlayingContentReference() != radioCreationProperties.hasNowPlayingContentReference()) {
            return false;
        }
        if ((hasNowPlayingContentReference() && !getNowPlayingContentReference().equals(radioCreationProperties.getNowPlayingContentReference())) || hasAccountInfo() != radioCreationProperties.hasAccountInfo()) {
            return false;
        }
        if ((hasAccountInfo() && !getAccountInfo().equals(radioCreationProperties.getAccountInfo())) || hasPlayActivityFeatureName() != radioCreationProperties.hasPlayActivityFeatureName()) {
            return false;
        }
        if ((hasPlayActivityFeatureName() && !getPlayActivityFeatureName().equals(radioCreationProperties.getPlayActivityFeatureName())) || hasPlayActivityQueueGroupingID() != radioCreationProperties.hasPlayActivityQueueGroupingID()) {
            return false;
        }
        if ((!hasPlayActivityQueueGroupingID() || getPlayActivityQueueGroupingID().equals(radioCreationProperties.getPlayActivityQueueGroupingID())) && hasPlaybackAuthorizationToken() == radioCreationProperties.hasPlaybackAuthorizationToken()) {
            return (!hasPlaybackAuthorizationToken() || getPlaybackAuthorizationToken().equals(radioCreationProperties.getPlaybackAuthorizationToken())) && getUnknownFields().equals(radioCreationProperties.getUnknownFields());
        }
        return false;
    }

    @Override // com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder
    public DelegateInfo getAccountInfo() {
        DelegateInfo delegateInfo = this.accountInfo_;
        return delegateInfo == null ? DelegateInfo.getDefaultInstance() : delegateInfo;
    }

    @Override // com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder
    public DelegateInfoOrBuilder getAccountInfoOrBuilder() {
        DelegateInfo delegateInfo = this.accountInfo_;
        return delegateInfo == null ? DelegateInfo.getDefaultInstance() : delegateInfo;
    }

    @Override // com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder
    public RadioContentReference getNowPlayingContentReference() {
        RadioContentReference radioContentReference = this.nowPlayingContentReference_;
        return radioContentReference == null ? RadioContentReference.getDefaultInstance() : radioContentReference;
    }

    @Override // com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder
    public RadioContentReferenceOrBuilder getNowPlayingContentReferenceOrBuilder() {
        RadioContentReference radioContentReference = this.nowPlayingContentReference_;
        return radioContentReference == null ? RadioContentReference.getDefaultInstance() : radioContentReference;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
    public InterfaceC4912s0<RadioCreationProperties> getParserForType() {
        return PARSER;
    }

    @Override // com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder
    public String getPlayActivityFeatureName() {
        Object obj = this.playActivityFeatureName_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
        abstractC4890h.getClass();
        String strB = abstractC4890h.B(K.f55772a);
        if (abstractC4890h.r()) {
            this.playActivityFeatureName_ = strB;
        }
        return strB;
    }

    @Override // com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder
    public AbstractC4890h getPlayActivityFeatureNameBytes() {
        Object obj = this.playActivityFeatureName_;
        if (!(obj instanceof String)) {
            return (AbstractC4890h) obj;
        }
        AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
        this.playActivityFeatureName_ = c0647hG;
        return c0647hG;
    }

    @Override // com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder
    public String getPlayActivityQueueGroupingID() {
        Object obj = this.playActivityQueueGroupingID_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
        abstractC4890h.getClass();
        String strB = abstractC4890h.B(K.f55772a);
        if (abstractC4890h.r()) {
            this.playActivityQueueGroupingID_ = strB;
        }
        return strB;
    }

    @Override // com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder
    public AbstractC4890h getPlayActivityQueueGroupingIDBytes() {
        Object obj = this.playActivityQueueGroupingID_;
        if (!(obj instanceof String)) {
            return (AbstractC4890h) obj;
        }
        AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
        this.playActivityQueueGroupingID_ = c0647hG;
        return c0647hG;
    }

    @Override // com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder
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

    @Override // com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder
    public AbstractC4890h getPlaybackAuthorizationTokenBytes() {
        Object obj = this.playbackAuthorizationToken_;
        if (!(obj instanceof String)) {
            return (AbstractC4890h) obj;
        }
        AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
        this.playbackAuthorizationToken_ = c0647hG;
        return c0647hG;
    }

    @Override // com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder
    public String getRadioStationID() {
        Object obj = this.radioStationID_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
        abstractC4890h.getClass();
        String strB = abstractC4890h.B(K.f55772a);
        if (abstractC4890h.r()) {
            this.radioStationID_ = strB;
        }
        return strB;
    }

    @Override // com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder
    public AbstractC4890h getRadioStationIDBytes() {
        Object obj = this.radioStationID_;
        if (!(obj instanceof String)) {
            return (AbstractC4890h) obj;
        }
        AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
        this.radioStationID_ = c0647hG;
        return c0647hG;
    }

    @Override // com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder
    public String getRadioStationURLString() {
        Object obj = this.radioStationURLString_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
        abstractC4890h.getClass();
        String strB = abstractC4890h.B(K.f55772a);
        if (abstractC4890h.r()) {
            this.radioStationURLString_ = strB;
        }
        return strB;
    }

    @Override // com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder
    public AbstractC4890h getRadioStationURLStringBytes() {
        Object obj = this.radioStationURLString_;
        if (!(obj instanceof String)) {
            return (AbstractC4890h) obj;
        }
        AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
        this.radioStationURLString_ = c0647hG;
        return c0647hG;
    }

    @Override // com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder
    public RadioContentReference getSeedContentReference() {
        RadioContentReference radioContentReference = this.seedContentReference_;
        return radioContentReference == null ? RadioContentReference.getDefaultInstance() : radioContentReference;
    }

    @Override // com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder
    public RadioContentReferenceOrBuilder getSeedContentReferenceOrBuilder() {
        RadioContentReference radioContentReference = this.seedContentReference_;
        return radioContentReference == null ? RadioContentReference.getDefaultInstance() : radioContentReference;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public int getSerializedSize() {
        int i10 = this.memoizedSize;
        if (i10 != -1) {
            return i10;
        }
        int iComputeStringSize = (this.bitField0_ & 1) != 0 ? I.computeStringSize(1, this.radioStationID_) : 0;
        if ((this.bitField0_ & 2) != 0) {
            iComputeStringSize += I.computeStringSize(2, this.radioStationURLString_);
        }
        if ((this.bitField0_ & 4) != 0) {
            iComputeStringSize += AbstractC4896k.o(3, getSeedContentReference());
        }
        if ((this.bitField0_ & 8) != 0) {
            iComputeStringSize += AbstractC4896k.o(4, getNowPlayingContentReference());
        }
        if ((this.bitField0_ & 16) != 0) {
            iComputeStringSize += AbstractC4896k.o(5, getAccountInfo());
        }
        if ((this.bitField0_ & 32) != 0) {
            iComputeStringSize += I.computeStringSize(6, this.playActivityFeatureName_);
        }
        if ((this.bitField0_ & 64) != 0) {
            iComputeStringSize += I.computeStringSize(7, this.playActivityQueueGroupingID_);
        }
        if ((this.bitField0_ & 128) != 0) {
            iComputeStringSize += I.computeStringSize(8, this.playbackAuthorizationToken_);
        }
        int serializedSize = getUnknownFields().getSerializedSize() + iComputeStringSize;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final M0 getUnknownFields() {
        return this.unknownFields;
    }

    @Override // com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder
    public boolean hasAccountInfo() {
        return (this.bitField0_ & 16) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder
    public boolean hasNowPlayingContentReference() {
        return (this.bitField0_ & 8) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder
    public boolean hasPlayActivityFeatureName() {
        return (this.bitField0_ & 32) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder
    public boolean hasPlayActivityQueueGroupingID() {
        return (this.bitField0_ & 64) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder
    public boolean hasPlaybackAuthorizationToken() {
        return (this.bitField0_ & 128) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder
    public boolean hasRadioStationID() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder
    public boolean hasRadioStationURLString() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder
    public boolean hasSeedContentReference() {
        return (this.bitField0_ & 4) != 0;
    }

    @Override // com.google.protobuf.AbstractC4876a
    public int hashCode() {
        int i10 = this.memoizedHashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = getDescriptor().hashCode() + 779;
        if (hasRadioStationID()) {
            iHashCode = b.a(iHashCode, 37, 1, 53) + getRadioStationID().hashCode();
        }
        if (hasRadioStationURLString()) {
            iHashCode = b.a(iHashCode, 37, 2, 53) + getRadioStationURLString().hashCode();
        }
        if (hasSeedContentReference()) {
            iHashCode = b.a(iHashCode, 37, 3, 53) + getSeedContentReference().hashCode();
        }
        if (hasNowPlayingContentReference()) {
            iHashCode = b.a(iHashCode, 37, 4, 53) + getNowPlayingContentReference().hashCode();
        }
        if (hasAccountInfo()) {
            iHashCode = b.a(iHashCode, 37, 5, 53) + getAccountInfo().hashCode();
        }
        if (hasPlayActivityFeatureName()) {
            iHashCode = b.a(iHashCode, 37, 6, 53) + getPlayActivityFeatureName().hashCode();
        }
        if (hasPlayActivityQueueGroupingID()) {
            iHashCode = b.a(iHashCode, 37, 7, 53) + getPlayActivityQueueGroupingID().hashCode();
        }
        if (hasPlaybackAuthorizationToken()) {
            iHashCode = b.a(iHashCode, 37, 8, 53) + getPlaybackAuthorizationToken().hashCode();
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.I
    public I.f internalGetFieldAccessorTable() {
        I.f fVar = PlaybackQueueProto.internal_static_PlaybackQueue_RadioCreationProperties_fieldAccessorTable;
        fVar.c(RadioCreationProperties.class, Builder.class);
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
        return new RadioCreationProperties();
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public void writeTo(AbstractC4896k abstractC4896k) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            I.writeString(abstractC4896k, 1, this.radioStationID_);
        }
        if ((this.bitField0_ & 2) != 0) {
            I.writeString(abstractC4896k, 2, this.radioStationURLString_);
        }
        if ((this.bitField0_ & 4) != 0) {
            abstractC4896k.J(3, getSeedContentReference());
        }
        if ((this.bitField0_ & 8) != 0) {
            abstractC4896k.J(4, getNowPlayingContentReference());
        }
        if ((this.bitField0_ & 16) != 0) {
            abstractC4896k.J(5, getAccountInfo());
        }
        if ((this.bitField0_ & 32) != 0) {
            I.writeString(abstractC4896k, 6, this.playActivityFeatureName_);
        }
        if ((this.bitField0_ & 64) != 0) {
            I.writeString(abstractC4896k, 7, this.playActivityQueueGroupingID_);
        }
        if ((this.bitField0_ & 128) != 0) {
            I.writeString(abstractC4896k, 8, this.playbackAuthorizationToken_);
        }
        getUnknownFields().writeTo(abstractC4896k);
    }

    private RadioCreationProperties(I.b<?> bVar) {
        super(bVar);
        this.radioStationID_ = "";
        this.radioStationURLString_ = "";
        this.playActivityFeatureName_ = "";
        this.playActivityQueueGroupingID_ = "";
        this.playbackAuthorizationToken_ = "";
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(RadioCreationProperties radioCreationProperties) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(radioCreationProperties);
    }

    public static RadioCreationProperties parseFrom(ByteBuffer byteBuffer, C4919x c4919x) throws L {
        return PARSER.parseFrom(byteBuffer, c4919x);
    }

    public static RadioCreationProperties parseDelimitedFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (RadioCreationProperties) I.parseDelimitedWithIOException(PARSER, inputStream, c4919x);
    }

    public static RadioCreationProperties parseFrom(AbstractC4890h abstractC4890h) throws L {
        return PARSER.parseFrom(abstractC4890h);
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public RadioCreationProperties getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder toBuilder() {
        int i10 = 0;
        return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
    }

    public static RadioCreationProperties parseFrom(AbstractC4890h abstractC4890h, C4919x c4919x) throws L {
        return PARSER.parseFrom(abstractC4890h, c4919x);
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static RadioCreationProperties parseFrom(byte[] bArr) throws L {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.I
    public Builder newBuilderForType(I.c cVar) {
        return new Builder(cVar, 0);
    }

    public static RadioCreationProperties parseFrom(byte[] bArr, C4919x c4919x) throws L {
        return PARSER.parseFrom(bArr, c4919x);
    }

    public static RadioCreationProperties parseFrom(InputStream inputStream) throws IOException {
        return (RadioCreationProperties) I.parseWithIOException(PARSER, inputStream);
    }

    private RadioCreationProperties() {
        this.radioStationID_ = "";
        this.radioStationURLString_ = "";
        this.playActivityFeatureName_ = "";
        this.playActivityQueueGroupingID_ = "";
        this.playbackAuthorizationToken_ = "";
        this.memoizedIsInitialized = (byte) -1;
        this.radioStationID_ = "";
        this.radioStationURLString_ = "";
        this.playActivityFeatureName_ = "";
        this.playActivityQueueGroupingID_ = "";
        this.playbackAuthorizationToken_ = "";
    }

    public static RadioCreationProperties parseFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (RadioCreationProperties) I.parseWithIOException(PARSER, inputStream, c4919x);
    }

    public static RadioCreationProperties parseFrom(AbstractC4892i abstractC4892i) throws IOException {
        return (RadioCreationProperties) I.parseWithIOException(PARSER, abstractC4892i);
    }

    public static RadioCreationProperties parseFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
        return (RadioCreationProperties) I.parseWithIOException(PARSER, abstractC4892i, c4919x);
    }
}
