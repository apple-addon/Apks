package ya;

import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3245w;
import com.airbnb.epoxy.i0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.w1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class j implements i0<w1, AbstractC3235l.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k f85145a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MediaEntity f85146b;

    public j(k kVar, MediaEntity mediaEntity) {
        this.f85145a = kVar;
        this.f85146b = mediaEntity;
    }

    @Override // com.airbnb.epoxy.i0
    public final void g(AbstractC3245w abstractC3245w, AbstractC3235l.a aVar, int i10) {
        if (i10 == 0) {
            this.f85145a.f85147a.a(this.f85146b);
        }
    }
}
