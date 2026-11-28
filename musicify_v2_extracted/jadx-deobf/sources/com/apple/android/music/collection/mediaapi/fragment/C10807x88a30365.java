package com.apple.android.music.collection.mediaapi.fragment;

import ai.InterfaceC8529f;
import androidx.lifecycle.InterfaceC9141K;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import kotlin.jvm.internal.InterfaceC19977h;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.CollectionNotesBottomSheetFragment$sam$androidx_lifecycle_Observer$0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class C10807x88a30365 implements InterfaceC9141K, InterfaceC19977h {
    private final /* synthetic */ InterfaceC21233l function;

    public C10807x88a30365(InterfaceC21233l function) {
        C19981l.m26525g(function, "function");
        this.function = function;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof InterfaceC9141K) && (obj instanceof InterfaceC19977h)) {
            return C19981l.m26521c(getFunctionDelegate(), ((InterfaceC19977h) obj).getFunctionDelegate());
        }
        return false;
    }

    @Override // kotlin.jvm.internal.InterfaceC19977h
    public final InterfaceC8529f<?> getFunctionDelegate() {
        return this.function;
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }

    @Override // androidx.lifecycle.InterfaceC9141K
    public final /* synthetic */ void onChanged(Object obj) {
        this.function.invoke(obj);
    }
}
