package p196J4;

import com.apple.android.medialibrary.results.AbstractC10525l;
import p047C3.C0549w;
import p083Dh.InterfaceC0873e;
import p307Od.InterfaceC4473d;
import p328Pd.InterfaceC4612b;
import p377S.C5616o1;
import p452Ve.InterfaceC7197g;
import p987z3.InterfaceC25705F;

/* JADX INFO: renamed from: J4.n1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2748n1 implements C0549w.a, InterfaceC4612b.a, InterfaceC0873e, InterfaceC7197g {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object f8934a;

    public /* synthetic */ C2748n1(Object obj) {
        this.f8934a = obj;
    }

    @Override // p083Dh.InterfaceC0873e
    public void accept(Object obj) throws Throwable {
        ((InterfaceC0873e) this.f8934a).accept((AbstractC10525l) obj);
    }

    @Override // p328Pd.InterfaceC4612b.a
    /* JADX INFO: renamed from: d */
    public Object mo4207d() {
        return Integer.valueOf(((InterfaceC4473d) this.f8934a).mo6814e());
    }

    @Override // p047C3.C0549w.a
    public void invoke(Object obj) {
        ((InterfaceC25705F.c) obj).onShuffleModeEnabledChanged(((C2754o1.c) this.f8934a).f8969a.f8907i);
    }

    @Override // p452Ve.InterfaceC7197g
    public void onSuccess(Object obj) throws Exception {
        ((C5616o1) this.f8934a).invoke(obj);
    }
}
