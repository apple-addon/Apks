package p402T4;

import androidx.paging.AbstractC9320h;
import bi.C10083v;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: T4.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6282A<T> {

    /* JADX INFO: renamed from: a */
    public final AbstractC19983n f21100a;

    /* JADX INFO: renamed from: b */
    public final AbstractC9320h.g f21101b;

    /* JADX INFO: renamed from: c */
    public final ReentrantLock f21102c;

    /* JADX INFO: renamed from: d */
    public final ArrayList f21103d;

    /* JADX INFO: renamed from: e */
    public boolean f21104e;

    /* JADX WARN: Multi-variable type inference failed */
    public C6282A(InterfaceC21233l callbackInvoker, AbstractC9320h.g gVar) {
        C19981l.m26525g(callbackInvoker, "callbackInvoker");
        this.f21100a = (AbstractC19983n) callbackInvoker;
        this.f21101b = gVar;
        this.f21102c = new ReentrantLock();
        this.f21103d = new ArrayList();
    }

    /* JADX WARN: Type inference failed for: r3v2, types: [kotlin.jvm.internal.n, oi.l] */
    /* JADX INFO: renamed from: a */
    public final boolean m8620a() {
        if (this.f21104e) {
            return false;
        }
        ReentrantLock reentrantLock = this.f21102c;
        try {
            reentrantLock.lock();
            if (this.f21104e) {
                reentrantLock.unlock();
                return false;
            }
            this.f21104e = true;
            ArrayList arrayList = this.f21103d;
            List listM14426M0 = C10083v.m14426M0(arrayList);
            arrayList.clear();
            reentrantLock.unlock();
            Iterator<T> it = listM14426M0.iterator();
            while (it.hasNext()) {
                this.f21100a.invoke(it.next());
            }
            return true;
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.jvm.internal.n, oi.l] */
    /* JADX INFO: renamed from: b */
    public final void m8621b(T t9) {
        boolean z10 = true;
        AbstractC9320h.g gVar = this.f21101b;
        if (gVar != null && ((Boolean) gVar.invoke()).booleanValue()) {
            m8620a();
        }
        boolean z11 = this.f21104e;
        ?? r10 = this.f21100a;
        if (z11) {
            r10.invoke(t9);
            return;
        }
        ReentrantLock reentrantLock = this.f21102c;
        try {
            reentrantLock.lock();
            if (!this.f21104e) {
                this.f21103d.add(t9);
                z10 = false;
            }
            if (z10) {
                r10.invoke(t9);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m8622c(T t9) {
        ReentrantLock reentrantLock = this.f21102c;
        try {
            reentrantLock.lock();
            this.f21103d.remove(t9);
        } finally {
            reentrantLock.unlock();
        }
    }
}
