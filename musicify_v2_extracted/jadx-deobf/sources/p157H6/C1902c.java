package p157H6;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import com.apple.android.medialibrary.results.C10523j;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.library.LibraryBaseViewModel;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import p047C3.C0549w;
import p083Dh.InterfaceC0873e;
import p083Dh.InterfaceC0875g;
import p195J3.InterfaceC2489b;
import p493Xg.C7843f;
import pg.C21660v;
import pg.InterfaceC21642d;

/* JADX INFO: renamed from: H6.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1902c implements InterfaceC0873e, C0549w.a, InterfaceC0875g, C7843f.a, InterfaceC21642d {
    @Override // p083Dh.InterfaceC0873e
    public void accept(Object obj) {
        SVMediaError sVMediaError;
        C10523j c10523j = (C10523j) obj;
        if (c10523j == null || (sVMediaError = c10523j.f38418a) == null) {
            return;
        }
        sVMediaError.code();
    }

    @Override // p083Dh.InterfaceC0875g
    /* JADX INFO: renamed from: apply */
    public Object mo32311apply(Object obj) {
        return LibraryBaseViewModel.lambda$getRefreshInstanceSingle$5((Boolean) obj);
    }

    @Override // pg.InterfaceC21642d
    /* JADX INFO: renamed from: c */
    public Object mo135c(C21660v c21660v) {
        return ExecutorsRegistrar.f57020a.get();
    }

    @Override // p493Xg.C7843f.a
    /* JADX INFO: renamed from: e */
    public String mo3206e(Context context) {
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        return applicationInfo != null ? String.valueOf(applicationInfo.targetSdkVersion) : "";
    }

    @Override // p047C3.C0549w.a
    public void invoke(Object obj) {
        ((InterfaceC2489b) obj).getClass();
    }
}
