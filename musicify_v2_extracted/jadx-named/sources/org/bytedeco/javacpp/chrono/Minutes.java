package org.bytedeco.javacpp.chrono;

import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.presets.chrono;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@Name({"std::chrono::minutes"})
@Properties(inherit = {chrono.class})
public class Minutes extends Pointer {
    public Minutes() {
        allocate();
    }

    private native void allocate();

    private native void allocate(long j10);

    private native void allocate(@ByRef @Const Hours hours);

    @ByVal
    public static native Minutes max();

    @ByVal
    public static native Minutes min();

    @ByVal
    @Name({"zero"})
    public static native Minutes zero_();

    @ByRef
    @Name({"operator+="})
    public native Minutes addPut(@ByRef @Const Minutes minutes);

    public native int count();

    @ByRef
    @Name({"operator--"})
    public native Minutes decrement();

    @ByRef
    @Name({"operator++"})
    public native Minutes increment();

    @ByRef
    @Name({"operator%="})
    public native Minutes modPut(@ByRef @Const int i10);

    @ByRef
    @Name({"operator%="})
    public native Minutes modPut(@ByRef @Const Minutes minutes);

    @ByRef
    @Name({"operator*="})
    public native Minutes multiplyPut(@ByRef @Const int i10);

    @ByVal
    @Name({"operator-"})
    public native Minutes negate();

    @ByRef
    @Name({"operator="})
    public native Minutes put(@ByRef @Const Minutes minutes);

    @ByRef
    @Name({"operator-="})
    public native Minutes subtractPut(@ByRef @Const Minutes minutes);

    public Minutes(long j10) {
        allocate(j10);
    }

    public Minutes(Hours hours) {
        allocate(hours);
    }
}
