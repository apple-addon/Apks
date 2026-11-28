package com.apple.android.music.collection.mediaapi.fragment;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.f1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3281f1 implements androidx.compose.ui.input.pointer.PointerInputEventHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p312p1.InterfaceC5645a1 f39137a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ T0.InterfaceC2347o f39138b;

    public C3281f1(p312p1.InterfaceC5645a1 r1, T0.InterfaceC2347o r2) {
            r0 = this;
            r0.<init>()
            r0.f39137a = r1
            r0.f39138b = r2
            return
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final java.lang.Object invoke(p173i1.E r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
            r6 = this;
            K.a r3 = new K.a
            T0.o r0 = r6.f39138b
            p1.a1 r6 = r6.f39137a
            r1 = 3
            r3.<init>(r6, r1, r0)
            r1 = 0
            r2 = 0
            r5 = 7
            r0 = r7
            r4 = r8
            java.lang.Object r6 = O.n1.e(r0, r1, r2, r3, r4, r5)
            fi.a r7 = p129fi.a.COROUTINE_SUSPENDED
            if (r6 != r7) goto L18
            return r6
        L18:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}
