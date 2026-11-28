package p485X8;

import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10411b0;
import com.apple.android.music.common.recyclerview.AbsolutePeekCarousel;
import com.apple.android.music.mediaapi.models.EditorialElement;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.room.C14578h;
import p579c8.C10150a;

/* JADX INFO: renamed from: X8.O */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C7699O implements InterfaceC10411b0<C10150a, AbsolutePeekCarousel> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C7735m0 f26286a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ MediaEntity f26287b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f26288c;

    public C7699O(C7735m0 c7735m0, MediaEntity mediaEntity, int i10) {
        this.f26286a = c7735m0;
        this.f26287b = mediaEntity;
        this.f26288c = i10;
    }

    @Override // com.airbnb.epoxy.InterfaceC10411b0
    public final void onModelBound(AbstractC10469w abstractC10469w, AbsolutePeekCarousel absolutePeekCarousel, int i10) {
        C14578h c14578h = this.f26286a.f26406g;
        EditorialElement editorialElement = (EditorialElement) this.f26287b;
        c14578h.getClass();
        C14578h.m18852a(editorialElement, this.f26288c);
    }
}
