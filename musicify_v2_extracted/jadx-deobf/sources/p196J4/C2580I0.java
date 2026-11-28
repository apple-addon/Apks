package p196J4;

import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController;
import com.google.android.material.tabs.C17681c;
import com.google.android.material.tabs.TabLayout;
import java.util.LinkedList;
import p047C3.C0549w;
import p083Dh.InterfaceC0874f;
import p301O7.C4402c;
import p301O7.C4406g;
import p987z3.InterfaceC25705F;

/* JADX INFO: renamed from: J4.I0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2580I0 implements C0549w.a, InterfaceC0874f, C17681c.b {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object f8225a;

    public /* synthetic */ C2580I0(Object obj) {
        this.f8225a = obj;
    }

    @Override // p083Dh.InterfaceC0874f
    /* JADX INFO: renamed from: a */
    public Object mo1535a(Object obj, Object obj2, Object obj3, Object obj4) {
        ((C4406g) this.f8225a).getClass();
        LinkedList linkedListM6732b = C4406g.m6732b((AbstractC10525l) obj);
        LinkedList linkedListM6732b2 = C4406g.m6732b((AbstractC10525l) obj2);
        LinkedList linkedListM6732b3 = C4406g.m6732b((AbstractC10525l) obj3);
        LinkedList linkedListM6732b4 = C4406g.m6732b((AbstractC10525l) obj4);
        C4402c c4402c = new C4402c();
        c4402c.f14968a = linkedListM6732b;
        c4402c.f14969b = linkedListM6732b2;
        c4402c.f14970c = linkedListM6732b3;
        c4402c.f14971d = linkedListM6732b4;
        return c4402c;
    }

    @Override // com.google.android.material.tabs.C17681c.b
    /* JADX INFO: renamed from: b */
    public void mo221b(TabLayout.C17675g c17675g, int i10) {
        NewPlaylistPageController.createTabLayout$lambda$25((NewPlaylistPageController) this.f8225a, c17675g, i10);
    }

    @Override // p047C3.C0549w.a
    public void invoke(Object obj) {
        ((InterfaceC25705F.c) obj).onShuffleModeEnabledChanged(((C2745m4) this.f8225a).f8907i);
    }
}
