package com.apple.android.music.listennow;

import android.view.View;
import com.apple.android.music.common.S0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.search.fragments.viewpager.SearchLibraryTopHintsEpoxyController;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class D implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44834a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MediaEntity f44835b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f44836c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f44837d;

    public /* synthetic */ D(Object obj, MediaEntity mediaEntity, int i10, int i11) {
        this.f44834a = i11;
        this.f44837d = obj;
        this.f44835b = mediaEntity;
        this.f44836c = i10;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f44834a) {
            case 0:
                kotlin.jvm.internal.l.d(view);
                ((S0) this.f44837d).j(this.f44835b, view, this.f44836c, null);
                break;
            default:
                SearchLibraryTopHintsEpoxyController.buildModels$lambda$12$lambda$11$lambda$10((SearchLibraryTopHintsEpoxyController) this.f44837d, this.f44835b, this.f44836c, view);
                break;
        }
    }
}
