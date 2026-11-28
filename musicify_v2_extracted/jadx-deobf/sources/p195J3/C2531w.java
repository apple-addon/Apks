package p195J3;

import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.common.activity.TopNavigationActivity;
import com.apple.android.music.library.LibraryBaseViewModel;
import p047C3.C0549w;
import p083Dh.InterfaceC0873e;
import p521Z3.InterfaceC8183M;
import p712ja.C19388L0;
import p712ja.C19412Y;
import p987z3.C25739r;

/* JADX INFO: renamed from: J3.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2531w implements C0549w.a, InterfaceC0873e {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f8066a;

    public /* synthetic */ C2531w(int i10) {
        this.f8066a = i10;
    }

    /* JADX INFO: renamed from: a */
    public static void m4039a(C25739r.a aVar, InterfaceC8183M interfaceC8183M) {
        interfaceC8183M.mo5385f(new C25739r(aVar));
    }

    @Override // p083Dh.InterfaceC0873e
    public void accept(Object obj) throws Throwable {
        switch (this.f8066a) {
            case 2:
                MediaLibrary.EnumC10497b enumC10497b = (MediaLibrary.EnumC10497b) obj;
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                C19412Y.m25747q(enumC10497b == null ? MediaLibrary.EnumC10497b.AddToPlaylistBehaviorUndecided : enumC10497b);
                if (enumC10497b == MediaLibrary.EnumC10497b.AddToPlaylistBehaviorAddToLibrary || enumC10497b == MediaLibrary.EnumC10497b.AddToPlaylistBehaviorAddToPlaylistOnly) {
                    C19388L0.m25696a().m25683h(C19388L0.f62092l, Boolean.TRUE);
                }
                break;
            case 3:
                boolean z10 = TopNavigationActivity.f42484a1;
                break;
            default:
                LibraryBaseViewModel.lambda$observeForLibraryUpdateEvents$1((Boolean) obj);
                break;
        }
    }

    @Override // p047C3.C0549w.a
    public void invoke(Object obj) {
        ((InterfaceC2489b) obj).getClass();
    }
}
