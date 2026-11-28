package com.apple.android.music.remoteclient.generated;

import com.google.protobuf.AbstractC17945I;
import com.google.protobuf.AbstractC17975a;
import com.google.protobuf.AbstractC17977b;
import com.google.protobuf.AbstractC17979c;
import com.google.protobuf.AbstractC17981d;
import com.google.protobuf.AbstractC17989h;
import com.google.protobuf.AbstractC17991i;
import com.google.protobuf.AbstractC17995k;
import com.google.protobuf.C17949K;
import com.google.protobuf.C17950K0;
import com.google.protobuf.C17951L;
import com.google.protobuf.C17954M0;
import com.google.protobuf.C17966T;
import com.google.protobuf.C18007q;
import com.google.protobuf.C18021x;
import com.google.protobuf.InterfaceC17982d0;
import com.google.protobuf.InterfaceC18012s0;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;
import p155H4.C1894b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class NowPlayingPlayerProtobuf extends AbstractC17945I implements NowPlayingPlayerProtobufOrBuilder {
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
    private C17949K.i mxSessionID_;
    private static final NowPlayingPlayerProtobuf DEFAULT_INSTANCE = new NowPlayingPlayerProtobuf();

    @Deprecated
    public static final InterfaceC18012s0<NowPlayingPlayerProtobuf> PARSER = new AbstractC17979c<NowPlayingPlayerProtobuf>() { // from class: com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.1
        @Override // com.google.protobuf.InterfaceC18012s0
        public NowPlayingPlayerProtobuf parsePartialFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws C17951L {
            Builder builderNewBuilder = NowPlayingPlayerProtobuf.newBuilder();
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
    public enum AudioSessionType implements C17949K.c {
        Default(0),
        LongForm(1),
        Independent(2);

        public static final int Default_VALUE = 0;
        public static final int Independent_VALUE = 2;
        public static final int LongForm_VALUE = 1;
        private final int value;
        private static final C17949K.d<AudioSessionType> internalValueMap = new C17949K.d<AudioSessionType>() { // from class: com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.AudioSessionType.1
            /* JADX INFO: renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public AudioSessionType m32398findValueByNumber(int i10) {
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

        public static final C18007q.e getDescriptor() {
            return NowPlayingPlayerProtobuf.getDescriptor().m23947r().get(0);
        }

        public static C17949K.d<AudioSessionType> internalGetValueMap() {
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
        public static AudioSessionType valueOf(int i10) {
            return forNumber(i10);
        }

        public static AudioSessionType valueOf(C18007q.f fVar) {
            if (fVar.f57912d == getDescriptor()) {
                return VALUES[fVar.f57909a];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class Builder extends AbstractC17945I.b<Builder> implements NowPlayingPlayerProtobufOrBuilder {
        private int audioSessionID_;
        private int audioSessionType_;
        private int bitField0_;
        private Object displayName_;
        private Object iconURL_;
        private Object identifier_;
        private C17949K.i mxSessionID_;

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
                ((AbstractC17981d) this.mxSessionID_).f57326a = false;
                this.bitField0_ = i10 & (-9);
            }
            nowPlayingPlayerProtobuf.mxSessionID_ = this.mxSessionID_;
        }

        private void ensureMxSessionIDIsMutable() {
            if ((this.bitField0_ & 8) == 0) {
                this.mxSessionID_ = AbstractC17945I.mutableCopy(this.mxSessionID_);
                this.bitField0_ |= 8;
            }
        }

        public static final C18007q.b getDescriptor() {
            return MRNowPlayingPlayerPathProto.internal_static_NowPlayingPlayerProtobuf_descriptor;
        }

        public Builder addAllMxSessionID(Iterable<? extends Long> iterable) {
            ensureMxSessionIDIsMutable();
            AbstractC17977b.a.addAll((Iterable) iterable, (List) this.mxSessionID_);
            onChanged();
            return this;
        }

        public Builder addMxSessionID(long j10) {
            ensureMxSessionIDIsMutable();
            ((C17966T) this.mxSessionID_).m23399e(j10);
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
            this.mxSessionID_ = AbstractC17945I.emptyLongList();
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

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public C18007q.b getDescriptorForType() {
            return MRNowPlayingPlayerPathProto.internal_static_NowPlayingPlayerProtobuf_descriptor;
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobufOrBuilder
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

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobufOrBuilder
        public AbstractC17989h getDisplayNameBytes() {
            Object obj = this.displayName_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.displayName_ = hVarM23436g;
            return hVarM23436g;
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobufOrBuilder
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

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobufOrBuilder
        public AbstractC17989h getIconURLBytes() {
            Object obj = this.iconURL_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.iconURL_ = hVarM23436g;
            return hVarM23436g;
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobufOrBuilder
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

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobufOrBuilder
        public AbstractC17989h getIdentifierBytes() {
            Object obj = this.identifier_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.identifier_ = hVarM23436g;
            return hVarM23436g;
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobufOrBuilder
        public long getMxSessionID(int i10) {
            return ((C17966T) this.mxSessionID_).m23401g(i10);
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

        @Override // com.google.protobuf.AbstractC17945I.b
        public AbstractC17945I.f internalGetFieldAccessorTable() {
            AbstractC17945I.f fVar = MRNowPlayingPlayerPathProto.internal_static_NowPlayingPlayerProtobuf_fieldAccessorTable;
            fVar.m23256c(NowPlayingPlayerProtobuf.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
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

        public Builder setDisplayNameBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.displayName_ = abstractC17989h;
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

        public Builder setIconURLBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.iconURL_ = abstractC17989h;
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

        public Builder setIdentifierBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.identifier_ = abstractC17989h;
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        public Builder setMxSessionID(int i10, long j10) {
            ensureMxSessionIDIsMutable();
            C17966T c17966t = (C17966T) this.mxSessionID_;
            c17966t.m23429d();
            c17966t.m23400f(i10);
            long[] jArr = c17966t.f57298b;
            long j11 = jArr[i10];
            jArr[i10] = j10;
            onChanged();
            return this;
        }

        public /* synthetic */ Builder(AbstractC17945I.c cVar, int i10) {
            this(cVar);
        }

        private Builder() {
            this.identifier_ = "";
            this.displayName_ = "";
            this.audioSessionType_ = 0;
            this.mxSessionID_ = AbstractC17945I.emptyLongList();
            this.iconURL_ = "";
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
        public Builder addRepeatedField(C18007q.g gVar, Object obj) {
            return (Builder) super.addRepeatedField(gVar, obj);
        }

        @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
        public NowPlayingPlayerProtobuf build() {
            NowPlayingPlayerProtobuf nowPlayingPlayerProtobufBuildPartial = buildPartial();
            if (nowPlayingPlayerProtobufBuildPartial.isInitialized()) {
                return nowPlayingPlayerProtobufBuildPartial;
            }
            throw AbstractC17975a.a.newUninitializedMessageException((InterfaceC17982d0) nowPlayingPlayerProtobufBuildPartial);
        }

        @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
        public NowPlayingPlayerProtobuf buildPartial() {
            NowPlayingPlayerProtobuf nowPlayingPlayerProtobuf = new NowPlayingPlayerProtobuf(this);
            buildPartialRepeatedFields(nowPlayingPlayerProtobuf);
            if (this.bitField0_ != 0) {
                buildPartial0(nowPlayingPlayerProtobuf);
            }
            onBuilt();
            return nowPlayingPlayerProtobuf;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
        public Builder clearField(C18007q.g gVar) {
            return (Builder) super.clearField(gVar);
        }

        @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public NowPlayingPlayerProtobuf getDefaultInstanceForType() {
            return NowPlayingPlayerProtobuf.getDefaultInstance();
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
            this.displayName_ = "";
            this.audioSessionType_ = 0;
            this.mxSessionID_ = AbstractC17945I.emptyLongList();
            this.audioSessionID_ = 0;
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
            if (interfaceC17982d0 instanceof NowPlayingPlayerProtobuf) {
                return mergeFrom((NowPlayingPlayerProtobuf) interfaceC17982d0);
            }
            super.mergeFrom(interfaceC17982d0);
            return this;
        }

        private Builder(AbstractC17945I.c cVar) {
            super(cVar);
            this.identifier_ = "";
            this.displayName_ = "";
            this.audioSessionType_ = 0;
            this.mxSessionID_ = AbstractC17945I.emptyLongList();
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
            mo32335mergeUnknownFields(nowPlayingPlayerProtobuf.getUnknownFields());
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
                            } else if (iMo23461F == 18) {
                                this.displayName_ = abstractC17991i.mo23473m();
                                this.bitField0_ |= 2;
                            } else if (iMo23461F == 32) {
                                int iMo23475o = abstractC17991i.mo23475o();
                                if (AudioSessionType.forNumber(iMo23475o) == null) {
                                    mergeUnknownVarintField(4, iMo23475o);
                                } else {
                                    this.audioSessionType_ = iMo23475o;
                                    this.bitField0_ |= 4;
                                }
                            } else if (iMo23461F == 40) {
                                long jMo23481u = abstractC17991i.mo23481u();
                                ensureMxSessionIDIsMutable();
                                ((C17966T) this.mxSessionID_).m23399e(jMo23481u);
                            } else if (iMo23461F == 42) {
                                int iMo23471k = abstractC17991i.mo23471k(abstractC17991i.mo23484x());
                                ensureMxSessionIDIsMutable();
                                while (abstractC17991i.mo23467e() > 0) {
                                    ((C17966T) this.mxSessionID_).m23399e(abstractC17991i.mo23481u());
                                }
                                abstractC17991i.mo23470j(iMo23471k);
                            } else if (iMo23461F == 48) {
                                this.audioSessionID_ = abstractC17991i.mo23462G();
                                this.bitField0_ |= 16;
                            } else if (iMo23461F != 58) {
                                if (!super.parseUnknownField(abstractC17991i, c18021x, iMo23461F)) {
                                }
                            } else {
                                this.iconURL_ = abstractC17991i.mo23473m();
                                this.bitField0_ |= 32;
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

    public /* synthetic */ NowPlayingPlayerProtobuf(Builder builder) {
        this((AbstractC17945I.b<?>) builder);
    }

    public static NowPlayingPlayerProtobuf getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final C18007q.b getDescriptor() {
        return MRNowPlayingPlayerPathProto.internal_static_NowPlayingPlayerProtobuf_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static NowPlayingPlayerProtobuf parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (NowPlayingPlayerProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static NowPlayingPlayerProtobuf parseFrom(ByteBuffer byteBuffer) throws C17951L {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InterfaceC18012s0<NowPlayingPlayerProtobuf> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC17975a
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
        AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
        abstractC17989h.getClass();
        String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
        if (abstractC17989h.mo23444r()) {
            this.displayName_ = strM23438B;
        }
        return strM23438B;
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobufOrBuilder
    public AbstractC17989h getDisplayNameBytes() {
        Object obj = this.displayName_;
        if (!(obj instanceof String)) {
            return (AbstractC17989h) obj;
        }
        AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
        this.displayName_ = hVarM23436g;
        return hVarM23436g;
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobufOrBuilder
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

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobufOrBuilder
    public AbstractC17989h getIconURLBytes() {
        Object obj = this.iconURL_;
        if (!(obj instanceof String)) {
            return (AbstractC17989h) obj;
        }
        AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
        this.iconURL_ = hVarM23436g;
        return hVarM23436g;
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobufOrBuilder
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

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobufOrBuilder
    public AbstractC17989h getIdentifierBytes() {
        Object obj = this.identifier_;
        if (!(obj instanceof String)) {
            return (AbstractC17989h) obj;
        }
        AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
        this.identifier_ = hVarM23436g;
        return hVarM23436g;
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobufOrBuilder
    public long getMxSessionID(int i10) {
        return ((C17966T) this.mxSessionID_).m23401g(i10);
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobufOrBuilder
    public int getMxSessionIDCount() {
        return this.mxSessionID_.size();
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobufOrBuilder
    public List<Long> getMxSessionIDList() {
        return this.mxSessionID_;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17988g0
    public InterfaceC18012s0<NowPlayingPlayerProtobuf> getParserForType() {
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
            iComputeStringSize += AbstractC17945I.computeStringSize(2, this.displayName_);
        }
        if ((this.bitField0_ & 4) != 0) {
            iComputeStringSize += AbstractC17995k.m23563f(4, this.audioSessionType_);
        }
        int iM23578u = 0;
        for (int i11 = 0; i11 < this.mxSessionID_.size(); i11++) {
            iM23578u += AbstractC17995k.m23578u(((C17966T) this.mxSessionID_).m23401g(i11));
        }
        int size = getMxSessionIDList().size() + iComputeStringSize + iM23578u;
        if ((this.bitField0_ & 8) != 0) {
            size += AbstractC17995k.m23575r(6, this.audioSessionID_);
        }
        if ((this.bitField0_ & 16) != 0) {
            size += AbstractC17945I.computeStringSize(7, this.iconURL_);
        }
        int serializedSize = getUnknownFields().getSerializedSize() + size;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final C17954M0 getUnknownFields() {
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
        if (hasDisplayName()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 2, 53) + getDisplayName().hashCode();
        }
        if (hasAudioSessionType()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 4, 53) + this.audioSessionType_;
        }
        if (getMxSessionIDCount() > 0) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 5, 53) + getMxSessionIDList().hashCode();
        }
        if (hasAudioSessionID()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 6, 53) + getAudioSessionID();
        }
        if (hasIconURL()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 7, 53) + getIconURL().hashCode();
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.AbstractC17945I
    public AbstractC17945I.f internalGetFieldAccessorTable() {
        AbstractC17945I.f fVar = MRNowPlayingPlayerPathProto.internal_static_NowPlayingPlayerProtobuf_fieldAccessorTable;
        fVar.m23256c(NowPlayingPlayerProtobuf.class, Builder.class);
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
        return new NowPlayingPlayerProtobuf();
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
    public void writeTo(AbstractC17995k abstractC17995k) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            AbstractC17945I.writeString(abstractC17995k, 1, this.identifier_);
        }
        if ((this.bitField0_ & 2) != 0) {
            AbstractC17945I.writeString(abstractC17995k, 2, this.displayName_);
        }
        if ((this.bitField0_ & 4) != 0) {
            abstractC17995k.mo23586H(4, this.audioSessionType_);
        }
        for (int i10 = 0; i10 < this.mxSessionID_.size(); i10++) {
            abstractC17995k.mo23598T(5, ((C17966T) this.mxSessionID_).m23401g(i10));
        }
        if ((this.bitField0_ & 8) != 0) {
            abstractC17995k.mo23596R(6, this.audioSessionID_);
        }
        if ((this.bitField0_ & 16) != 0) {
            AbstractC17945I.writeString(abstractC17995k, 7, this.iconURL_);
        }
        getUnknownFields().writeTo(abstractC17995k);
    }

    private NowPlayingPlayerProtobuf(AbstractC17945I.b<?> bVar) {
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

    public static NowPlayingPlayerProtobuf parseFrom(ByteBuffer byteBuffer, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(byteBuffer, c18021x);
    }

    public static NowPlayingPlayerProtobuf parseDelimitedFrom(InputStream inputStream, C18021x c18021x) throws IOException {
        return (NowPlayingPlayerProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream, c18021x);
    }

    public static NowPlayingPlayerProtobuf parseFrom(AbstractC17989h abstractC17989h) throws C17951L {
        return PARSER.parseFrom(abstractC17989h);
    }

    @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public NowPlayingPlayerProtobuf getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
    public Builder toBuilder() {
        int i10 = 0;
        return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
    }

    public static NowPlayingPlayerProtobuf parseFrom(AbstractC17989h abstractC17989h, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(abstractC17989h, c18021x);
    }

    @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static NowPlayingPlayerProtobuf parseFrom(byte[] bArr) throws C17951L {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.AbstractC17945I
    public Builder newBuilderForType(AbstractC17945I.c cVar) {
        return new Builder(cVar, 0);
    }

    public static NowPlayingPlayerProtobuf parseFrom(byte[] bArr, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(bArr, c18021x);
    }

    public static NowPlayingPlayerProtobuf parseFrom(InputStream inputStream) throws IOException {
        return (NowPlayingPlayerProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream);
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
        this.mxSessionID_ = AbstractC17945I.emptyLongList();
        this.iconURL_ = "";
    }

    public static NowPlayingPlayerProtobuf parseFrom(InputStream inputStream, C18021x c18021x) throws IOException {
        return (NowPlayingPlayerProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream, c18021x);
    }

    public static NowPlayingPlayerProtobuf parseFrom(AbstractC17991i abstractC17991i) throws IOException {
        return (NowPlayingPlayerProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i);
    }

    public static NowPlayingPlayerProtobuf parseFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws IOException {
        return (NowPlayingPlayerProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i, c18021x);
    }
}
