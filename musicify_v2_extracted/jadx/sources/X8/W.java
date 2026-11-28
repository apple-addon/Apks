package X8;

import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.common.recyclerview.AbsolutePeekCarousel;
import com.apple.android.music.mediaapi.models.EditorialElement;
import com.apple.android.music.mediaapi.models.MediaEntity;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class W implements com.airbnb.epoxy.i0<p054c8.a, AbsolutePeekCarousel> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m0 f25960a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MediaEntity f25961b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f25962c;

    public W(m0 m0Var, MediaEntity mediaEntity, int i10) {
        this.f25960a = m0Var;
        this.f25961b = mediaEntity;
        this.f25962c = i10;
    }

    @Override // com.airbnb.epoxy.i0
    public final void g(AbstractC3245w abstractC3245w, AbsolutePeekCarousel absolutePeekCarousel, int i10) {
        if (i10 == 0) {
            com.apple.android.music.room.h hVar = this.f25960a.f26057g;
            EditorialElement editorialElement = (EditorialElement) this.f25961b;
            hVar.getClass();
            com.apple.android.music.room.h.a(editorialElement, this.f25962c);
        }
    }
}
