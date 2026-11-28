package com.apple.android.music.remoteclient.generated;

import com.google.protobuf.C4908q;
import com.google.protobuf.K;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public enum PlaybackStateProtobuf implements K.c {
    PlaybackStateProtobuf_Unknown(0),
    PlaybackStateProtobuf_Playing(1),
    PlaybackStateProtobuf_Paused(2),
    PlaybackStateProtobuf_Stopped(3),
    PlaybackStateProtobuf_Interrupted(4),
    PlaybackStateProtobuf_Seeking(5);

    public static final int PlaybackStateProtobuf_Interrupted_VALUE = 4;
    public static final int PlaybackStateProtobuf_Paused_VALUE = 2;
    public static final int PlaybackStateProtobuf_Playing_VALUE = 1;
    public static final int PlaybackStateProtobuf_Seeking_VALUE = 5;
    public static final int PlaybackStateProtobuf_Stopped_VALUE = 3;
    public static final int PlaybackStateProtobuf_Unknown_VALUE = 0;
    private final int value;
    private static final K.d<PlaybackStateProtobuf> internalValueMap = new K.d<PlaybackStateProtobuf>() { // from class: com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf.1
        /* JADX INFO: renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
        public PlaybackStateProtobuf m103findValueByNumber(int i10) {
            return PlaybackStateProtobuf.forNumber(i10);
        }
    };
    private static final PlaybackStateProtobuf[] VALUES = values();

    PlaybackStateProtobuf(int i10) {
        this.value = i10;
    }

    public static PlaybackStateProtobuf forNumber(int i10) {
        if (i10 == 0) {
            return PlaybackStateProtobuf_Unknown;
        }
        if (i10 == 1) {
            return PlaybackStateProtobuf_Playing;
        }
        if (i10 == 2) {
            return PlaybackStateProtobuf_Paused;
        }
        if (i10 == 3) {
            return PlaybackStateProtobuf_Stopped;
        }
        if (i10 == 4) {
            return PlaybackStateProtobuf_Interrupted;
        }
        if (i10 != 5) {
            return null;
        }
        return PlaybackStateProtobuf_Seeking;
    }

    public static final C4908q.e getDescriptor() {
        return MRSetStateMessageProto.getDescriptor().p().get(0);
    }

    public static K.d<PlaybackStateProtobuf> internalGetValueMap() {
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
    public static PlaybackStateProtobuf valueOf(int i10) {
        return forNumber(i10);
    }

    public static PlaybackStateProtobuf valueOf(C4908q.f fVar) {
        if (fVar.f56416d == getDescriptor()) {
            return VALUES[fVar.f56413a];
        }
        throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
    }
}
