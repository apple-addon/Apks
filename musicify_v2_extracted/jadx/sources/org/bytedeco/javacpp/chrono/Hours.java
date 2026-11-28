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
@Name({"std::chrono::hours"})
@Properties(inherit = {chrono.class})
public class Hours extends Pointer {
    public Hours() {
        allocate();
    }

    private native void allocate();

    private native void allocate(long j10);

    @ByVal
    public static native Hours max();

    @ByVal
    public static native Hours min();

    @ByVal
    @Name({"zero"})
    public static native Hours zero_();

    @ByRef
    @Name({"operator+="})
    public native Hours addPut(@ByRef @Const Hours hours);

    public native int count();

    @ByRef
    @Name({"operator--"})
    public native Hours decrement();

    @ByRef
    @Name({"operator++"})
    public native Hours increment();

    @ByRef
    @Name({"operator%="})
    public native Hours modPut(@ByRef @Const int i10);

    @ByRef
    @Name({"operator%="})
    public native Hours modPut(@ByRef @Const Hours hours);

    @ByRef
    @Name({"operator*="})
    public native Hours multiplyPut(@ByRef @Const int i10);

    @ByVal
    @Name({"operator-"})
    public native Hours negate();

    @ByRef
    @Name({"operator="})
    public native Hours put(@ByRef @Const Hours hours);

    @ByRef
    @Name({"operator-="})
    public native Hours subtractPut(@ByRef @Const Hours hours);

    public Hours(long j10) {
        allocate(j10);
    }
}
