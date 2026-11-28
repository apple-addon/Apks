package org.bytedeco.javacpp.chrono;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@org.bytedeco.javacpp.annotation.Name({"std::chrono::system_clock"})
@org.bytedeco.javacpp.annotation.Properties(inherit = {org.bytedeco.javacpp.presets.chrono.class})
public class SystemClock extends org.bytedeco.javacpp.Pointer {
    public SystemClock() {
            r0 = this;
            r0.<init>()
            return
    }

    @org.bytedeco.javacpp.annotation.ByVal
    public static native org.bytedeco.javacpp.chrono.SystemTime from_time_t(@org.bytedeco.javacpp.annotation.Cast({"time_t"}) long r0);

    @org.bytedeco.javacpp.annotation.ByVal
    public static native org.bytedeco.javacpp.chrono.SystemTime now();

    @org.bytedeco.javacpp.annotation.Cast({"time_t"})
    public static native long to_time_t(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const org.bytedeco.javacpp.chrono.SystemTime r0);
}
