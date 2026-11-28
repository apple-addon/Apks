package p134G4;

import android.view.View;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10423g0;
import com.airbnb.epoxy.InterfaceC10427i0;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.collection.mediaapi.controller.AlbumPageController;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment;
import com.apple.android.music.library.fragments.LibraryActivityFragment;
import kotlin.jvm.internal.C19981l;
import p047C3.C0549w;
import p083Dh.InterfaceC0873e;
import p195J3.InterfaceC2489b;
import p216K3.InterfaceC3183h;
import p521Z3.InterfaceC8200n;
import p521Z3.InterfaceC8204r;
import p828q7.C21857a;
import p828q7.C21859c;
import p943x2.C24861E;
import p943x2.C24877V;
import p943x2.InterfaceC24895q;

/* JADX INFO: renamed from: G4.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1505A implements InterfaceC8204r, C0549w.a, InterfaceC10427i0, InterfaceC0873e, InterfaceC24895q, InterfaceC10423g0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4654a;

    public /* synthetic */ C1505A(int i10) {
        this.f4654a = i10;
    }

    /* JADX INFO: renamed from: b */
    public static String m2595b(Object obj, String str) {
        return str + obj;
    }

    /* JADX INFO: renamed from: c */
    public static void m2596c(StringBuilder sb2, String str, String str2, String str3, String str4) {
        sb2.append(str);
        sb2.append(str2);
        sb2.append(str3);
        sb2.append(str4);
    }

    @Override // p083Dh.InterfaceC0873e
    public void accept(Object obj) {
        switch (this.f4654a) {
            case 5:
                Throwable throwable = (Throwable) obj;
                C19981l.m26525g(throwable, "throwable");
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                throwable.getMessage();
                break;
            default:
                int i10 = LibraryActivityFragment.f45004j;
                break;
        }
    }

    @Override // p521Z3.InterfaceC8204r
    public InterfaceC8200n[] createExtractors() {
        return new InterfaceC8200n[]{new C1506B()};
    }

    @Override // com.airbnb.epoxy.InterfaceC10423g0
    /* JADX INFO: renamed from: d */
    public void mo220d(AbstractC10469w abstractC10469w, Object obj) {
        AlbumPageController.buildModelsInternal$lambda$87$lambda$86$lambda$85((C21859c) abstractC10469w, (C21857a) obj);
    }

    @Override // p943x2.InterfaceC24895q
    /* JADX INFO: renamed from: f */
    public C24877V mo223f(View v9, C24877V c24877v) {
        PlaylistFragment.C10894a c10894a = PlaylistFragment.f40088g0;
        C19981l.m26525g(v9, "v");
        C24861E.m30922g(v9, c24877v);
        return c24877v;
    }

    @Override // com.airbnb.epoxy.InterfaceC10427i0
    /* JADX INFO: renamed from: g */
    public void mo218g(AbstractC10469w abstractC10469w, Object obj, int i10) {
    }

    @Override // p047C3.C0549w.a
    public void invoke(Object obj) {
        switch (this.f4654a) {
            case 1:
                ((InterfaceC2489b) obj).getClass();
                break;
            default:
                ((InterfaceC3183h.a) obj).mo4975b();
                break;
        }
    }

    public /* synthetic */ C1505A(InterfaceC2489b.a aVar, long j10) {
        this.f4654a = 1;
    }
}
