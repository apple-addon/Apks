package P;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c implements Re.InterfaceC1976s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f15198a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f15199b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f15200c;

    public c(Re.c4 r1, java.lang.String r2, java.util.ArrayList r3) {
            r0 = this;
            r0.<init>()
            r0.f15198a = r2
            r0.f15199b = r3
            r0.f15200c = r1
            return
    }

    public c(X.C2677d r1, X.r r2, X.O r3) {
            r0 = this;
            r0.<init>()
            r0.f15198a = r1
            r0.f15199b = r2
            r0.f15200c = r3
            return
    }

    @Override // Re.InterfaceC1976s0
    public void a(java.lang.String r8, int r9, java.io.IOException r10, byte[] r11, java.util.Map r12) {
            r7 = this;
            java.lang.Object r8 = r7.f15199b
            r6 = r8
            java.util.ArrayList r6 = (java.util.ArrayList) r6
            java.lang.Object r8 = r7.f15200c
            r0 = r8
            Re.c4 r0 = (Re.c4) r0
            r1 = 1
            java.lang.Object r7 = r7.f15198a
            r5 = r7
            java.lang.String r5 = (java.lang.String) r5
            r2 = r9
            r3 = r10
            r4 = r11
            r0.C(r1, r2, r3, r4, r5, r6)
            return
    }
}
