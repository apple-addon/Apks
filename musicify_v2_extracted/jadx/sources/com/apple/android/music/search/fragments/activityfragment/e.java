package com.apple.android.music.search.fragments.activityfragment;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import eightbitlab.com.blurview.BlurView;
import kotlin.jvm.internal.l;
import p338q8.B4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class e extends RecyclerView.s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f48861a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SearchLandingFragment f48862b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements View.OnLayoutChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ View f48863a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ SearchLandingFragment f48864b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ RecyclerView f48865c;

        public a(View view, SearchLandingFragment searchLandingFragment, RecyclerView recyclerView) {
            this.f48863a = view;
            this.f48864b = searchLandingFragment;
            this.f48865c = recyclerView;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            BlurView blurView;
            view.removeOnLayoutChangeListener(this);
            View view2 = this.f48863a;
            int top = view2.getTop();
            com.apple.android.music.search.d dVar = SearchLandingFragment.l;
            SearchLandingFragment searchLandingFragment = this.f48864b;
            Integer value = searchLandingFragment.getMainViewModel().getLiveStatusBarHeight().getValue();
            float f10 = -Math.min(this.f48865c.computeVerticalScrollOffset(), top - (value != null ? value.intValue() : 0));
            view2.setTranslationY(f10);
            B4 b10 = searchLandingFragment.f48842e;
            if (b10 == null || (blurView = b10.f69601a0) == null) {
                return;
            }
            blurView.setTranslationY(f10);
        }
    }

    public e(View view, SearchLandingFragment searchLandingFragment) {
        this.f48861a = view;
        this.f48862b = searchLandingFragment;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.s
    public final void c(RecyclerView recyclerView, int i10, int i11) {
        BlurView blurView;
        l.g(recyclerView, "recyclerView");
        View view = this.f48861a;
        boolean zIsLaidOut = view.isLaidOut();
        SearchLandingFragment searchLandingFragment = this.f48862b;
        if (!zIsLaidOut || view.isLayoutRequested()) {
            view.addOnLayoutChangeListener(new a(view, searchLandingFragment, recyclerView));
            return;
        }
        int top = view.getTop();
        com.apple.android.music.search.d dVar = SearchLandingFragment.l;
        Integer value = searchLandingFragment.getMainViewModel().getLiveStatusBarHeight().getValue();
        float f10 = -Math.min(recyclerView.computeVerticalScrollOffset(), top - (value != null ? value.intValue() : 0));
        view.setTranslationY(f10);
        B4 b10 = searchLandingFragment.f48842e;
        if (b10 == null || (blurView = b10.f69601a0) == null) {
            return;
        }
        blurView.setTranslationY(f10);
    }
}
