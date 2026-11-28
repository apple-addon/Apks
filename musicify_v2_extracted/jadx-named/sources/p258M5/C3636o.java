package p258M5;

import androidx.work.impl.utils.C9569m;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10411b0;
import com.apple.android.music.C10577L;
import com.apple.android.music.collection.mediaapi.controller.PlaylistPageController;
import com.apple.android.music.mediaapi.models.Playlist;
import java.io.Serializable;
import java.util.concurrent.atomic.AtomicBoolean;
import p115F6.RunnableC1296f;
import p196J4.RunnableC2606N1;
import p399T1.C6265c;
import p399T1.C6268f;
import p443V5.InterfaceExecutorC7044a;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: M5.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C3636o implements C6265c.c, InterfaceC10411b0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object f12426a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Serializable f12427b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f12428c;

    public /* synthetic */ C3636o(Serializable serializable, Object obj, Object obj2) {
        this.f12426a = obj;
        this.f12427b = serializable;
        this.f12428c = obj2;
    }

    @Override // p399T1.C6265c.c
    /* JADX INFO: renamed from: g */
    public Object mo833g(C6265c.a aVar) {
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        RunnableC1296f runnableC1296f = new RunnableC1296f(atomicBoolean, 1);
        EnumC3629h enumC3629h = EnumC3629h.INSTANCE;
        C6268f<Void> c6268f = aVar.f21046c;
        if (c6268f != null) {
            c6268f.mo8594o(runnableC1296f, enumC3629h);
        }
        ((C9569m) ((InterfaceExecutorC7044a) this.f12426a)).execute(new RunnableC2606N1(atomicBoolean, aVar, (InterfaceC21222a) this.f12428c, 3));
        return (String) this.f12427b;
    }

    @Override // com.airbnb.epoxy.InterfaceC10411b0
    public void onModelBound(AbstractC10469w abstractC10469w, Object obj, int i10) {
        PlaylistPageController.addHeaderModel$lambda$28$lambda$22((PlaylistPageController) this.f12426a, (Playlist) this.f12427b, (Integer) this.f12428c, (C10577L) abstractC10469w, (AbstractC10432l.a) obj, i10);
    }
}
