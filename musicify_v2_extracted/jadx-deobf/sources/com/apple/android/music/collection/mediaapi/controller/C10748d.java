package com.apple.android.music.collection.mediaapi.controller;

import ai.C8537n;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import bi.C10083v;
import com.apple.android.music.collection.mediaapi.fragment.ViewOnClickListenerC10918Q;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.C19981l;
import p776n7.C20765a;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.controller.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C10748d extends ViewPager2.AbstractC9533g {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C20765a.d f39752a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ NewPlaylistPageController f39753b;

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.controller.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f39754a;

        static {
            int[] iArr = new int[C20765a.d.values().length];
            try {
                iArr[C20765a.d.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[C20765a.d.CUSTOM_ARTWORK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[C20765a.d.GENERATED_ARTWORK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[C20765a.d.FOUR_UP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f39754a = iArr;
        }
    }

    public C10748d(C20765a.d dVar, NewPlaylistPageController newPlaylistPageController) {
        this.f39752a = dVar;
        this.f39753b = newPlaylistPageController;
    }

    @Override // androidx.viewpager2.widget.ViewPager2.AbstractC9533g
    /* JADX INFO: renamed from: c */
    public final void mo216c(int i10) {
        C20765a.a aVar;
        int[] iArr = a.f39754a;
        C20765a.d dVar = this.f39752a;
        int i11 = iArr[dVar.ordinal()];
        if (i11 != 1 && i11 != 2 && i11 != 3 && i11 != 4) {
            throw new C8537n();
        }
        String unused = NewPlaylistPageController.TAG;
        Objects.toString(dVar);
        NewPlaylistPageController newPlaylistPageController = this.f39753b;
        List<C20765a.a> coversList = newPlaylistPageController.viewModel.getCoversList();
        newPlaylistPageController.currentGeneratedArt = (coversList == null || (aVar = (C20765a.a) C10083v.m14449e0(i10, coversList)) == null) ? 0 : aVar.f67421b;
        if (i10 == 0) {
            ViewPager2 viewPager2 = newPlaylistPageController.coverViewPager;
            View childAt = viewPager2 != null ? viewPager2.getChildAt(0) : null;
            C19981l.m26523e(childAt, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
            View childAt2 = ((RecyclerView) childAt).getChildAt(i10);
            if (childAt2 == null || newPlaylistPageController.isPlaylistCollaborator) {
                return;
            }
            childAt2.setOnClickListener(new ViewOnClickListenerC10918Q(newPlaylistPageController, 5));
        }
    }
}
