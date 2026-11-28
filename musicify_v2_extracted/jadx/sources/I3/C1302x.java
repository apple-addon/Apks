package I3;

import C3.C1004w;
import J4.C1373a3;
import J4.C1391e1;
import J4.C1452q2;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.library.LibraryPrimaryViewModel;
import com.apple.android.music.player.fragment.NewPlayerQueueViewFragment;
import p509z3.C7054q;

/* JADX INFO: renamed from: I3.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1302x implements C1004w.a, C1004w.b, C1373a3.g, Ve.g, Dh.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7179a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f7180b;

    public /* synthetic */ C1302x(Object obj, int i10) {
        this.f7179a = i10;
        this.f7180b = obj;
    }

    @Override // C3.C1004w.b
    public void a(Object obj, C7054q c7054q) {
        ((z3.F.c) obj).onEvents(((C1391e1) this.f7180b).t0(), new z3.F.b(c7054q));
    }

    @Override // Dh.e
    public void accept(Object obj) throws Throwable {
        Object obj2 = this.f7180b;
        switch (this.f7179a) {
            case 4:
                ((LibraryPrimaryViewModel) obj2).lambda$onStart$10((p452w6.c) obj);
                break;
            case 5:
                Throwable throwable = (Throwable) obj;
                String str = NewPlayerQueueViewFragment.f46482J0;
                kotlin.jvm.internal.l.g(throwable, "throwable");
                NewPlayerQueueViewFragment newPlayerQueueViewFragment = (NewPlayerQueueViewFragment) obj2;
                newPlayerQueueViewFragment.f46495n0 = true;
                if (newPlayerQueueViewFragment.f46496o0 != null) {
                    newPlayerQueueViewFragment.f46496o0 = Boolean.valueOf(newPlayerQueueViewFragment.f46494m0);
                }
                throwable.getMessage();
                break;
            default:
                ((com.apple.android.music.utils.C) obj2).a();
                break;
        }
    }

    @Override // J4.C1373a3.g
    public void f(C1452q2.e eVar) {
        ((C1373a3) this.f7180b).f8389f.f8095t.h0();
    }

    @Override // C3.C1004w.a
    public void invoke(Object obj) {
        s0 s0Var = (s0) this.f7180b;
        ((z3.F.c) obj).onPlayWhenReadyChanged(s0Var.l, s0Var.f7151m);
    }

    @Override // Ve.g
    public void onSuccess(Object obj) {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        ((Sa.E) this.f7180b).invoke(obj);
    }
}
