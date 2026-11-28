package p075D9;

import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10411b0;
import com.apple.android.music.common.recyclerview.AbsolutePeekCarousel;
import com.apple.android.music.medialibrary.actions.RemoveOfflineAvailableMLAction;
import com.apple.android.music.profiles.BaseProfileEpoxyController;
import p083Dh.InterfaceC0873e;
import p196J4.AbstractServiceC2541A1;
import p196J4.BinderC2721i4;
import p196J4.C2572G2;
import p196J4.C2677b2;
import p196J4.C2767q2;
import p196J4.ExecutorC2640U1;
import p196J4.RunnableC2660Y1;
import p259M6.C3651d;
import p533Zf.InterfaceFutureC8297q;
import p579c8.C10150a;

/* JADX INFO: renamed from: D9.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0836m implements InterfaceC0873e, BinderC2721i4.f, InterfaceC10411b0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object f2821a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f2822b;

    public /* synthetic */ C0836m(Object obj, Object obj2) {
        this.f2821a = obj;
        this.f2822b = obj2;
    }

    @Override // p083Dh.InterfaceC0873e
    public void accept(Object obj) {
        RemoveOfflineAvailableMLAction removeOfflineAvailableMLAction = (RemoveOfflineAvailableMLAction) this.f2821a;
        removeOfflineAvailableMLAction.mo1477a();
        removeOfflineAvailableMLAction.m16893q(removeOfflineAvailableMLAction.f46647g, "RemoveOfflineAvailableMLAction clearItemDownloadState threw for entity with type " + ((C3651d) this.f2822b).m5648c() + ": " + ((Throwable) obj).getMessage());
    }

    @Override // p196J4.BinderC2721i4.f
    /* JADX INFO: renamed from: g */
    public Object mo1488g(C2572G2 c2572g2, C2767q2.e eVar, int i10) {
        C2677b2 c2677b2 = (C2677b2) c2572g2;
        C2767q2.e eVarM4235z = c2677b2.m4235z(eVar);
        InterfaceFutureC8297q interfaceFutureC8297qMo4068r = c2677b2.f8535H.mo4068r((AbstractServiceC2541A1.a) this.f2822b, c2677b2.f8534G, eVarM4235z, (String) this.f2821a);
        interfaceFutureC8297qMo4068r.mo8594o(new RunnableC2660Y1(c2677b2, interfaceFutureC8297qMo4068r, eVar), new ExecutorC2640U1(c2677b2));
        return interfaceFutureC8297qMo4068r;
    }

    @Override // com.airbnb.epoxy.InterfaceC10411b0
    public void onModelBound(AbstractC10469w abstractC10469w, Object obj, int i10) {
        BaseProfileEpoxyController baseProfileEpoxyController = (BaseProfileEpoxyController) this.f2822b;
        BaseProfileEpoxyController.addAbsolutePeekCarousel$lambda$19$lambda$18$lambda$15((String) this.f2821a, baseProfileEpoxyController, (C10150a) abstractC10469w, (AbsolutePeekCarousel) obj, i10);
    }
}
