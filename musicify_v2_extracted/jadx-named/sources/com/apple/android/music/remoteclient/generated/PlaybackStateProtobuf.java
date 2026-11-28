package com.apple.android.music.remoteclient.generated;

import com.google.protobuf.C17949K;
import com.google.protobuf.C18007q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public enum PlaybackStateProtobuf implements C17949K.c {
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
    private static final C17949K.d<PlaybackStateProtobuf> internalValueMap = new C17949K.d<PlaybackStateProtobuf>() { // from class: com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf.1
        /* JADX INFO: renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
        public PlaybackStateProtobuf m32408findValueByNumber(int i10) {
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

    public static final C18007q.e getDescriptor() {
        return MRSetStateMessageProto.getDescriptor().m23974p().get(0);
    }

    public static C17949K.d<PlaybackStateProtobuf> internalGetValueMap() {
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
    public static PlaybackStateProtobuf valueOf(int i10) {
        return forNumber(i10);
    }

    public static PlaybackStateProtobuf valueOf(C18007q.f fVar) {
        if (fVar.f57912d == getDescriptor()) {
            return VALUES[fVar.f57909a];
        }
        throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
    }
}
