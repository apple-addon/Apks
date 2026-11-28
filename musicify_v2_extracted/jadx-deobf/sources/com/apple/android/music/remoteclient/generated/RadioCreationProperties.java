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
public final class RadioCreationProperties extends AbstractC17945I implements RadioCreationPropertiesOrBuilder {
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
    public static final InterfaceC18012s0<RadioCreationProperties> PARSER = new AbstractC17979c<RadioCreationProperties>() { // from class: com.apple.android.music.remoteclient.generated.RadioCreationProperties.1
        @Override // com.google.protobuf.InterfaceC18012s0
        public RadioCreationProperties parsePartialFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws C17951L {
            Builder builderNewBuilder = RadioCreationProperties.newBuilder();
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
    public static final class Builder extends AbstractC17945I.b<Builder> implements RadioCreationPropertiesOrBuilder {
        private C17934C0<DelegateInfo, DelegateInfo.Builder, DelegateInfoOrBuilder> accountInfoBuilder_;
        private DelegateInfo accountInfo_;
        private int bitField0_;
        private C17934C0<RadioContentReference, RadioContentReference.Builder, RadioContentReferenceOrBuilder> nowPlayingContentReferenceBuilder_;
        private RadioContentReference nowPlayingContentReference_;
        private Object playActivityFeatureName_;
        private Object playActivityQueueGroupingID_;
        private Object playbackAuthorizationToken_;
        private Object radioStationID_;
        private Object radioStationURLString_;
        private C17934C0<RadioContentReference, RadioContentReference.Builder, RadioContentReferenceOrBuilder> seedContentReferenceBuilder_;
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
                C17934C0<RadioContentReference, RadioContentReference.Builder, RadioContentReferenceOrBuilder> c17934c0 = this.seedContentReferenceBuilder_;
                radioCreationProperties.seedContentReference_ = c17934c0 == null ? this.seedContentReference_ : (RadioContentReference) c17934c0.m23146b();
                i10 |= 4;
            }
            if ((i11 & 8) != 0) {
                C17934C0<RadioContentReference, RadioContentReference.Builder, RadioContentReferenceOrBuilder> c17934c1 = this.nowPlayingContentReferenceBuilder_;
                radioCreationProperties.nowPlayingContentReference_ = c17934c1 == null ? this.nowPlayingContentReference_ : (RadioContentReference) c17934c1.m23146b();
                i10 |= 8;
            }
            if ((i11 & 16) != 0) {
                C17934C0<DelegateInfo, DelegateInfo.Builder, DelegateInfoOrBuilder> c17934c2 = this.accountInfoBuilder_;
                radioCreationProperties.accountInfo_ = c17934c2 == null ? this.accountInfo_ : (DelegateInfo) c17934c2.m23146b();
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

        private C17934C0<DelegateInfo, DelegateInfo.Builder, DelegateInfoOrBuilder> getAccountInfoFieldBuilder() {
            if (this.accountInfoBuilder_ == null) {
                this.accountInfoBuilder_ = new C17934C0<>(getAccountInfo(), getParentForChildren(), isClean());
                this.accountInfo_ = null;
            }
            return this.accountInfoBuilder_;
        }

        public static final C18007q.b getDescriptor() {
            return PlaybackQueueProto.internal_static_PlaybackQueue_RadioCreationProperties_descriptor;
        }

        private C17934C0<RadioContentReference, RadioContentReference.Builder, RadioContentReferenceOrBuilder> getNowPlayingContentReferenceFieldBuilder() {
            if (this.nowPlayingContentReferenceBuilder_ == null) {
                this.nowPlayingContentReferenceBuilder_ = new C17934C0<>(getNowPlayingContentReference(), getParentForChildren(), isClean());
                this.nowPlayingContentReference_ = null;
            }
            return this.nowPlayingContentReferenceBuilder_;
        }

        private C17934C0<RadioContentReference, RadioContentReference.Builder, RadioContentReferenceOrBuilder> getSeedContentReferenceFieldBuilder() {
            if (this.seedContentReferenceBuilder_ == null) {
                this.seedContentReferenceBuilder_ = new C17934C0<>(getSeedContentReference(), getParentForChildren(), isClean());
                this.seedContentReference_ = null;
            }
            return this.seedContentReferenceBuilder_;
        }

        private void maybeForceBuilderInitialization() {
            if (AbstractC17945I.alwaysUseFieldBuilders) {
                getSeedContentReferenceFieldBuilder();
                getNowPlayingContentReferenceFieldBuilder();
                getAccountInfoFieldBuilder();
            }
        }

        public Builder clearAccountInfo() {
            this.bitField0_ &= -17;
            this.accountInfo_ = null;
            C17934C0<DelegateInfo, DelegateInfo.Builder, DelegateInfoOrBuilder> c17934c0 = this.accountInfoBuilder_;
            if (c17934c0 != null) {
                c17934c0.f57109a = null;
                this.accountInfoBuilder_ = null;
            }
            onChanged();
            return this;
        }

        public Builder clearNowPlayingContentReference() {
            this.bitField0_ &= -9;
            this.nowPlayingContentReference_ = null;
            C17934C0<RadioContentReference, RadioContentReference.Builder, RadioContentReferenceOrBuilder> c17934c0 = this.nowPlayingContentReferenceBuilder_;
            if (c17934c0 != null) {
                c17934c0.f57109a = null;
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
            C17934C0<RadioContentReference, RadioContentReference.Builder, RadioContentReferenceOrBuilder> c17934c0 = this.seedContentReferenceBuilder_;
            if (c17934c0 != null) {
                c17934c0.f57109a = null;
                this.seedContentReferenceBuilder_ = null;
            }
            onChanged();
            return this;
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder
        public DelegateInfo getAccountInfo() {
            C17934C0<DelegateInfo, DelegateInfo.Builder, DelegateInfoOrBuilder> c17934c0 = this.accountInfoBuilder_;
            if (c17934c0 != null) {
                return (DelegateInfo) c17934c0.m23149e();
            }
            DelegateInfo delegateInfo = this.accountInfo_;
            return delegateInfo == null ? DelegateInfo.getDefaultInstance() : delegateInfo;
        }

        public DelegateInfo.Builder getAccountInfoBuilder() {
            this.bitField0_ |= 16;
            onChanged();
            return (DelegateInfo.Builder) getAccountInfoFieldBuilder().m23148d();
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder
        public DelegateInfoOrBuilder getAccountInfoOrBuilder() {
            C17934C0<DelegateInfo, DelegateInfo.Builder, DelegateInfoOrBuilder> c17934c0 = this.accountInfoBuilder_;
            if (c17934c0 != null) {
                return (DelegateInfoOrBuilder) c17934c0.m23150f();
            }
            DelegateInfo delegateInfo = this.accountInfo_;
            return delegateInfo == null ? DelegateInfo.getDefaultInstance() : delegateInfo;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public C18007q.b getDescriptorForType() {
            return PlaybackQueueProto.internal_static_PlaybackQueue_RadioCreationProperties_descriptor;
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder
        public RadioContentReference getNowPlayingContentReference() {
            C17934C0<RadioContentReference, RadioContentReference.Builder, RadioContentReferenceOrBuilder> c17934c0 = this.nowPlayingContentReferenceBuilder_;
            if (c17934c0 != null) {
                return (RadioContentReference) c17934c0.m23149e();
            }
            RadioContentReference radioContentReference = this.nowPlayingContentReference_;
            return radioContentReference == null ? RadioContentReference.getDefaultInstance() : radioContentReference;
        }

        public RadioContentReference.Builder getNowPlayingContentReferenceBuilder() {
            this.bitField0_ |= 8;
            onChanged();
            return (RadioContentReference.Builder) getNowPlayingContentReferenceFieldBuilder().m23148d();
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder
        public RadioContentReferenceOrBuilder getNowPlayingContentReferenceOrBuilder() {
            C17934C0<RadioContentReference, RadioContentReference.Builder, RadioContentReferenceOrBuilder> c17934c0 = this.nowPlayingContentReferenceBuilder_;
            if (c17934c0 != null) {
                return (RadioContentReferenceOrBuilder) c17934c0.m23150f();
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
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.playActivityFeatureName_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder
        public AbstractC17989h getPlayActivityFeatureNameBytes() {
            Object obj = this.playActivityFeatureName_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.playActivityFeatureName_ = hVarM23436g;
            return hVarM23436g;
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder
        public String getPlayActivityQueueGroupingID() {
            Object obj = this.playActivityQueueGroupingID_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.playActivityQueueGroupingID_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder
        public AbstractC17989h getPlayActivityQueueGroupingIDBytes() {
            Object obj = this.playActivityQueueGroupingID_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.playActivityQueueGroupingID_ = hVarM23436g;
            return hVarM23436g;
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder
        public String getPlaybackAuthorizationToken() {
            Object obj = this.playbackAuthorizationToken_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.playbackAuthorizationToken_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder
        public AbstractC17989h getPlaybackAuthorizationTokenBytes() {
            Object obj = this.playbackAuthorizationToken_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.playbackAuthorizationToken_ = hVarM23436g;
            return hVarM23436g;
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder
        public String getRadioStationID() {
            Object obj = this.radioStationID_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.radioStationID_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder
        public AbstractC17989h getRadioStationIDBytes() {
            Object obj = this.radioStationID_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.radioStationID_ = hVarM23436g;
            return hVarM23436g;
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder
        public String getRadioStationURLString() {
            Object obj = this.radioStationURLString_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.radioStationURLString_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder
        public AbstractC17989h getRadioStationURLStringBytes() {
            Object obj = this.radioStationURLString_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.radioStationURLString_ = hVarM23436g;
            return hVarM23436g;
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder
        public RadioContentReference getSeedContentReference() {
            C17934C0<RadioContentReference, RadioContentReference.Builder, RadioContentReferenceOrBuilder> c17934c0 = this.seedContentReferenceBuilder_;
            if (c17934c0 != null) {
                return (RadioContentReference) c17934c0.m23149e();
            }
            RadioContentReference radioContentReference = this.seedContentReference_;
            return radioContentReference == null ? RadioContentReference.getDefaultInstance() : radioContentReference;
        }

        public RadioContentReference.Builder getSeedContentReferenceBuilder() {
            this.bitField0_ |= 4;
            onChanged();
            return (RadioContentReference.Builder) getSeedContentReferenceFieldBuilder().m23148d();
        }

        @Override // com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder
        public RadioContentReferenceOrBuilder getSeedContentReferenceOrBuilder() {
            C17934C0<RadioContentReference, RadioContentReference.Builder, RadioContentReferenceOrBuilder> c17934c0 = this.seedContentReferenceBuilder_;
            if (c17934c0 != null) {
                return (RadioContentReferenceOrBuilder) c17934c0.m23150f();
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

        @Override // com.google.protobuf.AbstractC17945I.b
        public AbstractC17945I.f internalGetFieldAccessorTable() {
            AbstractC17945I.f fVar = PlaybackQueueProto.f49688x84f0d737;
            fVar.m23256c(RadioCreationProperties.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder mergeAccountInfo(DelegateInfo delegateInfo) {
            DelegateInfo delegateInfo2;
            C17934C0<DelegateInfo, DelegateInfo.Builder, DelegateInfoOrBuilder> c17934c0 = this.accountInfoBuilder_;
            if (c17934c0 != null) {
                c17934c0.m23151g(delegateInfo);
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
            C17934C0<RadioContentReference, RadioContentReference.Builder, RadioContentReferenceOrBuilder> c17934c0 = this.nowPlayingContentReferenceBuilder_;
            if (c17934c0 != null) {
                c17934c0.m23151g(radioContentReference);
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
            C17934C0<RadioContentReference, RadioContentReference.Builder, RadioContentReferenceOrBuilder> c17934c0 = this.seedContentReferenceBuilder_;
            if (c17934c0 != null) {
                c17934c0.m23151g(radioContentReference);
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
            C17934C0<DelegateInfo, DelegateInfo.Builder, DelegateInfoOrBuilder> c17934c0 = this.accountInfoBuilder_;
            if (c17934c0 == null) {
                delegateInfo.getClass();
                this.accountInfo_ = delegateInfo;
            } else {
                c17934c0.m23153i(delegateInfo);
            }
            this.bitField0_ |= 16;
            onChanged();
            return this;
        }

        public Builder setNowPlayingContentReference(RadioContentReference radioContentReference) {
            C17934C0<RadioContentReference, RadioContentReference.Builder, RadioContentReferenceOrBuilder> c17934c0 = this.nowPlayingContentReferenceBuilder_;
            if (c17934c0 == null) {
                radioContentReference.getClass();
                this.nowPlayingContentReference_ = radioContentReference;
            } else {
                c17934c0.m23153i(radioContentReference);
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

        public Builder setPlayActivityFeatureNameBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.playActivityFeatureName_ = abstractC17989h;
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

        public Builder setPlayActivityQueueGroupingIDBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.playActivityQueueGroupingID_ = abstractC17989h;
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

        public Builder setPlaybackAuthorizationTokenBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.playbackAuthorizationToken_ = abstractC17989h;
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

        public Builder setRadioStationIDBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.radioStationID_ = abstractC17989h;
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

        public Builder setRadioStationURLStringBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.radioStationURLString_ = abstractC17989h;
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder setSeedContentReference(RadioContentReference radioContentReference) {
            C17934C0<RadioContentReference, RadioContentReference.Builder, RadioContentReferenceOrBuilder> c17934c0 = this.seedContentReferenceBuilder_;
            if (c17934c0 == null) {
                radioContentReference.getClass();
                this.seedContentReference_ = radioContentReference;
            } else {
                c17934c0.m23153i(radioContentReference);
            }
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        public /* synthetic */ Builder(AbstractC17945I.c cVar, int i10) {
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

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
        public Builder addRepeatedField(C18007q.g gVar, Object obj) {
            return (Builder) super.addRepeatedField(gVar, obj);
        }

        @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
        public RadioCreationProperties build() {
            RadioCreationProperties radioCreationPropertiesBuildPartial = buildPartial();
            if (radioCreationPropertiesBuildPartial.isInitialized()) {
                return radioCreationPropertiesBuildPartial;
            }
            throw AbstractC17975a.a.newUninitializedMessageException((InterfaceC17982d0) radioCreationPropertiesBuildPartial);
        }

        @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
        public RadioCreationProperties buildPartial() {
            RadioCreationProperties radioCreationProperties = new RadioCreationProperties(this);
            if (this.bitField0_ != 0) {
                buildPartial0(radioCreationProperties);
            }
            onBuilt();
            return radioCreationProperties;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
        public Builder clearField(C18007q.g gVar) {
            return (Builder) super.clearField(gVar);
        }

        @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public RadioCreationProperties getDefaultInstanceForType() {
            return RadioCreationProperties.getDefaultInstance();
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
            this.radioStationID_ = "";
            this.radioStationURLString_ = "";
            this.seedContentReference_ = null;
            C17934C0<RadioContentReference, RadioContentReference.Builder, RadioContentReferenceOrBuilder> c17934c0 = this.seedContentReferenceBuilder_;
            if (c17934c0 != null) {
                c17934c0.f57109a = null;
                this.seedContentReferenceBuilder_ = null;
            }
            this.nowPlayingContentReference_ = null;
            C17934C0<RadioContentReference, RadioContentReference.Builder, RadioContentReferenceOrBuilder> c17934c1 = this.nowPlayingContentReferenceBuilder_;
            if (c17934c1 != null) {
                c17934c1.f57109a = null;
                this.nowPlayingContentReferenceBuilder_ = null;
            }
            this.accountInfo_ = null;
            C17934C0<DelegateInfo, DelegateInfo.Builder, DelegateInfoOrBuilder> c17934c2 = this.accountInfoBuilder_;
            if (c17934c2 != null) {
                c17934c2.f57109a = null;
                this.accountInfoBuilder_ = null;
            }
            this.playActivityFeatureName_ = "";
            this.playActivityQueueGroupingID_ = "";
            this.playbackAuthorizationToken_ = "";
            return this;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a, com.google.protobuf.AbstractC17977b.a
        /* JADX INFO: renamed from: clone */
        public Builder mo32334clone() {
            return (Builder) super.mo32334clone();
        }

        @Override // com.google.protobuf.AbstractC17975a.a, com.google.protobuf.InterfaceC17982d0.a
        public Builder mergeFrom(InterfaceC17982d0 interfaceC17982d0) {
            if (interfaceC17982d0 instanceof RadioCreationProperties) {
                return mergeFrom((RadioCreationProperties) interfaceC17982d0);
            }
            super.mergeFrom(interfaceC17982d0);
            return this;
        }

        public Builder setAccountInfo(DelegateInfo.Builder builder) {
            C17934C0<DelegateInfo, DelegateInfo.Builder, DelegateInfoOrBuilder> c17934c0 = this.accountInfoBuilder_;
            if (c17934c0 == null) {
                this.accountInfo_ = builder.build();
            } else {
                c17934c0.m23153i(builder.build());
            }
            this.bitField0_ |= 16;
            onChanged();
            return this;
        }

        public Builder setNowPlayingContentReference(RadioContentReference.Builder builder) {
            C17934C0<RadioContentReference, RadioContentReference.Builder, RadioContentReferenceOrBuilder> c17934c0 = this.nowPlayingContentReferenceBuilder_;
            if (c17934c0 == null) {
                this.nowPlayingContentReference_ = builder.build();
            } else {
                c17934c0.m23153i(builder.build());
            }
            this.bitField0_ |= 8;
            onChanged();
            return this;
        }

        public Builder setSeedContentReference(RadioContentReference.Builder builder) {
            C17934C0<RadioContentReference, RadioContentReference.Builder, RadioContentReferenceOrBuilder> c17934c0 = this.seedContentReferenceBuilder_;
            if (c17934c0 == null) {
                this.seedContentReference_ = builder.build();
            } else {
                c17934c0.m23153i(builder.build());
            }
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        private Builder(AbstractC17945I.c cVar) {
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
            mo32335mergeUnknownFields(radioCreationProperties.getUnknownFields());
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
                            if (iMo23461F == 10) {
                                this.radioStationID_ = abstractC17991i.mo23473m();
                                this.bitField0_ |= 1;
                            } else if (iMo23461F == 18) {
                                this.radioStationURLString_ = abstractC17991i.mo23473m();
                                this.bitField0_ |= 2;
                            } else if (iMo23461F == 26) {
                                abstractC17991i.mo23483w(getSeedContentReferenceFieldBuilder().m23148d(), c18021x);
                                this.bitField0_ |= 4;
                            } else if (iMo23461F == 34) {
                                abstractC17991i.mo23483w(getNowPlayingContentReferenceFieldBuilder().m23148d(), c18021x);
                                this.bitField0_ |= 8;
                            } else if (iMo23461F == 42) {
                                abstractC17991i.mo23483w(getAccountInfoFieldBuilder().m23148d(), c18021x);
                                this.bitField0_ |= 16;
                            } else if (iMo23461F == 50) {
                                this.playActivityFeatureName_ = abstractC17991i.mo23473m();
                                this.bitField0_ |= 32;
                            } else if (iMo23461F == 58) {
                                this.playActivityQueueGroupingID_ = abstractC17991i.mo23473m();
                                this.bitField0_ |= 64;
                            } else if (iMo23461F != 66) {
                                if (!super.parseUnknownField(abstractC17991i, c18021x, iMo23461F)) {
                                }
                            } else {
                                this.playbackAuthorizationToken_ = abstractC17991i.mo23473m();
                                this.bitField0_ |= 128;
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

    public /* synthetic */ RadioCreationProperties(Builder builder) {
        this((AbstractC17945I.b<?>) builder);
    }

    public static RadioCreationProperties getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final C18007q.b getDescriptor() {
        return PlaybackQueueProto.internal_static_PlaybackQueue_RadioCreationProperties_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static RadioCreationProperties parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (RadioCreationProperties) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static RadioCreationProperties parseFrom(ByteBuffer byteBuffer) throws C17951L {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InterfaceC18012s0<RadioCreationProperties> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC17975a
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

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17988g0
    public InterfaceC18012s0<RadioCreationProperties> getParserForType() {
        return PARSER;
    }

    @Override // com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder
    public String getPlayActivityFeatureName() {
        Object obj = this.playActivityFeatureName_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
        abstractC17989h.getClass();
        String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
        if (abstractC17989h.mo23444r()) {
            this.playActivityFeatureName_ = strM23438B;
        }
        return strM23438B;
    }

    @Override // com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder
    public AbstractC17989h getPlayActivityFeatureNameBytes() {
        Object obj = this.playActivityFeatureName_;
        if (!(obj instanceof String)) {
            return (AbstractC17989h) obj;
        }
        AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
        this.playActivityFeatureName_ = hVarM23436g;
        return hVarM23436g;
    }

    @Override // com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder
    public String getPlayActivityQueueGroupingID() {
        Object obj = this.playActivityQueueGroupingID_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
        abstractC17989h.getClass();
        String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
        if (abstractC17989h.mo23444r()) {
            this.playActivityQueueGroupingID_ = strM23438B;
        }
        return strM23438B;
    }

    @Override // com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder
    public AbstractC17989h getPlayActivityQueueGroupingIDBytes() {
        Object obj = this.playActivityQueueGroupingID_;
        if (!(obj instanceof String)) {
            return (AbstractC17989h) obj;
        }
        AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
        this.playActivityQueueGroupingID_ = hVarM23436g;
        return hVarM23436g;
    }

    @Override // com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder
    public String getPlaybackAuthorizationToken() {
        Object obj = this.playbackAuthorizationToken_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
        abstractC17989h.getClass();
        String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
        if (abstractC17989h.mo23444r()) {
            this.playbackAuthorizationToken_ = strM23438B;
        }
        return strM23438B;
    }

    @Override // com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder
    public AbstractC17989h getPlaybackAuthorizationTokenBytes() {
        Object obj = this.playbackAuthorizationToken_;
        if (!(obj instanceof String)) {
            return (AbstractC17989h) obj;
        }
        AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
        this.playbackAuthorizationToken_ = hVarM23436g;
        return hVarM23436g;
    }

    @Override // com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder
    public String getRadioStationID() {
        Object obj = this.radioStationID_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
        abstractC17989h.getClass();
        String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
        if (abstractC17989h.mo23444r()) {
            this.radioStationID_ = strM23438B;
        }
        return strM23438B;
    }

    @Override // com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder
    public AbstractC17989h getRadioStationIDBytes() {
        Object obj = this.radioStationID_;
        if (!(obj instanceof String)) {
            return (AbstractC17989h) obj;
        }
        AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
        this.radioStationID_ = hVarM23436g;
        return hVarM23436g;
    }

    @Override // com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder
    public String getRadioStationURLString() {
        Object obj = this.radioStationURLString_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
        abstractC17989h.getClass();
        String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
        if (abstractC17989h.mo23444r()) {
            this.radioStationURLString_ = strM23438B;
        }
        return strM23438B;
    }

    @Override // com.apple.android.music.remoteclient.generated.RadioCreationPropertiesOrBuilder
    public AbstractC17989h getRadioStationURLStringBytes() {
        Object obj = this.radioStationURLString_;
        if (!(obj instanceof String)) {
            return (AbstractC17989h) obj;
        }
        AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
        this.radioStationURLString_ = hVarM23436g;
        return hVarM23436g;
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

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
    public int getSerializedSize() {
        int i10 = this.memoizedSize;
        if (i10 != -1) {
            return i10;
        }
        int iComputeStringSize = (this.bitField0_ & 1) != 0 ? AbstractC17945I.computeStringSize(1, this.radioStationID_) : 0;
        if ((this.bitField0_ & 2) != 0) {
            iComputeStringSize += AbstractC17945I.computeStringSize(2, this.radioStationURLString_);
        }
        if ((this.bitField0_ & 4) != 0) {
            iComputeStringSize += AbstractC17995k.m23572o(3, getSeedContentReference());
        }
        if ((this.bitField0_ & 8) != 0) {
            iComputeStringSize += AbstractC17995k.m23572o(4, getNowPlayingContentReference());
        }
        if ((this.bitField0_ & 16) != 0) {
            iComputeStringSize += AbstractC17995k.m23572o(5, getAccountInfo());
        }
        if ((this.bitField0_ & 32) != 0) {
            iComputeStringSize += AbstractC17945I.computeStringSize(6, this.playActivityFeatureName_);
        }
        if ((this.bitField0_ & 64) != 0) {
            iComputeStringSize += AbstractC17945I.computeStringSize(7, this.playActivityQueueGroupingID_);
        }
        if ((this.bitField0_ & 128) != 0) {
            iComputeStringSize += AbstractC17945I.computeStringSize(8, this.playbackAuthorizationToken_);
        }
        int serializedSize = getUnknownFields().getSerializedSize() + iComputeStringSize;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final C17954M0 getUnknownFields() {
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

    @Override // com.google.protobuf.AbstractC17975a
    public int hashCode() {
        int i10 = this.memoizedHashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = getDescriptor().hashCode() + 779;
        if (hasRadioStationID()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 1, 53) + getRadioStationID().hashCode();
        }
        if (hasRadioStationURLString()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 2, 53) + getRadioStationURLString().hashCode();
        }
        if (hasSeedContentReference()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 3, 53) + getSeedContentReference().hashCode();
        }
        if (hasNowPlayingContentReference()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 4, 53) + getNowPlayingContentReference().hashCode();
        }
        if (hasAccountInfo()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 5, 53) + getAccountInfo().hashCode();
        }
        if (hasPlayActivityFeatureName()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 6, 53) + getPlayActivityFeatureName().hashCode();
        }
        if (hasPlayActivityQueueGroupingID()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 7, 53) + getPlayActivityQueueGroupingID().hashCode();
        }
        if (hasPlaybackAuthorizationToken()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 8, 53) + getPlaybackAuthorizationToken().hashCode();
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.AbstractC17945I
    public AbstractC17945I.f internalGetFieldAccessorTable() {
        AbstractC17945I.f fVar = PlaybackQueueProto.f49688x84f0d737;
        fVar.m23256c(RadioCreationProperties.class, Builder.class);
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
        return new RadioCreationProperties();
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
    public void writeTo(AbstractC17995k abstractC17995k) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            AbstractC17945I.writeString(abstractC17995k, 1, this.radioStationID_);
        }
        if ((this.bitField0_ & 2) != 0) {
            AbstractC17945I.writeString(abstractC17995k, 2, this.radioStationURLString_);
        }
        if ((this.bitField0_ & 4) != 0) {
            abstractC17995k.mo23588J(3, getSeedContentReference());
        }
        if ((this.bitField0_ & 8) != 0) {
            abstractC17995k.mo23588J(4, getNowPlayingContentReference());
        }
        if ((this.bitField0_ & 16) != 0) {
            abstractC17995k.mo23588J(5, getAccountInfo());
        }
        if ((this.bitField0_ & 32) != 0) {
            AbstractC17945I.writeString(abstractC17995k, 6, this.playActivityFeatureName_);
        }
        if ((this.bitField0_ & 64) != 0) {
            AbstractC17945I.writeString(abstractC17995k, 7, this.playActivityQueueGroupingID_);
        }
        if ((this.bitField0_ & 128) != 0) {
            AbstractC17945I.writeString(abstractC17995k, 8, this.playbackAuthorizationToken_);
        }
        getUnknownFields().writeTo(abstractC17995k);
    }

    private RadioCreationProperties(AbstractC17945I.b<?> bVar) {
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

    public static RadioCreationProperties parseFrom(ByteBuffer byteBuffer, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(byteBuffer, c18021x);
    }

    public static RadioCreationProperties parseDelimitedFrom(InputStream inputStream, C18021x c18021x) throws IOException {
        return (RadioCreationProperties) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream, c18021x);
    }

    public static RadioCreationProperties parseFrom(AbstractC17989h abstractC17989h) throws C17951L {
        return PARSER.parseFrom(abstractC17989h);
    }

    @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public RadioCreationProperties getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
    public Builder toBuilder() {
        int i10 = 0;
        return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
    }

    public static RadioCreationProperties parseFrom(AbstractC17989h abstractC17989h, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(abstractC17989h, c18021x);
    }

    @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static RadioCreationProperties parseFrom(byte[] bArr) throws C17951L {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.AbstractC17945I
    public Builder newBuilderForType(AbstractC17945I.c cVar) {
        return new Builder(cVar, 0);
    }

    public static RadioCreationProperties parseFrom(byte[] bArr, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(bArr, c18021x);
    }

    public static RadioCreationProperties parseFrom(InputStream inputStream) throws IOException {
        return (RadioCreationProperties) AbstractC17945I.parseWithIOException(PARSER, inputStream);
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

    public static RadioCreationProperties parseFrom(InputStream inputStream, C18021x c18021x) throws IOException {
        return (RadioCreationProperties) AbstractC17945I.parseWithIOException(PARSER, inputStream, c18021x);
    }

    public static RadioCreationProperties parseFrom(AbstractC17991i abstractC17991i) throws IOException {
        return (RadioCreationProperties) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i);
    }

    public static RadioCreationProperties parseFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws IOException {
        return (RadioCreationProperties) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i, c18021x);
    }
}
