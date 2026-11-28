package T4;

import androidx.paging.AbstractC2935h;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class A<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlin.jvm.internal.n f20837a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AbstractC2935h.g f20838b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ReentrantLock f20839c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f20840d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f20841e;

    /* JADX WARN: Multi-variable type inference failed */
    public A(p308oi.l callbackInvoker, AbstractC2935h.g gVar) {
        kotlin.jvm.internal.l.g(callbackInvoker, "callbackInvoker");
        this.f20837a = (kotlin.jvm.internal.n) callbackInvoker;
        this.f20838b = gVar;
        this.f20839c = new ReentrantLock();
        this.f20840d = new ArrayList();
    }

    /* JADX WARN: Type inference failed for: r3v2, types: [kotlin.jvm.internal.n, oi.l] */
    public final boolean a() {
        if (this.f20841e) {
            return false;
        }
        ReentrantLock reentrantLock = this.f20839c;
        try {
            reentrantLock.lock();
            if (this.f20841e) {
                reentrantLock.unlock();
                return false;
            }
            this.f20841e = true;
            ArrayList arrayList = this.f20840d;
            List listM0 = p042bi.v.M0(arrayList);
            arrayList.clear();
            reentrantLock.unlock();
            Iterator<T> it = listM0.iterator();
            while (it.hasNext()) {
                this.f20837a.invoke(it.next());
            }
            return true;
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.jvm.internal.n, oi.l] */
    public final void b(T t9) {
        boolean z10 = true;
        AbstractC2935h.g gVar = this.f20838b;
        if (gVar != null && ((Boolean) gVar.invoke()).booleanValue()) {
            a();
        }
        boolean z11 = this.f20841e;
        ?? r10 = this.f20837a;
        if (z11) {
            r10.invoke(t9);
            return;
        }
        ReentrantLock reentrantLock = this.f20839c;
        try {
            reentrantLock.lock();
            if (!this.f20841e) {
                this.f20840d.add(t9);
                z10 = false;
            }
            if (z10) {
                r10.invoke(t9);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void c(T t9) {
        ReentrantLock reentrantLock = this.f20839c;
        try {
            reentrantLock.lock();
            this.f20840d.remove(t9);
        } finally {
            reentrantLock.unlock();
        }
    }
}
