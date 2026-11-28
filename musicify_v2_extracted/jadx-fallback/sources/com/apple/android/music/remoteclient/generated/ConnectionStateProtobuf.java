package com.apple.android.music.remoteclient.generated;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final enum ConnectionStateProtobuf extends java.lang.Enum<com.apple.android.music.remoteclient.generated.ConnectionStateProtobuf> implements com.google.protobuf.K.c {
    private static final /* synthetic */ com.apple.android.music.remoteclient.generated.ConnectionStateProtobuf[] $VALUES = null;
    public static final com.apple.android.music.remoteclient.generated.ConnectionStateProtobuf ConnectionStateProtobuf_Connected = null;
    public static final int ConnectionStateProtobuf_Connected_VALUE = 2;
    public static final com.apple.android.music.remoteclient.generated.ConnectionStateProtobuf ConnectionStateProtobuf_Connecting = null;
    public static final int ConnectionStateProtobuf_Connecting_VALUE = 1;
    public static final com.apple.android.music.remoteclient.generated.ConnectionStateProtobuf ConnectionStateProtobuf_Disconnected = null;
    public static final int ConnectionStateProtobuf_Disconnected_VALUE = 3;
    public static final com.apple.android.music.remoteclient.generated.ConnectionStateProtobuf ConnectionStateProtobuf_None = null;
    public static final int ConnectionStateProtobuf_None_VALUE = 0;
    private static final com.apple.android.music.remoteclient.generated.ConnectionStateProtobuf[] VALUES = null;
    private static final com.google.protobuf.K.d<com.apple.android.music.remoteclient.generated.ConnectionStateProtobuf> internalValueMap = null;
    private final int value;


    private static /* synthetic */ com.apple.android.music.remoteclient.generated.ConnectionStateProtobuf[] $values() {
            com.apple.android.music.remoteclient.generated.ConnectionStateProtobuf r0 = com.apple.android.music.remoteclient.generated.ConnectionStateProtobuf.ConnectionStateProtobuf_None
            com.apple.android.music.remoteclient.generated.ConnectionStateProtobuf r1 = com.apple.android.music.remoteclient.generated.ConnectionStateProtobuf.ConnectionStateProtobuf_Connecting
            com.apple.android.music.remoteclient.generated.ConnectionStateProtobuf r2 = com.apple.android.music.remoteclient.generated.ConnectionStateProtobuf.ConnectionStateProtobuf_Connected
            com.apple.android.music.remoteclient.generated.ConnectionStateProtobuf r3 = com.apple.android.music.remoteclient.generated.ConnectionStateProtobuf.ConnectionStateProtobuf_Disconnected
            com.apple.android.music.remoteclient.generated.ConnectionStateProtobuf[] r0 = new com.apple.android.music.remoteclient.generated.ConnectionStateProtobuf[]{r0, r1, r2, r3}
            return r0
    }

    static {
            com.apple.android.music.remoteclient.generated.ConnectionStateProtobuf r0 = new com.apple.android.music.remoteclient.generated.ConnectionStateProtobuf
            java.lang.String r1 = "ConnectionStateProtobuf_None"
            r2 = 0
            r0.<init>(r1, r2, r2)
            com.apple.android.music.remoteclient.generated.ConnectionStateProtobuf.ConnectionStateProtobuf_None = r0
            com.apple.android.music.remoteclient.generated.ConnectionStateProtobuf r0 = new com.apple.android.music.remoteclient.generated.ConnectionStateProtobuf
            java.lang.String r1 = "ConnectionStateProtobuf_Connecting"
            r2 = 1
            r0.<init>(r1, r2, r2)
            com.apple.android.music.remoteclient.generated.ConnectionStateProtobuf.ConnectionStateProtobuf_Connecting = r0
            com.apple.android.music.remoteclient.generated.ConnectionStateProtobuf r0 = new com.apple.android.music.remoteclient.generated.ConnectionStateProtobuf
            java.lang.String r1 = "ConnectionStateProtobuf_Connected"
            r2 = 2
            r0.<init>(r1, r2, r2)
            com.apple.android.music.remoteclient.generated.ConnectionStateProtobuf.ConnectionStateProtobuf_Connected = r0
            com.apple.android.music.remoteclient.generated.ConnectionStateProtobuf r0 = new com.apple.android.music.remoteclient.generated.ConnectionStateProtobuf
            java.lang.String r1 = "ConnectionStateProtobuf_Disconnected"
            r2 = 3
            r0.<init>(r1, r2, r2)
            com.apple.android.music.remoteclient.generated.ConnectionStateProtobuf.ConnectionStateProtobuf_Disconnected = r0
            com.apple.android.music.remoteclient.generated.ConnectionStateProtobuf[] r0 = $values()
            com.apple.android.music.remoteclient.generated.ConnectionStateProtobuf.$VALUES = r0
            com.apple.android.music.remoteclient.generated.ConnectionStateProtobuf$1 r0 = new com.apple.android.music.remoteclient.generated.ConnectionStateProtobuf$1
            r0.<init>()
            com.apple.android.music.remoteclient.generated.ConnectionStateProtobuf.internalValueMap = r0
            com.apple.android.music.remoteclient.generated.ConnectionStateProtobuf[] r0 = values()
            com.apple.android.music.remoteclient.generated.ConnectionStateProtobuf.VALUES = r0
            return
    }

    private ConnectionStateProtobuf(java.lang.String r1, int r2, int r3) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.value = r3
            return
    }

    public static com.apple.android.music.remoteclient.generated.ConnectionStateProtobuf forNumber(int r1) {
            if (r1 == 0) goto L16
            r0 = 1
            if (r1 == r0) goto L13
            r0 = 2
            if (r1 == r0) goto L10
            r0 = 3
            if (r1 == r0) goto Ld
            r1 = 0
            return r1
        Ld:
            com.apple.android.music.remoteclient.generated.ConnectionStateProtobuf r1 = com.apple.android.music.remoteclient.generated.ConnectionStateProtobuf.ConnectionStateProtobuf_Disconnected
            return r1
        L10:
            com.apple.android.music.remoteclient.generated.ConnectionStateProtobuf r1 = com.apple.android.music.remoteclient.generated.ConnectionStateProtobuf.ConnectionStateProtobuf_Connected
            return r1
        L13:
            com.apple.android.music.remoteclient.generated.ConnectionStateProtobuf r1 = com.apple.android.music.remoteclient.generated.ConnectionStateProtobuf.ConnectionStateProtobuf_Connecting
            return r1
        L16:
            com.apple.android.music.remoteclient.generated.ConnectionStateProtobuf r1 = com.apple.android.music.remoteclient.generated.ConnectionStateProtobuf.ConnectionStateProtobuf_None
            return r1
    }

    public static final com.google.protobuf.C4908q.e getDescriptor() {
            com.google.protobuf.q$h r0 = com.apple.android.music.remoteclient.generated.MRSetStateMessageProto.getDescriptor()
            java.util.List r0 = r0.p()
            r1 = 1
            java.lang.Object r0 = r0.get(r1)
            com.google.protobuf.q$e r0 = (com.google.protobuf.C4908q.e) r0
            return r0
    }

    public static com.google.protobuf.K.d<com.apple.android.music.remoteclient.generated.ConnectionStateProtobuf> internalGetValueMap() {
            com.google.protobuf.K$d<com.apple.android.music.remoteclient.generated.ConnectionStateProtobuf> r0 = com.apple.android.music.remoteclient.generated.ConnectionStateProtobuf.internalValueMap
            return r0
    }

    @java.lang.Deprecated
    public static com.apple.android.music.remoteclient.generated.ConnectionStateProtobuf valueOf(int r0) {
            com.apple.android.music.remoteclient.generated.ConnectionStateProtobuf r0 = forNumber(r0)
            return r0
    }

    public static com.apple.android.music.remoteclient.generated.ConnectionStateProtobuf valueOf(com.google.protobuf.C4908q.f r2) {
            com.google.protobuf.q$e r0 = r2.f56416d
            com.google.protobuf.q$e r1 = getDescriptor()
            if (r0 != r1) goto Lf
            com.apple.android.music.remoteclient.generated.ConnectionStateProtobuf[] r0 = com.apple.android.music.remoteclient.generated.ConnectionStateProtobuf.VALUES
            int r2 = r2.f56413a
            r2 = r0[r2]
            return r2
        Lf:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "EnumValueDescriptor is not for this type."
            r2.<init>(r0)
            throw r2
    }

    public static com.apple.android.music.remoteclient.generated.ConnectionStateProtobuf valueOf(java.lang.String r1) {
            java.lang.Class<com.apple.android.music.remoteclient.generated.ConnectionStateProtobuf> r0 = com.apple.android.music.remoteclient.generated.ConnectionStateProtobuf.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            com.apple.android.music.remoteclient.generated.ConnectionStateProtobuf r1 = (com.apple.android.music.remoteclient.generated.ConnectionStateProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.ConnectionStateProtobuf[] values() {
            com.apple.android.music.remoteclient.generated.ConnectionStateProtobuf[] r0 = com.apple.android.music.remoteclient.generated.ConnectionStateProtobuf.$VALUES
            java.lang.Object r0 = r0.clone()
            com.apple.android.music.remoteclient.generated.ConnectionStateProtobuf[] r0 = (com.apple.android.music.remoteclient.generated.ConnectionStateProtobuf[]) r0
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
