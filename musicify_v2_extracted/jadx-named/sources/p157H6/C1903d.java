package p157H6;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10423g0;
import com.apple.android.music.C10577L;
import com.apple.android.music.collection.mediaapi.controller.PlaylistPageController;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import kotlin.jvm.internal.C19981l;
import p047C3.C0549w;
import p083Dh.InterfaceC0873e;
import p174I3.C2207a0;
import p174I3.C2226k;
import p493Xg.C7843f;
import p987z3.InterfaceC25705F;
import pg.C21660v;
import pg.InterfaceC21642d;

/* JADX INFO: renamed from: H6.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1903d implements InterfaceC0873e, C0549w.a, C7843f.a, InterfaceC10423g0, InterfaceC21642d {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6185a;

    public /* synthetic */ C1903d(int i10) {
        this.f6185a = i10;
    }

    @Override // p083Dh.InterfaceC0873e
    public void accept(Object obj) {
        switch (this.f6185a) {
            case 0:
                Throwable it = (Throwable) obj;
                C19981l.m26525g(it, "it");
                it.toString();
                break;
            default:
                C19981l.m26525g((Boolean) obj, "it");
                break;
        }
    }

    @Override // pg.InterfaceC21642d
    /* JADX INFO: renamed from: c */
    public Object mo135c(C21660v c21660v) {
        return ExecutorsRegistrar.f57022c.get();
    }

    @Override // com.airbnb.epoxy.InterfaceC10423g0
    /* JADX INFO: renamed from: d */
    public void mo220d(AbstractC10469w abstractC10469w, Object obj) {
        PlaylistPageController.addHeaderModel$lambda$28$lambda$24((C10577L) abstractC10469w, (AbstractC10432l.a) obj);
    }

    @Override // p493Xg.C7843f.a
    /* JADX INFO: renamed from: e */
    public String mo3206e(Context context) {
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        return applicationInfo != null ? String.valueOf(applicationInfo.minSdkVersion) : "";
    }

    @Override // p047C3.C0549w.a
    public void invoke(Object obj) {
        ((InterfaceC25705F.c) obj).onPlayerError(new C2226k(2, new C2207a0("Player release timed out."), 1003));
    }
}
