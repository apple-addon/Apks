package H;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Z extends kotlin.jvm.internal.n implements p308oi.l<I.r, V0.C2558y> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ W0.c f5727a;

    public Z(W0.c r1) {
            r0 = this;
            r0.f5727a = r1
            r1 = 1
            r0.<init>(r1)
            return
    }

    @Override // p308oi.l
    public final V0.C2558y invoke(I.r r9) {
            r8 = this;
            I.r r9 = (I.r) r9
            float r0 = r9.f6841b
            r1 = 0
            int r2 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r2 >= 0) goto La
            r0 = r1
        La:
            r2 = 1065353216(0x3f800000, float:1.0)
            int r3 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r3 <= 0) goto L11
            r0 = r2
        L11:
            float r3 = r9.f6842c
            r4 = -1090519040(0xffffffffbf000000, float:-0.5)
            int r5 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r5 >= 0) goto L1a
            r3 = r4
        L1a:
            r5 = 1056964608(0x3f000000, float:0.5)
            int r6 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r6 <= 0) goto L21
            r3 = r5
        L21:
            float r6 = r9.f6843d
            int r7 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r7 >= 0) goto L28
            goto L29
        L28:
            r4 = r6
        L29:
            int r6 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r6 <= 0) goto L2e
            goto L2f
        L2e:
            r5 = r4
        L2f:
            float r9 = r9.f6840a
            int r4 = (r9 > r1 ? 1 : (r9 == r1 ? 0 : -1))
            if (r4 >= 0) goto L36
            goto L37
        L36:
            r1 = r9
        L37:
            int r9 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r9 <= 0) goto L3c
            goto L3d
        L3c:
            r2 = r1
        L3d:
            W0.l r9 = W0.e.f24683x
            long r0 = F3.m.b(r0, r3, r5, r2, r9)
            W0.c r8 = r8.f5727a
            long r8 = V0.C2558y.a(r0, r8)
            V0.y r0 = new V0.y
            r0.<init>(r8)
            return r0
    }
}
