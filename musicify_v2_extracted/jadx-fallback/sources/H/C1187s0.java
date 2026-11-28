package H;

/* JADX INFO: renamed from: H.s0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1187s0 extends kotlin.jvm.internal.n implements p308oi.l<V0.M, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ I.C0.a.C0066a f5880a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ I.C0.a.C0066a f5881b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ I.C0.a.C0066a f5882c;

    public C1187s0(I.C0.a.C0066a r1, I.C0.a.C0066a r2, I.C0.a.C0066a r3) {
            r0 = this;
            r0.f5880a = r1
            r0.f5881b = r2
            r0.f5882c = r3
            r1 = 1
            r0.<init>(r1)
            return
    }

    @Override // p308oi.l
    public final kotlin.Unit invoke(V0.M r4) {
            r3 = this;
            V0.M r4 = (V0.M) r4
            r0 = 1065353216(0x3f800000, float:1.0)
            I.C0$a$a r1 = r3.f5880a
            if (r1 == 0) goto L13
            java.lang.Object r1 = r1.getValue()
            java.lang.Number r1 = (java.lang.Number) r1
            float r1 = r1.floatValue()
            goto L14
        L13:
            r1 = r0
        L14:
            r4.r(r1)
            I.C0$a$a r1 = r3.f5881b
            if (r1 == 0) goto L26
            java.lang.Object r2 = r1.getValue()
            java.lang.Number r2 = (java.lang.Number) r2
            float r2 = r2.floatValue()
            goto L27
        L26:
            r2 = r0
        L27:
            r4.r0(r2)
            if (r1 == 0) goto L36
            java.lang.Object r0 = r1.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
        L36:
            r4.f1(r0)
            I.C0$a$a r3 = r3.f5882c
            if (r3 == 0) goto L46
            java.lang.Object r3 = r3.getValue()
            V0.l0 r3 = (V0.l0) r3
            long r0 = r3.f23290a
            goto L48
        L46:
            long r0 = V0.l0.f23288b
        L48:
            r4.y0(r0)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
