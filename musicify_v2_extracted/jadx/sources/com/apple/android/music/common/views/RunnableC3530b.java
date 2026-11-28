package com.apple.android.music.common.views;

import com.google.android.gms.internal.cast.C4361b0;
import com.google.android.gms.internal.cast.C4377d0;
import p060ce.C3205e;
import p060ce.C3210j;
import p283ne.C5538m;

/* JADX INFO: renamed from: com.apple.android.music.common.views.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class RunnableC3530b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42551a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f42552b;

    public /* synthetic */ RunnableC3530b(Object obj, int i10) {
        this.f42551a = i10;
        this.f42552b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f42551a) {
            case 0:
                AutosizeTextView autosizeTextView = (AutosizeTextView) this.f42552b;
                autosizeTextView.setText(autosizeTextView.f42197W);
                break;
            default:
                C4377d0 c4377d0 = (C4377d0) this.f42552b;
                c4377d0.getClass();
                C4361b0 c4361b0 = new C4361b0(c4377d0);
                C3210j c3210j = c4377d0.f53107g;
                C5538m.h(c3210j);
                c3210j.a(c4361b0, C3205e.class);
                break;
        }
    }
}
