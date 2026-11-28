package p455w9;

import Nj.C1709l;
import android.content.Context;
import com.apple.android.music.library3.W;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import p129fi.a;
import p150gi.c;
import p262mb.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f81250b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Q f81251a;

    public a2(Q q2) {
        this.f81251a = q2;
    }

    public static Object a(c cVar) {
        boolean zG;
        C1709l c1709l = new C1709l(1, W.c(cVar));
        c1709l.s();
        if (((b) Oc.c.h().f()).e((Context) Oc.c.h().a().f2301a)) {
            p380s9.c mediaApiSharedPreferences$SV_MediaApi_release = MediaApiRepositoryHolder.INSTANCE.getMediaApiSharedPreferences$SV_MediaApi_release();
            zG = mediaApiSharedPreferences$SV_MediaApi_release != null ? mediaApiSharedPreferences$SV_MediaApi_release.a() : false;
        } else {
            zG = ((b) Oc.c.h().f()).g((Context) Oc.c.h().a().f2301a);
        }
        c1709l.d(Y1.f81213a, Boolean.valueOf(zG));
        Object objR = c1709l.r();
        a aVar = a.COROUTINE_SUSPENDED;
        return objR;
    }
}
