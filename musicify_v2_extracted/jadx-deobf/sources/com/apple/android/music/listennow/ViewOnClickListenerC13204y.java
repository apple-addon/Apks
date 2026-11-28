package com.apple.android.music.listennow;

import android.view.View;
import com.apple.android.music.common.InterfaceC11585S0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Search2Hint;
import com.apple.android.music.search.fragments.viewpager.SearchHintsEpoxyController;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: com.apple.android.music.listennow.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC13204y implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f46517a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f46518b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f46519c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f46520d;

    public /* synthetic */ ViewOnClickListenerC13204y(int i10, int i11, Object obj, Object obj2) {
        this.f46517a = i11;
        this.f46519c = obj;
        this.f46520d = obj2;
        this.f46518b = i10;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f46517a) {
            case 0:
                C19981l.m26522d(view);
                ((InterfaceC11585S0) this.f46519c).mo2719j((MediaEntity) this.f46520d, view, this.f46518b, null);
                break;
            default:
                SearchHintsEpoxyController.buildModels$lambda$11$lambda$9$lambda$8((Search2Hint) this.f46519c, (SearchHintsEpoxyController) this.f46520d, this.f46518b, view);
                break;
        }
    }
}
