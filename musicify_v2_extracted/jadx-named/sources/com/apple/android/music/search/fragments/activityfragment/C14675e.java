package com.apple.android.music.search.fragments.activityfragment;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.search.C14660d;
import eightbitlab.com.blurview.BlurView;
import kotlin.jvm.internal.C19981l;
import p829q8.AbstractC21891B4;

/* JADX INFO: renamed from: com.apple.android.music.search.fragments.activityfragment.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C14675e extends RecyclerView.AbstractC9418s {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ View f50226a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ SearchLandingFragment f50227b;

    /* JADX INFO: renamed from: com.apple.android.music.search.fragments.activityfragment.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements View.OnLayoutChangeListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ View f50228a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ SearchLandingFragment f50229b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ RecyclerView f50230c;

        public a(View view, SearchLandingFragment searchLandingFragment, RecyclerView recyclerView) {
            this.f50228a = view;
            this.f50229b = searchLandingFragment;
            this.f50230c = recyclerView;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            BlurView blurView;
            view.removeOnLayoutChangeListener(this);
            View view2 = this.f50228a;
            int top = view2.getTop();
            C14660d c14660d = SearchLandingFragment.f50202l;
            SearchLandingFragment searchLandingFragment = this.f50229b;
            Integer value = searchLandingFragment.getMainViewModel().getLiveStatusBarHeight().getValue();
            float f10 = -Math.min(this.f50230c.computeVerticalScrollOffset(), top - (value != null ? value.intValue() : 0));
            view2.setTranslationY(f10);
            AbstractC21891B4 abstractC21891B4 = searchLandingFragment.f50207e;
            if (abstractC21891B4 == null || (blurView = abstractC21891B4.f71309a0) == null) {
                return;
            }
            blurView.setTranslationY(f10);
        }
    }

    public C14675e(View view, SearchLandingFragment searchLandingFragment) {
        this.f50226a = view;
        this.f50227b = searchLandingFragment;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9418s
    /* JADX INFO: renamed from: c */
    public final void mo13323c(RecyclerView recyclerView, int i10, int i11) {
        BlurView blurView;
        C19981l.m26525g(recyclerView, "recyclerView");
        View view = this.f50226a;
        boolean zIsLaidOut = view.isLaidOut();
        SearchLandingFragment searchLandingFragment = this.f50227b;
        if (!zIsLaidOut || view.isLayoutRequested()) {
            view.addOnLayoutChangeListener(new a(view, searchLandingFragment, recyclerView));
            return;
        }
        int top = view.getTop();
        C14660d c14660d = SearchLandingFragment.f50202l;
        Integer value = searchLandingFragment.getMainViewModel().getLiveStatusBarHeight().getValue();
        float f10 = -Math.min(recyclerView.computeVerticalScrollOffset(), top - (value != null ? value.intValue() : 0));
        view.setTranslationY(f10);
        AbstractC21891B4 abstractC21891B4 = searchLandingFragment.f50207e;
        if (abstractC21891B4 == null || (blurView = abstractC21891B4.f71309a0) == null) {
            return;
        }
        blurView.setTranslationY(f10);
    }
}
