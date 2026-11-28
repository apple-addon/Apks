package p712ja;

import ai.C8541r;
import android.content.Context;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.download.EnumC12368g;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p263Ma.C3677b;
import p296O2.AbstractC4310e;
import p296O2.C4313h;
import p658gc.C18715d;
import p766mb.C20602b;
import p766mb.InterfaceC20601a;

/* JADX INFO: renamed from: ja.J */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C19383J {

    /* JADX INFO: renamed from: a */
    public static final C19383J f62054a = new C19383J();

    /* JADX INFO: renamed from: b */
    public static final AbstractC4310e.a<String> f62055b = C4313h.m6545d("key_download_location");

    /* JADX INFO: renamed from: c */
    public static final String f62056c;

    /* JADX INFO: renamed from: d */
    public static final AbstractC4310e.a<Boolean> f62057d;

    /* JADX INFO: renamed from: e */
    public static final AbstractC4310e.a<Boolean> f62058e;

    /* JADX INFO: renamed from: f */
    public static final AbstractC4310e.a<Boolean> f62059f;

    /* JADX INFO: renamed from: g */
    public static final AbstractC4310e.a<Boolean> f62060g;

    /* JADX INFO: renamed from: h */
    public static final AbstractC4310e.a<Boolean> f62061h;

    /* JADX INFO: renamed from: i */
    public static final AbstractC4310e.a<Boolean> f62062i;

    /* JADX INFO: renamed from: j */
    public static final AbstractC4310e.a<Boolean> f62063j;

    /* JADX INFO: renamed from: k */
    public static final AbstractC4310e.a<String> f62064k;

    /* JADX INFO: renamed from: l */
    public static final String f62065l;

    /* JADX INFO: renamed from: m */
    public static final AbstractC4310e.a<String> f62066m;

    /* JADX INFO: renamed from: n */
    public static final AbstractC4310e.a<Long> f62067n;

    static {
        String string = C3677b.b.DOWNLOAD_LOCATION_INTERNAL_STORAGE.toString();
        C19981l.m26524f(string, "toString(...)");
        f62056c = string;
        f62057d = C4313h.m6542a("key_download_on_cellular");
        f62058e = C4313h.m6542a("key_downloaded_asset_metadata_migration_completed");
        f62059f = C4313h.m6542a("key_downloaded_asset_metadata_migration_needed");
        f62060g = C4313h.m6542a("key_extra_logs_downloads");
        f62061h = C4313h.m6542a("key_is_downloader_paused");
        f62062i = C4313h.m6542a("key_isdownloads_migrated");
        f62063j = C4313h.m6542a("key_should_restart_download_service");
        C4313h.m6542a("is_downloaded_section_disabled_after_downloads");
        f62064k = C4313h.m6545d("media_storage_location");
        f62065l = "APPSPACE";
        f62066m = C4313h.m6545d("media_sdcard_absolute_path");
        f62067n = C4313h.m6544c("key_sdcard_lastmodifiedtime");
    }

    /* JADX INFO: renamed from: a */
    public static final String m25686a() {
        f62054a.getClass();
        return (String) m25691g().m25679d(f62055b, f62056c);
    }

    /* JADX INFO: renamed from: c */
    public static final EnumC12368g m25687c() {
        f62054a.getClass();
        try {
            return EnumC12368g.valueOf((String) m25690f().m25679d(f62064k, f62065l));
        } catch (IllegalArgumentException unused) {
            return EnumC12368g.APPSPACE;
        }
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m25688d() {
        C18715d c18715dM24829d = C18715d.m24829d();
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        Context contextM15193a = AppleMusicApplication.C10541a.m15193a();
        c18715dM24829d.getClass();
        if (!((C20602b) InterfaceC20601a.m27159f()).mo27161b(contextM15193a)) {
            return false;
        }
        f62054a.getClass();
        return ((Boolean) m25691g().m25679d(f62057d, Boolean.TRUE)).booleanValue();
    }

    /* JADX INFO: renamed from: e */
    public static final String m25689e() {
        f62054a.getClass();
        CharSequence charSequence = (CharSequence) m25690f().m25679d(f62066m, "");
        if (charSequence.length() == 0) {
            charSequence = null;
        }
        return (String) charSequence;
    }

    /* JADX INFO: renamed from: f */
    public static C19374E0 m25690f() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        return (C19374E0) AppleMusicApplication.C10541a.m15195c().f38486l.getValue();
    }

    /* JADX INFO: renamed from: g */
    public static C19374E0 m25691g() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        return AppleMusicApplication.C10541a.m15195c().m15187e();
    }

    /* JADX INFO: renamed from: h */
    public static final boolean m25692h() {
        f62054a.getClass();
        return ((Boolean) m25691g().m25679d(f62062i, Boolean.FALSE)).booleanValue();
    }

    /* JADX INFO: renamed from: i */
    public static Object m25693i(String str, AbstractC18775c abstractC18775c) {
        Object objM25682g = m25691g().m25682g(f62055b, str, abstractC18775c);
        return objM25682g == EnumC18475a.COROUTINE_SUSPENDED ? objM25682g : Unit.f64582a;
    }

    /* JADX INFO: renamed from: j */
    public static Object m25694j(EnumC12368g enumC12368g, AbstractC18775c abstractC18775c) {
        if (enumC12368g == null) {
            return Unit.f64582a;
        }
        Object objM25682g = m25690f().m25682g(f62064k, enumC12368g.name(), abstractC18775c);
        return objM25682g == EnumC18475a.COROUTINE_SUSPENDED ? objM25682g : Unit.f64582a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public final Enum m25695b(AbstractC18775c abstractC18775c) {
        C19371D c19371d;
        if (abstractC18775c instanceof C19371D) {
            c19371d = (C19371D) abstractC18775c;
            int i10 = c19371d.f61984d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c19371d.f61984d = i10 - Integer.MIN_VALUE;
            } else {
                c19371d = new C19371D(this, abstractC18775c);
            }
        } else {
            c19371d = new C19371D(this, abstractC18775c);
        }
        Object objM25680e = c19371d.f61982b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c19371d.f61984d;
        if (i11 == 0) {
            C8541r.m11034b(objM25680e);
            C19374E0 c19374e0M25690f = m25690f();
            c19371d.f61981a = this;
            c19371d.f61984d = 1;
            objM25680e = c19374e0M25690f.m25680e(f62064k, f62065l, c19371d);
            if (objM25680e == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = c19371d.f61981a;
            C8541r.m11034b(objM25680e);
        }
        String str = (String) objM25680e;
        this.getClass();
        try {
            return EnumC12368g.valueOf(str);
        } catch (IllegalArgumentException unused) {
            return EnumC12368g.APPSPACE;
        }
    }
}
