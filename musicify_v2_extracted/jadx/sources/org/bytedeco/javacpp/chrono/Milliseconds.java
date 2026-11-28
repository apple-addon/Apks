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
@Name({"std::chrono::milliseconds"})
@Properties(inherit = {chrono.class})
public class Milliseconds extends Pointer {
    public Milliseconds() {
        allocate();
    }

    private native void allocate();

    private native void allocate(long j10);

    private native void allocate(@ByRef @Const Hours hours);

    private native void allocate(@ByRef @Const Minutes minutes);

    private native void allocate(@ByRef @Const Seconds seconds);

    @ByVal
    public static native Milliseconds max();

    @ByVal
    public static native Milliseconds min();

    @ByVal
    @Name({"zero"})
    public static native Milliseconds zero_();

    @ByRef
    @Name({"operator+="})
    public native Milliseconds addPut(@ByRef @Const Milliseconds milliseconds);

    public native long count();

    @ByRef
    @Name({"operator--"})
    public native Milliseconds decrement();

    @ByRef
    @Name({"operator++"})
    public native Milliseconds increment();

    @ByRef
    @Name({"operator%="})
    public native Milliseconds modPut(@ByRef @Const long j10);

    @ByRef
    @Name({"operator%="})
    public native Milliseconds modPut(@ByRef @Const Milliseconds milliseconds);

    @ByRef
    @Name({"operator*="})
    public native Milliseconds multiplyPut(@ByRef @Const long j10);

    @ByVal
    @Name({"operator-"})
    public native Milliseconds negate();

    @ByRef
    @Name({"operator="})
    public native Milliseconds put(@ByRef @Const Milliseconds milliseconds);

    @ByRef
    @Name({"operator-="})
    public native Milliseconds subtractPut(@ByRef @Const Milliseconds milliseconds);

    public Milliseconds(long j10) {
        allocate(j10);
    }

    public Milliseconds(Seconds seconds) {
        allocate(seconds);
    }

    public Milliseconds(Minutes minutes) {
        allocate(minutes);
    }

    public Milliseconds(Hours hours) {
        allocate(hours);
    }
}
