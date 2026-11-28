package com.apple.android.music.player.viewmodel;

import Nj.B;
import androidx.lifecycle.K;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C5263g;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00030\u0002B5\b\u0007\u0012\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00070\u0004¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\f\u001a\u00020\u00072\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\f\u0010\rR\"\u0010\u0006\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u000eR \u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00070\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/apple/android/music/player/viewmodel/ConsumableEventObserver;", "T", "Landroidx/lifecycle/K;", "Lcom/apple/android/music/player/viewmodel/a;", "Lkotlin/Function1;", "", "handleEventAfterPeek", "", "onEventUnhandledContent", "<init>", "(Loi/l;Loi/l;)V", "event", "onChanged", "(Lcom/apple/android/music/player/viewmodel/a;)V", "Loi/l;", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ConsumableEventObserver<T> implements K<a<? extends T>> {
    public static final int $stable = 0;
    private final l<T, Boolean> handleEventAfterPeek;
    private final l<T, Unit> onEventUnhandledContent;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ConsumableEventObserver(l<? super T, Unit> onEventUnhandledContent) {
        this(null, onEventUnhandledContent, 1, 0 == true ? 1 : 0);
        kotlin.jvm.internal.l.g(onEventUnhandledContent, "onEventUnhandledContent");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean _init_$lambda$0(Object obj) {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ConsumableEventObserver(l<? super T, Boolean> handleEventAfterPeek, l<? super T, Unit> onEventUnhandledContent) {
        kotlin.jvm.internal.l.g(handleEventAfterPeek, "handleEventAfterPeek");
        kotlin.jvm.internal.l.g(onEventUnhandledContent, "onEventUnhandledContent");
        this.handleEventAfterPeek = handleEventAfterPeek;
        this.onEventUnhandledContent = onEventUnhandledContent;
    }

    @Override // androidx.lifecycle.K
    public void onChanged(a<? extends T> event) {
        T t9 = null;
        if (!this.handleEventAfterPeek.invoke(event != null ? event.f47146a : null).booleanValue() || event == null) {
            return;
        }
        if (!event.f47147b) {
            event.f47147b = true;
            t9 = event.f47146a;
        }
        if (t9 != null) {
            this.onEventUnhandledContent.invoke(t9);
        }
    }

    public /* synthetic */ ConsumableEventObserver(l lVar, l lVar2, int i10, C5263g c5263g) {
        this((i10 & 1) != 0 ? new B(6) : lVar, lVar2);
    }
}
