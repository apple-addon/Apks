package androidx.lifecycle;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class H<T> {
    static final Object NOT_SET = new Object();
    static final int START_VERSION = -1;
    int mActiveCount;
    private boolean mChangingActiveState;
    private volatile Object mData;
    final Object mDataLock;
    private boolean mDispatchInvalidated;
    private boolean mDispatchingValue;
    private p370s.b<K<? super T>, H<T>.d> mObservers;
    volatile Object mPendingData;
    private final Runnable mPostValueRunnable;
    private int mVersion;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements Runnable {
        public a() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public final void run() {
            Object obj;
            synchronized (H.this.mDataLock) {
                obj = H.this.mPendingData;
                H.this.mPendingData = H.NOT_SET;
            }
            H.this.setValue(obj);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b extends H<T>.d {
        @Override // androidx.lifecycle.H.d
        public final boolean d() {
            return true;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c extends H<T>.d implements A {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final C f31444e;

        public c(C c10, K<? super T> k10) {
            super(k10);
            this.f31444e = c10;
        }

        @Override // androidx.lifecycle.H.d
        public final void b() {
            this.f31444e.getLifecycle().d(this);
        }

        @Override // androidx.lifecycle.H.d
        public final boolean c(C c10) {
            return this.f31444e == c10;
        }

        @Override // androidx.lifecycle.H.d
        public final boolean d() {
            return this.f31444e.getLifecycle().b().a(AbstractC2922u.b.STARTED);
        }

        @Override // androidx.lifecycle.A
        public final void i(C c10, AbstractC2922u.a aVar) {
            C c11 = this.f31444e;
            AbstractC2922u.b bVarB = c11.getLifecycle().b();
            if (bVarB == AbstractC2922u.b.DESTROYED) {
                H.this.removeObserver(this.f31446a);
                return;
            }
            AbstractC2922u.b bVar = null;
            while (bVar != bVarB) {
                a(d());
                bVar = bVarB;
                bVarB = c11.getLifecycle().b();
            }
        }
    }

    public H(T t9) {
        this.mDataLock = new Object();
        this.mObservers = new p370s.b<>();
        this.mActiveCount = 0;
        this.mPendingData = NOT_SET;
        this.mPostValueRunnable = new a();
        this.mData = t9;
        this.mVersion = 0;
    }

    public static void assertMainThread(String str) {
        if (!p349r.c.h1().f74652b.h1()) {
            throw new IllegalStateException(F9.j.c("Cannot invoke ", str, " on a background thread"));
        }
    }

    private void considerNotify(H<T>.d dVar) {
        if (dVar.f31447b) {
            if (!dVar.d()) {
                dVar.a(false);
                return;
            }
            int i10 = dVar.f31448c;
            int i11 = this.mVersion;
            if (i10 >= i11) {
                return;
            }
            dVar.f31448c = i11;
            dVar.f31446a.onChanged((Object) this.mData);
        }
    }

    public void changeActiveCounter(int i10) {
        int i11 = this.mActiveCount;
        this.mActiveCount = i10 + i11;
        if (this.mChangingActiveState) {
            return;
        }
        this.mChangingActiveState = true;
        while (true) {
            try {
                int i12 = this.mActiveCount;
                if (i11 == i12) {
                    this.mChangingActiveState = false;
                    return;
                }
                boolean z10 = i11 == 0 && i12 > 0;
                boolean z11 = i11 > 0 && i12 == 0;
                if (z10) {
                    onActive();
                } else if (z11) {
                    onInactive();
                }
                i11 = i12;
            } catch (Throwable th2) {
                this.mChangingActiveState = false;
                throw th2;
            }
        }
    }

    public void dispatchingValue(H<T>.d dVar) {
        if (this.mDispatchingValue) {
            this.mDispatchInvalidated = true;
            return;
        }
        this.mDispatchingValue = true;
        do {
            this.mDispatchInvalidated = false;
            if (dVar != null) {
                considerNotify(dVar);
                dVar = null;
            } else {
                p370s.b<K<? super T>, H<T>.d> bVar = this.mObservers;
                bVar.getClass();
                s.b.d dVar2 = new s.b.d();
                bVar.f75155c.put(dVar2, Boolean.FALSE);
                while (dVar2.hasNext()) {
                    considerNotify((d) ((Map.Entry) dVar2.next()).getValue());
                    if (this.mDispatchInvalidated) {
                        break;
                    }
                }
            }
        } while (this.mDispatchInvalidated);
        this.mDispatchingValue = false;
    }

    public T getValue() {
        T t9 = (T) this.mData;
        if (t9 != NOT_SET) {
            return t9;
        }
        return null;
    }

    public int getVersion() {
        return this.mVersion;
    }

    public boolean hasActiveObservers() {
        return this.mActiveCount > 0;
    }

    public boolean hasObservers() {
        return this.mObservers.f75156d > 0;
    }

    public boolean isInitialized() {
        return this.mData != NOT_SET;
    }

    public void observe(C c10, K<? super T> k10) {
        assertMainThread("observe");
        if (c10.getLifecycle().b() == AbstractC2922u.b.DESTROYED) {
            return;
        }
        c cVar = new c(c10, k10);
        H<T>.d dVarE = this.mObservers.e(k10, cVar);
        if (dVarE != null && !dVarE.c(c10)) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        }
        if (dVarE != null) {
            return;
        }
        c10.getLifecycle().a(cVar);
    }

    public void observeForever(K<? super T> k10) {
        assertMainThread("observeForever");
        b bVar = new b(k10);
        H<T>.d dVarE = this.mObservers.e(k10, bVar);
        if (dVarE instanceof c) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        }
        if (dVarE != null) {
            return;
        }
        bVar.a(true);
    }

    public void postValue(T t9) {
        boolean z10;
        synchronized (this.mDataLock) {
            z10 = this.mPendingData == NOT_SET;
            this.mPendingData = t9;
        }
        if (z10) {
            p349r.c.h1().i1(this.mPostValueRunnable);
        }
    }

    public void removeObserver(K<? super T> k10) {
        assertMainThread("removeObserver");
        H<T>.d dVarF = this.mObservers.f(k10);
        if (dVarF == null) {
            return;
        }
        dVarF.b();
        dVarF.a(false);
    }

    public void removeObservers(C c10) {
        assertMainThread("removeObservers");
        Iterator<Map.Entry<K<? super T>, H<T>.d>> it = this.mObservers.iterator();
        while (true) {
            s.b.e eVar = (s.b.e) it;
            if (!eVar.hasNext()) {
                return;
            }
            Map.Entry entry = (Map.Entry) eVar.next();
            if (((d) entry.getValue()).c(c10)) {
                removeObserver((K) entry.getKey());
            }
        }
    }

    public void setValue(T t9) {
        assertMainThread("setValue");
        this.mVersion++;
        this.mData = t9;
        dispatchingValue(null);
    }

    public H() {
        this.mDataLock = new Object();
        this.mObservers = new p370s.b<>();
        this.mActiveCount = 0;
        Object obj = NOT_SET;
        this.mPendingData = obj;
        this.mPostValueRunnable = new a();
        this.mData = obj;
        this.mVersion = -1;
    }

    /* JADX INFO: compiled from: MusicApp */
    public abstract class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final K<? super T> f31446a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f31447b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f31448c = -1;

        public d(K<? super T> k10) {
            this.f31446a = k10;
        }

        public final void a(boolean z10) {
            if (z10 == this.f31447b) {
                return;
            }
            this.f31447b = z10;
            int i10 = z10 ? 1 : -1;
            H h3 = H.this;
            h3.changeActiveCounter(i10);
            if (this.f31447b) {
                h3.dispatchingValue(this);
            }
        }

        public boolean c(C c10) {
            return false;
        }

        public abstract boolean d();

        public void b() {
        }
    }

    public void onActive() {
    }

    public void onInactive() {
    }
}
