package H6;

import C3.C1004w;
import Dh.e;
import I3.C1279a0;
import I3.C1290k;
import Xg.f;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3245w;
import com.airbnb.epoxy.g0;
import com.apple.android.music.L;
import com.apple.android.music.collection.mediaapi.controller.PlaylistPageController;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import kotlin.jvm.internal.l;
import p326pg.v;
import p509z3.F;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements e, C1004w.a, f.a, g0, p326pg.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6133a;

    public /* synthetic */ d(int i10) {
        this.f6133a = i10;
    }

    @Override // Dh.e
    public void accept(Object obj) {
        switch (this.f6133a) {
            case 0:
                Throwable it = (Throwable) obj;
                l.g(it, "it");
                it.toString();
                break;
            default:
                l.g((Boolean) obj, "it");
                break;
        }
    }

    @Override // p326pg.d
    public Object c(v vVar) {
        return ExecutorsRegistrar.f55548c.get();
    }

    @Override // com.airbnb.epoxy.g0
    public void d(AbstractC3245w abstractC3245w, Object obj) {
        PlaylistPageController.addHeaderModel$lambda$28$lambda$24((L) abstractC3245w, (AbstractC3235l.a) obj);
    }

    @Override // Xg.f.a
    public String e(Context context) {
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        return applicationInfo != null ? String.valueOf(applicationInfo.minSdkVersion) : "";
    }

    @Override // C3.C1004w.a
    public void invoke(Object obj) {
        ((F.c) obj).onPlayerError(new C1290k(2, new C1279a0("Player release timed out."), 1003));
    }
}
