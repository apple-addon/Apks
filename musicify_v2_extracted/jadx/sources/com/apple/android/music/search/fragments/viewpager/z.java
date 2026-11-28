package com.apple.android.music.search.fragments.viewpager;

import android.view.View;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.common.C3492t0;
import com.apple.android.music.mediaapi.models.MediaEntity;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class z implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f49044a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f49045b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f49046c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f49047d;

    public /* synthetic */ z(int i10, int i11, Object obj, Object obj2) {
        this.f49044a = i11;
        this.f49046c = obj;
        this.f49047d = obj2;
        this.f49045b = i10;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f49044a) {
            case 0:
                SearchResultsEpoxyController.onModelBound$lambda$19((AbstractC3245w) this.f49046c, (SearchResultsEpoxyController) this.f49047d, this.f49045b, view);
                break;
            default:
                kotlin.jvm.internal.l.d(view);
                ((C3492t0) this.f49046c).j((MediaEntity) this.f49047d, view, this.f49045b, null);
                break;
        }
    }
}
