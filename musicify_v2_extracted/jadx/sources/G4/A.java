package G4;

import C3.C1004w;
import J3.InterfaceC1328b;
import K3.InterfaceC1605h;
import Z3.InterfaceC2806n;
import android.view.View;
import com.airbnb.epoxy.AbstractC3245w;
import com.airbnb.epoxy.g0;
import com.airbnb.epoxy.i0;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.collection.mediaapi.controller.AlbumPageController;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment;
import com.apple.android.music.library.fragments.LibraryActivityFragment;
import p468x2.InterfaceC6773q;
import p468x2.V;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class A implements Z3.r, C1004w.a, i0, Dh.e, InterfaceC6773q, g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4633a;

    public /* synthetic */ A(int i10) {
        this.f4633a = i10;
    }

    public static String b(Object obj, String str) {
        return str + obj;
    }

    public static void c(StringBuilder sb2, String str, String str2, String str3, String str4) {
        sb2.append(str);
        sb2.append(str2);
        sb2.append(str3);
        sb2.append(str4);
    }

    @Override // Dh.e
    public void accept(Object obj) {
        switch (this.f4633a) {
            case 5:
                Throwable throwable = (Throwable) obj;
                kotlin.jvm.internal.l.g(throwable, "throwable");
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                throwable.getMessage();
                break;
            default:
                int i10 = LibraryActivityFragment.f43778j;
                break;
        }
    }

    @Override // Z3.r
    public InterfaceC2806n[] createExtractors() {
        return new InterfaceC2806n[]{new B()};
    }

    @Override // com.airbnb.epoxy.g0
    public void d(AbstractC3245w abstractC3245w, Object obj) {
        AlbumPageController.buildModelsInternal$lambda$87$lambda$86$lambda$85((p337q7.c) abstractC3245w, (p337q7.a) obj);
    }

    @Override // p468x2.InterfaceC6773q
    public V f(View v9, V v10) {
        PlaylistFragment.a aVar = PlaylistFragment.f38916g0;
        kotlin.jvm.internal.l.g(v9, "v");
        p468x2.E.g(v9, v10);
        return v10;
    }

    @Override // com.airbnb.epoxy.i0
    public void g(AbstractC3245w abstractC3245w, Object obj, int i10) {
    }

    @Override // C3.C1004w.a
    public void invoke(Object obj) {
        switch (this.f4633a) {
            case 1:
                ((InterfaceC1328b) obj).getClass();
                break;
            default:
                ((InterfaceC1605h.a) obj).b();
                break;
        }
    }

    public /* synthetic */ A(InterfaceC1328b.a aVar, long j10) {
        this.f4633a = 1;
    }
}
