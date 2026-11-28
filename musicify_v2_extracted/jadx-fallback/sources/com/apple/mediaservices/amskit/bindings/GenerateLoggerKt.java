package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"generateLogger", "", "Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;", "AMSKit_fullRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class GenerateLoggerKt {
    public static final void generateLogger(com.apple.mediaservices.amskit.bindings.CollectInfoMaps r9) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r9, r0)
            java.lang.String r0 = "AMSCore::Log::Categories::All"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r9.Info(r0)
            r0.skip()
            java.lang.String r0 = "AMSCore::Log::Level"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r9.Info(r0)
            org.bytedeco.javacpp.tools.Info r0 = r0.enumerate()
            java.lang.String r1 = "@Cast(\"AMSCore::Log::Level\")"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r0 = r0.annotations(r1)
            java.lang.String r1 = "byte"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            r0.pointerTypes(r1)
            java.lang.String r0 = "AMSCore::Log::Logger"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r9.Info(r0)
            java.lang.String r1 = "AMSCoreLogger"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            r0.pointerTypes(r1)
            java.lang.String r7 = "error"
            java.lang.String r8 = "fatal"
            java.lang.String r2 = "observe"
            java.lang.String r3 = "verbose"
            java.lang.String r4 = "debug"
            java.lang.String r5 = "info"
            java.lang.String r6 = "warn"
            java.lang.String[] r0 = new java.lang.String[]{r2, r3, r4, r5, r6, r7, r8}
            java.util.List r0 = p042bi.o.t(r0)
            java.util.Iterator r0 = r0.iterator()
        L60:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L7e
            java.lang.Object r1 = r0.next()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r2 = "AMSCore::Log::Logger::"
            java.lang.String r1 = A.b.e(r2, r1)
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r9.Info(r1)
            r1.skip()
            goto L60
        L7e:
            return
    }
}
