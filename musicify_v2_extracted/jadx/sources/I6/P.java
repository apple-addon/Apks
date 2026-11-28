package I6;

import C3.C1004w;
import J3.InterfaceC1328b;
import Nj.C1699g;
import Nj.Y;
import android.content.Context;
import com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.commerce.fragments.C3368b;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.applemediaservices.onboardingkit.ui.BuildConfig;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import java.util.ArrayList;
import p202ja.C5107c;
import p202ja.C5109d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class P implements G6.k, C1004w.a, Dh.e, Xg.f.a, p326pg.d {
    public static float a(float f10, float f11, float f12, float f13) {
        return ((f10 - f11) * f12) + f13;
    }

    public static C3368b.c d(ArrayList arrayList, C3368b.d dVar) {
        arrayList.add(dVar);
        return new C3368b.c();
    }

    @Override // Dh.e
    public void accept(Object obj) throws Throwable {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        p248lh.b bVarB = p248lh.b.b();
        synchronized (bVarB.f64486c) {
            bVarB.f64486c.clear();
        }
        MediaApiRepositoryHolder.INSTANCE.clearBlocking();
        C5107c c5107c = C5107c.f60731a;
        Xj.c cVar = Y.f13596a;
        C1699g.d(Xj.b.f26480b, new C5109d(2, null));
    }

    @Override // G6.k
    public void b(UpdateLibraryEvent updateLibraryEvent) {
        int i10 = Q.l;
    }

    @Override // p326pg.d
    public Object c(p326pg.v vVar) {
        return ExecutorsRegistrar.f55547b.get();
    }

    @Override // Xg.f.a
    public String e(Context context) {
        if (context.getPackageManager().hasSystemFeature("android.hardware.type.television")) {
            return BuildConfig.FLAVOR;
        }
        if (context.getPackageManager().hasSystemFeature("android.hardware.type.watch")) {
            return "watch";
        }
        if (context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
            return "auto";
        }
        return context.getPackageManager().hasSystemFeature("android.hardware.type.embedded") ? "embedded" : "";
    }

    @Override // C3.C1004w.a
    public void invoke(Object obj) {
        ((InterfaceC1328b) obj).getClass();
    }
}
