package com.apple.android.music.remoteclient.generated;

import com.google.protobuf.C17949K;
import com.google.protobuf.C18007q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public enum SleepTimerStopModeProtobuf implements C17949K.c {
    SleepTimerStopModeProtobuf_Off(0),
    SleepTimerStopModeProtobuf_Time(1),
    SleepTimerStopModeProtobuf_ChapterEnd(2),
    SleepTimerStopModeProtobuf_ItemEnd(3);

    public static final int SleepTimerStopModeProtobuf_ChapterEnd_VALUE = 2;
    public static final int SleepTimerStopModeProtobuf_ItemEnd_VALUE = 3;
    public static final int SleepTimerStopModeProtobuf_Off_VALUE = 0;
    public static final int SleepTimerStopModeProtobuf_Time_VALUE = 1;
    private final int value;
    private static final C17949K.d<SleepTimerStopModeProtobuf> internalValueMap = new C17949K.d<SleepTimerStopModeProtobuf>() { // from class: com.apple.android.music.remoteclient.generated.SleepTimerStopModeProtobuf.1
        /* JADX INFO: renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
        public SleepTimerStopModeProtobuf m32446findValueByNumber(int i10) {
            return SleepTimerStopModeProtobuf.forNumber(i10);
        }
    };
    private static final SleepTimerStopModeProtobuf[] VALUES = values();

    SleepTimerStopModeProtobuf(int i10) {
        this.value = i10;
    }

    public static SleepTimerStopModeProtobuf forNumber(int i10) {
        if (i10 == 0) {
            return SleepTimerStopModeProtobuf_Off;
        }
        if (i10 == 1) {
            return SleepTimerStopModeProtobuf_Time;
        }
        if (i10 == 2) {
            return SleepTimerStopModeProtobuf_ChapterEnd;
        }
        if (i10 != 3) {
            return null;
        }
        return SleepTimerStopModeProtobuf_ItemEnd;
    }

    public static final C18007q.e getDescriptor() {
        return MRSleepTimerStopModeProto.getDescriptor().m23974p().get(0);
    }

    public static C17949K.d<SleepTimerStopModeProtobuf> internalGetValueMap() {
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
    public static SleepTimerStopModeProtobuf valueOf(int i10) {
        return forNumber(i10);
    }

    public static SleepTimerStopModeProtobuf valueOf(C18007q.f fVar) {
        if (fVar.f57912d == getDescriptor()) {
            return VALUES[fVar.f57909a];
        }
        throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
    }
}
