package com.apple.android.music.collection.mediaapi.controller;

import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import kotlin.jvm.internal.C19962D;
import kotlin.jvm.internal.C19981l;
import p829q8.AbstractC22512l3;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.controller.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C10749e extends RecyclerView.AbstractC9407h {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ NewPlaylistPageController.C10697c f39755a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C19962D f39756b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ NewPlaylistPageController f39757c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ AbstractC22512l3 f39758d;

    public C10749e(NewPlaylistPageController.C10697c c10697c, C19962D c19962d, NewPlaylistPageController newPlaylistPageController, AbstractC22512l3 abstractC22512l3) {
        this.f39755a = c10697c;
        this.f39756b = c19962d;
        this.f39757c = newPlaylistPageController;
        this.f39758d = abstractC22512l3;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9407h
    /* JADX INFO: renamed from: a */
    public final void mo206a() {
        NewPlaylistPageController.C10697c c10697c = this.f39755a;
        int size = c10697c.f34113d.f33907f.size();
        C19962D c19962d = this.f39756b;
        if (size > c19962d.f64585a) {
            ViewPager2 viewPager2 = this.f39757c.coverViewPager;
            if (viewPager2 != null) {
                viewPager2.m13906d(c19962d.f64585a, false);
            }
            c10697c.m13540v(this);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9407h
    /* JADX INFO: renamed from: b */
    public final void mo207b(int i10, int i11) {
        if (i10 >= 0) {
            C19962D c19962d = this.f39756b;
            if (i11 >= c19962d.f64585a) {
                ViewPager2 viewPager2 = this.f39757c.coverViewPager;
                if (viewPager2 != null) {
                    viewPager2.m13906d(c19962d.f64585a, false);
                }
                this.f39755a.m13540v(this);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9407h
    /* JADX INFO: renamed from: d */
    public final void mo209d(int i10, int i11) {
        if (i10 >= 0) {
            C19962D c19962d = this.f39756b;
            if (i11 >= c19962d.f64585a) {
                TabLayout editplaylistArtworkTablayout = this.f39758d.f74551Y;
                C19981l.m26524f(editplaylistArtworkTablayout, "editplaylistArtworkTablayout");
                NewPlaylistPageController newPlaylistPageController = this.f39757c;
                newPlaylistPageController.createTabLayout(editplaylistArtworkTablayout);
                ViewPager2 viewPager2 = newPlaylistPageController.coverViewPager;
                if (viewPager2 != null) {
                    viewPager2.m13906d(c19962d.f64585a, false);
                }
                this.f39755a.m13540v(this);
            }
        }
    }
}
