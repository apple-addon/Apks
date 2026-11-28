package com.apple.android.music.search.fragments.viewpager;

import android.view.View;
import com.airbnb.epoxy.AbstractC10469w;
import com.apple.android.music.common.C11950t0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: com.apple.android.music.search.fragments.viewpager.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ViewOnClickListenerC14743z implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f50411a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f50412b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f50413c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f50414d;

    public /* synthetic */ ViewOnClickListenerC14743z(int i10, int i11, Object obj, Object obj2) {
        this.f50411a = i11;
        this.f50413c = obj;
        this.f50414d = obj2;
        this.f50412b = i10;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f50411a) {
            case 0:
                SearchResultsEpoxyController.onModelBound$lambda$19((AbstractC10469w) this.f50413c, (SearchResultsEpoxyController) this.f50414d, this.f50412b, view);
                break;
            default:
                C19981l.m26522d(view);
                ((C11950t0) this.f50413c).mo2719j((MediaEntity) this.f50414d, view, this.f50412b, null);
                break;
        }
    }
}
