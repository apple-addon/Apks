package p929w9;

import android.content.Context;
import com.apple.android.music.library3.C12957W;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import p292Nj.C4111l;
import p306Oc.C4446c;
import p766mb.C20602b;
import p871s9.InterfaceC23132c;

/* JADX INFO: renamed from: w9.a2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C24477a2 {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int f83089b = 0;

    /* JADX INFO: renamed from: a */
    public final C24445Q f83090a;

    public C24477a2(C24445Q c24445q) {
        this.f83090a = c24445q;
    }

    /* JADX INFO: renamed from: a */
    public static Object m30648a(AbstractC18775c abstractC18775c) {
        boolean zMo27164g;
        C4111l c4111l = new C4111l(1, C12957W.m16698c(abstractC18775c));
        c4111l.m6245s();
        if (((C20602b) C4446c.m6770h().m26781f()).mo27163e((Context) C4446c.m6770h().m26776a().f2300a)) {
            InterfaceC23132c mediaApiSharedPreferences$SV_MediaApi_release = MediaApiRepositoryHolder.INSTANCE.getMediaApiSharedPreferences$SV_MediaApi_release();
            zMo27164g = mediaApiSharedPreferences$SV_MediaApi_release != null ? mediaApiSharedPreferences$SV_MediaApi_release.mo27147a() : false;
        } else {
            zMo27164g = ((C20602b) C4446c.m6770h().m26781f()).mo27164g((Context) C4446c.m6770h().m26776a().f2300a);
        }
        c4111l.mo6228d(C24470Y1.f83052a, Boolean.valueOf(zMo27164g));
        Object objM6244r = c4111l.m6244r();
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        return objM6244r;
    }
}
