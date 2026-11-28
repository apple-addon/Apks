package Wb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class u implements androidx.compose.ui.input.pointer.PointerInputEventHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Wb.A f24949a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Wb.s f24950b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f24951c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Nj.G f24952d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Wb.C2668b f24953e;

    public u(Wb.A r1, Wb.s r2, int r3, Nj.G r4, Wb.C2668b r5) {
            r0 = this;
            r0.<init>()
            r0.f24949a = r1
            r0.f24950b = r2
            r0.f24951c = r3
            r0.f24952d = r4
            r0.f24953e = r5
            return
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final java.lang.Object invoke(p173i1.E r9, kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
            r8 = this;
            Wi.v r4 = new Wi.v
            r0 = 1
            r4.<init>(r0)
            Wb.w r0 = new Wb.w
            r7 = 0
            Wb.s r1 = r8.f24950b
            int r2 = r8.f24951c
            Wb.A r3 = r8.f24949a
            Nj.G r5 = r8.f24952d
            Wb.b r6 = r8.f24953e
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            java.lang.Object r8 = O.C1755i0.b(r9, r0, r10)
            fi.a r9 = p129fi.a.COROUTINE_SUSPENDED
            if (r8 != r9) goto L1f
            goto L21
        L1f:
            kotlin.Unit r8 = kotlin.Unit.f62964a
        L21:
            if (r8 != r9) goto L24
            return r8
        L24:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
    }
}
