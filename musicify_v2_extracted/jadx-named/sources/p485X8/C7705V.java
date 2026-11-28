package p485X8;

import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10411b0;
import com.apple.android.music.common.recyclerview.AbsolutePeekCarousel;
import com.apple.android.music.mediaapi.models.EditorialElement;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.room.C14578h;
import p579c8.C10150a;

/* JADX INFO: renamed from: X8.V */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C7705V implements InterfaceC10411b0<C10150a, AbsolutePeekCarousel> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C7735m0 f26306a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ MediaEntity f26307b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f26308c;

    public C7705V(C7735m0 c7735m0, MediaEntity mediaEntity, int i10) {
        this.f26306a = c7735m0;
        this.f26307b = mediaEntity;
        this.f26308c = i10;
    }

    @Override // com.airbnb.epoxy.InterfaceC10411b0
    public final void onModelBound(AbstractC10469w abstractC10469w, AbsolutePeekCarousel absolutePeekCarousel, int i10) {
        C14578h c14578h = this.f26306a.f26406g;
        EditorialElement editorialElement = (EditorialElement) this.f26307b;
        c14578h.getClass();
        C14578h.m18852a(editorialElement, this.f26308c);
    }
}
