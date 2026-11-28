package com.apple.android.music.search;

import android.os.Bundle;
import androidx.fragment.app.ComponentCallbacksC2867o;
import com.apple.android.music.collection.fragment.DialogHostFragmentKt;
import com.apple.android.music.search.fragments.viewpager.C4063b;
import com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class a extends A5.b {
    public final ComponentCallbacksC2867o l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f48828m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f48829n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f48830o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f48831p;

    public a(ComponentCallbacksC2867o componentCallbacksC2867o, boolean z10, int i10, int i11, int i12) {
        super(componentCallbacksC2867o);
        this.l = componentCallbacksC2867o;
        this.f48828m = z10;
        this.f48829n = i10;
        this.f48830o = i11;
        this.f48831p = i12;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final int d() {
        return 2;
    }

    @Override // A5.b, androidx.recyclerview.widget.RecyclerView.f
    public final long e(int i10) {
        return i10;
    }

    @Override // A5.b
    public final ComponentCallbacksC2867o y(int i10) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("intent_key_library_add_music", this.f48828m);
        bundle.putInt("intent_key_playlist_edit_ongoing", this.f48829n);
        bundle.putInt("intent_key_playlist_track_count", this.f48830o);
        bundle.putInt("intent_key_fragments_to_pop", this.f48831p);
        DialogHostFragmentKt.f(this.l, bundle);
        ComponentCallbacksC2867o c4063b = i10 == 0 ? new C4063b() : new Search2LibraryFragment();
        c4063b.setArguments(bundle);
        return c4063b;
    }
}
