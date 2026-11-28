package com.apple.android.music.storeapi.api;

import android.content.Context;
import androidx.work.AbstractC9554c;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.impl.utils.C9564h;
import bi.C10083v;
import com.apple.android.music.playback.model.PlaybackSource;
import com.google.android.gms.internal.measurement.C17183j2;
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
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import li.C20405d;
import p087E.C0911a;
import p258M5.C3614B;
import p258M5.C3626e;
import p258M5.EnumC3630i;
import p258M5.EnumC3640s;
import p279N5.C3870Z;
import p306Oc.C4446c;
import p349Qd.C4787b;
import p713jb.C19489n;
import p779nb.C20781c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class ModelDiscoveryApi {

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/storeapi/api/ModelDiscoveryApi$AMDJob;", "Landroidx/work/Worker;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "workerParams", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class AMDJob extends Worker {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AMDJob(Context context, WorkerParameters workerParams) {
            super(context, workerParams);
            C19981l.m26525g(context, "context");
            C19981l.m26525g(workerParams, "workerParams");
        }

        @Override // androidx.work.Worker
        public final AbstractC9554c.a doWork() throws InterruptedException {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            C4787b.m7063g().m19184a();
            countDownLatch.await();
            return new AbstractC9554c.a.c();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.storeapi.api.ModelDiscoveryApi$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15324a {
        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C15324a)) {
                return false;
            }
            ((C15324a) obj).getClass();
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
        Context context = (Context) C4446c.m6770h().m26776a().f2300a;
        C3870Z c3870zM5949f = C3870Z.m5949f(context);
        C19981l.m26524f(c3870zM5949f, "getInstance(...)");
        c3870zM5949f.m5951c(AMDJob.class.getSimpleName());
        m19184a();
        EnumC3640s enumC3640s = EnumC3640s.NOT_REQUIRED;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        EnumC3640s networkType = EnumC3640s.UNMETERED;
        C19981l.m26525g(networkType, "networkType");
        C3626e c3626e = new C3626e(new C9564h(null), networkType, true, false, false, false, -1L, -1L, C10083v.m14433R0(linkedHashSet));
        C3614B.a aVar = new C3614B.a(AMDJob.class, 1L, TimeUnit.DAYS);
        aVar.f12396b.f22461j = c3626e;
        aVar.f12397c.add(AMDJob.class.getSimpleName());
        C3614B c3614bM5630a = aVar.m5630a();
        C3870Z c3870zM5949f2 = C3870Z.m5949f(context);
        C19981l.m26524f(c3870zM5949f2, "getInstance(...)");
        c3870zM5949f2.m5952d(AMDJob.class.getSimpleName(), EnumC3630i.KEEP, c3614bM5630a);
    }

    /* JADX INFO: renamed from: a */
    public final void m19184a() {
        if (m19185b() != null) {
            throw null;
        }
        C4446c.m6770h().m26776a();
        synchronized (C19965G.f64588a.mo26494b(C20781c.class)) {
            try {
                if (C17183j2.f55230d == null) {
                    C17183j2.f55230d = new C20781c();
                }
                Unit unit = Unit.f64582a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (C17183j2.f55230d != null) {
            return;
        }
        C19981l.m26531m("sStoreClientConnectorTempInstance");
        throw null;
    }

    /* JADX INFO: renamed from: b */
    public final C15324a m19185b() {
        Object obj = null;
        if (!new File(((Context) C4446c.m6770h().m26776a().f2300a).getFilesDir(), "va_model.ptl").exists()) {
            return null;
        }
        File fileM26784i = C4446c.m6770h().m26784i();
        String strMo26515i = C19965G.f64588a.mo26494b(C15324a.class).mo26515i();
        if (strMo26515i == null) {
            strMo26515i = PlaybackSource.UNKNOWN;
        }
        File file = new File(fileM26784i, strMo26515i.concat(".json"));
        C19489n.f62662a.getClass();
        file.getAbsolutePath();
        synchronized (C15324a.class) {
            try {
                if (file.exists()) {
                    try {
                        Charset UTF_8 = StandardCharsets.UTF_8;
                        C19981l.m26524f(UTF_8, "UTF_8");
                        String strM26884j = C20405d.m26884j(file, UTF_8);
                        if (strM26884j.length() == 0) {
                            file.getAbsolutePath();
                        } else {
                            try {
                                Object objFromJson = C19489n.m25845c().fromJson(strM26884j, (Class<Object>) C15324a.class);
                                obj = objFromJson != null ? objFromJson : null;
                            } catch (Exception e10) {
                                C19489n.f62662a.getClass();
                                C19489n.m25846d("Failed to parse JSON", e10, file, true, strM26884j);
                                FirebaseCrashlytics.getInstance().recordException(new RuntimeException("Content: ".concat(strM26884j), e10));
                                FirebaseCrashlytics.getInstance().sendUnsentReports();
                                C0911a.m1573e(file);
                                throw e10;
                            }
                        }
                    } catch (Exception e11) {
                        C19489n.m25847e(C19489n.f62662a, "Failed to read preferences file", e11, file, 24);
                        C0911a.m1573e(file);
                        throw e11;
                    }
                } else {
                    file.getAbsolutePath();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return (C15324a) obj;
    }
}
