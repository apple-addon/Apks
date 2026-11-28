package com.apple.android.music.listennow;

import android.view.View;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.common.S0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.search.fragments.viewpager.SearchLibraryTopHintsEpoxyController;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class B implements View.OnLongClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44828a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f44829b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f44830c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f44831d;

    public /* synthetic */ B(int i10, int i11, Object obj, Object obj2) {
        this.f44828a = i11;
        this.f44830c = obj;
        this.f44831d = obj2;
        this.f44829b = i10;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        switch (this.f44828a) {
            case 0:
                kotlin.jvm.internal.l.d(view);
                return ((S0) this.f44830c).q((MediaEntity) this.f44831d, view, this.f44829b, null);
            default:
                return SearchLibraryTopHintsEpoxyController.onModelBound$lambda$16((AbstractC3245w) this.f44830c, (SearchLibraryTopHintsEpoxyController) this.f44831d, this.f44829b, view);
        }
    }
}
