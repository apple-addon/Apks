package I6;

import M5.C1645e;
import M5.EnumC1649i;
import N5.Z;
import android.app.ActivityManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent;
import com.apple.android.medialibrary.javanative.medialibrary.callbacks.InitializeLibraryErrorCallback;
import com.apple.android.medialibrary.javanative.medialibrary.callbacks.UpdateLibraryOperationCallback;
import com.apple.android.medialibrary.javanative.medialibrary.callbacks.UpdateProgressEventCallback;
import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVInitialLibraryRevisionStepsStatusNative;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.operations.work.DeorphaningWorker;
import com.apple.android.medialibrary.operations.work.RefreshMetadataWorker;
import com.apple.android.medialibrary.operations.work.UpdateSubscriptionPlaylistsWorker;
import com.apple.android.medialibrary.results.SVMediaError;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import java.io.File;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: I6.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1324u extends V<SVMediaError> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Context f7345f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public SVMediaLibrary.SVMediaLibraryPtr f7346g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final com.apple.android.music.download.b f7347h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f7348i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public UpdateLibraryEvent f7349j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Xh.c f7350k;
    public final Xh.c l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final com.apple.android.medialibrary.library.a.b f7351m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public UpdateLibraryOperationCallback f7352n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public UpdateProgressEventCallback f7353o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public InitializeLibraryErrorCallback f7354p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final boolean f7355q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final com.apple.android.medialibrary.library.a f7356r;

    public C1324u(Context context, com.apple.android.music.download.b bVar, boolean z10, Xh.c cVar, Xh.c cVar2, com.apple.android.medialibrary.library.a.b bVar2, com.apple.android.medialibrary.library.a aVar, int i10, com.apple.android.medialibrary.library.a aVar2, boolean z11) {
        super(i10, "u", aVar);
        this.f7345f = context;
        this.f7347h = bVar;
        this.f7348i = z10;
        this.f7350k = cVar;
        this.l = cVar2;
        this.f7351m = bVar2;
        this.f7355q = z11;
        this.f7356r = aVar2;
    }

    @Override // I6.V
    public final boolean t() {
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:75:0x01b8  */
    @Override // I6.V
    public final void u(p522zh.o<? super SVMediaError> oVar) {
        boolean z10;
        long j10;
        G6.g gVar = this.f7271c;
        MediaLibrary.MediaLibraryState mediaLibraryStateState = gVar.state();
        if (mediaLibraryStateState != MediaLibrary.MediaLibraryState.IDLE && !gVar.E()) {
            Objects.toString(mediaLibraryStateState);
            Ah.b bVar = this.f7272d;
            if (bVar == null || bVar.e()) {
                return;
            }
            oVar.onError(new A6.b("ERROR Not Ready to Initialize because it is in state: " + mediaLibraryStateState));
            return;
        }
        if (mediaLibraryStateState == MediaLibrary.MediaLibraryState.ERROR) {
            com.apple.android.medialibrary.results.h hVar = new com.apple.android.medialibrary.results.h(com.apple.android.medialibrary.results.h.a.NoReason);
            com.apple.android.medialibrary.library.a.b bVar2 = this.f7351m;
            synchronized (bVar2) {
                bVar2.f37797a.f37792v = hVar;
            }
            bVar2.a(null);
        }
        w(MediaLibrary.MediaLibraryState.VALIDATING);
        com.apple.android.medialibrary.library.a aVar = this.f7356r;
        Context context = aVar.f37774c;
        try {
            Context applicationContext = context.getApplicationContext();
            p416u6.a aVar2 = new p416u6.a(applicationContext, "MediaLibrary.sqlitedb", null, 1);
            aVar2.f76478a = applicationContext;
            try {
                try {
                    File file = new File(applicationContext.getFilesDir(), "MediaLibraryCore");
                    if (!file.exists() || file.listFiles() == null || file.listFiles().length <= 0) {
                        aVar2.a();
                    }
                } catch (Exception e10) {
                    e10.toString();
                }
                aVar2.close();
                if (aVar.f37771D != null) {
                    com.apple.android.music.download.b bVar3 = aVar.f37785o;
                    File fileD = bVar3 != null ? bVar3.d() : null;
                    aVar.f37778g = SVMediaLibrary.SVMediaLibraryNative.createLibrary(Q6.a.a(context), aVar.f37772a, fileD != null ? fileD.getAbsolutePath() : "", aVar.f37784n, aVar.f37777f, aVar.f37771D, aVar.w, aVar.f37793x, aVar.f37794y, aVar.f37795z, aVar.f37768A, aVar.f37769B);
                } else {
                    aVar.f37778g = SVMediaLibrary.SVMediaLibraryNative.createLibrary(Q6.a.a(context), aVar.f37772a, aVar.f37777f, aVar.w, aVar.f37793x, aVar.f37794y, aVar.f37795z, aVar.f37768A, aVar.f37769B);
                }
                Objects.toString(aVar.f37778g);
                z10 = aVar.f37778g != null;
            } catch (Throwable th2) {
                try {
                    aVar2.close();
                    throw th2;
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                    throw th2;
                }
            }
        } catch (Exception e11) {
            e11.getMessage();
        }
        this.f7346g = aVar.f37778g;
        if (!z10) {
            v(new UpdateLibraryEvent(51, new SVMediaError(SVMediaError.a.InvalidResources), new com.apple.android.medialibrary.results.h(com.apple.android.medialibrary.results.h.a.ResourcesFailed)));
            Ah.b bVar4 = this.f7272d;
            if (bVar4 == null || bVar4.e()) {
                return;
            }
            oVar.onError(new A6.b("ERROR Library resources - Validation Error: " + mediaLibraryStateState));
            return;
        }
        Context context2 = this.f7345f;
        Q6.c.a.a(context2);
        boolean z11 = this.f7348i;
        if (z11) {
            Z zF = Z.f(context2);
            kotlin.jvm.internal.l.f(zF, "getInstance(...)");
            zF.c("DeorphaningWorker");
        }
        M5.s sVar = M5.s.NOT_REQUIRED;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        M5.s networkType = M5.s.UNMETERED;
        kotlin.jvm.internal.l.g(networkType, "networkType");
        C1645e c1645e = new C1645e(new androidx.work.impl.utils.h(null), networkType, true, true, false, false, -1L, -1L, p042bi.v.R0(linkedHashSet));
        TimeUnit timeUnit = TimeUnit.DAYS;
        M5.B.a aVar3 = new M5.B.a(DeorphaningWorker.class, 1L, timeUnit);
        aVar3.f12244b.f22178j = c1645e;
        aVar3.f12245c.add("DeorphaningWorker");
        M5.B bA = aVar3.a();
        Z zF2 = Z.f(context2);
        kotlin.jvm.internal.l.f(zF2, "getInstance(...)");
        zF2.d("DeorphaningWorker", EnumC1649i.KEEP, bA);
        if (z11) {
            SharedPreferences sharedPreferences = context2.getSharedPreferences("refresh_metadata_prefs", 0);
            kotlin.jvm.internal.l.f(sharedPreferences, "getSharedPreferences(...)");
            if (sharedPreferences.getInt("lastExecutedForRevision", 0) != 2) {
                j10 = 1;
                C1645e c1645e2 = new C1645e(new androidx.work.impl.utils.h(null), networkType, true, true, false, false, -1L, -1L, p042bi.v.R0(new LinkedHashSet()));
                M5.u.a aVar4 = new M5.u.a(RefreshMetadataWorker.class);
                aVar4.f12244b.f22178j = c1645e2;
                aVar4.f12245c.add("RefreshMetadataWorker");
                M5.u uVarA = aVar4.a();
                Z zF3 = Z.f(context2);
                kotlin.jvm.internal.l.f(zF3, "getInstance(...)");
                zF3.a("RefreshMetadataWorker", M5.j.REPLACE, uVarA);
            } else {
                j10 = 1;
            }
        } else {
            j10 = 1;
        }
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        androidx.work.impl.utils.h hVar2 = new androidx.work.impl.utils.h(null);
        M5.B.a aVar5 = new M5.B.a(UpdateSubscriptionPlaylistsWorker.class, j10, timeUnit);
        aVar5.f12244b.f22178j = new C1645e(hVar2, networkType, false, true, false, false, -1L, -1L, p042bi.v.R0(linkedHashSet2));
        aVar5.f12245c.add("UpdateSubsPlaylistsWrk");
        M5.B bA2 = aVar5.a();
        Z zF4 = Z.f(context2);
        kotlin.jvm.internal.l.f(zF4, "getInstance(...)");
        zF4.d("UpdateSubsPlaylistsWrk", EnumC1649i.REPLACE, bA2);
        UpdateLibraryOperationCallback updateLibraryOperationCallback = new UpdateLibraryOperationCallback(new H6.b(this, 1, oVar));
        this.f7352n = updateLibraryOperationCallback;
        updateLibraryOperationCallback.setInitialLibraryRevisionStepsStatus(new G8.t(this, 3));
        this.f7353o = new UpdateProgressEventCallback(new C1323t(this, 0));
        this.f7354p = new InitializeLibraryErrorCallback();
        try {
            com.apple.android.music.download.b bVar5 = this.f7347h;
            File fileD2 = bVar5 != null ? bVar5.d() : null;
            if (fileD2 != null) {
                fileD2.getAbsolutePath();
            }
            SVInitialLibraryRevisionStepsStatusNative sVInitialLibraryRevisionStepsStatusNative = new SVInitialLibraryRevisionStepsStatusNative(L6.a.d(context2).a());
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
            ActivityManager.getMyMemoryState(runningAppProcessInfo);
            int i10 = runningAppProcessInfo.importance;
            if (new SVMediaError(this.f7346g.get().initialize("", this.f7352n, this.f7353o, this.f7354p, sVInitialLibraryRevisionStepsStatusNative, this.f7355q, !(i10 == 100 || i10 == 200) && (Build.VERSION.SDK_INT >= 35))).code() == SVMediaError.a.NoError) {
                G6.f.INSTANCE.a(context2);
            }
            if (z11) {
                v(this.f7349j);
                if (!this.f7272d.e()) {
                    oVar.onSuccess(this.f7349j.f37762b);
                }
            }
            this.f7352n.deallocate();
            this.f7353o.deallocate();
        } catch (Exception e12) {
            String str = "ERROR Initializing library " + e12.getMessage();
            if (str == null || FirebaseCrashlytics.getInstance() == null) {
                return;
            }
            FirebaseCrashlytics.getInstance().log(str);
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0079  */
    public final void v(UpdateLibraryEvent updateLibraryEvent) {
        MediaLibrary.MediaLibraryState mediaLibraryState;
        boolean z10;
        if (updateLibraryEvent == null) {
            return;
        }
        int i10 = updateLibraryEvent.f37761a;
        Objects.toString(updateLibraryEvent.f37762b.code());
        if (i10 == 51) {
            A6.a aVar = new A6.a("LIBRARY_VALIDATION_ERROR failedReason: " + updateLibraryEvent.f37763c);
            aVar.toString();
            if (FirebaseCrashlytics.getInstance() != null) {
                FirebaseCrashlytics.getInstance().recordException(aVar);
            }
            w(MediaLibrary.MediaLibraryState.ERROR);
            com.apple.android.medialibrary.library.a.b bVar = this.f7351m;
            com.apple.android.medialibrary.results.h hVar = updateLibraryEvent.f37763c;
            synchronized (bVar) {
                bVar.f37797a.f37792v = hVar;
            }
            this.f7351m.a(updateLibraryEvent.f37762b);
            Objects.toString(updateLibraryEvent.f37763c.f37822a);
        } else if (i10 == 50) {
            int iLibraryRevisionNumber = this.f7346g.get().libraryRevisionNumber();
            if (iLibraryRevisionNumber < 0) {
                if (((p262mb.b) p262mb.a.f()).g(this.f7345f)) {
                    z10 = false;
                } else {
                    z10 = true;
                }
            } else {
                z10 = false;
            }
            if (iLibraryRevisionNumber > 0 || z10) {
                w(MediaLibrary.MediaLibraryState.INITIALIZED);
            } else {
                SVMediaError sVMediaError = updateLibraryEvent.f37762b;
                com.apple.android.medialibrary.results.h hVar2 = updateLibraryEvent.f37763c;
                this.f7351m.a(sVMediaError);
                com.apple.android.medialibrary.library.a.b bVar2 = this.f7351m;
                synchronized (bVar2) {
                    bVar2.f37797a.f37792v = hVar2;
                }
                Objects.toString(sVMediaError.code());
                Objects.toString(hVar2.f37822a);
                A6.a aVar2 = new A6.a("LIBRARY_UPDATE_ERROR errorCode: " + sVMediaError.code() + " reason: " + hVar2.f37822a);
                aVar2.toString();
                if (FirebaseCrashlytics.getInstance() != null) {
                    FirebaseCrashlytics.getInstance().recordException(aVar2);
                }
                w(MediaLibrary.MediaLibraryState.ERROR);
            }
        } else if (i10 == 30 || i10 == 31) {
            com.apple.android.medialibrary.library.a.b bVar3 = this.f7351m;
            synchronized (bVar3) {
                mediaLibraryState = bVar3.f37797a.f37779h;
            }
            if (mediaLibraryState == MediaLibrary.MediaLibraryState.INITIAL_IMPORT_IN_PROGRESS && i10 == 31) {
                updateLibraryEvent = new UpdateLibraryEvent(30);
            }
            this.f7346g.get().libraryRevisionNumber();
            w(MediaLibrary.MediaLibraryState.INITIALIZED);
            Q6.c.a.a(this.f7345f);
        }
        x(updateLibraryEvent);
    }

    public final void w(MediaLibrary.MediaLibraryState mediaLibraryState) {
        mediaLibraryState.name();
        this.f7351m.b(mediaLibraryState);
        this.f7350k.c(mediaLibraryState);
    }

    public final void x(UpdateLibraryEvent updateLibraryEvent) {
        Xh.c cVar = this.l;
        cVar.c(updateLibraryEvent);
        if (updateLibraryEvent.a() && updateLibraryEvent.f37761a == 50) {
            cVar.c(new UpdateLibraryEvent(0));
        }
    }
}
