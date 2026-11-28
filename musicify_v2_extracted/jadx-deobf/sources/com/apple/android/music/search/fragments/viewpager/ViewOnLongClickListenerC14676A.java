package com.apple.android.music.search.fragments.viewpager;

import android.view.View;
import com.airbnb.epoxy.AbstractC10469w;
import com.apple.android.music.common.C11950t0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: com.apple.android.music.search.fragments.viewpager.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ViewOnLongClickListenerC14676A implements View.OnLongClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f50231a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f50232b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f50233c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f50234d;

    public /* synthetic */ ViewOnLongClickListenerC14676A(int i10, int i11, Object obj, Object obj2) {
        this.f50231a = i11;
        this.f50233c = obj;
        this.f50234d = obj2;
        this.f50232b = i10;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        switch (this.f50231a) {
            case 0:
                return SearchResultsEpoxyController.onModelBound$lambda$21((AbstractC10469w) this.f50233c, (SearchResultsEpoxyController) this.f50234d, this.f50232b, view);
            default:
                C19981l.m26522d(view);
                return ((C11950t0) this.f50233c).mo2721q((MediaEntity) this.f50234d, view, this.f50232b, null);
        }
    }
}
