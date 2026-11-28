package com.apple.android.music.search.fragments.viewpager;

import android.view.View;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.common.C3492t0;
import com.apple.android.music.mediaapi.models.MediaEntity;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class A implements View.OnLongClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f48866a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f48867b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f48868c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f48869d;

    public /* synthetic */ A(int i10, int i11, Object obj, Object obj2) {
        this.f48866a = i11;
        this.f48868c = obj;
        this.f48869d = obj2;
        this.f48867b = i10;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        switch (this.f48866a) {
            case 0:
                return SearchResultsEpoxyController.onModelBound$lambda$21((AbstractC3245w) this.f48868c, (SearchResultsEpoxyController) this.f48869d, this.f48867b, view);
            default:
                kotlin.jvm.internal.l.d(view);
                return ((C3492t0) this.f48868c).q((MediaEntity) this.f48869d, view, this.f48867b, null);
        }
    }
}
