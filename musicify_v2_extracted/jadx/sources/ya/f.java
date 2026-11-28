package ya;

import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3245w;
import com.airbnb.epoxy.i0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.v1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class f implements i0<v1, AbstractC3235l.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k f85130a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MediaEntity f85131b;

    public f(k kVar, MediaEntity mediaEntity) {
        this.f85130a = kVar;
        this.f85131b = mediaEntity;
    }

    @Override // com.airbnb.epoxy.i0
    public final void g(AbstractC3245w abstractC3245w, AbstractC3235l.a aVar, int i10) {
        if (i10 == 0) {
            this.f85130a.f85147a.a(this.f85131b);
        }
    }
}
