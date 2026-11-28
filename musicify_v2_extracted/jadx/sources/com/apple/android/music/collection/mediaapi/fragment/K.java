package com.apple.android.music.collection.mediaapi.fragment;

import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.CompoundButton;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class K implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38761a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f38762b;

    public /* synthetic */ K(View view, int i10) {
        this.f38761a = i10;
        this.f38762b = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f38761a) {
            case 0:
                ((CompoundButton) this.f38762b).setEnabled(true);
                break;
            default:
                View view = this.f38762b;
                ((InputMethodManager) view.getContext().getSystemService("input_method")).showSoftInput(view, 0);
                break;
        }
    }
}
