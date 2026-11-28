package com.apple.android.music.storeapi.api;

import M5.B;
import M5.C1645e;
import M5.EnumC1649i;
import M5.s;
import N5.Z;
import Qd.b;
import android.content.Context;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.c;
import androidx.work.impl.utils.h;
import com.apple.android.music.playback.model.PlaybackSource;
import com.google.android.gms.internal.measurement.C4625j2;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import java.io.File;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.l;
import li.d;
import p042bi.v;
import p203jb.n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class ModelDiscoveryApi {

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/storeapi/api/ModelDiscoveryApi$AMDJob;", "Landroidx/work/Worker;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "workerParams", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class AMDJob extends Worker {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AMDJob(Context context, WorkerParameters workerParams) {
            super(context, workerParams);
            l.g(context, "context");
            l.g(workerParams, "workerParams");
        }

        @Override // androidx.work.Worker
        public final c.a doWork() throws InterruptedException {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            b.g().a();
            countDownLatch.await();
            return new c.a.C0409c();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            ((a) obj).getClass();
            throw null;
        }

        public final int hashCode() {
            throw null;
        }

        public final String toString() {
            throw null;
        }
    }

    public ModelDiscoveryApi() {
        new ArrayList();
        Context context = (Context) Oc.c.h().a().f2301a;
        Z zF = Z.f(context);
        l.f(zF, "getInstance(...)");
        zF.c(AMDJob.class.getSimpleName());
        a();
        s sVar = s.NOT_REQUIRED;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        s networkType = s.UNMETERED;
        l.g(networkType, "networkType");
        C1645e c1645e = new C1645e(new h(null), networkType, true, false, false, false, -1L, -1L, v.R0(linkedHashSet));
        B.a aVar = new B.a(AMDJob.class, 1L, TimeUnit.DAYS);
        aVar.f12244b.f22178j = c1645e;
        aVar.f12245c.add(AMDJob.class.getSimpleName());
        B bA = aVar.a();
        Z zF2 = Z.f(context);
        l.f(zF2, "getInstance(...)");
        zF2.d(AMDJob.class.getSimpleName(), EnumC1649i.KEEP, bA);
    }

    public final void a() {
        if (b() != null) {
            throw null;
        }
        Oc.c.h().a();
        synchronized (G.f62970a.b(p280nb.c.class)) {
            try {
                if (C4625j2.f53786d == null) {
                    C4625j2.f53786d = new p280nb.c();
                }
                Unit unit = Unit.f62964a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (C4625j2.f53786d != null) {
            return;
        }
        l.m("sStoreClientConnectorTempInstance");
        throw null;
    }

    public final a b() {
        Object obj = null;
        if (!new File(((Context) Oc.c.h().a().f2301a).getFilesDir(), "va_model.ptl").exists()) {
            return null;
        }
        File fileI = Oc.c.h().i();
        String strI = G.f62970a.b(a.class).i();
        if (strI == null) {
            strI = PlaybackSource.UNKNOWN;
        }
        File file = new File(fileI, strI.concat(".json"));
        n.f61073a.getClass();
        file.getAbsolutePath();
        synchronized (a.class) {
            if (file.exists()) {
                try {
                    Charset UTF_8 = StandardCharsets.UTF_8;
                    l.f(UTF_8, "UTF_8");
                    String strJ = d.j(file, UTF_8);
                    if (strJ.length() == 0) {
                        file.getAbsolutePath();
                    } else {
                        try {
                            Object objFromJson = n.c().fromJson(strJ, (Class<Object>) a.class);
                            obj = objFromJson != null ? objFromJson : null;
                        } catch (Exception e10) {
                            n.f61073a.getClass();
                            n.d("Failed to parse JSON", e10, file, true, strJ);
                            FirebaseCrashlytics.getInstance().recordException(new RuntimeException("Content: ".concat(strJ), e10));
                            FirebaseCrashlytics.getInstance().sendUnsentReports();
                            E.a.e(file);
                            throw e10;
                        }
                    }
                } catch (Exception e11) {
                    n.e(n.f61073a, "Failed to read preferences file", e11, file, 24);
                    E.a.e(file);
                    throw e11;
                }
            } else {
                file.getAbsolutePath();
            }
        }
        return (a) obj;
    }
}
