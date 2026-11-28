package H6;

import C3.C1004w;
import Dh.e;
import Dh.g;
import J3.InterfaceC1328b;
import Xg.f;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.medialibrary.results.j;
import com.apple.android.music.library.LibraryBaseViewModel;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import p326pg.v;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements e, C1004w.a, g, f.a, p326pg.d {
    @Override // Dh.e
    public void accept(Object obj) {
        SVMediaError sVMediaError;
        j jVar = (j) obj;
        if (jVar == null || (sVMediaError = jVar.f37823a) == null) {
            return;
        }
        sVMediaError.code();
    }

    @Override // Dh.g
    /* JADX INFO: renamed from: apply */
    public Object mo3apply(Object obj) {
        return LibraryBaseViewModel.lambda$getRefreshInstanceSingle$5((Boolean) obj);
    }

    @Override // p326pg.d
    public Object c(v vVar) {
        return ExecutorsRegistrar.f55546a.get();
    }

    @Override // Xg.f.a
    public String e(Context context) {
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        return applicationInfo != null ? String.valueOf(applicationInfo.targetSdkVersion) : "";
    }

    @Override // C3.C1004w.a
    public void invoke(Object obj) {
        ((InterfaceC1328b) obj).getClass();
    }
}
