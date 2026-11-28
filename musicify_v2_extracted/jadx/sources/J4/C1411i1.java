package J4;

import C3.C1004w;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.C3592g0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.profiles.ArtistEpoxyController;
import java.io.Serializable;

/* JADX INFO: renamed from: J4.i1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1411i1 implements C1004w.a, com.airbnb.epoxy.b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f8620a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Serializable f8621b;

    public /* synthetic */ C1411i1(Serializable serializable, Object obj) {
        this.f8620a = obj;
        this.f8621b = serializable;
    }

    @Override // C3.C1004w.a
    public void invoke(Object obj) {
        ((z3.F.c) obj).onMediaItemTransition(((C1441o1.c) this.f8620a).f8863a.s(), ((Integer) this.f8621b).intValue());
    }

    @Override // com.airbnb.epoxy.b0
    public void onModelBound(AbstractC3245w abstractC3245w, Object obj, int i10) {
        ArtistEpoxyController.buildModels$lambda$5$lambda$4((ArtistEpoxyController) this.f8620a, (MediaEntity) this.f8621b, (C3592g0) abstractC3245w, (AbstractC3235l.a) obj, i10);
    }
}
