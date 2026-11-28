package com.apple.android.music.remoteclient.generated;

import com.google.protobuf.AbstractC17945I;
import com.google.protobuf.AbstractC17975a;
import com.google.protobuf.AbstractC17977b;
import com.google.protobuf.AbstractC17979c;
import com.google.protobuf.AbstractC17989h;
import com.google.protobuf.AbstractC17991i;
import com.google.protobuf.AbstractC17995k;
import com.google.protobuf.C17934C0;
import com.google.protobuf.C17949K;
import com.google.protobuf.C17950K0;
import com.google.protobuf.C17951L;
import com.google.protobuf.C17954M0;
import com.google.protobuf.C17959P;
import com.google.protobuf.C18007q;
import com.google.protobuf.C18021x;
import com.google.protobuf.InterfaceC17961Q;
import com.google.protobuf.InterfaceC17982d0;
import com.google.protobuf.InterfaceC18012s0;
import com.google.protobuf.InterfaceC18020w0;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;
import p155H4.C1894b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class NowPlayingClientProtobuf extends AbstractC17945I implements NowPlayingClientProtobufOrBuilder {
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
    private InterfaceC17961Q extendedBundleIdentifierHierarchy_;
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
    public static final InterfaceC18012s0<NowPlayingClientProtobuf> PARSER = new AbstractC17979c<NowPlayingClientProtobuf>() { // from class: com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf.1
        @Override // com.google.protobuf.InterfaceC18012s0
        public NowPlayingClientProtobuf parsePartialFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws C17951L {
            Builder builderNewBuilder = NowPlayingClientProtobuf.newBuilder();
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
    public static final class Builder extends AbstractC17945I.b<Builder> implements NowPlayingClientProtobufOrBuilder {
        private int bitField0_;
        private Object bundleIdentifier_;
        private Object displayName_;
        private InterfaceC17961Q extendedBundleIdentifierHierarchy_;
        private Object iconURL_;
        private boolean isEmptyDeprecated_;
        private int nowPlayingVisibility_;
        private Object parentApplicationBundleIdentifier_;
        private int processIdentifier_;
        private int processUserIdentifier_;
        private C17934C0<ColorProtobuf, ColorProtobuf.Builder, ColorProtobufOrBuilder> tintColorBuilder_;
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
                C17934C0<ColorProtobuf, ColorProtobuf.Builder, ColorProtobufOrBuilder> c17934c0 = this.tintColorBuilder_;
                nowPlayingClientProtobuf.tintColor_ = c17934c0 == null ? this.tintColor_ : (ColorProtobuf) c17934c0.m23146b();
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
                this.extendedBundleIdentifierHierarchy_ = this.extendedBundleIdentifierHierarchy_.mo23338o();
                this.bitField0_ &= -129;
            }
            nowPlayingClientProtobuf.extendedBundleIdentifierHierarchy_ = this.extendedBundleIdentifierHierarchy_;
        }

        private void ensureExtendedBundleIdentifierHierarchyIsMutable() {
            if ((this.bitField0_ & 128) == 0) {
                this.extendedBundleIdentifierHierarchy_ = new C17959P(this.extendedBundleIdentifierHierarchy_);
                this.bitField0_ |= 128;
            }
        }

        public static final C18007q.b getDescriptor() {
            return MRNowPlayingPlayerPathProto.internal_static_NowPlayingClientProtobuf_descriptor;
        }

        private C17934C0<ColorProtobuf, ColorProtobuf.Builder, ColorProtobufOrBuilder> getTintColorFieldBuilder() {
            if (this.tintColorBuilder_ == null) {
                this.tintColorBuilder_ = new C17934C0<>(getTintColor(), getParentForChildren(), isClean());
                this.tintColor_ = null;
            }
            return this.tintColorBuilder_;
        }

        private void maybeForceBuilderInitialization() {
            if (AbstractC17945I.alwaysUseFieldBuilders) {
                getTintColorFieldBuilder();
            }
        }

        public Builder addAllExtendedBundleIdentifierHierarchy(Iterable<String> iterable) {
            ensureExtendedBundleIdentifierHierarchyIsMutable();
            AbstractC17977b.a.addAll((Iterable) iterable, (List) this.extendedBundleIdentifierHierarchy_);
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

        public Builder addExtendedBundleIdentifierHierarchyBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            ensureExtendedBundleIdentifierHierarchyIsMutable();
            this.extendedBundleIdentifierHierarchy_.mo23336G(abstractC17989h);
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
            this.extendedBundleIdentifierHierarchy_ = C17959P.f57279c;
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
            C17934C0<ColorProtobuf, ColorProtobuf.Builder, ColorProtobufOrBuilder> c17934c0 = this.tintColorBuilder_;
            if (c17934c0 != null) {
                c17934c0.f57109a = null;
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
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.bundleIdentifier_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
        public AbstractC17989h getBundleIdentifierBytes() {
            Object obj = this.bundleIdentifier_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.bundleIdentifier_ = hVarM23436g;
            return hVarM23436g;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public C18007q.b getDescriptorForType() {
            return MRNowPlayingPlayerPathProto.internal_static_NowPlayingClientProtobuf_descriptor;
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
        public String getDisplayName() {
            Object obj = this.displayName_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.displayName_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
        public AbstractC17989h getDisplayNameBytes() {
            Object obj = this.displayName_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.displayName_ = hVarM23436g;
            return hVarM23436g;
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
        public String getExtendedBundleIdentifierHierarchy(int i10) {
            return this.extendedBundleIdentifierHierarchy_.get(i10);
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
        public AbstractC17989h getExtendedBundleIdentifierHierarchyBytes(int i10) {
            return this.extendedBundleIdentifierHierarchy_.mo23339t(i10);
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
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.iconURL_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
        public AbstractC17989h getIconURLBytes() {
            Object obj = this.iconURL_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.iconURL_ = hVarM23436g;
            return hVarM23436g;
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
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.parentApplicationBundleIdentifier_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
        public AbstractC17989h getParentApplicationBundleIdentifierBytes() {
            Object obj = this.parentApplicationBundleIdentifier_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.parentApplicationBundleIdentifier_ = hVarM23436g;
            return hVarM23436g;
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
            C17934C0<ColorProtobuf, ColorProtobuf.Builder, ColorProtobufOrBuilder> c17934c0 = this.tintColorBuilder_;
            if (c17934c0 != null) {
                return (ColorProtobuf) c17934c0.m23149e();
            }
            ColorProtobuf colorProtobuf = this.tintColor_;
            return colorProtobuf == null ? ColorProtobuf.getDefaultInstance() : colorProtobuf;
        }

        public ColorProtobuf.Builder getTintColorBuilder() {
            this.bitField0_ |= 32;
            onChanged();
            return (ColorProtobuf.Builder) getTintColorFieldBuilder().m23148d();
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
        public ColorProtobufOrBuilder getTintColorOrBuilder() {
            C17934C0<ColorProtobuf, ColorProtobuf.Builder, ColorProtobufOrBuilder> c17934c0 = this.tintColorBuilder_;
            if (c17934c0 != null) {
                return (ColorProtobufOrBuilder) c17934c0.m23150f();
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

        @Override // com.google.protobuf.AbstractC17945I.b
        public AbstractC17945I.f internalGetFieldAccessorTable() {
            AbstractC17945I.f fVar = MRNowPlayingPlayerPathProto.internal_static_NowPlayingClientProtobuf_fieldAccessorTable;
            fVar.m23256c(NowPlayingClientProtobuf.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder mergeTintColor(ColorProtobuf colorProtobuf) {
            ColorProtobuf colorProtobuf2;
            C17934C0<ColorProtobuf, ColorProtobuf.Builder, ColorProtobufOrBuilder> c17934c0 = this.tintColorBuilder_;
            if (c17934c0 != null) {
                c17934c0.m23151g(colorProtobuf);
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

        public Builder setBundleIdentifierBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.bundleIdentifier_ = abstractC17989h;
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

        public Builder setDisplayNameBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.displayName_ = abstractC17989h;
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

        public Builder setIconURLBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.iconURL_ = abstractC17989h;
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

        public Builder setParentApplicationBundleIdentifierBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.parentApplicationBundleIdentifier_ = abstractC17989h;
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
            C17934C0<ColorProtobuf, ColorProtobuf.Builder, ColorProtobufOrBuilder> c17934c0 = this.tintColorBuilder_;
            if (c17934c0 == null) {
                colorProtobuf.getClass();
                this.tintColor_ = colorProtobuf;
            } else {
                c17934c0.m23153i(colorProtobuf);
            }
            this.bitField0_ |= 32;
            onChanged();
            return this;
        }

        public /* synthetic */ Builder(AbstractC17945I.c cVar, int i10) {
            this(cVar);
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
        public InterfaceC18020w0 getExtendedBundleIdentifierHierarchyList() {
            return this.extendedBundleIdentifierHierarchy_.mo23338o();
        }

        private Builder() {
            this.bundleIdentifier_ = "";
            this.parentApplicationBundleIdentifier_ = "";
            this.nowPlayingVisibility_ = 0;
            this.displayName_ = "";
            this.extendedBundleIdentifierHierarchy_ = C17959P.f57279c;
            this.iconURL_ = "";
            maybeForceBuilderInitialization();
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
        public Builder addRepeatedField(C18007q.g gVar, Object obj) {
            return (Builder) super.addRepeatedField(gVar, obj);
        }

        @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
        public NowPlayingClientProtobuf build() {
            NowPlayingClientProtobuf nowPlayingClientProtobufBuildPartial = buildPartial();
            if (nowPlayingClientProtobufBuildPartial.isInitialized()) {
                return nowPlayingClientProtobufBuildPartial;
            }
            throw AbstractC17975a.a.newUninitializedMessageException((InterfaceC17982d0) nowPlayingClientProtobufBuildPartial);
        }

        @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
        public NowPlayingClientProtobuf buildPartial() {
            NowPlayingClientProtobuf nowPlayingClientProtobuf = new NowPlayingClientProtobuf(this);
            buildPartialRepeatedFields(nowPlayingClientProtobuf);
            if (this.bitField0_ != 0) {
                buildPartial0(nowPlayingClientProtobuf);
            }
            onBuilt();
            return nowPlayingClientProtobuf;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
        public Builder clearField(C18007q.g gVar) {
            return (Builder) super.clearField(gVar);
        }

        @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public NowPlayingClientProtobuf getDefaultInstanceForType() {
            return NowPlayingClientProtobuf.getDefaultInstance();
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
            this.processIdentifier_ = 0;
            this.bundleIdentifier_ = "";
            this.parentApplicationBundleIdentifier_ = "";
            this.processUserIdentifier_ = 0;
            this.nowPlayingVisibility_ = 0;
            this.tintColor_ = null;
            C17934C0<ColorProtobuf, ColorProtobuf.Builder, ColorProtobufOrBuilder> c17934c0 = this.tintColorBuilder_;
            if (c17934c0 != null) {
                c17934c0.f57109a = null;
                this.tintColorBuilder_ = null;
            }
            this.displayName_ = "";
            this.extendedBundleIdentifierHierarchy_ = C17959P.f57279c;
            this.bitField0_ = 0;
            this.isEmptyDeprecated_ = false;
            this.iconURL_ = "";
            return this;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a, com.google.protobuf.AbstractC17977b.a
        /* JADX INFO: renamed from: clone */
        public Builder mo32334clone() {
            return (Builder) super.mo32334clone();
        }

        @Override // com.google.protobuf.AbstractC17975a.a, com.google.protobuf.InterfaceC17982d0.a
        public Builder mergeFrom(InterfaceC17982d0 interfaceC17982d0) {
            if (interfaceC17982d0 instanceof NowPlayingClientProtobuf) {
                return mergeFrom((NowPlayingClientProtobuf) interfaceC17982d0);
            }
            super.mergeFrom(interfaceC17982d0);
            return this;
        }

        public Builder setTintColor(ColorProtobuf.Builder builder) {
            C17934C0<ColorProtobuf, ColorProtobuf.Builder, ColorProtobufOrBuilder> c17934c0 = this.tintColorBuilder_;
            if (c17934c0 == null) {
                this.tintColor_ = builder.build();
            } else {
                c17934c0.m23153i(builder.build());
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
            mo32335mergeUnknownFields(nowPlayingClientProtobuf.getUnknownFields());
            onChanged();
            return this;
        }

        private Builder(AbstractC17945I.c cVar) {
            super(cVar);
            this.bundleIdentifier_ = "";
            this.parentApplicationBundleIdentifier_ = "";
            this.nowPlayingVisibility_ = 0;
            this.displayName_ = "";
            this.extendedBundleIdentifierHierarchy_ = C17959P.f57279c;
            this.iconURL_ = "";
            maybeForceBuilderInitialization();
        }

        @Override // com.google.protobuf.AbstractC17975a.a, com.google.protobuf.AbstractC17977b.a, com.google.protobuf.InterfaceC17988g0.a
        public Builder mergeFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws IOException {
            c18021x.getClass();
            boolean z10 = false;
            while (!z10) {
                try {
                    try {
                        int iMo23461F = abstractC17991i.mo23461F();
                        switch (iMo23461F) {
                            case 0:
                                break;
                            case 8:
                                this.processIdentifier_ = abstractC17991i.mo23480t();
                                this.bitField0_ |= 1;
                                continue;
                            case 18:
                                this.bundleIdentifier_ = abstractC17991i.mo23473m();
                                this.bitField0_ |= 2;
                                continue;
                            case 26:
                                this.parentApplicationBundleIdentifier_ = abstractC17991i.mo23473m();
                                this.bitField0_ |= 4;
                                continue;
                            case 32:
                                this.processUserIdentifier_ = abstractC17991i.mo23480t();
                                this.bitField0_ |= 8;
                                continue;
                            case 40:
                                int iMo23475o = abstractC17991i.mo23475o();
                                if (NowPlayingClientVisibility.forNumber(iMo23475o) == null) {
                                    mergeUnknownVarintField(5, iMo23475o);
                                } else {
                                    this.nowPlayingVisibility_ = iMo23475o;
                                    this.bitField0_ |= 16;
                                    continue;
                                }
                                break;
                            case 50:
                                abstractC17991i.mo23483w(getTintColorFieldBuilder().m23148d(), c18021x);
                                this.bitField0_ |= 32;
                                continue;
                            case 58:
                                this.displayName_ = abstractC17991i.mo23473m();
                                this.bitField0_ |= 64;
                                continue;
                            case 66:
                                AbstractC17989h.h hVarMo23473m = abstractC17991i.mo23473m();
                                ensureExtendedBundleIdentifierHierarchyIsMutable();
                                this.extendedBundleIdentifierHierarchy_.mo23336G(hVarMo23473m);
                                continue;
                            case 72:
                                this.isEmptyDeprecated_ = abstractC17991i.mo23472l();
                                this.bitField0_ |= 256;
                                continue;
                            case 82:
                                this.iconURL_ = abstractC17991i.mo23473m();
                                this.bitField0_ |= 512;
                                continue;
                            default:
                                if (!super.parseUnknownField(abstractC17991i, c18021x, iMo23461F)) {
                                    break;
                                }
                                break;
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

    public /* synthetic */ NowPlayingClientProtobuf(Builder builder) {
        this((AbstractC17945I.b<?>) builder);
    }

    public static NowPlayingClientProtobuf getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final C18007q.b getDescriptor() {
        return MRNowPlayingPlayerPathProto.internal_static_NowPlayingClientProtobuf_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static NowPlayingClientProtobuf parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (NowPlayingClientProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static NowPlayingClientProtobuf parseFrom(ByteBuffer byteBuffer) throws C17951L {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InterfaceC18012s0<NowPlayingClientProtobuf> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC17975a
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
        AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
        abstractC17989h.getClass();
        String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
        if (abstractC17989h.mo23444r()) {
            this.bundleIdentifier_ = strM23438B;
        }
        return strM23438B;
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
    public AbstractC17989h getBundleIdentifierBytes() {
        Object obj = this.bundleIdentifier_;
        if (!(obj instanceof String)) {
            return (AbstractC17989h) obj;
        }
        AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
        this.bundleIdentifier_ = hVarM23436g;
        return hVarM23436g;
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
    public String getDisplayName() {
        Object obj = this.displayName_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
        abstractC17989h.getClass();
        String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
        if (abstractC17989h.mo23444r()) {
            this.displayName_ = strM23438B;
        }
        return strM23438B;
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
    public AbstractC17989h getDisplayNameBytes() {
        Object obj = this.displayName_;
        if (!(obj instanceof String)) {
            return (AbstractC17989h) obj;
        }
        AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
        this.displayName_ = hVarM23436g;
        return hVarM23436g;
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
    public String getExtendedBundleIdentifierHierarchy(int i10) {
        return this.extendedBundleIdentifierHierarchy_.get(i10);
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
    public AbstractC17989h getExtendedBundleIdentifierHierarchyBytes(int i10) {
        return this.extendedBundleIdentifierHierarchy_.mo23339t(i10);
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
        AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
        abstractC17989h.getClass();
        String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
        if (abstractC17989h.mo23444r()) {
            this.iconURL_ = strM23438B;
        }
        return strM23438B;
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
    public AbstractC17989h getIconURLBytes() {
        Object obj = this.iconURL_;
        if (!(obj instanceof String)) {
            return (AbstractC17989h) obj;
        }
        AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
        this.iconURL_ = hVarM23436g;
        return hVarM23436g;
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
        AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
        abstractC17989h.getClass();
        String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
        if (abstractC17989h.mo23444r()) {
            this.parentApplicationBundleIdentifier_ = strM23438B;
        }
        return strM23438B;
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
    public AbstractC17989h getParentApplicationBundleIdentifierBytes() {
        Object obj = this.parentApplicationBundleIdentifier_;
        if (!(obj instanceof String)) {
            return (AbstractC17989h) obj;
        }
        AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
        this.parentApplicationBundleIdentifier_ = hVarM23436g;
        return hVarM23436g;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17988g0
    public InterfaceC18012s0<NowPlayingClientProtobuf> getParserForType() {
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

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
    public int getSerializedSize() {
        int i10 = this.memoizedSize;
        if (i10 != -1) {
            return i10;
        }
        int iM23568k = (this.bitField0_ & 1) != 0 ? AbstractC17995k.m23568k(1, this.processIdentifier_) : 0;
        if ((this.bitField0_ & 2) != 0) {
            iM23568k += AbstractC17945I.computeStringSize(2, this.bundleIdentifier_);
        }
        if ((this.bitField0_ & 4) != 0) {
            iM23568k += AbstractC17945I.computeStringSize(3, this.parentApplicationBundleIdentifier_);
        }
        if ((this.bitField0_ & 8) != 0) {
            iM23568k += AbstractC17995k.m23568k(4, this.processUserIdentifier_);
        }
        if ((this.bitField0_ & 16) != 0) {
            iM23568k += AbstractC17995k.m23563f(5, this.nowPlayingVisibility_);
        }
        if ((this.bitField0_ & 32) != 0) {
            iM23568k += AbstractC17995k.m23572o(6, getTintColor());
        }
        if ((this.bitField0_ & 64) != 0) {
            iM23568k += AbstractC17945I.computeStringSize(7, this.displayName_);
        }
        int iComputeStringSizeNoTag = 0;
        for (int i11 = 0; i11 < this.extendedBundleIdentifierHierarchy_.size(); i11++) {
            iComputeStringSizeNoTag += AbstractC17945I.computeStringSizeNoTag(this.extendedBundleIdentifierHierarchy_.mo23335C(i11));
        }
        int size = getExtendedBundleIdentifierHierarchyList().size() + iM23568k + iComputeStringSizeNoTag;
        if ((this.bitField0_ & 128) != 0) {
            size += AbstractC17995k.m23559b(9);
        }
        if ((this.bitField0_ & 256) != 0) {
            size += AbstractC17945I.computeStringSize(10, this.iconURL_);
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

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final C17954M0 getUnknownFields() {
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

    @Override // com.google.protobuf.AbstractC17975a
    public int hashCode() {
        int i10 = this.memoizedHashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = getDescriptor().hashCode() + 779;
        if (hasProcessIdentifier()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 1, 53) + getProcessIdentifier();
        }
        if (hasBundleIdentifier()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 2, 53) + getBundleIdentifier().hashCode();
        }
        if (hasParentApplicationBundleIdentifier()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 3, 53) + getParentApplicationBundleIdentifier().hashCode();
        }
        if (hasProcessUserIdentifier()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 4, 53) + getProcessUserIdentifier();
        }
        if (hasNowPlayingVisibility()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 5, 53) + this.nowPlayingVisibility_;
        }
        if (hasTintColor()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 6, 53) + getTintColor().hashCode();
        }
        if (hasDisplayName()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 7, 53) + getDisplayName().hashCode();
        }
        if (getExtendedBundleIdentifierHierarchyCount() > 0) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 8, 53) + getExtendedBundleIdentifierHierarchyList().hashCode();
        }
        if (hasIsEmptyDeprecated()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 9, 53) + C17949K.m23277b(getIsEmptyDeprecated());
        }
        if (hasIconURL()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 10, 53) + getIconURL().hashCode();
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.AbstractC17945I
    public AbstractC17945I.f internalGetFieldAccessorTable() {
        AbstractC17945I.f fVar = MRNowPlayingPlayerPathProto.internal_static_NowPlayingClientProtobuf_fieldAccessorTable;
        fVar.m23256c(NowPlayingClientProtobuf.class, Builder.class);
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
        return new NowPlayingClientProtobuf();
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
    public void writeTo(AbstractC17995k abstractC17995k) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            abstractC17995k.mo23586H(1, this.processIdentifier_);
        }
        if ((this.bitField0_ & 2) != 0) {
            AbstractC17945I.writeString(abstractC17995k, 2, this.bundleIdentifier_);
        }
        if ((this.bitField0_ & 4) != 0) {
            AbstractC17945I.writeString(abstractC17995k, 3, this.parentApplicationBundleIdentifier_);
        }
        if ((this.bitField0_ & 8) != 0) {
            abstractC17995k.mo23586H(4, this.processUserIdentifier_);
        }
        if ((this.bitField0_ & 16) != 0) {
            abstractC17995k.mo23586H(5, this.nowPlayingVisibility_);
        }
        if ((this.bitField0_ & 32) != 0) {
            abstractC17995k.mo23588J(6, getTintColor());
        }
        if ((this.bitField0_ & 64) != 0) {
            AbstractC17945I.writeString(abstractC17995k, 7, this.displayName_);
        }
        for (int i10 = 0; i10 < this.extendedBundleIdentifierHierarchy_.size(); i10++) {
            AbstractC17945I.writeString(abstractC17995k, 8, this.extendedBundleIdentifierHierarchy_.mo23335C(i10));
        }
        if ((this.bitField0_ & 128) != 0) {
            abstractC17995k.mo23602x(9, this.isEmptyDeprecated_);
        }
        if ((this.bitField0_ & 256) != 0) {
            AbstractC17945I.writeString(abstractC17995k, 10, this.iconURL_);
        }
        getUnknownFields().writeTo(abstractC17995k);
    }

    private NowPlayingClientProtobuf(AbstractC17945I.b<?> bVar) {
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

    public static NowPlayingClientProtobuf parseFrom(ByteBuffer byteBuffer, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(byteBuffer, c18021x);
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufOrBuilder
    public InterfaceC18020w0 getExtendedBundleIdentifierHierarchyList() {
        return this.extendedBundleIdentifierHierarchy_;
    }

    public static NowPlayingClientProtobuf parseDelimitedFrom(InputStream inputStream, C18021x c18021x) throws IOException {
        return (NowPlayingClientProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream, c18021x);
    }

    public static NowPlayingClientProtobuf parseFrom(AbstractC17989h abstractC17989h) throws C17951L {
        return PARSER.parseFrom(abstractC17989h);
    }

    @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public NowPlayingClientProtobuf getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
    public Builder toBuilder() {
        int i10 = 0;
        return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
    }

    public static NowPlayingClientProtobuf parseFrom(AbstractC17989h abstractC17989h, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(abstractC17989h, c18021x);
    }

    @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static NowPlayingClientProtobuf parseFrom(byte[] bArr) throws C17951L {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.AbstractC17945I
    public Builder newBuilderForType(AbstractC17945I.c cVar) {
        return new Builder(cVar, 0);
    }

    public static NowPlayingClientProtobuf parseFrom(byte[] bArr, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(bArr, c18021x);
    }

    public static NowPlayingClientProtobuf parseFrom(InputStream inputStream) throws IOException {
        return (NowPlayingClientProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream);
    }

    public static NowPlayingClientProtobuf parseFrom(InputStream inputStream, C18021x c18021x) throws IOException {
        return (NowPlayingClientProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream, c18021x);
    }

    public static NowPlayingClientProtobuf parseFrom(AbstractC17991i abstractC17991i) throws IOException {
        return (NowPlayingClientProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i);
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
        this.extendedBundleIdentifierHierarchy_ = C17959P.f57279c;
        this.iconURL_ = "";
    }

    public static NowPlayingClientProtobuf parseFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws IOException {
        return (NowPlayingClientProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i, c18021x);
    }
}
