package com.apple.android.music.renderer.javanative;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"composer/Automation.h"}, link = {"c++_shared", "seamless-composer"})
@org.bytedeco.javacpp.annotation.Namespace("seamlesscomposer")
public class AutomationPtrVector {

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"std::vector<std::shared_ptr<seamlesscomposer::Automation>>"})
    @org.bytedeco.javacpp.annotation.Namespace("")
    public static class AutomationPtrVectorNative extends org.bytedeco.javacpp.Pointer {
        public AutomationPtrVectorNative() {
                r0 = this;
                r0.<init>()
                r0.allocate()
                return
        }

        public AutomationPtrVectorNative(long r1) {
                r0 = this;
                r0.<init>()
                r0.allocate(r1)
                return
        }

        public AutomationPtrVectorNative(org.bytedeco.javacpp.Pointer r1) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        public AutomationPtrVectorNative(com.apple.android.music.renderer.javanative.Automation.AutomationNativePtr... r3) {
                r2 = this;
                int r0 = r3.length
                long r0 = (long) r0
                r2.<init>(r0)
                r2.put(r3)
                return
        }

        private native void allocate();

        private native void allocate(@org.bytedeco.javacpp.annotation.Cast({"size_t"}) long r1);

        @org.bytedeco.javacpp.annotation.ByRef
        @org.bytedeco.javacpp.annotation.Index
        public native com.apple.android.music.renderer.javanative.Automation.AutomationNativePtr get(@org.bytedeco.javacpp.annotation.Cast({"size_t"}) long r1);

        public native com.apple.android.music.renderer.javanative.AutomationPtrVector.AutomationPtrVectorNative put(@org.bytedeco.javacpp.annotation.Cast({"size_t"}) long r1, com.apple.android.music.renderer.javanative.Automation.AutomationNativePtr r3);

        public com.apple.android.music.renderer.javanative.AutomationPtrVector.AutomationPtrVectorNative put(com.apple.android.music.renderer.javanative.Automation.AutomationNativePtr... r5) {
                r4 = this;
                long r0 = r4.size()
                int r2 = r5.length
                long r2 = (long) r2
                int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r0 >= 0) goto Lf
                int r0 = r5.length
                long r0 = (long) r0
                r4.resize(r0)
            Lf:
                r0 = 0
            L10:
                int r1 = r5.length
                if (r0 >= r1) goto L1c
                long r1 = (long) r0
                r3 = r5[r0]
                r4.put(r1, r3)
                int r0 = r0 + 1
                goto L10
            L1c:
                return r4
        }

        public native void resize(@org.bytedeco.javacpp.annotation.Cast({"size_t"}) long r1);

        @org.bytedeco.javacpp.annotation.Cast({"size_t"})
        public native long size();
    }

    static {
            org.bytedeco.javacpp.Loader.load()
            return
    }

    public AutomationPtrVector() {
            r0 = this;
            r0.<init>()
            return
    }
}
