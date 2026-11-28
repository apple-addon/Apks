package com.apple.android.music.remoteclient.generated;

import H4.b;
import com.google.protobuf.AbstractC4876a;
import com.google.protobuf.AbstractC4878b;
import com.google.protobuf.AbstractC4880c;
import com.google.protobuf.AbstractC4882d;
import com.google.protobuf.AbstractC4890h;
import com.google.protobuf.AbstractC4892i;
import com.google.protobuf.AbstractC4896k;
import com.google.protobuf.C4908q;
import com.google.protobuf.C4919x;
import com.google.protobuf.I;
import com.google.protobuf.InterfaceC4883d0;
import com.google.protobuf.InterfaceC4912s0;
import com.google.protobuf.K;
import com.google.protobuf.K0;
import com.google.protobuf.L;
import com.google.protobuf.M0;
import com.google.protobuf.T;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class NowPlayingPlayerProtobuf extends I implements NowPlayingPlayerProtobufOrBuilder {
    public static final int AUDIOSESSIONID_FIELD_NUMBER = 6;
    public static final int AUDIOSESSIONTYPE_FIELD_NUMBER = 4;
    public static final int DISPLAYNAME_FIELD_NUMBER = 2;
    public static final int ICONURL_FIELD_NUMBER = 7;
    public static final int IDENTIFIER_FIELD_NUMBER = 1;
    public static final int MXSESSIONID_FIELD_NUMBER = 5;
    private static final long serialVersionUID = 0;
    private int audioSessionID_;
    private int audioSessionType_;
    private int bitField0_;
    private volatile Object displayName_;
    private volatile Object iconURL_;
    private volatile Object identifier_;
    private byte memoizedIsInitialized;
    private K.i mxSessionID_;
    private static final NowPlayingPlayerProtobuf DEFAULT_INSTANCE = new NowPlayingPlayerProtobuf();

    @Deprecated
    public static final InterfaceC4912s0<NowPlayingPlayerProtobuf> PARSER = new AbstractC4880c<NowPlayingPlayerProtobuf>() { // from class: com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.1
        @Override // com.google.protobuf.InterfaceC4912s0
        public NowPlayingPlayerProtobuf parsePartialFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws L {
            Builder builderNewBuilder = NowPlayingPlayerProtobuf.newBuilder();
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
    public enum AudioSessionType implements K.c {
        Default(0),
        LongForm(1),
        Independent(2);

        public static final int Default_VALUE = 0;
        public static final int Independent_VALUE = 2;
        public static final int LongForm_VALUE = 1;
        private final int value;
        private static final K.d<AudioSessionType> internalValueMap = new K.d<AudioSessionType>() { // from class: com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.AudioSessionType.1
            /* JADX INFO: renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public AudioSessionType m93findValueByNumber(int i10) {
                return AudioSessionType.forNumber(i10);
            }
        };
        private static final AudioSessionType[] VALUES = values();

        AudioSessionType(int i10) {
            this.value = i10;
        }

        public static AudioSessionType forNumber(int i10) {
            if (i10 == 0) {
                return Default;
            }
            if (i10 == 1) {
                return LongForm;
            }
            if (i10 != 2) {
                return null;
            }
            return Independent;
        }

        public static final C4908q.e getDescriptor() {
            return NowPlayingPlayerProtobuf.getDescriptor().r().get(0);
        }

        public static K.d<AudioSessionType> internalGetValueMap() {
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
        public static AudioSessionType valueOf(int i10) {
            return forNumber(i10);
        }

        public static AudioSessionType valueOf(C4908q.f fVar) {
            if (fVar.f56416d == getDescriptor()) {
                return VALUES[fVar.f56413a];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class Builder extends I.b<Builder> implements NowPlayingPlayerProtobufOrBuilder {
        private int audioSessionID_;
        private int audioSessionType_;
        private int bitField0_;
        private Object displayName_;
        private Object iconURL_;
        private Object identifier_;
        private K.i mxSessionID_;

        public /* synthetic */ Builder(int i10) {
            this();
        }

        private void buildPartial0(NowPlayingPlayerProtobuf nowPlayingPlayerProtobuf) {
            int i10;
            int i11 = this.bitField0_;
            if ((i11 & 1) != 0) {
                nowPlayingPlayerProtobuf.identifier_ = this.identifier_;
                i10 = 1;
            } else {
                i10 = 0;
            }
            if ((i11 & 2) != 0) {
                nowPlayingPlayerProtobuf.displayName_ = this.displayName_;
                i10 |= 2;
            }
            if ((i11 & 4) != 0) {
                nowPlayingPlayerProtobuf.audioSessionType_ = this.audioSessionType_;
                i10 |= 4;
            }
            if ((i11 & 16) != 0) {
                nowPlayingPlayerProtobuf.audioSessionID_ = this.audioSessionID_;
                i10 |= 8;
            }
            if ((i11 & 32) != 0) {
                nowPlayingPlayerProtobuf.iconURL_ = this.iconURL_;
                i10 |= 16;
            }
            nowPlayingPlayerProtobuf.bitField0_ |= i10;
        }

        private void buildPartialRepeatedFields(NowPlayingPlayerProtobuf nowPlayingPlayerProtobuf) {
            int i10 = this.bitField0_;
            if ((i10 & 8) != 0) {
                ((AbstractC4882d) this.mxSessionID_).f55848a = false;
                this.bitField0_ = i10 & (-9);
            }
            nowPlayingPlayerProtobuf.mxSessionID_ = this.mxSessionID_;
        }

        private void ensureMxSessionIDIsMutable() {
            if ((this.bitField0_ & 8) == 0) {
                this.mxSessionID_ = I.mutableCopy(this.mxSessionID_);
                this.bitField0_ |= 8;
            }
        }

        public static final C4908q.b getDescriptor() {
            return MRNowPlayingPlayerPathProto.internal_static_NowPlayingPlayerProtobuf_descriptor;
        }

        public Builder addAllMxSessionID(Iterable<? extends Long> iterable) {
            ensureMxSessionIDIsMutable();
            AbstractC4878b.a.addAll((Iterable) iterable, (List) this.mxSessionID_);
            onChanged();
            return this;
        }

        public Builder addMxSessionID(long j10) {
            ensureMxSessionIDIsMutable();
            ((T) this.mxSessionID_).e(j10);
            onChanged();
            return this;
        }

        public Builder clearAudioSessionID() {
            this.bitField0_ &= -17;
            this.audioSessionID_ = 0;
            onChanged();
            return this;
        }

        public Builder clearAudioSessionType() {
            this.bitField0_ &= -5;
            this.audioSessionType_ = 0;
            onChanged();
            return this;
        }

        public Builder clearDisplayName() {
            this.displayName_ = NowPlayingPlayerProtobuf.getDefaultInstance().getDisplayName();
            this.bitField0_ &= -3;
            onChanged();
            return this;
        }

        public Builder clearIconURL() {
            this.iconURL_ = NowPlayingPlayerProtobuf.getDefaultInstance().getIconURL();
            this.bitField0_ &= -33;
            onChanged();
            return this;
        }

        public Builder clearIdentifier() {
            this.identifier_ = NowPlayingPlayerProtobuf.getDefaultInstance().getIdentifier();
            this.bitField0_ &= -2;
            onChanged();
            return this;
        }

        public Builder clearMxSessionID() {
            this.mxSessionID_ = I.emptyLongList();
            this.bitField0_ &= -9;
            onChanged();
            return this;
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobufOrBuilder
        public int getAudioSessionID() {
            return this.audioSessionID_;
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobufOrBuilder
        public AudioSessionType getAudioSessionType() {
            AudioSessionType audioSessionTypeForNumber = AudioSessionType.forNumber(this.audioSessionType_);
            return audioSessionTypeForNumber == null ? AudioSessionType.Default : audioSessionTypeForNumber;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public C4908q.b getDescriptorForType() {
            return MRNowPlayingPlayerPathProto.internal_static_NowPlayingPlayerProtobuf_descriptor;
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobufOrBuilder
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

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobufOrBuilder
        public AbstractC4890h getDisplayNameBytes() {
            Object obj = this.displayName_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.displayName_ = c0647hG;
            return c0647hG;
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobufOrBuilder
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

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobufOrBuilder
        public AbstractC4890h getIconURLBytes() {
            Object obj = this.iconURL_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.iconURL_ = c0647hG;
            return c0647hG;
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobufOrBuilder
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

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobufOrBuilder
        public AbstractC4890h getIdentifierBytes() {
            Object obj = this.identifier_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.identifier_ = c0647hG;
            return c0647hG;
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobufOrBuilder
        public long getMxSessionID(int i10) {
            return ((T) this.mxSessionID_).g(i10);
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobufOrBuilder
        public int getMxSessionIDCount() {
            return this.mxSessionID_.size();
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobufOrBuilder
        public List<Long> getMxSessionIDList() {
            return (this.bitField0_ & 8) != 0 ? Collections.unmodifiableList(this.mxSessionID_) : this.mxSessionID_;
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobufOrBuilder
        public boolean hasAudioSessionID() {
            return (this.bitField0_ & 16) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobufOrBuilder
        public boolean hasAudioSessionType() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobufOrBuilder
        public boolean hasDisplayName() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobufOrBuilder
        public boolean hasIconURL() {
            return (this.bitField0_ & 32) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobufOrBuilder
        public boolean hasIdentifier() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.google.protobuf.I.b
        public I.f internalGetFieldAccessorTable() {
            I.f fVar = MRNowPlayingPlayerPathProto.internal_static_NowPlayingPlayerProtobuf_fieldAccessorTable;
            fVar.c(NowPlayingPlayerProtobuf.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder setAudioSessionID(int i10) {
            this.audioSessionID_ = i10;
            this.bitField0_ |= 16;
            onChanged();
            return this;
        }

        public Builder setAudioSessionType(AudioSessionType audioSessionType) {
            audioSessionType.getClass();
            this.bitField0_ |= 4;
            this.audioSessionType_ = audioSessionType.getNumber();
            onChanged();
            return this;
        }

        public Builder setDisplayName(String str) {
            str.getClass();
            this.displayName_ = str;
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder setDisplayNameBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            this.displayName_ = abstractC4890h;
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder setIconURL(String str) {
            str.getClass();
            this.iconURL_ = str;
            this.bitField0_ |= 32;
            onChanged();
            return this;
        }

        public Builder setIconURLBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            this.iconURL_ = abstractC4890h;
            this.bitField0_ |= 32;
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

        public Builder setMxSessionID(int i10, long j10) {
            ensureMxSessionIDIsMutable();
            T t9 = (T) this.mxSessionID_;
            t9.d();
            t9.f(i10);
            long[] jArr = t9.f55820b;
            long j11 = jArr[i10];
            jArr[i10] = j10;
            onChanged();
            return this;
        }

        public /* synthetic */ Builder(I.c cVar, int i10) {
            this(cVar);
        }

        private Builder() {
            this.identifier_ = "";
            this.displayName_ = "";
            this.audioSessionType_ = 0;
            this.mxSessionID_ = I.emptyLongList();
            this.iconURL_ = "";
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder addRepeatedField(C4908q.g gVar, Object obj) {
            return (Builder) super.addRepeatedField(gVar, obj);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public NowPlayingPlayerProtobuf build() {
            NowPlayingPlayerProtobuf nowPlayingPlayerProtobufBuildPartial = buildPartial();
            if (nowPlayingPlayerProtobufBuildPartial.isInitialized()) {
                return nowPlayingPlayerProtobufBuildPartial;
            }
            throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) nowPlayingPlayerProtobufBuildPartial);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public NowPlayingPlayerProtobuf buildPartial() {
            NowPlayingPlayerProtobuf nowPlayingPlayerProtobuf = new NowPlayingPlayerProtobuf(this);
            buildPartialRepeatedFields(nowPlayingPlayerProtobuf);
            if (this.bitField0_ != 0) {
                buildPartial0(nowPlayingPlayerProtobuf);
            }
            onBuilt();
            return nowPlayingPlayerProtobuf;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder clearField(C4908q.g gVar) {
            return (Builder) super.clearField(gVar);
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public NowPlayingPlayerProtobuf getDefaultInstanceForType() {
            return NowPlayingPlayerProtobuf.getDefaultInstance();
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
            this.displayName_ = "";
            this.audioSessionType_ = 0;
            this.mxSessionID_ = I.emptyLongList();
            this.audioSessionID_ = 0;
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
            if (interfaceC4883d0 instanceof NowPlayingPlayerProtobuf) {
                return mergeFrom((NowPlayingPlayerProtobuf) interfaceC4883d0);
            }
            super.mergeFrom(interfaceC4883d0);
            return this;
        }

        private Builder(I.c cVar) {
            super(cVar);
            this.identifier_ = "";
            this.displayName_ = "";
            this.audioSessionType_ = 0;
            this.mxSessionID_ = I.emptyLongList();
            this.iconURL_ = "";
        }

        public Builder mergeFrom(NowPlayingPlayerProtobuf nowPlayingPlayerProtobuf) {
            if (nowPlayingPlayerProtobuf == NowPlayingPlayerProtobuf.getDefaultInstance()) {
                return this;
            }
            if (nowPlayingPlayerProtobuf.hasIdentifier()) {
                this.identifier_ = nowPlayingPlayerProtobuf.identifier_;
                this.bitField0_ |= 1;
                onChanged();
            }
            if (nowPlayingPlayerProtobuf.hasDisplayName()) {
                this.displayName_ = nowPlayingPlayerProtobuf.displayName_;
                this.bitField0_ |= 2;
                onChanged();
            }
            if (nowPlayingPlayerProtobuf.hasAudioSessionType()) {
                setAudioSessionType(nowPlayingPlayerProtobuf.getAudioSessionType());
            }
            if (!nowPlayingPlayerProtobuf.mxSessionID_.isEmpty()) {
                if (this.mxSessionID_.isEmpty()) {
                    this.mxSessionID_ = nowPlayingPlayerProtobuf.mxSessionID_;
                    this.bitField0_ &= -9;
                } else {
                    ensureMxSessionIDIsMutable();
                    this.mxSessionID_.addAll(nowPlayingPlayerProtobuf.mxSessionID_);
                }
                onChanged();
            }
            if (nowPlayingPlayerProtobuf.hasAudioSessionID()) {
                setAudioSessionID(nowPlayingPlayerProtobuf.getAudioSessionID());
            }
            if (nowPlayingPlayerProtobuf.hasIconURL()) {
                this.iconURL_ = nowPlayingPlayerProtobuf.iconURL_;
                this.bitField0_ |= 32;
                onChanged();
            }
            mo30mergeUnknownFields(nowPlayingPlayerProtobuf.getUnknownFields());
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
                            } else if (iF == 18) {
                                this.displayName_ = abstractC4892i.m();
                                this.bitField0_ |= 2;
                            } else if (iF == 32) {
                                int iO = abstractC4892i.o();
                                if (AudioSessionType.forNumber(iO) == null) {
                                    mergeUnknownVarintField(4, iO);
                                } else {
                                    this.audioSessionType_ = iO;
                                    this.bitField0_ |= 4;
                                }
                            } else if (iF == 40) {
                                long jU = abstractC4892i.u();
                                ensureMxSessionIDIsMutable();
                                ((T) this.mxSessionID_).e(jU);
                            } else if (iF == 42) {
                                int iK = abstractC4892i.k(abstractC4892i.x());
                                ensureMxSessionIDIsMutable();
                                while (abstractC4892i.e() > 0) {
                                    ((T) this.mxSessionID_).e(abstractC4892i.u());
                                }
                                abstractC4892i.j(iK);
                            } else if (iF == 48) {
                                this.audioSessionID_ = abstractC4892i.G();
                                this.bitField0_ |= 16;
                            } else if (iF != 58) {
                                if (!super.parseUnknownField(abstractC4892i, c4919x, iF)) {
                                }
                            } else {
                                this.iconURL_ = abstractC4892i.m();
                                this.bitField0_ |= 32;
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

    public /* synthetic */ NowPlayingPlayerProtobuf(Builder builder) {
        this((I.b<?>) builder);
    }

    public static NowPlayingPlayerProtobuf getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final C4908q.b getDescriptor() {
        return MRNowPlayingPlayerPathProto.internal_static_NowPlayingPlayerProtobuf_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static NowPlayingPlayerProtobuf parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (NowPlayingPlayerProtobuf) I.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static NowPlayingPlayerProtobuf parseFrom(ByteBuffer byteBuffer) throws L {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InterfaceC4912s0<NowPlayingPlayerProtobuf> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC4876a
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof NowPlayingPlayerProtobuf)) {
            return super.equals(obj);
        }
        NowPlayingPlayerProtobuf nowPlayingPlayerProtobuf = (NowPlayingPlayerProtobuf) obj;
        if (hasIdentifier() != nowPlayingPlayerProtobuf.hasIdentifier()) {
            return false;
        }
        if ((hasIdentifier() && !getIdentifier().equals(nowPlayingPlayerProtobuf.getIdentifier())) || hasDisplayName() != nowPlayingPlayerProtobuf.hasDisplayName()) {
            return false;
        }
        if ((hasDisplayName() && !getDisplayName().equals(nowPlayingPlayerProtobuf.getDisplayName())) || hasAudioSessionType() != nowPlayingPlayerProtobuf.hasAudioSessionType()) {
            return false;
        }
        if ((hasAudioSessionType() && this.audioSessionType_ != nowPlayingPlayerProtobuf.audioSessionType_) || !getMxSessionIDList().equals(nowPlayingPlayerProtobuf.getMxSessionIDList()) || hasAudioSessionID() != nowPlayingPlayerProtobuf.hasAudioSessionID()) {
            return false;
        }
        if ((!hasAudioSessionID() || getAudioSessionID() == nowPlayingPlayerProtobuf.getAudioSessionID()) && hasIconURL() == nowPlayingPlayerProtobuf.hasIconURL()) {
            return (!hasIconURL() || getIconURL().equals(nowPlayingPlayerProtobuf.getIconURL())) && getUnknownFields().equals(nowPlayingPlayerProtobuf.getUnknownFields());
        }
        return false;
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobufOrBuilder
    public int getAudioSessionID() {
        return this.audioSessionID_;
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobufOrBuilder
    public AudioSessionType getAudioSessionType() {
        AudioSessionType audioSessionTypeForNumber = AudioSessionType.forNumber(this.audioSessionType_);
        return audioSessionTypeForNumber == null ? AudioSessionType.Default : audioSessionTypeForNumber;
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobufOrBuilder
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

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobufOrBuilder
    public AbstractC4890h getDisplayNameBytes() {
        Object obj = this.displayName_;
        if (!(obj instanceof String)) {
            return (AbstractC4890h) obj;
        }
        AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
        this.displayName_ = c0647hG;
        return c0647hG;
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobufOrBuilder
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

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobufOrBuilder
    public AbstractC4890h getIconURLBytes() {
        Object obj = this.iconURL_;
        if (!(obj instanceof String)) {
            return (AbstractC4890h) obj;
        }
        AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
        this.iconURL_ = c0647hG;
        return c0647hG;
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobufOrBuilder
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

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobufOrBuilder
    public AbstractC4890h getIdentifierBytes() {
        Object obj = this.identifier_;
        if (!(obj instanceof String)) {
            return (AbstractC4890h) obj;
        }
        AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
        this.identifier_ = c0647hG;
        return c0647hG;
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobufOrBuilder
    public long getMxSessionID(int i10) {
        return ((T) this.mxSessionID_).g(i10);
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobufOrBuilder
    public int getMxSessionIDCount() {
        return this.mxSessionID_.size();
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobufOrBuilder
    public List<Long> getMxSessionIDList() {
        return this.mxSessionID_;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
    public InterfaceC4912s0<NowPlayingPlayerProtobuf> getParserForType() {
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
            iComputeStringSize += I.computeStringSize(2, this.displayName_);
        }
        if ((this.bitField0_ & 4) != 0) {
            iComputeStringSize += AbstractC4896k.f(4, this.audioSessionType_);
        }
        int iU = 0;
        for (int i11 = 0; i11 < this.mxSessionID_.size(); i11++) {
            iU += AbstractC4896k.u(((T) this.mxSessionID_).g(i11));
        }
        int size = getMxSessionIDList().size() + iComputeStringSize + iU;
        if ((this.bitField0_ & 8) != 0) {
            size += AbstractC4896k.r(6, this.audioSessionID_);
        }
        if ((this.bitField0_ & 16) != 0) {
            size += I.computeStringSize(7, this.iconURL_);
        }
        int serializedSize = getUnknownFields().getSerializedSize() + size;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final M0 getUnknownFields() {
        return this.unknownFields;
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobufOrBuilder
    public boolean hasAudioSessionID() {
        return (this.bitField0_ & 8) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobufOrBuilder
    public boolean hasAudioSessionType() {
        return (this.bitField0_ & 4) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobufOrBuilder
    public boolean hasDisplayName() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobufOrBuilder
    public boolean hasIconURL() {
        return (this.bitField0_ & 16) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobufOrBuilder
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
        if (hasDisplayName()) {
            iHashCode = b.a(iHashCode, 37, 2, 53) + getDisplayName().hashCode();
        }
        if (hasAudioSessionType()) {
            iHashCode = b.a(iHashCode, 37, 4, 53) + this.audioSessionType_;
        }
        if (getMxSessionIDCount() > 0) {
            iHashCode = b.a(iHashCode, 37, 5, 53) + getMxSessionIDList().hashCode();
        }
        if (hasAudioSessionID()) {
            iHashCode = b.a(iHashCode, 37, 6, 53) + getAudioSessionID();
        }
        if (hasIconURL()) {
            iHashCode = b.a(iHashCode, 37, 7, 53) + getIconURL().hashCode();
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.I
    public I.f internalGetFieldAccessorTable() {
        I.f fVar = MRNowPlayingPlayerPathProto.internal_static_NowPlayingPlayerProtobuf_fieldAccessorTable;
        fVar.c(NowPlayingPlayerProtobuf.class, Builder.class);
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
        return new NowPlayingPlayerProtobuf();
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public void writeTo(AbstractC4896k abstractC4896k) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            I.writeString(abstractC4896k, 1, this.identifier_);
        }
        if ((this.bitField0_ & 2) != 0) {
            I.writeString(abstractC4896k, 2, this.displayName_);
        }
        if ((this.bitField0_ & 4) != 0) {
            abstractC4896k.H(4, this.audioSessionType_);
        }
        for (int i10 = 0; i10 < this.mxSessionID_.size(); i10++) {
            abstractC4896k.T(5, ((T) this.mxSessionID_).g(i10));
        }
        if ((this.bitField0_ & 8) != 0) {
            abstractC4896k.R(6, this.audioSessionID_);
        }
        if ((this.bitField0_ & 16) != 0) {
            I.writeString(abstractC4896k, 7, this.iconURL_);
        }
        getUnknownFields().writeTo(abstractC4896k);
    }

    private NowPlayingPlayerProtobuf(I.b<?> bVar) {
        super(bVar);
        this.identifier_ = "";
        this.displayName_ = "";
        this.audioSessionType_ = 0;
        this.audioSessionID_ = 0;
        this.iconURL_ = "";
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(NowPlayingPlayerProtobuf nowPlayingPlayerProtobuf) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(nowPlayingPlayerProtobuf);
    }

    public static NowPlayingPlayerProtobuf parseFrom(ByteBuffer byteBuffer, C4919x c4919x) throws L {
        return PARSER.parseFrom(byteBuffer, c4919x);
    }

    public static NowPlayingPlayerProtobuf parseDelimitedFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (NowPlayingPlayerProtobuf) I.parseDelimitedWithIOException(PARSER, inputStream, c4919x);
    }

    public static NowPlayingPlayerProtobuf parseFrom(AbstractC4890h abstractC4890h) throws L {
        return PARSER.parseFrom(abstractC4890h);
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public NowPlayingPlayerProtobuf getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder toBuilder() {
        int i10 = 0;
        return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
    }

    public static NowPlayingPlayerProtobuf parseFrom(AbstractC4890h abstractC4890h, C4919x c4919x) throws L {
        return PARSER.parseFrom(abstractC4890h, c4919x);
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static NowPlayingPlayerProtobuf parseFrom(byte[] bArr) throws L {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.I
    public Builder newBuilderForType(I.c cVar) {
        return new Builder(cVar, 0);
    }

    public static NowPlayingPlayerProtobuf parseFrom(byte[] bArr, C4919x c4919x) throws L {
        return PARSER.parseFrom(bArr, c4919x);
    }

    public static NowPlayingPlayerProtobuf parseFrom(InputStream inputStream) throws IOException {
        return (NowPlayingPlayerProtobuf) I.parseWithIOException(PARSER, inputStream);
    }

    private NowPlayingPlayerProtobuf() {
        this.identifier_ = "";
        this.displayName_ = "";
        this.audioSessionType_ = 0;
        this.audioSessionID_ = 0;
        this.iconURL_ = "";
        this.memoizedIsInitialized = (byte) -1;
        this.identifier_ = "";
        this.displayName_ = "";
        this.audioSessionType_ = 0;
        this.mxSessionID_ = I.emptyLongList();
        this.iconURL_ = "";
    }

    public static NowPlayingPlayerProtobuf parseFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (NowPlayingPlayerProtobuf) I.parseWithIOException(PARSER, inputStream, c4919x);
    }

    public static NowPlayingPlayerProtobuf parseFrom(AbstractC4892i abstractC4892i) throws IOException {
        return (NowPlayingPlayerProtobuf) I.parseWithIOException(PARSER, abstractC4892i);
    }

    public static NowPlayingPlayerProtobuf parseFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
        return (NowPlayingPlayerProtobuf) I.parseWithIOException(PARSER, abstractC4892i, c4919x);
    }
}
