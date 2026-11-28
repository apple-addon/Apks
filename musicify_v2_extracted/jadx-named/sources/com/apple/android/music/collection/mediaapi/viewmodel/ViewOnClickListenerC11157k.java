package com.apple.android.music.collection.mediaapi.viewmodel;

import android.view.View;
import com.apple.android.music.collection.mediaapi.controller.PlaylistPageController;
import com.apple.android.music.common.views.CustomSearchView;
import com.apple.android.music.mediaapi.models.Curator;
import com.apple.android.music.mediaapi.models.Playlist;
import com.apple.android.music.search.C14660d;
import com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment;
import kotlin.jvm.internal.C19981l;
import p140Ga.C1628c;
import p829q8.AbstractC22521lc;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC11157k implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f40800a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f40801b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f40802c;

    public /* synthetic */ ViewOnClickListenerC11157k(Object obj, int i10, Object obj2) {
        this.f40800a = i10;
        this.f40801b = obj;
        this.f40802c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object obj = this.f40802c;
        Object obj2 = this.f40801b;
        switch (this.f40800a) {
            case 0:
                ((ManageCollabViewModel) obj).leaveCollaboration();
                break;
            case 1:
                C14660d c14660d = SearchLandingFragment.f50202l;
                C1628c c1628c = (C1628c) ((SearchLandingFragment) obj2).f50208f.getValue();
                Curator curator = new Curator();
                CustomSearchView searchview = ((AbstractC22521lc) obj).f74619c0;
                C19981l.m26524f(searchview, "searchview");
                c1628c.mo2719j(curator, searchview, 0, null);
                break;
            default:
                PlaylistPageController.addHeaderModel$lambda$53$lambda$50$lambda$49$lambda$47((PlaylistPageController) obj2, (Playlist) obj, view);
                break;
        }
    }
}
