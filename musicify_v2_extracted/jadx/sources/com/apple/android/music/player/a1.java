package com.apple.android.music.player;

import J4.C1483x;
import Nj.C1699g;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.PlaybackItem;
import com.apple.android.music.utils.C4164n0;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a1 implements p308oi.l<Boolean, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CollectionItemView f46333a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1483x f46334b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.lifecycle.C f46335c;

    public a1(CollectionItemView collectionItemView, C1483x c1483x, androidx.lifecycle.C c10) {
        this.f46333a = collectionItemView;
        this.f46334b = c1483x;
        this.f46335c = c10;
    }

    @Override // p308oi.l
    public final Unit invoke(Boolean bool) {
        if (bool.booleanValue()) {
            CollectionItemView collectionItemView = this.f46333a;
            String title = collectionItemView.getTitle();
            String artistName = ((PlaybackItem) collectionItemView).getArtistName();
            kotlin.jvm.internal.l.g(title, "title");
            C1483x c1483x = this.f46334b;
            androidx.lifecycle.C c10 = this.f46335c;
            Nj.J0 j0C = c10 != null ? C1699g.c(E.a.g(c10), null, null, new C4164n0(c1483x, title, artistName, null), 3) : null;
            if (j0C != null) {
                j0C.G(new I.g1(6));
            }
        }
        return Unit.f62964a;
    }
}
