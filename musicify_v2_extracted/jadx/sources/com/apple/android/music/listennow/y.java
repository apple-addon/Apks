package com.apple.android.music.listennow;

import android.view.View;
import com.apple.android.music.common.S0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Search2Hint;
import com.apple.android.music.search.fragments.viewpager.SearchHintsEpoxyController;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class y implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f45283a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f45284b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f45285c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f45286d;

    public /* synthetic */ y(int i10, int i11, Object obj, Object obj2) {
        this.f45283a = i11;
        this.f45285c = obj;
        this.f45286d = obj2;
        this.f45284b = i10;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f45283a) {
            case 0:
                kotlin.jvm.internal.l.d(view);
                ((S0) this.f45285c).j((MediaEntity) this.f45286d, view, this.f45284b, null);
                break;
            default:
                SearchHintsEpoxyController.buildModels$lambda$11$lambda$9$lambda$8((Search2Hint) this.f45285c, (SearchHintsEpoxyController) this.f45286d, this.f45284b, view);
                break;
        }
    }
}
