package p196J4;

import bi.C10083v;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10411b0;
import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.music.C10557E0;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController;
import com.apple.android.music.common.ReactionsFragment;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.room.BaseRoomViewModel;
import com.apple.android.music.settings.fragment.C14798e;
import com.google.android.material.tabs.C17681c;
import com.google.android.material.tabs.TabLayout;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import p083Dh.InterfaceC0873e;
import p253M0.C3581n;
import p253M0.InterfaceC3572e;
import p533Zf.C8295o;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: J4.o3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2756o3 implements BinderC2721i4.f, InterfaceC3572e, C17681c.b, InterfaceC0873e, InterfaceC10411b0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f9005a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f9006b;

    public /* synthetic */ C2756o3(Object obj, int i10) {
        this.f9005a = i10;
        this.f9006b = obj;
    }

    @Override // p083Dh.InterfaceC0873e
    public void accept(Object obj) throws Throwable {
        switch (this.f9005a) {
            case 3:
                ((BaseRoomViewModel) this.f9006b).lambda$loadRoomData$0((Throwable) obj);
                break;
            default:
                C14798e c14798e = (C14798e) this.f9006b;
                c14798e.f50552g.m5112t((AbstractC10525l) obj, 3);
                c14798e.m18973u1();
                break;
        }
    }

    @Override // com.google.android.material.tabs.C17681c.b
    /* JADX INFO: renamed from: b */
    public void mo221b(TabLayout.C17675g c17675g, int i10) {
        ReactionsFragment reactionsFragment = (ReactionsFragment) this.f9006b;
        if (i10 == 0) {
            String string = reactionsFragment.getString(R.string.reactions_all);
            List<MediaEntity> allReactions = reactionsFragment.m15853d1().getAllReactions();
            c17675g.m22525b(string + "  " + (allReactions != null ? Integer.valueOf(allReactions.size()) : null));
            return;
        }
        String str = reactionsFragment.m15853d1().getReactionList().get(i10 - 1);
        ArrayList<MediaEntity> arrayList = reactionsFragment.m15853d1().getReactionToListMap().get(str);
        c17675g.m22525b(str + "  " + (arrayList != null ? Integer.valueOf(arrayList.size()) : null));
    }

    @Override // p253M0.InterfaceC3572e
    public void dispose() {
        InterfaceC21237p interfaceC21237p = (InterfaceC21237p) this.f9006b;
        synchronized (C3581n.f12048c) {
            C3581n.f12053h = C10083v.m14461q0((List) ((Iterable) C3581n.f12053h), interfaceC21237p);
            Unit unit = Unit.f64582a;
        }
    }

    @Override // p196J4.BinderC2721i4.f
    /* JADX INFO: renamed from: g */
    public Object mo1488g(C2572G2 c2572g2, C2767q2.e eVar, int i10) {
        C2677b2 c2677b2 = (C2677b2) c2572g2;
        C2767q2.e eVarM4235z = c2677b2.m4235z(eVar);
        AbstractServiceC2541A1.b.InterfaceC25967b interfaceC25967b = c2677b2.f8535H;
        AbstractServiceC2541A1.b bVar = c2677b2.f8534G;
        String str = (String) this.f9006b;
        C8295o c8295oMo4067q = interfaceC25967b.mo4067q(bVar, eVarM4235z, str);
        c8295oMo4067q.mo8594o(new RunnableC2665Z1(c2677b2, eVar, str), new ExecutorC2640U1(c2677b2));
        return c8295oMo4067q;
    }

    @Override // com.airbnb.epoxy.InterfaceC10411b0
    public void onModelBound(AbstractC10469w abstractC10469w, Object obj, int i10) {
        NewPlaylistPageController.buildModelsNewPlaylist$lambda$10$lambda$7((NewPlaylistPageController) this.f9006b, (C10557E0) abstractC10469w, (AbstractC10432l.a) obj, i10);
    }
}
