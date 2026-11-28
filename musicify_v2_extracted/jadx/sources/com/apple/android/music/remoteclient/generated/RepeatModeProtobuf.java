package com.apple.android.music.remoteclient.generated;

import com.google.protobuf.C4908q;
import com.google.protobuf.K;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public enum RepeatModeProtobuf implements K.c {
    RepeatModeProtobuf_Unknown(0),
    RepeatModeProtobuf_None(1),
    RepeatModeProtobuf_One(2),
    RepeatModeProtobuf_All(3);

    public static final int RepeatModeProtobuf_All_VALUE = 3;
    public static final int RepeatModeProtobuf_None_VALUE = 1;
    public static final int RepeatModeProtobuf_One_VALUE = 2;
    public static final int RepeatModeProtobuf_Unknown_VALUE = 0;
    private final int value;
    private static final K.d<RepeatModeProtobuf> internalValueMap = new K.d<RepeatModeProtobuf>() { // from class: com.apple.android.music.remoteclient.generated.RepeatModeProtobuf.1
        /* JADX INFO: renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
        public RepeatModeProtobuf m118findValueByNumber(int i10) {
            return RepeatModeProtobuf.forNumber(i10);
        }
    };
    private static final RepeatModeProtobuf[] VALUES = values();

    RepeatModeProtobuf(int i10) {
        this.value = i10;
    }

    public static RepeatModeProtobuf forNumber(int i10) {
        if (i10 == 0) {
            return RepeatModeProtobuf_Unknown;
        }
        if (i10 == 1) {
            return RepeatModeProtobuf_None;
        }
        if (i10 == 2) {
            return RepeatModeProtobuf_One;
        }
        if (i10 != 3) {
            return null;
        }
        return RepeatModeProtobuf_All;
    }

    public static final C4908q.e getDescriptor() {
        return MRRepeatModeProto.getDescriptor().p().get(0);
    }

    public static K.d<RepeatModeProtobuf> internalGetValueMap() {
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
    public static RepeatModeProtobuf valueOf(int i10) {
        return forNumber(i10);
    }

    public static RepeatModeProtobuf valueOf(C4908q.f fVar) {
        if (fVar.f56416d == getDescriptor()) {
            return VALUES[fVar.f56413a];
        }
        throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
    }
}
