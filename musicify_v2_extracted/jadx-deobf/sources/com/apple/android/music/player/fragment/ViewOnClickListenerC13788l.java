package com.apple.android.music.player.fragment;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.C8990H;
import androidx.fragment.app.C9008a;
import com.apple.android.music.player.C13655e1;
import com.apple.android.music.utils.ExtensionsKt;
import p468Wa.C7434d;
import p722k.ActivityC19609d;

/* JADX INFO: renamed from: com.apple.android.music.player.fragment.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class ViewOnClickListenerC13788l implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC13790m f48074a;

    public ViewOnClickListenerC13788l(AbstractC13790m abstractC13790m) {
        this.f48074a = abstractC13790m;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        AbstractC13790m abstractC13790m = this.f48074a;
        C13655e1 c13655e1 = abstractC13790m.f48088a;
        Context context = abstractC13790m.getContext();
        c13655e1.getClass();
        if (context instanceof ActivityC19609d) {
            C8990H c8990hM12337M = ((ActivityC19609d) context).m12337M();
            c8990hM12337M.getClass();
            C9008a c9008a = new C9008a(c8990hM12337M);
            C7434d c7434d = (C7434d) c8990hM12337M.m12158E("SharePlaySessionManagerFragment");
            if (c7434d == null) {
                Bundle bundle = new Bundle();
                C7434d c7434d2 = new C7434d();
                c7434d2.setArguments(bundle);
                c7434d = c7434d2;
            } else {
                ExtensionsKt.m19317w(c7434d);
            }
            c7434d.show(c9008a, "SharePlaySessionManagerFragment");
        }
    }
}
