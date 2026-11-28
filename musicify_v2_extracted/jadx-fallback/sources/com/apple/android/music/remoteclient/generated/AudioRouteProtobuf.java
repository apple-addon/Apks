package com.apple.android.music.remoteclient.generated;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class AudioRouteProtobuf extends com.google.protobuf.I implements com.apple.android.music.remoteclient.generated.AudioRouteProtobufOrBuilder {
    private static final com.apple.android.music.remoteclient.generated.AudioRouteProtobuf DEFAULT_INSTANCE = null;
    public static final int NAME_FIELD_NUMBER = 2;

    @java.lang.Deprecated
    public static final com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.AudioRouteProtobuf> PARSER = null;
    public static final int SPATIALIZATIONENABLED_FIELD_NUMBER = 4;
    public static final int SUPPORTSSPATIALIZATION_FIELD_NUMBER = 3;
    public static final int TYPE_FIELD_NUMBER = 1;
    private static final long serialVersionUID = 0;
    private int bitField0_;
    private byte memoizedIsInitialized;
    private volatile java.lang.Object name_;
    private boolean spatializationEnabled_;
    private boolean supportsSpatialization_;
    private int type_;


    /* JADX INFO: compiled from: MusicApp */
    public static final enum AudioRouteType extends java.lang.Enum<com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.AudioRouteType> implements com.google.protobuf.K.c {
        private static final /* synthetic */ com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.AudioRouteType[] $VALUES = null;
        public static final com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.AudioRouteType AudioRouteType_AirPlay = null;
        public static final int AudioRouteType_AirPlay_VALUE = 9;
        public static final com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.AudioRouteType AudioRouteType_BluetoothHeadphones = null;
        public static final int AudioRouteType_BluetoothHeadphones_VALUE = 4;
        public static final com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.AudioRouteType AudioRouteType_BluetoothSpeaker = null;
        public static final int AudioRouteType_BluetoothSpeaker_VALUE = 5;
        public static final com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.AudioRouteType AudioRouteType_CarAudio = null;
        public static final int AudioRouteType_CarAudio_VALUE = 7;
        public static final com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.AudioRouteType AudioRouteType_DeviceSpeaker = null;
        public static final int AudioRouteType_DeviceSpeaker_VALUE = 1;
        public static final com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.AudioRouteType AudioRouteType_HDMI = null;
        public static final int AudioRouteType_HDMI_VALUE = 8;
        public static final com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.AudioRouteType AudioRouteType_Headphones = null;
        public static final int AudioRouteType_Headphones_VALUE = 3;
        public static final com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.AudioRouteType AudioRouteType_LineOut = null;
        public static final int AudioRouteType_LineOut_VALUE = 2;
        public static final com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.AudioRouteType AudioRouteType_USBAudio = null;
        public static final int AudioRouteType_USBAudio_VALUE = 6;
        public static final com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.AudioRouteType AudioRouteType_Unknown = null;
        public static final int AudioRouteType_Unknown_VALUE = 0;
        private static final com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.AudioRouteType[] VALUES = null;
        private static final com.google.protobuf.K.d<com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.AudioRouteType> internalValueMap = null;
        private final int value;


        private static /* synthetic */ com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.AudioRouteType[] $values() {
                com.apple.android.music.remoteclient.generated.AudioRouteProtobuf$AudioRouteType r0 = com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.AudioRouteType.AudioRouteType_Unknown
                com.apple.android.music.remoteclient.generated.AudioRouteProtobuf$AudioRouteType r1 = com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.AudioRouteType.AudioRouteType_DeviceSpeaker
                com.apple.android.music.remoteclient.generated.AudioRouteProtobuf$AudioRouteType r2 = com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.AudioRouteType.AudioRouteType_LineOut
                com.apple.android.music.remoteclient.generated.AudioRouteProtobuf$AudioRouteType r3 = com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.AudioRouteType.AudioRouteType_Headphones
                com.apple.android.music.remoteclient.generated.AudioRouteProtobuf$AudioRouteType r4 = com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.AudioRouteType.AudioRouteType_BluetoothHeadphones
                com.apple.android.music.remoteclient.generated.AudioRouteProtobuf$AudioRouteType r5 = com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.AudioRouteType.AudioRouteType_BluetoothSpeaker
                com.apple.android.music.remoteclient.generated.AudioRouteProtobuf$AudioRouteType r6 = com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.AudioRouteType.AudioRouteType_USBAudio
                com.apple.android.music.remoteclient.generated.AudioRouteProtobuf$AudioRouteType r7 = com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.AudioRouteType.AudioRouteType_CarAudio
                com.apple.android.music.remoteclient.generated.AudioRouteProtobuf$AudioRouteType r8 = com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.AudioRouteType.AudioRouteType_HDMI
                com.apple.android.music.remoteclient.generated.AudioRouteProtobuf$AudioRouteType r9 = com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.AudioRouteType.AudioRouteType_AirPlay
                com.apple.android.music.remoteclient.generated.AudioRouteProtobuf$AudioRouteType[] r0 = new com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.AudioRouteType[]{r0, r1, r2, r3, r4, r5, r6, r7, r8, r9}
                return r0
        }

        static {
                com.apple.android.music.remoteclient.generated.AudioRouteProtobuf$AudioRouteType r0 = new com.apple.android.music.remoteclient.generated.AudioRouteProtobuf$AudioRouteType
                java.lang.String r1 = "AudioRouteType_Unknown"
                r2 = 0
                r0.<init>(r1, r2, r2)
                com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.AudioRouteType.AudioRouteType_Unknown = r0
                com.apple.android.music.remoteclient.generated.AudioRouteProtobuf$AudioRouteType r0 = new com.apple.android.music.remoteclient.generated.AudioRouteProtobuf$AudioRouteType
                java.lang.String r1 = "AudioRouteType_DeviceSpeaker"
                r2 = 1
                r0.<init>(r1, r2, r2)
                com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.AudioRouteType.AudioRouteType_DeviceSpeaker = r0
                com.apple.android.music.remoteclient.generated.AudioRouteProtobuf$AudioRouteType r0 = new com.apple.android.music.remoteclient.generated.AudioRouteProtobuf$AudioRouteType
                java.lang.String r1 = "AudioRouteType_LineOut"
                r2 = 2
                r0.<init>(r1, r2, r2)
                com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.AudioRouteType.AudioRouteType_LineOut = r0
                com.apple.android.music.remoteclient.generated.AudioRouteProtobuf$AudioRouteType r0 = new com.apple.android.music.remoteclient.generated.AudioRouteProtobuf$AudioRouteType
                java.lang.String r1 = "AudioRouteType_Headphones"
                r2 = 3
                r0.<init>(r1, r2, r2)
                com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.AudioRouteType.AudioRouteType_Headphones = r0
                com.apple.android.music.remoteclient.generated.AudioRouteProtobuf$AudioRouteType r0 = new com.apple.android.music.remoteclient.generated.AudioRouteProtobuf$AudioRouteType
                java.lang.String r1 = "AudioRouteType_BluetoothHeadphones"
                r2 = 4
                r0.<init>(r1, r2, r2)
                com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.AudioRouteType.AudioRouteType_BluetoothHeadphones = r0
                com.apple.android.music.remoteclient.generated.AudioRouteProtobuf$AudioRouteType r0 = new com.apple.android.music.remoteclient.generated.AudioRouteProtobuf$AudioRouteType
                java.lang.String r1 = "AudioRouteType_BluetoothSpeaker"
                r2 = 5
                r0.<init>(r1, r2, r2)
                com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.AudioRouteType.AudioRouteType_BluetoothSpeaker = r0
                com.apple.android.music.remoteclient.generated.AudioRouteProtobuf$AudioRouteType r0 = new com.apple.android.music.remoteclient.generated.AudioRouteProtobuf$AudioRouteType
                java.lang.String r1 = "AudioRouteType_USBAudio"
                r2 = 6
                r0.<init>(r1, r2, r2)
                com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.AudioRouteType.AudioRouteType_USBAudio = r0
                com.apple.android.music.remoteclient.generated.AudioRouteProtobuf$AudioRouteType r0 = new com.apple.android.music.remoteclient.generated.AudioRouteProtobuf$AudioRouteType
                java.lang.String r1 = "AudioRouteType_CarAudio"
                r2 = 7
                r0.<init>(r1, r2, r2)
                com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.AudioRouteType.AudioRouteType_CarAudio = r0
                com.apple.android.music.remoteclient.generated.AudioRouteProtobuf$AudioRouteType r0 = new com.apple.android.music.remoteclient.generated.AudioRouteProtobuf$AudioRouteType
                java.lang.String r1 = "AudioRouteType_HDMI"
                r2 = 8
                r0.<init>(r1, r2, r2)
                com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.AudioRouteType.AudioRouteType_HDMI = r0
                com.apple.android.music.remoteclient.generated.AudioRouteProtobuf$AudioRouteType r0 = new com.apple.android.music.remoteclient.generated.AudioRouteProtobuf$AudioRouteType
                java.lang.String r1 = "AudioRouteType_AirPlay"
                r2 = 9
                r0.<init>(r1, r2, r2)
                com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.AudioRouteType.AudioRouteType_AirPlay = r0
                com.apple.android.music.remoteclient.generated.AudioRouteProtobuf$AudioRouteType[] r0 = $values()
                com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.AudioRouteType.$VALUES = r0
                com.apple.android.music.remoteclient.generated.AudioRouteProtobuf$AudioRouteType$1 r0 = new com.apple.android.music.remoteclient.generated.AudioRouteProtobuf$AudioRouteType$1
                r0.<init>()
                com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.AudioRouteType.internalValueMap = r0
                com.apple.android.music.remoteclient.generated.AudioRouteProtobuf$AudioRouteType[] r0 = values()
                com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.AudioRouteType.VALUES = r0
                return
        }

        private AudioRouteType(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.value = r3
                return
        }

        public static com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.AudioRouteType forNumber(int r0) {
                switch(r0) {
                    case 0: goto L20;
                    case 1: goto L1d;
                    case 2: goto L1a;
                    case 3: goto L17;
                    case 4: goto L14;
                    case 5: goto L11;
                    case 6: goto Le;
                    case 7: goto Lb;
                    case 8: goto L8;
                    case 9: goto L5;
                    default: goto L3;
                }
            L3:
                r0 = 0
                return r0
            L5:
                com.apple.android.music.remoteclient.generated.AudioRouteProtobuf$AudioRouteType r0 = com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.AudioRouteType.AudioRouteType_AirPlay
                return r0
            L8:
                com.apple.android.music.remoteclient.generated.AudioRouteProtobuf$AudioRouteType r0 = com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.AudioRouteType.AudioRouteType_HDMI
                return r0
            Lb:
                com.apple.android.music.remoteclient.generated.AudioRouteProtobuf$AudioRouteType r0 = com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.AudioRouteType.AudioRouteType_CarAudio
                return r0
            Le:
                com.apple.android.music.remoteclient.generated.AudioRouteProtobuf$AudioRouteType r0 = com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.AudioRouteType.AudioRouteType_USBAudio
                return r0
            L11:
                com.apple.android.music.remoteclient.generated.AudioRouteProtobuf$AudioRouteType r0 = com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.AudioRouteType.AudioRouteType_BluetoothSpeaker
                return r0
            L14:
                com.apple.android.music.remoteclient.generated.AudioRouteProtobuf$AudioRouteType r0 = com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.AudioRouteType.AudioRouteType_BluetoothHeadphones
                return r0
            L17:
                com.apple.android.music.remoteclient.generated.AudioRouteProtobuf$AudioRouteType r0 = com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.AudioRouteType.AudioRouteType_Headphones
                return r0
            L1a:
                com.apple.android.music.remoteclient.generated.AudioRouteProtobuf$AudioRouteType r0 = com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.AudioRouteType.AudioRouteType_LineOut
                return r0
            L1d:
                com.apple.android.music.remoteclient.generated.AudioRouteProtobuf$AudioRouteType r0 = com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.AudioRouteType.AudioRouteType_DeviceSpeaker
                return r0
            L20:
                com.apple.android.music.remoteclient.generated.AudioRouteProtobuf$AudioRouteType r0 = com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.AudioRouteType.AudioRouteType_Unknown
                return r0
        }

        public static final com.google.protobuf.C4908q.e getDescriptor() {
                com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.getDescriptor()
                java.util.List r0 = r0.r()
                r1 = 0
                java.lang.Object r0 = r0.get(r1)
                com.google.protobuf.q$e r0 = (com.google.protobuf.C4908q.e) r0
                return r0
        }

        public static com.google.protobuf.K.d<com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.AudioRouteType> internalGetValueMap() {
                com.google.protobuf.K$d<com.apple.android.music.remoteclient.generated.AudioRouteProtobuf$AudioRouteType> r0 = com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.AudioRouteType.internalValueMap
                return r0
        }

        @java.lang.Deprecated
        public static com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.AudioRouteType valueOf(int r0) {
                com.apple.android.music.remoteclient.generated.AudioRouteProtobuf$AudioRouteType r0 = forNumber(r0)
                return r0
        }

        public static com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.AudioRouteType valueOf(com.google.protobuf.C4908q.f r2) {
                com.google.protobuf.q$e r0 = r2.f56416d
                com.google.protobuf.q$e r1 = getDescriptor()
                if (r0 != r1) goto Lf
                com.apple.android.music.remoteclient.generated.AudioRouteProtobuf$AudioRouteType[] r0 = com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.AudioRouteType.VALUES
                int r2 = r2.f56413a
                r2 = r0[r2]
                return r2
            Lf:
                java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
                java.lang.String r0 = "EnumValueDescriptor is not for this type."
                r2.<init>(r0)
                throw r2
        }

        public static com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.AudioRouteType valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.remoteclient.generated.AudioRouteProtobuf$AudioRouteType> r0 = com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.AudioRouteType.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.remoteclient.generated.AudioRouteProtobuf$AudioRouteType r1 = (com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.AudioRouteType) r1
                return r1
        }

        public static com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.AudioRouteType[] values() {
                com.apple.android.music.remoteclient.generated.AudioRouteProtobuf$AudioRouteType[] r0 = com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.AudioRouteType.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.remoteclient.generated.AudioRouteProtobuf$AudioRouteType[] r0 = (com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.AudioRouteType[]) r0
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
    public static final class Builder extends com.google.protobuf.I.b<com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.Builder> implements com.apple.android.music.remoteclient.generated.AudioRouteProtobufOrBuilder {
        private int bitField0_;
        private java.lang.Object name_;
        private boolean spatializationEnabled_;
        private boolean supportsSpatialization_;
        private int type_;

        private Builder() {
                r1 = this;
                r1.<init>()
                r0 = 0
                r1.type_ = r0
                java.lang.String r0 = ""
                r1.name_ = r0
                return
        }

        public /* synthetic */ Builder(int r1) {
                r0 = this;
                r0.<init>()
                return
        }

        private Builder(com.google.protobuf.I.c r1) {
                r0 = this;
                r0.<init>(r1)
                r1 = 0
                r0.type_ = r1
                java.lang.String r1 = ""
                r0.name_ = r1
                return
        }

        public /* synthetic */ Builder(com.google.protobuf.I.c r1, int r2) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        private void buildPartial0(com.apple.android.music.remoteclient.generated.AudioRouteProtobuf r4) {
                r3 = this;
                int r0 = r3.bitField0_
                r1 = r0 & 1
                if (r1 == 0) goto Ld
                int r1 = r3.type_
                com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.g(r4, r1)
                r1 = 1
                goto Le
            Ld:
                r1 = 0
            Le:
                r2 = r0 & 2
                if (r2 == 0) goto L19
                java.lang.Object r2 = r3.name_
                com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.d(r4, r2)
                r1 = r1 | 2
            L19:
                r2 = r0 & 4
                if (r2 == 0) goto L24
                boolean r2 = r3.supportsSpatialization_
                com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.f(r4, r2)
                r1 = r1 | 4
            L24:
                r0 = r0 & 8
                if (r0 == 0) goto L2f
                boolean r3 = r3.spatializationEnabled_
                com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.e(r4, r3)
                r1 = r1 | 8
            L2f:
                int r3 = com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.a(r4)
                r3 = r3 | r1
                com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.c(r4, r3)
                return
        }

        public static final com.google.protobuf.C4908q.b getDescriptor() {
                com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.MRContentItemProto.internal_static_AudioRouteProtobuf_descriptor
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.Builder addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.addRepeatedField(r1, r2)
                com.apple.android.music.remoteclient.generated.AudioRouteProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.AudioRouteProtobuf$Builder r0 = r0.addRepeatedField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.AudioRouteProtobuf$Builder r0 = r0.addRepeatedField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.AudioRouteProtobuf build() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.AudioRouteProtobuf r1 = r1.buildPartial()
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
                com.apple.android.music.remoteclient.generated.AudioRouteProtobuf r0 = r0.build()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 build() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.AudioRouteProtobuf r0 = r0.build()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.AudioRouteProtobuf buildPartial() {
                r2 = this;
                com.apple.android.music.remoteclient.generated.AudioRouteProtobuf r0 = new com.apple.android.music.remoteclient.generated.AudioRouteProtobuf
                r0.<init>(r2)
                int r1 = r2.bitField0_
                if (r1 == 0) goto Lc
                r2.buildPartial0(r0)
            Lc:
                r2.onBuilt()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 buildPartial() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.AudioRouteProtobuf r0 = r0.buildPartial()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 buildPartial() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.AudioRouteProtobuf r0 = r0.buildPartial()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.Builder clear() {
                r2 = this;
                super.clear()
                r0 = 0
                r2.bitField0_ = r0
                r2.type_ = r0
                java.lang.String r1 = ""
                r2.name_ = r1
                r2.supportsSpatialization_ = r0
                r2.spatializationEnabled_ = r0
                return r2
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.AudioRouteProtobuf$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.AudioRouteProtobuf$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clear */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo26clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.AudioRouteProtobuf$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clear */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo27clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.AudioRouteProtobuf$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.Builder clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clearField(r1)
                com.apple.android.music.remoteclient.generated.AudioRouteProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.AudioRouteProtobuf$Builder r0 = r0.clearField(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.AudioRouteProtobuf$Builder r0 = r0.clearField(r1)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.Builder clearName() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.AudioRouteProtobuf r0 = com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.getDefaultInstance()
                java.lang.String r0 = r0.getName()
                r1.name_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-3)
                r1.bitField0_ = r0
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.Builder clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clearOneof(r1)
                com.apple.android.music.remoteclient.generated.AudioRouteProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.AudioRouteProtobuf$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.AudioRouteProtobuf$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clearOneof */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo28clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.AudioRouteProtobuf$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.Builder clearSpatializationEnabled() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 & (-9)
                r1.bitField0_ = r0
                r0 = 0
                r1.spatializationEnabled_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.Builder clearSupportsSpatialization() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 & (-5)
                r1.bitField0_ = r0
                r0 = 0
                r1.supportsSpatialization_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.Builder clearType() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 & (-2)
                r1.bitField0_ = r0
                r0 = 0
                r1.type_ = r0
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.Builder clone() {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clone()
                com.apple.android.music.remoteclient.generated.AudioRouteProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.AudioRouteProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.AudioRouteProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4878b.a clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.AudioRouteProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo540clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.AudioRouteProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo540clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.AudioRouteProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ java.lang.Object mo29clone() throws java.lang.CloneNotSupportedException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.AudioRouteProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.AudioRouteProtobuf getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.AudioRouteProtobuf r0 = com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.getDefaultInstance()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.AudioRouteProtobuf r0 = r0.getDefaultInstanceForType()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.AudioRouteProtobuf r0 = r0.getDefaultInstanceForType()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public com.google.protobuf.C4908q.b getDescriptorForType() {
                r0 = this;
                com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.MRContentItemProto.internal_static_AudioRouteProtobuf_descriptor
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.AudioRouteProtobufOrBuilder
        public java.lang.String getName() {
                r2 = this;
                java.lang.Object r0 = r2.name_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 != 0) goto L1a
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                r0.getClass()
                java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                java.lang.String r1 = r0.B(r1)
                boolean r0 = r0.r()
                if (r0 == 0) goto L19
                r2.name_ = r1
            L19:
                return r1
            L1a:
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.AudioRouteProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getNameBytes() {
                r2 = this;
                java.lang.Object r0 = r2.name_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.name_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.AudioRouteProtobufOrBuilder
        public boolean getSpatializationEnabled() {
                r0 = this;
                boolean r0 = r0.spatializationEnabled_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.AudioRouteProtobufOrBuilder
        public boolean getSupportsSpatialization() {
                r0 = this;
                boolean r0 = r0.supportsSpatialization_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.AudioRouteProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.AudioRouteType getType() {
                r0 = this;
                int r0 = r0.type_
                com.apple.android.music.remoteclient.generated.AudioRouteProtobuf$AudioRouteType r0 = com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.AudioRouteType.forNumber(r0)
                if (r0 != 0) goto La
                com.apple.android.music.remoteclient.generated.AudioRouteProtobuf$AudioRouteType r0 = com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.AudioRouteType.AudioRouteType_Unknown
            La:
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.AudioRouteProtobufOrBuilder
        public boolean hasName() {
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

        @Override // com.apple.android.music.remoteclient.generated.AudioRouteProtobufOrBuilder
        public boolean hasSpatializationEnabled() {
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

        @Override // com.apple.android.music.remoteclient.generated.AudioRouteProtobufOrBuilder
        public boolean hasSupportsSpatialization() {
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

        @Override // com.apple.android.music.remoteclient.generated.AudioRouteProtobufOrBuilder
        public boolean hasType() {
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
                com.google.protobuf.I$f r2 = com.apple.android.music.remoteclient.generated.MRContentItemProto.internal_static_AudioRouteProtobuf_fieldAccessorTable
                java.lang.Class<com.apple.android.music.remoteclient.generated.AudioRouteProtobuf> r0 = com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.class
                java.lang.Class<com.apple.android.music.remoteclient.generated.AudioRouteProtobuf$Builder> r1 = com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.Builder.class
                r2.c(r0, r1)
                return r2
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
                r0 = this;
                r0 = 1
                return r0
        }

        public com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.Builder mergeFrom(com.apple.android.music.remoteclient.generated.AudioRouteProtobuf r2) {
                r1 = this;
                com.apple.android.music.remoteclient.generated.AudioRouteProtobuf r0 = com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.getDefaultInstance()
                if (r2 != r0) goto L7
                return r1
            L7:
                boolean r0 = r2.hasType()
                if (r0 == 0) goto L14
                com.apple.android.music.remoteclient.generated.AudioRouteProtobuf$AudioRouteType r0 = r2.getType()
                r1.setType(r0)
            L14:
                boolean r0 = r2.hasName()
                if (r0 == 0) goto L29
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.b(r2)
                r1.name_ = r0
                int r0 = r1.bitField0_
                r0 = r0 | 2
                r1.bitField0_ = r0
                r1.onChanged()
            L29:
                boolean r0 = r2.hasSupportsSpatialization()
                if (r0 == 0) goto L36
                boolean r0 = r2.getSupportsSpatialization()
                r1.setSupportsSpatialization(r0)
            L36:
                boolean r0 = r2.hasSpatializationEnabled()
                if (r0 == 0) goto L43
                boolean r0 = r2.getSpatializationEnabled()
                r1.setSpatializationEnabled(r0)
            L43:
                com.google.protobuf.M0 r2 = r2.getUnknownFields()
                r1.mergeUnknownFields(r2)
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.Builder mergeFrom(com.google.protobuf.InterfaceC4883d0 r2) {
                r1 = this;
                boolean r0 = r2 instanceof com.apple.android.music.remoteclient.generated.AudioRouteProtobuf
                if (r0 == 0) goto Lb
                com.apple.android.music.remoteclient.generated.AudioRouteProtobuf r2 = (com.apple.android.music.remoteclient.generated.AudioRouteProtobuf) r2
                com.apple.android.music.remoteclient.generated.AudioRouteProtobuf$Builder r1 = r1.mergeFrom(r2)
                return r1
            Lb:
                super.mergeFrom(r2)
                return r1
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.Builder mergeFrom(com.google.protobuf.AbstractC4892i r6, com.google.protobuf.C4919x r7) throws java.io.IOException {
                r5 = this;
                r7.getClass()
                r0 = 0
            L4:
                if (r0 != 0) goto L6e
                int r1 = r6.F()     // Catch: java.lang.Throwable -> L25 com.google.protobuf.L -> L27
                r2 = 1
                if (r1 == 0) goto L23
                r3 = 8
                if (r1 == r3) goto L4f
                r4 = 18
                if (r1 == r4) goto L42
                r4 = 24
                if (r1 == r4) goto L35
                r4 = 32
                if (r1 == r4) goto L29
                boolean r1 = super.parseUnknownField(r6, r7, r1)     // Catch: java.lang.Throwable -> L25 com.google.protobuf.L -> L27
                if (r1 != 0) goto L4
            L23:
                r0 = r2
                goto L4
            L25:
                r6 = move-exception
                goto L6a
            L27:
                r6 = move-exception
                goto L65
            L29:
                boolean r1 = r6.l()     // Catch: java.lang.Throwable -> L25 com.google.protobuf.L -> L27
                r5.spatializationEnabled_ = r1     // Catch: java.lang.Throwable -> L25 com.google.protobuf.L -> L27
                int r1 = r5.bitField0_     // Catch: java.lang.Throwable -> L25 com.google.protobuf.L -> L27
                r1 = r1 | r3
                r5.bitField0_ = r1     // Catch: java.lang.Throwable -> L25 com.google.protobuf.L -> L27
                goto L4
            L35:
                boolean r1 = r6.l()     // Catch: java.lang.Throwable -> L25 com.google.protobuf.L -> L27
                r5.supportsSpatialization_ = r1     // Catch: java.lang.Throwable -> L25 com.google.protobuf.L -> L27
                int r1 = r5.bitField0_     // Catch: java.lang.Throwable -> L25 com.google.protobuf.L -> L27
                r1 = r1 | 4
                r5.bitField0_ = r1     // Catch: java.lang.Throwable -> L25 com.google.protobuf.L -> L27
                goto L4
            L42:
                com.google.protobuf.h$h r1 = r6.m()     // Catch: java.lang.Throwable -> L25 com.google.protobuf.L -> L27
                r5.name_ = r1     // Catch: java.lang.Throwable -> L25 com.google.protobuf.L -> L27
                int r1 = r5.bitField0_     // Catch: java.lang.Throwable -> L25 com.google.protobuf.L -> L27
                r1 = r1 | 2
                r5.bitField0_ = r1     // Catch: java.lang.Throwable -> L25 com.google.protobuf.L -> L27
                goto L4
            L4f:
                int r1 = r6.o()     // Catch: java.lang.Throwable -> L25 com.google.protobuf.L -> L27
                com.apple.android.music.remoteclient.generated.AudioRouteProtobuf$AudioRouteType r3 = com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.AudioRouteType.forNumber(r1)     // Catch: java.lang.Throwable -> L25 com.google.protobuf.L -> L27
                if (r3 != 0) goto L5d
                r5.mergeUnknownVarintField(r2, r1)     // Catch: java.lang.Throwable -> L25 com.google.protobuf.L -> L27
                goto L4
            L5d:
                r5.type_ = r1     // Catch: java.lang.Throwable -> L25 com.google.protobuf.L -> L27
                int r1 = r5.bitField0_     // Catch: java.lang.Throwable -> L25 com.google.protobuf.L -> L27
                r1 = r1 | r2
                r5.bitField0_ = r1     // Catch: java.lang.Throwable -> L25 com.google.protobuf.L -> L27
                goto L4
            L65:
                java.io.IOException r6 = r6.i()     // Catch: java.lang.Throwable -> L25
                throw r6     // Catch: java.lang.Throwable -> L25
            L6a:
                r5.onChanged()
                throw r6
            L6e:
                r5.onChanged()
                return r5
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeFrom(com.google.protobuf.InterfaceC4883d0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.AudioRouteProtobuf$Builder r0 = r0.mergeFrom(r1)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.AudioRouteProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4878b.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.AudioRouteProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mergeFrom(com.google.protobuf.InterfaceC4883d0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.AudioRouteProtobuf$Builder r0 = r0.mergeFrom(r1)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.AudioRouteProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.AudioRouteProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public final com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.Builder mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.mergeUnknownFields(r1)
                com.apple.android.music.remoteclient.generated.AudioRouteProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.AudioRouteProtobuf$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.AudioRouteProtobuf$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: mergeUnknownFields */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo30mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.AudioRouteProtobuf$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.Builder setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setField(r1, r2)
                com.apple.android.music.remoteclient.generated.AudioRouteProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.AudioRouteProtobuf$Builder r0 = r0.setField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.AudioRouteProtobuf$Builder r0 = r0.setField(r1, r2)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.Builder setName(java.lang.String r1) {
                r0 = this;
                r1.getClass()
                r0.name_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 2
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.Builder setNameBytes(com.google.protobuf.AbstractC4890h r1) {
                r0 = this;
                r1.getClass()
                r0.name_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 2
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        @Override // com.google.protobuf.I.b
        public com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.Builder setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setRepeatedField(r1, r2, r3)
                com.apple.android.music.remoteclient.generated.AudioRouteProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.AudioRouteProtobuf$Builder r0 = r0.setRepeatedField(r1, r2, r3)
                return r0
        }

        @Override // com.google.protobuf.I.b
        /* JADX INFO: renamed from: setRepeatedField */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo31setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.AudioRouteProtobuf$Builder r0 = r0.setRepeatedField(r1, r2, r3)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.Builder setSpatializationEnabled(boolean r1) {
                r0 = this;
                r0.spatializationEnabled_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 8
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.Builder setSupportsSpatialization(boolean r1) {
                r0 = this;
                r0.supportsSpatialization_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 4
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.Builder setType(com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.AudioRouteType r2) {
                r1 = this;
                r2.getClass()
                int r0 = r1.bitField0_
                r0 = r0 | 1
                r1.bitField0_ = r0
                int r2 = r2.getNumber()
                r1.type_ = r2
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public final com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.Builder setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setUnknownFields(r1)
                com.apple.android.music.remoteclient.generated.AudioRouteProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.AudioRouteProtobuf$Builder r0 = r0.setUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.AudioRouteProtobuf$Builder r0 = r0.setUnknownFields(r1)
                return r0
        }
    }

    static {
            com.apple.android.music.remoteclient.generated.AudioRouteProtobuf r0 = new com.apple.android.music.remoteclient.generated.AudioRouteProtobuf
            r0.<init>()
            com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.DEFAULT_INSTANCE = r0
            com.apple.android.music.remoteclient.generated.AudioRouteProtobuf$1 r0 = new com.apple.android.music.remoteclient.generated.AudioRouteProtobuf$1
            r0.<init>()
            com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.PARSER = r0
            return
    }

    private AudioRouteProtobuf() {
            r3 = this;
            r3.<init>()
            r0 = 0
            r3.type_ = r0
            java.lang.String r1 = ""
            r3.name_ = r1
            r3.supportsSpatialization_ = r0
            r3.spatializationEnabled_ = r0
            r2 = -1
            r3.memoizedIsInitialized = r2
            r3.type_ = r0
            r3.name_ = r1
            return
    }

    public /* synthetic */ AudioRouteProtobuf(com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.Builder r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    private AudioRouteProtobuf(com.google.protobuf.I.b<?> r2) {
            r1 = this;
            r1.<init>(r2)
            r2 = 0
            r1.type_ = r2
            java.lang.String r0 = ""
            r1.name_ = r0
            r1.supportsSpatialization_ = r2
            r1.spatializationEnabled_ = r2
            r2 = -1
            r1.memoizedIsInitialized = r2
            return
    }

    public static /* bridge */ /* synthetic */ int a(com.apple.android.music.remoteclient.generated.AudioRouteProtobuf r0) {
            int r0 = r0.bitField0_
            return r0
    }

    public static /* bridge */ /* synthetic */ java.lang.Object b(com.apple.android.music.remoteclient.generated.AudioRouteProtobuf r0) {
            java.lang.Object r0 = r0.name_
            return r0
    }

    public static /* bridge */ /* synthetic */ void c(com.apple.android.music.remoteclient.generated.AudioRouteProtobuf r0, int r1) {
            r0.bitField0_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void d(com.apple.android.music.remoteclient.generated.AudioRouteProtobuf r0, java.lang.Object r1) {
            r0.name_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void e(com.apple.android.music.remoteclient.generated.AudioRouteProtobuf r0, boolean r1) {
            r0.spatializationEnabled_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void f(com.apple.android.music.remoteclient.generated.AudioRouteProtobuf r0, boolean r1) {
            r0.supportsSpatialization_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void g(com.apple.android.music.remoteclient.generated.AudioRouteProtobuf r0, int r1) {
            r0.type_ = r1
            return
    }

    public static com.apple.android.music.remoteclient.generated.AudioRouteProtobuf getDefaultInstance() {
            com.apple.android.music.remoteclient.generated.AudioRouteProtobuf r0 = com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.DEFAULT_INSTANCE
            return r0
    }

    public static final com.google.protobuf.C4908q.b getDescriptor() {
            com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.MRContentItemProto.internal_static_AudioRouteProtobuf_descriptor
            return r0
    }

    public static com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.Builder newBuilder() {
            com.apple.android.music.remoteclient.generated.AudioRouteProtobuf r0 = com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.DEFAULT_INSTANCE
            com.apple.android.music.remoteclient.generated.AudioRouteProtobuf$Builder r0 = r0.toBuilder()
            return r0
    }

    public static com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.Builder newBuilder(com.apple.android.music.remoteclient.generated.AudioRouteProtobuf r1) {
            com.apple.android.music.remoteclient.generated.AudioRouteProtobuf r0 = com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.DEFAULT_INSTANCE
            com.apple.android.music.remoteclient.generated.AudioRouteProtobuf$Builder r0 = r0.toBuilder()
            com.apple.android.music.remoteclient.generated.AudioRouteProtobuf$Builder r1 = r0.mergeFrom(r1)
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.AudioRouteProtobuf parseDelimitedFrom(java.io.InputStream r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.AudioRouteProtobuf> r0 = com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseDelimitedWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.AudioRouteProtobuf r1 = (com.apple.android.music.remoteclient.generated.AudioRouteProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.AudioRouteProtobuf parseDelimitedFrom(java.io.InputStream r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.AudioRouteProtobuf> r0 = com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseDelimitedWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.AudioRouteProtobuf r1 = (com.apple.android.music.remoteclient.generated.AudioRouteProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.AudioRouteProtobuf parseFrom(com.google.protobuf.AbstractC4890h r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.AudioRouteProtobuf> r0 = com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.AudioRouteProtobuf r1 = (com.apple.android.music.remoteclient.generated.AudioRouteProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.AudioRouteProtobuf parseFrom(com.google.protobuf.AbstractC4890h r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.AudioRouteProtobuf> r0 = com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.AudioRouteProtobuf r1 = (com.apple.android.music.remoteclient.generated.AudioRouteProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.AudioRouteProtobuf parseFrom(com.google.protobuf.AbstractC4892i r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.AudioRouteProtobuf> r0 = com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.AudioRouteProtobuf r1 = (com.apple.android.music.remoteclient.generated.AudioRouteProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.AudioRouteProtobuf parseFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.AudioRouteProtobuf> r0 = com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.AudioRouteProtobuf r1 = (com.apple.android.music.remoteclient.generated.AudioRouteProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.AudioRouteProtobuf parseFrom(java.io.InputStream r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.AudioRouteProtobuf> r0 = com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.AudioRouteProtobuf r1 = (com.apple.android.music.remoteclient.generated.AudioRouteProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.AudioRouteProtobuf parseFrom(java.io.InputStream r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.AudioRouteProtobuf> r0 = com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.AudioRouteProtobuf r1 = (com.apple.android.music.remoteclient.generated.AudioRouteProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.AudioRouteProtobuf parseFrom(java.nio.ByteBuffer r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.AudioRouteProtobuf> r0 = com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.AudioRouteProtobuf r1 = (com.apple.android.music.remoteclient.generated.AudioRouteProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.AudioRouteProtobuf parseFrom(java.nio.ByteBuffer r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.AudioRouteProtobuf> r0 = com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.AudioRouteProtobuf r1 = (com.apple.android.music.remoteclient.generated.AudioRouteProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.AudioRouteProtobuf parseFrom(byte[] r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.AudioRouteProtobuf> r0 = com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.AudioRouteProtobuf r1 = (com.apple.android.music.remoteclient.generated.AudioRouteProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.AudioRouteProtobuf parseFrom(byte[] r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.AudioRouteProtobuf> r0 = com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.AudioRouteProtobuf r1 = (com.apple.android.music.remoteclient.generated.AudioRouteProtobuf) r1
            return r1
    }

    public static com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.AudioRouteProtobuf> parser() {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.AudioRouteProtobuf> r0 = com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.PARSER
            return r0
    }

    @Override // com.google.protobuf.AbstractC4876a
    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r5 != r4) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.remoteclient.generated.AudioRouteProtobuf
            if (r1 != 0) goto Ld
            boolean r4 = super.equals(r5)
            return r4
        Ld:
            com.apple.android.music.remoteclient.generated.AudioRouteProtobuf r5 = (com.apple.android.music.remoteclient.generated.AudioRouteProtobuf) r5
            boolean r1 = r4.hasType()
            boolean r2 = r5.hasType()
            r3 = 0
            if (r1 == r2) goto L1b
            return r3
        L1b:
            boolean r1 = r4.hasType()
            if (r1 == 0) goto L28
            int r1 = r4.type_
            int r2 = r5.type_
            if (r1 == r2) goto L28
            return r3
        L28:
            boolean r1 = r4.hasName()
            boolean r2 = r5.hasName()
            if (r1 == r2) goto L33
            return r3
        L33:
            boolean r1 = r4.hasName()
            if (r1 == 0) goto L48
            java.lang.String r1 = r4.getName()
            java.lang.String r2 = r5.getName()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L48
            return r3
        L48:
            boolean r1 = r4.hasSupportsSpatialization()
            boolean r2 = r5.hasSupportsSpatialization()
            if (r1 == r2) goto L53
            return r3
        L53:
            boolean r1 = r4.hasSupportsSpatialization()
            if (r1 == 0) goto L64
            boolean r1 = r4.getSupportsSpatialization()
            boolean r2 = r5.getSupportsSpatialization()
            if (r1 == r2) goto L64
            return r3
        L64:
            boolean r1 = r4.hasSpatializationEnabled()
            boolean r2 = r5.hasSpatializationEnabled()
            if (r1 == r2) goto L6f
            return r3
        L6f:
            boolean r1 = r4.hasSpatializationEnabled()
            if (r1 == 0) goto L80
            boolean r1 = r4.getSpatializationEnabled()
            boolean r2 = r5.getSpatializationEnabled()
            if (r1 == r2) goto L80
            return r3
        L80:
            com.google.protobuf.M0 r4 = r4.getUnknownFields()
            com.google.protobuf.M0 r5 = r5.getUnknownFields()
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L8f
            return r3
        L8f:
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.AudioRouteProtobuf getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.AudioRouteProtobuf r0 = com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.DEFAULT_INSTANCE
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.AudioRouteProtobuf r0 = r0.getDefaultInstanceForType()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.AudioRouteProtobuf r0 = r0.getDefaultInstanceForType()
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.AudioRouteProtobufOrBuilder
    public java.lang.String getName() {
            r2 = this;
            java.lang.Object r0 = r2.name_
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
            r2.name_ = r1
        L1c:
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.AudioRouteProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getNameBytes() {
            r2 = this;
            java.lang.Object r0 = r2.name_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lf
            java.lang.String r0 = (java.lang.String) r0
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
            r2.name_ = r0
            return r0
        Lf:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
    public com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.AudioRouteProtobuf> getParserForType() {
            r0 = this;
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.AudioRouteProtobuf> r0 = com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.PARSER
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public int getSerializedSize() {
            r3 = this;
            int r0 = r3.memoizedSize
            r1 = -1
            if (r0 == r1) goto L6
            return r0
        L6:
            int r0 = r3.bitField0_
            r1 = 1
            r0 = r0 & r1
            if (r0 == 0) goto L13
            int r0 = r3.type_
            int r0 = com.google.protobuf.AbstractC4896k.f(r1, r0)
            goto L14
        L13:
            r0 = 0
        L14:
            int r1 = r3.bitField0_
            r2 = 2
            r1 = r1 & r2
            if (r1 == 0) goto L21
            java.lang.Object r1 = r3.name_
            int r1 = com.google.protobuf.I.computeStringSize(r2, r1)
            int r0 = r0 + r1
        L21:
            int r1 = r3.bitField0_
            r2 = 4
            r1 = r1 & r2
            if (r1 == 0) goto L2d
            r1 = 3
            int r1 = com.google.protobuf.AbstractC4896k.b(r1)
            int r0 = r0 + r1
        L2d:
            int r1 = r3.bitField0_
            r1 = r1 & 8
            if (r1 == 0) goto L38
            int r1 = com.google.protobuf.AbstractC4896k.b(r2)
            int r0 = r0 + r1
        L38:
            com.google.protobuf.M0 r1 = r3.getUnknownFields()
            int r1 = r1.getSerializedSize()
            int r1 = r1 + r0
            r3.memoizedSize = r1
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.AudioRouteProtobufOrBuilder
    public boolean getSpatializationEnabled() {
            r0 = this;
            boolean r0 = r0.spatializationEnabled_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.AudioRouteProtobufOrBuilder
    public boolean getSupportsSpatialization() {
            r0 = this;
            boolean r0 = r0.supportsSpatialization_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.AudioRouteProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.AudioRouteType getType() {
            r0 = this;
            int r0 = r0.type_
            com.apple.android.music.remoteclient.generated.AudioRouteProtobuf$AudioRouteType r0 = com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.AudioRouteType.forNumber(r0)
            if (r0 != 0) goto La
            com.apple.android.music.remoteclient.generated.AudioRouteProtobuf$AudioRouteType r0 = com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.AudioRouteType.AudioRouteType_Unknown
        La:
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final com.google.protobuf.M0 getUnknownFields() {
            r0 = this;
            com.google.protobuf.M0 r0 = r0.unknownFields
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.AudioRouteProtobufOrBuilder
    public boolean hasName() {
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

    @Override // com.apple.android.music.remoteclient.generated.AudioRouteProtobufOrBuilder
    public boolean hasSpatializationEnabled() {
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

    @Override // com.apple.android.music.remoteclient.generated.AudioRouteProtobufOrBuilder
    public boolean hasSupportsSpatialization() {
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

    @Override // com.apple.android.music.remoteclient.generated.AudioRouteProtobufOrBuilder
    public boolean hasType() {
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
            boolean r1 = r4.hasType()
            r2 = 53
            if (r1 == 0) goto L21
            r1 = 37
            r3 = 1
            int r0 = H4.b.a(r0, r1, r3, r2)
            int r1 = r4.type_
            int r0 = r0 + r1
        L21:
            boolean r1 = r4.hasName()
            if (r1 == 0) goto L37
            r1 = 37
            r3 = 2
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.lang.String r1 = r4.getName()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L37:
            boolean r1 = r4.hasSupportsSpatialization()
            if (r1 == 0) goto L4d
            r1 = 37
            r3 = 3
            int r0 = H4.b.a(r0, r1, r3, r2)
            boolean r1 = r4.getSupportsSpatialization()
            int r1 = com.google.protobuf.K.b(r1)
            int r0 = r0 + r1
        L4d:
            boolean r1 = r4.hasSpatializationEnabled()
            if (r1 == 0) goto L63
            r1 = 37
            r3 = 4
            int r0 = H4.b.a(r0, r1, r3, r2)
            boolean r1 = r4.getSpatializationEnabled()
            int r1 = com.google.protobuf.K.b(r1)
            int r0 = r0 + r1
        L63:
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
            com.google.protobuf.I$f r2 = com.apple.android.music.remoteclient.generated.MRContentItemProto.internal_static_AudioRouteProtobuf_fieldAccessorTable
            java.lang.Class<com.apple.android.music.remoteclient.generated.AudioRouteProtobuf> r0 = com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.class
            java.lang.Class<com.apple.android.music.remoteclient.generated.AudioRouteProtobuf$Builder> r1 = com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.Builder.class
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
    public com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.Builder newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.AudioRouteProtobuf$Builder r0 = newBuilder()
            return r0
    }

    @Override // com.google.protobuf.I
    public com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.Builder newBuilderForType(com.google.protobuf.I.c r2) {
            r1 = this;
            com.apple.android.music.remoteclient.generated.AudioRouteProtobuf$Builder r1 = new com.apple.android.music.remoteclient.generated.AudioRouteProtobuf$Builder
            r0 = 0
            r1.<init>(r2, r0)
            return r1
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.AudioRouteProtobuf$Builder r0 = r0.newBuilderForType()
            return r0
    }

    @Override // com.google.protobuf.I
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a newBuilderForType(com.google.protobuf.I.c r1) {
            r0 = this;
            com.apple.android.music.remoteclient.generated.AudioRouteProtobuf$Builder r0 = r0.newBuilderForType(r1)
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.AudioRouteProtobuf$Builder r0 = r0.newBuilderForType()
            return r0
    }

    @Override // com.google.protobuf.I
    public java.lang.Object newInstance(com.google.protobuf.I.g r1) {
            r0 = this;
            com.apple.android.music.remoteclient.generated.AudioRouteProtobuf r0 = new com.apple.android.music.remoteclient.generated.AudioRouteProtobuf
            r0.<init>()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.Builder toBuilder() {
            r2 = this;
            com.apple.android.music.remoteclient.generated.AudioRouteProtobuf r0 = com.apple.android.music.remoteclient.generated.AudioRouteProtobuf.DEFAULT_INSTANCE
            r1 = 0
            if (r2 != r0) goto Lb
            com.apple.android.music.remoteclient.generated.AudioRouteProtobuf$Builder r2 = new com.apple.android.music.remoteclient.generated.AudioRouteProtobuf$Builder
            r2.<init>(r1)
            return r2
        Lb:
            com.apple.android.music.remoteclient.generated.AudioRouteProtobuf$Builder r0 = new com.apple.android.music.remoteclient.generated.AudioRouteProtobuf$Builder
            r0.<init>(r1)
            com.apple.android.music.remoteclient.generated.AudioRouteProtobuf$Builder r2 = r0.mergeFrom(r2)
            return r2
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a toBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.AudioRouteProtobuf$Builder r0 = r0.toBuilder()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a toBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.AudioRouteProtobuf$Builder r0 = r0.toBuilder()
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public void writeTo(com.google.protobuf.AbstractC4896k r4) throws java.io.IOException {
            r3 = this;
            int r0 = r3.bitField0_
            r1 = 1
            r0 = r0 & r1
            if (r0 == 0) goto Lb
            int r0 = r3.type_
            r4.H(r1, r0)
        Lb:
            int r0 = r3.bitField0_
            r1 = 2
            r0 = r0 & r1
            if (r0 == 0) goto L16
            java.lang.Object r0 = r3.name_
            com.google.protobuf.I.writeString(r4, r1, r0)
        L16:
            int r0 = r3.bitField0_
            r1 = 4
            r0 = r0 & r1
            if (r0 == 0) goto L22
            r0 = 3
            boolean r2 = r3.supportsSpatialization_
            r4.x(r0, r2)
        L22:
            int r0 = r3.bitField0_
            r0 = r0 & 8
            if (r0 == 0) goto L2d
            boolean r0 = r3.spatializationEnabled_
            r4.x(r1, r0)
        L2d:
            com.google.protobuf.M0 r3 = r3.getUnknownFields()
            r3.writeTo(r4)
            return
    }
}
