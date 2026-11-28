package J3;

import C3.C1004w;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.common.activity.TopNavigationActivity;
import com.apple.android.music.library.LibraryBaseViewModel;

/* JADX INFO: renamed from: J3.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1365w implements C1004w.a, Dh.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7975a;

    public /* synthetic */ C1365w(int i10) {
        this.f7975a = i10;
    }

    public static void a(z3.r.a aVar, Z3.M m10) {
        m10.f(new p509z3.r(aVar));
    }

    @Override // Dh.e
    public void accept(Object obj) throws Throwable {
        switch (this.f7975a) {
            case 2:
                MediaLibrary.b bVar = (MediaLibrary.b) obj;
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                p202ja.Y.q(bVar == null ? MediaLibrary.b.AddToPlaylistBehaviorUndecided : bVar);
                if (bVar == MediaLibrary.b.AddToPlaylistBehaviorAddToLibrary || bVar == MediaLibrary.b.AddToPlaylistBehaviorAddToPlaylistOnly) {
                    p202ja.L0.a().h(p202ja.L0.l, Boolean.TRUE);
                }
                break;
            case 3:
                boolean z10 = TopNavigationActivity.f41292a1;
                break;
            default:
                LibraryBaseViewModel.lambda$observeForLibraryUpdateEvents$1((Boolean) obj);
                break;
        }
    }

    @Override // C3.C1004w.a
    public void invoke(Object obj) {
        ((InterfaceC1328b) obj).getClass();
    }
}
