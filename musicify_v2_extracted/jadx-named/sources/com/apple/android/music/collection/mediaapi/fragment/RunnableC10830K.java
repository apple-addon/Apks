package com.apple.android.music.collection.mediaapi.fragment;

import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.CompoundButton;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.K */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RunnableC10830K implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f39932a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ View f39933b;

    public /* synthetic */ RunnableC10830K(View view, int i10) {
        this.f39932a = i10;
        this.f39933b = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f39932a) {
            case 0:
                ((CompoundButton) this.f39933b).setEnabled(true);
                break;
            default:
                View view = this.f39933b;
                ((InputMethodManager) view.getContext().getSystemService("input_method")).showSoftInput(view, 0);
                break;
        }
    }
}
