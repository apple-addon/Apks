package p174I3;

import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.library.LibraryPrimaryViewModel;
import com.apple.android.music.player.fragment.NewPlayerQueueViewFragment;
import com.apple.android.music.utils.C15484C;
import kotlin.jvm.internal.C19981l;
import p047C3.C0549w;
import p083Dh.InterfaceC0873e;
import p196J4.C2672a3;
import p196J4.C2694e1;
import p196J4.C2767q2;
import p388Sa.C5768E;
import p452Ve.InterfaceC7197g;
import p926w6.C24320c;
import p987z3.C25738q;
import p987z3.InterfaceC25705F;

/* JADX INFO: renamed from: I3.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2252x implements C0549w.a, C0549w.b, C2672a3.g, InterfaceC7197g, InterfaceC0873e {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f7253a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f7254b;

    public /* synthetic */ C2252x(Object obj, int i10) {
        this.f7253a = i10;
        this.f7254b = obj;
    }

    @Override // p047C3.C0549w.b
    /* JADX INFO: renamed from: a */
    public void mo830a(Object obj, C25738q c25738q) {
        ((InterfaceC25705F.c) obj).onEvents(((C2694e1) this.f7254b).mo4350t0(), new InterfaceC25705F.b(c25738q));
    }

    @Override // p083Dh.InterfaceC0873e
    public void accept(Object obj) throws Throwable {
        Object obj2 = this.f7254b;
        switch (this.f7253a) {
            case 4:
                ((LibraryPrimaryViewModel) obj2).lambda$onStart$10((C24320c) obj);
                break;
            case 5:
                Throwable throwable = (Throwable) obj;
                String str = NewPlayerQueueViewFragment.f47753J0;
                C19981l.m26525g(throwable, "throwable");
                NewPlayerQueueViewFragment newPlayerQueueViewFragment = (NewPlayerQueueViewFragment) obj2;
                newPlayerQueueViewFragment.f47766n0 = true;
                if (newPlayerQueueViewFragment.f47767o0 != null) {
                    newPlayerQueueViewFragment.f47767o0 = Boolean.valueOf(newPlayerQueueViewFragment.f47765m0);
                }
                throwable.getMessage();
                break;
            default:
                ((C15484C) obj2).m19292a();
                break;
        }
    }

    @Override // p196J4.C2672a3.g
    /* JADX INFO: renamed from: f */
    public void mo219f(C2767q2.e eVar) {
        ((C2672a3) this.f7254b).f8482f.f8187t.mo4111h0();
    }

    @Override // p047C3.C0549w.a
    public void invoke(Object obj) {
        C2243s0 c2243s0 = (C2243s0) this.f7254b;
        ((InterfaceC25705F.c) obj).onPlayWhenReadyChanged(c2243s0.f7223l, c2243s0.f7224m);
    }

    @Override // p452Ve.InterfaceC7197g
    public void onSuccess(Object obj) {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        ((C5768E) this.f7254b).invoke(obj);
    }
}
