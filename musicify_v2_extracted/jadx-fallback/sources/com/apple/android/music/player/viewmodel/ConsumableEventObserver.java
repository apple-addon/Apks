package com.apple.android.music.player.viewmodel;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00030\u0002B5\b\u0007\u0012\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00070\u0004¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\f\u001a\u00020\u00072\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\f\u0010\rR\"\u0010\u0006\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u000eR \u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00070\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/apple/android/music/player/viewmodel/ConsumableEventObserver;", "T", "Landroidx/lifecycle/K;", "Lcom/apple/android/music/player/viewmodel/a;", "Lkotlin/Function1;", "", "handleEventAfterPeek", "", "onEventUnhandledContent", "<init>", "(Loi/l;Loi/l;)V", "event", "onChanged", "(Lcom/apple/android/music/player/viewmodel/a;)V", "Loi/l;", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ConsumableEventObserver<T> implements androidx.lifecycle.K<com.apple.android.music.player.viewmodel.a<? extends T>> {
    public static final int $stable = 0;
    private final p308oi.l<T, java.lang.Boolean> handleEventAfterPeek;
    private final p308oi.l<T, kotlin.Unit> onEventUnhandledContent;

    public ConsumableEventObserver(p308oi.l<? super T, kotlin.Unit> r3) {
            r2 = this;
            java.lang.String r0 = "onEventUnhandledContent"
            kotlin.jvm.internal.l.g(r3, r0)
            r0 = 0
            r1 = 1
            r2.<init>(r0, r3, r1, r0)
            return
    }

    public ConsumableEventObserver(p308oi.l<? super T, java.lang.Boolean> r2, p308oi.l<? super T, kotlin.Unit> r3) {
            r1 = this;
            java.lang.String r0 = "handleEventAfterPeek"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "onEventUnhandledContent"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.handleEventAfterPeek = r2
            r1.onEventUnhandledContent = r3
            return
    }

    public /* synthetic */ ConsumableEventObserver(p308oi.l r1, p308oi.l r2, int r3, kotlin.jvm.internal.C5263g r4) {
            r0 = this;
            r3 = r3 & 1
            if (r3 == 0) goto La
            Nj.B r1 = new Nj.B
            r3 = 6
            r1.<init>(r3)
        La:
            r0.<init>(r1, r2)
            return
    }

    private static final boolean _init_$lambda$0(java.lang.Object r0) {
            r0 = 1
            return r0
    }

    public static /* synthetic */ boolean a(java.lang.Object r0) {
            boolean r0 = _init_$lambda$0(r0)
            return r0
    }

    public void onChanged(com.apple.android.music.player.viewmodel.a<? extends T> r4) {
            r3 = this;
            oi.l<T, java.lang.Boolean> r0 = r3.handleEventAfterPeek
            r1 = 0
            if (r4 == 0) goto L8
            T r2 = r4.f47146a
            goto L9
        L8:
            r2 = r1
        L9:
            java.lang.Object r0 = r0.invoke(r2)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L28
            if (r4 == 0) goto L28
            boolean r0 = r4.f47147b
            if (r0 == 0) goto L1c
            goto L21
        L1c:
            r0 = 1
            r4.f47147b = r0
            T r1 = r4.f47146a
        L21:
            if (r1 == 0) goto L28
            oi.l<T, kotlin.Unit> r3 = r3.onEventUnhandledContent
            r3.invoke(r1)
        L28:
            return
    }

    @Override // androidx.lifecycle.K
    public /* bridge */ /* synthetic */ void onChanged(java.lang.Object r1) {
            r0 = this;
            com.apple.android.music.player.viewmodel.a r1 = (com.apple.android.music.player.viewmodel.a) r1
            r0.onChanged(r1)
            return
    }
}
