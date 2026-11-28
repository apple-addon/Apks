package com.apple.android.music.remoteclient.generated;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final enum PlaybackStateProtobuf extends java.lang.Enum<com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf> implements com.google.protobuf.K.c {
    private static final /* synthetic */ com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf[] $VALUES = null;
    public static final com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf PlaybackStateProtobuf_Interrupted = null;
    public static final int PlaybackStateProtobuf_Interrupted_VALUE = 4;
    public static final com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf PlaybackStateProtobuf_Paused = null;
    public static final int PlaybackStateProtobuf_Paused_VALUE = 2;
    public static final com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf PlaybackStateProtobuf_Playing = null;
    public static final int PlaybackStateProtobuf_Playing_VALUE = 1;
    public static final com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf PlaybackStateProtobuf_Seeking = null;
    public static final int PlaybackStateProtobuf_Seeking_VALUE = 5;
    public static final com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf PlaybackStateProtobuf_Stopped = null;
    public static final int PlaybackStateProtobuf_Stopped_VALUE = 3;
    public static final com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf PlaybackStateProtobuf_Unknown = null;
    public static final int PlaybackStateProtobuf_Unknown_VALUE = 0;
    private static final com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf[] VALUES = null;
    private static final com.google.protobuf.K.d<com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf> internalValueMap = null;
    private final int value;


    private static /* synthetic */ com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf[] $values() {
            com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf r0 = com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf.PlaybackStateProtobuf_Unknown
            com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf r1 = com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf.PlaybackStateProtobuf_Playing
            com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf r2 = com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf.PlaybackStateProtobuf_Paused
            com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf r3 = com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf.PlaybackStateProtobuf_Stopped
            com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf r4 = com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf.PlaybackStateProtobuf_Interrupted
            com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf r5 = com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf.PlaybackStateProtobuf_Seeking
            com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf[] r0 = new com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf[]{r0, r1, r2, r3, r4, r5}
            return r0
    }

    static {
            com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf r0 = new com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf
            java.lang.String r1 = "PlaybackStateProtobuf_Unknown"
            r2 = 0
            r0.<init>(r1, r2, r2)
            com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf.PlaybackStateProtobuf_Unknown = r0
            com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf r0 = new com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf
            java.lang.String r1 = "PlaybackStateProtobuf_Playing"
            r2 = 1
            r0.<init>(r1, r2, r2)
            com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf.PlaybackStateProtobuf_Playing = r0
            com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf r0 = new com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf
            java.lang.String r1 = "PlaybackStateProtobuf_Paused"
            r2 = 2
            r0.<init>(r1, r2, r2)
            com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf.PlaybackStateProtobuf_Paused = r0
            com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf r0 = new com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf
            java.lang.String r1 = "PlaybackStateProtobuf_Stopped"
            r2 = 3
            r0.<init>(r1, r2, r2)
            com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf.PlaybackStateProtobuf_Stopped = r0
            com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf r0 = new com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf
            java.lang.String r1 = "PlaybackStateProtobuf_Interrupted"
            r2 = 4
            r0.<init>(r1, r2, r2)
            com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf.PlaybackStateProtobuf_Interrupted = r0
            com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf r0 = new com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf
            java.lang.String r1 = "PlaybackStateProtobuf_Seeking"
            r2 = 5
            r0.<init>(r1, r2, r2)
            com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf.PlaybackStateProtobuf_Seeking = r0
            com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf[] r0 = $values()
            com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf.$VALUES = r0
            com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf$1 r0 = new com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf$1
            r0.<init>()
            com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf.internalValueMap = r0
            com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf[] r0 = values()
            com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf.VALUES = r0
            return
    }

    private PlaybackStateProtobuf(java.lang.String r1, int r2, int r3) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.value = r3
            return
    }

    public static com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf forNumber(int r1) {
            if (r1 == 0) goto L22
            r0 = 1
            if (r1 == r0) goto L1f
            r0 = 2
            if (r1 == r0) goto L1c
            r0 = 3
            if (r1 == r0) goto L19
            r0 = 4
            if (r1 == r0) goto L16
            r0 = 5
            if (r1 == r0) goto L13
            r1 = 0
            return r1
        L13:
            com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf r1 = com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf.PlaybackStateProtobuf_Seeking
            return r1
        L16:
            com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf r1 = com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf.PlaybackStateProtobuf_Interrupted
            return r1
        L19:
            com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf r1 = com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf.PlaybackStateProtobuf_Stopped
            return r1
        L1c:
            com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf r1 = com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf.PlaybackStateProtobuf_Paused
            return r1
        L1f:
            com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf r1 = com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf.PlaybackStateProtobuf_Playing
            return r1
        L22:
            com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf r1 = com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf.PlaybackStateProtobuf_Unknown
            return r1
    }

    public static final com.google.protobuf.C4908q.e getDescriptor() {
            com.google.protobuf.q$h r0 = com.apple.android.music.remoteclient.generated.MRSetStateMessageProto.getDescriptor()
            java.util.List r0 = r0.p()
            r1 = 0
            java.lang.Object r0 = r0.get(r1)
            com.google.protobuf.q$e r0 = (com.google.protobuf.C4908q.e) r0
            return r0
    }

    public static com.google.protobuf.K.d<com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf> internalGetValueMap() {
            com.google.protobuf.K$d<com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf> r0 = com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf.internalValueMap
            return r0
    }

    @java.lang.Deprecated
    public static com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf valueOf(int r0) {
            com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf r0 = forNumber(r0)
            return r0
    }

    public static com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf valueOf(com.google.protobuf.C4908q.f r2) {
            com.google.protobuf.q$e r0 = r2.f56416d
            com.google.protobuf.q$e r1 = getDescriptor()
            if (r0 != r1) goto Lf
            com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf[] r0 = com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf.VALUES
            int r2 = r2.f56413a
            r2 = r0[r2]
            return r2
        Lf:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "EnumValueDescriptor is not for this type."
            r2.<init>(r0)
            throw r2
    }

    public static com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf valueOf(java.lang.String r1) {
            java.lang.Class<com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf> r0 = com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf r1 = (com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf[] values() {
            com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf[] r0 = com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf.$VALUES
            java.lang.Object r0 = r0.clone()
            com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf[] r0 = (com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf[]) r0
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
