package J4;

import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController;
import com.apple.android.music.common.ReactionsFragment;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.room.BaseRoomViewModel;
import com.google.android.material.tabs.TabLayout;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;

/* JADX INFO: renamed from: J4.o3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1443o3 implements i4.f, M0.e, com.google.android.material.tabs.c.b, Dh.e, com.airbnb.epoxy.b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8898a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8899b;

    public /* synthetic */ C1443o3(Object obj, int i10) {
        this.f8898a = i10;
        this.f8899b = obj;
    }

    @Override // Dh.e
    public void accept(Object obj) throws Throwable {
        switch (this.f8898a) {
            case 3:
                ((BaseRoomViewModel) this.f8899b).lambda$loadRoomData$0((Throwable) obj);
                break;
            default:
                com.apple.android.music.settings.fragment.e eVar = (com.apple.android.music.settings.fragment.e) this.f8899b;
                eVar.f49185g.t((com.apple.android.medialibrary.results.l) obj, 3);
                eVar.u1();
                break;
        }
    }

    @Override // com.google.android.material.tabs.c.b
    public void b(TabLayout.g gVar, int i10) {
        ReactionsFragment reactionsFragment = (ReactionsFragment) this.f8899b;
        if (i10 == 0) {
            String string = reactionsFragment.getString(R.string.reactions_all);
            List<MediaEntity> allReactions = reactionsFragment.d1().getAllReactions();
            gVar.b(string + "  " + (allReactions != null ? Integer.valueOf(allReactions.size()) : null));
            return;
        }
        String str = reactionsFragment.d1().getReactionList().get(i10 - 1);
        ArrayList<MediaEntity> arrayList = reactionsFragment.d1().getReactionToListMap().get(str);
        gVar.b(str + "  " + (arrayList != null ? Integer.valueOf(arrayList.size()) : null));
    }

    @Override // M0.e
    public void dispose() {
        p308oi.p pVar = (p308oi.p) this.f8899b;
        synchronized (M0.n.f11908c) {
            M0.n.f11913h = p042bi.v.q0((List) ((Iterable) M0.n.f11913h), pVar);
            Unit unit = Unit.f62964a;
        }
    }

    @Override // J4.i4.f
    public Object g(G2 g10, C1452q2.e eVar, int i10) {
        C1377b2 c1377b2 = (C1377b2) g10;
        C1452q2.e eVarZ = c1377b2.z(eVar);
        A1.b.InterfaceC0072b interfaceC0072b = c1377b2.f8440H;
        A1.b bVar = c1377b2.f8439G;
        String str = (String) this.f8899b;
        Zf.o oVarQ = interfaceC0072b.q(bVar, eVarZ, str);
        oVarQ.o(new Z1(c1377b2, eVar, str), new U1(c1377b2));
        return oVarQ;
    }

    @Override // com.airbnb.epoxy.b0
    public void onModelBound(AbstractC3245w abstractC3245w, Object obj, int i10) {
        NewPlaylistPageController.buildModelsNewPlaylist$lambda$10$lambda$7((NewPlaylistPageController) this.f8899b, (com.apple.android.music.E0) abstractC3245w, (AbstractC3235l.a) obj, i10);
    }
}
