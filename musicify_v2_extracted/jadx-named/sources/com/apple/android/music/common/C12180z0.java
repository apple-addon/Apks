package com.apple.android.music.common;

import android.os.Bundle;
import androidx.fragment.app.ComponentCallbacksC9028o;
import com.apple.android.music.common.actionsheet.ReactionsViewModel;
import kotlin.jvm.internal.C19981l;
import p005A5.AbstractC0066b;

/* JADX INFO: renamed from: com.apple.android.music.common.z0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12180z0 extends AbstractC0066b {

    /* JADX INFO: renamed from: l */
    public final ReactionsViewModel f43905l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12180z0(ReactionsFragment reactionsFragment, ReactionsViewModel vm) {
        super(reactionsFragment);
        C19981l.m26525g(vm, "vm");
        this.f43905l = vm;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9405f
    /* JADX INFO: renamed from: d */
    public final int mo8627d() {
        return this.f43905l.getReactionList().size() + 1;
    }

    @Override // p005A5.AbstractC0066b
    /* JADX INFO: renamed from: y */
    public final ComponentCallbacksC9028o mo203y(int i10) {
        C11506I c11506i = new C11506I();
        Bundle bundle = new Bundle();
        bundle.putInt("position", i10);
        c11506i.setArguments(bundle);
        return c11506i;
    }
}
