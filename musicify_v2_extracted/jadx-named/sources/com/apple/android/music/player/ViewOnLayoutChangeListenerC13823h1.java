package com.apple.android.music.player;

import android.view.View;
import p457W.C7340n;

/* JADX INFO: renamed from: com.apple.android.music.player.h1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class ViewOnLayoutChangeListenerC13823h1 implements View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C7340n f48224a;

    public ViewOnLayoutChangeListenerC13823h1(C7340n c7340n) {
        this.f48224a = c7340n;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        view.removeOnLayoutChangeListener(this);
        this.f48224a.invoke(view);
    }
}
