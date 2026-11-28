package org.bytedeco.javacpp.chrono;

import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.MemberGetter;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.presets.chrono;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@Name({"std::chrono::high_resolution_clock"})
@Properties(inherit = {chrono.class})
public class HighResolutionClock extends Pointer {
    @MemberGetter
    public static native boolean is_steady();

    @ByVal
    public static native HighResolutionTime now();
}
