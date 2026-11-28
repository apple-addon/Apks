package p195J3;

import ai.C8537n;
import com.apple.android.music.common.AbstractC11598a;
import com.apple.android.music.library.LibraryPrimaryViewModel;
import com.google.android.exoplayer2.upstream.HttpDataSource;
import com.google.android.exoplayer2.util.Predicate;
import p047C3.C0549w;
import p083Dh.InterfaceC0873e;
import p216K3.InterfaceC3183h;
import p984z0.C25613q;
import p987z3.C25746y;
import p987z3.InterfaceC25705F;

/* JADX INFO: renamed from: J3.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2444A implements C0549w.a, InterfaceC0873e, Predicate {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f7951a;

    public /* synthetic */ C2444A(int i10) {
        this.f7951a = i10;
    }

    /* JADX INFO: renamed from: a */
    public static C8537n m3845a(int i10, C25613q c25613q, boolean z10) {
        c25613q.mo31810P(i10);
        c25613q.m31917Y(z10);
        return new C8537n();
    }

    @Override // p083Dh.InterfaceC0873e
    public void accept(Object obj) throws Throwable {
        switch (this.f7951a) {
            case 3:
                int i10 = AbstractC11598a.f41912k;
                break;
            default:
                LibraryPrimaryViewModel.lambda$refreshHeaders$4((Throwable) obj);
                break;
        }
    }

    @Override // com.google.android.exoplayer2.util.Predicate
    public boolean evaluate(Object obj) {
        return HttpDataSource.lambda$static$0((String) obj);
    }

    @Override // p047C3.C0549w.a
    public void invoke(Object obj) {
        switch (this.f7951a) {
            case 0:
                ((InterfaceC2489b) obj).getClass();
                break;
            case 1:
                ((InterfaceC25705F.c) obj).onPlaybackStateChanged(1);
                break;
            default:
                ((InterfaceC3183h.a) obj).onReleased();
                break;
        }
    }

    public /* synthetic */ C2444A(InterfaceC2489b.a aVar, C25746y c25746y) {
        this.f7951a = 0;
    }
}
