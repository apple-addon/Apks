package X8;

import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.common.recyclerview.AbsolutePeekCarousel;
import com.apple.android.music.mediaapi.models.EditorialElement;
import com.apple.android.music.mediaapi.models.MediaEntity;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class V implements com.airbnb.epoxy.b0<p054c8.a, AbsolutePeekCarousel> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m0 f25957a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MediaEntity f25958b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f25959c;

    public V(m0 m0Var, MediaEntity mediaEntity, int i10) {
        this.f25957a = m0Var;
        this.f25958b = mediaEntity;
        this.f25959c = i10;
    }

    @Override // com.airbnb.epoxy.b0
    public final void onModelBound(AbstractC3245w abstractC3245w, AbsolutePeekCarousel absolutePeekCarousel, int i10) {
        com.apple.android.music.room.h hVar = this.f25957a.f26057g;
        EditorialElement editorialElement = (EditorialElement) this.f25958b;
        hVar.getClass();
        com.apple.android.music.room.h.a(editorialElement, this.f25959c);
    }
}
