package p202ja;

import Ma.b;
import O2.e;
import O2.h;
import android.content.Context;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.download.g;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p020ai.r;
import p144gc.d;
import p150gi.c;
import p262mb.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final J f60481a = new J();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final e.a<String> f60482b = h.d("key_download_location");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f60483c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final e.a<Boolean> f60484d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final e.a<Boolean> f60485e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final e.a<Boolean> f60486f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final e.a<Boolean> f60487g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final e.a<Boolean> f60488h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final e.a<Boolean> f60489i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final e.a<Boolean> f60490j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final e.a<String> f60491k;
    public static final String l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final e.a<String> f60492m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final e.a<Long> f60493n;

    static {
        String string = b.EnumC0117b.DOWNLOAD_LOCATION_INTERNAL_STORAGE.toString();
        l.f(string, "toString(...)");
        f60483c = string;
        f60484d = h.a("key_download_on_cellular");
        f60485e = h.a("key_downloaded_asset_metadata_migration_completed");
        f60486f = h.a("key_downloaded_asset_metadata_migration_needed");
        f60487g = h.a("key_extra_logs_downloads");
        f60488h = h.a("key_is_downloader_paused");
        f60489i = h.a("key_isdownloads_migrated");
        f60490j = h.a("key_should_restart_download_service");
        h.a("is_downloaded_section_disabled_after_downloads");
        f60491k = h.d("media_storage_location");
        l = "APPSPACE";
        f60492m = h.d("media_sdcard_absolute_path");
        f60493n = h.c("key_sdcard_lastmodifiedtime");
    }

    public static final String a() {
        f60481a.getClass();
        return (String) g().d(f60482b, f60483c);
    }

    public static final g c() {
        f60481a.getClass();
        try {
            return g.valueOf((String) f().d(f60491k, l));
        } catch (IllegalArgumentException unused) {
            return g.APPSPACE;
        }
    }

    public static final boolean d() {
        d dVarD = d.d();
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        Context contextA = AppleMusicApplication.a.a();
        dVarD.getClass();
        if (!((p262mb.b) a.f()).b(contextA)) {
            return false;
        }
        f60481a.getClass();
        return ((Boolean) g().d(f60484d, Boolean.TRUE)).booleanValue();
    }

    public static final String e() {
        f60481a.getClass();
        CharSequence charSequence = (CharSequence) f().d(f60492m, "");
        if (charSequence.length() == 0) {
            charSequence = null;
        }
        return (String) charSequence;
    }

    public static E0 f() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        return (E0) AppleMusicApplication.a.c().l.getValue();
    }

    public static E0 g() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        return AppleMusicApplication.a.c().e();
    }

    public static final boolean h() {
        f60481a.getClass();
        return ((Boolean) g().d(f60489i, Boolean.FALSE)).booleanValue();
    }

    public static Object i(String str, c cVar) {
        Object objG = g().g(f60482b, str, cVar);
        return objG == p129fi.a.COROUTINE_SUSPENDED ? objG : Unit.f62964a;
    }

    public static Object j(g gVar, c cVar) {
        if (gVar == null) {
            return Unit.f62964a;
        }
        Object objG = f().g(f60491k, gVar.name(), cVar);
        return objG == p129fi.a.COROUTINE_SUSPENDED ? objG : Unit.f62964a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Enum b(c cVar) {
        D d10;
        if (cVar instanceof D) {
            d10 = (D) cVar;
            int i10 = d10.f60411d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                d10.f60411d = i10 - Integer.MIN_VALUE;
            } else {
                d10 = new D(this, cVar);
            }
        } else {
            d10 = new D(this, cVar);
        }
        Object objE = d10.f60409b;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = d10.f60411d;
        if (i11 == 0) {
            r.b(objE);
            E0 e0F = f();
            d10.f60408a = this;
            d10.f60411d = 1;
            objE = e0F.e(f60491k, l, d10);
            if (objE == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = d10.f60408a;
            r.b(objE);
        }
        String str = (String) objE;
        this.getClass();
        try {
            return g.valueOf(str);
        } catch (IllegalArgumentException unused) {
            return g.APPSPACE;
        }
    }
}
