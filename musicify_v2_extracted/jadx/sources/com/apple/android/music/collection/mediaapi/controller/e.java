package com.apple.android.music.collection.mediaapi.controller;

import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import kotlin.jvm.internal.D;
import kotlin.jvm.internal.l;
import p338q8.AbstractC5988l3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class e extends RecyclerView.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ NewPlaylistPageController.c f38586a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ D f38587b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ NewPlaylistPageController f38588c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AbstractC5988l3 f38589d;

    public e(NewPlaylistPageController.c cVar, D d10, NewPlaylistPageController newPlaylistPageController, AbstractC5988l3 abstractC5988l3) {
        this.f38586a = cVar;
        this.f38587b = d10;
        this.f38588c = newPlaylistPageController;
        this.f38589d = abstractC5988l3;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public final void a() {
        NewPlaylistPageController.c cVar = this.f38586a;
        int size = cVar.f33600d.f33401f.size();
        D d10 = this.f38587b;
        if (size > d10.f62967a) {
            ViewPager2 viewPager2 = this.f38588c.coverViewPager;
            if (viewPager2 != null) {
                viewPager2.d(d10.f62967a, false);
            }
            cVar.v(this);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public final void b(int i10, int i11) {
        if (i10 >= 0) {
            D d10 = this.f38587b;
            if (i11 >= d10.f62967a) {
                ViewPager2 viewPager2 = this.f38588c.coverViewPager;
                if (viewPager2 != null) {
                    viewPager2.d(d10.f62967a, false);
                }
                this.f38586a.v(this);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public final void d(int i10, int i11) {
        if (i10 >= 0) {
            D d10 = this.f38587b;
            if (i11 >= d10.f62967a) {
                TabLayout editplaylistArtworkTablayout = this.f38589d.f72843Y;
                l.f(editplaylistArtworkTablayout, "editplaylistArtworkTablayout");
                NewPlaylistPageController newPlaylistPageController = this.f38588c;
                newPlaylistPageController.createTabLayout(editplaylistArtworkTablayout);
                ViewPager2 viewPager2 = newPlaylistPageController.coverViewPager;
                if (viewPager2 != null) {
                    viewPager2.d(d10.f62967a, false);
                }
                this.f38586a.v(this);
            }
        }
    }
}
