package J4;

import C3.C1004w;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.collection.mediaapi.controller.PlaylistPageController;

/* JADX INFO: renamed from: J4.j1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1416j1 implements C1004w.a, Ve.g, com.airbnb.epoxy.b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f8643a;

    public /* synthetic */ C1416j1(Object obj) {
        this.f8643a = obj;
    }

    @Override // C3.C1004w.a
    public void invoke(Object obj) {
        ((z3.F.c) obj).onPlayerErrorChanged((p509z3.D) this.f8643a);
    }

    @Override // com.airbnb.epoxy.b0
    public void onModelBound(AbstractC3245w abstractC3245w, Object obj, int i10) {
        PlaylistPageController.addFooterModel$lambda$111$lambda$110((PlaylistPageController) this.f8643a, (com.apple.android.music.q1) abstractC3245w, (AbstractC3235l.a) obj, i10);
    }

    @Override // Ve.g
    public void onSuccess(Object obj) {
        ((Aa.a) this.f8643a).invoke(obj);
    }
}
