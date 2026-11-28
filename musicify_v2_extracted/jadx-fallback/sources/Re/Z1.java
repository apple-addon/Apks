package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Z1 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f17688a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Re.I1 f17689b;

    public Z1(Re.I1 r1, boolean r2) {
            r0 = this;
            r0.<init>()
            r0.f17688a = r2
            r0.f17689b = r1
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r7 = this;
            Re.I1 r0 = r7.f17689b
            Re.R0 r1 = r0.f18141a
            boolean r1 = r1.i()
            Re.R0 r2 = r0.f18141a
            java.lang.Boolean r3 = r2.f17590d0
            r4 = 0
            r5 = 1
            if (r3 == 0) goto L1a
            java.lang.Boolean r2 = r2.f17590d0
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto L1a
            r2 = r5
            goto L1b
        L1a:
            r2 = r4
        L1b:
            Re.R0 r3 = r0.f18141a
            boolean r7 = r7.f17688a
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r7)
            r3.f17590d0 = r6
            if (r2 != r7) goto L39
            Re.R0 r2 = r0.f18141a
            Re.m0 r2 = r2.f17600j
            Re.R0.h(r2)
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r7)
            Re.o0 r2 = r2.f17987H
            java.lang.String r6 = "Default data collection state already set to"
            r2.a(r3, r6)
        L39:
            Re.R0 r2 = r0.f18141a
            boolean r2 = r2.i()
            if (r2 == r1) goto L58
            Re.R0 r2 = r0.f18141a
            boolean r2 = r2.i()
            Re.R0 r3 = r0.f18141a
            java.lang.Boolean r6 = r3.f17590d0
            if (r6 == 0) goto L56
            java.lang.Boolean r3 = r3.f17590d0
            boolean r3 = r3.booleanValue()
            if (r3 == 0) goto L56
            r4 = r5
        L56:
            if (r2 == r4) goto L6e
        L58:
            Re.R0 r2 = r0.f18141a
            Re.m0 r2 = r2.f17600j
            Re.R0.h(r2)
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r7)
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            Re.o0 r2 = r2.l
            java.lang.String r3 = "Default data collection is different than actual status"
            r2.c(r3, r7, r1)
        L6e:
            r0.I()
            return
    }
}
