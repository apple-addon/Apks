package p177I6;

import android.app.ActivityManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import androidx.work.impl.utils.C9564h;
import bi.C10083v;
import com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent;
import com.apple.android.medialibrary.javanative.medialibrary.callbacks.InitializeLibraryErrorCallback;
import com.apple.android.medialibrary.javanative.medialibrary.callbacks.UpdateLibraryOperationCallback;
import com.apple.android.medialibrary.javanative.medialibrary.callbacks.UpdateProgressEventCallback;
import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVInitialLibraryRevisionStepsStatusNative;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.operations.work.DeorphaningWorker;
import com.apple.android.medialibrary.operations.work.RefreshMetadataWorker;
import com.apple.android.medialibrary.operations.work.UpdateSubscriptionPlaylistsWorker;
import com.apple.android.medialibrary.results.C10521h;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.download.C12349b;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import java.io.File;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.C19981l;
import p006A6.C0075a;
import p006A6.C0076b;
import p017Ah.InterfaceC0136b;
import p1000zh.InterfaceC25929o;
import p136G6.EnumC1567f;
import p136G6.InterfaceC1568g;
import p138G8.C1599t;
import p157H6.C1901b;
import p239L6.SharedPreferencesOnSharedPreferenceChangeListenerC3477a;
import p258M5.C3614B;
import p258M5.C3626e;
import p258M5.C3642u;
import p258M5.EnumC3630i;
import p258M5.EnumC3631j;
import p258M5.EnumC3640s;
import p279N5.C3870Z;
import p342Q6.C4739a;
import p342Q6.C4741c;
import p494Xh.C7847c;
import p766mb.C20602b;
import p766mb.InterfaceC20601a;
import p893u6.C23422a;

/* JADX INFO: renamed from: I6.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2308u extends AbstractC2287V<SVMediaError> {

    /* JADX INFO: renamed from: f */
    public final Context f7421f;

    /* JADX INFO: renamed from: g */
    public SVMediaLibrary.SVMediaLibraryPtr f7422g;

    /* JADX INFO: renamed from: h */
    public final C12349b f7423h;

    /* JADX INFO: renamed from: i */
    public final boolean f7424i;

    /* JADX INFO: renamed from: j */
    public UpdateLibraryEvent f7425j;

    /* JADX INFO: renamed from: k */
    public final C7847c f7426k;

    /* JADX INFO: renamed from: l */
    public final C7847c f7427l;

    /* JADX INFO: renamed from: m */
    public final C10503a.b f7428m;

    /* JADX INFO: renamed from: n */
    public UpdateLibraryOperationCallback f7429n;

    /* JADX INFO: renamed from: o */
    public UpdateProgressEventCallback f7430o;

    /* JADX INFO: renamed from: p */
    public InitializeLibraryErrorCallback f7431p;

    /* JADX INFO: renamed from: q */
    public final boolean f7432q;

    /* JADX INFO: renamed from: r */
    public final C10503a f7433r;

    public C2308u(Context context, C12349b c12349b, boolean z10, C7847c c7847c, C7847c c7847c2, C10503a.b bVar, C10503a c10503a, int i10, C10503a c10503a2, boolean z11) {
        super(i10, "u", c10503a);
        this.f7421f = context;
        this.f7423h = c12349b;
        this.f7424i = z10;
        this.f7426k = c7847c;
        this.f7427l = c7847c2;
        this.f7428m = bVar;
        this.f7432q = z11;
        this.f7433r = c10503a2;
    }

    @Override // p177I6.AbstractC2287V
    /* JADX INFO: renamed from: t */
    public final boolean mo3636t() {
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:75:0x01b8  */
    @Override // p177I6.AbstractC2287V
    /* JADX INFO: renamed from: u */
    public final void mo3634u(InterfaceC25929o<? super SVMediaError> interfaceC25929o) {
        boolean z10;
        long j10;
        InterfaceC1568g interfaceC1568g = this.f7346c;
        MediaLibrary.MediaLibraryState mediaLibraryStateState = interfaceC1568g.state();
        if (mediaLibraryStateState != MediaLibrary.MediaLibraryState.IDLE && !interfaceC1568g.mo2670E()) {
            Objects.toString(mediaLibraryStateState);
            InterfaceC0136b interfaceC0136b = this.f7347d;
            if (interfaceC0136b == null || interfaceC0136b.mo318e()) {
                return;
            }
            interfaceC25929o.onError(new C0076b("ERROR Not Ready to Initialize because it is in state: " + mediaLibraryStateState));
            return;
        }
        if (mediaLibraryStateState == MediaLibrary.MediaLibraryState.ERROR) {
            C10521h c10521h = new C10521h(C10521h.a.NoReason);
            C10503a.b bVar = this.f7428m;
            synchronized (bVar) {
                bVar.f38392a.f38386v = c10521h;
            }
            bVar.m15142a(null);
        }
        m3642w(MediaLibrary.MediaLibraryState.VALIDATING);
        C10503a c10503a = this.f7433r;
        Context context = c10503a.f38367c;
        try {
            Context applicationContext = context.getApplicationContext();
            C23422a c23422a = new C23422a(applicationContext, "MediaLibrary.sqlitedb", null, 1);
            c23422a.f78226a = applicationContext;
            try {
                try {
                    File file = new File(applicationContext.getFilesDir(), "MediaLibraryCore");
                    if (!file.exists() || file.listFiles() == null || file.listFiles().length <= 0) {
                        c23422a.m29717a();
                    }
                } catch (Exception e10) {
                    e10.toString();
                }
                c23422a.close();
                if (c10503a.f38364D != null) {
                    C12349b c12349b = c10503a.f38379o;
                    File fileM16291d = c12349b != null ? c12349b.m16291d() : null;
                    c10503a.f38371g = SVMediaLibrary.SVMediaLibraryNative.createLibrary(C4739a.m7028a(context), c10503a.f38365a, fileM16291d != null ? fileM16291d.getAbsolutePath() : "", c10503a.f38378n, c10503a.f38370f, c10503a.f38364D, c10503a.f38387w, c10503a.f38388x, c10503a.f38389y, c10503a.f38390z, c10503a.f38361A, c10503a.f38362B);
                } else {
                    c10503a.f38371g = SVMediaLibrary.SVMediaLibraryNative.createLibrary(C4739a.m7028a(context), c10503a.f38365a, c10503a.f38370f, c10503a.f38387w, c10503a.f38388x, c10503a.f38389y, c10503a.f38390z, c10503a.f38361A, c10503a.f38362B);
                }
                Objects.toString(c10503a.f38371g);
                z10 = c10503a.f38371g != null;
            } catch (Throwable th2) {
                try {
                    c23422a.close();
                    throw th2;
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                    throw th2;
                }
            }
        } catch (Exception e11) {
            e11.getMessage();
        }
        this.f7422g = c10503a.f38371g;
        if (!z10) {
            m3641v(new UpdateLibraryEvent(51, new SVMediaError(SVMediaError.EnumC10513a.InvalidResources), new C10521h(C10521h.a.ResourcesFailed)));
            InterfaceC0136b interfaceC0136b2 = this.f7347d;
            if (interfaceC0136b2 == null || interfaceC0136b2.mo318e()) {
                return;
            }
            interfaceC25929o.onError(new C0076b("ERROR Library resources - Validation Error: " + mediaLibraryStateState));
            return;
        }
        Context context2 = this.f7421f;
        C4741c.a.m7030a(context2);
        boolean z11 = this.f7424i;
        if (z11) {
            C3870Z c3870zM5949f = C3870Z.m5949f(context2);
            C19981l.m26524f(c3870zM5949f, "getInstance(...)");
            c3870zM5949f.m5951c("DeorphaningWorker");
        }
        EnumC3640s enumC3640s = EnumC3640s.NOT_REQUIRED;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        EnumC3640s networkType = EnumC3640s.UNMETERED;
        C19981l.m26525g(networkType, "networkType");
        C3626e c3626e = new C3626e(new C9564h(null), networkType, true, true, false, false, -1L, -1L, C10083v.m14433R0(linkedHashSet));
        TimeUnit timeUnit = TimeUnit.DAYS;
        C3614B.a aVar = new C3614B.a(DeorphaningWorker.class, 1L, timeUnit);
        aVar.f12396b.f22461j = c3626e;
        aVar.f12397c.add("DeorphaningWorker");
        C3614B c3614bM5630a = aVar.m5630a();
        C3870Z c3870zM5949f2 = C3870Z.m5949f(context2);
        C19981l.m26524f(c3870zM5949f2, "getInstance(...)");
        c3870zM5949f2.m5952d("DeorphaningWorker", EnumC3630i.KEEP, c3614bM5630a);
        if (z11) {
            SharedPreferences sharedPreferences = context2.getSharedPreferences("refresh_metadata_prefs", 0);
            C19981l.m26524f(sharedPreferences, "getSharedPreferences(...)");
            if (sharedPreferences.getInt("lastExecutedForRevision", 0) != 2) {
                j10 = 1;
                C3626e c3626e2 = new C3626e(new C9564h(null), networkType, true, true, false, false, -1L, -1L, C10083v.m14433R0(new LinkedHashSet()));
                C3642u.a aVar2 = new C3642u.a(RefreshMetadataWorker.class);
                aVar2.f12396b.f22461j = c3626e2;
                aVar2.f12397c.add("RefreshMetadataWorker");
                C3642u c3642uM5630a = aVar2.m5630a();
                C3870Z c3870zM5949f3 = C3870Z.m5949f(context2);
                C19981l.m26524f(c3870zM5949f3, "getInstance(...)");
                c3870zM5949f3.m5628a("RefreshMetadataWorker", EnumC3631j.REPLACE, c3642uM5630a);
            } else {
                j10 = 1;
            }
        } else {
            j10 = 1;
        }
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        C9564h c9564h = new C9564h(null);
        C3614B.a aVar3 = new C3614B.a(UpdateSubscriptionPlaylistsWorker.class, j10, timeUnit);
        aVar3.f12396b.f22461j = new C3626e(c9564h, networkType, false, true, false, false, -1L, -1L, C10083v.m14433R0(linkedHashSet2));
        aVar3.f12397c.add("UpdateSubsPlaylistsWrk");
        C3614B c3614bM5630a2 = aVar3.m5630a();
        C3870Z c3870zM5949f4 = C3870Z.m5949f(context2);
        C19981l.m26524f(c3870zM5949f4, "getInstance(...)");
        c3870zM5949f4.m5952d("UpdateSubsPlaylistsWrk", EnumC3630i.REPLACE, c3614bM5630a2);
        UpdateLibraryOperationCallback updateLibraryOperationCallback = new UpdateLibraryOperationCallback(new C1901b(this, 1, interfaceC25929o));
        this.f7429n = updateLibraryOperationCallback;
        updateLibraryOperationCallback.setInitialLibraryRevisionStepsStatus(new C1599t(this, 3));
        this.f7430o = new UpdateProgressEventCallback(new C2307t(this, 0));
        this.f7431p = new InitializeLibraryErrorCallback();
        try {
            C12349b c12349b2 = this.f7423h;
            File fileM16291d2 = c12349b2 != null ? c12349b2.m16291d() : null;
            if (fileM16291d2 != null) {
                fileM16291d2.getAbsolutePath();
            }
            SVInitialLibraryRevisionStepsStatusNative sVInitialLibraryRevisionStepsStatusNative = new SVInitialLibraryRevisionStepsStatusNative(SharedPreferencesOnSharedPreferenceChangeListenerC3477a.m5401d(context2).m5402a());
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
            ActivityManager.getMyMemoryState(runningAppProcessInfo);
            int i10 = runningAppProcessInfo.importance;
            if (new SVMediaError(this.f7422g.get().initialize("", this.f7429n, this.f7430o, this.f7431p, sVInitialLibraryRevisionStepsStatusNative, this.f7432q, !(i10 == 100 || i10 == 200) && (Build.VERSION.SDK_INT >= 35))).code() == SVMediaError.EnumC10513a.NoError) {
                EnumC1567f.INSTANCE.m2668a(context2);
            }
            if (z11) {
                m3641v(this.f7425j);
                if (!this.f7347d.mo318e()) {
                    interfaceC25929o.onSuccess(this.f7425j.f38355b);
                }
            }
            this.f7429n.deallocate();
            this.f7430o.deallocate();
        } catch (Exception e12) {
            String str = "ERROR Initializing library " + e12.getMessage();
            if (str == null || FirebaseCrashlytics.getInstance() == null) {
                return;
            }
            FirebaseCrashlytics.getInstance().log(str);
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0079  */
    /* JADX INFO: renamed from: v */
    public final void m3641v(UpdateLibraryEvent updateLibraryEvent) {
        MediaLibrary.MediaLibraryState mediaLibraryState;
        boolean z10;
        if (updateLibraryEvent == null) {
            return;
        }
        int i10 = updateLibraryEvent.f38354a;
        Objects.toString(updateLibraryEvent.f38355b.code());
        if (i10 == 51) {
            C0075a c0075a = new C0075a("LIBRARY_VALIDATION_ERROR failedReason: " + updateLibraryEvent.f38356c);
            c0075a.toString();
            if (FirebaseCrashlytics.getInstance() != null) {
                FirebaseCrashlytics.getInstance().recordException(c0075a);
            }
            m3642w(MediaLibrary.MediaLibraryState.ERROR);
            C10503a.b bVar = this.f7428m;
            C10521h c10521h = updateLibraryEvent.f38356c;
            synchronized (bVar) {
                bVar.f38392a.f38386v = c10521h;
            }
            this.f7428m.m15142a(updateLibraryEvent.f38355b);
            Objects.toString(updateLibraryEvent.f38356c.f38417a);
        } else if (i10 == 50) {
            int iLibraryRevisionNumber = this.f7422g.get().libraryRevisionNumber();
            if (iLibraryRevisionNumber < 0) {
                if (((C20602b) InterfaceC20601a.m27159f()).mo27164g(this.f7421f)) {
                    z10 = false;
                } else {
                    z10 = true;
                }
            } else {
                z10 = false;
            }
            if (iLibraryRevisionNumber > 0 || z10) {
                m3642w(MediaLibrary.MediaLibraryState.INITIALIZED);
            } else {
                SVMediaError sVMediaError = updateLibraryEvent.f38355b;
                C10521h c10521h2 = updateLibraryEvent.f38356c;
                this.f7428m.m15142a(sVMediaError);
                C10503a.b bVar2 = this.f7428m;
                synchronized (bVar2) {
                    bVar2.f38392a.f38386v = c10521h2;
                }
                Objects.toString(sVMediaError.code());
                Objects.toString(c10521h2.f38417a);
                C0075a c0075a2 = new C0075a("LIBRARY_UPDATE_ERROR errorCode: " + sVMediaError.code() + " reason: " + c10521h2.f38417a);
                c0075a2.toString();
                if (FirebaseCrashlytics.getInstance() != null) {
                    FirebaseCrashlytics.getInstance().recordException(c0075a2);
                }
                m3642w(MediaLibrary.MediaLibraryState.ERROR);
            }
        } else if (i10 == 30 || i10 == 31) {
            C10503a.b bVar3 = this.f7428m;
            synchronized (bVar3) {
                mediaLibraryState = bVar3.f38392a.f38372h;
            }
            if (mediaLibraryState == MediaLibrary.MediaLibraryState.INITIAL_IMPORT_IN_PROGRESS && i10 == 31) {
                updateLibraryEvent = new UpdateLibraryEvent(30);
            }
            this.f7422g.get().libraryRevisionNumber();
            m3642w(MediaLibrary.MediaLibraryState.INITIALIZED);
            C4741c.a.m7030a(this.f7421f);
        }
        m3643x(updateLibraryEvent);
    }

    /* JADX INFO: renamed from: w */
    public final void m3642w(MediaLibrary.MediaLibraryState mediaLibraryState) {
        mediaLibraryState.name();
        this.f7428m.m15143b(mediaLibraryState);
        this.f7426k.mo1744c(mediaLibraryState);
    }

    /* JADX INFO: renamed from: x */
    public final void m3643x(UpdateLibraryEvent updateLibraryEvent) {
        C7847c c7847c = this.f7427l;
        c7847c.mo1744c(updateLibraryEvent);
        if (updateLibraryEvent.m15051a() && updateLibraryEvent.f38354a == 50) {
            c7847c.mo1744c(new UpdateLibraryEvent(0));
        }
    }
}
