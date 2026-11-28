package M5;

import J4.N1;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3245w;
import com.airbnb.epoxy.b0;
import com.apple.android.music.L;
import com.apple.android.music.collection.mediaapi.controller.PlaylistPageController;
import com.apple.android.music.mediaapi.models.Playlist;
import java.io.Serializable;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class o implements T1.c.InterfaceC0208c, b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f12274a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Serializable f12275b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f12276c;

    public /* synthetic */ o(Serializable serializable, Object obj, Object obj2) {
        this.f12274a = obj;
        this.f12275b = serializable;
        this.f12276c = obj2;
    }

    @Override // T1.c.InterfaceC0208c
    public Object g(T1.c.a aVar) {
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        F6.f fVar = new F6.f(atomicBoolean, 1);
        EnumC1648h enumC1648h = EnumC1648h.INSTANCE;
        T1.f<Void> fVar2 = aVar.f20783c;
        if (fVar2 != null) {
            fVar2.o(fVar, enumC1648h);
        }
        ((androidx.work.impl.utils.m) ((V5.a) this.f12274a)).execute(new N1(atomicBoolean, aVar, (p308oi.a) this.f12276c, 3));
        return (String) this.f12275b;
    }

    @Override // com.airbnb.epoxy.b0
    public void onModelBound(AbstractC3245w abstractC3245w, Object obj, int i10) {
        PlaylistPageController.addHeaderModel$lambda$28$lambda$22((PlaylistPageController) this.f12274a, (Playlist) this.f12275b, (Integer) this.f12276c, (L) abstractC3245w, (AbstractC3235l.a) obj, i10);
    }
}
