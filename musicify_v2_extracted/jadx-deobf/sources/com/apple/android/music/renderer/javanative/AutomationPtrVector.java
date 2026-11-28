package com.apple.android.music.renderer.javanative;

import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Index;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Platform;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Platform(include = {"composer/Automation.h"}, link = {"c++_shared", "seamless-composer"})
@Namespace("seamlesscomposer")
public class AutomationPtrVector {
    static {
        Loader.load();
    }

    /* JADX INFO: compiled from: MusicApp */
    @Name({"std::vector<std::shared_ptr<seamlesscomposer::Automation>>"})
    @Namespace("")
    public static class AutomationPtrVectorNative extends Pointer {
        public AutomationPtrVectorNative(Automation.AutomationNativePtr... automationNativePtrArr) {
            this(automationNativePtrArr.length);
            put(automationNativePtrArr);
        }

        private native void allocate();

        private native void allocate(@Cast({"size_t"}) long j10);

        @ByRef
        @Index
        public native Automation.AutomationNativePtr get(@Cast({"size_t"}) long j10);

        public native AutomationPtrVectorNative put(@Cast({"size_t"}) long j10, Automation.AutomationNativePtr automationNativePtr);

        public AutomationPtrVectorNative put(Automation.AutomationNativePtr... automationNativePtrArr) {
            if (size() < automationNativePtrArr.length) {
                resize(automationNativePtrArr.length);
            }
            for (int i10 = 0; i10 < automationNativePtrArr.length; i10++) {
                put(i10, automationNativePtrArr[i10]);
            }
            return this;
        }

        public native void resize(@Cast({"size_t"}) long j10);

        @Cast({"size_t"})
        public native long size();

        public AutomationPtrVectorNative() {
            allocate();
        }

        public AutomationPtrVectorNative(long j10) {
            allocate(j10);
        }

        public AutomationPtrVectorNative(Pointer pointer) {
            super(pointer);
        }
    }
}
