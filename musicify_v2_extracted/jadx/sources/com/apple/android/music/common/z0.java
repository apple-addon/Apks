package com.apple.android.music.common;

import android.os.Bundle;
import androidx.fragment.app.ComponentCallbacksC2867o;
import com.apple.android.music.common.actionsheet.ReactionsViewModel;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class z0 extends A5.b {
    public final ReactionsViewModel l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(ReactionsFragment reactionsFragment, ReactionsViewModel vm) {
        super(reactionsFragment);
        kotlin.jvm.internal.l.g(vm, "vm");
        this.l = vm;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final int d() {
        return this.l.getReactionList().size() + 1;
    }

    @Override // A5.b
    public final ComponentCallbacksC2867o y(int i10) {
        I i11 = new I();
        Bundle bundle = new Bundle();
        bundle.putInt("position", i10);
        i11.setArguments(bundle);
        return i11;
    }
}
