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
public final class SystemPlaybackQueueProtobuf extends I implements SystemPlaybackQueueProtobufOrBuilder {
    public static final int CUSTOMDATA_FIELD_NUMBER = 6;
    public static final int FEATURENAME_FIELD_NUMBER = 4;
    public static final int ISREQUESTINGIMMEDIATEPLAYBACK_FIELD_NUMBER = 3;
    public static final int METRICS_FIELD_NUMBER = 9;
    public static final int REPLACEINTENT_FIELD_NUMBER = 2;
    public static final int TRACKLIST_FIELD_NUMBER = 7;
    public static final int TYPE_FIELD_NUMBER = 1;
    public static final int USERINFO_FIELD_NUMBER = 8;
    private static final long serialVersionUID = 0;
    private int bitField0_;
    private SystemPlaybackCustomDataQueueProtobuf customData_;
    private volatile Object featureName_;
    private boolean isRequestingImmediatePlayback_;
    private byte memoizedIsInitialized;
    private AbstractC4890h metrics_;
    private int replaceIntent_;
    private SystemPlaybackGenericTracklistQueueProtobuf tracklist_;
    private int type_;
    private AbstractC4890h userInfo_;
    private static final SystemPlaybackQueueProtobuf DEFAULT_INSTANCE = new SystemPlaybackQueueProtobuf();

    @Deprecated
    public static final InterfaceC4912s0<SystemPlaybackQueueProtobuf> PARSER = new AbstractC4880c<SystemPlaybackQueueProtobuf>() { // from class: com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.1
        @Override // com.google.protobuf.InterfaceC4912s0
        public SystemPlaybackQueueProtobuf parsePartialFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws L {
            Builder builderNewBuilder = SystemPlaybackQueueProtobuf.newBuilder();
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
    public static final class Builder extends I.b<Builder> implements SystemPlaybackQueueProtobufOrBuilder {
        private int bitField0_;
        private C0<SystemPlaybackCustomDataQueueProtobuf, SystemPlaybackCustomDataQueueProtobuf.Builder, SystemPlaybackCustomDataQueueProtobufOrBuilder> customDataBuilder_;
        private SystemPlaybackCustomDataQueueProtobuf customData_;
        private Object featureName_;
        private boolean isRequestingImmediatePlayback_;
        private AbstractC4890h metrics_;
        private int replaceIntent_;
        private C0<SystemPlaybackGenericTracklistQueueProtobuf, SystemPlaybackGenericTracklistQueueProtobuf.Builder, SystemPlaybackGenericTracklistQueueProtobufOrBuilder> tracklistBuilder_;
        private SystemPlaybackGenericTracklistQueueProtobuf tracklist_;
        private int type_;
        private AbstractC4890h userInfo_;

        public /* synthetic */ Builder(int i10) {
            this();
        }

        private void buildPartial0(SystemPlaybackQueueProtobuf systemPlaybackQueueProtobuf) {
            int i10;
            int i11 = this.bitField0_;
            if ((i11 & 1) != 0) {
                systemPlaybackQueueProtobuf.type_ = this.type_;
                i10 = 1;
            } else {
                i10 = 0;
            }
            if ((i11 & 2) != 0) {
                systemPlaybackQueueProtobuf.replaceIntent_ = this.replaceIntent_;
                i10 |= 2;
            }
            if ((i11 & 4) != 0) {
                systemPlaybackQueueProtobuf.isRequestingImmediatePlayback_ = this.isRequestingImmediatePlayback_;
                i10 |= 4;
            }
            if ((i11 & 8) != 0) {
                systemPlaybackQueueProtobuf.featureName_ = this.featureName_;
                i10 |= 8;
            }
            if ((i11 & 16) != 0) {
                C0<SystemPlaybackCustomDataQueueProtobuf, SystemPlaybackCustomDataQueueProtobuf.Builder, SystemPlaybackCustomDataQueueProtobufOrBuilder> c10 = this.customDataBuilder_;
                systemPlaybackQueueProtobuf.customData_ = c10 == null ? this.customData_ : (SystemPlaybackCustomDataQueueProtobuf) c10.b();
                i10 |= 16;
            }
            if ((i11 & 32) != 0) {
                C0<SystemPlaybackGenericTracklistQueueProtobuf, SystemPlaybackGenericTracklistQueueProtobuf.Builder, SystemPlaybackGenericTracklistQueueProtobufOrBuilder> c11 = this.tracklistBuilder_;
                systemPlaybackQueueProtobuf.tracklist_ = c11 == null ? this.tracklist_ : (SystemPlaybackGenericTracklistQueueProtobuf) c11.b();
                i10 |= 32;
            }
            if ((i11 & 64) != 0) {
                systemPlaybackQueueProtobuf.userInfo_ = this.userInfo_;
                i10 |= 64;
            }
            if ((i11 & 128) != 0) {
                systemPlaybackQueueProtobuf.metrics_ = this.metrics_;
                i10 |= 128;
            }
            systemPlaybackQueueProtobuf.bitField0_ |= i10;
        }

        private C0<SystemPlaybackCustomDataQueueProtobuf, SystemPlaybackCustomDataQueueProtobuf.Builder, SystemPlaybackCustomDataQueueProtobufOrBuilder> getCustomDataFieldBuilder() {
            if (this.customDataBuilder_ == null) {
                this.customDataBuilder_ = new C0<>(getCustomData(), getParentForChildren(), isClean());
                this.customData_ = null;
            }
            return this.customDataBuilder_;
        }

        public static final C4908q.b getDescriptor() {
            return MRPlaybackQueueProto.internal_static_SystemPlaybackQueueProtobuf_descriptor;
        }

        private C0<SystemPlaybackGenericTracklistQueueProtobuf, SystemPlaybackGenericTracklistQueueProtobuf.Builder, SystemPlaybackGenericTracklistQueueProtobufOrBuilder> getTracklistFieldBuilder() {
            if (this.tracklistBuilder_ == null) {
                this.tracklistBuilder_ = new C0<>(getTracklist(), getParentForChildren(), isClean());
                this.tracklist_ = null;
            }
            return this.tracklistBuilder_;
        }

        private void maybeForceBuilderInitialization() {
            if (I.alwaysUseFieldBuilders) {
                getCustomDataFieldBuilder();
                getTracklistFieldBuilder();
            }
        }

        public Builder clearCustomData() {
            this.bitField0_ &= -17;
            this.customData_ = null;
            C0<SystemPlaybackCustomDataQueueProtobuf, SystemPlaybackCustomDataQueueProtobuf.Builder, SystemPlaybackCustomDataQueueProtobufOrBuilder> c10 = this.customDataBuilder_;
            if (c10 != null) {
                c10.f55632a = null;
                this.customDataBuilder_ = null;
            }
            onChanged();
            return this;
        }

        public Builder clearFeatureName() {
            this.featureName_ = SystemPlaybackQueueProtobuf.getDefaultInstance().getFeatureName();
            this.bitField0_ &= -9;
            onChanged();
            return this;
        }

        public Builder clearIsRequestingImmediatePlayback() {
            this.bitField0_ &= -5;
            this.isRequestingImmediatePlayback_ = false;
            onChanged();
            return this;
        }

        public Builder clearMetrics() {
            this.bitField0_ &= -129;
            this.metrics_ = SystemPlaybackQueueProtobuf.getDefaultInstance().getMetrics();
            onChanged();
            return this;
        }

        public Builder clearReplaceIntent() {
            this.bitField0_ &= -3;
            this.replaceIntent_ = 1;
            onChanged();
            return this;
        }

        public Builder clearTracklist() {
            this.bitField0_ &= -33;
            this.tracklist_ = null;
            C0<SystemPlaybackGenericTracklistQueueProtobuf, SystemPlaybackGenericTracklistQueueProtobuf.Builder, SystemPlaybackGenericTracklistQueueProtobufOrBuilder> c10 = this.tracklistBuilder_;
            if (c10 != null) {
                c10.f55632a = null;
                this.tracklistBuilder_ = null;
            }
            onChanged();
            return this;
        }

        public Builder clearType() {
            this.bitField0_ &= -2;
            this.type_ = 1;
            onChanged();
            return this;
        }

        public Builder clearUserInfo() {
            this.bitField0_ &= -65;
            this.userInfo_ = SystemPlaybackQueueProtobuf.getDefaultInstance().getUserInfo();
            onChanged();
            return this;
        }

        @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufOrBuilder
        public SystemPlaybackCustomDataQueueProtobuf getCustomData() {
            C0<SystemPlaybackCustomDataQueueProtobuf, SystemPlaybackCustomDataQueueProtobuf.Builder, SystemPlaybackCustomDataQueueProtobufOrBuilder> c10 = this.customDataBuilder_;
            if (c10 != null) {
                return (SystemPlaybackCustomDataQueueProtobuf) c10.e();
            }
            SystemPlaybackCustomDataQueueProtobuf systemPlaybackCustomDataQueueProtobuf = this.customData_;
            return systemPlaybackCustomDataQueueProtobuf == null ? SystemPlaybackCustomDataQueueProtobuf.getDefaultInstance() : systemPlaybackCustomDataQueueProtobuf;
        }

        public SystemPlaybackCustomDataQueueProtobuf.Builder getCustomDataBuilder() {
            this.bitField0_ |= 16;
            onChanged();
            return (SystemPlaybackCustomDataQueueProtobuf.Builder) getCustomDataFieldBuilder().d();
        }

        @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufOrBuilder
        public SystemPlaybackCustomDataQueueProtobufOrBuilder getCustomDataOrBuilder() {
            C0<SystemPlaybackCustomDataQueueProtobuf, SystemPlaybackCustomDataQueueProtobuf.Builder, SystemPlaybackCustomDataQueueProtobufOrBuilder> c10 = this.customDataBuilder_;
            if (c10 != null) {
                return (SystemPlaybackCustomDataQueueProtobufOrBuilder) c10.f();
            }
            SystemPlaybackCustomDataQueueProtobuf systemPlaybackCustomDataQueueProtobuf = this.customData_;
            return systemPlaybackCustomDataQueueProtobuf == null ? SystemPlaybackCustomDataQueueProtobuf.getDefaultInstance() : systemPlaybackCustomDataQueueProtobuf;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public C4908q.b getDescriptorForType() {
            return MRPlaybackQueueProto.internal_static_SystemPlaybackQueueProtobuf_descriptor;
        }

        @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufOrBuilder
        public String getFeatureName() {
            Object obj = this.featureName_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.featureName_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufOrBuilder
        public AbstractC4890h getFeatureNameBytes() {
            Object obj = this.featureName_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.featureName_ = c0647hG;
            return c0647hG;
        }

        @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufOrBuilder
        public boolean getIsRequestingImmediatePlayback() {
            return this.isRequestingImmediatePlayback_;
        }

        @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufOrBuilder
        public AbstractC4890h getMetrics() {
            return this.metrics_;
        }

        @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufOrBuilder
        public SystemPlaybackQueueReplaceIntent getReplaceIntent() {
            SystemPlaybackQueueReplaceIntent systemPlaybackQueueReplaceIntentForNumber = SystemPlaybackQueueReplaceIntent.forNumber(this.replaceIntent_);
            return systemPlaybackQueueReplaceIntentForNumber == null ? SystemPlaybackQueueReplaceIntent.SystemPlaybackQueueReplaceIntentNonDestructive : systemPlaybackQueueReplaceIntentForNumber;
        }

        @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufOrBuilder
        public SystemPlaybackGenericTracklistQueueProtobuf getTracklist() {
            C0<SystemPlaybackGenericTracklistQueueProtobuf, SystemPlaybackGenericTracklistQueueProtobuf.Builder, SystemPlaybackGenericTracklistQueueProtobufOrBuilder> c10 = this.tracklistBuilder_;
            if (c10 != null) {
                return (SystemPlaybackGenericTracklistQueueProtobuf) c10.e();
            }
            SystemPlaybackGenericTracklistQueueProtobuf systemPlaybackGenericTracklistQueueProtobuf = this.tracklist_;
            return systemPlaybackGenericTracklistQueueProtobuf == null ? SystemPlaybackGenericTracklistQueueProtobuf.getDefaultInstance() : systemPlaybackGenericTracklistQueueProtobuf;
        }

        public SystemPlaybackGenericTracklistQueueProtobuf.Builder getTracklistBuilder() {
            this.bitField0_ |= 32;
            onChanged();
            return (SystemPlaybackGenericTracklistQueueProtobuf.Builder) getTracklistFieldBuilder().d();
        }

        @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufOrBuilder
        public SystemPlaybackGenericTracklistQueueProtobufOrBuilder getTracklistOrBuilder() {
            C0<SystemPlaybackGenericTracklistQueueProtobuf, SystemPlaybackGenericTracklistQueueProtobuf.Builder, SystemPlaybackGenericTracklistQueueProtobufOrBuilder> c10 = this.tracklistBuilder_;
            if (c10 != null) {
                return (SystemPlaybackGenericTracklistQueueProtobufOrBuilder) c10.f();
            }
            SystemPlaybackGenericTracklistQueueProtobuf systemPlaybackGenericTracklistQueueProtobuf = this.tracklist_;
            return systemPlaybackGenericTracklistQueueProtobuf == null ? SystemPlaybackGenericTracklistQueueProtobuf.getDefaultInstance() : systemPlaybackGenericTracklistQueueProtobuf;
        }

        @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufOrBuilder
        public SystemPlaybackQueueType getType() {
            SystemPlaybackQueueType systemPlaybackQueueTypeForNumber = SystemPlaybackQueueType.forNumber(this.type_);
            return systemPlaybackQueueTypeForNumber == null ? SystemPlaybackQueueType.SystemPlaybackQueueTypeUnknown : systemPlaybackQueueTypeForNumber;
        }

        @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufOrBuilder
        public AbstractC4890h getUserInfo() {
            return this.userInfo_;
        }

        @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufOrBuilder
        public boolean hasCustomData() {
            return (this.bitField0_ & 16) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufOrBuilder
        public boolean hasFeatureName() {
            return (this.bitField0_ & 8) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufOrBuilder
        public boolean hasIsRequestingImmediatePlayback() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufOrBuilder
        public boolean hasMetrics() {
            return (this.bitField0_ & 128) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufOrBuilder
        public boolean hasReplaceIntent() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufOrBuilder
        public boolean hasTracklist() {
            return (this.bitField0_ & 32) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufOrBuilder
        public boolean hasType() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufOrBuilder
        public boolean hasUserInfo() {
            return (this.bitField0_ & 64) != 0;
        }

        @Override // com.google.protobuf.I.b
        public I.f internalGetFieldAccessorTable() {
            I.f fVar = MRPlaybackQueueProto.internal_static_SystemPlaybackQueueProtobuf_fieldAccessorTable;
            fVar.c(SystemPlaybackQueueProtobuf.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            if (hasType()) {
                return !hasCustomData() || getCustomData().isInitialized();
            }
            return false;
        }

        public Builder mergeCustomData(SystemPlaybackCustomDataQueueProtobuf systemPlaybackCustomDataQueueProtobuf) {
            SystemPlaybackCustomDataQueueProtobuf systemPlaybackCustomDataQueueProtobuf2;
            C0<SystemPlaybackCustomDataQueueProtobuf, SystemPlaybackCustomDataQueueProtobuf.Builder, SystemPlaybackCustomDataQueueProtobufOrBuilder> c10 = this.customDataBuilder_;
            if (c10 != null) {
                c10.g(systemPlaybackCustomDataQueueProtobuf);
            } else if ((this.bitField0_ & 16) == 0 || (systemPlaybackCustomDataQueueProtobuf2 = this.customData_) == null || systemPlaybackCustomDataQueueProtobuf2 == SystemPlaybackCustomDataQueueProtobuf.getDefaultInstance()) {
                this.customData_ = systemPlaybackCustomDataQueueProtobuf;
            } else {
                getCustomDataBuilder().mergeFrom(systemPlaybackCustomDataQueueProtobuf);
            }
            this.bitField0_ |= 16;
            onChanged();
            return this;
        }

        public Builder mergeTracklist(SystemPlaybackGenericTracklistQueueProtobuf systemPlaybackGenericTracklistQueueProtobuf) {
            SystemPlaybackGenericTracklistQueueProtobuf systemPlaybackGenericTracklistQueueProtobuf2;
            C0<SystemPlaybackGenericTracklistQueueProtobuf, SystemPlaybackGenericTracklistQueueProtobuf.Builder, SystemPlaybackGenericTracklistQueueProtobufOrBuilder> c10 = this.tracklistBuilder_;
            if (c10 != null) {
                c10.g(systemPlaybackGenericTracklistQueueProtobuf);
            } else if ((this.bitField0_ & 32) == 0 || (systemPlaybackGenericTracklistQueueProtobuf2 = this.tracklist_) == null || systemPlaybackGenericTracklistQueueProtobuf2 == SystemPlaybackGenericTracklistQueueProtobuf.getDefaultInstance()) {
                this.tracklist_ = systemPlaybackGenericTracklistQueueProtobuf;
            } else {
                getTracklistBuilder().mergeFrom(systemPlaybackGenericTracklistQueueProtobuf);
            }
            this.bitField0_ |= 32;
            onChanged();
            return this;
        }

        public Builder setCustomData(SystemPlaybackCustomDataQueueProtobuf systemPlaybackCustomDataQueueProtobuf) {
            C0<SystemPlaybackCustomDataQueueProtobuf, SystemPlaybackCustomDataQueueProtobuf.Builder, SystemPlaybackCustomDataQueueProtobufOrBuilder> c10 = this.customDataBuilder_;
            if (c10 == null) {
                systemPlaybackCustomDataQueueProtobuf.getClass();
                this.customData_ = systemPlaybackCustomDataQueueProtobuf;
            } else {
                c10.i(systemPlaybackCustomDataQueueProtobuf);
            }
            this.bitField0_ |= 16;
            onChanged();
            return this;
        }

        public Builder setFeatureName(String str) {
            str.getClass();
            this.featureName_ = str;
            this.bitField0_ |= 8;
            onChanged();
            return this;
        }

        public Builder setFeatureNameBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            this.featureName_ = abstractC4890h;
            this.bitField0_ |= 8;
            onChanged();
            return this;
        }

        public Builder setIsRequestingImmediatePlayback(boolean z10) {
            this.isRequestingImmediatePlayback_ = z10;
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        public Builder setMetrics(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            this.metrics_ = abstractC4890h;
            this.bitField0_ |= 128;
            onChanged();
            return this;
        }

        public Builder setReplaceIntent(SystemPlaybackQueueReplaceIntent systemPlaybackQueueReplaceIntent) {
            systemPlaybackQueueReplaceIntent.getClass();
            this.bitField0_ |= 2;
            this.replaceIntent_ = systemPlaybackQueueReplaceIntent.getNumber();
            onChanged();
            return this;
        }

        public Builder setTracklist(SystemPlaybackGenericTracklistQueueProtobuf systemPlaybackGenericTracklistQueueProtobuf) {
            C0<SystemPlaybackGenericTracklistQueueProtobuf, SystemPlaybackGenericTracklistQueueProtobuf.Builder, SystemPlaybackGenericTracklistQueueProtobufOrBuilder> c10 = this.tracklistBuilder_;
            if (c10 == null) {
                systemPlaybackGenericTracklistQueueProtobuf.getClass();
                this.tracklist_ = systemPlaybackGenericTracklistQueueProtobuf;
            } else {
                c10.i(systemPlaybackGenericTracklistQueueProtobuf);
            }
            this.bitField0_ |= 32;
            onChanged();
            return this;
        }

        public Builder setType(SystemPlaybackQueueType systemPlaybackQueueType) {
            systemPlaybackQueueType.getClass();
            this.bitField0_ |= 1;
            this.type_ = systemPlaybackQueueType.getNumber();
            onChanged();
            return this;
        }

        public Builder setUserInfo(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            this.userInfo_ = abstractC4890h;
            this.bitField0_ |= 64;
            onChanged();
            return this;
        }

        public /* synthetic */ Builder(I.c cVar, int i10) {
            this(cVar);
        }

        private Builder() {
            this.type_ = 1;
            this.replaceIntent_ = 1;
            this.featureName_ = "";
            AbstractC4890h.C0647h c0647h = AbstractC4890h.f55854b;
            this.userInfo_ = c0647h;
            this.metrics_ = c0647h;
            maybeForceBuilderInitialization();
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder addRepeatedField(C4908q.g gVar, Object obj) {
            return (Builder) super.addRepeatedField(gVar, obj);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public SystemPlaybackQueueProtobuf build() {
            SystemPlaybackQueueProtobuf systemPlaybackQueueProtobufBuildPartial = buildPartial();
            if (systemPlaybackQueueProtobufBuildPartial.isInitialized()) {
                return systemPlaybackQueueProtobufBuildPartial;
            }
            throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) systemPlaybackQueueProtobufBuildPartial);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public SystemPlaybackQueueProtobuf buildPartial() {
            SystemPlaybackQueueProtobuf systemPlaybackQueueProtobuf = new SystemPlaybackQueueProtobuf(this);
            if (this.bitField0_ != 0) {
                buildPartial0(systemPlaybackQueueProtobuf);
            }
            onBuilt();
            return systemPlaybackQueueProtobuf;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder clearField(C4908q.g gVar) {
            return (Builder) super.clearField(gVar);
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public SystemPlaybackQueueProtobuf getDefaultInstanceForType() {
            return SystemPlaybackQueueProtobuf.getDefaultInstance();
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
            this.type_ = 1;
            this.replaceIntent_ = 1;
            this.isRequestingImmediatePlayback_ = false;
            this.featureName_ = "";
            this.customData_ = null;
            C0<SystemPlaybackCustomDataQueueProtobuf, SystemPlaybackCustomDataQueueProtobuf.Builder, SystemPlaybackCustomDataQueueProtobufOrBuilder> c10 = this.customDataBuilder_;
            if (c10 != null) {
                c10.f55632a = null;
                this.customDataBuilder_ = null;
            }
            this.tracklist_ = null;
            C0<SystemPlaybackGenericTracklistQueueProtobuf, SystemPlaybackGenericTracklistQueueProtobuf.Builder, SystemPlaybackGenericTracklistQueueProtobufOrBuilder> c11 = this.tracklistBuilder_;
            if (c11 != null) {
                c11.f55632a = null;
                this.tracklistBuilder_ = null;
            }
            AbstractC4890h.C0647h c0647h = AbstractC4890h.f55854b;
            this.userInfo_ = c0647h;
            this.metrics_ = c0647h;
            return this;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public Builder mo29clone() {
            return (Builder) super.mo29clone();
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public Builder mergeFrom(InterfaceC4883d0 interfaceC4883d0) {
            if (interfaceC4883d0 instanceof SystemPlaybackQueueProtobuf) {
                return mergeFrom((SystemPlaybackQueueProtobuf) interfaceC4883d0);
            }
            super.mergeFrom(interfaceC4883d0);
            return this;
        }

        public Builder setCustomData(SystemPlaybackCustomDataQueueProtobuf.Builder builder) {
            C0<SystemPlaybackCustomDataQueueProtobuf, SystemPlaybackCustomDataQueueProtobuf.Builder, SystemPlaybackCustomDataQueueProtobufOrBuilder> c10 = this.customDataBuilder_;
            if (c10 == null) {
                this.customData_ = builder.build();
            } else {
                c10.i(builder.build());
            }
            this.bitField0_ |= 16;
            onChanged();
            return this;
        }

        public Builder setTracklist(SystemPlaybackGenericTracklistQueueProtobuf.Builder builder) {
            C0<SystemPlaybackGenericTracklistQueueProtobuf, SystemPlaybackGenericTracklistQueueProtobuf.Builder, SystemPlaybackGenericTracklistQueueProtobufOrBuilder> c10 = this.tracklistBuilder_;
            if (c10 == null) {
                this.tracklist_ = builder.build();
            } else {
                c10.i(builder.build());
            }
            this.bitField0_ |= 32;
            onChanged();
            return this;
        }

        private Builder(I.c cVar) {
            super(cVar);
            this.type_ = 1;
            this.replaceIntent_ = 1;
            this.featureName_ = "";
            AbstractC4890h.C0647h c0647h = AbstractC4890h.f55854b;
            this.userInfo_ = c0647h;
            this.metrics_ = c0647h;
            maybeForceBuilderInitialization();
        }

        public Builder mergeFrom(SystemPlaybackQueueProtobuf systemPlaybackQueueProtobuf) {
            if (systemPlaybackQueueProtobuf == SystemPlaybackQueueProtobuf.getDefaultInstance()) {
                return this;
            }
            if (systemPlaybackQueueProtobuf.hasType()) {
                setType(systemPlaybackQueueProtobuf.getType());
            }
            if (systemPlaybackQueueProtobuf.hasReplaceIntent()) {
                setReplaceIntent(systemPlaybackQueueProtobuf.getReplaceIntent());
            }
            if (systemPlaybackQueueProtobuf.hasIsRequestingImmediatePlayback()) {
                setIsRequestingImmediatePlayback(systemPlaybackQueueProtobuf.getIsRequestingImmediatePlayback());
            }
            if (systemPlaybackQueueProtobuf.hasFeatureName()) {
                this.featureName_ = systemPlaybackQueueProtobuf.featureName_;
                this.bitField0_ |= 8;
                onChanged();
            }
            if (systemPlaybackQueueProtobuf.hasCustomData()) {
                mergeCustomData(systemPlaybackQueueProtobuf.getCustomData());
            }
            if (systemPlaybackQueueProtobuf.hasTracklist()) {
                mergeTracklist(systemPlaybackQueueProtobuf.getTracklist());
            }
            if (systemPlaybackQueueProtobuf.hasUserInfo()) {
                setUserInfo(systemPlaybackQueueProtobuf.getUserInfo());
            }
            if (systemPlaybackQueueProtobuf.hasMetrics()) {
                setMetrics(systemPlaybackQueueProtobuf.getMetrics());
            }
            mo30mergeUnknownFields(systemPlaybackQueueProtobuf.getUnknownFields());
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
                                if (SystemPlaybackQueueType.forNumber(iO) == null) {
                                    mergeUnknownVarintField(1, iO);
                                } else {
                                    this.type_ = iO;
                                    this.bitField0_ |= 1;
                                }
                            } else if (iF == 16) {
                                int iO2 = abstractC4892i.o();
                                if (SystemPlaybackQueueReplaceIntent.forNumber(iO2) == null) {
                                    mergeUnknownVarintField(2, iO2);
                                } else {
                                    this.replaceIntent_ = iO2;
                                    this.bitField0_ |= 2;
                                }
                            } else if (iF == 24) {
                                this.isRequestingImmediatePlayback_ = abstractC4892i.l();
                                this.bitField0_ |= 4;
                            } else if (iF == 34) {
                                this.featureName_ = abstractC4892i.m();
                                this.bitField0_ |= 8;
                            } else if (iF == 50) {
                                abstractC4892i.w(getCustomDataFieldBuilder().d(), c4919x);
                                this.bitField0_ |= 16;
                            } else if (iF == 58) {
                                abstractC4892i.w(getTracklistFieldBuilder().d(), c4919x);
                                this.bitField0_ |= 32;
                            } else if (iF == 66) {
                                this.userInfo_ = abstractC4892i.m();
                                this.bitField0_ |= 64;
                            } else if (iF != 74) {
                                if (!super.parseUnknownField(abstractC4892i, c4919x, iF)) {
                                }
                            } else {
                                this.metrics_ = abstractC4892i.m();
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

    /* JADX INFO: compiled from: MusicApp */
    public static final class SystemPlaybackCustomDataQueueProtobuf extends I implements SystemPlaybackCustomDataQueueProtobufOrBuilder {
        public static final int DATA_FIELD_NUMBER = 2;
        public static final int IDENTIFIER_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private int bitField0_;
        private AbstractC4890h data_;
        private volatile Object identifier_;
        private byte memoizedIsInitialized;
        private static final SystemPlaybackCustomDataQueueProtobuf DEFAULT_INSTANCE = new SystemPlaybackCustomDataQueueProtobuf();

        @Deprecated
        public static final InterfaceC4912s0<SystemPlaybackCustomDataQueueProtobuf> PARSER = new AbstractC4880c<SystemPlaybackCustomDataQueueProtobuf>() { // from class: com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf.1
            @Override // com.google.protobuf.InterfaceC4912s0
            public SystemPlaybackCustomDataQueueProtobuf parsePartialFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws L {
                Builder builderNewBuilder = SystemPlaybackCustomDataQueueProtobuf.newBuilder();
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
        public static final class Builder extends I.b<Builder> implements SystemPlaybackCustomDataQueueProtobufOrBuilder {
            private int bitField0_;
            private AbstractC4890h data_;
            private Object identifier_;

            public /* synthetic */ Builder(int i10) {
                this();
            }

            private void buildPartial0(SystemPlaybackCustomDataQueueProtobuf systemPlaybackCustomDataQueueProtobuf) {
                int i10;
                int i11 = this.bitField0_;
                if ((i11 & 1) != 0) {
                    systemPlaybackCustomDataQueueProtobuf.identifier_ = this.identifier_;
                    i10 = 1;
                } else {
                    i10 = 0;
                }
                if ((i11 & 2) != 0) {
                    systemPlaybackCustomDataQueueProtobuf.data_ = this.data_;
                    i10 |= 2;
                }
                systemPlaybackCustomDataQueueProtobuf.bitField0_ |= i10;
            }

            public static final C4908q.b getDescriptor() {
                return MRPlaybackQueueProto.internal_static_SystemPlaybackQueueProtobuf_SystemPlaybackCustomDataQueueProtobuf_descriptor;
            }

            public Builder clearData() {
                this.bitField0_ &= -3;
                this.data_ = SystemPlaybackCustomDataQueueProtobuf.getDefaultInstance().getData();
                onChanged();
                return this;
            }

            public Builder clearIdentifier() {
                this.identifier_ = SystemPlaybackCustomDataQueueProtobuf.getDefaultInstance().getIdentifier();
                this.bitField0_ &= -2;
                onChanged();
                return this;
            }

            @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobufOrBuilder
            public AbstractC4890h getData() {
                return this.data_;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public C4908q.b getDescriptorForType() {
                return MRPlaybackQueueProto.internal_static_SystemPlaybackQueueProtobuf_SystemPlaybackCustomDataQueueProtobuf_descriptor;
            }

            @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobufOrBuilder
            public String getIdentifier() {
                Object obj = this.identifier_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
                abstractC4890h.getClass();
                String strB = abstractC4890h.B(K.f55772a);
                if (abstractC4890h.r()) {
                    this.identifier_ = strB;
                }
                return strB;
            }

            @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobufOrBuilder
            public AbstractC4890h getIdentifierBytes() {
                Object obj = this.identifier_;
                if (!(obj instanceof String)) {
                    return (AbstractC4890h) obj;
                }
                AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
                this.identifier_ = c0647hG;
                return c0647hG;
            }

            @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobufOrBuilder
            public boolean hasData() {
                return (this.bitField0_ & 2) != 0;
            }

            @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobufOrBuilder
            public boolean hasIdentifier() {
                return (this.bitField0_ & 1) != 0;
            }

            @Override // com.google.protobuf.I.b
            public I.f internalGetFieldAccessorTable() {
                I.f fVar = MRPlaybackQueueProto.internal_static_SystemPlaybackQueueProtobuf_SystemPlaybackCustomDataQueueProtobuf_fieldAccessorTable;
                fVar.c(SystemPlaybackCustomDataQueueProtobuf.class, Builder.class);
                return fVar;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final boolean isInitialized() {
                return hasIdentifier() && hasData();
            }

            public Builder setData(AbstractC4890h abstractC4890h) {
                abstractC4890h.getClass();
                this.data_ = abstractC4890h;
                this.bitField0_ |= 2;
                onChanged();
                return this;
            }

            public Builder setIdentifier(String str) {
                str.getClass();
                this.identifier_ = str;
                this.bitField0_ |= 1;
                onChanged();
                return this;
            }

            public Builder setIdentifierBytes(AbstractC4890h abstractC4890h) {
                abstractC4890h.getClass();
                this.identifier_ = abstractC4890h;
                this.bitField0_ |= 1;
                onChanged();
                return this;
            }

            public /* synthetic */ Builder(I.c cVar, int i10) {
                this(cVar);
            }

            private Builder() {
                this.identifier_ = "";
                this.data_ = AbstractC4890h.f55854b;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public Builder addRepeatedField(C4908q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
            public SystemPlaybackCustomDataQueueProtobuf build() {
                SystemPlaybackCustomDataQueueProtobuf systemPlaybackCustomDataQueueProtobufBuildPartial = buildPartial();
                if (systemPlaybackCustomDataQueueProtobufBuildPartial.isInitialized()) {
                    return systemPlaybackCustomDataQueueProtobufBuildPartial;
                }
                throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) systemPlaybackCustomDataQueueProtobufBuildPartial);
            }

            @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
            public SystemPlaybackCustomDataQueueProtobuf buildPartial() {
                SystemPlaybackCustomDataQueueProtobuf systemPlaybackCustomDataQueueProtobuf = new SystemPlaybackCustomDataQueueProtobuf(this);
                if (this.bitField0_ != 0) {
                    buildPartial0(systemPlaybackCustomDataQueueProtobuf);
                }
                onBuilt();
                return systemPlaybackCustomDataQueueProtobuf;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public Builder clearField(C4908q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public SystemPlaybackCustomDataQueueProtobuf getDefaultInstanceForType() {
                return SystemPlaybackCustomDataQueueProtobuf.getDefaultInstance();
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
                this.identifier_ = "";
                this.data_ = AbstractC4890h.f55854b;
                return this;
            }

            private Builder(I.c cVar) {
                super(cVar);
                this.identifier_ = "";
                this.data_ = AbstractC4890h.f55854b;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public Builder mo29clone() {
                return (Builder) super.mo29clone();
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
            public Builder mergeFrom(InterfaceC4883d0 interfaceC4883d0) {
                if (interfaceC4883d0 instanceof SystemPlaybackCustomDataQueueProtobuf) {
                    return mergeFrom((SystemPlaybackCustomDataQueueProtobuf) interfaceC4883d0);
                }
                super.mergeFrom(interfaceC4883d0);
                return this;
            }

            public Builder mergeFrom(SystemPlaybackCustomDataQueueProtobuf systemPlaybackCustomDataQueueProtobuf) {
                if (systemPlaybackCustomDataQueueProtobuf == SystemPlaybackCustomDataQueueProtobuf.getDefaultInstance()) {
                    return this;
                }
                if (systemPlaybackCustomDataQueueProtobuf.hasIdentifier()) {
                    this.identifier_ = systemPlaybackCustomDataQueueProtobuf.identifier_;
                    this.bitField0_ |= 1;
                    onChanged();
                }
                if (systemPlaybackCustomDataQueueProtobuf.hasData()) {
                    setData(systemPlaybackCustomDataQueueProtobuf.getData());
                }
                mo30mergeUnknownFields(systemPlaybackCustomDataQueueProtobuf.getUnknownFields());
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
                                    this.identifier_ = abstractC4892i.m();
                                    this.bitField0_ |= 1;
                                } else if (iF != 18) {
                                    if (!super.parseUnknownField(abstractC4892i, c4919x, iF)) {
                                    }
                                } else {
                                    this.data_ = abstractC4892i.m();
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

        public /* synthetic */ SystemPlaybackCustomDataQueueProtobuf(Builder builder) {
            this((I.b<?>) builder);
        }

        public static SystemPlaybackCustomDataQueueProtobuf getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final C4908q.b getDescriptor() {
            return MRPlaybackQueueProto.internal_static_SystemPlaybackQueueProtobuf_SystemPlaybackCustomDataQueueProtobuf_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static SystemPlaybackCustomDataQueueProtobuf parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (SystemPlaybackCustomDataQueueProtobuf) I.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static SystemPlaybackCustomDataQueueProtobuf parseFrom(ByteBuffer byteBuffer) throws L {
            return PARSER.parseFrom(byteBuffer);
        }

        public static InterfaceC4912s0<SystemPlaybackCustomDataQueueProtobuf> parser() {
            return PARSER;
        }

        @Override // com.google.protobuf.AbstractC4876a
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof SystemPlaybackCustomDataQueueProtobuf)) {
                return super.equals(obj);
            }
            SystemPlaybackCustomDataQueueProtobuf systemPlaybackCustomDataQueueProtobuf = (SystemPlaybackCustomDataQueueProtobuf) obj;
            if (hasIdentifier() != systemPlaybackCustomDataQueueProtobuf.hasIdentifier()) {
                return false;
            }
            if ((!hasIdentifier() || getIdentifier().equals(systemPlaybackCustomDataQueueProtobuf.getIdentifier())) && hasData() == systemPlaybackCustomDataQueueProtobuf.hasData()) {
                return (!hasData() || getData().equals(systemPlaybackCustomDataQueueProtobuf.getData())) && getUnknownFields().equals(systemPlaybackCustomDataQueueProtobuf.getUnknownFields());
            }
            return false;
        }

        @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobufOrBuilder
        public AbstractC4890h getData() {
            return this.data_;
        }

        @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobufOrBuilder
        public String getIdentifier() {
            Object obj = this.identifier_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.identifier_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobufOrBuilder
        public AbstractC4890h getIdentifierBytes() {
            Object obj = this.identifier_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.identifier_ = c0647hG;
            return c0647hG;
        }

        @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
        public InterfaceC4912s0<SystemPlaybackCustomDataQueueProtobuf> getParserForType() {
            return PARSER;
        }

        @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
        public int getSerializedSize() {
            int i10 = this.memoizedSize;
            if (i10 != -1) {
                return i10;
            }
            int iComputeStringSize = (this.bitField0_ & 1) != 0 ? I.computeStringSize(1, this.identifier_) : 0;
            if ((this.bitField0_ & 2) != 0) {
                iComputeStringSize += AbstractC4896k.c(2, this.data_);
            }
            int serializedSize = getUnknownFields().getSerializedSize() + iComputeStringSize;
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final M0 getUnknownFields() {
            return this.unknownFields;
        }

        @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobufOrBuilder
        public boolean hasData() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobufOrBuilder
        public boolean hasIdentifier() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.google.protobuf.AbstractC4876a
        public int hashCode() {
            int i10 = this.memoizedHashCode;
            if (i10 != 0) {
                return i10;
            }
            int iHashCode = getDescriptor().hashCode() + 779;
            if (hasIdentifier()) {
                iHashCode = b.a(iHashCode, 37, 1, 53) + getIdentifier().hashCode();
            }
            if (hasData()) {
                iHashCode = b.a(iHashCode, 37, 2, 53) + getData().hashCode();
            }
            int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.google.protobuf.I
        public I.f internalGetFieldAccessorTable() {
            I.f fVar = MRPlaybackQueueProto.internal_static_SystemPlaybackQueueProtobuf_SystemPlaybackCustomDataQueueProtobuf_fieldAccessorTable;
            fVar.c(SystemPlaybackCustomDataQueueProtobuf.class, Builder.class);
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
            if (!hasIdentifier()) {
                this.memoizedIsInitialized = (byte) 0;
                return false;
            }
            if (hasData()) {
                this.memoizedIsInitialized = (byte) 1;
                return true;
            }
            this.memoizedIsInitialized = (byte) 0;
            return false;
        }

        @Override // com.google.protobuf.I
        public Object newInstance(I.g gVar) {
            return new SystemPlaybackCustomDataQueueProtobuf();
        }

        @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
        public void writeTo(AbstractC4896k abstractC4896k) throws IOException {
            if ((this.bitField0_ & 1) != 0) {
                I.writeString(abstractC4896k, 1, this.identifier_);
            }
            if ((this.bitField0_ & 2) != 0) {
                abstractC4896k.z(2, this.data_);
            }
            getUnknownFields().writeTo(abstractC4896k);
        }

        private SystemPlaybackCustomDataQueueProtobuf(I.b<?> bVar) {
            super(bVar);
            this.identifier_ = "";
            this.data_ = AbstractC4890h.f55854b;
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(SystemPlaybackCustomDataQueueProtobuf systemPlaybackCustomDataQueueProtobuf) {
            return DEFAULT_INSTANCE.toBuilder().mergeFrom(systemPlaybackCustomDataQueueProtobuf);
        }

        public static SystemPlaybackCustomDataQueueProtobuf parseFrom(ByteBuffer byteBuffer, C4919x c4919x) throws L {
            return PARSER.parseFrom(byteBuffer, c4919x);
        }

        public static SystemPlaybackCustomDataQueueProtobuf parseDelimitedFrom(InputStream inputStream, C4919x c4919x) throws IOException {
            return (SystemPlaybackCustomDataQueueProtobuf) I.parseDelimitedWithIOException(PARSER, inputStream, c4919x);
        }

        public static SystemPlaybackCustomDataQueueProtobuf parseFrom(AbstractC4890h abstractC4890h) throws L {
            return PARSER.parseFrom(abstractC4890h);
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public SystemPlaybackCustomDataQueueProtobuf getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
        public Builder toBuilder() {
            int i10 = 0;
            return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
        }

        public static SystemPlaybackCustomDataQueueProtobuf parseFrom(AbstractC4890h abstractC4890h, C4919x c4919x) throws L {
            return PARSER.parseFrom(abstractC4890h, c4919x);
        }

        @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
        public Builder newBuilderForType() {
            return newBuilder();
        }

        public static SystemPlaybackCustomDataQueueProtobuf parseFrom(byte[] bArr) throws L {
            return PARSER.parseFrom(bArr);
        }

        @Override // com.google.protobuf.I
        public Builder newBuilderForType(I.c cVar) {
            return new Builder(cVar, 0);
        }

        private SystemPlaybackCustomDataQueueProtobuf() {
            this.identifier_ = "";
            AbstractC4890h.C0647h c0647h = AbstractC4890h.f55854b;
            this.data_ = c0647h;
            this.memoizedIsInitialized = (byte) -1;
            this.identifier_ = "";
            this.data_ = c0647h;
        }

        public static SystemPlaybackCustomDataQueueProtobuf parseFrom(byte[] bArr, C4919x c4919x) throws L {
            return PARSER.parseFrom(bArr, c4919x);
        }

        public static SystemPlaybackCustomDataQueueProtobuf parseFrom(InputStream inputStream) throws IOException {
            return (SystemPlaybackCustomDataQueueProtobuf) I.parseWithIOException(PARSER, inputStream);
        }

        public static SystemPlaybackCustomDataQueueProtobuf parseFrom(InputStream inputStream, C4919x c4919x) throws IOException {
            return (SystemPlaybackCustomDataQueueProtobuf) I.parseWithIOException(PARSER, inputStream, c4919x);
        }

        public static SystemPlaybackCustomDataQueueProtobuf parseFrom(AbstractC4892i abstractC4892i) throws IOException {
            return (SystemPlaybackCustomDataQueueProtobuf) I.parseWithIOException(PARSER, abstractC4892i);
        }

        public static SystemPlaybackCustomDataQueueProtobuf parseFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
            return (SystemPlaybackCustomDataQueueProtobuf) I.parseWithIOException(PARSER, abstractC4892i, c4919x);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface SystemPlaybackCustomDataQueueProtobufOrBuilder extends InterfaceC4895j0 {
        /* synthetic */ List findInitializationErrors();

        @Override // com.google.protobuf.InterfaceC4895j0
        /* synthetic */ Map getAllFields();

        AbstractC4890h getData();

        @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ InterfaceC4883d0 getDefaultInstanceForType();

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ InterfaceC4889g0 getDefaultInstanceForType();

        @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ C4908q.b getDescriptorForType();

        @Override // com.google.protobuf.InterfaceC4895j0
        /* synthetic */ Object getField(C4908q.g gVar);

        String getIdentifier();

        AbstractC4890h getIdentifierBytes();

        /* synthetic */ String getInitializationErrorString();

        /* synthetic */ C4908q.g getOneofFieldDescriptor(C4908q.k kVar);

        /* synthetic */ Object getRepeatedField(C4908q.g gVar, int i10);

        /* synthetic */ int getRepeatedFieldCount(C4908q.g gVar);

        @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ M0 getUnknownFields();

        boolean hasData();

        @Override // com.google.protobuf.InterfaceC4895j0
        /* synthetic */ boolean hasField(C4908q.g gVar);

        boolean hasIdentifier();

        /* synthetic */ boolean hasOneof(C4908q.k kVar);

        @Override // com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ boolean isInitialized();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class SystemPlaybackGenericTracklistQueueProtobuf extends I implements SystemPlaybackGenericTracklistQueueProtobufOrBuilder {
        public static final int COLLECTIONIDENTIFIERSET_FIELD_NUMBER = 3;
        public static final int FIRSTTRACKIDENTIFIER_FIELD_NUMBER = 1;
        public static final int REPEATMODE_FIELD_NUMBER = 5;
        public static final int SHUFFLEMODE_FIELD_NUMBER = 4;
        public static final int TRACKIDENTIFIERS_FIELD_NUMBER = 2;
        private static final long serialVersionUID = 0;
        private int bitField0_;
        private AbstractC4890h collectionIdentifierSet_;
        private volatile Object firstTrackIdentifier_;
        private byte memoizedIsInitialized;
        private int repeatMode_;
        private int shuffleMode_;
        private volatile Object trackIdentifiers_;
        private static final SystemPlaybackGenericTracklistQueueProtobuf DEFAULT_INSTANCE = new SystemPlaybackGenericTracklistQueueProtobuf();

        @Deprecated
        public static final InterfaceC4912s0<SystemPlaybackGenericTracklistQueueProtobuf> PARSER = new AbstractC4880c<SystemPlaybackGenericTracklistQueueProtobuf>() { // from class: com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf.1
            @Override // com.google.protobuf.InterfaceC4912s0
            public SystemPlaybackGenericTracklistQueueProtobuf parsePartialFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws L {
                Builder builderNewBuilder = SystemPlaybackGenericTracklistQueueProtobuf.newBuilder();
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
        public static final class Builder extends I.b<Builder> implements SystemPlaybackGenericTracklistQueueProtobufOrBuilder {
            private int bitField0_;
            private AbstractC4890h collectionIdentifierSet_;
            private Object firstTrackIdentifier_;
            private int repeatMode_;
            private int shuffleMode_;
            private Object trackIdentifiers_;

            public /* synthetic */ Builder(int i10) {
                this();
            }

            private void buildPartial0(SystemPlaybackGenericTracklistQueueProtobuf systemPlaybackGenericTracklistQueueProtobuf) {
                int i10;
                int i11 = this.bitField0_;
                if ((i11 & 1) != 0) {
                    systemPlaybackGenericTracklistQueueProtobuf.firstTrackIdentifier_ = this.firstTrackIdentifier_;
                    i10 = 1;
                } else {
                    i10 = 0;
                }
                if ((i11 & 2) != 0) {
                    systemPlaybackGenericTracklistQueueProtobuf.trackIdentifiers_ = this.trackIdentifiers_;
                    i10 |= 2;
                }
                if ((i11 & 4) != 0) {
                    systemPlaybackGenericTracklistQueueProtobuf.collectionIdentifierSet_ = this.collectionIdentifierSet_;
                    i10 |= 4;
                }
                if ((i11 & 8) != 0) {
                    systemPlaybackGenericTracklistQueueProtobuf.shuffleMode_ = this.shuffleMode_;
                    i10 |= 8;
                }
                if ((i11 & 16) != 0) {
                    systemPlaybackGenericTracklistQueueProtobuf.repeatMode_ = this.repeatMode_;
                    i10 |= 16;
                }
                systemPlaybackGenericTracklistQueueProtobuf.bitField0_ |= i10;
            }

            public static final C4908q.b getDescriptor() {
                return MRPlaybackQueueProto.internal_static_SystemPlaybackQueueProtobuf_SystemPlaybackGenericTracklistQueueProtobuf_descriptor;
            }

            public Builder clearCollectionIdentifierSet() {
                this.bitField0_ &= -5;
                this.collectionIdentifierSet_ = SystemPlaybackGenericTracklistQueueProtobuf.getDefaultInstance().getCollectionIdentifierSet();
                onChanged();
                return this;
            }

            public Builder clearFirstTrackIdentifier() {
                this.firstTrackIdentifier_ = SystemPlaybackGenericTracklistQueueProtobuf.getDefaultInstance().getFirstTrackIdentifier();
                this.bitField0_ &= -2;
                onChanged();
                return this;
            }

            public Builder clearRepeatMode() {
                this.bitField0_ &= -17;
                this.repeatMode_ = 0;
                onChanged();
                return this;
            }

            public Builder clearShuffleMode() {
                this.bitField0_ &= -9;
                this.shuffleMode_ = 0;
                onChanged();
                return this;
            }

            public Builder clearTrackIdentifiers() {
                this.trackIdentifiers_ = SystemPlaybackGenericTracklistQueueProtobuf.getDefaultInstance().getTrackIdentifiers();
                this.bitField0_ &= -3;
                onChanged();
                return this;
            }

            @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobufOrBuilder
            public AbstractC4890h getCollectionIdentifierSet() {
                return this.collectionIdentifierSet_;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public C4908q.b getDescriptorForType() {
                return MRPlaybackQueueProto.internal_static_SystemPlaybackQueueProtobuf_SystemPlaybackGenericTracklistQueueProtobuf_descriptor;
            }

            @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobufOrBuilder
            public String getFirstTrackIdentifier() {
                Object obj = this.firstTrackIdentifier_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
                abstractC4890h.getClass();
                String strB = abstractC4890h.B(K.f55772a);
                if (abstractC4890h.r()) {
                    this.firstTrackIdentifier_ = strB;
                }
                return strB;
            }

            @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobufOrBuilder
            public AbstractC4890h getFirstTrackIdentifierBytes() {
                Object obj = this.firstTrackIdentifier_;
                if (!(obj instanceof String)) {
                    return (AbstractC4890h) obj;
                }
                AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
                this.firstTrackIdentifier_ = c0647hG;
                return c0647hG;
            }

            @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobufOrBuilder
            public RepeatModeProtobuf getRepeatMode() {
                RepeatModeProtobuf repeatModeProtobufForNumber = RepeatModeProtobuf.forNumber(this.repeatMode_);
                return repeatModeProtobufForNumber == null ? RepeatModeProtobuf.RepeatModeProtobuf_Unknown : repeatModeProtobufForNumber;
            }

            @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobufOrBuilder
            public ShuffleModeProtobuf getShuffleMode() {
                ShuffleModeProtobuf shuffleModeProtobufForNumber = ShuffleModeProtobuf.forNumber(this.shuffleMode_);
                return shuffleModeProtobufForNumber == null ? ShuffleModeProtobuf.ShuffleModeProtobuf_Unknown : shuffleModeProtobufForNumber;
            }

            @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobufOrBuilder
            public String getTrackIdentifiers() {
                Object obj = this.trackIdentifiers_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
                abstractC4890h.getClass();
                String strB = abstractC4890h.B(K.f55772a);
                if (abstractC4890h.r()) {
                    this.trackIdentifiers_ = strB;
                }
                return strB;
            }

            @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobufOrBuilder
            public AbstractC4890h getTrackIdentifiersBytes() {
                Object obj = this.trackIdentifiers_;
                if (!(obj instanceof String)) {
                    return (AbstractC4890h) obj;
                }
                AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
                this.trackIdentifiers_ = c0647hG;
                return c0647hG;
            }

            @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobufOrBuilder
            public boolean hasCollectionIdentifierSet() {
                return (this.bitField0_ & 4) != 0;
            }

            @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobufOrBuilder
            public boolean hasFirstTrackIdentifier() {
                return (this.bitField0_ & 1) != 0;
            }

            @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobufOrBuilder
            public boolean hasRepeatMode() {
                return (this.bitField0_ & 16) != 0;
            }

            @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobufOrBuilder
            public boolean hasShuffleMode() {
                return (this.bitField0_ & 8) != 0;
            }

            @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobufOrBuilder
            public boolean hasTrackIdentifiers() {
                return (this.bitField0_ & 2) != 0;
            }

            @Override // com.google.protobuf.I.b
            public I.f internalGetFieldAccessorTable() {
                I.f fVar = MRPlaybackQueueProto.internal_static_SystemPlaybackQueueProtobuf_SystemPlaybackGenericTracklistQueueProtobuf_fieldAccessorTable;
                fVar.c(SystemPlaybackGenericTracklistQueueProtobuf.class, Builder.class);
                return fVar;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public Builder setCollectionIdentifierSet(AbstractC4890h abstractC4890h) {
                abstractC4890h.getClass();
                this.collectionIdentifierSet_ = abstractC4890h;
                this.bitField0_ |= 4;
                onChanged();
                return this;
            }

            public Builder setFirstTrackIdentifier(String str) {
                str.getClass();
                this.firstTrackIdentifier_ = str;
                this.bitField0_ |= 1;
                onChanged();
                return this;
            }

            public Builder setFirstTrackIdentifierBytes(AbstractC4890h abstractC4890h) {
                abstractC4890h.getClass();
                this.firstTrackIdentifier_ = abstractC4890h;
                this.bitField0_ |= 1;
                onChanged();
                return this;
            }

            public Builder setRepeatMode(RepeatModeProtobuf repeatModeProtobuf) {
                repeatModeProtobuf.getClass();
                this.bitField0_ |= 16;
                this.repeatMode_ = repeatModeProtobuf.getNumber();
                onChanged();
                return this;
            }

            public Builder setShuffleMode(ShuffleModeProtobuf shuffleModeProtobuf) {
                shuffleModeProtobuf.getClass();
                this.bitField0_ |= 8;
                this.shuffleMode_ = shuffleModeProtobuf.getNumber();
                onChanged();
                return this;
            }

            public Builder setTrackIdentifiers(String str) {
                str.getClass();
                this.trackIdentifiers_ = str;
                this.bitField0_ |= 2;
                onChanged();
                return this;
            }

            public Builder setTrackIdentifiersBytes(AbstractC4890h abstractC4890h) {
                abstractC4890h.getClass();
                this.trackIdentifiers_ = abstractC4890h;
                this.bitField0_ |= 2;
                onChanged();
                return this;
            }

            public /* synthetic */ Builder(I.c cVar, int i10) {
                this(cVar);
            }

            private Builder() {
                this.firstTrackIdentifier_ = "";
                this.trackIdentifiers_ = "";
                this.collectionIdentifierSet_ = AbstractC4890h.f55854b;
                this.shuffleMode_ = 0;
                this.repeatMode_ = 0;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public Builder addRepeatedField(C4908q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
            public SystemPlaybackGenericTracklistQueueProtobuf build() {
                SystemPlaybackGenericTracklistQueueProtobuf systemPlaybackGenericTracklistQueueProtobufBuildPartial = buildPartial();
                if (systemPlaybackGenericTracklistQueueProtobufBuildPartial.isInitialized()) {
                    return systemPlaybackGenericTracklistQueueProtobufBuildPartial;
                }
                throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) systemPlaybackGenericTracklistQueueProtobufBuildPartial);
            }

            @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
            public SystemPlaybackGenericTracklistQueueProtobuf buildPartial() {
                SystemPlaybackGenericTracklistQueueProtobuf systemPlaybackGenericTracklistQueueProtobuf = new SystemPlaybackGenericTracklistQueueProtobuf(this);
                if (this.bitField0_ != 0) {
                    buildPartial0(systemPlaybackGenericTracklistQueueProtobuf);
                }
                onBuilt();
                return systemPlaybackGenericTracklistQueueProtobuf;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public Builder clearField(C4908q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public SystemPlaybackGenericTracklistQueueProtobuf getDefaultInstanceForType() {
                return SystemPlaybackGenericTracklistQueueProtobuf.getDefaultInstance();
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
                this.firstTrackIdentifier_ = "";
                this.trackIdentifiers_ = "";
                this.collectionIdentifierSet_ = AbstractC4890h.f55854b;
                this.shuffleMode_ = 0;
                this.repeatMode_ = 0;
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public Builder mo29clone() {
                return (Builder) super.mo29clone();
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
            public Builder mergeFrom(InterfaceC4883d0 interfaceC4883d0) {
                if (interfaceC4883d0 instanceof SystemPlaybackGenericTracklistQueueProtobuf) {
                    return mergeFrom((SystemPlaybackGenericTracklistQueueProtobuf) interfaceC4883d0);
                }
                super.mergeFrom(interfaceC4883d0);
                return this;
            }

            private Builder(I.c cVar) {
                super(cVar);
                this.firstTrackIdentifier_ = "";
                this.trackIdentifiers_ = "";
                this.collectionIdentifierSet_ = AbstractC4890h.f55854b;
                this.shuffleMode_ = 0;
                this.repeatMode_ = 0;
            }

            public Builder mergeFrom(SystemPlaybackGenericTracklistQueueProtobuf systemPlaybackGenericTracklistQueueProtobuf) {
                if (systemPlaybackGenericTracklistQueueProtobuf == SystemPlaybackGenericTracklistQueueProtobuf.getDefaultInstance()) {
                    return this;
                }
                if (systemPlaybackGenericTracklistQueueProtobuf.hasFirstTrackIdentifier()) {
                    this.firstTrackIdentifier_ = systemPlaybackGenericTracklistQueueProtobuf.firstTrackIdentifier_;
                    this.bitField0_ |= 1;
                    onChanged();
                }
                if (systemPlaybackGenericTracklistQueueProtobuf.hasTrackIdentifiers()) {
                    this.trackIdentifiers_ = systemPlaybackGenericTracklistQueueProtobuf.trackIdentifiers_;
                    this.bitField0_ |= 2;
                    onChanged();
                }
                if (systemPlaybackGenericTracklistQueueProtobuf.hasCollectionIdentifierSet()) {
                    setCollectionIdentifierSet(systemPlaybackGenericTracklistQueueProtobuf.getCollectionIdentifierSet());
                }
                if (systemPlaybackGenericTracklistQueueProtobuf.hasShuffleMode()) {
                    setShuffleMode(systemPlaybackGenericTracklistQueueProtobuf.getShuffleMode());
                }
                if (systemPlaybackGenericTracklistQueueProtobuf.hasRepeatMode()) {
                    setRepeatMode(systemPlaybackGenericTracklistQueueProtobuf.getRepeatMode());
                }
                mo30mergeUnknownFields(systemPlaybackGenericTracklistQueueProtobuf.getUnknownFields());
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
                                    this.firstTrackIdentifier_ = abstractC4892i.m();
                                    this.bitField0_ |= 1;
                                } else if (iF == 18) {
                                    this.trackIdentifiers_ = abstractC4892i.m();
                                    this.bitField0_ |= 2;
                                } else if (iF == 26) {
                                    this.collectionIdentifierSet_ = abstractC4892i.m();
                                    this.bitField0_ |= 4;
                                } else if (iF == 32) {
                                    int iO = abstractC4892i.o();
                                    if (ShuffleModeProtobuf.forNumber(iO) == null) {
                                        mergeUnknownVarintField(4, iO);
                                    } else {
                                        this.shuffleMode_ = iO;
                                        this.bitField0_ |= 8;
                                    }
                                } else if (iF != 40) {
                                    if (!super.parseUnknownField(abstractC4892i, c4919x, iF)) {
                                    }
                                } else {
                                    int iO2 = abstractC4892i.o();
                                    if (RepeatModeProtobuf.forNumber(iO2) == null) {
                                        mergeUnknownVarintField(5, iO2);
                                    } else {
                                        this.repeatMode_ = iO2;
                                        this.bitField0_ |= 16;
                                    }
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

        public /* synthetic */ SystemPlaybackGenericTracklistQueueProtobuf(Builder builder) {
            this((I.b<?>) builder);
        }

        public static SystemPlaybackGenericTracklistQueueProtobuf getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final C4908q.b getDescriptor() {
            return MRPlaybackQueueProto.internal_static_SystemPlaybackQueueProtobuf_SystemPlaybackGenericTracklistQueueProtobuf_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static SystemPlaybackGenericTracklistQueueProtobuf parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (SystemPlaybackGenericTracklistQueueProtobuf) I.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static SystemPlaybackGenericTracklistQueueProtobuf parseFrom(ByteBuffer byteBuffer) throws L {
            return PARSER.parseFrom(byteBuffer);
        }

        public static InterfaceC4912s0<SystemPlaybackGenericTracklistQueueProtobuf> parser() {
            return PARSER;
        }

        @Override // com.google.protobuf.AbstractC4876a
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof SystemPlaybackGenericTracklistQueueProtobuf)) {
                return super.equals(obj);
            }
            SystemPlaybackGenericTracklistQueueProtobuf systemPlaybackGenericTracklistQueueProtobuf = (SystemPlaybackGenericTracklistQueueProtobuf) obj;
            if (hasFirstTrackIdentifier() != systemPlaybackGenericTracklistQueueProtobuf.hasFirstTrackIdentifier()) {
                return false;
            }
            if ((hasFirstTrackIdentifier() && !getFirstTrackIdentifier().equals(systemPlaybackGenericTracklistQueueProtobuf.getFirstTrackIdentifier())) || hasTrackIdentifiers() != systemPlaybackGenericTracklistQueueProtobuf.hasTrackIdentifiers()) {
                return false;
            }
            if ((hasTrackIdentifiers() && !getTrackIdentifiers().equals(systemPlaybackGenericTracklistQueueProtobuf.getTrackIdentifiers())) || hasCollectionIdentifierSet() != systemPlaybackGenericTracklistQueueProtobuf.hasCollectionIdentifierSet()) {
                return false;
            }
            if ((hasCollectionIdentifierSet() && !getCollectionIdentifierSet().equals(systemPlaybackGenericTracklistQueueProtobuf.getCollectionIdentifierSet())) || hasShuffleMode() != systemPlaybackGenericTracklistQueueProtobuf.hasShuffleMode()) {
                return false;
            }
            if ((!hasShuffleMode() || this.shuffleMode_ == systemPlaybackGenericTracklistQueueProtobuf.shuffleMode_) && hasRepeatMode() == systemPlaybackGenericTracklistQueueProtobuf.hasRepeatMode()) {
                return (!hasRepeatMode() || this.repeatMode_ == systemPlaybackGenericTracklistQueueProtobuf.repeatMode_) && getUnknownFields().equals(systemPlaybackGenericTracklistQueueProtobuf.getUnknownFields());
            }
            return false;
        }

        @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobufOrBuilder
        public AbstractC4890h getCollectionIdentifierSet() {
            return this.collectionIdentifierSet_;
        }

        @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobufOrBuilder
        public String getFirstTrackIdentifier() {
            Object obj = this.firstTrackIdentifier_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.firstTrackIdentifier_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobufOrBuilder
        public AbstractC4890h getFirstTrackIdentifierBytes() {
            Object obj = this.firstTrackIdentifier_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.firstTrackIdentifier_ = c0647hG;
            return c0647hG;
        }

        @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
        public InterfaceC4912s0<SystemPlaybackGenericTracklistQueueProtobuf> getParserForType() {
            return PARSER;
        }

        @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobufOrBuilder
        public RepeatModeProtobuf getRepeatMode() {
            RepeatModeProtobuf repeatModeProtobufForNumber = RepeatModeProtobuf.forNumber(this.repeatMode_);
            return repeatModeProtobufForNumber == null ? RepeatModeProtobuf.RepeatModeProtobuf_Unknown : repeatModeProtobufForNumber;
        }

        @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
        public int getSerializedSize() {
            int i10 = this.memoizedSize;
            if (i10 != -1) {
                return i10;
            }
            int iComputeStringSize = (this.bitField0_ & 1) != 0 ? I.computeStringSize(1, this.firstTrackIdentifier_) : 0;
            if ((this.bitField0_ & 2) != 0) {
                iComputeStringSize += I.computeStringSize(2, this.trackIdentifiers_);
            }
            if ((this.bitField0_ & 4) != 0) {
                iComputeStringSize += AbstractC4896k.c(3, this.collectionIdentifierSet_);
            }
            if ((this.bitField0_ & 8) != 0) {
                iComputeStringSize += AbstractC4896k.f(4, this.shuffleMode_);
            }
            if ((this.bitField0_ & 16) != 0) {
                iComputeStringSize += AbstractC4896k.f(5, this.repeatMode_);
            }
            int serializedSize = getUnknownFields().getSerializedSize() + iComputeStringSize;
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobufOrBuilder
        public ShuffleModeProtobuf getShuffleMode() {
            ShuffleModeProtobuf shuffleModeProtobufForNumber = ShuffleModeProtobuf.forNumber(this.shuffleMode_);
            return shuffleModeProtobufForNumber == null ? ShuffleModeProtobuf.ShuffleModeProtobuf_Unknown : shuffleModeProtobufForNumber;
        }

        @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobufOrBuilder
        public String getTrackIdentifiers() {
            Object obj = this.trackIdentifiers_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.trackIdentifiers_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobufOrBuilder
        public AbstractC4890h getTrackIdentifiersBytes() {
            Object obj = this.trackIdentifiers_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.trackIdentifiers_ = c0647hG;
            return c0647hG;
        }

        @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final M0 getUnknownFields() {
            return this.unknownFields;
        }

        @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobufOrBuilder
        public boolean hasCollectionIdentifierSet() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobufOrBuilder
        public boolean hasFirstTrackIdentifier() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobufOrBuilder
        public boolean hasRepeatMode() {
            return (this.bitField0_ & 16) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobufOrBuilder
        public boolean hasShuffleMode() {
            return (this.bitField0_ & 8) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobufOrBuilder
        public boolean hasTrackIdentifiers() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.google.protobuf.AbstractC4876a
        public int hashCode() {
            int i10 = this.memoizedHashCode;
            if (i10 != 0) {
                return i10;
            }
            int iHashCode = getDescriptor().hashCode() + 779;
            if (hasFirstTrackIdentifier()) {
                iHashCode = b.a(iHashCode, 37, 1, 53) + getFirstTrackIdentifier().hashCode();
            }
            if (hasTrackIdentifiers()) {
                iHashCode = b.a(iHashCode, 37, 2, 53) + getTrackIdentifiers().hashCode();
            }
            if (hasCollectionIdentifierSet()) {
                iHashCode = b.a(iHashCode, 37, 3, 53) + getCollectionIdentifierSet().hashCode();
            }
            if (hasShuffleMode()) {
                iHashCode = b.a(iHashCode, 37, 4, 53) + this.shuffleMode_;
            }
            if (hasRepeatMode()) {
                iHashCode = b.a(iHashCode, 37, 5, 53) + this.repeatMode_;
            }
            int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.google.protobuf.I
        public I.f internalGetFieldAccessorTable() {
            I.f fVar = MRPlaybackQueueProto.internal_static_SystemPlaybackQueueProtobuf_SystemPlaybackGenericTracklistQueueProtobuf_fieldAccessorTable;
            fVar.c(SystemPlaybackGenericTracklistQueueProtobuf.class, Builder.class);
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
            return new SystemPlaybackGenericTracklistQueueProtobuf();
        }

        @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
        public void writeTo(AbstractC4896k abstractC4896k) throws IOException {
            if ((this.bitField0_ & 1) != 0) {
                I.writeString(abstractC4896k, 1, this.firstTrackIdentifier_);
            }
            if ((this.bitField0_ & 2) != 0) {
                I.writeString(abstractC4896k, 2, this.trackIdentifiers_);
            }
            if ((this.bitField0_ & 4) != 0) {
                abstractC4896k.z(3, this.collectionIdentifierSet_);
            }
            if ((this.bitField0_ & 8) != 0) {
                abstractC4896k.H(4, this.shuffleMode_);
            }
            if ((this.bitField0_ & 16) != 0) {
                abstractC4896k.H(5, this.repeatMode_);
            }
            getUnknownFields().writeTo(abstractC4896k);
        }

        private SystemPlaybackGenericTracklistQueueProtobuf(I.b<?> bVar) {
            super(bVar);
            this.firstTrackIdentifier_ = "";
            this.trackIdentifiers_ = "";
            this.collectionIdentifierSet_ = AbstractC4890h.f55854b;
            this.shuffleMode_ = 0;
            this.repeatMode_ = 0;
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(SystemPlaybackGenericTracklistQueueProtobuf systemPlaybackGenericTracklistQueueProtobuf) {
            return DEFAULT_INSTANCE.toBuilder().mergeFrom(systemPlaybackGenericTracklistQueueProtobuf);
        }

        public static SystemPlaybackGenericTracklistQueueProtobuf parseFrom(ByteBuffer byteBuffer, C4919x c4919x) throws L {
            return PARSER.parseFrom(byteBuffer, c4919x);
        }

        public static SystemPlaybackGenericTracklistQueueProtobuf parseDelimitedFrom(InputStream inputStream, C4919x c4919x) throws IOException {
            return (SystemPlaybackGenericTracklistQueueProtobuf) I.parseDelimitedWithIOException(PARSER, inputStream, c4919x);
        }

        public static SystemPlaybackGenericTracklistQueueProtobuf parseFrom(AbstractC4890h abstractC4890h) throws L {
            return PARSER.parseFrom(abstractC4890h);
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public SystemPlaybackGenericTracklistQueueProtobuf getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
        public Builder toBuilder() {
            int i10 = 0;
            return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
        }

        public static SystemPlaybackGenericTracklistQueueProtobuf parseFrom(AbstractC4890h abstractC4890h, C4919x c4919x) throws L {
            return PARSER.parseFrom(abstractC4890h, c4919x);
        }

        @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
        public Builder newBuilderForType() {
            return newBuilder();
        }

        public static SystemPlaybackGenericTracklistQueueProtobuf parseFrom(byte[] bArr) throws L {
            return PARSER.parseFrom(bArr);
        }

        @Override // com.google.protobuf.I
        public Builder newBuilderForType(I.c cVar) {
            return new Builder(cVar, 0);
        }

        public static SystemPlaybackGenericTracklistQueueProtobuf parseFrom(byte[] bArr, C4919x c4919x) throws L {
            return PARSER.parseFrom(bArr, c4919x);
        }

        public static SystemPlaybackGenericTracklistQueueProtobuf parseFrom(InputStream inputStream) throws IOException {
            return (SystemPlaybackGenericTracklistQueueProtobuf) I.parseWithIOException(PARSER, inputStream);
        }

        private SystemPlaybackGenericTracklistQueueProtobuf() {
            this.firstTrackIdentifier_ = "";
            this.trackIdentifiers_ = "";
            AbstractC4890h.C0647h c0647h = AbstractC4890h.f55854b;
            this.collectionIdentifierSet_ = c0647h;
            this.shuffleMode_ = 0;
            this.repeatMode_ = 0;
            this.memoizedIsInitialized = (byte) -1;
            this.firstTrackIdentifier_ = "";
            this.trackIdentifiers_ = "";
            this.collectionIdentifierSet_ = c0647h;
            this.shuffleMode_ = 0;
            this.repeatMode_ = 0;
        }

        public static SystemPlaybackGenericTracklistQueueProtobuf parseFrom(InputStream inputStream, C4919x c4919x) throws IOException {
            return (SystemPlaybackGenericTracklistQueueProtobuf) I.parseWithIOException(PARSER, inputStream, c4919x);
        }

        public static SystemPlaybackGenericTracklistQueueProtobuf parseFrom(AbstractC4892i abstractC4892i) throws IOException {
            return (SystemPlaybackGenericTracklistQueueProtobuf) I.parseWithIOException(PARSER, abstractC4892i);
        }

        public static SystemPlaybackGenericTracklistQueueProtobuf parseFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
            return (SystemPlaybackGenericTracklistQueueProtobuf) I.parseWithIOException(PARSER, abstractC4892i, c4919x);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface SystemPlaybackGenericTracklistQueueProtobufOrBuilder extends InterfaceC4895j0 {
        /* synthetic */ List findInitializationErrors();

        @Override // com.google.protobuf.InterfaceC4895j0
        /* synthetic */ Map getAllFields();

        AbstractC4890h getCollectionIdentifierSet();

        @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ InterfaceC4883d0 getDefaultInstanceForType();

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ InterfaceC4889g0 getDefaultInstanceForType();

        @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ C4908q.b getDescriptorForType();

        @Override // com.google.protobuf.InterfaceC4895j0
        /* synthetic */ Object getField(C4908q.g gVar);

        String getFirstTrackIdentifier();

        AbstractC4890h getFirstTrackIdentifierBytes();

        /* synthetic */ String getInitializationErrorString();

        /* synthetic */ C4908q.g getOneofFieldDescriptor(C4908q.k kVar);

        RepeatModeProtobuf getRepeatMode();

        /* synthetic */ Object getRepeatedField(C4908q.g gVar, int i10);

        /* synthetic */ int getRepeatedFieldCount(C4908q.g gVar);

        ShuffleModeProtobuf getShuffleMode();

        String getTrackIdentifiers();

        AbstractC4890h getTrackIdentifiersBytes();

        @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ M0 getUnknownFields();

        boolean hasCollectionIdentifierSet();

        @Override // com.google.protobuf.InterfaceC4895j0
        /* synthetic */ boolean hasField(C4908q.g gVar);

        boolean hasFirstTrackIdentifier();

        /* synthetic */ boolean hasOneof(C4908q.k kVar);

        boolean hasRepeatMode();

        boolean hasShuffleMode();

        boolean hasTrackIdentifiers();

        @Override // com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ boolean isInitialized();
    }

    /* JADX INFO: compiled from: MusicApp */
    public enum SystemPlaybackQueueReplaceIntent implements K.c {
        SystemPlaybackQueueReplaceIntentNonDestructive(1),
        SystemPlaybackQueueReplaceIntentClearUpNext(2),
        SystemPlaybackQueueReplaceIntentKeepUpNext(3),
        SystemPlaybackQueueReplaceIntentLeaveSharedSession(4);

        public static final int SystemPlaybackQueueReplaceIntentClearUpNext_VALUE = 2;
        public static final int SystemPlaybackQueueReplaceIntentKeepUpNext_VALUE = 3;
        public static final int SystemPlaybackQueueReplaceIntentLeaveSharedSession_VALUE = 4;
        public static final int SystemPlaybackQueueReplaceIntentNonDestructive_VALUE = 1;
        private final int value;
        private static final K.d<SystemPlaybackQueueReplaceIntent> internalValueMap = new K.d<SystemPlaybackQueueReplaceIntent>() { // from class: com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackQueueReplaceIntent.1
            /* JADX INFO: renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public SystemPlaybackQueueReplaceIntent m143findValueByNumber(int i10) {
                return SystemPlaybackQueueReplaceIntent.forNumber(i10);
            }
        };
        private static final SystemPlaybackQueueReplaceIntent[] VALUES = values();

        SystemPlaybackQueueReplaceIntent(int i10) {
            this.value = i10;
        }

        public static SystemPlaybackQueueReplaceIntent forNumber(int i10) {
            if (i10 == 1) {
                return SystemPlaybackQueueReplaceIntentNonDestructive;
            }
            if (i10 == 2) {
                return SystemPlaybackQueueReplaceIntentClearUpNext;
            }
            if (i10 == 3) {
                return SystemPlaybackQueueReplaceIntentKeepUpNext;
            }
            if (i10 != 4) {
                return null;
            }
            return SystemPlaybackQueueReplaceIntentLeaveSharedSession;
        }

        public static final C4908q.e getDescriptor() {
            return SystemPlaybackQueueProtobuf.getDescriptor().r().get(1);
        }

        public static K.d<SystemPlaybackQueueReplaceIntent> internalGetValueMap() {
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
        public static SystemPlaybackQueueReplaceIntent valueOf(int i10) {
            return forNumber(i10);
        }

        public static SystemPlaybackQueueReplaceIntent valueOf(C4908q.f fVar) {
            if (fVar.f56416d == getDescriptor()) {
                return VALUES[fVar.f56413a];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public enum SystemPlaybackQueueType implements K.c {
        SystemPlaybackQueueTypeUnknown(1),
        SystemPlaybackQueueTypeGeneric(2),
        SystemPlaybackQueueTypeCustom(3),
        SystemPlaybackQueueTypeEmpty(4);

        public static final int SystemPlaybackQueueTypeCustom_VALUE = 3;
        public static final int SystemPlaybackQueueTypeEmpty_VALUE = 4;
        public static final int SystemPlaybackQueueTypeGeneric_VALUE = 2;
        public static final int SystemPlaybackQueueTypeUnknown_VALUE = 1;
        private final int value;
        private static final K.d<SystemPlaybackQueueType> internalValueMap = new K.d<SystemPlaybackQueueType>() { // from class: com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackQueueType.1
            /* JADX INFO: renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public SystemPlaybackQueueType m144findValueByNumber(int i10) {
                return SystemPlaybackQueueType.forNumber(i10);
            }
        };
        private static final SystemPlaybackQueueType[] VALUES = values();

        SystemPlaybackQueueType(int i10) {
            this.value = i10;
        }

        public static SystemPlaybackQueueType forNumber(int i10) {
            if (i10 == 1) {
                return SystemPlaybackQueueTypeUnknown;
            }
            if (i10 == 2) {
                return SystemPlaybackQueueTypeGeneric;
            }
            if (i10 == 3) {
                return SystemPlaybackQueueTypeCustom;
            }
            if (i10 != 4) {
                return null;
            }
            return SystemPlaybackQueueTypeEmpty;
        }

        public static final C4908q.e getDescriptor() {
            return SystemPlaybackQueueProtobuf.getDescriptor().r().get(0);
        }

        public static K.d<SystemPlaybackQueueType> internalGetValueMap() {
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
        public static SystemPlaybackQueueType valueOf(int i10) {
            return forNumber(i10);
        }

        public static SystemPlaybackQueueType valueOf(C4908q.f fVar) {
            if (fVar.f56416d == getDescriptor()) {
                return VALUES[fVar.f56413a];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }
    }

    public /* synthetic */ SystemPlaybackQueueProtobuf(Builder builder) {
        this((I.b<?>) builder);
    }

    public static SystemPlaybackQueueProtobuf getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final C4908q.b getDescriptor() {
        return MRPlaybackQueueProto.internal_static_SystemPlaybackQueueProtobuf_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static SystemPlaybackQueueProtobuf parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (SystemPlaybackQueueProtobuf) I.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static SystemPlaybackQueueProtobuf parseFrom(ByteBuffer byteBuffer) throws L {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InterfaceC4912s0<SystemPlaybackQueueProtobuf> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC4876a
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SystemPlaybackQueueProtobuf)) {
            return super.equals(obj);
        }
        SystemPlaybackQueueProtobuf systemPlaybackQueueProtobuf = (SystemPlaybackQueueProtobuf) obj;
        if (hasType() != systemPlaybackQueueProtobuf.hasType()) {
            return false;
        }
        if ((hasType() && this.type_ != systemPlaybackQueueProtobuf.type_) || hasReplaceIntent() != systemPlaybackQueueProtobuf.hasReplaceIntent()) {
            return false;
        }
        if ((hasReplaceIntent() && this.replaceIntent_ != systemPlaybackQueueProtobuf.replaceIntent_) || hasIsRequestingImmediatePlayback() != systemPlaybackQueueProtobuf.hasIsRequestingImmediatePlayback()) {
            return false;
        }
        if ((hasIsRequestingImmediatePlayback() && getIsRequestingImmediatePlayback() != systemPlaybackQueueProtobuf.getIsRequestingImmediatePlayback()) || hasFeatureName() != systemPlaybackQueueProtobuf.hasFeatureName()) {
            return false;
        }
        if ((hasFeatureName() && !getFeatureName().equals(systemPlaybackQueueProtobuf.getFeatureName())) || hasCustomData() != systemPlaybackQueueProtobuf.hasCustomData()) {
            return false;
        }
        if ((hasCustomData() && !getCustomData().equals(systemPlaybackQueueProtobuf.getCustomData())) || hasTracklist() != systemPlaybackQueueProtobuf.hasTracklist()) {
            return false;
        }
        if ((hasTracklist() && !getTracklist().equals(systemPlaybackQueueProtobuf.getTracklist())) || hasUserInfo() != systemPlaybackQueueProtobuf.hasUserInfo()) {
            return false;
        }
        if ((!hasUserInfo() || getUserInfo().equals(systemPlaybackQueueProtobuf.getUserInfo())) && hasMetrics() == systemPlaybackQueueProtobuf.hasMetrics()) {
            return (!hasMetrics() || getMetrics().equals(systemPlaybackQueueProtobuf.getMetrics())) && getUnknownFields().equals(systemPlaybackQueueProtobuf.getUnknownFields());
        }
        return false;
    }

    @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufOrBuilder
    public SystemPlaybackCustomDataQueueProtobuf getCustomData() {
        SystemPlaybackCustomDataQueueProtobuf systemPlaybackCustomDataQueueProtobuf = this.customData_;
        return systemPlaybackCustomDataQueueProtobuf == null ? SystemPlaybackCustomDataQueueProtobuf.getDefaultInstance() : systemPlaybackCustomDataQueueProtobuf;
    }

    @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufOrBuilder
    public SystemPlaybackCustomDataQueueProtobufOrBuilder getCustomDataOrBuilder() {
        SystemPlaybackCustomDataQueueProtobuf systemPlaybackCustomDataQueueProtobuf = this.customData_;
        return systemPlaybackCustomDataQueueProtobuf == null ? SystemPlaybackCustomDataQueueProtobuf.getDefaultInstance() : systemPlaybackCustomDataQueueProtobuf;
    }

    @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufOrBuilder
    public String getFeatureName() {
        Object obj = this.featureName_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
        abstractC4890h.getClass();
        String strB = abstractC4890h.B(K.f55772a);
        if (abstractC4890h.r()) {
            this.featureName_ = strB;
        }
        return strB;
    }

    @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufOrBuilder
    public AbstractC4890h getFeatureNameBytes() {
        Object obj = this.featureName_;
        if (!(obj instanceof String)) {
            return (AbstractC4890h) obj;
        }
        AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
        this.featureName_ = c0647hG;
        return c0647hG;
    }

    @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufOrBuilder
    public boolean getIsRequestingImmediatePlayback() {
        return this.isRequestingImmediatePlayback_;
    }

    @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufOrBuilder
    public AbstractC4890h getMetrics() {
        return this.metrics_;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
    public InterfaceC4912s0<SystemPlaybackQueueProtobuf> getParserForType() {
        return PARSER;
    }

    @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufOrBuilder
    public SystemPlaybackQueueReplaceIntent getReplaceIntent() {
        SystemPlaybackQueueReplaceIntent systemPlaybackQueueReplaceIntentForNumber = SystemPlaybackQueueReplaceIntent.forNumber(this.replaceIntent_);
        return systemPlaybackQueueReplaceIntentForNumber == null ? SystemPlaybackQueueReplaceIntent.SystemPlaybackQueueReplaceIntentNonDestructive : systemPlaybackQueueReplaceIntentForNumber;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public int getSerializedSize() {
        int i10 = this.memoizedSize;
        if (i10 != -1) {
            return i10;
        }
        int iF = (this.bitField0_ & 1) != 0 ? AbstractC4896k.f(1, this.type_) : 0;
        if ((this.bitField0_ & 2) != 0) {
            iF += AbstractC4896k.f(2, this.replaceIntent_);
        }
        if ((this.bitField0_ & 4) != 0) {
            iF += AbstractC4896k.b(3);
        }
        if ((this.bitField0_ & 8) != 0) {
            iF += I.computeStringSize(4, this.featureName_);
        }
        if ((this.bitField0_ & 16) != 0) {
            iF += AbstractC4896k.o(6, getCustomData());
        }
        if ((this.bitField0_ & 32) != 0) {
            iF += AbstractC4896k.o(7, getTracklist());
        }
        if ((this.bitField0_ & 64) != 0) {
            iF += AbstractC4896k.c(8, this.userInfo_);
        }
        if ((this.bitField0_ & 128) != 0) {
            iF += AbstractC4896k.c(9, this.metrics_);
        }
        int serializedSize = getUnknownFields().getSerializedSize() + iF;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufOrBuilder
    public SystemPlaybackGenericTracklistQueueProtobuf getTracklist() {
        SystemPlaybackGenericTracklistQueueProtobuf systemPlaybackGenericTracklistQueueProtobuf = this.tracklist_;
        return systemPlaybackGenericTracklistQueueProtobuf == null ? SystemPlaybackGenericTracklistQueueProtobuf.getDefaultInstance() : systemPlaybackGenericTracklistQueueProtobuf;
    }

    @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufOrBuilder
    public SystemPlaybackGenericTracklistQueueProtobufOrBuilder getTracklistOrBuilder() {
        SystemPlaybackGenericTracklistQueueProtobuf systemPlaybackGenericTracklistQueueProtobuf = this.tracklist_;
        return systemPlaybackGenericTracklistQueueProtobuf == null ? SystemPlaybackGenericTracklistQueueProtobuf.getDefaultInstance() : systemPlaybackGenericTracklistQueueProtobuf;
    }

    @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufOrBuilder
    public SystemPlaybackQueueType getType() {
        SystemPlaybackQueueType systemPlaybackQueueTypeForNumber = SystemPlaybackQueueType.forNumber(this.type_);
        return systemPlaybackQueueTypeForNumber == null ? SystemPlaybackQueueType.SystemPlaybackQueueTypeUnknown : systemPlaybackQueueTypeForNumber;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final M0 getUnknownFields() {
        return this.unknownFields;
    }

    @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufOrBuilder
    public AbstractC4890h getUserInfo() {
        return this.userInfo_;
    }

    @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufOrBuilder
    public boolean hasCustomData() {
        return (this.bitField0_ & 16) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufOrBuilder
    public boolean hasFeatureName() {
        return (this.bitField0_ & 8) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufOrBuilder
    public boolean hasIsRequestingImmediatePlayback() {
        return (this.bitField0_ & 4) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufOrBuilder
    public boolean hasMetrics() {
        return (this.bitField0_ & 128) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufOrBuilder
    public boolean hasReplaceIntent() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufOrBuilder
    public boolean hasTracklist() {
        return (this.bitField0_ & 32) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufOrBuilder
    public boolean hasType() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufOrBuilder
    public boolean hasUserInfo() {
        return (this.bitField0_ & 64) != 0;
    }

    @Override // com.google.protobuf.AbstractC4876a
    public int hashCode() {
        int i10 = this.memoizedHashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = getDescriptor().hashCode() + 779;
        if (hasType()) {
            iHashCode = b.a(iHashCode, 37, 1, 53) + this.type_;
        }
        if (hasReplaceIntent()) {
            iHashCode = b.a(iHashCode, 37, 2, 53) + this.replaceIntent_;
        }
        if (hasIsRequestingImmediatePlayback()) {
            iHashCode = b.a(iHashCode, 37, 3, 53) + K.b(getIsRequestingImmediatePlayback());
        }
        if (hasFeatureName()) {
            iHashCode = b.a(iHashCode, 37, 4, 53) + getFeatureName().hashCode();
        }
        if (hasCustomData()) {
            iHashCode = b.a(iHashCode, 37, 6, 53) + getCustomData().hashCode();
        }
        if (hasTracklist()) {
            iHashCode = b.a(iHashCode, 37, 7, 53) + getTracklist().hashCode();
        }
        if (hasUserInfo()) {
            iHashCode = b.a(iHashCode, 37, 8, 53) + getUserInfo().hashCode();
        }
        if (hasMetrics()) {
            iHashCode = b.a(iHashCode, 37, 9, 53) + getMetrics().hashCode();
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.I
    public I.f internalGetFieldAccessorTable() {
        I.f fVar = MRPlaybackQueueProto.internal_static_SystemPlaybackQueueProtobuf_fieldAccessorTable;
        fVar.c(SystemPlaybackQueueProtobuf.class, Builder.class);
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
        if (!hasType()) {
            this.memoizedIsInitialized = (byte) 0;
            return false;
        }
        if (!hasCustomData() || getCustomData().isInitialized()) {
            this.memoizedIsInitialized = (byte) 1;
            return true;
        }
        this.memoizedIsInitialized = (byte) 0;
        return false;
    }

    @Override // com.google.protobuf.I
    public Object newInstance(I.g gVar) {
        return new SystemPlaybackQueueProtobuf();
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public void writeTo(AbstractC4896k abstractC4896k) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            abstractC4896k.H(1, this.type_);
        }
        if ((this.bitField0_ & 2) != 0) {
            abstractC4896k.H(2, this.replaceIntent_);
        }
        if ((this.bitField0_ & 4) != 0) {
            abstractC4896k.x(3, this.isRequestingImmediatePlayback_);
        }
        if ((this.bitField0_ & 8) != 0) {
            I.writeString(abstractC4896k, 4, this.featureName_);
        }
        if ((this.bitField0_ & 16) != 0) {
            abstractC4896k.J(6, getCustomData());
        }
        if ((this.bitField0_ & 32) != 0) {
            abstractC4896k.J(7, getTracklist());
        }
        if ((this.bitField0_ & 64) != 0) {
            abstractC4896k.z(8, this.userInfo_);
        }
        if ((this.bitField0_ & 128) != 0) {
            abstractC4896k.z(9, this.metrics_);
        }
        getUnknownFields().writeTo(abstractC4896k);
    }

    private SystemPlaybackQueueProtobuf(I.b<?> bVar) {
        super(bVar);
        this.type_ = 1;
        this.replaceIntent_ = 1;
        this.isRequestingImmediatePlayback_ = false;
        this.featureName_ = "";
        AbstractC4890h.C0647h c0647h = AbstractC4890h.f55854b;
        this.userInfo_ = c0647h;
        this.metrics_ = c0647h;
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(SystemPlaybackQueueProtobuf systemPlaybackQueueProtobuf) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(systemPlaybackQueueProtobuf);
    }

    public static SystemPlaybackQueueProtobuf parseFrom(ByteBuffer byteBuffer, C4919x c4919x) throws L {
        return PARSER.parseFrom(byteBuffer, c4919x);
    }

    public static SystemPlaybackQueueProtobuf parseDelimitedFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (SystemPlaybackQueueProtobuf) I.parseDelimitedWithIOException(PARSER, inputStream, c4919x);
    }

    public static SystemPlaybackQueueProtobuf parseFrom(AbstractC4890h abstractC4890h) throws L {
        return PARSER.parseFrom(abstractC4890h);
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public SystemPlaybackQueueProtobuf getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder toBuilder() {
        int i10 = 0;
        return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
    }

    public static SystemPlaybackQueueProtobuf parseFrom(AbstractC4890h abstractC4890h, C4919x c4919x) throws L {
        return PARSER.parseFrom(abstractC4890h, c4919x);
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static SystemPlaybackQueueProtobuf parseFrom(byte[] bArr) throws L {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.I
    public Builder newBuilderForType(I.c cVar) {
        return new Builder(cVar, 0);
    }

    public static SystemPlaybackQueueProtobuf parseFrom(byte[] bArr, C4919x c4919x) throws L {
        return PARSER.parseFrom(bArr, c4919x);
    }

    public static SystemPlaybackQueueProtobuf parseFrom(InputStream inputStream) throws IOException {
        return (SystemPlaybackQueueProtobuf) I.parseWithIOException(PARSER, inputStream);
    }

    public static SystemPlaybackQueueProtobuf parseFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (SystemPlaybackQueueProtobuf) I.parseWithIOException(PARSER, inputStream, c4919x);
    }

    private SystemPlaybackQueueProtobuf() {
        this.type_ = 1;
        this.replaceIntent_ = 1;
        this.isRequestingImmediatePlayback_ = false;
        this.featureName_ = "";
        AbstractC4890h.C0647h c0647h = AbstractC4890h.f55854b;
        this.userInfo_ = c0647h;
        this.metrics_ = c0647h;
        this.memoizedIsInitialized = (byte) -1;
        this.type_ = 1;
        this.replaceIntent_ = 1;
        this.featureName_ = "";
        this.userInfo_ = c0647h;
        this.metrics_ = c0647h;
    }

    public static SystemPlaybackQueueProtobuf parseFrom(AbstractC4892i abstractC4892i) throws IOException {
        return (SystemPlaybackQueueProtobuf) I.parseWithIOException(PARSER, abstractC4892i);
    }

    public static SystemPlaybackQueueProtobuf parseFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
        return (SystemPlaybackQueueProtobuf) I.parseWithIOException(PARSER, abstractC4892i, c4919x);
    }
}
