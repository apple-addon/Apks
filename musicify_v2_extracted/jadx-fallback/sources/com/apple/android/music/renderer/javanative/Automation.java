package com.apple.android.music.renderer.javanative;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"composer/Automation.h"}, link = {"seamless-composer"})
@org.bytedeco.javacpp.annotation.Name({"Automation"})
@org.bytedeco.javacpp.annotation.Namespace("seamlesscomposer")
public class Automation extends org.bytedeco.javacpp.Pointer {

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"std::shared_ptr<seamlesscomposer::Automation>"})
    @org.bytedeco.javacpp.annotation.Namespace("")
    public static class AutomationNativePtr extends org.bytedeco.javacpp.Pointer {
        public AutomationNativePtr() {
                r0 = this;
                r0.<init>()
                return
        }

        public native com.apple.android.music.renderer.javanative.Automation get();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum a extends java.lang.Enum<com.apple.android.music.renderer.javanative.Automation.a> {
        private static final /* synthetic */ com.apple.android.music.renderer.javanative.Automation.a[] $VALUES = null;
        public static final com.apple.android.music.renderer.javanative.Automation.a FOLLOW = null;
        public static final com.apple.android.music.renderer.javanative.Automation.a LEAD = null;
        public final int value;

        static {
                com.apple.android.music.renderer.javanative.Automation$a r0 = new com.apple.android.music.renderer.javanative.Automation$a
                java.lang.String r1 = "LEAD"
                r2 = 0
                r0.<init>(r1, r2, r2)
                com.apple.android.music.renderer.javanative.Automation.a.LEAD = r0
                com.apple.android.music.renderer.javanative.Automation$a r1 = new com.apple.android.music.renderer.javanative.Automation$a
                java.lang.String r2 = "FOLLOW"
                r3 = 1
                r1.<init>(r2, r3, r3)
                com.apple.android.music.renderer.javanative.Automation.a.FOLLOW = r1
                com.apple.android.music.renderer.javanative.Automation$a[] r0 = new com.apple.android.music.renderer.javanative.Automation.a[]{r0, r1}
                com.apple.android.music.renderer.javanative.Automation.a.$VALUES = r0
                return
        }

        public a(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.value = r3
                return
        }

        public static com.apple.android.music.renderer.javanative.Automation.a valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.renderer.javanative.Automation$a> r0 = com.apple.android.music.renderer.javanative.Automation.a.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.renderer.javanative.Automation$a r1 = (com.apple.android.music.renderer.javanative.Automation.a) r1
                return r1
        }

        public static com.apple.android.music.renderer.javanative.Automation.a[] values() {
                com.apple.android.music.renderer.javanative.Automation$a[] r0 = com.apple.android.music.renderer.javanative.Automation.a.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.renderer.javanative.Automation$a[] r0 = (com.apple.android.music.renderer.javanative.Automation.a[]) r0
                return r0
        }
    }

    public Automation() {
            r0 = this;
            r0.<init>()
            return
    }

    @org.bytedeco.javacpp.annotation.Cast({"seamlesscomposer::Automation::InterpolationType"})
    public native int interpolation();

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Const
    public native com.apple.android.music.renderer.javanative.RangeFloat.RangeNativePtr timeRange();

    @org.bytedeco.javacpp.annotation.Cast({"seamlesscomposer::Automation::Track"})
    public native int track();

    @org.bytedeco.javacpp.annotation.Cast({"seamlesscomposer::Automation::AutomationType"})
    public native int type();

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Const
    public native com.apple.android.music.renderer.javanative.RangeFloat.RangeNativePtr valueRange();
}
