package com.apple.mediaservices.amskit.idms;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u001d\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0086\b\u001a&\u0010\u0006\u001a\u00020\u00012\u000e\u0010\u0007\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\b2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\n¨\u0006\u000b"}, d2 = {"scheduleIdMSLiveness", "", "W", "Lcom/apple/mediaservices/amskit/idms/LivenessWorker;", "application", "Landroid/content/Context;", "scheduleNextLiveness", "workerClass", "Ljava/lang/Class;", "nextTimePoint", "Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;", "AMSKit_fullRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class LivenessWorkerKt {
    public static final <W extends com.apple.mediaservices.amskit.idms.LivenessWorker> void scheduleIdMSLiveness(android.content.Context r1) {
            java.lang.String r0 = "application"
            kotlin.jvm.internal.l.g(r1, r0)
            kotlin.jvm.internal.l.l()
            r1 = 0
            throw r1
    }

    public static final void scheduleNextLiveness(java.lang.Class<? extends com.apple.mediaservices.amskit.idms.LivenessWorker> r20, android.content.Context r21, com.apple.mediaservices.amskit.bindings.Chrono.TimePoint r22) {
            r0 = r20
            java.lang.String r1 = "workerClass"
            kotlin.jvm.internal.l.g(r0, r1)
            java.lang.String r1 = "application"
            r2 = r21
            kotlin.jvm.internal.l.g(r2, r1)
            java.lang.String r1 = "nextTimePoint"
            r3 = r22
            kotlin.jvm.internal.l.g(r3, r1)
            long r4 = java.lang.System.currentTimeMillis()
            long r6 = r3.toMs()
            long r6 = r6 - r4
            r3 = 0
            int r1 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            if (r1 >= 0) goto L25
            r6 = r3
        L25:
            r1 = 1000(0x3e8, float:1.401E-42)
            long r3 = (long) r1
            long r3 = r6 / r3
            androidx.work.impl.utils.h r1 = new androidx.work.impl.utils.h
            M5.s r1 = M5.s.NOT_REQUIRED
            java.util.LinkedHashSet r1 = new java.util.LinkedHashSet
            r1.<init>()
            M5.s r10 = M5.s.CONNECTED
            java.lang.String r3 = "networkType"
            kotlin.jvm.internal.l.g(r10, r3)
            androidx.work.impl.utils.h r9 = new androidx.work.impl.utils.h
            r3 = 0
            r9.<init>(r3)
            java.util.Set r19 = p042bi.v.R0(r1)
            M5.e r8 = new M5.e
            r12 = 0
            r15 = -1
            r11 = 0
            r13 = 0
            r14 = 0
            r17 = r15
            r8.<init>(r9, r10, r11, r12, r13, r14, r15, r17, r19)
            M5.u$a r1 = new M5.u$a
            r1.<init>(r0)
            U5.z r0 = r1.f12244b
            r0.f22178j = r8
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.MILLISECONDS
            M5.E$a r0 = r1.d(r6, r0)
            M5.u$a r0 = (M5.u.a) r0
            M5.E r0 = r0.a()
            M5.u r0 = (M5.u) r0
            N5.Z r1 = N5.Z.f(r2)
            java.lang.String r2 = "getInstance(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            M5.j r2 = M5.j.REPLACE
            java.lang.String r3 = "heartbeat"
            r1.a(r3, r2, r0)
            return
    }
}
