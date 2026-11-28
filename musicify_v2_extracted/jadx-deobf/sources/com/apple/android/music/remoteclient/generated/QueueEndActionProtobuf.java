package com.apple.android.music.remoteclient.generated;

import com.google.protobuf.C17949K;
import com.google.protobuf.C18007q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public enum QueueEndActionProtobuf implements C17949K.c {
    Clear(0),
    None(1),
    Reset(2),
    AutoPlay(3);

    public static final int AutoPlay_VALUE = 3;
    public static final int Clear_VALUE = 0;
    public static final int None_VALUE = 1;
    public static final int Reset_VALUE = 2;
    private final int value;
    private static final C17949K.d<QueueEndActionProtobuf> internalValueMap = new C17949K.d<QueueEndActionProtobuf>() { // from class: com.apple.android.music.remoteclient.generated.QueueEndActionProtobuf.1
        /* JADX INFO: renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
        public QueueEndActionProtobuf m32412findValueByNumber(int i10) {
            return QueueEndActionProtobuf.forNumber(i10);
        }
    };
    private static final QueueEndActionProtobuf[] VALUES = values();

    QueueEndActionProtobuf(int i10) {
        this.value = i10;
    }

    public static QueueEndActionProtobuf forNumber(int i10) {
        if (i10 == 0) {
            return Clear;
        }
        if (i10 == 1) {
            return None;
        }
        if (i10 == 2) {
            return Reset;
        }
        if (i10 != 3) {
            return null;
        }
        return AutoPlay;
    }

    public static final C18007q.e getDescriptor() {
        return MRQueueEndActionProto.getDescriptor().m23974p().get(0);
    }

    public static C17949K.d<QueueEndActionProtobuf> internalGetValueMap() {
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
    public static QueueEndActionProtobuf valueOf(int i10) {
        return forNumber(i10);
    }

    public static QueueEndActionProtobuf valueOf(C18007q.f fVar) {
        if (fVar.f57912d == getDescriptor()) {
            return VALUES[fVar.f57909a];
        }
        throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
    }
}
