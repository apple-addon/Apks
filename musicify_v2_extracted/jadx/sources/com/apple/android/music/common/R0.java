package com.apple.android.music.common;

import android.view.View;
import android.widget.CompoundButton;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.player.fragment.PlayerMainFragment;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface R0 {

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        PlayerMainFragment.l c();

        void k(int i10, CollectionItemView collectionItemView);

        void o(int i10, CollectionItemView collectionItemView);

        boolean r();

        boolean v();
    }

    void b(View view, CollectionItemView collectionItemView);

    void e(CompoundButton compoundButton, boolean z10, CollectionItemView collectionItemView, int i10);

    void f(View view, CollectionItemView collectionItemView);

    void h(View view);

    void l(a aVar);

    void n(int i10, View view, CollectionItemView collectionItemView);

    void p(Map<String, Object> map);

    boolean s(int i10, View view, CollectionItemView collectionItemView);

    void t(View view, CollectionItemView collectionItemView);

    void x(View view, CollectionItemView collectionItemView);

    void y(int i10, View view, CollectionItemView collectionItemView);

    void z(int i10, View view, CollectionItemView collectionItemView);
}
