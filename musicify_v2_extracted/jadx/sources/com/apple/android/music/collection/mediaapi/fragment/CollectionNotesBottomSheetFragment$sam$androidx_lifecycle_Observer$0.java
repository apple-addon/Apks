package com.apple.android.music.collection.mediaapi.fragment;

import kotlin.Metadata;
import kotlin.jvm.internal.InterfaceC5264h;
import p020ai.InterfaceC2826f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class CollectionNotesBottomSheetFragment$sam$androidx_lifecycle_Observer$0 implements androidx.lifecycle.K, InterfaceC5264h {
    private final /* synthetic */ p308oi.l function;

    public CollectionNotesBottomSheetFragment$sam$androidx_lifecycle_Observer$0(p308oi.l function) {
        kotlin.jvm.internal.l.g(function, "function");
        this.function = function;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof androidx.lifecycle.K) && (obj instanceof InterfaceC5264h)) {
            return kotlin.jvm.internal.l.c(getFunctionDelegate(), ((InterfaceC5264h) obj).getFunctionDelegate());
        }
        return false;
    }

    @Override // kotlin.jvm.internal.InterfaceC5264h
    public final InterfaceC2826f<?> getFunctionDelegate() {
        return this.function;
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }

    @Override // androidx.lifecycle.K
    public final /* synthetic */ void onChanged(Object obj) {
        this.function.invoke(obj);
    }
}
