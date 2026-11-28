package com.apple.android.music.utils;

/* JADX INFO: renamed from: com.apple.android.music.utils.f0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C4148f0 implements androidx.compose.ui.input.pointer.PointerInputEventHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ T0.InterfaceC2347o f51263a;

    public C4148f0(T0.InterfaceC2347o r1) {
            r0 = this;
            r0.<init>()
            r0.f51263a = r1
            return
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final java.lang.Object invoke(p173i1.E r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
            r6 = this;
            R4.j r3 = new R4.j
            T0.o r6 = r6.f51263a
            r0 = 8
            r3.<init>(r6, r0)
            r1 = 0
            r2 = 0
            r5 = 7
            r0 = r7
            r4 = r8
            java.lang.Object r6 = O.n1.e(r0, r1, r2, r3, r4, r5)
            fi.a r7 = p129fi.a.COROUTINE_SUSPENDED
            if (r6 != r7) goto L17
            return r6
        L17:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}
