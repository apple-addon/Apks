package p177I6;

import android.content.Context;
import com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.commerce.fragments.C11378b;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.applemediaservices.onboardingkit.p587ui.BuildConfig;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import java.util.ArrayList;
import p047C3.C0549w;
import p083Dh.InterfaceC0873e;
import p136G6.InterfaceC1572k;
import p195J3.InterfaceC2489b;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p493Xg.C7843f;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p712ja.C19422c;
import p712ja.C19425d;
import p753lh.C20390b;
import pg.C21660v;
import pg.InterfaceC21642d;

/* JADX INFO: renamed from: I6.P */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2282P implements InterfaceC1572k, C0549w.a, InterfaceC0873e, C7843f.a, InterfaceC21642d {
    /* JADX INFO: renamed from: a */
    public static float m3637a(float f10, float f11, float f12, float f13) {
        return ((f10 - f11) * f12) + f13;
    }

    /* JADX INFO: renamed from: d */
    public static C11378b.c m3638d(ArrayList arrayList, C11378b.d dVar) {
        arrayList.add(dVar);
        return new C11378b.c();
    }

    @Override // p083Dh.InterfaceC0873e
    public void accept(Object obj) throws Throwable {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        C20390b c20390bM26863b = C20390b.m26863b();
        synchronized (c20390bM26863b.f66131c) {
            c20390bM26863b.f66131c.clear();
        }
        MediaApiRepositoryHolder.INSTANCE.clearBlocking();
        C19422c c19422c = C19422c.f62311a;
        C7858c c7858c = C4087Y.f13770a;
        C4101g.m6222d(ExecutorC7857b.f26834b, new C19425d(2, null));
    }

    @Override // p136G6.InterfaceC1572k
    /* JADX INFO: renamed from: b */
    public void mo1781b(UpdateLibraryEvent updateLibraryEvent) {
        int i10 = C2283Q.f7332l;
    }

    @Override // pg.InterfaceC21642d
    /* JADX INFO: renamed from: c */
    public Object mo135c(C21660v c21660v) {
        return ExecutorsRegistrar.f57021b.get();
    }

    @Override // p493Xg.C7843f.a
    /* JADX INFO: renamed from: e */
    public String mo3206e(Context context) {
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

    @Override // p047C3.C0549w.a
    public void invoke(Object obj) {
        ((InterfaceC2489b) obj).getClass();
    }
}
