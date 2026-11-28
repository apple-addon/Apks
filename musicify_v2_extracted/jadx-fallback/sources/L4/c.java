package L4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements java.util.function.Function {
    @Override // java.util.function.Function
    public final java.lang.Object apply(java.lang.Object r4) {
            r3 = this;
            B3.a r4 = (B3.a) r4
            int r3 = r4.f839f
            r0 = 1065353216(0x3f800000, float:1.0)
            if (r3 != 0) goto L27
            float r1 = r4.f838e
            r2 = 1061997773(0x3f4ccccd, float:0.8)
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 < 0) goto L27
            int r1 = r4.f840g
            if (r1 != 0) goto L27
            B3.a$a r3 = r4.a()
            r3.f855e = r0
            int r4 = r4.f839f
            r3.f856f = r4
            r4 = 2
            r3.f857g = r4
            B3.a r3 = r3.a()
            return r3
        L27:
            r1 = 1
            if (r3 != r1) goto L4c
            r3 = 1045220557(0x3e4ccccd, float:0.2)
            float r1 = r4.f841h
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r3 > 0) goto L4c
            float r3 = r4.f843j
            r2 = -8388609(0xffffffffff7fffff, float:-3.4028235E38)
            int r3 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r3 != 0) goto L4c
            B3.a$a r3 = r4.a()
            float r0 = r0 - r1
            r4 = 1036831949(0x3dcccccd, float:0.1)
            float r0 = r0 - r4
            r3.l = r0
            B3.a r3 = r3.a()
            return r3
        L4c:
            return r4
    }
}
