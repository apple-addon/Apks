package com.apple.android.music.listennow;

import android.view.View;
import com.airbnb.epoxy.AbstractC10469w;
import com.apple.android.music.common.InterfaceC11585S0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.search.fragments.viewpager.SearchLibraryTopHintsEpoxyController;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: com.apple.android.music.listennow.B */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnLongClickListenerC13049B implements View.OnLongClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f46059a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f46060b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f46061c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f46062d;

    public /* synthetic */ ViewOnLongClickListenerC13049B(int i10, int i11, Object obj, Object obj2) {
        this.f46059a = i11;
        this.f46061c = obj;
        this.f46062d = obj2;
        this.f46060b = i10;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        switch (this.f46059a) {
            case 0:
                C19981l.m26522d(view);
                return ((InterfaceC11585S0) this.f46061c).mo2721q((MediaEntity) this.f46062d, view, this.f46060b, null);
            default:
                return SearchLibraryTopHintsEpoxyController.onModelBound$lambda$16((AbstractC10469w) this.f46061c, (SearchLibraryTopHintsEpoxyController) this.f46062d, this.f46060b, view);
        }
    }
}
