package com.apple.android.music.remoteclient.generated;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class NowPlayingPlayerProtobuf extends com.google.protobuf.I implements com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobufOrBuilder {
    public static final int AUDIOSESSIONID_FIELD_NUMBER = 6;
    public static final int AUDIOSESSIONTYPE_FIELD_NUMBER = 4;
    private static final com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf DEFAULT_INSTANCE = null;
    public static final int DISPLAYNAME_FIELD_NUMBER = 2;
    public static final int ICONURL_FIELD_NUMBER = 7;
    public static final int IDENTIFIER_FIELD_NUMBER = 1;
    public static final int MXSESSIONID_FIELD_NUMBER = 5;

    @java.lang.Deprecated
    public static final com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf> PARSER = null;
    private static final long serialVersionUID = 0;
    private int audioSessionID_;
    private int audioSessionType_;
    private int bitField0_;
    private volatile java.lang.Object displayName_;
    private volatile java.lang.Object iconURL_;
    private volatile java.lang.Object identifier_;
    private byte memoizedIsInitialized;
    private com.google.protobuf.K.i mxSessionID_;


    /* JADX INFO: compiled from: MusicApp */
    public static final enum AudioSessionType extends java.lang.Enum<com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.AudioSessionType> implements com.google.protobuf.K.c {
        private static final /* synthetic */ com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.AudioSessionType[] $VALUES = null;
        public static final com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.AudioSessionType Default = null;
        public static final int Default_VALUE = 0;
        public static final com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.AudioSessionType Independent = null;
        public static final int Independent_VALUE = 2;
        public static final com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.AudioSessionType LongForm = null;
        public static final int LongForm_VALUE = 1;
        private static final com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.AudioSessionType[] VALUES = null;
        private static final com.google.protobuf.K.d<com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.AudioSessionType> internalValueMap = null;
        private final int value;


        private static /* synthetic */ com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.AudioSessionType[] $values() {
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf$AudioSessionType r0 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.AudioSessionType.Default
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf$AudioSessionType r1 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.AudioSessionType.LongForm
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf$AudioSessionType r2 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.AudioSessionType.Independent
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf$AudioSessionType[] r0 = new com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.AudioSessionType[]{r0, r1, r2}
                return r0
        }

        static {
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf$AudioSessionType r0 = new com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf$AudioSessionType
                java.lang.String r1 = "Default"
                r2 = 0
                r0.<init>(r1, r2, r2)
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.AudioSessionType.Default = r0
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf$AudioSessionType r0 = new com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf$AudioSessionType
                java.lang.String r1 = "LongForm"
                r2 = 1
                r0.<init>(r1, r2, r2)
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.AudioSessionType.LongForm = r0
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf$AudioSessionType r0 = new com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf$AudioSessionType
                java.lang.String r1 = "Independent"
                r2 = 2
                r0.<init>(r1, r2, r2)
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.AudioSessionType.Independent = r0
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf$AudioSessionType[] r0 = $values()
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.AudioSessionType.$VALUES = r0
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf$AudioSessionType$1 r0 = new com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf$AudioSessionType$1
                r0.<init>()
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.AudioSessionType.internalValueMap = r0
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf$AudioSessionType[] r0 = values()
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.AudioSessionType.VALUES = r0
                return
        }

        private AudioSessionType(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.value = r3
                return
        }

        public static com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.AudioSessionType forNumber(int r1) {
                if (r1 == 0) goto L10
                r0 = 1
                if (r1 == r0) goto Ld
                r0 = 2
                if (r1 == r0) goto La
                r1 = 0
                return r1
            La:
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf$AudioSessionType r1 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.AudioSessionType.Independent
                return r1
            Ld:
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf$AudioSessionType r1 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.AudioSessionType.LongForm
                return r1
            L10:
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf$AudioSessionType r1 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.AudioSessionType.Default
                return r1
        }

        public static final com.google.protobuf.C4908q.e getDescriptor() {
                com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.getDescriptor()
                java.util.List r0 = r0.r()
                r1 = 0
                java.lang.Object r0 = r0.get(r1)
                com.google.protobuf.q$e r0 = (com.google.protobuf.C4908q.e) r0
                return r0
        }

        public static com.google.protobuf.K.d<com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.AudioSessionType> internalGetValueMap() {
                com.google.protobuf.K$d<com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf$AudioSessionType> r0 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.AudioSessionType.internalValueMap
                return r0
        }

        @java.lang.Deprecated
        public static com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.AudioSessionType valueOf(int r0) {
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf$AudioSessionType r0 = forNumber(r0)
                return r0
        }

        public static com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.AudioSessionType valueOf(com.google.protobuf.C4908q.f r2) {
                com.google.protobuf.q$e r0 = r2.f56416d
                com.google.protobuf.q$e r1 = getDescriptor()
                if (r0 != r1) goto Lf
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf$AudioSessionType[] r0 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.AudioSessionType.VALUES
                int r2 = r2.f56413a
                r2 = r0[r2]
                return r2
            Lf:
                java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
                java.lang.String r0 = "EnumValueDescriptor is not for this type."
                r2.<init>(r0)
                throw r2
        }

        public static com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.AudioSessionType valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf$AudioSessionType> r0 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.AudioSessionType.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf$AudioSessionType r1 = (com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.AudioSessionType) r1
                return r1
        }

        public static com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.AudioSessionType[] values() {
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf$AudioSessionType[] r0 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.AudioSessionType.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf$AudioSessionType[] r0 = (com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.AudioSessionType[]) r0
                return r0
        }

        public final com.google.protobuf.C4908q.e getDescriptorForType() {
                r0 = this;
                com.google.protobuf.q$e r0 = getDescriptor()
                return r0
        }

        @Override // com.google.protobuf.K.c
        public final int getNumber() {
                r0 = this;
                int r0 = r0.value
                return r0
        }

        public final com.google.protobuf.C4908q.f getValueDescriptor() {
                r1 = this;
                com.google.protobuf.q$e r0 = getDescriptor()
                java.util.List r0 = r0.q()
                int r1 = r1.ordinal()
                java.lang.Object r1 = r0.get(r1)
                com.google.protobuf.q$f r1 = (com.google.protobuf.C4908q.f) r1
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class Builder extends com.google.protobuf.I.b<com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.Builder> implements com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobufOrBuilder {
        private int audioSessionID_;
        private int audioSessionType_;
        private int bitField0_;
        private java.lang.Object displayName_;
        private java.lang.Object iconURL_;
        private java.lang.Object identifier_;
        private com.google.protobuf.K.i mxSessionID_;

        private Builder() {
                r2 = this;
                r2.<init>()
                java.lang.String r0 = ""
                r2.identifier_ = r0
                r2.displayName_ = r0
                r1 = 0
                r2.audioSessionType_ = r1
                com.google.protobuf.K$i r1 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.access$100()
                r2.mxSessionID_ = r1
                r2.iconURL_ = r0
                return
        }

        public /* synthetic */ Builder(int r1) {
                r0 = this;
                r0.<init>()
                return
        }

        private Builder(com.google.protobuf.I.c r2) {
                r1 = this;
                r1.<init>(r2)
                java.lang.String r2 = ""
                r1.identifier_ = r2
                r1.displayName_ = r2
                r0 = 0
                r1.audioSessionType_ = r0
                com.google.protobuf.K$i r0 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.access$100()
                r1.mxSessionID_ = r0
                r1.iconURL_ = r2
                return
        }

        public /* synthetic */ Builder(com.google.protobuf.I.c r1, int r2) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        private void buildPartial0(com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf r4) {
                r3 = this;
                int r0 = r3.bitField0_
                r1 = r0 & 1
                if (r1 == 0) goto Ld
                java.lang.Object r1 = r3.identifier_
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.k(r4, r1)
                r1 = 1
                goto Le
            Ld:
                r1 = 0
            Le:
                r2 = r0 & 2
                if (r2 == 0) goto L19
                java.lang.Object r2 = r3.displayName_
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.i(r4, r2)
                r1 = r1 | 2
            L19:
                r2 = r0 & 4
                if (r2 == 0) goto L24
                int r2 = r3.audioSessionType_
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.g(r4, r2)
                r1 = r1 | 4
            L24:
                r2 = r0 & 16
                if (r2 == 0) goto L2f
                int r2 = r3.audioSessionID_
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.f(r4, r2)
                r1 = r1 | 8
            L2f:
                r0 = r0 & 32
                if (r0 == 0) goto L3a
                java.lang.Object r3 = r3.iconURL_
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.j(r4, r3)
                r1 = r1 | 16
            L3a:
                int r3 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.a(r4)
                r3 = r3 | r1
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.h(r4, r3)
                return
        }

        private void buildPartialRepeatedFields(com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf r4) {
                r3 = this;
                int r0 = r3.bitField0_
                r1 = r0 & 8
                if (r1 == 0) goto L11
                com.google.protobuf.K$i r1 = r3.mxSessionID_
                com.google.protobuf.d r1 = (com.google.protobuf.AbstractC4882d) r1
                r2 = 0
                r1.f55848a = r2
                r0 = r0 & (-9)
                r3.bitField0_ = r0
            L11:
                com.google.protobuf.K$i r3 = r3.mxSessionID_
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.l(r4, r3)
                return
        }

        private void ensureMxSessionIDIsMutable() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 & 8
                if (r0 != 0) goto L14
                com.google.protobuf.K$i r0 = r1.mxSessionID_
                com.google.protobuf.K$i r0 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.access$200(r0)
                r1.mxSessionID_ = r0
                int r0 = r1.bitField0_
                r0 = r0 | 8
                r1.bitField0_ = r0
            L14:
                return
        }

        public static final com.google.protobuf.C4908q.b getDescriptor() {
                com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.MRNowPlayingPlayerPathProto.internal_static_NowPlayingPlayerProtobuf_descriptor
                return r0
        }

        public com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.Builder addAllMxSessionID(java.lang.Iterable<? extends java.lang.Long> r2) {
                r1 = this;
                r1.ensureMxSessionIDIsMutable()
                com.google.protobuf.K$i r0 = r1.mxSessionID_
                com.google.protobuf.AbstractC4878b.a.addAll(r2, r0)
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.Builder addMxSessionID(long r2) {
                r1 = this;
                r1.ensureMxSessionIDIsMutable()
                com.google.protobuf.K$i r0 = r1.mxSessionID_
                com.google.protobuf.T r0 = (com.google.protobuf.T) r0
                r0.e(r2)
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.Builder addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.addRepeatedField(r1, r2)
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf$Builder r0 = r0.addRepeatedField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf$Builder r0 = r0.addRepeatedField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf build() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf r1 = r1.buildPartial()
                boolean r0 = r1.isInitialized()
                if (r0 == 0) goto Lb
                return r1
            Lb:
                com.google.protobuf.K0 r1 = com.google.protobuf.AbstractC4876a.AbstractC0645a.newUninitializedMessageException(r1)
                throw r1
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 build() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf r0 = r0.build()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 build() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf r0 = r0.build()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf buildPartial() {
                r2 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf r0 = new com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf
                r0.<init>(r2)
                r2.buildPartialRepeatedFields(r0)
                int r1 = r2.bitField0_
                if (r1 == 0) goto Lf
                r2.buildPartial0(r0)
            Lf:
                r2.onBuilt()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 buildPartial() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf r0 = r0.buildPartial()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 buildPartial() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf r0 = r0.buildPartial()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.Builder clear() {
                r3 = this;
                super.clear()
                r0 = 0
                r3.bitField0_ = r0
                java.lang.String r1 = ""
                r3.identifier_ = r1
                r3.displayName_ = r1
                r3.audioSessionType_ = r0
                com.google.protobuf.K$i r2 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.access$000()
                r3.mxSessionID_ = r2
                r3.audioSessionID_ = r0
                r3.iconURL_ = r1
                return r3
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clear */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo26clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clear */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo27clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf$Builder r0 = r0.clear()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.Builder clearAudioSessionID() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 & (-17)
                r1.bitField0_ = r0
                r0 = 0
                r1.audioSessionID_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.Builder clearAudioSessionType() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 & (-5)
                r1.bitField0_ = r0
                r0 = 0
                r1.audioSessionType_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.Builder clearDisplayName() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf r0 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.getDefaultInstance()
                java.lang.String r0 = r0.getDisplayName()
                r1.displayName_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-3)
                r1.bitField0_ = r0
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.Builder clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clearField(r1)
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf$Builder r0 = r0.clearField(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf$Builder r0 = r0.clearField(r1)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.Builder clearIconURL() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf r0 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.getDefaultInstance()
                java.lang.String r0 = r0.getIconURL()
                r1.iconURL_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-33)
                r1.bitField0_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.Builder clearIdentifier() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf r0 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.getDefaultInstance()
                java.lang.String r0 = r0.getIdentifier()
                r1.identifier_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-2)
                r1.bitField0_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.Builder clearMxSessionID() {
                r1 = this;
                com.google.protobuf.K$i r0 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.access$300()
                r1.mxSessionID_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-9)
                r1.bitField0_ = r0
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.Builder clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clearOneof(r1)
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clearOneof */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo28clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.Builder clone() {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clone()
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4878b.a clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo540clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo540clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ java.lang.Object mo29clone() throws java.lang.CloneNotSupportedException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobufOrBuilder
        public int getAudioSessionID() {
                r0 = this;
                int r0 = r0.audioSessionID_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.AudioSessionType getAudioSessionType() {
                r0 = this;
                int r0 = r0.audioSessionType_
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf$AudioSessionType r0 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.AudioSessionType.forNumber(r0)
                if (r0 != 0) goto La
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf$AudioSessionType r0 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.AudioSessionType.Default
            La:
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf r0 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.getDefaultInstance()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf r0 = r0.getDefaultInstanceForType()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf r0 = r0.getDefaultInstanceForType()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public com.google.protobuf.C4908q.b getDescriptorForType() {
                r0 = this;
                com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.MRNowPlayingPlayerPathProto.internal_static_NowPlayingPlayerProtobuf_descriptor
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobufOrBuilder
        public java.lang.String getDisplayName() {
                r2 = this;
                java.lang.Object r0 = r2.displayName_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 != 0) goto L1a
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                r0.getClass()
                java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                java.lang.String r1 = r0.B(r1)
                boolean r0 = r0.r()
                if (r0 == 0) goto L19
                r2.displayName_ = r1
            L19:
                return r1
            L1a:
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getDisplayNameBytes() {
                r2 = this;
                java.lang.Object r0 = r2.displayName_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.displayName_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobufOrBuilder
        public java.lang.String getIconURL() {
                r2 = this;
                java.lang.Object r0 = r2.iconURL_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 != 0) goto L1a
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                r0.getClass()
                java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                java.lang.String r1 = r0.B(r1)
                boolean r0 = r0.r()
                if (r0 == 0) goto L19
                r2.iconURL_ = r1
            L19:
                return r1
            L1a:
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getIconURLBytes() {
                r2 = this;
                java.lang.Object r0 = r2.iconURL_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.iconURL_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobufOrBuilder
        public java.lang.String getIdentifier() {
                r2 = this;
                java.lang.Object r0 = r2.identifier_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 != 0) goto L1a
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                r0.getClass()
                java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                java.lang.String r1 = r0.B(r1)
                boolean r0 = r0.r()
                if (r0 == 0) goto L19
                r2.identifier_ = r1
            L19:
                return r1
            L1a:
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getIdentifierBytes() {
                r2 = this;
                java.lang.Object r0 = r2.identifier_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.identifier_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobufOrBuilder
        public long getMxSessionID(int r1) {
                r0 = this;
                com.google.protobuf.K$i r0 = r0.mxSessionID_
                com.google.protobuf.T r0 = (com.google.protobuf.T) r0
                long r0 = r0.g(r1)
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobufOrBuilder
        public int getMxSessionIDCount() {
                r0 = this;
                com.google.protobuf.K$i r0 = r0.mxSessionID_
                int r0 = r0.size()
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobufOrBuilder
        public java.util.List<java.lang.Long> getMxSessionIDList() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 & 8
                if (r0 == 0) goto Ld
                com.google.protobuf.K$i r1 = r1.mxSessionID_
                java.util.List r1 = java.util.Collections.unmodifiableList(r1)
                return r1
            Ld:
                com.google.protobuf.K$i r1 = r1.mxSessionID_
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobufOrBuilder
        public boolean hasAudioSessionID() {
                r0 = this;
                int r0 = r0.bitField0_
                r0 = r0 & 16
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobufOrBuilder
        public boolean hasAudioSessionType() {
                r0 = this;
                int r0 = r0.bitField0_
                r0 = r0 & 4
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobufOrBuilder
        public boolean hasDisplayName() {
                r0 = this;
                int r0 = r0.bitField0_
                r0 = r0 & 2
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobufOrBuilder
        public boolean hasIconURL() {
                r0 = this;
                int r0 = r0.bitField0_
                r0 = r0 & 32
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobufOrBuilder
        public boolean hasIdentifier() {
                r1 = this;
                int r1 = r1.bitField0_
                r0 = 1
                r1 = r1 & r0
                if (r1 == 0) goto L7
                return r0
            L7:
                r1 = 0
                return r1
        }

        @Override // com.google.protobuf.I.b
        public com.google.protobuf.I.f internalGetFieldAccessorTable() {
                r2 = this;
                com.google.protobuf.I$f r2 = com.apple.android.music.remoteclient.generated.MRNowPlayingPlayerPathProto.internal_static_NowPlayingPlayerProtobuf_fieldAccessorTable
                java.lang.Class<com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf> r0 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.class
                java.lang.Class<com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf$Builder> r1 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.Builder.class
                r2.c(r0, r1)
                return r2
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
                r0 = this;
                r0 = 1
                return r0
        }

        public com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.Builder mergeFrom(com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf r3) {
                r2 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf r0 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.getDefaultInstance()
                if (r3 != r0) goto L7
                return r2
            L7:
                boolean r0 = r3.hasIdentifier()
                if (r0 == 0) goto L1c
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.d(r3)
                r2.identifier_ = r0
                int r0 = r2.bitField0_
                r0 = r0 | 1
                r2.bitField0_ = r0
                r2.onChanged()
            L1c:
                boolean r0 = r3.hasDisplayName()
                if (r0 == 0) goto L31
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.b(r3)
                r2.displayName_ = r0
                int r0 = r2.bitField0_
                r0 = r0 | 2
                r2.bitField0_ = r0
                r2.onChanged()
            L31:
                boolean r0 = r3.hasAudioSessionType()
                if (r0 == 0) goto L3e
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf$AudioSessionType r0 = r3.getAudioSessionType()
                r2.setAudioSessionType(r0)
            L3e:
                com.google.protobuf.K$i r0 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.e(r3)
                boolean r0 = r0.isEmpty()
                if (r0 != 0) goto L6c
                com.google.protobuf.K$i r0 = r2.mxSessionID_
                boolean r0 = r0.isEmpty()
                if (r0 == 0) goto L5d
                com.google.protobuf.K$i r0 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.e(r3)
                r2.mxSessionID_ = r0
                int r0 = r2.bitField0_
                r0 = r0 & (-9)
                r2.bitField0_ = r0
                goto L69
            L5d:
                r2.ensureMxSessionIDIsMutable()
                com.google.protobuf.K$i r0 = r2.mxSessionID_
                com.google.protobuf.K$i r1 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.e(r3)
                r0.addAll(r1)
            L69:
                r2.onChanged()
            L6c:
                boolean r0 = r3.hasAudioSessionID()
                if (r0 == 0) goto L79
                int r0 = r3.getAudioSessionID()
                r2.setAudioSessionID(r0)
            L79:
                boolean r0 = r3.hasIconURL()
                if (r0 == 0) goto L8e
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.c(r3)
                r2.iconURL_ = r0
                int r0 = r2.bitField0_
                r0 = r0 | 32
                r2.bitField0_ = r0
                r2.onChanged()
            L8e:
                com.google.protobuf.M0 r3 = r3.getUnknownFields()
                r2.mergeUnknownFields(r3)
                r2.onChanged()
                return r2
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.Builder mergeFrom(com.google.protobuf.InterfaceC4883d0 r2) {
                r1 = this;
                boolean r0 = r2 instanceof com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf
                if (r0 == 0) goto Lb
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf r2 = (com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf) r2
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf$Builder r1 = r1.mergeFrom(r2)
                return r1
            Lb:
                super.mergeFrom(r2)
                return r1
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.Builder mergeFrom(com.google.protobuf.AbstractC4892i r6, com.google.protobuf.C4919x r7) throws java.io.IOException {
                r5 = this;
                r7.getClass()
                r0 = 0
            L4:
                if (r0 != 0) goto Lbd
                int r1 = r6.F()     // Catch: java.lang.Throwable -> L31 com.google.protobuf.L -> L34
                r2 = 1
                if (r1 == 0) goto L2f
                r3 = 10
                if (r1 == r3) goto La7
                r3 = 18
                if (r1 == r3) goto L99
                r3 = 32
                if (r1 == r3) goto L80
                r4 = 40
                if (r1 == r4) goto L71
                r4 = 42
                if (r1 == r4) goto L50
                r4 = 48
                if (r1 == r4) goto L43
                r4 = 58
                if (r1 == r4) goto L37
                boolean r1 = super.parseUnknownField(r6, r7, r1)     // Catch: java.lang.Throwable -> L31 com.google.protobuf.L -> L34
                if (r1 != 0) goto L4
            L2f:
                r0 = r2
                goto L4
            L31:
                r6 = move-exception
                goto Lb9
            L34:
                r6 = move-exception
                goto Lb4
            L37:
                com.google.protobuf.h$h r1 = r6.m()     // Catch: java.lang.Throwable -> L31 com.google.protobuf.L -> L34
                r5.iconURL_ = r1     // Catch: java.lang.Throwable -> L31 com.google.protobuf.L -> L34
                int r1 = r5.bitField0_     // Catch: java.lang.Throwable -> L31 com.google.protobuf.L -> L34
                r1 = r1 | r3
                r5.bitField0_ = r1     // Catch: java.lang.Throwable -> L31 com.google.protobuf.L -> L34
                goto L4
            L43:
                int r1 = r6.G()     // Catch: java.lang.Throwable -> L31 com.google.protobuf.L -> L34
                r5.audioSessionID_ = r1     // Catch: java.lang.Throwable -> L31 com.google.protobuf.L -> L34
                int r1 = r5.bitField0_     // Catch: java.lang.Throwable -> L31 com.google.protobuf.L -> L34
                r1 = r1 | 16
                r5.bitField0_ = r1     // Catch: java.lang.Throwable -> L31 com.google.protobuf.L -> L34
                goto L4
            L50:
                int r1 = r6.x()     // Catch: java.lang.Throwable -> L31 com.google.protobuf.L -> L34
                int r1 = r6.k(r1)     // Catch: java.lang.Throwable -> L31 com.google.protobuf.L -> L34
                r5.ensureMxSessionIDIsMutable()     // Catch: java.lang.Throwable -> L31 com.google.protobuf.L -> L34
            L5b:
                int r2 = r6.e()     // Catch: java.lang.Throwable -> L31 com.google.protobuf.L -> L34
                if (r2 <= 0) goto L6d
                com.google.protobuf.K$i r2 = r5.mxSessionID_     // Catch: java.lang.Throwable -> L31 com.google.protobuf.L -> L34
                long r3 = r6.u()     // Catch: java.lang.Throwable -> L31 com.google.protobuf.L -> L34
                com.google.protobuf.T r2 = (com.google.protobuf.T) r2     // Catch: java.lang.Throwable -> L31 com.google.protobuf.L -> L34
                r2.e(r3)     // Catch: java.lang.Throwable -> L31 com.google.protobuf.L -> L34
                goto L5b
            L6d:
                r6.j(r1)     // Catch: java.lang.Throwable -> L31 com.google.protobuf.L -> L34
                goto L4
            L71:
                long r1 = r6.u()     // Catch: java.lang.Throwable -> L31 com.google.protobuf.L -> L34
                r5.ensureMxSessionIDIsMutable()     // Catch: java.lang.Throwable -> L31 com.google.protobuf.L -> L34
                com.google.protobuf.K$i r3 = r5.mxSessionID_     // Catch: java.lang.Throwable -> L31 com.google.protobuf.L -> L34
                com.google.protobuf.T r3 = (com.google.protobuf.T) r3     // Catch: java.lang.Throwable -> L31 com.google.protobuf.L -> L34
                r3.e(r1)     // Catch: java.lang.Throwable -> L31 com.google.protobuf.L -> L34
                goto L4
            L80:
                int r1 = r6.o()     // Catch: java.lang.Throwable -> L31 com.google.protobuf.L -> L34
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf$AudioSessionType r2 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.AudioSessionType.forNumber(r1)     // Catch: java.lang.Throwable -> L31 com.google.protobuf.L -> L34
                r3 = 4
                if (r2 != 0) goto L90
                r5.mergeUnknownVarintField(r3, r1)     // Catch: java.lang.Throwable -> L31 com.google.protobuf.L -> L34
                goto L4
            L90:
                r5.audioSessionType_ = r1     // Catch: java.lang.Throwable -> L31 com.google.protobuf.L -> L34
                int r1 = r5.bitField0_     // Catch: java.lang.Throwable -> L31 com.google.protobuf.L -> L34
                r1 = r1 | r3
                r5.bitField0_ = r1     // Catch: java.lang.Throwable -> L31 com.google.protobuf.L -> L34
                goto L4
            L99:
                com.google.protobuf.h$h r1 = r6.m()     // Catch: java.lang.Throwable -> L31 com.google.protobuf.L -> L34
                r5.displayName_ = r1     // Catch: java.lang.Throwable -> L31 com.google.protobuf.L -> L34
                int r1 = r5.bitField0_     // Catch: java.lang.Throwable -> L31 com.google.protobuf.L -> L34
                r1 = r1 | 2
                r5.bitField0_ = r1     // Catch: java.lang.Throwable -> L31 com.google.protobuf.L -> L34
                goto L4
            La7:
                com.google.protobuf.h$h r1 = r6.m()     // Catch: java.lang.Throwable -> L31 com.google.protobuf.L -> L34
                r5.identifier_ = r1     // Catch: java.lang.Throwable -> L31 com.google.protobuf.L -> L34
                int r1 = r5.bitField0_     // Catch: java.lang.Throwable -> L31 com.google.protobuf.L -> L34
                r1 = r1 | r2
                r5.bitField0_ = r1     // Catch: java.lang.Throwable -> L31 com.google.protobuf.L -> L34
                goto L4
            Lb4:
                java.io.IOException r6 = r6.i()     // Catch: java.lang.Throwable -> L31
                throw r6     // Catch: java.lang.Throwable -> L31
            Lb9:
                r5.onChanged()
                throw r6
            Lbd:
                r5.onChanged()
                return r5
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeFrom(com.google.protobuf.InterfaceC4883d0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf$Builder r0 = r0.mergeFrom(r1)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4878b.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mergeFrom(com.google.protobuf.InterfaceC4883d0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf$Builder r0 = r0.mergeFrom(r1)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public final com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.Builder mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.mergeUnknownFields(r1)
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: mergeUnknownFields */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo30mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.Builder setAudioSessionID(int r1) {
                r0 = this;
                r0.audioSessionID_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 16
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.Builder setAudioSessionType(com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.AudioSessionType r2) {
                r1 = this;
                r2.getClass()
                int r0 = r1.bitField0_
                r0 = r0 | 4
                r1.bitField0_ = r0
                int r2 = r2.getNumber()
                r1.audioSessionType_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.Builder setDisplayName(java.lang.String r1) {
                r0 = this;
                r1.getClass()
                r0.displayName_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 2
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.Builder setDisplayNameBytes(com.google.protobuf.AbstractC4890h r1) {
                r0 = this;
                r1.getClass()
                r0.displayName_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 2
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.Builder setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setField(r1, r2)
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf$Builder r0 = r0.setField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf$Builder r0 = r0.setField(r1, r2)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.Builder setIconURL(java.lang.String r1) {
                r0 = this;
                r1.getClass()
                r0.iconURL_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 32
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.Builder setIconURLBytes(com.google.protobuf.AbstractC4890h r1) {
                r0 = this;
                r1.getClass()
                r0.iconURL_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 32
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.Builder setIdentifier(java.lang.String r1) {
                r0 = this;
                r1.getClass()
                r0.identifier_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 1
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.Builder setIdentifierBytes(com.google.protobuf.AbstractC4890h r1) {
                r0 = this;
                r1.getClass()
                r0.identifier_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 1
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.Builder setMxSessionID(int r4, long r5) {
                r3 = this;
                r3.ensureMxSessionIDIsMutable()
                com.google.protobuf.K$i r0 = r3.mxSessionID_
                com.google.protobuf.T r0 = (com.google.protobuf.T) r0
                r0.d()
                r0.f(r4)
                long[] r0 = r0.f55820b
                r1 = r0[r4]
                r0[r4] = r5
                r3.onChanged()
                return r3
        }

        @Override // com.google.protobuf.I.b
        public com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.Builder setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setRepeatedField(r1, r2, r3)
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf$Builder r0 = r0.setRepeatedField(r1, r2, r3)
                return r0
        }

        @Override // com.google.protobuf.I.b
        /* JADX INFO: renamed from: setRepeatedField */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo31setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf$Builder r0 = r0.setRepeatedField(r1, r2, r3)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public final com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.Builder setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setUnknownFields(r1)
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf$Builder r0 = r0.setUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf$Builder r0 = r0.setUnknownFields(r1)
                return r0
        }
    }

    static {
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf r0 = new com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf
            r0.<init>()
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.DEFAULT_INSTANCE = r0
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf$1 r0 = new com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf$1
            r0.<init>()
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.PARSER = r0
            return
    }

    private NowPlayingPlayerProtobuf() {
            r3 = this;
            r3.<init>()
            java.lang.String r0 = ""
            r3.identifier_ = r0
            r3.displayName_ = r0
            r1 = 0
            r3.audioSessionType_ = r1
            r3.audioSessionID_ = r1
            r3.iconURL_ = r0
            r2 = -1
            r3.memoizedIsInitialized = r2
            r3.identifier_ = r0
            r3.displayName_ = r0
            r3.audioSessionType_ = r1
            com.google.protobuf.K$i r1 = com.google.protobuf.I.emptyLongList()
            r3.mxSessionID_ = r1
            r3.iconURL_ = r0
            return
    }

    public /* synthetic */ NowPlayingPlayerProtobuf(com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.Builder r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    private NowPlayingPlayerProtobuf(com.google.protobuf.I.b<?> r2) {
            r1 = this;
            r1.<init>(r2)
            java.lang.String r2 = ""
            r1.identifier_ = r2
            r1.displayName_ = r2
            r0 = 0
            r1.audioSessionType_ = r0
            r1.audioSessionID_ = r0
            r1.iconURL_ = r2
            r2 = -1
            r1.memoizedIsInitialized = r2
            return
    }

    public static /* bridge */ /* synthetic */ int a(com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf r0) {
            int r0 = r0.bitField0_
            return r0
    }

    public static /* synthetic */ com.google.protobuf.K.i access$000() {
            com.google.protobuf.K$i r0 = com.google.protobuf.I.emptyLongList()
            return r0
    }

    public static /* synthetic */ com.google.protobuf.K.i access$100() {
            com.google.protobuf.K$i r0 = com.google.protobuf.I.emptyLongList()
            return r0
    }

    public static /* synthetic */ com.google.protobuf.K.i access$200(com.google.protobuf.K.i r0) {
            com.google.protobuf.K$i r0 = com.google.protobuf.I.mutableCopy(r0)
            return r0
    }

    public static /* synthetic */ com.google.protobuf.K.i access$300() {
            com.google.protobuf.K$i r0 = com.google.protobuf.I.emptyLongList()
            return r0
    }

    public static /* bridge */ /* synthetic */ java.lang.Object b(com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf r0) {
            java.lang.Object r0 = r0.displayName_
            return r0
    }

    public static /* bridge */ /* synthetic */ java.lang.Object c(com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf r0) {
            java.lang.Object r0 = r0.iconURL_
            return r0
    }

    public static /* bridge */ /* synthetic */ java.lang.Object d(com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf r0) {
            java.lang.Object r0 = r0.identifier_
            return r0
    }

    public static /* bridge */ /* synthetic */ com.google.protobuf.K.i e(com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf r0) {
            com.google.protobuf.K$i r0 = r0.mxSessionID_
            return r0
    }

    public static /* bridge */ /* synthetic */ void f(com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf r0, int r1) {
            r0.audioSessionID_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void g(com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf r0, int r1) {
            r0.audioSessionType_ = r1
            return
    }

    public static com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf getDefaultInstance() {
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf r0 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.DEFAULT_INSTANCE
            return r0
    }

    public static final com.google.protobuf.C4908q.b getDescriptor() {
            com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.MRNowPlayingPlayerPathProto.internal_static_NowPlayingPlayerProtobuf_descriptor
            return r0
    }

    public static /* bridge */ /* synthetic */ void h(com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf r0, int r1) {
            r0.bitField0_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void i(com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf r0, java.lang.Object r1) {
            r0.displayName_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void j(com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf r0, java.lang.Object r1) {
            r0.iconURL_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void k(com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf r0, java.lang.Object r1) {
            r0.identifier_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void l(com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf r0, com.google.protobuf.K.i r1) {
            r0.mxSessionID_ = r1
            return
    }

    public static com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.Builder newBuilder() {
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf r0 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.DEFAULT_INSTANCE
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf$Builder r0 = r0.toBuilder()
            return r0
    }

    public static com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.Builder newBuilder(com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf r1) {
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf r0 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.DEFAULT_INSTANCE
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf$Builder r0 = r0.toBuilder()
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf$Builder r1 = r0.mergeFrom(r1)
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf parseDelimitedFrom(java.io.InputStream r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf> r0 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseDelimitedWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf r1 = (com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf parseDelimitedFrom(java.io.InputStream r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf> r0 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseDelimitedWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf r1 = (com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf parseFrom(com.google.protobuf.AbstractC4890h r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf> r0 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf r1 = (com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf parseFrom(com.google.protobuf.AbstractC4890h r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf> r0 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf r1 = (com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf parseFrom(com.google.protobuf.AbstractC4892i r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf> r0 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf r1 = (com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf parseFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf> r0 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf r1 = (com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf parseFrom(java.io.InputStream r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf> r0 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf r1 = (com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf parseFrom(java.io.InputStream r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf> r0 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf r1 = (com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf parseFrom(java.nio.ByteBuffer r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf> r0 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf r1 = (com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf parseFrom(java.nio.ByteBuffer r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf> r0 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf r1 = (com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf parseFrom(byte[] r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf> r0 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf r1 = (com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf parseFrom(byte[] r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf> r0 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf r1 = (com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf) r1
            return r1
    }

    public static com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf> parser() {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf> r0 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.PARSER
            return r0
    }

    @Override // com.google.protobuf.AbstractC4876a
    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r5 != r4) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf
            if (r1 != 0) goto Ld
            boolean r4 = super.equals(r5)
            return r4
        Ld:
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf r5 = (com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf) r5
            boolean r1 = r4.hasIdentifier()
            boolean r2 = r5.hasIdentifier()
            r3 = 0
            if (r1 == r2) goto L1b
            return r3
        L1b:
            boolean r1 = r4.hasIdentifier()
            if (r1 == 0) goto L30
            java.lang.String r1 = r4.getIdentifier()
            java.lang.String r2 = r5.getIdentifier()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L30
            return r3
        L30:
            boolean r1 = r4.hasDisplayName()
            boolean r2 = r5.hasDisplayName()
            if (r1 == r2) goto L3b
            return r3
        L3b:
            boolean r1 = r4.hasDisplayName()
            if (r1 == 0) goto L50
            java.lang.String r1 = r4.getDisplayName()
            java.lang.String r2 = r5.getDisplayName()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L50
            return r3
        L50:
            boolean r1 = r4.hasAudioSessionType()
            boolean r2 = r5.hasAudioSessionType()
            if (r1 == r2) goto L5b
            return r3
        L5b:
            boolean r1 = r4.hasAudioSessionType()
            if (r1 == 0) goto L68
            int r1 = r4.audioSessionType_
            int r2 = r5.audioSessionType_
            if (r1 == r2) goto L68
            return r3
        L68:
            java.util.List r1 = r4.getMxSessionIDList()
            java.util.List r2 = r5.getMxSessionIDList()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L77
            return r3
        L77:
            boolean r1 = r4.hasAudioSessionID()
            boolean r2 = r5.hasAudioSessionID()
            if (r1 == r2) goto L82
            return r3
        L82:
            boolean r1 = r4.hasAudioSessionID()
            if (r1 == 0) goto L93
            int r1 = r4.getAudioSessionID()
            int r2 = r5.getAudioSessionID()
            if (r1 == r2) goto L93
            return r3
        L93:
            boolean r1 = r4.hasIconURL()
            boolean r2 = r5.hasIconURL()
            if (r1 == r2) goto L9e
            return r3
        L9e:
            boolean r1 = r4.hasIconURL()
            if (r1 == 0) goto Lb3
            java.lang.String r1 = r4.getIconURL()
            java.lang.String r2 = r5.getIconURL()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto Lb3
            return r3
        Lb3:
            com.google.protobuf.M0 r4 = r4.getUnknownFields()
            com.google.protobuf.M0 r5 = r5.getUnknownFields()
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto Lc2
            return r3
        Lc2:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobufOrBuilder
    public int getAudioSessionID() {
            r0 = this;
            int r0 = r0.audioSessionID_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.AudioSessionType getAudioSessionType() {
            r0 = this;
            int r0 = r0.audioSessionType_
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf$AudioSessionType r0 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.AudioSessionType.forNumber(r0)
            if (r0 != 0) goto La
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf$AudioSessionType r0 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.AudioSessionType.Default
        La:
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf r0 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.DEFAULT_INSTANCE
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf r0 = r0.getDefaultInstanceForType()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf r0 = r0.getDefaultInstanceForType()
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobufOrBuilder
    public java.lang.String getDisplayName() {
            r2 = this;
            java.lang.Object r0 = r2.displayName_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto L9
            java.lang.String r0 = (java.lang.String) r0
            return r0
        L9:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            r0.getClass()
            java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
            java.lang.String r1 = r0.B(r1)
            boolean r0 = r0.r()
            if (r0 == 0) goto L1c
            r2.displayName_ = r1
        L1c:
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getDisplayNameBytes() {
            r2 = this;
            java.lang.Object r0 = r2.displayName_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lf
            java.lang.String r0 = (java.lang.String) r0
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
            r2.displayName_ = r0
            return r0
        Lf:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobufOrBuilder
    public java.lang.String getIconURL() {
            r2 = this;
            java.lang.Object r0 = r2.iconURL_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto L9
            java.lang.String r0 = (java.lang.String) r0
            return r0
        L9:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            r0.getClass()
            java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
            java.lang.String r1 = r0.B(r1)
            boolean r0 = r0.r()
            if (r0 == 0) goto L1c
            r2.iconURL_ = r1
        L1c:
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getIconURLBytes() {
            r2 = this;
            java.lang.Object r0 = r2.iconURL_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lf
            java.lang.String r0 = (java.lang.String) r0
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
            r2.iconURL_ = r0
            return r0
        Lf:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobufOrBuilder
    public java.lang.String getIdentifier() {
            r2 = this;
            java.lang.Object r0 = r2.identifier_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto L9
            java.lang.String r0 = (java.lang.String) r0
            return r0
        L9:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            r0.getClass()
            java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
            java.lang.String r1 = r0.B(r1)
            boolean r0 = r0.r()
            if (r0 == 0) goto L1c
            r2.identifier_ = r1
        L1c:
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getIdentifierBytes() {
            r2 = this;
            java.lang.Object r0 = r2.identifier_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lf
            java.lang.String r0 = (java.lang.String) r0
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
            r2.identifier_ = r0
            return r0
        Lf:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobufOrBuilder
    public long getMxSessionID(int r1) {
            r0 = this;
            com.google.protobuf.K$i r0 = r0.mxSessionID_
            com.google.protobuf.T r0 = (com.google.protobuf.T) r0
            long r0 = r0.g(r1)
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobufOrBuilder
    public int getMxSessionIDCount() {
            r0 = this;
            com.google.protobuf.K$i r0 = r0.mxSessionID_
            int r0 = r0.size()
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobufOrBuilder
    public java.util.List<java.lang.Long> getMxSessionIDList() {
            r0 = this;
            com.google.protobuf.K$i r0 = r0.mxSessionID_
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
    public com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf> getParserForType() {
            r0 = this;
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf> r0 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.PARSER
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public int getSerializedSize() {
            r5 = this;
            int r0 = r5.memoizedSize
            r1 = -1
            if (r0 == r1) goto L6
            return r0
        L6:
            int r0 = r5.bitField0_
            r1 = 1
            r0 = r0 & r1
            r2 = 0
            if (r0 == 0) goto L14
            java.lang.Object r0 = r5.identifier_
            int r0 = com.google.protobuf.I.computeStringSize(r1, r0)
            goto L15
        L14:
            r0 = r2
        L15:
            int r1 = r5.bitField0_
            r3 = 2
            r1 = r1 & r3
            if (r1 == 0) goto L22
            java.lang.Object r1 = r5.displayName_
            int r1 = com.google.protobuf.I.computeStringSize(r3, r1)
            int r0 = r0 + r1
        L22:
            int r1 = r5.bitField0_
            r3 = 4
            r1 = r1 & r3
            if (r1 == 0) goto L2f
            int r1 = r5.audioSessionType_
            int r1 = com.google.protobuf.AbstractC4896k.f(r3, r1)
            int r0 = r0 + r1
        L2f:
            r1 = r2
        L30:
            com.google.protobuf.K$i r3 = r5.mxSessionID_
            int r3 = r3.size()
            if (r2 >= r3) goto L48
            com.google.protobuf.K$i r3 = r5.mxSessionID_
            com.google.protobuf.T r3 = (com.google.protobuf.T) r3
            long r3 = r3.g(r2)
            int r3 = com.google.protobuf.AbstractC4896k.u(r3)
            int r1 = r1 + r3
            int r2 = r2 + 1
            goto L30
        L48:
            int r0 = r0 + r1
            java.util.List r1 = r5.getMxSessionIDList()
            int r1 = r1.size()
            int r1 = r1 + r0
            int r0 = r5.bitField0_
            r0 = r0 & 8
            if (r0 == 0) goto L60
            r0 = 6
            int r2 = r5.audioSessionID_
            int r0 = com.google.protobuf.AbstractC4896k.r(r0, r2)
            int r1 = r1 + r0
        L60:
            int r0 = r5.bitField0_
            r0 = r0 & 16
            if (r0 == 0) goto L6e
            r0 = 7
            java.lang.Object r2 = r5.iconURL_
            int r0 = com.google.protobuf.I.computeStringSize(r0, r2)
            int r1 = r1 + r0
        L6e:
            com.google.protobuf.M0 r0 = r5.getUnknownFields()
            int r0 = r0.getSerializedSize()
            int r0 = r0 + r1
            r5.memoizedSize = r0
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final com.google.protobuf.M0 getUnknownFields() {
            r0 = this;
            com.google.protobuf.M0 r0 = r0.unknownFields
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobufOrBuilder
    public boolean hasAudioSessionID() {
            r0 = this;
            int r0 = r0.bitField0_
            r0 = r0 & 8
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobufOrBuilder
    public boolean hasAudioSessionType() {
            r0 = this;
            int r0 = r0.bitField0_
            r0 = r0 & 4
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobufOrBuilder
    public boolean hasDisplayName() {
            r0 = this;
            int r0 = r0.bitField0_
            r0 = r0 & 2
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobufOrBuilder
    public boolean hasIconURL() {
            r0 = this;
            int r0 = r0.bitField0_
            r0 = r0 & 16
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobufOrBuilder
    public boolean hasIdentifier() {
            r1 = this;
            int r1 = r1.bitField0_
            r0 = 1
            r1 = r1 & r0
            if (r1 == 0) goto L7
            return r0
        L7:
            r1 = 0
            return r1
    }

    @Override // com.google.protobuf.AbstractC4876a
    public int hashCode() {
            r4 = this;
            int r0 = r4.memoizedHashCode
            if (r0 == 0) goto L5
            return r0
        L5:
            com.google.protobuf.q$b r0 = getDescriptor()
            int r0 = r0.hashCode()
            int r0 = r0 + 779
            boolean r1 = r4.hasIdentifier()
            r2 = 53
            if (r1 == 0) goto L27
            r1 = 37
            r3 = 1
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.lang.String r1 = r4.getIdentifier()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L27:
            boolean r1 = r4.hasDisplayName()
            if (r1 == 0) goto L3d
            r1 = 37
            r3 = 2
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.lang.String r1 = r4.getDisplayName()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L3d:
            boolean r1 = r4.hasAudioSessionType()
            if (r1 == 0) goto L4d
            r1 = 37
            r3 = 4
            int r0 = H4.b.a(r0, r1, r3, r2)
            int r1 = r4.audioSessionType_
            int r0 = r0 + r1
        L4d:
            int r1 = r4.getMxSessionIDCount()
            if (r1 <= 0) goto L63
            r1 = 37
            r3 = 5
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.util.List r1 = r4.getMxSessionIDList()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L63:
            boolean r1 = r4.hasAudioSessionID()
            if (r1 == 0) goto L75
            r1 = 37
            r3 = 6
            int r0 = H4.b.a(r0, r1, r3, r2)
            int r1 = r4.getAudioSessionID()
            int r0 = r0 + r1
        L75:
            boolean r1 = r4.hasIconURL()
            if (r1 == 0) goto L8b
            r1 = 37
            r3 = 7
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.lang.String r1 = r4.getIconURL()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L8b:
            int r0 = r0 * 29
            com.google.protobuf.M0 r1 = r4.getUnknownFields()
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            r4.memoizedHashCode = r1
            return r1
    }

    @Override // com.google.protobuf.I
    public com.google.protobuf.I.f internalGetFieldAccessorTable() {
            r2 = this;
            com.google.protobuf.I$f r2 = com.apple.android.music.remoteclient.generated.MRNowPlayingPlayerPathProto.internal_static_NowPlayingPlayerProtobuf_fieldAccessorTable
            java.lang.Class<com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf> r0 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.class
            java.lang.Class<com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf$Builder> r1 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.Builder.class
            r2.c(r0, r1)
            return r2
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final boolean isInitialized() {
            r2 = this;
            byte r0 = r2.memoizedIsInitialized
            r1 = 1
            if (r0 != r1) goto L6
            return r1
        L6:
            if (r0 != 0) goto La
            r2 = 0
            return r2
        La:
            r2.memoizedIsInitialized = r1
            return r1
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.Builder newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf$Builder r0 = newBuilder()
            return r0
    }

    @Override // com.google.protobuf.I
    public com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.Builder newBuilderForType(com.google.protobuf.I.c r2) {
            r1 = this;
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf$Builder r1 = new com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf$Builder
            r0 = 0
            r1.<init>(r2, r0)
            return r1
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf$Builder r0 = r0.newBuilderForType()
            return r0
    }

    @Override // com.google.protobuf.I
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a newBuilderForType(com.google.protobuf.I.c r1) {
            r0 = this;
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf$Builder r0 = r0.newBuilderForType(r1)
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf$Builder r0 = r0.newBuilderForType()
            return r0
    }

    @Override // com.google.protobuf.I
    public java.lang.Object newInstance(com.google.protobuf.I.g r1) {
            r0 = this;
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf r0 = new com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf
            r0.<init>()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.Builder toBuilder() {
            r2 = this;
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf r0 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf.DEFAULT_INSTANCE
            r1 = 0
            if (r2 != r0) goto Lb
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf$Builder r2 = new com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf$Builder
            r2.<init>(r1)
            return r2
        Lb:
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf$Builder r0 = new com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf$Builder
            r0.<init>(r1)
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf$Builder r2 = r0.mergeFrom(r2)
            return r2
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a toBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf$Builder r0 = r0.toBuilder()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a toBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerProtobuf$Builder r0 = r0.toBuilder()
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public void writeTo(com.google.protobuf.AbstractC4896k r5) throws java.io.IOException {
            r4 = this;
            int r0 = r4.bitField0_
            r1 = 1
            r0 = r0 & r1
            if (r0 == 0) goto Lb
            java.lang.Object r0 = r4.identifier_
            com.google.protobuf.I.writeString(r5, r1, r0)
        Lb:
            int r0 = r4.bitField0_
            r1 = 2
            r0 = r0 & r1
            if (r0 == 0) goto L16
            java.lang.Object r0 = r4.displayName_
            com.google.protobuf.I.writeString(r5, r1, r0)
        L16:
            int r0 = r4.bitField0_
            r1 = 4
            r0 = r0 & r1
            if (r0 == 0) goto L21
            int r0 = r4.audioSessionType_
            r5.H(r1, r0)
        L21:
            r0 = 0
        L22:
            com.google.protobuf.K$i r1 = r4.mxSessionID_
            int r1 = r1.size()
            if (r0 >= r1) goto L39
            com.google.protobuf.K$i r1 = r4.mxSessionID_
            com.google.protobuf.T r1 = (com.google.protobuf.T) r1
            long r1 = r1.g(r0)
            r3 = 5
            r5.T(r3, r1)
            int r0 = r0 + 1
            goto L22
        L39:
            int r0 = r4.bitField0_
            r0 = r0 & 8
            if (r0 == 0) goto L45
            r0 = 6
            int r1 = r4.audioSessionID_
            r5.R(r0, r1)
        L45:
            int r0 = r4.bitField0_
            r0 = r0 & 16
            if (r0 == 0) goto L51
            r0 = 7
            java.lang.Object r1 = r4.iconURL_
            com.google.protobuf.I.writeString(r5, r0, r1)
        L51:
            com.google.protobuf.M0 r4 = r4.getUnknownFields()
            r4.writeTo(r5)
            return
    }
}
