package com.apple.android.music.renderer.javanative;

import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Platform;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Platform(include = {"composer/Automation.h"}, link = {"seamless-composer"})
@Name({"Automation"})
@Namespace("seamlesscomposer")
public class Automation extends Pointer {

    /* JADX INFO: compiled from: MusicApp */
    @Name({"std::shared_ptr<seamlesscomposer::Automation>"})
    @Namespace("")
    public static class AutomationNativePtr extends Pointer {
        public native Automation get();
    }

    /* JADX INFO: renamed from: com.apple.android.music.renderer.javanative.Automation$a */
    /* JADX INFO: compiled from: MusicApp */
    public enum EnumC14434a {
        LEAD(0),
        FOLLOW(1);

        public final int value;

        EnumC14434a(int i10) {
            this.value = i10;
        }
    }

    @Cast({"seamlesscomposer::Automation::InterpolationType"})
    public native int interpolation();

    @ByVal
    @Const
    public native RangeFloat.RangeNativePtr timeRange();

    @Cast({"seamlesscomposer::Automation::Track"})
    public native int track();

    @Cast({"seamlesscomposer::Automation::AutomationType"})
    public native int type();

    @ByVal
    @Const
    public native RangeFloat.RangeNativePtr valueRange();
}
