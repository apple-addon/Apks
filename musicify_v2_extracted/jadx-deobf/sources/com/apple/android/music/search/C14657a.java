package com.apple.android.music.search;

import android.os.Bundle;
import androidx.fragment.app.ComponentCallbacksC9028o;
import com.apple.android.music.collection.fragment.DialogHostFragmentKt;
import com.apple.android.music.search.fragments.viewpager.C14719b;
import com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment;
import p005A5.AbstractC0066b;

/* JADX INFO: renamed from: com.apple.android.music.search.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C14657a extends AbstractC0066b {

    /* JADX INFO: renamed from: l */
    public final ComponentCallbacksC9028o f50191l;

    /* JADX INFO: renamed from: m */
    public final boolean f50192m;

    /* JADX INFO: renamed from: n */
    public final int f50193n;

    /* JADX INFO: renamed from: o */
    public final int f50194o;

    /* JADX INFO: renamed from: p */
    public final int f50195p;

    public C14657a(ComponentCallbacksC9028o componentCallbacksC9028o, boolean z10, int i10, int i11, int i12) {
        super(componentCallbacksC9028o);
        this.f50191l = componentCallbacksC9028o;
        this.f50192m = z10;
        this.f50193n = i10;
        this.f50194o = i11;
        this.f50195p = i12;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9405f
    /* JADX INFO: renamed from: d */
    public final int mo8627d() {
        return 2;
    }

    @Override // p005A5.AbstractC0066b, androidx.recyclerview.widget.RecyclerView.AbstractC9405f
    /* JADX INFO: renamed from: e */
    public final long mo194e(int i10) {
        return i10;
    }

    @Override // p005A5.AbstractC0066b
    /* JADX INFO: renamed from: y */
    public final ComponentCallbacksC9028o mo203y(int i10) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("intent_key_library_add_music", this.f50192m);
        bundle.putInt("intent_key_playlist_edit_ongoing", this.f50193n);
        bundle.putInt("intent_key_playlist_track_count", this.f50194o);
        bundle.putInt("intent_key_fragments_to_pop", this.f50195p);
        DialogHostFragmentKt.m15263f(this.f50191l, bundle);
        ComponentCallbacksC9028o c14719b = i10 == 0 ? new C14719b() : new Search2LibraryFragment();
        c14719b.setArguments(bundle);
        return c14719b;
    }
}
