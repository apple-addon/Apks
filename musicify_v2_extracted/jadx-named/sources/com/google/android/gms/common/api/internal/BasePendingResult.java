package com.google.android.gms.common.api.internal;

import android.os.Looper;
import android.os.Message;
import android.util.Pair;
import com.google.android.gms.common.annotation.KeepName;
import com.google.android.gms.common.api.Status;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;
import ke.AbstractC19927h;
import ke.InterfaceC19928i;
import ke.InterfaceC19930k;
import ke.InterfaceC19931l;
import ne.C20856m;
import p144Ge.HandlerC1671f;
import p750le.C20330D;
import p750le.C20344S;
import p750le.C20359d0;
import p750le.C20361e0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@KeepName
public abstract class BasePendingResult<R extends InterfaceC19930k> extends AbstractC19927h<R> {

    /* JADX INFO: renamed from: m */
    public static final C20359d0 f54265m = new C20359d0();

    /* JADX INFO: renamed from: a */
    public final Object f54266a;

    /* JADX INFO: renamed from: b */
    public final HandlerC16480a f54267b;

    /* JADX INFO: renamed from: c */
    public final CountDownLatch f54268c;

    /* JADX INFO: renamed from: d */
    public final ArrayList f54269d;

    /* JADX INFO: renamed from: e */
    public InterfaceC19931l f54270e;

    /* JADX INFO: renamed from: f */
    public final AtomicReference f54271f;

    /* JADX INFO: renamed from: g */
    public InterfaceC19930k f54272g;

    /* JADX INFO: renamed from: h */
    public Status f54273h;

    /* JADX INFO: renamed from: i */
    public volatile boolean f54274i;

    /* JADX INFO: renamed from: j */
    public boolean f54275j;

    /* JADX INFO: renamed from: k */
    public boolean f54276k;

    /* JADX INFO: renamed from: l */
    public boolean f54277l;

    @KeepName
    private C20361e0 resultGuardian;

    /* JADX INFO: renamed from: com.google.android.gms.common.api.internal.BasePendingResult$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class HandlerC16480a<R extends InterfaceC19930k> extends HandlerC1671f {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            int i10 = message.what;
            if (i10 != 1) {
                if (i10 == 2) {
                    ((BasePendingResult) message.obj).m20347e(Status.f54259h);
                    return;
                } else {
                    new StringBuilder(String.valueOf(i10).length() + 34);
                    new Exception();
                    return;
                }
            }
            Pair pair = (Pair) message.obj;
            InterfaceC19931l interfaceC19931l = (InterfaceC19931l) pair.first;
            InterfaceC19930k interfaceC19930k = (InterfaceC19930k) pair.second;
            try {
                interfaceC19931l.mo17520a(interfaceC19930k);
            } catch (RuntimeException e10) {
                BasePendingResult.m20343k(interfaceC19930k);
                throw e10;
            }
        }
    }

    @Deprecated
    public BasePendingResult() {
        this.f54266a = new Object();
        this.f54268c = new CountDownLatch(1);
        this.f54269d = new ArrayList();
        this.f54271f = new AtomicReference();
        this.f54277l = false;
        this.f54267b = new HandlerC16480a(Looper.getMainLooper());
        new WeakReference(null);
    }

    /* JADX INFO: renamed from: k */
    public static void m20343k(InterfaceC19930k interfaceC19930k) {
        if (interfaceC19930k instanceof InterfaceC19928i) {
            try {
                ((InterfaceC19928i) interfaceC19930k).release();
            } catch (RuntimeException unused) {
                "Unable to release ".concat(String.valueOf(interfaceC19930k));
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m20345b(AbstractC19927h.a aVar) {
        synchronized (this.f54266a) {
            try {
                if (m20348f()) {
                    aVar.mo26405a(this.f54273h);
                } else {
                    this.f54269d.add(aVar);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m20346c() {
        synchronized (this.f54266a) {
            try {
                if (!this.f54275j && !this.f54274i) {
                    m20343k(this.f54272g);
                    this.f54275j = true;
                    m20352j(mo11018d(Status.f54260j));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public abstract R mo11018d(Status status);

    @Deprecated
    /* JADX INFO: renamed from: e */
    public final void m20347e(Status status) {
        synchronized (this.f54266a) {
            try {
                if (!m20348f()) {
                    m20344a(mo11018d(status));
                    this.f54276k = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final boolean m20348f() {
        return this.f54268c.getCount() == 0;
    }

    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final void m20344a(R r10) {
        synchronized (this.f54266a) {
            try {
                if (this.f54276k || this.f54275j) {
                    m20343k(r10);
                    return;
                }
                m20348f();
                C20856m.m27429j("Results have already been set", !m20348f());
                C20856m.m27429j("Result has already been consumed", !this.f54274i);
                m20352j(r10);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m20350h(InterfaceC19931l<? super R> interfaceC19931l) {
        boolean z10;
        synchronized (this.f54266a) {
            try {
                C20856m.m27429j("Result has already been consumed.", !this.f54274i);
                synchronized (this.f54266a) {
                    z10 = this.f54275j;
                }
                if (z10) {
                    return;
                }
                if (m20348f()) {
                    HandlerC16480a handlerC16480a = this.f54267b;
                    InterfaceC19930k interfaceC19930kM20351i = m20351i();
                    handlerC16480a.getClass();
                    handlerC16480a.sendMessage(handlerC16480a.obtainMessage(1, new Pair(interfaceC19931l, interfaceC19930kM20351i)));
                } else {
                    this.f54270e = interfaceC19931l;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public final InterfaceC19930k m20351i() {
        InterfaceC19930k interfaceC19930k;
        synchronized (this.f54266a) {
            C20856m.m27429j("Result has already been consumed.", !this.f54274i);
            C20856m.m27429j("Result is not ready.", m20348f());
            interfaceC19930k = this.f54272g;
            this.f54272g = null;
            this.f54270e = null;
            this.f54274i = true;
        }
        if (((C20344S) this.f54271f.getAndSet(null)) != null) {
            throw null;
        }
        C20856m.m27427h(interfaceC19930k);
        return interfaceC19930k;
    }

    /* JADX INFO: renamed from: j */
    public final void m20352j(InterfaceC19930k interfaceC19930k) {
        this.f54272g = interfaceC19930k;
        this.f54273h = interfaceC19930k.mo5443d();
        this.f54268c.countDown();
        if (this.f54275j) {
            this.f54270e = null;
        } else {
            InterfaceC19931l interfaceC19931l = this.f54270e;
            if (interfaceC19931l != null) {
                HandlerC16480a handlerC16480a = this.f54267b;
                handlerC16480a.removeMessages(2);
                handlerC16480a.sendMessage(handlerC16480a.obtainMessage(1, new Pair(interfaceC19931l, m20351i())));
            } else if (this.f54272g instanceof InterfaceC19928i) {
                this.resultGuardian = new C20361e0(this);
            }
        }
        ArrayList arrayList = this.f54269d;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((AbstractC19927h.a) arrayList.get(i10)).mo26405a(this.f54273h);
        }
        arrayList.clear();
    }

    @Deprecated
    public BasePendingResult(Looper looper) {
        this.f54266a = new Object();
        this.f54268c = new CountDownLatch(1);
        this.f54269d = new ArrayList();
        this.f54271f = new AtomicReference();
        this.f54277l = false;
        this.f54267b = new HandlerC16480a(looper);
        new WeakReference(null);
    }

    public BasePendingResult(C20330D c20330d) {
        Looper mainLooper;
        this.f54266a = new Object();
        this.f54268c = new CountDownLatch(1);
        this.f54269d = new ArrayList();
        this.f54271f = new AtomicReference();
        this.f54277l = false;
        if (c20330d != null) {
            mainLooper = c20330d.f65986b.f64489g;
        } else {
            mainLooper = Looper.getMainLooper();
        }
        this.f54267b = new HandlerC16480a(mainLooper);
        new WeakReference(c20330d);
    }
}
