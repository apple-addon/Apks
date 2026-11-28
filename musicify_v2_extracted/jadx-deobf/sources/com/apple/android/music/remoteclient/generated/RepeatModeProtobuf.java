package com.apple.android.music.remoteclient.generated;

import com.google.protobuf.C17949K;
import com.google.protobuf.C18007q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public enum RepeatModeProtobuf implements C17949K.c {
    RepeatModeProtobuf_Unknown(0),
    RepeatModeProtobuf_None(1),
    RepeatModeProtobuf_One(2),
    RepeatModeProtobuf_All(3);

    public static final int RepeatModeProtobuf_All_VALUE = 3;
    public static final int RepeatModeProtobuf_None_VALUE = 1;
    public static final int RepeatModeProtobuf_One_VALUE = 2;
    public static final int RepeatModeProtobuf_Unknown_VALUE = 0;
    private final int value;
    private static final C17949K.d<RepeatModeProtobuf> internalValueMap = new C17949K.d<RepeatModeProtobuf>() { // from class: com.apple.android.music.remoteclient.generated.RepeatModeProtobuf.1
        /* JADX INFO: renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
        public RepeatModeProtobuf m32423findValueByNumber(int i10) {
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

    public static final C18007q.e getDescriptor() {
        return MRRepeatModeProto.getDescriptor().m23974p().get(0);
    }

    public static C17949K.d<RepeatModeProtobuf> internalGetValueMap() {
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
    public static RepeatModeProtobuf valueOf(int i10) {
        return forNumber(i10);
    }

    public static RepeatModeProtobuf valueOf(C18007q.f fVar) {
        if (fVar.f57912d == getDescriptor()) {
            return VALUES[fVar.f57909a];
        }
        throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
    }
}
