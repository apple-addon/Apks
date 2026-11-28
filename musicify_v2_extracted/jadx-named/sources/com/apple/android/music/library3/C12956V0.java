package com.apple.android.music.library3;

import com.apple.android.music.collection.mediaapi.fragment.C10979g;
import com.apple.android.music.library.model.LibrarySections;
import kotlin.Unit;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: com.apple.android.music.library3.V0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12956V0 implements InterfaceC21222a<Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C10979g f45758a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ LibrarySections f45759b;

    public C12956V0(C10979g c10979g, LibrarySections librarySections) {
        this.f45758a = c10979g;
        this.f45759b = librarySections;
    }

    @Override // p803oi.InterfaceC21222a
    public final Unit invoke() {
        this.f45758a.invoke(this.f45759b);
        return Unit.f64582a;
    }
}
