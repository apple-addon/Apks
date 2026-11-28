package org.bytedeco.javacpp.presets;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@org.bytedeco.javacpp.annotation.Properties(global = "org.bytedeco.javacpp.global.chrono", inherit = {org.bytedeco.javacpp.presets.javacpp.class}, target = "org.bytedeco.javacpp.chrono")
public class chrono implements org.bytedeco.javacpp.tools.InfoMapper {
    public chrono() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // org.bytedeco.javacpp.tools.InfoMapper
    public void map(org.bytedeco.javacpp.tools.InfoMap r5) {
            r4 = this;
            org.bytedeco.javacpp.tools.Info r4 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r0 = "std::chrono::high_resolution_clock"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            r4.<init>(r0)
            java.lang.String r0 = "HighResolutionClock"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r4 = r4.pointerTypes(r0)
            org.bytedeco.javacpp.tools.InfoMap r4 = r5.put(r4)
            org.bytedeco.javacpp.tools.Info r5 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r0 = "std::chrono::steady_clock"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            r5.<init>(r0)
            java.lang.String r0 = "SteadyClock"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r5 = r5.pointerTypes(r0)
            org.bytedeco.javacpp.tools.InfoMap r4 = r4.put(r5)
            org.bytedeco.javacpp.tools.Info r5 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r0 = "std::chrono::system_clock"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            r5.<init>(r0)
            java.lang.String r0 = "SystemClock"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r5 = r5.pointerTypes(r0)
            org.bytedeco.javacpp.tools.InfoMap r4 = r4.put(r5)
            org.bytedeco.javacpp.tools.Info r5 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r0 = "std::chrono::time_point<std::chrono::high_resolution_clock>"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            r5.<init>(r0)
            java.lang.String r0 = "HighResolutionTime"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r5 = r5.pointerTypes(r0)
            org.bytedeco.javacpp.tools.InfoMap r4 = r4.put(r5)
            org.bytedeco.javacpp.tools.Info r5 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r0 = "std::chrono::time_point<std::chrono::steady_clock>"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            r5.<init>(r0)
            java.lang.String r0 = "SteadyTime"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r5 = r5.pointerTypes(r0)
            org.bytedeco.javacpp.tools.InfoMap r4 = r4.put(r5)
            org.bytedeco.javacpp.tools.Info r5 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r0 = "std::chrono::time_point<std::chrono::system_clock>"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            r5.<init>(r0)
            java.lang.String r0 = "SystemTime"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r5 = r5.pointerTypes(r0)
            org.bytedeco.javacpp.tools.InfoMap r4 = r4.put(r5)
            org.bytedeco.javacpp.tools.Info r5 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r0 = "std::chrono::high_resolution_clock::duration"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            r5.<init>(r0)
            java.lang.String r0 = "HighResolutionDuration"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r5 = r5.pointerTypes(r0)
            org.bytedeco.javacpp.tools.InfoMap r4 = r4.put(r5)
            org.bytedeco.javacpp.tools.Info r5 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r0 = "std::chrono::steady_clock::duration"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            r5.<init>(r0)
            java.lang.String r0 = "SteadyDuration"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r5 = r5.pointerTypes(r0)
            org.bytedeco.javacpp.tools.InfoMap r4 = r4.put(r5)
            org.bytedeco.javacpp.tools.Info r5 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r0 = "std::chrono::system_clock::duration"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            r5.<init>(r0)
            java.lang.String r0 = "SystemDuration"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r5 = r5.pointerTypes(r0)
            org.bytedeco.javacpp.tools.InfoMap r4 = r4.put(r5)
            org.bytedeco.javacpp.tools.Info r5 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r0 = "std::chrono::hours"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            r5.<init>(r0)
            java.lang.String r0 = "Hours"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r5 = r5.pointerTypes(r0)
            org.bytedeco.javacpp.tools.InfoMap r4 = r4.put(r5)
            org.bytedeco.javacpp.tools.Info r5 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r0 = "std::chrono::minutes"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            r5.<init>(r0)
            java.lang.String r0 = "Minutes"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r5 = r5.pointerTypes(r0)
            org.bytedeco.javacpp.tools.InfoMap r4 = r4.put(r5)
            org.bytedeco.javacpp.tools.Info r5 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r0 = "std::chrono::duration<long,std::ratio<1> >"
            java.lang.String r1 = "std::chrono::duration<long,std::ratio<1,1> >"
            java.lang.String r2 = "std::chrono::seconds"
            java.lang.String r3 = "std::chrono::duration<long>"
            java.lang.String[] r0 = new java.lang.String[]{r2, r3, r0, r1}
            r5.<init>(r0)
            java.lang.String r0 = "Seconds"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r5 = r5.pointerTypes(r0)
            org.bytedeco.javacpp.tools.InfoMap r4 = r4.put(r5)
            org.bytedeco.javacpp.tools.Info r5 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r0 = "std::chrono::duration<long,std::milli>"
            java.lang.String r1 = "std::chrono::duration<long,std::ratio<1,1000> >"
            java.lang.String r2 = "std::chrono::milliseconds"
            java.lang.String[] r0 = new java.lang.String[]{r2, r0, r1}
            r5.<init>(r0)
            java.lang.String r0 = "Milliseconds"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r5 = r5.pointerTypes(r0)
            org.bytedeco.javacpp.tools.InfoMap r4 = r4.put(r5)
            org.bytedeco.javacpp.tools.Info r5 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r0 = "std::chrono::duration<long,std::micro>"
            java.lang.String r1 = "std::chrono::duration<long,std::ratio<1,1000000> >"
            java.lang.String r2 = "std::chrono::microseconds"
            java.lang.String[] r0 = new java.lang.String[]{r2, r0, r1}
            r5.<init>(r0)
            java.lang.String r0 = "Microseconds"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r5 = r5.pointerTypes(r0)
            org.bytedeco.javacpp.tools.InfoMap r4 = r4.put(r5)
            org.bytedeco.javacpp.tools.Info r5 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r0 = "std::chrono::duration<long,std::nano>"
            java.lang.String r1 = "std::chrono::duration<long,std::ratio<1,1000000000> >"
            java.lang.String r2 = "std::chrono::nanoseconds"
            java.lang.String[] r0 = new java.lang.String[]{r2, r0, r1}
            r5.<init>(r0)
            java.lang.String r0 = "Nanoseconds"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r5 = r5.pointerTypes(r0)
            org.bytedeco.javacpp.tools.InfoMap r4 = r4.put(r5)
            org.bytedeco.javacpp.tools.Info r5 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r0 = "std::chrono::duration<float,std::ratio<1> >"
            java.lang.String r1 = "std::chrono::duration<float,std::ratio<1,1> >"
            java.lang.String r2 = "std::chrono::duration<float>"
            java.lang.String[] r0 = new java.lang.String[]{r2, r0, r1}
            r5.<init>(r0)
            java.lang.String r0 = "SecondsFloat"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r5 = r5.pointerTypes(r0)
            org.bytedeco.javacpp.tools.InfoMap r4 = r4.put(r5)
            org.bytedeco.javacpp.tools.Info r5 = new org.bytedeco.javacpp.tools.Info
            java.lang.String r0 = "std::chrono::duration<double,std::ratio<1> >"
            java.lang.String r1 = "std::chrono::duration<double,std::ratio<1,1> >"
            java.lang.String r2 = "std::chrono::duration<double>"
            java.lang.String[] r0 = new java.lang.String[]{r2, r0, r1}
            r5.<init>(r0)
            java.lang.String r0 = "SecondsDouble"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r5 = r5.pointerTypes(r0)
            r4.put(r5)
            return
    }
}
