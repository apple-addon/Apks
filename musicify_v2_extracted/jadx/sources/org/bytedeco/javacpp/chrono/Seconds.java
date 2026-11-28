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
@Name({"std::chrono::seconds"})
@Properties(inherit = {chrono.class})
public class Seconds extends Pointer {
    public Seconds() {
        allocate();
    }

    private native void allocate();

    private native void allocate(long j10);

    private native void allocate(@ByRef @Const Hours hours);

    private native void allocate(@ByRef @Const Minutes minutes);

    @ByVal
    public static native Seconds max();

    @ByVal
    public static native Seconds min();

    @ByVal
    @Name({"zero"})
    public static native Seconds zero_();

    @ByRef
    @Name({"operator+="})
    public native Seconds addPut(@ByRef @Const Seconds seconds);

    public native long count();

    @ByRef
    @Name({"operator--"})
    public native Seconds decrement();

    @ByRef
    @Name({"operator++"})
    public native Seconds increment();

    @ByRef
    @Name({"operator%="})
    public native Seconds modPut(@ByRef @Const long j10);

    @ByRef
    @Name({"operator%="})
    public native Seconds modPut(@ByRef @Const Seconds seconds);

    @ByRef
    @Name({"operator*="})
    public native Seconds multiplyPut(@ByRef @Const long j10);

    @ByVal
    @Name({"operator-"})
    public native Seconds negate();

    @ByRef
    @Name({"operator="})
    public native Seconds put(@ByRef @Const Seconds seconds);

    @ByRef
    @Name({"operator-="})
    public native Seconds subtractPut(@ByRef @Const Seconds seconds);

    public Seconds(long j10) {
        allocate(j10);
    }

    public Seconds(Minutes minutes) {
        allocate(minutes);
    }

    public Seconds(Hours hours) {
        allocate(hours);
    }
}
