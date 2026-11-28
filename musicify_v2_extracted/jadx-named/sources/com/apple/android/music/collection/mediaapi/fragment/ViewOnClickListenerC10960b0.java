package com.apple.android.music.collection.mediaapi.fragment;

import android.view.View;
import com.google.android.material.datepicker.C17606r;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.b0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC10960b0 implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f40264a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f40265b;

    public /* synthetic */ ViewOnClickListenerC10960b0(Object obj, int i10) {
        this.f40264a = i10;
        this.f40265b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f40264a) {
            case 0:
                ((InterfaceC21222a) this.f40265b).invoke();
                break;
            default:
                C17606r c17606r = (C17606r) this.f40265b;
                c17606r.f56165c0.setEnabled(c17606r.m22381d1().m22373U());
                c17606r.f56161a0.toggle();
                c17606r.f56149H = c17606r.f56149H == 1 ? 0 : 1;
                c17606r.m22383h1(c17606r.f56161a0);
                c17606r.m22382g1();
                break;
        }
    }
}
