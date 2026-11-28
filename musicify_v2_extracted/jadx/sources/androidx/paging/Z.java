package androidx.paging;

import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.paging.PagingDataPresenter$collectFrom$2$1$2", f = "PagingDataPresenter.kt", l = {141, BR.hasPrevious, BR.hideEllipse, BR.hideSchedule, BR.isFirst, BR.isGreyedOut}, m = "invokeSuspend")
public final class Z extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f32670a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C<Object> f32671b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Y<Object> f32672c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ W<Object> f32673d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Z(C<Object> c10, Y<Object> y10, W<Object> w, Continuation<? super Z> continuation) {
        super(2, continuation);
        this.f32671b = c10;
        this.f32672c = y10;
        this.f32673d = w;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new Z(this.f32671b, this.f32672c, this.f32673d, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((Z) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x009b  */
    /* JADX WARN: Code duplicated, block: B:26:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:29:0x00b6 A[PHI: r9
      0x00b6: PHI (r9v4 androidx.paging.Z) = (r9v0 androidx.paging.Z), (r9v0 androidx.paging.Z), (r9v5 androidx.paging.Z) binds: [B:25:0x00a9, B:27:0x00b2, B:9:0x0023] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:69:0x0168  */
    /* JADX WARN: Code duplicated, block: B:71:0x016e  */
    /* JADX WARN: Code duplicated, block: B:74:0x0182  */
    /* JADX WARN: Code duplicated, block: B:76:0x0186  */
    /* JADX WARN: Code duplicated, block: B:78:0x0196  */
    /* JADX WARN: Code duplicated, block: B:81:0x01a0 A[PHI: r9
      0x01a0: PHI (r9v8 androidx.paging.Z) = (r9v0 androidx.paging.Z), (r9v0 androidx.paging.Z), (r9v9 androidx.paging.Z) binds: [B:77:0x0194, B:79:0x019d, B:7:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:85:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:87:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:90:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:94:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:97:0x0200 A[LOOP:0: B:95:0x01fa->B:97:0x0200, LOOP_END] */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0069, code lost:
    
        if (androidx.paging.Y.a(r3, r4, 0, 0, false, null, null, r10, r12) == r0) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0095, code lost:
    
        if (androidx.paging.Y.a(r1, r2, r3, r4, true, r6, r7, r8, r9) == r0) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00c6, code lost:
    
        if (r12.b() == r0) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x01b0, code lost:
    
        if (r12.b() == r0) goto L83;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p150gi.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            Method dump skipped, instruction units count: 544
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.paging.Z.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
