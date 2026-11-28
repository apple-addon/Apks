package com.apple.android.music.player.fragment;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.C2853a;
import com.apple.android.music.player.e1;
import com.apple.android.music.utils.ExtensionsKt;

/* JADX INFO: renamed from: com.apple.android.music.player.fragment.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class ViewOnClickListenerC3916l implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AbstractC3918m f46802a;

    public ViewOnClickListenerC3916l(AbstractC3918m abstractC3918m) {
        this.f46802a = abstractC3918m;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        AbstractC3918m abstractC3918m = this.f46802a;
        e1 e1Var = abstractC3918m.f46816a;
        Context context = abstractC3918m.getContext();
        e1Var.getClass();
        if (context instanceof p212k.d) {
            androidx.fragment.app.H hM = ((p212k.d) context).M();
            hM.getClass();
            C2853a c2853a = new C2853a(hM);
            Wa.d dVar = (Wa.d) hM.E("SharePlaySessionManagerFragment");
            if (dVar == null) {
                Bundle bundle = new Bundle();
                Wa.d dVar2 = new Wa.d();
                dVar2.setArguments(bundle);
                dVar = dVar2;
            } else {
                ExtensionsKt.w(dVar);
            }
            dVar.show(c2853a, "SharePlaySessionManagerFragment");
        }
    }
}
