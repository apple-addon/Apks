package Sb;

/* JADX INFO: renamed from: Sb.n0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2244n0 implements androidx.compose.ui.input.pointer.PointerInputEventHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Sb.S0 f20325a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f20326b;

    public C2244n0(Sb.S0 r1, java.lang.String r2) {
            r0 = this;
            r0.<init>()
            r0.f20325a = r1
            r0.f20326b = r2
            return
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final java.lang.Object invoke(p173i1.E r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
            r6 = this;
            Aa.i r1 = new Aa.i
            java.lang.String r0 = r6.f20326b
            Sb.S0 r6 = r6.f20325a
            r2 = 1
            r1.<init>(r6, r2, r0)
            G5.f r2 = new G5.f
            r0 = 3
            r2.<init>(r6, r0)
            Ba.J r3 = new Ba.J
            r3.<init>(r6, r0)
            Sb.m0 r4 = new Sb.m0
            r0 = 0
            r4.<init>(r6, r0)
            float r6 = O.S.f13850a
            O.O r0 = new O.O
            r5 = 0
            r0.<init>(r1, r2, r3, r4, r5)
            java.lang.Object r6 = O.C1755i0.b(r7, r0, r8)
            fi.a r7 = p129fi.a.COROUTINE_SUSPENDED
            if (r6 != r7) goto L2c
            goto L2e
        L2c:
            kotlin.Unit r6 = kotlin.Unit.f62964a
        L2e:
            if (r6 != r7) goto L31
            return r6
        L31:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}
