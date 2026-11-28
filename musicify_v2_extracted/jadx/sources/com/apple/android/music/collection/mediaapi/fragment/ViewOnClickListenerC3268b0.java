package com.apple.android.music.collection.mediaapi.fragment;

import android.view.View;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.b0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC3268b0 implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39088a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f39089b;

    public /* synthetic */ ViewOnClickListenerC3268b0(Object obj, int i10) {
        this.f39088a = i10;
        this.f39089b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f39088a) {
            case 0:
                ((p308oi.a) this.f39089b).invoke();
                break;
            default:
                com.google.android.material.datepicker.r rVar = (com.google.android.material.datepicker.r) this.f39089b;
                rVar.f54709c0.setEnabled(rVar.d1().U());
                rVar.f54705a0.toggle();
                rVar.f54693H = rVar.f54693H == 1 ? 0 : 1;
                rVar.h1(rVar.f54705a0);
                rVar.g1();
                break;
        }
    }
}
