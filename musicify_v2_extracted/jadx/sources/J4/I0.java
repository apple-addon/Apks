package J4;

import C3.C1004w;
import com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController;
import com.google.android.material.tabs.TabLayout;
import java.util.LinkedList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class I0 implements C1004w.a, Dh.f, com.google.android.material.tabs.c.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f8132a;

    public /* synthetic */ I0(Object obj) {
        this.f8132a = obj;
    }

    @Override // Dh.f
    public Object a(Object obj, Object obj2, Object obj3, Object obj4) {
        ((O7.g) this.f8132a).getClass();
        LinkedList linkedListB = O7.g.b((com.apple.android.medialibrary.results.l) obj);
        LinkedList linkedListB2 = O7.g.b((com.apple.android.medialibrary.results.l) obj2);
        LinkedList linkedListB3 = O7.g.b((com.apple.android.medialibrary.results.l) obj3);
        LinkedList linkedListB4 = O7.g.b((com.apple.android.medialibrary.results.l) obj4);
        O7.c cVar = new O7.c();
        cVar.f14779a = linkedListB;
        cVar.f14780b = linkedListB2;
        cVar.f14781c = linkedListB3;
        cVar.f14782d = linkedListB4;
        return cVar;
    }

    @Override // com.google.android.material.tabs.c.b
    public void b(TabLayout.g gVar, int i10) {
        NewPlaylistPageController.createTabLayout$lambda$25((NewPlaylistPageController) this.f8132a, gVar, i10);
    }

    @Override // C3.C1004w.a
    public void invoke(Object obj) {
        ((z3.F.c) obj).onShuffleModeEnabledChanged(((m4) this.f8132a).f8805i);
    }
}
