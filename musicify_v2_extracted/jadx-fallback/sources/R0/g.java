package R0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g extends kotlin.jvm.internal.n implements p308oi.l<R0.h, p291o1.K0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ R0.d f16293a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ R0.h f16294b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.B f16295c;

    public g(R0.d r1, R0.h r2, kotlin.jvm.internal.B r3) {
            r0 = this;
            r0.f16293a = r1
            r0.f16294b = r2
            r0.f16295c = r3
            r1 = 1
            r0.<init>(r1)
            return
    }

    @Override // p308oi.l
    public final p291o1.K0 invoke(R0.h r5) {
            r4 = this;
            R0.h r5 = (R0.h) r5
            boolean r0 = r5.f14366H
            if (r0 != 0) goto L9
            o1.K0 r4 = p291o1.K0.SkipSubtreeAndContinueTraversal
            return r4
        L9:
            R0.k r0 = r5.f16299T
            if (r0 != 0) goto Le
            goto L13
        Le:
            java.lang.String r0 = "DragAndDropTarget self reference must be null at the start of a drag and drop session"
            p234l1.a.b(r0)
        L13:
            oi.l<R0.d, R0.k> r0 = r5.f16296L
            if (r0 == 0) goto L20
            R0.d r1 = r4.f16293a
            java.lang.Object r0 = r0.invoke(r1)
            R0.k r0 = (R0.k) r0
            goto L21
        L20:
            r0 = 0
        L21:
            r5.f16299T = r0
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L29
            r0 = r2
            goto L2a
        L29:
            r0 = r1
        L2a:
            if (r0 == 0) goto L3c
            R0.h r3 = r4.f16294b
            r3.getClass()
            o1.q0 r3 = p291o1.C5571k.h(r3)
            R0.e r3 = r3.getDragAndDropManager()
            r3.a(r5)
        L3c:
            kotlin.jvm.internal.B r4 = r4.f16295c
            boolean r5 = r4.f62965a
            if (r5 != 0) goto L44
            if (r0 == 0) goto L45
        L44:
            r1 = r2
        L45:
            r4.f62965a = r1
            o1.K0 r4 = p291o1.K0.ContinueTraversal
            return r4
    }
}
