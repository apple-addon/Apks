package com.apple.android.music.library3;

import com.apple.android.music.collection.mediaapi.fragment.C3282g;
import com.apple.android.music.library.model.LibrarySections;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class V0 implements p308oi.a<Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C3282g f44528a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ LibrarySections f44529b;

    public V0(C3282g c3282g, LibrarySections librarySections) {
        this.f44528a = c3282g;
        this.f44529b = librarySections;
    }

    @Override // p308oi.a
    public final Unit invoke() {
        this.f44528a.invoke(this.f44529b);
        return Unit.f62964a;
    }
}
