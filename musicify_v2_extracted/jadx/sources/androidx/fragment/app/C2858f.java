package androidx.fragment.app;

import android.os.Bundle;
import android.view.View;
import com.apple.android.music.R;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.library.model.LibrarySections;
import com.apple.android.music.model.BaseShow;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: renamed from: androidx.fragment.app.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2858f implements r2.d.a, Dh.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f31070a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f31071b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f31072c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f31073d;

    public /* synthetic */ C2858f(View view, C2861i.a aVar, C2861i c2861i, d0.b bVar) {
        this.f31070a = view;
        this.f31071b = c2861i;
        this.f31072c = aVar;
        this.f31073d = bVar;
    }

    @Override // Dh.e
    public void accept(Object obj) {
        com.apple.android.medialibrary.results.l lVar = (com.apple.android.medialibrary.results.l) obj;
        com.apple.android.music.common.r rVar = (com.apple.android.music.common.r) this.f31071b;
        rVar.getClass();
        if (lVar != null) {
            int itemCount = lVar.getItemCount();
            BaseActivity baseActivity = (BaseActivity) this.f31072c;
            View view = this.f31070a;
            if (itemCount == 1) {
                rVar.f0((BaseShow) lVar.getItemAtIndex(0), baseActivity, view);
            } else {
                CollectionItemView collectionItemView = (CollectionItemView) this.f31073d;
                M9.s.a aVarF = rVar.F(R.id.library_details_fragment, view, baseActivity, collectionItemView);
                Bundle bundle = aVarF.f12367a;
                bundle.putString("intent_key_library_detail_title", collectionItemView.getTitle());
                bundle.putBoolean("intent_key_show_albums", true);
                bundle.putInt("intent_key_show_albums_for_type", 33);
                bundle.putInt("intent_key_library_detail_pagetype_position", LibrarySections.SHOWS.getPosition());
                bundle.putString("intent_key_library_see_more_title", collectionItemView.getTitle());
                com.apple.android.music.common.r.V(view, aVarF);
            }
            lVar.release();
        }
    }

    @Override // r2.d.a
    public void onCancel() {
        C2861i this$0 = (C2861i) this.f31071b;
        kotlin.jvm.internal.l.g(this$0, "this$0");
        C2861i.a animationInfo = (C2861i.a) this.f31072c;
        kotlin.jvm.internal.l.g(animationInfo, "$animationInfo");
        d0.b operation = (d0.b) this.f31073d;
        kotlin.jvm.internal.l.g(operation, "$operation");
        View view = this.f31070a;
        view.clearAnimation();
        this$0.f31052a.endViewTransition(view);
        animationInfo.a();
        if (G.M(2)) {
            operation.toString();
        }
    }

    public /* synthetic */ C2858f(com.apple.android.music.common.r rVar, BaseActivity baseActivity, View view, CollectionItemView collectionItemView) {
        this.f31071b = rVar;
        this.f31072c = baseActivity;
        this.f31070a = view;
        this.f31073d = collectionItemView;
    }
}
