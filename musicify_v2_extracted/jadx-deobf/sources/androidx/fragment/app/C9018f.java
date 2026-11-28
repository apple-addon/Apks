package androidx.fragment.app;

import android.os.Bundle;
import android.view.View;
import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.music.R;
import com.apple.android.music.common.C11931r;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.library.model.LibrarySections;
import com.apple.android.music.model.BaseShow;
import com.apple.android.music.model.CollectionItemView;
import kotlin.jvm.internal.C19981l;
import p083Dh.InterfaceC0873e;
import p262M9.C3674s;
import p843r2.C22903d;

/* JADX INFO: renamed from: androidx.fragment.app.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C9018f implements C22903d.a, InterfaceC0873e {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ View f31532a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f31533b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f31534c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f31535d;

    public /* synthetic */ C9018f(View view, C9022i.a aVar, C9022i c9022i, AbstractC9015d0.b bVar) {
        this.f31532a = view;
        this.f31533b = c9022i;
        this.f31534c = aVar;
        this.f31535d = bVar;
    }

    @Override // p083Dh.InterfaceC0873e
    public void accept(Object obj) {
        AbstractC10525l abstractC10525l = (AbstractC10525l) obj;
        C11931r c11931r = (C11931r) this.f31533b;
        c11931r.getClass();
        if (abstractC10525l != null) {
            int itemCount = abstractC10525l.getItemCount();
            BaseActivity baseActivity = (BaseActivity) this.f31534c;
            View view = this.f31532a;
            if (itemCount == 1) {
                c11931r.m16083f0((BaseShow) abstractC10525l.getItemAtIndex(0), baseActivity, view);
            } else {
                CollectionItemView collectionItemView = (CollectionItemView) this.f31535d;
                C3674s.a aVarMo16063F = c11931r.mo16063F(R.id.library_details_fragment, view, baseActivity, collectionItemView);
                Bundle bundle = aVarMo16063F.f12519a;
                bundle.putString("intent_key_library_detail_title", collectionItemView.getTitle());
                bundle.putBoolean("intent_key_show_albums", true);
                bundle.putInt("intent_key_show_albums_for_type", 33);
                bundle.putInt("intent_key_library_detail_pagetype_position", LibrarySections.SHOWS.getPosition());
                bundle.putString("intent_key_library_see_more_title", collectionItemView.getTitle());
                C11931r.m16057V(view, aVarMo16063F);
            }
            abstractC10525l.release();
        }
    }

    @Override // p843r2.C22903d.a
    public void onCancel() {
        C9022i this$0 = (C9022i) this.f31533b;
        C19981l.m26525g(this$0, "this$0");
        C9022i.a animationInfo = (C9022i.a) this.f31534c;
        C19981l.m26525g(animationInfo, "$animationInfo");
        AbstractC9015d0.b operation = (AbstractC9015d0.b) this.f31535d;
        C19981l.m26525g(operation, "$operation");
        View view = this.f31532a;
        view.clearAnimation();
        this$0.f31514a.endViewTransition(view);
        animationInfo.m12327a();
        if (AbstractC8989G.m12151M(2)) {
            operation.toString();
        }
    }

    public /* synthetic */ C9018f(C11931r c11931r, BaseActivity baseActivity, View view, CollectionItemView collectionItemView) {
        this.f31533b = c11931r;
        this.f31534c = baseActivity;
        this.f31532a = view;
        this.f31535d = collectionItemView;
    }
}
