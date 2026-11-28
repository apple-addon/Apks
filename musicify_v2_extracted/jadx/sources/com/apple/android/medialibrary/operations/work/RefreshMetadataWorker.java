package com.apple.android.medialibrary.operations.work;

import Dh.e;
import G6.h;
import G6.j;
import Hh.i;
import I6.V;
import I6.x;
import Mh.f;
import Mh.g;
import Oh.d;
import Oh.o;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.c;
import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.SVMediaError;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import java.util.Objects;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p522zh.m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/apple/android/medialibrary/operations/work/RefreshMetadataWorker;", "Landroidx/work/Worker;", "LDh/e;", "Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "workerParameters", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "medialibrary_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RefreshMetadataWorker extends Worker implements e<MediaLibrary.MediaLibraryState> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public i f37798a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CountDownLatch f37799b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f37800c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements e {
        public a() {
        }

        @Override // Dh.e
        public final void accept(Object obj) {
            SVMediaError mediaError = (SVMediaError) obj;
            l.g(mediaError, "mediaError");
            Objects.toString(mediaError.code());
            mediaError.toString();
            boolean z10 = mediaError.code() == SVMediaError.a.NoError;
            RefreshMetadataWorker refreshMetadataWorker = RefreshMetadataWorker.this;
            refreshMetadataWorker.f37800c = z10;
            refreshMetadataWorker.f37799b.countDown();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T> implements e {
        public b() {
        }

        @Override // Dh.e
        public final void accept(Object obj) {
            Throwable e10 = (Throwable) obj;
            l.g(e10, "e");
            e10.getLocalizedMessage();
            RefreshMetadataWorker.this.f37799b.countDown();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RefreshMetadataWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        l.g(context, "context");
        l.g(workerParameters, "workerParameters");
        this.f37799b = new CountDownLatch(1);
    }

    @Override // Dh.e
    public final void accept(MediaLibrary.MediaLibraryState mediaLibraryState) {
        MediaLibrary.MediaLibraryState state = mediaLibraryState;
        l.g(state, "state");
        state.name();
        if (state == MediaLibrary.MediaLibraryState.INITIALIZED) {
            h();
            i iVar = this.f37798a;
            if (iVar != null) {
                Eh.b.a(iVar);
                return;
            }
            return;
        }
        if (state == MediaLibrary.MediaLibraryState.ERROR) {
            i iVar2 = this.f37798a;
            if (iVar2 != null) {
                Eh.b.a(iVar2);
            }
            this.f37799b.countDown();
        }
    }

    @Override // androidx.work.Worker
    @SuppressLint({"ApplySharedPref"})
    public final c.a doWork() throws InterruptedException {
        int i10 = g().getInt("lastExecutedForRevision", 0);
        int i11 = g().getInt("inProgressRevision", 0);
        if (i11 == 2) {
            Exception exc = new Exception(F9.c.a(i11, "RefreshMetadataWorker last execution did not finish "));
            exc.toString();
            if (FirebaseCrashlytics.getInstance() != null) {
                FirebaseCrashlytics.getInstance().recordException(exc);
            }
        }
        if (i10 == 2 || i11 == 2) {
            return new c.a.C0409c();
        }
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        MediaLibrary.MediaLibraryState mediaLibraryState = mediaLibraryD0 != null ? ((com.apple.android.medialibrary.library.a) mediaLibraryD0).f37779h : null;
        Objects.toString(mediaLibraryState);
        if (mediaLibraryState == MediaLibrary.MediaLibraryState.ERROR || mediaLibraryD0 == null || mediaLibraryState == null) {
            return new c.a.b();
        }
        if (mediaLibraryState == MediaLibrary.MediaLibraryState.INITIALIZED) {
            h();
        } else {
            this.f37798a = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).f37786p.l(Wh.a.f25062c).j(this, Fh.a.f4432e);
        }
        this.f37799b.await();
        g().edit().remove("inProgressRevision").commit();
        if (!this.f37800c) {
            return new c.a.b();
        }
        g().edit().putInt("lastExecutedForRevision", 2).commit();
        return new c.a.C0409c();
    }

    public final SharedPreferences g() {
        Context applicationContext = getApplicationContext();
        l.f(applicationContext, "getApplicationContext(...)");
        SharedPreferences sharedPreferences = applicationContext.getSharedPreferences("refresh_metadata_prefs", 0);
        l.f(sharedPreferences, "getSharedPreferences(...)");
        return sharedPreferences;
    }

    public final void h() {
        m mVarE;
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        if (mediaLibraryD0 == null) {
            this.f37799b.countDown();
            return;
        }
        g().edit().putInt("inProgressRevision", 2).commit();
        com.apple.android.medialibrary.library.a aVar = (com.apple.android.medialibrary.library.a) mediaLibraryD0;
        if (aVar.isReady()) {
            SVMediaLibrary.SVMediaLibraryPtr sVMediaLibraryPtr = aVar.f37778g;
            x xVar = new x(((AtomicInteger) aVar.f37776e.f3194a).getAndIncrement(), "x", aVar);
            xVar.f7364f = sVMediaLibraryPtr;
            ExecutorService executorService = V.f7270e;
            o oVar = Wh.a.f25060a;
            Mh.o oVarL = xVar.l(new d(executorService));
            E6.a aVar2 = aVar.f37775d;
            mVarE = new g(new Mh.d(new f(oVarL, new G6.i(xVar, aVar2)), new h(xVar, aVar2)), new j(xVar, aVar2));
        } else {
            mVarE = m.e(new A6.b("Unable to Lookup and Refresh Catalog Items in Library because the library is not Ready and Writable yet." + aVar.f37779h));
        }
        mVarE.i(Wh.a.f25062c).j(new a(), new b());
    }
}
