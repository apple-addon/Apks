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
import com.google.protobuf.K;
import com.google.protobuf.K0;
import com.google.protobuf.L;
import com.google.protobuf.M0;
import com.google.protobuf.P;
import com.google.protobuf.Q;
import com.google.protobuf.w0;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class NowPlayingClientProtobuf extends I implements NowPlayingClientProtobufOrBuilder {
    public static final int BUNDLEIDENTIFIER_FIELD_NUMBER = 2;
    public static final int DISPLAYNAME_FIELD_NUMBER = 7;
    public static final int EXTENDEDBUNDLEIDENTIFIERHIERARCHY_FIELD_NUMBER = 8;
    public static final int ICONURL_FIELD_NUMBER = 10;
    public static final int ISEMPTYDEPRECATED_FIELD_NUMBER = 9;
    public static final int NOWPLAYINGVISIBILITY_FIELD_NUMBER = 5;
    public static final int PARENTAPPLICATIONBUNDLEIDENTIFIER_FIELD_NUMBER = 3;
    public static final int PROCESSIDENTIFIER_FIELD_NUMBER = 1;
    public static final int PROCESSUSERIDENTIFIER_FIELD_NUMBER = 4;
    public static final int TINTCOLOR_FIELD_NUMBER = 6;
    private static final long serialVersionUID = 0;
    private int bitField0_;
    private volatile Object bundleIdentifier_;
    private volatile Object displayName_;
    private Q extendedBundleIdentifierHierarchy_;
    private volatile Object iconURL_;
    private boolean isEmptyDeprecated_;
    private byte memoizedIsInitialized;
    private int nowPlayingVisibility_;
    private volatile Object parentApplicationBundleIdentifier_;
    private int processIdentifier_;
    private int processUserIdentifier_;
    private ColorProtobuf tintColor_;
    private static final NowPlayingClientProtobuf DEFAULT_INSTANCE = new NowPlayingClientProtobuf();

    @Deprecated
    public static final InterfaceC4912s0<NowPlayingClientProtobuf> PARSER = new AbstractC4880c<NowPlayingClientProtobuf>() { // from class: com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf.1
        @Override // com.google.protobuf.InterfaceC4912s0
        public NowPlayingClientProtobuf parsePartialFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws L {
            Builder builderNewBuilder = NowPlayingClientProtobuf.newBuilder();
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
    public static final class Builder extends I.b<Builder> implements NowPlayingClientProtobufOrBuilder {
        private int bitField0_;
        private Object bundleIdentifier_;
        private Object displayName_;
        private Q extendedBundleIdentifierHierarchy_;
        private Object iconURL_;
        private boolean isEmptyDeprecated_;
        private int nowPlayingVisibility_;
        private Object parentApplicationBundleIdentifier_;
        private int processIdentifier_;
        private int processUserIdentifier_;
        private C0<ColorProtobuf, ColorProtobuf.Builder, ColorProtobufOrBuilder> tintColorBuilder_;
        private ColorProtobuf tintColor_;

        public /* synthetic */ Builder(int i10) {
            this();
        }

        private void buildPartial0(NowPlayingClientProtobuf nowPlayingClientProtobuf) {
            int i10;
            int i11 = this.bitField0_;
            if ((i11 & 1) != 0) {
                nowPlayingClientProtobuf.processIdentifier_ = this.processIdentifier_;
                i10 = 1;
            } else {
                i10 = 0;
            }
            if ((i11 & 2) != 0) {
                nowPlayingClientProtobuf.bundleIdentifier_ = this.bundleIdentifier_;
                i10 |= 2;
            }
            if ((i11 & 4) != 0) {
                nowPlayingClientProtobuf.parentApplicationBundleIdentifier_ = this.parentApplicationBundleIdentifier_;
                i10 |= 4;
            }
            if ((i11 & 8) != 0) {
                nowPlayingClientProtobuf.processUserIdentifier_ = this.processUserIdentifier_;
                i10 |= 8;
            }
            if ((i11 & 16) != 0) {
                nowPlayingClientProtobuf.nowPlayingVisibility_ = this.nowPlayingVisibility_;
                i10 |= 16;
            }
            if ((i11 & 32) != 0) {
                C0<ColorProtobuf, ColorProtobuf.Builder, ColorProtobufOrBuilder> c10 = this.tintColorBuilder_;
                nowPlayingClientProtobuf.tintColor_ = c10 == null ? this.tintColor_ : (ColorProtobuf) c10.b();
                i10 |= 32;
            }
            if ((i11 & 64) != 0) {
                nowPlayingClientProtobuf.displayName_ = this.displayName_;
                i10 |= 64;
            }
            if ((i11 & 256) != 0) {
                nowPlayingClientProtobuf.isEmptyDeprecated_ = this.isEmptyDeprecated_;
                i10 |= 128;
            }
            if ((i11 & 512) != 0) {
                nowPlayingClientProtobuf.iconURL_ = this.iconURL_;
                i10 |= 256;
            }
            nowPlayingClientProtobuf.bitField0_ |= i10;
        }

        private void buildPartialRepeatedFields(NowPlayingClientProtobuf nowPlayingClientProtobuf) {
            if ((this.bitField0_ & 128) != 0) {
                this.extendedBundleIdentifierHierarchy_ = this.extendedBundleIdentifierHierarchy_.o();
                this.bitField0_ &= -129;
            }
            nowPlayingClientProtobuf.extendedBundleIdentifierHierarchy_ = this.extendedBundleIdentifierHierarchy_;
        }

        private void ensureExtendedBundleIdentifierHierarchyIsMutable() {
            if ((this.bitField0_ & 128) == 0) {
                this.extendedBundleIdentifierHierarchy_ = new P(this.extendedBundleIdentifierHierarchy_);
                this.bitField0_ |= 128;
            }
        }

        public static final C4908q.b getDescriptor() {
            return MRNowPlayingPlayerPathProto.internal_static_NowPlayingClientProtobuf_descriptor;
        }

        private C0<ColorProtobuf, ColorProtobuf.Builder, ColorProtobufOrBuilder> getTintColorFieldBuilder() {
            if (this.tintColorBuilder_ == null) {
                this.tintColorBuilder_ = new C0<>(getTintColor(), getParentForChildren(), isClean());
                this.tintColor_ = null;
            }
            return this.tintColorBuilder_;
        }

        private void maybeForceBuilderInitialization() {
            if (I.alwaysUseFieldBuilders) {
                getTintColorFieldBuilder();
            }
        }

        public Builder addAllExtendedBundleIdentifierHierarchy(Iterable<String> iterable) {
            ensureExtendedBundleIdentifierHierarchyIsMutable();
            AbstractC4878b.a.addAll((Iterable) iterable, (List) this.extendedBundleIdentifierHierarchy_);
            onChanged();
            return this;
        }

        public Builder addExtendedBundleIdentifierHierarchy(String str) {
            str.getClass();
            ensureExtendedBundleIdentifierHierarchyIsMutable();
            this.extendedBundleIdentifierHierarchy_.add(str);
            onChanged();
            return this;
        }

        public Builder addExtendedBundleIdentifierHierarchyBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            ensureExtendedBundleIdentifierHierarchyIsMutable();
            this.extendedBundleIdentifierHierarchy_.G(abstractC4890h);
            onChanged();
            return this;
        }

        public Builder clearBundleIdentifier() {
            this.bundleIdentifier_ = NowPlayingClientProtobuf.getDefaultInstance().getBundleIdentifier();
            this.bitField0_ &= -3;
            onChanged();
            return this;
        }

        public Builder clearDisplayName() {
            this.displayName_ = NowPlayingClientProtobuf.getDefaultInstance().getDisplayName();
            this.bitField0_ &= -65;
            onChanged();
            return this;
        }

        public Builder clearExtendedBundleIdentifierHierarchy() {
            this.extendedBundleIdentifierHierarchy_ = P.f55801c;
            this.bitField0_ &= -129;
            onChanged();
            return this;
        }

        public Builder clearIconURL() {
            this.iconURL_ = NowPlayingClientProtobuf.getDefaultInstance().getIconURL();
            this.bitField0_ &= -513;
            onChanged();
            return this;
        }

        public Builder clearIsEmptyDeprecated() {
            this.bitField0_ &= -257;
            this.isEmptyDeprecated_ = false;
            onChanged();
            return this;
        }

        public Builder clearNowPlayingVisibility() {
            this.bitField0_ &= -17;
            this.nowPlayingVisibility_ = 0;
            onChanged();
            return this;
        }

        public Builder clearParentApplicationBundleIdentifier() {
            this.parentApplicationBundleIdentifier_ = NowPlayingClientProtobuf.getDefaultInstance().getParentApplicationBundleIdentifier();
            this.bitField0_ &= -5;
            onChanged();
            return this;
        }

        public Builder clearProcessIdentifier() {
            this.bitField0_ &= -2;
            this.processIdentifier_ = 0;
            onChanged();
            return this;
        }

        public Builder clearProcessUserIdentifier() {
            this.bitField0_ &= -9;
            this.processUserIdentifier_ = 0;
            onChanged();
            return this;
        }

        public Builder clearTintColor() {
            this.bitField0_ &= -33;
            this.tintColor_ = null;
            C0<ColorProtobuf, ColorProtobuf.Builder, ColorProtobufOrBuilder> c10 = this.tintColorBuilder_;
            if (c10 != null) {
                c10.f55632a = null;
                this.tintColorBuilder_ = null;
            }
            onChanged();
            return this;
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
        public String getBundleIdentifier() {
            Object obj = this.bundleIdentifier_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.bundleIdentifier_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
        public AbstractC4890h getBundleIdentifierBytes() {
            Object obj = this.bundleIdentifier_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.bundleIdentifier_ = c0647hG;
            return c0647hG;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public C4908q.b getDescriptorForType() {
            return MRNowPlayingPlayerPathProto.internal_static_NowPlayingClientProtobuf_descriptor;
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
        public String getDisplayName() {
            Object obj = this.displayName_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.displayName_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
        public AbstractC4890h getDisplayNameBytes() {
            Object obj = this.displayName_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.displayName_ = c0647hG;
            return c0647hG;
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
        public String getExtendedBundleIdentifierHierarchy(int i10) {
            return this.extendedBundleIdentifierHierarchy_.get(i10);
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
        public AbstractC4890h getExtendedBundleIdentifierHierarchyBytes(int i10) {
            return this.extendedBundleIdentifierHierarchy_.t(i10);
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
        public int getExtendedBundleIdentifierHierarchyCount() {
            return this.extendedBundleIdentifierHierarchy_.size();
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
        public String getIconURL() {
            Object obj = this.iconURL_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.iconURL_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
        public AbstractC4890h getIconURLBytes() {
            Object obj = this.iconURL_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.iconURL_ = c0647hG;
            return c0647hG;
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
        public boolean getIsEmptyDeprecated() {
            return this.isEmptyDeprecated_;
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
        public NowPlayingClientVisibility getNowPlayingVisibility() {
            NowPlayingClientVisibility nowPlayingClientVisibilityForNumber = NowPlayingClientVisibility.forNumber(this.nowPlayingVisibility_);
            return nowPlayingClientVisibilityForNumber == null ? NowPlayingClientVisibility.Undefined : nowPlayingClientVisibilityForNumber;
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
        public String getParentApplicationBundleIdentifier() {
            Object obj = this.parentApplicationBundleIdentifier_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.parentApplicationBundleIdentifier_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
        public AbstractC4890h getParentApplicationBundleIdentifierBytes() {
            Object obj = this.parentApplicationBundleIdentifier_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.parentApplicationBundleIdentifier_ = c0647hG;
            return c0647hG;
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
        public int getProcessIdentifier() {
            return this.processIdentifier_;
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
        public int getProcessUserIdentifier() {
            return this.processUserIdentifier_;
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
        public ColorProtobuf getTintColor() {
            C0<ColorProtobuf, ColorProtobuf.Builder, ColorProtobufOrBuilder> c10 = this.tintColorBuilder_;
            if (c10 != null) {
                return (ColorProtobuf) c10.e();
            }
            ColorProtobuf colorProtobuf = this.tintColor_;
            return colorProtobuf == null ? ColorProtobuf.getDefaultInstance() : colorProtobuf;
        }

        public ColorProtobuf.Builder getTintColorBuilder() {
            this.bitField0_ |= 32;
            onChanged();
            return (ColorProtobuf.Builder) getTintColorFieldBuilder().d();
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
        public ColorProtobufOrBuilder getTintColorOrBuilder() {
            C0<ColorProtobuf, ColorProtobuf.Builder, ColorProtobufOrBuilder> c10 = this.tintColorBuilder_;
            if (c10 != null) {
                return (ColorProtobufOrBuilder) c10.f();
            }
            ColorProtobuf colorProtobuf = this.tintColor_;
            return colorProtobuf == null ? ColorProtobuf.getDefaultInstance() : colorProtobuf;
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
        public boolean hasBundleIdentifier() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
        public boolean hasDisplayName() {
            return (this.bitField0_ & 64) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
        public boolean hasIconURL() {
            return (this.bitField0_ & 512) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
        public boolean hasIsEmptyDeprecated() {
            return (this.bitField0_ & 256) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
        public boolean hasNowPlayingVisibility() {
            return (this.bitField0_ & 16) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
        public boolean hasParentApplicationBundleIdentifier() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
        public boolean hasProcessIdentifier() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
        public boolean hasProcessUserIdentifier() {
            return (this.bitField0_ & 8) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
        public boolean hasTintColor() {
            return (this.bitField0_ & 32) != 0;
        }

        @Override // com.google.protobuf.I.b
        public I.f internalGetFieldAccessorTable() {
            I.f fVar = MRNowPlayingPlayerPathProto.internal_static_NowPlayingClientProtobuf_fieldAccessorTable;
            fVar.c(NowPlayingClientProtobuf.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder mergeTintColor(ColorProtobuf colorProtobuf) {
            ColorProtobuf colorProtobuf2;
            C0<ColorProtobuf, ColorProtobuf.Builder, ColorProtobufOrBuilder> c10 = this.tintColorBuilder_;
            if (c10 != null) {
                c10.g(colorProtobuf);
            } else if ((this.bitField0_ & 32) == 0 || (colorProtobuf2 = this.tintColor_) == null || colorProtobuf2 == ColorProtobuf.getDefaultInstance()) {
                this.tintColor_ = colorProtobuf;
            } else {
                getTintColorBuilder().mergeFrom(colorProtobuf);
            }
            this.bitField0_ |= 32;
            onChanged();
            return this;
        }

        public Builder setBundleIdentifier(String str) {
            str.getClass();
            this.bundleIdentifier_ = str;
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder setBundleIdentifierBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            this.bundleIdentifier_ = abstractC4890h;
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder setDisplayName(String str) {
            str.getClass();
            this.displayName_ = str;
            this.bitField0_ |= 64;
            onChanged();
            return this;
        }

        public Builder setDisplayNameBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            this.displayName_ = abstractC4890h;
            this.bitField0_ |= 64;
            onChanged();
            return this;
        }

        public Builder setExtendedBundleIdentifierHierarchy(int i10, String str) {
            str.getClass();
            ensureExtendedBundleIdentifierHierarchyIsMutable();
            this.extendedBundleIdentifierHierarchy_.set(i10, str);
            onChanged();
            return this;
        }

        public Builder setIconURL(String str) {
            str.getClass();
            this.iconURL_ = str;
            this.bitField0_ |= 512;
            onChanged();
            return this;
        }

        public Builder setIconURLBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            this.iconURL_ = abstractC4890h;
            this.bitField0_ |= 512;
            onChanged();
            return this;
        }

        public Builder setIsEmptyDeprecated(boolean z10) {
            this.isEmptyDeprecated_ = z10;
            this.bitField0_ |= 256;
            onChanged();
            return this;
        }

        public Builder setNowPlayingVisibility(NowPlayingClientVisibility nowPlayingClientVisibility) {
            nowPlayingClientVisibility.getClass();
            this.bitField0_ |= 16;
            this.nowPlayingVisibility_ = nowPlayingClientVisibility.getNumber();
            onChanged();
            return this;
        }

        public Builder setParentApplicationBundleIdentifier(String str) {
            str.getClass();
            this.parentApplicationBundleIdentifier_ = str;
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        public Builder setParentApplicationBundleIdentifierBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            this.parentApplicationBundleIdentifier_ = abstractC4890h;
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        public Builder setProcessIdentifier(int i10) {
            this.processIdentifier_ = i10;
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        public Builder setProcessUserIdentifier(int i10) {
            this.processUserIdentifier_ = i10;
            this.bitField0_ |= 8;
            onChanged();
            return this;
        }

        public Builder setTintColor(ColorProtobuf colorProtobuf) {
            C0<ColorProtobuf, ColorProtobuf.Builder, ColorProtobufOrBuilder> c10 = this.tintColorBuilder_;
            if (c10 == null) {
                colorProtobuf.getClass();
                this.tintColor_ = colorProtobuf;
            } else {
                c10.i(colorProtobuf);
            }
            this.bitField0_ |= 32;
            onChanged();
            return this;
        }

        public /* synthetic */ Builder(I.c cVar, int i10) {
            this(cVar);
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
        public w0 getExtendedBundleIdentifierHierarchyList() {
            return this.extendedBundleIdentifierHierarchy_.o();
        }

        private Builder() {
            this.bundleIdentifier_ = "";
            this.parentApplicationBundleIdentifier_ = "";
            this.nowPlayingVisibility_ = 0;
            this.displayName_ = "";
            this.extendedBundleIdentifierHierarchy_ = P.f55801c;
            this.iconURL_ = "";
            maybeForceBuilderInitialization();
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder addRepeatedField(C4908q.g gVar, Object obj) {
            return (Builder) super.addRepeatedField(gVar, obj);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public NowPlayingClientProtobuf build() {
            NowPlayingClientProtobuf nowPlayingClientProtobufBuildPartial = buildPartial();
            if (nowPlayingClientProtobufBuildPartial.isInitialized()) {
                return nowPlayingClientProtobufBuildPartial;
            }
            throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) nowPlayingClientProtobufBuildPartial);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public NowPlayingClientProtobuf buildPartial() {
            NowPlayingClientProtobuf nowPlayingClientProtobuf = new NowPlayingClientProtobuf(this);
            buildPartialRepeatedFields(nowPlayingClientProtobuf);
            if (this.bitField0_ != 0) {
                buildPartial0(nowPlayingClientProtobuf);
            }
            onBuilt();
            return nowPlayingClientProtobuf;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder clearField(C4908q.g gVar) {
            return (Builder) super.clearField(gVar);
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public NowPlayingClientProtobuf getDefaultInstanceForType() {
            return NowPlayingClientProtobuf.getDefaultInstance();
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
            this.processIdentifier_ = 0;
            this.bundleIdentifier_ = "";
            this.parentApplicationBundleIdentifier_ = "";
            this.processUserIdentifier_ = 0;
            this.nowPlayingVisibility_ = 0;
            this.tintColor_ = null;
            C0<ColorProtobuf, ColorProtobuf.Builder, ColorProtobufOrBuilder> c10 = this.tintColorBuilder_;
            if (c10 != null) {
                c10.f55632a = null;
                this.tintColorBuilder_ = null;
            }
            this.displayName_ = "";
            this.extendedBundleIdentifierHierarchy_ = P.f55801c;
            this.bitField0_ = 0;
            this.isEmptyDeprecated_ = false;
            this.iconURL_ = "";
            return this;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public Builder mo29clone() {
            return (Builder) super.mo29clone();
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public Builder mergeFrom(InterfaceC4883d0 interfaceC4883d0) {
            if (interfaceC4883d0 instanceof NowPlayingClientProtobuf) {
                return mergeFrom((NowPlayingClientProtobuf) interfaceC4883d0);
            }
            super.mergeFrom(interfaceC4883d0);
            return this;
        }

        public Builder setTintColor(ColorProtobuf.Builder builder) {
            C0<ColorProtobuf, ColorProtobuf.Builder, ColorProtobufOrBuilder> c10 = this.tintColorBuilder_;
            if (c10 == null) {
                this.tintColor_ = builder.build();
            } else {
                c10.i(builder.build());
            }
            this.bitField0_ |= 32;
            onChanged();
            return this;
        }

        public Builder mergeFrom(NowPlayingClientProtobuf nowPlayingClientProtobuf) {
            if (nowPlayingClientProtobuf == NowPlayingClientProtobuf.getDefaultInstance()) {
                return this;
            }
            if (nowPlayingClientProtobuf.hasProcessIdentifier()) {
                setProcessIdentifier(nowPlayingClientProtobuf.getProcessIdentifier());
            }
            if (nowPlayingClientProtobuf.hasBundleIdentifier()) {
                this.bundleIdentifier_ = nowPlayingClientProtobuf.bundleIdentifier_;
                this.bitField0_ |= 2;
                onChanged();
            }
            if (nowPlayingClientProtobuf.hasParentApplicationBundleIdentifier()) {
                this.parentApplicationBundleIdentifier_ = nowPlayingClientProtobuf.parentApplicationBundleIdentifier_;
                this.bitField0_ |= 4;
                onChanged();
            }
            if (nowPlayingClientProtobuf.hasProcessUserIdentifier()) {
                setProcessUserIdentifier(nowPlayingClientProtobuf.getProcessUserIdentifier());
            }
            if (nowPlayingClientProtobuf.hasNowPlayingVisibility()) {
                setNowPlayingVisibility(nowPlayingClientProtobuf.getNowPlayingVisibility());
            }
            if (nowPlayingClientProtobuf.hasTintColor()) {
                mergeTintColor(nowPlayingClientProtobuf.getTintColor());
            }
            if (nowPlayingClientProtobuf.hasDisplayName()) {
                this.displayName_ = nowPlayingClientProtobuf.displayName_;
                this.bitField0_ |= 64;
                onChanged();
            }
            if (!nowPlayingClientProtobuf.extendedBundleIdentifierHierarchy_.isEmpty()) {
                if (this.extendedBundleIdentifierHierarchy_.isEmpty()) {
                    this.extendedBundleIdentifierHierarchy_ = nowPlayingClientProtobuf.extendedBundleIdentifierHierarchy_;
                    this.bitField0_ &= -129;
                } else {
                    ensureExtendedBundleIdentifierHierarchyIsMutable();
                    this.extendedBundleIdentifierHierarchy_.addAll(nowPlayingClientProtobuf.extendedBundleIdentifierHierarchy_);
                }
                onChanged();
            }
            if (nowPlayingClientProtobuf.hasIsEmptyDeprecated()) {
                setIsEmptyDeprecated(nowPlayingClientProtobuf.getIsEmptyDeprecated());
            }
            if (nowPlayingClientProtobuf.hasIconURL()) {
                this.iconURL_ = nowPlayingClientProtobuf.iconURL_;
                this.bitField0_ |= 512;
                onChanged();
            }
            mo30mergeUnknownFields(nowPlayingClientProtobuf.getUnknownFields());
            onChanged();
            return this;
        }

        private Builder(I.c cVar) {
            super(cVar);
            this.bundleIdentifier_ = "";
            this.parentApplicationBundleIdentifier_ = "";
            this.nowPlayingVisibility_ = 0;
            this.displayName_ = "";
            this.extendedBundleIdentifierHierarchy_ = P.f55801c;
            this.iconURL_ = "";
            maybeForceBuilderInitialization();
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
                            case 8:
                                this.processIdentifier_ = abstractC4892i.t();
                                this.bitField0_ |= 1;
                                continue;
                            case 18:
                                this.bundleIdentifier_ = abstractC4892i.m();
                                this.bitField0_ |= 2;
                                continue;
                            case 26:
                                this.parentApplicationBundleIdentifier_ = abstractC4892i.m();
                                this.bitField0_ |= 4;
                                continue;
                            case 32:
                                this.processUserIdentifier_ = abstractC4892i.t();
                                this.bitField0_ |= 8;
                                continue;
                            case 40:
                                int iO = abstractC4892i.o();
                                if (NowPlayingClientVisibility.forNumber(iO) == null) {
                                    mergeUnknownVarintField(5, iO);
                                } else {
                                    this.nowPlayingVisibility_ = iO;
                                    this.bitField0_ |= 16;
                                    continue;
                                }
                                break;
                            case 50:
                                abstractC4892i.w(getTintColorFieldBuilder().d(), c4919x);
                                this.bitField0_ |= 32;
                                continue;
                            case 58:
                                this.displayName_ = abstractC4892i.m();
                                this.bitField0_ |= 64;
                                continue;
                            case 66:
                                AbstractC4890h.C0647h c0647hM = abstractC4892i.m();
                                ensureExtendedBundleIdentifierHierarchyIsMutable();
                                this.extendedBundleIdentifierHierarchy_.G(c0647hM);
                                continue;
                            case 72:
                                this.isEmptyDeprecated_ = abstractC4892i.l();
                                this.bitField0_ |= 256;
                                continue;
                            case 82:
                                this.iconURL_ = abstractC4892i.m();
                                this.bitField0_ |= 512;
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

    public /* synthetic */ NowPlayingClientProtobuf(Builder builder) {
        this((I.b<?>) builder);
    }

    public static NowPlayingClientProtobuf getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final C4908q.b getDescriptor() {
        return MRNowPlayingPlayerPathProto.internal_static_NowPlayingClientProtobuf_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static NowPlayingClientProtobuf parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (NowPlayingClientProtobuf) I.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static NowPlayingClientProtobuf parseFrom(ByteBuffer byteBuffer) throws L {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InterfaceC4912s0<NowPlayingClientProtobuf> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC4876a
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof NowPlayingClientProtobuf)) {
            return super.equals(obj);
        }
        NowPlayingClientProtobuf nowPlayingClientProtobuf = (NowPlayingClientProtobuf) obj;
        if (hasProcessIdentifier() != nowPlayingClientProtobuf.hasProcessIdentifier()) {
            return false;
        }
        if ((hasProcessIdentifier() && getProcessIdentifier() != nowPlayingClientProtobuf.getProcessIdentifier()) || hasBundleIdentifier() != nowPlayingClientProtobuf.hasBundleIdentifier()) {
            return false;
        }
        if ((hasBundleIdentifier() && !getBundleIdentifier().equals(nowPlayingClientProtobuf.getBundleIdentifier())) || hasParentApplicationBundleIdentifier() != nowPlayingClientProtobuf.hasParentApplicationBundleIdentifier()) {
            return false;
        }
        if ((hasParentApplicationBundleIdentifier() && !getParentApplicationBundleIdentifier().equals(nowPlayingClientProtobuf.getParentApplicationBundleIdentifier())) || hasProcessUserIdentifier() != nowPlayingClientProtobuf.hasProcessUserIdentifier()) {
            return false;
        }
        if ((hasProcessUserIdentifier() && getProcessUserIdentifier() != nowPlayingClientProtobuf.getProcessUserIdentifier()) || hasNowPlayingVisibility() != nowPlayingClientProtobuf.hasNowPlayingVisibility()) {
            return false;
        }
        if ((hasNowPlayingVisibility() && this.nowPlayingVisibility_ != nowPlayingClientProtobuf.nowPlayingVisibility_) || hasTintColor() != nowPlayingClientProtobuf.hasTintColor()) {
            return false;
        }
        if ((hasTintColor() && !getTintColor().equals(nowPlayingClientProtobuf.getTintColor())) || hasDisplayName() != nowPlayingClientProtobuf.hasDisplayName()) {
            return false;
        }
        if ((hasDisplayName() && !getDisplayName().equals(nowPlayingClientProtobuf.getDisplayName())) || !getExtendedBundleIdentifierHierarchyList().equals(nowPlayingClientProtobuf.getExtendedBundleIdentifierHierarchyList()) || hasIsEmptyDeprecated() != nowPlayingClientProtobuf.hasIsEmptyDeprecated()) {
            return false;
        }
        if ((!hasIsEmptyDeprecated() || getIsEmptyDeprecated() == nowPlayingClientProtobuf.getIsEmptyDeprecated()) && hasIconURL() == nowPlayingClientProtobuf.hasIconURL()) {
            return (!hasIconURL() || getIconURL().equals(nowPlayingClientProtobuf.getIconURL())) && getUnknownFields().equals(nowPlayingClientProtobuf.getUnknownFields());
        }
        return false;
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
    public String getBundleIdentifier() {
        Object obj = this.bundleIdentifier_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
        abstractC4890h.getClass();
        String strB = abstractC4890h.B(K.f55772a);
        if (abstractC4890h.r()) {
            this.bundleIdentifier_ = strB;
        }
        return strB;
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
    public AbstractC4890h getBundleIdentifierBytes() {
        Object obj = this.bundleIdentifier_;
        if (!(obj instanceof String)) {
            return (AbstractC4890h) obj;
        }
        AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
        this.bundleIdentifier_ = c0647hG;
        return c0647hG;
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
    public String getDisplayName() {
        Object obj = this.displayName_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
        abstractC4890h.getClass();
        String strB = abstractC4890h.B(K.f55772a);
        if (abstractC4890h.r()) {
            this.displayName_ = strB;
        }
        return strB;
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
    public AbstractC4890h getDisplayNameBytes() {
        Object obj = this.displayName_;
        if (!(obj instanceof String)) {
            return (AbstractC4890h) obj;
        }
        AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
        this.displayName_ = c0647hG;
        return c0647hG;
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
    public String getExtendedBundleIdentifierHierarchy(int i10) {
        return this.extendedBundleIdentifierHierarchy_.get(i10);
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
    public AbstractC4890h getExtendedBundleIdentifierHierarchyBytes(int i10) {
        return this.extendedBundleIdentifierHierarchy_.t(i10);
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
    public int getExtendedBundleIdentifierHierarchyCount() {
        return this.extendedBundleIdentifierHierarchy_.size();
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
    public String getIconURL() {
        Object obj = this.iconURL_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
        abstractC4890h.getClass();
        String strB = abstractC4890h.B(K.f55772a);
        if (abstractC4890h.r()) {
            this.iconURL_ = strB;
        }
        return strB;
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
    public AbstractC4890h getIconURLBytes() {
        Object obj = this.iconURL_;
        if (!(obj instanceof String)) {
            return (AbstractC4890h) obj;
        }
        AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
        this.iconURL_ = c0647hG;
        return c0647hG;
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
    public boolean getIsEmptyDeprecated() {
        return this.isEmptyDeprecated_;
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
    public NowPlayingClientVisibility getNowPlayingVisibility() {
        NowPlayingClientVisibility nowPlayingClientVisibilityForNumber = NowPlayingClientVisibility.forNumber(this.nowPlayingVisibility_);
        return nowPlayingClientVisibilityForNumber == null ? NowPlayingClientVisibility.Undefined : nowPlayingClientVisibilityForNumber;
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
    public String getParentApplicationBundleIdentifier() {
        Object obj = this.parentApplicationBundleIdentifier_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
        abstractC4890h.getClass();
        String strB = abstractC4890h.B(K.f55772a);
        if (abstractC4890h.r()) {
            this.parentApplicationBundleIdentifier_ = strB;
        }
        return strB;
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
    public AbstractC4890h getParentApplicationBundleIdentifierBytes() {
        Object obj = this.parentApplicationBundleIdentifier_;
        if (!(obj instanceof String)) {
            return (AbstractC4890h) obj;
        }
        AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
        this.parentApplicationBundleIdentifier_ = c0647hG;
        return c0647hG;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
    public InterfaceC4912s0<NowPlayingClientProtobuf> getParserForType() {
        return PARSER;
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
    public int getProcessIdentifier() {
        return this.processIdentifier_;
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
    public int getProcessUserIdentifier() {
        return this.processUserIdentifier_;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public int getSerializedSize() {
        int i10 = this.memoizedSize;
        if (i10 != -1) {
            return i10;
        }
        int iK = (this.bitField0_ & 1) != 0 ? AbstractC4896k.k(1, this.processIdentifier_) : 0;
        if ((this.bitField0_ & 2) != 0) {
            iK += I.computeStringSize(2, this.bundleIdentifier_);
        }
        if ((this.bitField0_ & 4) != 0) {
            iK += I.computeStringSize(3, this.parentApplicationBundleIdentifier_);
        }
        if ((this.bitField0_ & 8) != 0) {
            iK += AbstractC4896k.k(4, this.processUserIdentifier_);
        }
        if ((this.bitField0_ & 16) != 0) {
            iK += AbstractC4896k.f(5, this.nowPlayingVisibility_);
        }
        if ((this.bitField0_ & 32) != 0) {
            iK += AbstractC4896k.o(6, getTintColor());
        }
        if ((this.bitField0_ & 64) != 0) {
            iK += I.computeStringSize(7, this.displayName_);
        }
        int iComputeStringSizeNoTag = 0;
        for (int i11 = 0; i11 < this.extendedBundleIdentifierHierarchy_.size(); i11++) {
            iComputeStringSizeNoTag += I.computeStringSizeNoTag(this.extendedBundleIdentifierHierarchy_.C(i11));
        }
        int size = getExtendedBundleIdentifierHierarchyList().size() + iK + iComputeStringSizeNoTag;
        if ((this.bitField0_ & 128) != 0) {
            size += AbstractC4896k.b(9);
        }
        if ((this.bitField0_ & 256) != 0) {
            size += I.computeStringSize(10, this.iconURL_);
        }
        int serializedSize = getUnknownFields().getSerializedSize() + size;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
    public ColorProtobuf getTintColor() {
        ColorProtobuf colorProtobuf = this.tintColor_;
        return colorProtobuf == null ? ColorProtobuf.getDefaultInstance() : colorProtobuf;
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
    public ColorProtobufOrBuilder getTintColorOrBuilder() {
        ColorProtobuf colorProtobuf = this.tintColor_;
        return colorProtobuf == null ? ColorProtobuf.getDefaultInstance() : colorProtobuf;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final M0 getUnknownFields() {
        return this.unknownFields;
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
    public boolean hasBundleIdentifier() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
    public boolean hasDisplayName() {
        return (this.bitField0_ & 64) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
    public boolean hasIconURL() {
        return (this.bitField0_ & 256) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
    public boolean hasIsEmptyDeprecated() {
        return (this.bitField0_ & 128) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
    public boolean hasNowPlayingVisibility() {
        return (this.bitField0_ & 16) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
    public boolean hasParentApplicationBundleIdentifier() {
        return (this.bitField0_ & 4) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
    public boolean hasProcessIdentifier() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
    public boolean hasProcessUserIdentifier() {
        return (this.bitField0_ & 8) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
    public boolean hasTintColor() {
        return (this.bitField0_ & 32) != 0;
    }

    @Override // com.google.protobuf.AbstractC4876a
    public int hashCode() {
        int i10 = this.memoizedHashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = getDescriptor().hashCode() + 779;
        if (hasProcessIdentifier()) {
            iHashCode = b.a(iHashCode, 37, 1, 53) + getProcessIdentifier();
        }
        if (hasBundleIdentifier()) {
            iHashCode = b.a(iHashCode, 37, 2, 53) + getBundleIdentifier().hashCode();
        }
        if (hasParentApplicationBundleIdentifier()) {
            iHashCode = b.a(iHashCode, 37, 3, 53) + getParentApplicationBundleIdentifier().hashCode();
        }
        if (hasProcessUserIdentifier()) {
            iHashCode = b.a(iHashCode, 37, 4, 53) + getProcessUserIdentifier();
        }
        if (hasNowPlayingVisibility()) {
            iHashCode = b.a(iHashCode, 37, 5, 53) + this.nowPlayingVisibility_;
        }
        if (hasTintColor()) {
            iHashCode = b.a(iHashCode, 37, 6, 53) + getTintColor().hashCode();
        }
        if (hasDisplayName()) {
            iHashCode = b.a(iHashCode, 37, 7, 53) + getDisplayName().hashCode();
        }
        if (getExtendedBundleIdentifierHierarchyCount() > 0) {
            iHashCode = b.a(iHashCode, 37, 8, 53) + getExtendedBundleIdentifierHierarchyList().hashCode();
        }
        if (hasIsEmptyDeprecated()) {
            iHashCode = b.a(iHashCode, 37, 9, 53) + K.b(getIsEmptyDeprecated());
        }
        if (hasIconURL()) {
            iHashCode = b.a(iHashCode, 37, 10, 53) + getIconURL().hashCode();
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.I
    public I.f internalGetFieldAccessorTable() {
        I.f fVar = MRNowPlayingPlayerPathProto.internal_static_NowPlayingClientProtobuf_fieldAccessorTable;
        fVar.c(NowPlayingClientProtobuf.class, Builder.class);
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
        return new NowPlayingClientProtobuf();
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public void writeTo(AbstractC4896k abstractC4896k) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            abstractC4896k.H(1, this.processIdentifier_);
        }
        if ((this.bitField0_ & 2) != 0) {
            I.writeString(abstractC4896k, 2, this.bundleIdentifier_);
        }
        if ((this.bitField0_ & 4) != 0) {
            I.writeString(abstractC4896k, 3, this.parentApplicationBundleIdentifier_);
        }
        if ((this.bitField0_ & 8) != 0) {
            abstractC4896k.H(4, this.processUserIdentifier_);
        }
        if ((this.bitField0_ & 16) != 0) {
            abstractC4896k.H(5, this.nowPlayingVisibility_);
        }
        if ((this.bitField0_ & 32) != 0) {
            abstractC4896k.J(6, getTintColor());
        }
        if ((this.bitField0_ & 64) != 0) {
            I.writeString(abstractC4896k, 7, this.displayName_);
        }
        for (int i10 = 0; i10 < this.extendedBundleIdentifierHierarchy_.size(); i10++) {
            I.writeString(abstractC4896k, 8, this.extendedBundleIdentifierHierarchy_.C(i10));
        }
        if ((this.bitField0_ & 128) != 0) {
            abstractC4896k.x(9, this.isEmptyDeprecated_);
        }
        if ((this.bitField0_ & 256) != 0) {
            I.writeString(abstractC4896k, 10, this.iconURL_);
        }
        getUnknownFields().writeTo(abstractC4896k);
    }

    private NowPlayingClientProtobuf(I.b<?> bVar) {
        super(bVar);
        this.processIdentifier_ = 0;
        this.bundleIdentifier_ = "";
        this.parentApplicationBundleIdentifier_ = "";
        this.processUserIdentifier_ = 0;
        this.nowPlayingVisibility_ = 0;
        this.displayName_ = "";
        this.isEmptyDeprecated_ = false;
        this.iconURL_ = "";
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(NowPlayingClientProtobuf nowPlayingClientProtobuf) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(nowPlayingClientProtobuf);
    }

    public static NowPlayingClientProtobuf parseFrom(ByteBuffer byteBuffer, C4919x c4919x) throws L {
        return PARSER.parseFrom(byteBuffer, c4919x);
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
    public w0 getExtendedBundleIdentifierHierarchyList() {
        return this.extendedBundleIdentifierHierarchy_;
    }

    public static NowPlayingClientProtobuf parseDelimitedFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (NowPlayingClientProtobuf) I.parseDelimitedWithIOException(PARSER, inputStream, c4919x);
    }

    public static NowPlayingClientProtobuf parseFrom(AbstractC4890h abstractC4890h) throws L {
        return PARSER.parseFrom(abstractC4890h);
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public NowPlayingClientProtobuf getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder toBuilder() {
        int i10 = 0;
        return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
    }

    public static NowPlayingClientProtobuf parseFrom(AbstractC4890h abstractC4890h, C4919x c4919x) throws L {
        return PARSER.parseFrom(abstractC4890h, c4919x);
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static NowPlayingClientProtobuf parseFrom(byte[] bArr) throws L {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.I
    public Builder newBuilderForType(I.c cVar) {
        return new Builder(cVar, 0);
    }

    public static NowPlayingClientProtobuf parseFrom(byte[] bArr, C4919x c4919x) throws L {
        return PARSER.parseFrom(bArr, c4919x);
    }

    public static NowPlayingClientProtobuf parseFrom(InputStream inputStream) throws IOException {
        return (NowPlayingClientProtobuf) I.parseWithIOException(PARSER, inputStream);
    }

    public static NowPlayingClientProtobuf parseFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (NowPlayingClientProtobuf) I.parseWithIOException(PARSER, inputStream, c4919x);
    }

    public static NowPlayingClientProtobuf parseFrom(AbstractC4892i abstractC4892i) throws IOException {
        return (NowPlayingClientProtobuf) I.parseWithIOException(PARSER, abstractC4892i);
    }

    private NowPlayingClientProtobuf() {
        this.processIdentifier_ = 0;
        this.bundleIdentifier_ = "";
        this.parentApplicationBundleIdentifier_ = "";
        this.processUserIdentifier_ = 0;
        this.nowPlayingVisibility_ = 0;
        this.displayName_ = "";
        this.isEmptyDeprecated_ = false;
        this.iconURL_ = "";
        this.memoizedIsInitialized = (byte) -1;
        this.bundleIdentifier_ = "";
        this.parentApplicationBundleIdentifier_ = "";
        this.nowPlayingVisibility_ = 0;
        this.displayName_ = "";
        this.extendedBundleIdentifierHierarchy_ = P.f55801c;
        this.iconURL_ = "";
    }

    public static NowPlayingClientProtobuf parseFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
        return (NowPlayingClientProtobuf) I.parseWithIOException(PARSER, abstractC4892i, c4919x);
    }
}
