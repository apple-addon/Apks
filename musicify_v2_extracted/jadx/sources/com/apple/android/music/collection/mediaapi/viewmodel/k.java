package com.apple.android.music.collection.mediaapi.viewmodel;

import android.view.View;
import com.apple.android.music.collection.mediaapi.controller.PlaylistPageController;
import com.apple.android.music.common.views.CustomSearchView;
import com.apple.android.music.mediaapi.models.Curator;
import com.apple.android.music.mediaapi.models.Playlist;
import com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment;
import p338q8.AbstractC5997lc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class k implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39622a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f39623b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f39624c;

    public /* synthetic */ k(Object obj, int i10, Object obj2) {
        this.f39622a = i10;
        this.f39623b = obj;
        this.f39624c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object obj = this.f39624c;
        Object obj2 = this.f39623b;
        switch (this.f39622a) {
            case 0:
                ((ManageCollabViewModel) obj).leaveCollaboration();
                break;
            case 1:
                com.apple.android.music.search.d dVar = SearchLandingFragment.l;
                Ga.c cVar = (Ga.c) ((SearchLandingFragment) obj2).f48843f.getValue();
                Curator curator = new Curator();
                CustomSearchView searchview = ((AbstractC5997lc) obj).f72911c0;
                kotlin.jvm.internal.l.f(searchview, "searchview");
                cVar.j(curator, searchview, 0, null);
                break;
            default:
                PlaylistPageController.addHeaderModel$lambda$53$lambda$50$lambda$49$lambda$47((PlaylistPageController) obj2, (Playlist) obj, view);
                break;
        }
    }
}
