package Pf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class j extends Pf.h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Of.g f15438b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Pf.p f15439c;

    public j(Pf.p r1, Ve.l r2, Of.g r3) {
            r0 = this;
            r0.f15439c = r1
            r0.f15438b = r3
            r0.<init>(r2)
            return
    }

    @Override // Pf.h
    public final void a() {
            r7 = this;
            Pf.p r0 = r7.f15439c
            Pf.e r1 = r0.f15457m
            java.util.ArrayList r2 = r0.f15449d
            Of.g r7 = r7.f15438b
            r3 = 0
            Pf.g r4 = r0.f15447b
            if (r1 != 0) goto L59
            boolean r1 = r0.f15452g
            if (r1 != 0) goto L59
            java.lang.String r1 = "Initiate binding to the service."
            java.lang.Object[] r5 = new java.lang.Object[r3]
            r4.a(r1, r5)
            r2.add(r7)
            Pf.o r7 = new Pf.o
            r7.<init>(r0)
            r0.l = r7
            r1 = 1
            r0.f15452g = r1
            android.content.Context r5 = r0.f15446a
            android.content.Intent r6 = r0.f15453h
            boolean r7 = r5.bindService(r6, r7, r1)
            if (r7 != 0) goto L58
            java.lang.Object[] r7 = new java.lang.Object[r3]
            java.lang.String r1 = "Failed to bind to the service."
            r4.a(r1, r7)
            r0.f15452g = r3
            java.util.Iterator r7 = r2.iterator()
        L3c:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L55
            java.lang.Object r0 = r7.next()
            Pf.h r0 = (Pf.h) r0
            Pf.q r3 = new Pf.q
            r3.<init>(r1)
            Ve.l r0 = r0.f15436a
            if (r0 == 0) goto L3c
            r0.c(r3)
            goto L3c
        L55:
            r2.clear()
        L58:
            return
        L59:
            boolean r0 = r0.f15452g
            if (r0 == 0) goto L68
            java.lang.String r0 = "Waiting to bind to the service."
            java.lang.Object[] r1 = new java.lang.Object[r3]
            r4.a(r0, r1)
            r2.add(r7)
            return
        L68:
            r7.run()
            return
    }
}
