package com.apple.android.medialibrary.operations.work;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import androidx.work.AbstractC9554c;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.SVMediaError;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import java.util.Objects;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p006A6.C0076b;
import p083Dh.InterfaceC0873e;
import p094E6.C1002a;
import p1000zh.AbstractC25927m;
import p105Eh.EnumC1101b;
import p118F9.C1357c;
import p126Fh.C1434a;
import p136G6.C1569h;
import p136G6.C1570i;
import p136G6.C1571j;
import p167Hh.C1976i;
import p177I6.AbstractC2287V;
import p177I6.C2311x;
import p270Mh.C3750d;
import p270Mh.C3752f;
import p270Mh.C3753g;
import p270Mh.C3761o;
import p311Oh.C4507d;
import p311Oh.C4518o;
import p475Wh.C7482a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m26487d2 = {"Lcom/apple/android/medialibrary/operations/work/RefreshMetadataWorker;", "Landroidx/work/Worker;", "LDh/e;", "Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "workerParameters", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "medialibrary_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class RefreshMetadataWorker extends Worker implements InterfaceC0873e<MediaLibrary.MediaLibraryState> {

    /* JADX INFO: renamed from: a */
    public C1976i f38393a;

    /* JADX INFO: renamed from: b */
    public final CountDownLatch f38394b;

    /* JADX INFO: renamed from: c */
    public boolean f38395c;

    /* JADX INFO: renamed from: com.apple.android.medialibrary.operations.work.RefreshMetadataWorker$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10504a<T> implements InterfaceC0873e {
        public C10504a() {
        }

        @Override // p083Dh.InterfaceC0873e
        public final void accept(Object obj) {
            SVMediaError mediaError = (SVMediaError) obj;
            C19981l.m26525g(mediaError, "mediaError");
            Objects.toString(mediaError.code());
            mediaError.toString();
            boolean z10 = mediaError.code() == SVMediaError.EnumC10513a.NoError;
            RefreshMetadataWorker refreshMetadataWorker = RefreshMetadataWorker.this;
            refreshMetadataWorker.f38395c = z10;
            refreshMetadataWorker.f38394b.countDown();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.medialibrary.operations.work.RefreshMetadataWorker$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10505b<T> implements InterfaceC0873e {
        public C10505b() {
        }

        @Override // p083Dh.InterfaceC0873e
        public final void accept(Object obj) {
            Throwable e10 = (Throwable) obj;
            C19981l.m26525g(e10, "e");
            e10.getLocalizedMessage();
            RefreshMetadataWorker.this.f38394b.countDown();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RefreshMetadataWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        C19981l.m26525g(context, "context");
        C19981l.m26525g(workerParameters, "workerParameters");
        this.f38394b = new CountDownLatch(1);
    }

    @Override // p083Dh.InterfaceC0873e
    public final void accept(MediaLibrary.MediaLibraryState mediaLibraryState) {
        MediaLibrary.MediaLibraryState state = mediaLibraryState;
        C19981l.m26525g(state, "state");
        state.name();
        if (state == MediaLibrary.MediaLibraryState.INITIALIZED) {
            m15145h();
            C1976i c1976i = this.f38393a;
            if (c1976i != null) {
                EnumC1101b.m1809a(c1976i);
                return;
            }
            return;
        }
        if (state == MediaLibrary.MediaLibraryState.ERROR) {
            C1976i c1976i2 = this.f38393a;
            if (c1976i2 != null) {
                EnumC1101b.m1809a(c1976i2);
            }
            this.f38394b.countDown();
        }
    }

    @Override // androidx.work.Worker
    @SuppressLint({"ApplySharedPref"})
    public final AbstractC9554c.a doWork() throws InterruptedException {
        int i10 = m15144g().getInt("lastExecutedForRevision", 0);
        int i11 = m15144g().getInt("inProgressRevision", 0);
        if (i11 == 2) {
            Exception exc = new Exception(C1357c.m2282a(i11, "RefreshMetadataWorker last execution did not finish "));
            exc.toString();
            if (FirebaseCrashlytics.getInstance() != null) {
                FirebaseCrashlytics.getInstance().recordException(exc);
            }
        }
        if (i10 == 2 || i11 == 2) {
            return new AbstractC9554c.a.c();
        }
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        MediaLibrary.MediaLibraryState mediaLibraryState = mediaLibraryM15114d0 != null ? ((C10503a) mediaLibraryM15114d0).f38372h : null;
        Objects.toString(mediaLibraryState);
        if (mediaLibraryState == MediaLibrary.MediaLibraryState.ERROR || mediaLibraryM15114d0 == null || mediaLibraryState == null) {
            return new AbstractC9554c.a.b();
        }
        if (mediaLibraryState == MediaLibrary.MediaLibraryState.INITIALIZED) {
            m15145h();
        } else {
            this.f38393a = ((C10503a) mediaLibraryM15114d0).f38380p.m32280l(C7482a.f25399c).m32279j(this, C1434a.f4452e);
        }
        this.f38394b.await();
        m15144g().edit().remove("inProgressRevision").commit();
        if (!this.f38395c) {
            return new AbstractC9554c.a.b();
        }
        m15144g().edit().putInt("lastExecutedForRevision", 2).commit();
        return new AbstractC9554c.a.c();
    }

    /* JADX INFO: renamed from: g */
    public final SharedPreferences m15144g() {
        Context applicationContext = getApplicationContext();
        C19981l.m26524f(applicationContext, "getApplicationContext(...)");
        SharedPreferences sharedPreferences = applicationContext.getSharedPreferences("refresh_metadata_prefs", 0);
        C19981l.m26524f(sharedPreferences, "getSharedPreferences(...)");
        return sharedPreferences;
    }

    /* JADX INFO: renamed from: h */
    public final void m15145h() {
        AbstractC25927m abstractC25927mM32286e;
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        if (mediaLibraryM15114d0 == null) {
            this.f38394b.countDown();
            return;
        }
        m15144g().edit().putInt("inProgressRevision", 2).commit();
        C10503a c10503a = (C10503a) mediaLibraryM15114d0;
        if (c10503a.isReady()) {
            SVMediaLibrary.SVMediaLibraryPtr sVMediaLibraryPtr = c10503a.f38371g;
            C2311x c2311x = new C2311x(((AtomicInteger) c10503a.f38369e.f3199a).getAndIncrement(), "x", c10503a);
            c2311x.f7441f = sVMediaLibraryPtr;
            ExecutorService executorService = AbstractC2287V.f7345e;
            C4518o c4518o = C7482a.f25397a;
            C3761o c3761oM32296l = c2311x.m32296l(new C4507d(executorService));
            C1002a c1002a = c10503a.f38368d;
            abstractC25927mM32286e = new C3753g(new C3750d(new C3752f(c3761oM32296l, new C1570i(c2311x, c1002a)), new C1569h(c2311x, c1002a)), new C1571j(c2311x, c1002a));
        } else {
            abstractC25927mM32286e = AbstractC25927m.m32286e(new C0076b("Unable to Lookup and Refresh Catalog Items in Library because the library is not Ready and Writable yet." + c10503a.f38372h));
        }
        abstractC25927mM32286e.m32294i(C7482a.f25399c).m32295j(new C10504a(), new C10505b());
    }
}
