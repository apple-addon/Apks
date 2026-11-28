package com.apple.android.music.collection.mediaapi.controller;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.apple.android.music.collection.mediaapi.fragment.Q;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.l;
import p020ai.n;
import p042bi.v;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class d extends ViewPager2.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n7.a.d f38583a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ NewPlaylistPageController f38584b;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f38585a;

        static {
            int[] iArr = new int[n7.a.d.values().length];
            try {
                iArr[n7.a.d.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[n7.a.d.CUSTOM_ARTWORK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[n7.a.d.GENERATED_ARTWORK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[n7.a.d.FOUR_UP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f38585a = iArr;
        }
    }

    public d(n7.a.d dVar, NewPlaylistPageController newPlaylistPageController) {
        this.f38583a = dVar;
        this.f38584b = newPlaylistPageController;
    }

    @Override // androidx.viewpager2.widget.ViewPager2.g
    public final void c(int i10) {
        p277n7.a.C0776a c0776a;
        int[] iArr = a.f38585a;
        n7.a.d dVar = this.f38583a;
        int i11 = iArr[dVar.ordinal()];
        if (i11 != 1 && i11 != 2 && i11 != 3 && i11 != 4) {
            throw new n();
        }
        String unused = NewPlaylistPageController.TAG;
        Objects.toString(dVar);
        NewPlaylistPageController newPlaylistPageController = this.f38584b;
        List<p277n7.a.C0776a> coversList = newPlaylistPageController.viewModel.getCoversList();
        newPlaylistPageController.currentGeneratedArt = (coversList == null || (c0776a = (p277n7.a.C0776a) v.e0(i10, coversList)) == null) ? 0 : c0776a.f65765b;
        if (i10 == 0) {
            ViewPager2 viewPager2 = newPlaylistPageController.coverViewPager;
            View childAt = viewPager2 != null ? viewPager2.getChildAt(0) : null;
            l.e(childAt, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
            View childAt2 = ((RecyclerView) childAt).getChildAt(i10);
            if (childAt2 == null || newPlaylistPageController.isPlaylistCollaborator) {
                return;
            }
            childAt2.setOnClickListener(new Q(newPlaylistPageController, 5));
        }
    }
}
