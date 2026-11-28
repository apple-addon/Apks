package J4;

import C3.C1004w;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class F0 implements C1004w.a, Dh.e, com.airbnb.epoxy.g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f8051a;

    public /* synthetic */ F0(Object obj) {
        this.f8051a = obj;
    }

    @Override // Dh.e
    public void accept(Object obj) {
        Long l = (Long) obj;
        int i10 = com.apple.android.music.settings.fragment.e.f49175Q;
        com.apple.android.music.settings.fragment.e eVar = (com.apple.android.music.settings.fragment.e) this.f8051a;
        eVar.getClass();
        if (l.longValue() != 0) {
            Ka.c cVar = eVar.f49185g;
            com.apple.android.music.settings.fragment.f fVar = new com.apple.android.music.settings.fragment.f(eVar, l);
            cVar.getClass();
            cVar.f10748f.put(0, new Ka.b(cVar, fVar, fVar));
        } else {
            Ka.c cVar2 = eVar.f49185g;
            cVar2.getClass();
            cVar2.f10748f.put(0, new Ka.b(cVar2, null, null));
        }
        eVar.u1();
    }

    @Override // com.airbnb.epoxy.g0
    public void d(AbstractC3245w abstractC3245w, Object obj) {
        NewPlaylistPageController.buildModelsNewPlaylist$lambda$10$lambda$9((NewPlaylistPageController) this.f8051a, (com.apple.android.music.E0) abstractC3245w, (AbstractC3235l.a) obj);
    }

    @Override // C3.C1004w.a
    public void invoke(Object obj) {
        ((z3.F.c) obj).onPlaybackSuppressionReasonChanged(((m4) this.f8051a).f8820z);
    }
}
