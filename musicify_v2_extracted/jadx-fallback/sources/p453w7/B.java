package p453w7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.collection2.composables.playlist.PlaylistEditMainSheetViewKt$MainSheetView$reorderableLazyListState$1$1", f = "PlaylistEditMainSheetView.kt", l = {}, m = "invokeSuspend")
public final class B extends p150gi.i implements p308oi.r<Nj.G, U.InterfaceC2412l, U.InterfaceC2412l, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ U.InterfaceC2412l f80350a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ U.InterfaceC2412l f80351b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p308oi.p<java.lang.Integer, java.lang.Integer, kotlin.Unit> f80352c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p069d1.a f80353d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0<java.util.List<java.lang.Integer>> f80354e;

    public B(p308oi.p<? super java.lang.Integer, ? super java.lang.Integer, kotlin.Unit> r1, p069d1.a r2, p506z0.InterfaceC7000t0<java.util.List<java.lang.Integer>> r3, kotlin.coroutines.Continuation<? super p453w7.B> r4) {
            r0 = this;
            r0.f80352c = r1
            r0.f80353d = r2
            r0.f80354e = r3
            r1 = 4
            r0.<init>(r1, r4)
            return
    }

    @Override // p308oi.r
    public final java.lang.Object invoke(Nj.G r3, U.InterfaceC2412l r4, U.InterfaceC2412l r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
            r2 = this;
            Nj.G r3 = (Nj.G) r3
            U.l r4 = (U.InterfaceC2412l) r4
            U.l r5 = (U.InterfaceC2412l) r5
            kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6
            w7.B r3 = new w7.B
            oi.p<java.lang.Integer, java.lang.Integer, kotlin.Unit> r0 = r2.f80352c
            d1.a r1 = r2.f80353d
            z0.t0<java.util.List<java.lang.Integer>> r2 = r2.f80354e
            r3.<init>(r0, r1, r2, r6)
            r3.f80350a = r4
            r3.f80351b = r5
            kotlin.Unit r2 = kotlin.Unit.f62964a
            java.lang.Object r2 = r3.invokeSuspend(r2)
            return r2
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            r4 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r5)
            U.l r5 = r4.f80350a
            U.l r0 = r4.f80351b
            int r5 = r5.getIndex()
            int r5 = r5 + (-1)
            int r0 = r0.getIndex()
            int r0 = r0 + (-1)
            z0.t0<java.util.List<java.lang.Integer>> r1 = r4.f80354e
            java.lang.Object r2 = r1.getValue()
            java.util.List r2 = (java.util.List) r2
            java.util.Collection r2 = (java.util.Collection) r2
            java.util.ArrayList r2 = p042bi.v.O0(r2)
            java.lang.Object r3 = r2.remove(r5)
            r2.add(r0, r3)
            r1.setValue(r2)
            java.lang.Integer r1 = new java.lang.Integer
            r1.<init>(r5)
            java.lang.Integer r5 = new java.lang.Integer
            r5.<init>(r0)
            oi.p<java.lang.Integer, java.lang.Integer, kotlin.Unit> r0 = r4.f80352c
            r0.invoke(r1, r5)
            d1.a r4 = r4.f80353d
            r5 = 27
            r4.a(r5)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
