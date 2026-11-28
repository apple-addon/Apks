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
import com.google.protobuf.InterfaceC17988g0;
import com.google.protobuf.InterfaceC17994j0;
import com.google.protobuf.InterfaceC18012s0;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Map;
import p155H4.C1894b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class SystemPlaybackQueueProtobuf extends AbstractC17945I implements SystemPlaybackQueueProtobufOrBuilder {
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
    private AbstractC17989h metrics_;
    private int replaceIntent_;
    private SystemPlaybackGenericTracklistQueueProtobuf tracklist_;
    private int type_;
    private AbstractC17989h userInfo_;
    private static final SystemPlaybackQueueProtobuf DEFAULT_INSTANCE = new SystemPlaybackQueueProtobuf();

    @Deprecated
    public static final InterfaceC18012s0<SystemPlaybackQueueProtobuf> PARSER = new AbstractC17979c<SystemPlaybackQueueProtobuf>() { // from class: com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.1
        @Override // com.google.protobuf.InterfaceC18012s0
        public SystemPlaybackQueueProtobuf parsePartialFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws C17951L {
            Builder builderNewBuilder = SystemPlaybackQueueProtobuf.newBuilder();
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
    public static final class Builder extends AbstractC17945I.b<Builder> implements SystemPlaybackQueueProtobufOrBuilder {
        private int bitField0_;
        private C17934C0<SystemPlaybackCustomDataQueueProtobuf, SystemPlaybackCustomDataQueueProtobuf.Builder, SystemPlaybackCustomDataQueueProtobufOrBuilder> customDataBuilder_;
        private SystemPlaybackCustomDataQueueProtobuf customData_;
        private Object featureName_;
        private boolean isRequestingImmediatePlayback_;
        private AbstractC17989h metrics_;
        private int replaceIntent_;
        private C17934C0<SystemPlaybackGenericTracklistQueueProtobuf, SystemPlaybackGenericTracklistQueueProtobuf.Builder, SystemPlaybackGenericTracklistQueueProtobufOrBuilder> tracklistBuilder_;
        private SystemPlaybackGenericTracklistQueueProtobuf tracklist_;
        private int type_;
        private AbstractC17989h userInfo_;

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
                C17934C0<SystemPlaybackCustomDataQueueProtobuf, SystemPlaybackCustomDataQueueProtobuf.Builder, SystemPlaybackCustomDataQueueProtobufOrBuilder> c17934c0 = this.customDataBuilder_;
                systemPlaybackQueueProtobuf.customData_ = c17934c0 == null ? this.customData_ : (SystemPlaybackCustomDataQueueProtobuf) c17934c0.m23146b();
                i10 |= 16;
            }
            if ((i11 & 32) != 0) {
                C17934C0<SystemPlaybackGenericTracklistQueueProtobuf, SystemPlaybackGenericTracklistQueueProtobuf.Builder, SystemPlaybackGenericTracklistQueueProtobufOrBuilder> c17934c1 = this.tracklistBuilder_;
                systemPlaybackQueueProtobuf.tracklist_ = c17934c1 == null ? this.tracklist_ : (SystemPlaybackGenericTracklistQueueProtobuf) c17934c1.m23146b();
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

        private C17934C0<SystemPlaybackCustomDataQueueProtobuf, SystemPlaybackCustomDataQueueProtobuf.Builder, SystemPlaybackCustomDataQueueProtobufOrBuilder> getCustomDataFieldBuilder() {
            if (this.customDataBuilder_ == null) {
                this.customDataBuilder_ = new C17934C0<>(getCustomData(), getParentForChildren(), isClean());
                this.customData_ = null;
            }
            return this.customDataBuilder_;
        }

        public static final C18007q.b getDescriptor() {
            return MRPlaybackQueueProto.internal_static_SystemPlaybackQueueProtobuf_descriptor;
        }

        private C17934C0<SystemPlaybackGenericTracklistQueueProtobuf, SystemPlaybackGenericTracklistQueueProtobuf.Builder, SystemPlaybackGenericTracklistQueueProtobufOrBuilder> getTracklistFieldBuilder() {
            if (this.tracklistBuilder_ == null) {
                this.tracklistBuilder_ = new C17934C0<>(getTracklist(), getParentForChildren(), isClean());
                this.tracklist_ = null;
            }
            return this.tracklistBuilder_;
        }

        private void maybeForceBuilderInitialization() {
            if (AbstractC17945I.alwaysUseFieldBuilders) {
                getCustomDataFieldBuilder();
                getTracklistFieldBuilder();
            }
        }

        public Builder clearCustomData() {
            this.bitField0_ &= -17;
            this.customData_ = null;
            C17934C0<SystemPlaybackCustomDataQueueProtobuf, SystemPlaybackCustomDataQueueProtobuf.Builder, SystemPlaybackCustomDataQueueProtobufOrBuilder> c17934c0 = this.customDataBuilder_;
            if (c17934c0 != null) {
                c17934c0.f57109a = null;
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
            C17934C0<SystemPlaybackGenericTracklistQueueProtobuf, SystemPlaybackGenericTracklistQueueProtobuf.Builder, SystemPlaybackGenericTracklistQueueProtobufOrBuilder> c17934c0 = this.tracklistBuilder_;
            if (c17934c0 != null) {
                c17934c0.f57109a = null;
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
            C17934C0<SystemPlaybackCustomDataQueueProtobuf, SystemPlaybackCustomDataQueueProtobuf.Builder, SystemPlaybackCustomDataQueueProtobufOrBuilder> c17934c0 = this.customDataBuilder_;
            if (c17934c0 != null) {
                return (SystemPlaybackCustomDataQueueProtobuf) c17934c0.m23149e();
            }
            SystemPlaybackCustomDataQueueProtobuf systemPlaybackCustomDataQueueProtobuf = this.customData_;
            return systemPlaybackCustomDataQueueProtobuf == null ? SystemPlaybackCustomDataQueueProtobuf.getDefaultInstance() : systemPlaybackCustomDataQueueProtobuf;
        }

        public SystemPlaybackCustomDataQueueProtobuf.Builder getCustomDataBuilder() {
            this.bitField0_ |= 16;
            onChanged();
            return (SystemPlaybackCustomDataQueueProtobuf.Builder) getCustomDataFieldBuilder().m23148d();
        }

        @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufOrBuilder
        public SystemPlaybackCustomDataQueueProtobufOrBuilder getCustomDataOrBuilder() {
            C17934C0<SystemPlaybackCustomDataQueueProtobuf, SystemPlaybackCustomDataQueueProtobuf.Builder, SystemPlaybackCustomDataQueueProtobufOrBuilder> c17934c0 = this.customDataBuilder_;
            if (c17934c0 != null) {
                return (SystemPlaybackCustomDataQueueProtobufOrBuilder) c17934c0.m23150f();
            }
            SystemPlaybackCustomDataQueueProtobuf systemPlaybackCustomDataQueueProtobuf = this.customData_;
            return systemPlaybackCustomDataQueueProtobuf == null ? SystemPlaybackCustomDataQueueProtobuf.getDefaultInstance() : systemPlaybackCustomDataQueueProtobuf;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public C18007q.b getDescriptorForType() {
            return MRPlaybackQueueProto.internal_static_SystemPlaybackQueueProtobuf_descriptor;
        }

        @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufOrBuilder
        public String getFeatureName() {
            Object obj = this.featureName_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.featureName_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufOrBuilder
        public AbstractC17989h getFeatureNameBytes() {
            Object obj = this.featureName_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.featureName_ = hVarM23436g;
            return hVarM23436g;
        }

        @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufOrBuilder
        public boolean getIsRequestingImmediatePlayback() {
            return this.isRequestingImmediatePlayback_;
        }

        @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufOrBuilder
        public AbstractC17989h getMetrics() {
            return this.metrics_;
        }

        @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufOrBuilder
        public SystemPlaybackQueueReplaceIntent getReplaceIntent() {
            SystemPlaybackQueueReplaceIntent systemPlaybackQueueReplaceIntentForNumber = SystemPlaybackQueueReplaceIntent.forNumber(this.replaceIntent_);
            return systemPlaybackQueueReplaceIntentForNumber == null ? SystemPlaybackQueueReplaceIntent.SystemPlaybackQueueReplaceIntentNonDestructive : systemPlaybackQueueReplaceIntentForNumber;
        }

        @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufOrBuilder
        public SystemPlaybackGenericTracklistQueueProtobuf getTracklist() {
            C17934C0<SystemPlaybackGenericTracklistQueueProtobuf, SystemPlaybackGenericTracklistQueueProtobuf.Builder, SystemPlaybackGenericTracklistQueueProtobufOrBuilder> c17934c0 = this.tracklistBuilder_;
            if (c17934c0 != null) {
                return (SystemPlaybackGenericTracklistQueueProtobuf) c17934c0.m23149e();
            }
            SystemPlaybackGenericTracklistQueueProtobuf systemPlaybackGenericTracklistQueueProtobuf = this.tracklist_;
            return systemPlaybackGenericTracklistQueueProtobuf == null ? SystemPlaybackGenericTracklistQueueProtobuf.getDefaultInstance() : systemPlaybackGenericTracklistQueueProtobuf;
        }

        public SystemPlaybackGenericTracklistQueueProtobuf.Builder getTracklistBuilder() {
            this.bitField0_ |= 32;
            onChanged();
            return (SystemPlaybackGenericTracklistQueueProtobuf.Builder) getTracklistFieldBuilder().m23148d();
        }

        @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufOrBuilder
        public SystemPlaybackGenericTracklistQueueProtobufOrBuilder getTracklistOrBuilder() {
            C17934C0<SystemPlaybackGenericTracklistQueueProtobuf, SystemPlaybackGenericTracklistQueueProtobuf.Builder, SystemPlaybackGenericTracklistQueueProtobufOrBuilder> c17934c0 = this.tracklistBuilder_;
            if (c17934c0 != null) {
                return (SystemPlaybackGenericTracklistQueueProtobufOrBuilder) c17934c0.m23150f();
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
        public AbstractC17989h getUserInfo() {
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

        @Override // com.google.protobuf.AbstractC17945I.b
        public AbstractC17945I.f internalGetFieldAccessorTable() {
            AbstractC17945I.f fVar = MRPlaybackQueueProto.internal_static_SystemPlaybackQueueProtobuf_fieldAccessorTable;
            fVar.m23256c(SystemPlaybackQueueProtobuf.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            if (hasType()) {
                return !hasCustomData() || getCustomData().isInitialized();
            }
            return false;
        }

        public Builder mergeCustomData(SystemPlaybackCustomDataQueueProtobuf systemPlaybackCustomDataQueueProtobuf) {
            SystemPlaybackCustomDataQueueProtobuf systemPlaybackCustomDataQueueProtobuf2;
            C17934C0<SystemPlaybackCustomDataQueueProtobuf, SystemPlaybackCustomDataQueueProtobuf.Builder, SystemPlaybackCustomDataQueueProtobufOrBuilder> c17934c0 = this.customDataBuilder_;
            if (c17934c0 != null) {
                c17934c0.m23151g(systemPlaybackCustomDataQueueProtobuf);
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
            C17934C0<SystemPlaybackGenericTracklistQueueProtobuf, SystemPlaybackGenericTracklistQueueProtobuf.Builder, SystemPlaybackGenericTracklistQueueProtobufOrBuilder> c17934c0 = this.tracklistBuilder_;
            if (c17934c0 != null) {
                c17934c0.m23151g(systemPlaybackGenericTracklistQueueProtobuf);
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
            C17934C0<SystemPlaybackCustomDataQueueProtobuf, SystemPlaybackCustomDataQueueProtobuf.Builder, SystemPlaybackCustomDataQueueProtobufOrBuilder> c17934c0 = this.customDataBuilder_;
            if (c17934c0 == null) {
                systemPlaybackCustomDataQueueProtobuf.getClass();
                this.customData_ = systemPlaybackCustomDataQueueProtobuf;
            } else {
                c17934c0.m23153i(systemPlaybackCustomDataQueueProtobuf);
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

        public Builder setFeatureNameBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.featureName_ = abstractC17989h;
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

        public Builder setMetrics(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.metrics_ = abstractC17989h;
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
            C17934C0<SystemPlaybackGenericTracklistQueueProtobuf, SystemPlaybackGenericTracklistQueueProtobuf.Builder, SystemPlaybackGenericTracklistQueueProtobufOrBuilder> c17934c0 = this.tracklistBuilder_;
            if (c17934c0 == null) {
                systemPlaybackGenericTracklistQueueProtobuf.getClass();
                this.tracklist_ = systemPlaybackGenericTracklistQueueProtobuf;
            } else {
                c17934c0.m23153i(systemPlaybackGenericTracklistQueueProtobuf);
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

        public Builder setUserInfo(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.userInfo_ = abstractC17989h;
            this.bitField0_ |= 64;
            onChanged();
            return this;
        }

        public /* synthetic */ Builder(AbstractC17945I.c cVar, int i10) {
            this(cVar);
        }

        private Builder() {
            this.type_ = 1;
            this.replaceIntent_ = 1;
            this.featureName_ = "";
            AbstractC17989h.h hVar = AbstractC17989h.f57332b;
            this.userInfo_ = hVar;
            this.metrics_ = hVar;
            maybeForceBuilderInitialization();
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
        public Builder addRepeatedField(C18007q.g gVar, Object obj) {
            return (Builder) super.addRepeatedField(gVar, obj);
        }

        @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
        public SystemPlaybackQueueProtobuf build() {
            SystemPlaybackQueueProtobuf systemPlaybackQueueProtobufBuildPartial = buildPartial();
            if (systemPlaybackQueueProtobufBuildPartial.isInitialized()) {
                return systemPlaybackQueueProtobufBuildPartial;
            }
            throw AbstractC17975a.a.newUninitializedMessageException((InterfaceC17982d0) systemPlaybackQueueProtobufBuildPartial);
        }

        @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
        public SystemPlaybackQueueProtobuf buildPartial() {
            SystemPlaybackQueueProtobuf systemPlaybackQueueProtobuf = new SystemPlaybackQueueProtobuf(this);
            if (this.bitField0_ != 0) {
                buildPartial0(systemPlaybackQueueProtobuf);
            }
            onBuilt();
            return systemPlaybackQueueProtobuf;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
        public Builder clearField(C18007q.g gVar) {
            return (Builder) super.clearField(gVar);
        }

        @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public SystemPlaybackQueueProtobuf getDefaultInstanceForType() {
            return SystemPlaybackQueueProtobuf.getDefaultInstance();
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
            this.type_ = 1;
            this.replaceIntent_ = 1;
            this.isRequestingImmediatePlayback_ = false;
            this.featureName_ = "";
            this.customData_ = null;
            C17934C0<SystemPlaybackCustomDataQueueProtobuf, SystemPlaybackCustomDataQueueProtobuf.Builder, SystemPlaybackCustomDataQueueProtobufOrBuilder> c17934c0 = this.customDataBuilder_;
            if (c17934c0 != null) {
                c17934c0.f57109a = null;
                this.customDataBuilder_ = null;
            }
            this.tracklist_ = null;
            C17934C0<SystemPlaybackGenericTracklistQueueProtobuf, SystemPlaybackGenericTracklistQueueProtobuf.Builder, SystemPlaybackGenericTracklistQueueProtobufOrBuilder> c17934c1 = this.tracklistBuilder_;
            if (c17934c1 != null) {
                c17934c1.f57109a = null;
                this.tracklistBuilder_ = null;
            }
            AbstractC17989h.h hVar = AbstractC17989h.f57332b;
            this.userInfo_ = hVar;
            this.metrics_ = hVar;
            return this;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a, com.google.protobuf.AbstractC17977b.a
        /* JADX INFO: renamed from: clone */
        public Builder mo32334clone() {
            return (Builder) super.mo32334clone();
        }

        @Override // com.google.protobuf.AbstractC17975a.a, com.google.protobuf.InterfaceC17982d0.a
        public Builder mergeFrom(InterfaceC17982d0 interfaceC17982d0) {
            if (interfaceC17982d0 instanceof SystemPlaybackQueueProtobuf) {
                return mergeFrom((SystemPlaybackQueueProtobuf) interfaceC17982d0);
            }
            super.mergeFrom(interfaceC17982d0);
            return this;
        }

        public Builder setCustomData(SystemPlaybackCustomDataQueueProtobuf.Builder builder) {
            C17934C0<SystemPlaybackCustomDataQueueProtobuf, SystemPlaybackCustomDataQueueProtobuf.Builder, SystemPlaybackCustomDataQueueProtobufOrBuilder> c17934c0 = this.customDataBuilder_;
            if (c17934c0 == null) {
                this.customData_ = builder.build();
            } else {
                c17934c0.m23153i(builder.build());
            }
            this.bitField0_ |= 16;
            onChanged();
            return this;
        }

        public Builder setTracklist(SystemPlaybackGenericTracklistQueueProtobuf.Builder builder) {
            C17934C0<SystemPlaybackGenericTracklistQueueProtobuf, SystemPlaybackGenericTracklistQueueProtobuf.Builder, SystemPlaybackGenericTracklistQueueProtobufOrBuilder> c17934c0 = this.tracklistBuilder_;
            if (c17934c0 == null) {
                this.tracklist_ = builder.build();
            } else {
                c17934c0.m23153i(builder.build());
            }
            this.bitField0_ |= 32;
            onChanged();
            return this;
        }

        private Builder(AbstractC17945I.c cVar) {
            super(cVar);
            this.type_ = 1;
            this.replaceIntent_ = 1;
            this.featureName_ = "";
            AbstractC17989h.h hVar = AbstractC17989h.f57332b;
            this.userInfo_ = hVar;
            this.metrics_ = hVar;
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
            mo32335mergeUnknownFields(systemPlaybackQueueProtobuf.getUnknownFields());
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
                                if (SystemPlaybackQueueType.forNumber(iMo23475o) == null) {
                                    mergeUnknownVarintField(1, iMo23475o);
                                } else {
                                    this.type_ = iMo23475o;
                                    this.bitField0_ |= 1;
                                }
                            } else if (iMo23461F == 16) {
                                int iMo23475o2 = abstractC17991i.mo23475o();
                                if (SystemPlaybackQueueReplaceIntent.forNumber(iMo23475o2) == null) {
                                    mergeUnknownVarintField(2, iMo23475o2);
                                } else {
                                    this.replaceIntent_ = iMo23475o2;
                                    this.bitField0_ |= 2;
                                }
                            } else if (iMo23461F == 24) {
                                this.isRequestingImmediatePlayback_ = abstractC17991i.mo23472l();
                                this.bitField0_ |= 4;
                            } else if (iMo23461F == 34) {
                                this.featureName_ = abstractC17991i.mo23473m();
                                this.bitField0_ |= 8;
                            } else if (iMo23461F == 50) {
                                abstractC17991i.mo23483w(getCustomDataFieldBuilder().m23148d(), c18021x);
                                this.bitField0_ |= 16;
                            } else if (iMo23461F == 58) {
                                abstractC17991i.mo23483w(getTracklistFieldBuilder().m23148d(), c18021x);
                                this.bitField0_ |= 32;
                            } else if (iMo23461F == 66) {
                                this.userInfo_ = abstractC17991i.mo23473m();
                                this.bitField0_ |= 64;
                            } else if (iMo23461F != 74) {
                                if (!super.parseUnknownField(abstractC17991i, c18021x, iMo23461F)) {
                                }
                            } else {
                                this.metrics_ = abstractC17991i.mo23473m();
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

    /* JADX INFO: compiled from: MusicApp */
    public static final class SystemPlaybackCustomDataQueueProtobuf extends AbstractC17945I implements SystemPlaybackCustomDataQueueProtobufOrBuilder {
        public static final int DATA_FIELD_NUMBER = 2;
        public static final int IDENTIFIER_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private int bitField0_;
        private AbstractC17989h data_;
        private volatile Object identifier_;
        private byte memoizedIsInitialized;
        private static final SystemPlaybackCustomDataQueueProtobuf DEFAULT_INSTANCE = new SystemPlaybackCustomDataQueueProtobuf();

        @Deprecated
        public static final InterfaceC18012s0<SystemPlaybackCustomDataQueueProtobuf> PARSER = new AbstractC17979c<SystemPlaybackCustomDataQueueProtobuf>() { // from class: com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf.1
            @Override // com.google.protobuf.InterfaceC18012s0
            public SystemPlaybackCustomDataQueueProtobuf parsePartialFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws C17951L {
                Builder builderNewBuilder = SystemPlaybackCustomDataQueueProtobuf.newBuilder();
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
        public static final class Builder extends AbstractC17945I.b<Builder> implements SystemPlaybackCustomDataQueueProtobufOrBuilder {
            private int bitField0_;
            private AbstractC17989h data_;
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

            public static final C18007q.b getDescriptor() {
                return MRPlaybackQueueProto.f49646xa45320d3;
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
            public AbstractC17989h getData() {
                return this.data_;
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public C18007q.b getDescriptorForType() {
                return MRPlaybackQueueProto.f49646xa45320d3;
            }

            @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobufOrBuilder
            public String getIdentifier() {
                Object obj = this.identifier_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
                abstractC17989h.getClass();
                String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
                if (abstractC17989h.mo23444r()) {
                    this.identifier_ = strM23438B;
                }
                return strM23438B;
            }

            @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobufOrBuilder
            public AbstractC17989h getIdentifierBytes() {
                Object obj = this.identifier_;
                if (!(obj instanceof String)) {
                    return (AbstractC17989h) obj;
                }
                AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
                this.identifier_ = hVarM23436g;
                return hVarM23436g;
            }

            @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobufOrBuilder
            public boolean hasData() {
                return (this.bitField0_ & 2) != 0;
            }

            @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobufOrBuilder
            public boolean hasIdentifier() {
                return (this.bitField0_ & 1) != 0;
            }

            @Override // com.google.protobuf.AbstractC17945I.b
            public AbstractC17945I.f internalGetFieldAccessorTable() {
                AbstractC17945I.f fVar = MRPlaybackQueueProto.f49647x8709c451;
                fVar.m23256c(SystemPlaybackCustomDataQueueProtobuf.class, Builder.class);
                return fVar;
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final boolean isInitialized() {
                return hasIdentifier() && hasData();
            }

            public Builder setData(AbstractC17989h abstractC17989h) {
                abstractC17989h.getClass();
                this.data_ = abstractC17989h;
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

            public Builder setIdentifierBytes(AbstractC17989h abstractC17989h) {
                abstractC17989h.getClass();
                this.identifier_ = abstractC17989h;
                this.bitField0_ |= 1;
                onChanged();
                return this;
            }

            public /* synthetic */ Builder(AbstractC17945I.c cVar, int i10) {
                this(cVar);
            }

            private Builder() {
                this.identifier_ = "";
                this.data_ = AbstractC17989h.f57332b;
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
            public Builder addRepeatedField(C18007q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
            public SystemPlaybackCustomDataQueueProtobuf build() {
                SystemPlaybackCustomDataQueueProtobuf systemPlaybackCustomDataQueueProtobufBuildPartial = buildPartial();
                if (systemPlaybackCustomDataQueueProtobufBuildPartial.isInitialized()) {
                    return systemPlaybackCustomDataQueueProtobufBuildPartial;
                }
                throw AbstractC17975a.a.newUninitializedMessageException((InterfaceC17982d0) systemPlaybackCustomDataQueueProtobufBuildPartial);
            }

            @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
            public SystemPlaybackCustomDataQueueProtobuf buildPartial() {
                SystemPlaybackCustomDataQueueProtobuf systemPlaybackCustomDataQueueProtobuf = new SystemPlaybackCustomDataQueueProtobuf(this);
                if (this.bitField0_ != 0) {
                    buildPartial0(systemPlaybackCustomDataQueueProtobuf);
                }
                onBuilt();
                return systemPlaybackCustomDataQueueProtobuf;
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
            public Builder clearField(C18007q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public SystemPlaybackCustomDataQueueProtobuf getDefaultInstanceForType() {
                return SystemPlaybackCustomDataQueueProtobuf.getDefaultInstance();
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
                this.identifier_ = "";
                this.data_ = AbstractC17989h.f57332b;
                return this;
            }

            private Builder(AbstractC17945I.c cVar) {
                super(cVar);
                this.identifier_ = "";
                this.data_ = AbstractC17989h.f57332b;
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a, com.google.protobuf.AbstractC17977b.a
            /* JADX INFO: renamed from: clone */
            public Builder mo32334clone() {
                return (Builder) super.mo32334clone();
            }

            @Override // com.google.protobuf.AbstractC17975a.a, com.google.protobuf.InterfaceC17982d0.a
            public Builder mergeFrom(InterfaceC17982d0 interfaceC17982d0) {
                if (interfaceC17982d0 instanceof SystemPlaybackCustomDataQueueProtobuf) {
                    return mergeFrom((SystemPlaybackCustomDataQueueProtobuf) interfaceC17982d0);
                }
                super.mergeFrom(interfaceC17982d0);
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
                mo32335mergeUnknownFields(systemPlaybackCustomDataQueueProtobuf.getUnknownFields());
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
                                    this.identifier_ = abstractC17991i.mo23473m();
                                    this.bitField0_ |= 1;
                                } else if (iMo23461F != 18) {
                                    if (!super.parseUnknownField(abstractC17991i, c18021x, iMo23461F)) {
                                    }
                                } else {
                                    this.data_ = abstractC17991i.mo23473m();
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

        public /* synthetic */ SystemPlaybackCustomDataQueueProtobuf(Builder builder) {
            this((AbstractC17945I.b<?>) builder);
        }

        public static SystemPlaybackCustomDataQueueProtobuf getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final C18007q.b getDescriptor() {
            return MRPlaybackQueueProto.f49646xa45320d3;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static SystemPlaybackCustomDataQueueProtobuf parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (SystemPlaybackCustomDataQueueProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static SystemPlaybackCustomDataQueueProtobuf parseFrom(ByteBuffer byteBuffer) throws C17951L {
            return PARSER.parseFrom(byteBuffer);
        }

        public static InterfaceC18012s0<SystemPlaybackCustomDataQueueProtobuf> parser() {
            return PARSER;
        }

        @Override // com.google.protobuf.AbstractC17975a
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
        public AbstractC17989h getData() {
            return this.data_;
        }

        @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobufOrBuilder
        public String getIdentifier() {
            Object obj = this.identifier_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.identifier_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobufOrBuilder
        public AbstractC17989h getIdentifierBytes() {
            Object obj = this.identifier_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.identifier_ = hVarM23436g;
            return hVarM23436g;
        }

        @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17988g0
        public InterfaceC18012s0<SystemPlaybackCustomDataQueueProtobuf> getParserForType() {
            return PARSER;
        }

        @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
        public int getSerializedSize() {
            int i10 = this.memoizedSize;
            if (i10 != -1) {
                return i10;
            }
            int iComputeStringSize = (this.bitField0_ & 1) != 0 ? AbstractC17945I.computeStringSize(1, this.identifier_) : 0;
            if ((this.bitField0_ & 2) != 0) {
                iComputeStringSize += AbstractC17995k.m23560c(2, this.data_);
            }
            int serializedSize = getUnknownFields().getSerializedSize() + iComputeStringSize;
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final C17954M0 getUnknownFields() {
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

        @Override // com.google.protobuf.AbstractC17975a
        public int hashCode() {
            int i10 = this.memoizedHashCode;
            if (i10 != 0) {
                return i10;
            }
            int iHashCode = getDescriptor().hashCode() + 779;
            if (hasIdentifier()) {
                iHashCode = C1894b.m3196a(iHashCode, 37, 1, 53) + getIdentifier().hashCode();
            }
            if (hasData()) {
                iHashCode = C1894b.m3196a(iHashCode, 37, 2, 53) + getData().hashCode();
            }
            int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.google.protobuf.AbstractC17945I
        public AbstractC17945I.f internalGetFieldAccessorTable() {
            AbstractC17945I.f fVar = MRPlaybackQueueProto.f49647x8709c451;
            fVar.m23256c(SystemPlaybackCustomDataQueueProtobuf.class, Builder.class);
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

        @Override // com.google.protobuf.AbstractC17945I
        public Object newInstance(AbstractC17945I.g gVar) {
            return new SystemPlaybackCustomDataQueueProtobuf();
        }

        @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
        public void writeTo(AbstractC17995k abstractC17995k) throws IOException {
            if ((this.bitField0_ & 1) != 0) {
                AbstractC17945I.writeString(abstractC17995k, 1, this.identifier_);
            }
            if ((this.bitField0_ & 2) != 0) {
                abstractC17995k.mo23604z(2, this.data_);
            }
            getUnknownFields().writeTo(abstractC17995k);
        }

        private SystemPlaybackCustomDataQueueProtobuf(AbstractC17945I.b<?> bVar) {
            super(bVar);
            this.identifier_ = "";
            this.data_ = AbstractC17989h.f57332b;
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(SystemPlaybackCustomDataQueueProtobuf systemPlaybackCustomDataQueueProtobuf) {
            return DEFAULT_INSTANCE.toBuilder().mergeFrom(systemPlaybackCustomDataQueueProtobuf);
        }

        public static SystemPlaybackCustomDataQueueProtobuf parseFrom(ByteBuffer byteBuffer, C18021x c18021x) throws C17951L {
            return PARSER.parseFrom(byteBuffer, c18021x);
        }

        public static SystemPlaybackCustomDataQueueProtobuf parseDelimitedFrom(InputStream inputStream, C18021x c18021x) throws IOException {
            return (SystemPlaybackCustomDataQueueProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream, c18021x);
        }

        public static SystemPlaybackCustomDataQueueProtobuf parseFrom(AbstractC17989h abstractC17989h) throws C17951L {
            return PARSER.parseFrom(abstractC17989h);
        }

        @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public SystemPlaybackCustomDataQueueProtobuf getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
        public Builder toBuilder() {
            int i10 = 0;
            return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
        }

        public static SystemPlaybackCustomDataQueueProtobuf parseFrom(AbstractC17989h abstractC17989h, C18021x c18021x) throws C17951L {
            return PARSER.parseFrom(abstractC17989h, c18021x);
        }

        @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
        public Builder newBuilderForType() {
            return newBuilder();
        }

        public static SystemPlaybackCustomDataQueueProtobuf parseFrom(byte[] bArr) throws C17951L {
            return PARSER.parseFrom(bArr);
        }

        @Override // com.google.protobuf.AbstractC17945I
        public Builder newBuilderForType(AbstractC17945I.c cVar) {
            return new Builder(cVar, 0);
        }

        private SystemPlaybackCustomDataQueueProtobuf() {
            this.identifier_ = "";
            AbstractC17989h.h hVar = AbstractC17989h.f57332b;
            this.data_ = hVar;
            this.memoizedIsInitialized = (byte) -1;
            this.identifier_ = "";
            this.data_ = hVar;
        }

        public static SystemPlaybackCustomDataQueueProtobuf parseFrom(byte[] bArr, C18021x c18021x) throws C17951L {
            return PARSER.parseFrom(bArr, c18021x);
        }

        public static SystemPlaybackCustomDataQueueProtobuf parseFrom(InputStream inputStream) throws IOException {
            return (SystemPlaybackCustomDataQueueProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream);
        }

        public static SystemPlaybackCustomDataQueueProtobuf parseFrom(InputStream inputStream, C18021x c18021x) throws IOException {
            return (SystemPlaybackCustomDataQueueProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream, c18021x);
        }

        public static SystemPlaybackCustomDataQueueProtobuf parseFrom(AbstractC17991i abstractC17991i) throws IOException {
            return (SystemPlaybackCustomDataQueueProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i);
        }

        public static SystemPlaybackCustomDataQueueProtobuf parseFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws IOException {
            return (SystemPlaybackCustomDataQueueProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i, c18021x);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface SystemPlaybackCustomDataQueueProtobufOrBuilder extends InterfaceC17994j0 {
        /* synthetic */ List findInitializationErrors();

        @Override // com.google.protobuf.InterfaceC17994j0
        /* synthetic */ Map getAllFields();

        AbstractC17989h getData();

        @Override // com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ InterfaceC17982d0 getDefaultInstanceForType();

        @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ InterfaceC17988g0 getDefaultInstanceForType();

        @Override // com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ C18007q.b getDescriptorForType();

        @Override // com.google.protobuf.InterfaceC17994j0
        /* synthetic */ Object getField(C18007q.g gVar);

        String getIdentifier();

        AbstractC17989h getIdentifierBytes();

        /* synthetic */ String getInitializationErrorString();

        /* synthetic */ C18007q.g getOneofFieldDescriptor(C18007q.k kVar);

        /* synthetic */ Object getRepeatedField(C18007q.g gVar, int i10);

        /* synthetic */ int getRepeatedFieldCount(C18007q.g gVar);

        @Override // com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ C17954M0 getUnknownFields();

        boolean hasData();

        @Override // com.google.protobuf.InterfaceC17994j0
        /* synthetic */ boolean hasField(C18007q.g gVar);

        boolean hasIdentifier();

        /* synthetic */ boolean hasOneof(C18007q.k kVar);

        @Override // com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ boolean isInitialized();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class SystemPlaybackGenericTracklistQueueProtobuf extends AbstractC17945I implements SystemPlaybackGenericTracklistQueueProtobufOrBuilder {
        public static final int COLLECTIONIDENTIFIERSET_FIELD_NUMBER = 3;
        public static final int FIRSTTRACKIDENTIFIER_FIELD_NUMBER = 1;
        public static final int REPEATMODE_FIELD_NUMBER = 5;
        public static final int SHUFFLEMODE_FIELD_NUMBER = 4;
        public static final int TRACKIDENTIFIERS_FIELD_NUMBER = 2;
        private static final long serialVersionUID = 0;
        private int bitField0_;
        private AbstractC17989h collectionIdentifierSet_;
        private volatile Object firstTrackIdentifier_;
        private byte memoizedIsInitialized;
        private int repeatMode_;
        private int shuffleMode_;
        private volatile Object trackIdentifiers_;
        private static final SystemPlaybackGenericTracklistQueueProtobuf DEFAULT_INSTANCE = new SystemPlaybackGenericTracklistQueueProtobuf();

        @Deprecated
        public static final InterfaceC18012s0<SystemPlaybackGenericTracklistQueueProtobuf> PARSER = new AbstractC17979c<SystemPlaybackGenericTracklistQueueProtobuf>() { // from class: com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf.1
            @Override // com.google.protobuf.InterfaceC18012s0
            public SystemPlaybackGenericTracklistQueueProtobuf parsePartialFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws C17951L {
                Builder builderNewBuilder = SystemPlaybackGenericTracklistQueueProtobuf.newBuilder();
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
        public static final class Builder extends AbstractC17945I.b<Builder> implements SystemPlaybackGenericTracklistQueueProtobufOrBuilder {
            private int bitField0_;
            private AbstractC17989h collectionIdentifierSet_;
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

            public static final C18007q.b getDescriptor() {
                return MRPlaybackQueueProto.f49648xfc2084ea;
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
            public AbstractC17989h getCollectionIdentifierSet() {
                return this.collectionIdentifierSet_;
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public C18007q.b getDescriptorForType() {
                return MRPlaybackQueueProto.f49648xfc2084ea;
            }

            @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobufOrBuilder
            public String getFirstTrackIdentifier() {
                Object obj = this.firstTrackIdentifier_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
                abstractC17989h.getClass();
                String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
                if (abstractC17989h.mo23444r()) {
                    this.firstTrackIdentifier_ = strM23438B;
                }
                return strM23438B;
            }

            @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobufOrBuilder
            public AbstractC17989h getFirstTrackIdentifierBytes() {
                Object obj = this.firstTrackIdentifier_;
                if (!(obj instanceof String)) {
                    return (AbstractC17989h) obj;
                }
                AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
                this.firstTrackIdentifier_ = hVarM23436g;
                return hVarM23436g;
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
                AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
                abstractC17989h.getClass();
                String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
                if (abstractC17989h.mo23444r()) {
                    this.trackIdentifiers_ = strM23438B;
                }
                return strM23438B;
            }

            @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobufOrBuilder
            public AbstractC17989h getTrackIdentifiersBytes() {
                Object obj = this.trackIdentifiers_;
                if (!(obj instanceof String)) {
                    return (AbstractC17989h) obj;
                }
                AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
                this.trackIdentifiers_ = hVarM23436g;
                return hVarM23436g;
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

            @Override // com.google.protobuf.AbstractC17945I.b
            public AbstractC17945I.f internalGetFieldAccessorTable() {
                AbstractC17945I.f fVar = MRPlaybackQueueProto.f49649xcf592168;
                fVar.m23256c(SystemPlaybackGenericTracklistQueueProtobuf.class, Builder.class);
                return fVar;
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public Builder setCollectionIdentifierSet(AbstractC17989h abstractC17989h) {
                abstractC17989h.getClass();
                this.collectionIdentifierSet_ = abstractC17989h;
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

            public Builder setFirstTrackIdentifierBytes(AbstractC17989h abstractC17989h) {
                abstractC17989h.getClass();
                this.firstTrackIdentifier_ = abstractC17989h;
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

            public Builder setTrackIdentifiersBytes(AbstractC17989h abstractC17989h) {
                abstractC17989h.getClass();
                this.trackIdentifiers_ = abstractC17989h;
                this.bitField0_ |= 2;
                onChanged();
                return this;
            }

            public /* synthetic */ Builder(AbstractC17945I.c cVar, int i10) {
                this(cVar);
            }

            private Builder() {
                this.firstTrackIdentifier_ = "";
                this.trackIdentifiers_ = "";
                this.collectionIdentifierSet_ = AbstractC17989h.f57332b;
                this.shuffleMode_ = 0;
                this.repeatMode_ = 0;
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
            public Builder addRepeatedField(C18007q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
            public SystemPlaybackGenericTracklistQueueProtobuf build() {
                SystemPlaybackGenericTracklistQueueProtobuf systemPlaybackGenericTracklistQueueProtobufBuildPartial = buildPartial();
                if (systemPlaybackGenericTracklistQueueProtobufBuildPartial.isInitialized()) {
                    return systemPlaybackGenericTracklistQueueProtobufBuildPartial;
                }
                throw AbstractC17975a.a.newUninitializedMessageException((InterfaceC17982d0) systemPlaybackGenericTracklistQueueProtobufBuildPartial);
            }

            @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
            public SystemPlaybackGenericTracklistQueueProtobuf buildPartial() {
                SystemPlaybackGenericTracklistQueueProtobuf systemPlaybackGenericTracklistQueueProtobuf = new SystemPlaybackGenericTracklistQueueProtobuf(this);
                if (this.bitField0_ != 0) {
                    buildPartial0(systemPlaybackGenericTracklistQueueProtobuf);
                }
                onBuilt();
                return systemPlaybackGenericTracklistQueueProtobuf;
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
            public Builder clearField(C18007q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public SystemPlaybackGenericTracklistQueueProtobuf getDefaultInstanceForType() {
                return SystemPlaybackGenericTracklistQueueProtobuf.getDefaultInstance();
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
                this.firstTrackIdentifier_ = "";
                this.trackIdentifiers_ = "";
                this.collectionIdentifierSet_ = AbstractC17989h.f57332b;
                this.shuffleMode_ = 0;
                this.repeatMode_ = 0;
                return this;
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a, com.google.protobuf.AbstractC17977b.a
            /* JADX INFO: renamed from: clone */
            public Builder mo32334clone() {
                return (Builder) super.mo32334clone();
            }

            @Override // com.google.protobuf.AbstractC17975a.a, com.google.protobuf.InterfaceC17982d0.a
            public Builder mergeFrom(InterfaceC17982d0 interfaceC17982d0) {
                if (interfaceC17982d0 instanceof SystemPlaybackGenericTracklistQueueProtobuf) {
                    return mergeFrom((SystemPlaybackGenericTracklistQueueProtobuf) interfaceC17982d0);
                }
                super.mergeFrom(interfaceC17982d0);
                return this;
            }

            private Builder(AbstractC17945I.c cVar) {
                super(cVar);
                this.firstTrackIdentifier_ = "";
                this.trackIdentifiers_ = "";
                this.collectionIdentifierSet_ = AbstractC17989h.f57332b;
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
                mo32335mergeUnknownFields(systemPlaybackGenericTracklistQueueProtobuf.getUnknownFields());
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
                                    this.firstTrackIdentifier_ = abstractC17991i.mo23473m();
                                    this.bitField0_ |= 1;
                                } else if (iMo23461F == 18) {
                                    this.trackIdentifiers_ = abstractC17991i.mo23473m();
                                    this.bitField0_ |= 2;
                                } else if (iMo23461F == 26) {
                                    this.collectionIdentifierSet_ = abstractC17991i.mo23473m();
                                    this.bitField0_ |= 4;
                                } else if (iMo23461F == 32) {
                                    int iMo23475o = abstractC17991i.mo23475o();
                                    if (ShuffleModeProtobuf.forNumber(iMo23475o) == null) {
                                        mergeUnknownVarintField(4, iMo23475o);
                                    } else {
                                        this.shuffleMode_ = iMo23475o;
                                        this.bitField0_ |= 8;
                                    }
                                } else if (iMo23461F != 40) {
                                    if (!super.parseUnknownField(abstractC17991i, c18021x, iMo23461F)) {
                                    }
                                } else {
                                    int iMo23475o2 = abstractC17991i.mo23475o();
                                    if (RepeatModeProtobuf.forNumber(iMo23475o2) == null) {
                                        mergeUnknownVarintField(5, iMo23475o2);
                                    } else {
                                        this.repeatMode_ = iMo23475o2;
                                        this.bitField0_ |= 16;
                                    }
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

        public /* synthetic */ SystemPlaybackGenericTracklistQueueProtobuf(Builder builder) {
            this((AbstractC17945I.b<?>) builder);
        }

        public static SystemPlaybackGenericTracklistQueueProtobuf getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final C18007q.b getDescriptor() {
            return MRPlaybackQueueProto.f49648xfc2084ea;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static SystemPlaybackGenericTracklistQueueProtobuf parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (SystemPlaybackGenericTracklistQueueProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static SystemPlaybackGenericTracklistQueueProtobuf parseFrom(ByteBuffer byteBuffer) throws C17951L {
            return PARSER.parseFrom(byteBuffer);
        }

        public static InterfaceC18012s0<SystemPlaybackGenericTracklistQueueProtobuf> parser() {
            return PARSER;
        }

        @Override // com.google.protobuf.AbstractC17975a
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
        public AbstractC17989h getCollectionIdentifierSet() {
            return this.collectionIdentifierSet_;
        }

        @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobufOrBuilder
        public String getFirstTrackIdentifier() {
            Object obj = this.firstTrackIdentifier_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.firstTrackIdentifier_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobufOrBuilder
        public AbstractC17989h getFirstTrackIdentifierBytes() {
            Object obj = this.firstTrackIdentifier_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.firstTrackIdentifier_ = hVarM23436g;
            return hVarM23436g;
        }

        @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17988g0
        public InterfaceC18012s0<SystemPlaybackGenericTracklistQueueProtobuf> getParserForType() {
            return PARSER;
        }

        @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobufOrBuilder
        public RepeatModeProtobuf getRepeatMode() {
            RepeatModeProtobuf repeatModeProtobufForNumber = RepeatModeProtobuf.forNumber(this.repeatMode_);
            return repeatModeProtobufForNumber == null ? RepeatModeProtobuf.RepeatModeProtobuf_Unknown : repeatModeProtobufForNumber;
        }

        @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
        public int getSerializedSize() {
            int i10 = this.memoizedSize;
            if (i10 != -1) {
                return i10;
            }
            int iComputeStringSize = (this.bitField0_ & 1) != 0 ? AbstractC17945I.computeStringSize(1, this.firstTrackIdentifier_) : 0;
            if ((this.bitField0_ & 2) != 0) {
                iComputeStringSize += AbstractC17945I.computeStringSize(2, this.trackIdentifiers_);
            }
            if ((this.bitField0_ & 4) != 0) {
                iComputeStringSize += AbstractC17995k.m23560c(3, this.collectionIdentifierSet_);
            }
            if ((this.bitField0_ & 8) != 0) {
                iComputeStringSize += AbstractC17995k.m23563f(4, this.shuffleMode_);
            }
            if ((this.bitField0_ & 16) != 0) {
                iComputeStringSize += AbstractC17995k.m23563f(5, this.repeatMode_);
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
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.trackIdentifiers_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobufOrBuilder
        public AbstractC17989h getTrackIdentifiersBytes() {
            Object obj = this.trackIdentifiers_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.trackIdentifiers_ = hVarM23436g;
            return hVarM23436g;
        }

        @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final C17954M0 getUnknownFields() {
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

        @Override // com.google.protobuf.AbstractC17975a
        public int hashCode() {
            int i10 = this.memoizedHashCode;
            if (i10 != 0) {
                return i10;
            }
            int iHashCode = getDescriptor().hashCode() + 779;
            if (hasFirstTrackIdentifier()) {
                iHashCode = C1894b.m3196a(iHashCode, 37, 1, 53) + getFirstTrackIdentifier().hashCode();
            }
            if (hasTrackIdentifiers()) {
                iHashCode = C1894b.m3196a(iHashCode, 37, 2, 53) + getTrackIdentifiers().hashCode();
            }
            if (hasCollectionIdentifierSet()) {
                iHashCode = C1894b.m3196a(iHashCode, 37, 3, 53) + getCollectionIdentifierSet().hashCode();
            }
            if (hasShuffleMode()) {
                iHashCode = C1894b.m3196a(iHashCode, 37, 4, 53) + this.shuffleMode_;
            }
            if (hasRepeatMode()) {
                iHashCode = C1894b.m3196a(iHashCode, 37, 5, 53) + this.repeatMode_;
            }
            int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.google.protobuf.AbstractC17945I
        public AbstractC17945I.f internalGetFieldAccessorTable() {
            AbstractC17945I.f fVar = MRPlaybackQueueProto.f49649xcf592168;
            fVar.m23256c(SystemPlaybackGenericTracklistQueueProtobuf.class, Builder.class);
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
            return new SystemPlaybackGenericTracklistQueueProtobuf();
        }

        @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
        public void writeTo(AbstractC17995k abstractC17995k) throws IOException {
            if ((this.bitField0_ & 1) != 0) {
                AbstractC17945I.writeString(abstractC17995k, 1, this.firstTrackIdentifier_);
            }
            if ((this.bitField0_ & 2) != 0) {
                AbstractC17945I.writeString(abstractC17995k, 2, this.trackIdentifiers_);
            }
            if ((this.bitField0_ & 4) != 0) {
                abstractC17995k.mo23604z(3, this.collectionIdentifierSet_);
            }
            if ((this.bitField0_ & 8) != 0) {
                abstractC17995k.mo23586H(4, this.shuffleMode_);
            }
            if ((this.bitField0_ & 16) != 0) {
                abstractC17995k.mo23586H(5, this.repeatMode_);
            }
            getUnknownFields().writeTo(abstractC17995k);
        }

        private SystemPlaybackGenericTracklistQueueProtobuf(AbstractC17945I.b<?> bVar) {
            super(bVar);
            this.firstTrackIdentifier_ = "";
            this.trackIdentifiers_ = "";
            this.collectionIdentifierSet_ = AbstractC17989h.f57332b;
            this.shuffleMode_ = 0;
            this.repeatMode_ = 0;
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(SystemPlaybackGenericTracklistQueueProtobuf systemPlaybackGenericTracklistQueueProtobuf) {
            return DEFAULT_INSTANCE.toBuilder().mergeFrom(systemPlaybackGenericTracklistQueueProtobuf);
        }

        public static SystemPlaybackGenericTracklistQueueProtobuf parseFrom(ByteBuffer byteBuffer, C18021x c18021x) throws C17951L {
            return PARSER.parseFrom(byteBuffer, c18021x);
        }

        public static SystemPlaybackGenericTracklistQueueProtobuf parseDelimitedFrom(InputStream inputStream, C18021x c18021x) throws IOException {
            return (SystemPlaybackGenericTracklistQueueProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream, c18021x);
        }

        public static SystemPlaybackGenericTracklistQueueProtobuf parseFrom(AbstractC17989h abstractC17989h) throws C17951L {
            return PARSER.parseFrom(abstractC17989h);
        }

        @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public SystemPlaybackGenericTracklistQueueProtobuf getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
        public Builder toBuilder() {
            int i10 = 0;
            return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
        }

        public static SystemPlaybackGenericTracklistQueueProtobuf parseFrom(AbstractC17989h abstractC17989h, C18021x c18021x) throws C17951L {
            return PARSER.parseFrom(abstractC17989h, c18021x);
        }

        @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
        public Builder newBuilderForType() {
            return newBuilder();
        }

        public static SystemPlaybackGenericTracklistQueueProtobuf parseFrom(byte[] bArr) throws C17951L {
            return PARSER.parseFrom(bArr);
        }

        @Override // com.google.protobuf.AbstractC17945I
        public Builder newBuilderForType(AbstractC17945I.c cVar) {
            return new Builder(cVar, 0);
        }

        public static SystemPlaybackGenericTracklistQueueProtobuf parseFrom(byte[] bArr, C18021x c18021x) throws C17951L {
            return PARSER.parseFrom(bArr, c18021x);
        }

        public static SystemPlaybackGenericTracklistQueueProtobuf parseFrom(InputStream inputStream) throws IOException {
            return (SystemPlaybackGenericTracklistQueueProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream);
        }

        private SystemPlaybackGenericTracklistQueueProtobuf() {
            this.firstTrackIdentifier_ = "";
            this.trackIdentifiers_ = "";
            AbstractC17989h.h hVar = AbstractC17989h.f57332b;
            this.collectionIdentifierSet_ = hVar;
            this.shuffleMode_ = 0;
            this.repeatMode_ = 0;
            this.memoizedIsInitialized = (byte) -1;
            this.firstTrackIdentifier_ = "";
            this.trackIdentifiers_ = "";
            this.collectionIdentifierSet_ = hVar;
            this.shuffleMode_ = 0;
            this.repeatMode_ = 0;
        }

        public static SystemPlaybackGenericTracklistQueueProtobuf parseFrom(InputStream inputStream, C18021x c18021x) throws IOException {
            return (SystemPlaybackGenericTracklistQueueProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream, c18021x);
        }

        public static SystemPlaybackGenericTracklistQueueProtobuf parseFrom(AbstractC17991i abstractC17991i) throws IOException {
            return (SystemPlaybackGenericTracklistQueueProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i);
        }

        public static SystemPlaybackGenericTracklistQueueProtobuf parseFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws IOException {
            return (SystemPlaybackGenericTracklistQueueProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i, c18021x);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface SystemPlaybackGenericTracklistQueueProtobufOrBuilder extends InterfaceC17994j0 {
        /* synthetic */ List findInitializationErrors();

        @Override // com.google.protobuf.InterfaceC17994j0
        /* synthetic */ Map getAllFields();

        AbstractC17989h getCollectionIdentifierSet();

        @Override // com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ InterfaceC17982d0 getDefaultInstanceForType();

        @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ InterfaceC17988g0 getDefaultInstanceForType();

        @Override // com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ C18007q.b getDescriptorForType();

        @Override // com.google.protobuf.InterfaceC17994j0
        /* synthetic */ Object getField(C18007q.g gVar);

        String getFirstTrackIdentifier();

        AbstractC17989h getFirstTrackIdentifierBytes();

        /* synthetic */ String getInitializationErrorString();

        /* synthetic */ C18007q.g getOneofFieldDescriptor(C18007q.k kVar);

        RepeatModeProtobuf getRepeatMode();

        /* synthetic */ Object getRepeatedField(C18007q.g gVar, int i10);

        /* synthetic */ int getRepeatedFieldCount(C18007q.g gVar);

        ShuffleModeProtobuf getShuffleMode();

        String getTrackIdentifiers();

        AbstractC17989h getTrackIdentifiersBytes();

        @Override // com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ C17954M0 getUnknownFields();

        boolean hasCollectionIdentifierSet();

        @Override // com.google.protobuf.InterfaceC17994j0
        /* synthetic */ boolean hasField(C18007q.g gVar);

        boolean hasFirstTrackIdentifier();

        /* synthetic */ boolean hasOneof(C18007q.k kVar);

        boolean hasRepeatMode();

        boolean hasShuffleMode();

        boolean hasTrackIdentifiers();

        @Override // com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ boolean isInitialized();
    }

    /* JADX INFO: compiled from: MusicApp */
    public enum SystemPlaybackQueueReplaceIntent implements C17949K.c {
        SystemPlaybackQueueReplaceIntentNonDestructive(1),
        SystemPlaybackQueueReplaceIntentClearUpNext(2),
        SystemPlaybackQueueReplaceIntentKeepUpNext(3),
        SystemPlaybackQueueReplaceIntentLeaveSharedSession(4);

        public static final int SystemPlaybackQueueReplaceIntentClearUpNext_VALUE = 2;
        public static final int SystemPlaybackQueueReplaceIntentKeepUpNext_VALUE = 3;
        public static final int SystemPlaybackQueueReplaceIntentLeaveSharedSession_VALUE = 4;
        public static final int SystemPlaybackQueueReplaceIntentNonDestructive_VALUE = 1;
        private final int value;
        private static final C17949K.d<SystemPlaybackQueueReplaceIntent> internalValueMap = new C17949K.d<SystemPlaybackQueueReplaceIntent>() { // from class: com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackQueueReplaceIntent.1
            /* JADX INFO: renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public SystemPlaybackQueueReplaceIntent m32448findValueByNumber(int i10) {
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

        public static final C18007q.e getDescriptor() {
            return SystemPlaybackQueueProtobuf.getDescriptor().m23947r().get(1);
        }

        public static C17949K.d<SystemPlaybackQueueReplaceIntent> internalGetValueMap() {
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
        public static SystemPlaybackQueueReplaceIntent valueOf(int i10) {
            return forNumber(i10);
        }

        public static SystemPlaybackQueueReplaceIntent valueOf(C18007q.f fVar) {
            if (fVar.f57912d == getDescriptor()) {
                return VALUES[fVar.f57909a];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public enum SystemPlaybackQueueType implements C17949K.c {
        SystemPlaybackQueueTypeUnknown(1),
        SystemPlaybackQueueTypeGeneric(2),
        SystemPlaybackQueueTypeCustom(3),
        SystemPlaybackQueueTypeEmpty(4);

        public static final int SystemPlaybackQueueTypeCustom_VALUE = 3;
        public static final int SystemPlaybackQueueTypeEmpty_VALUE = 4;
        public static final int SystemPlaybackQueueTypeGeneric_VALUE = 2;
        public static final int SystemPlaybackQueueTypeUnknown_VALUE = 1;
        private final int value;
        private static final C17949K.d<SystemPlaybackQueueType> internalValueMap = new C17949K.d<SystemPlaybackQueueType>() { // from class: com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackQueueType.1
            /* JADX INFO: renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public SystemPlaybackQueueType m32449findValueByNumber(int i10) {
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

        public static final C18007q.e getDescriptor() {
            return SystemPlaybackQueueProtobuf.getDescriptor().m23947r().get(0);
        }

        public static C17949K.d<SystemPlaybackQueueType> internalGetValueMap() {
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
        public static SystemPlaybackQueueType valueOf(int i10) {
            return forNumber(i10);
        }

        public static SystemPlaybackQueueType valueOf(C18007q.f fVar) {
            if (fVar.f57912d == getDescriptor()) {
                return VALUES[fVar.f57909a];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }
    }

    public /* synthetic */ SystemPlaybackQueueProtobuf(Builder builder) {
        this((AbstractC17945I.b<?>) builder);
    }

    public static SystemPlaybackQueueProtobuf getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final C18007q.b getDescriptor() {
        return MRPlaybackQueueProto.internal_static_SystemPlaybackQueueProtobuf_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static SystemPlaybackQueueProtobuf parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (SystemPlaybackQueueProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static SystemPlaybackQueueProtobuf parseFrom(ByteBuffer byteBuffer) throws C17951L {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InterfaceC18012s0<SystemPlaybackQueueProtobuf> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC17975a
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
        AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
        abstractC17989h.getClass();
        String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
        if (abstractC17989h.mo23444r()) {
            this.featureName_ = strM23438B;
        }
        return strM23438B;
    }

    @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufOrBuilder
    public AbstractC17989h getFeatureNameBytes() {
        Object obj = this.featureName_;
        if (!(obj instanceof String)) {
            return (AbstractC17989h) obj;
        }
        AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
        this.featureName_ = hVarM23436g;
        return hVarM23436g;
    }

    @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufOrBuilder
    public boolean getIsRequestingImmediatePlayback() {
        return this.isRequestingImmediatePlayback_;
    }

    @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufOrBuilder
    public AbstractC17989h getMetrics() {
        return this.metrics_;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17988g0
    public InterfaceC18012s0<SystemPlaybackQueueProtobuf> getParserForType() {
        return PARSER;
    }

    @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufOrBuilder
    public SystemPlaybackQueueReplaceIntent getReplaceIntent() {
        SystemPlaybackQueueReplaceIntent systemPlaybackQueueReplaceIntentForNumber = SystemPlaybackQueueReplaceIntent.forNumber(this.replaceIntent_);
        return systemPlaybackQueueReplaceIntentForNumber == null ? SystemPlaybackQueueReplaceIntent.SystemPlaybackQueueReplaceIntentNonDestructive : systemPlaybackQueueReplaceIntentForNumber;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
    public int getSerializedSize() {
        int i10 = this.memoizedSize;
        if (i10 != -1) {
            return i10;
        }
        int iM23563f = (this.bitField0_ & 1) != 0 ? AbstractC17995k.m23563f(1, this.type_) : 0;
        if ((this.bitField0_ & 2) != 0) {
            iM23563f += AbstractC17995k.m23563f(2, this.replaceIntent_);
        }
        if ((this.bitField0_ & 4) != 0) {
            iM23563f += AbstractC17995k.m23559b(3);
        }
        if ((this.bitField0_ & 8) != 0) {
            iM23563f += AbstractC17945I.computeStringSize(4, this.featureName_);
        }
        if ((this.bitField0_ & 16) != 0) {
            iM23563f += AbstractC17995k.m23572o(6, getCustomData());
        }
        if ((this.bitField0_ & 32) != 0) {
            iM23563f += AbstractC17995k.m23572o(7, getTracklist());
        }
        if ((this.bitField0_ & 64) != 0) {
            iM23563f += AbstractC17995k.m23560c(8, this.userInfo_);
        }
        if ((this.bitField0_ & 128) != 0) {
            iM23563f += AbstractC17995k.m23560c(9, this.metrics_);
        }
        int serializedSize = getUnknownFields().getSerializedSize() + iM23563f;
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

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final C17954M0 getUnknownFields() {
        return this.unknownFields;
    }

    @Override // com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufOrBuilder
    public AbstractC17989h getUserInfo() {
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

    @Override // com.google.protobuf.AbstractC17975a
    public int hashCode() {
        int i10 = this.memoizedHashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = getDescriptor().hashCode() + 779;
        if (hasType()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 1, 53) + this.type_;
        }
        if (hasReplaceIntent()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 2, 53) + this.replaceIntent_;
        }
        if (hasIsRequestingImmediatePlayback()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 3, 53) + C17949K.m23277b(getIsRequestingImmediatePlayback());
        }
        if (hasFeatureName()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 4, 53) + getFeatureName().hashCode();
        }
        if (hasCustomData()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 6, 53) + getCustomData().hashCode();
        }
        if (hasTracklist()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 7, 53) + getTracklist().hashCode();
        }
        if (hasUserInfo()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 8, 53) + getUserInfo().hashCode();
        }
        if (hasMetrics()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 9, 53) + getMetrics().hashCode();
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.AbstractC17945I
    public AbstractC17945I.f internalGetFieldAccessorTable() {
        AbstractC17945I.f fVar = MRPlaybackQueueProto.internal_static_SystemPlaybackQueueProtobuf_fieldAccessorTable;
        fVar.m23256c(SystemPlaybackQueueProtobuf.class, Builder.class);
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

    @Override // com.google.protobuf.AbstractC17945I
    public Object newInstance(AbstractC17945I.g gVar) {
        return new SystemPlaybackQueueProtobuf();
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
    public void writeTo(AbstractC17995k abstractC17995k) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            abstractC17995k.mo23586H(1, this.type_);
        }
        if ((this.bitField0_ & 2) != 0) {
            abstractC17995k.mo23586H(2, this.replaceIntent_);
        }
        if ((this.bitField0_ & 4) != 0) {
            abstractC17995k.mo23602x(3, this.isRequestingImmediatePlayback_);
        }
        if ((this.bitField0_ & 8) != 0) {
            AbstractC17945I.writeString(abstractC17995k, 4, this.featureName_);
        }
        if ((this.bitField0_ & 16) != 0) {
            abstractC17995k.mo23588J(6, getCustomData());
        }
        if ((this.bitField0_ & 32) != 0) {
            abstractC17995k.mo23588J(7, getTracklist());
        }
        if ((this.bitField0_ & 64) != 0) {
            abstractC17995k.mo23604z(8, this.userInfo_);
        }
        if ((this.bitField0_ & 128) != 0) {
            abstractC17995k.mo23604z(9, this.metrics_);
        }
        getUnknownFields().writeTo(abstractC17995k);
    }

    private SystemPlaybackQueueProtobuf(AbstractC17945I.b<?> bVar) {
        super(bVar);
        this.type_ = 1;
        this.replaceIntent_ = 1;
        this.isRequestingImmediatePlayback_ = false;
        this.featureName_ = "";
        AbstractC17989h.h hVar = AbstractC17989h.f57332b;
        this.userInfo_ = hVar;
        this.metrics_ = hVar;
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(SystemPlaybackQueueProtobuf systemPlaybackQueueProtobuf) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(systemPlaybackQueueProtobuf);
    }

    public static SystemPlaybackQueueProtobuf parseFrom(ByteBuffer byteBuffer, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(byteBuffer, c18021x);
    }

    public static SystemPlaybackQueueProtobuf parseDelimitedFrom(InputStream inputStream, C18021x c18021x) throws IOException {
        return (SystemPlaybackQueueProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream, c18021x);
    }

    public static SystemPlaybackQueueProtobuf parseFrom(AbstractC17989h abstractC17989h) throws C17951L {
        return PARSER.parseFrom(abstractC17989h);
    }

    @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public SystemPlaybackQueueProtobuf getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
    public Builder toBuilder() {
        int i10 = 0;
        return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
    }

    public static SystemPlaybackQueueProtobuf parseFrom(AbstractC17989h abstractC17989h, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(abstractC17989h, c18021x);
    }

    @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static SystemPlaybackQueueProtobuf parseFrom(byte[] bArr) throws C17951L {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.AbstractC17945I
    public Builder newBuilderForType(AbstractC17945I.c cVar) {
        return new Builder(cVar, 0);
    }

    public static SystemPlaybackQueueProtobuf parseFrom(byte[] bArr, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(bArr, c18021x);
    }

    public static SystemPlaybackQueueProtobuf parseFrom(InputStream inputStream) throws IOException {
        return (SystemPlaybackQueueProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream);
    }

    public static SystemPlaybackQueueProtobuf parseFrom(InputStream inputStream, C18021x c18021x) throws IOException {
        return (SystemPlaybackQueueProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream, c18021x);
    }

    private SystemPlaybackQueueProtobuf() {
        this.type_ = 1;
        this.replaceIntent_ = 1;
        this.isRequestingImmediatePlayback_ = false;
        this.featureName_ = "";
        AbstractC17989h.h hVar = AbstractC17989h.f57332b;
        this.userInfo_ = hVar;
        this.metrics_ = hVar;
        this.memoizedIsInitialized = (byte) -1;
        this.type_ = 1;
        this.replaceIntent_ = 1;
        this.featureName_ = "";
        this.userInfo_ = hVar;
        this.metrics_ = hVar;
    }

    public static SystemPlaybackQueueProtobuf parseFrom(AbstractC17991i abstractC17991i) throws IOException {
        return (SystemPlaybackQueueProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i);
    }

    public static SystemPlaybackQueueProtobuf parseFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws IOException {
        return (SystemPlaybackQueueProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i, c18021x);
    }
}
