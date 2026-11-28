package com.google.android.gms.common.api.internal;

import Ge.f;
import android.os.Looper;
import android.os.Message;
import android.util.Pair;
import com.google.android.gms.common.annotation.KeepName;
import com.google.android.gms.common.api.Status;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;
import p227ke.h;
import p227ke.i;
import p227ke.k;
import p227ke.l;
import p245le.D;
import p245le.S;
import p245le.d0;
import p245le.e0;
import p283ne.C5538m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@KeepName
public abstract class BasePendingResult<R extends k> extends h<R> {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final d0 f52831m = new d0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f52832a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f52833b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CountDownLatch f52834c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f52835d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public l f52836e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AtomicReference f52837f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public k f52838g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Status f52839h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public volatile boolean f52840i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f52841j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f52842k;
    public boolean l;

    @KeepName
    private e0 resultGuardian;

    /* JADX INFO: compiled from: MusicApp */
    public static class a<R extends k> extends f {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            int i10 = message.what;
            if (i10 != 1) {
                if (i10 == 2) {
                    ((BasePendingResult) message.obj).e(Status.f52825h);
                    return;
                } else {
                    new StringBuilder(String.valueOf(i10).length() + 34);
                    new Exception();
                    return;
                }
            }
            Pair pair = (Pair) message.obj;
            l lVar = (l) pair.first;
            k kVar = (k) pair.second;
            try {
                lVar.a(kVar);
            } catch (RuntimeException e10) {
                BasePendingResult.k(kVar);
                throw e10;
            }
        }
    }

    @Deprecated
    public BasePendingResult() {
        this.f52832a = new Object();
        this.f52834c = new CountDownLatch(1);
        this.f52835d = new ArrayList();
        this.f52837f = new AtomicReference();
        this.l = false;
        this.f52833b = new a(Looper.getMainLooper());
        new WeakReference(null);
    }

    public static void k(k kVar) {
        if (kVar instanceof i) {
            try {
                ((i) kVar).release();
            } catch (RuntimeException unused) {
                "Unable to release ".concat(String.valueOf(kVar));
            }
        }
    }

    public final void b(h.a aVar) {
        synchronized (this.f52832a) {
            try {
                if (f()) {
                    aVar.a(this.f52839h);
                } else {
                    this.f52835d.add(aVar);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void c() {
        synchronized (this.f52832a) {
            try {
                if (!this.f52841j && !this.f52840i) {
                    k(this.f52838g);
                    this.f52841j = true;
                    j(d(Status.f52826j));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public abstract R d(Status status);

    @Deprecated
    public final void e(Status status) {
        synchronized (this.f52832a) {
            try {
                if (!f()) {
                    a(d(status));
                    this.f52842k = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final boolean f() {
        return this.f52834c.getCount() == 0;
    }

    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final void a(R r10) {
        synchronized (this.f52832a) {
            try {
                if (this.f52842k || this.f52841j) {
                    k(r10);
                    return;
                }
                f();
                C5538m.j("Results have already been set", !f());
                C5538m.j("Result has already been consumed", !this.f52840i);
                j(r10);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void h(l<? super R> lVar) {
        boolean z10;
        synchronized (this.f52832a) {
            try {
                C5538m.j("Result has already been consumed.", !this.f52840i);
                synchronized (this.f52832a) {
                    z10 = this.f52841j;
                }
                if (z10) {
                    return;
                }
                if (f()) {
                    a aVar = this.f52833b;
                    k kVarI = i();
                    aVar.getClass();
                    aVar.sendMessage(aVar.obtainMessage(1, new Pair(lVar, kVarI)));
                } else {
                    this.f52836e = lVar;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final k i() {
        k kVar;
        synchronized (this.f52832a) {
            C5538m.j("Result has already been consumed.", !this.f52840i);
            C5538m.j("Result is not ready.", f());
            kVar = this.f52838g;
            this.f52838g = null;
            this.f52836e = null;
            this.f52840i = true;
        }
        if (((S) this.f52837f.getAndSet(null)) != null) {
            throw null;
        }
        C5538m.h(kVar);
        return kVar;
    }

    public final void j(k kVar) {
        this.f52838g = kVar;
        this.f52839h = kVar.d();
        this.f52834c.countDown();
        if (this.f52841j) {
            this.f52836e = null;
        } else {
            l lVar = this.f52836e;
            if (lVar != null) {
                a aVar = this.f52833b;
                aVar.removeMessages(2);
                aVar.sendMessage(aVar.obtainMessage(1, new Pair(lVar, i())));
            } else if (this.f52838g instanceof i) {
                this.resultGuardian = new e0(this);
            }
        }
        ArrayList arrayList = this.f52835d;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((h.a) arrayList.get(i10)).a(this.f52839h);
        }
        arrayList.clear();
    }

    @Deprecated
    public BasePendingResult(Looper looper) {
        this.f52832a = new Object();
        this.f52834c = new CountDownLatch(1);
        this.f52835d = new ArrayList();
        this.f52837f = new AtomicReference();
        this.l = false;
        this.f52833b = new a(looper);
        new WeakReference(null);
    }

    public BasePendingResult(D d10) {
        Looper mainLooper;
        this.f52832a = new Object();
        this.f52834c = new CountDownLatch(1);
        this.f52835d = new ArrayList();
        this.f52837f = new AtomicReference();
        this.l = false;
        if (d10 != null) {
            mainLooper = d10.f64344b.f62873g;
        } else {
            mainLooper = Looper.getMainLooper();
        }
        this.f52833b = new a(mainLooper);
        new WeakReference(d10);
    }
}
