package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class M1 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Re.I1 f17477a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.String f17478b;

    @Override // java.lang.Runnable
    public final void run() {
            r3 = this;
            Re.I1 r0 = r3.f17477a
            Re.R0 r1 = r0.f18141a
            Re.b0 r1 = r1.o()
            java.lang.String r2 = r1.f17714Q
            java.lang.String r3 = r3.f17478b
            if (r2 == 0) goto L16
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L16
            r2 = 1
            goto L17
        L16:
            r2 = 0
        L17:
            r1.f17714Q = r3
            if (r2 == 0) goto L24
            Re.R0 r3 = r0.f18141a
            Re.b0 r3 = r3.o()
            r3.r()
        L24:
            return
    }
}
