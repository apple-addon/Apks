package androidx.lifecycle;

import java.util.Iterator;
import java.util.Map;
import p118F9.C1364j;
import p840r.C22896c;
import p861s.C23004b;

/* JADX INFO: renamed from: androidx.lifecycle.H */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9138H<T> {
    static final Object NOT_SET = new Object();
    static final int START_VERSION = -1;
    int mActiveCount;
    private boolean mChangingActiveState;
    private volatile Object mData;
    final Object mDataLock;
    private boolean mDispatchInvalidated;
    private boolean mDispatchingValue;
    private C23004b<InterfaceC9141K<? super T>, AbstractC9138H<T>.d> mObservers;
    volatile Object mPendingData;
    private final Runnable mPostValueRunnable;
    private int mVersion;

    /* JADX INFO: renamed from: androidx.lifecycle.H$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements Runnable {
        public a() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public final void run() {
            Object obj;
            synchronized (AbstractC9138H.this.mDataLock) {
                obj = AbstractC9138H.this.mPendingData;
                AbstractC9138H.this.mPendingData = AbstractC9138H.NOT_SET;
            }
            AbstractC9138H.this.setValue(obj);
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.H$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b extends AbstractC9138H<T>.d {
        @Override // androidx.lifecycle.AbstractC9138H.d
        /* JADX INFO: renamed from: d */
        public final boolean mo12782d() {
            return true;
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.H$c */
    /* JADX INFO: compiled from: MusicApp */
    public class c extends AbstractC9138H<T>.d implements InterfaceC9129A {

        /* JADX INFO: renamed from: e */
        public final InterfaceC9131C f31909e;

        public c(InterfaceC9131C interfaceC9131C, InterfaceC9141K<? super T> interfaceC9141K) {
            super(interfaceC9141K);
            this.f31909e = interfaceC9131C;
        }

        @Override // androidx.lifecycle.AbstractC9138H.d
        /* JADX INFO: renamed from: b */
        public final void mo12783b() {
            this.f31909e.getLifecycle().mo12772d(this);
        }

        @Override // androidx.lifecycle.AbstractC9138H.d
        /* JADX INFO: renamed from: c */
        public final boolean mo12784c(InterfaceC9131C interfaceC9131C) {
            return this.f31909e == interfaceC9131C;
        }

        @Override // androidx.lifecycle.AbstractC9138H.d
        /* JADX INFO: renamed from: d */
        public final boolean mo12782d() {
            return this.f31909e.getLifecycle().mo12770b().m12827a(AbstractC9187u.b.STARTED);
        }

        @Override // androidx.lifecycle.InterfaceC9129A
        /* JADX INFO: renamed from: i */
        public final void mo205i(InterfaceC9131C interfaceC9131C, AbstractC9187u.a aVar) {
            InterfaceC9131C interfaceC9131C2 = this.f31909e;
            AbstractC9187u.b bVarMo12770b = interfaceC9131C2.getLifecycle().mo12770b();
            if (bVarMo12770b == AbstractC9187u.b.DESTROYED) {
                AbstractC9138H.this.removeObserver(this.f31911a);
                return;
            }
            AbstractC9187u.b bVar = null;
            while (bVar != bVarMo12770b) {
                m12785a(mo12782d());
                bVar = bVarMo12770b;
                bVarMo12770b = interfaceC9131C2.getLifecycle().mo12770b();
            }
        }
    }

    public AbstractC9138H(T t9) {
        this.mDataLock = new Object();
        this.mObservers = new C23004b<>();
        this.mActiveCount = 0;
        this.mPendingData = NOT_SET;
        this.mPostValueRunnable = new a();
        this.mData = t9;
        this.mVersion = 0;
    }

    public static void assertMainThread(String str) {
        if (!C22896c.m29223h1().f76370b.m29225h1()) {
            throw new IllegalStateException(C1364j.m2297c("Cannot invoke ", str, " on a background thread"));
        }
    }

    private void considerNotify(AbstractC9138H<T>.d dVar) {
        if (dVar.f31912b) {
            if (!dVar.mo12782d()) {
                dVar.m12785a(false);
                return;
            }
            int i10 = dVar.f31913c;
            int i11 = this.mVersion;
            if (i10 >= i11) {
                return;
            }
            dVar.f31913c = i11;
            dVar.f31911a.onChanged((Object) this.mData);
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

    public void dispatchingValue(AbstractC9138H<T>.d dVar) {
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
                C23004b<InterfaceC9141K<? super T>, AbstractC9138H<T>.d> c23004b = this.mObservers;
                c23004b.getClass();
                C23004b.d dVar2 = new C23004b.d();
                c23004b.f76881c.put(dVar2, Boolean.FALSE);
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
        return this.mObservers.f76882d > 0;
    }

    public boolean isInitialized() {
        return this.mData != NOT_SET;
    }

    public void observe(InterfaceC9131C interfaceC9131C, InterfaceC9141K<? super T> interfaceC9141K) {
        assertMainThread("observe");
        if (interfaceC9131C.getLifecycle().mo12770b() == AbstractC9187u.b.DESTROYED) {
            return;
        }
        c cVar = new c(interfaceC9131C, interfaceC9141K);
        AbstractC9138H<T>.d dVarMo29340e = this.mObservers.mo29340e(interfaceC9141K, cVar);
        if (dVarMo29340e != null && !dVarMo29340e.mo12784c(interfaceC9131C)) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        }
        if (dVarMo29340e != null) {
            return;
        }
        interfaceC9131C.getLifecycle().mo12769a(cVar);
    }

    public void observeForever(InterfaceC9141K<? super T> interfaceC9141K) {
        assertMainThread("observeForever");
        b bVar = new b(interfaceC9141K);
        AbstractC9138H<T>.d dVarMo29340e = this.mObservers.mo29340e(interfaceC9141K, bVar);
        if (dVarMo29340e instanceof c) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        }
        if (dVarMo29340e != null) {
            return;
        }
        bVar.m12785a(true);
    }

    public void postValue(T t9) {
        boolean z10;
        synchronized (this.mDataLock) {
            z10 = this.mPendingData == NOT_SET;
            this.mPendingData = t9;
        }
        if (z10) {
            C22896c.m29223h1().m29224i1(this.mPostValueRunnable);
        }
    }

    public void removeObserver(InterfaceC9141K<? super T> interfaceC9141K) {
        assertMainThread("removeObserver");
        AbstractC9138H<T>.d dVarMo29341f = this.mObservers.mo29341f(interfaceC9141K);
        if (dVarMo29341f == null) {
            return;
        }
        dVarMo29341f.mo12783b();
        dVarMo29341f.m12785a(false);
    }

    public void removeObservers(InterfaceC9131C interfaceC9131C) {
        assertMainThread("removeObservers");
        Iterator<Map.Entry<InterfaceC9141K<? super T>, AbstractC9138H<T>.d>> it = this.mObservers.iterator();
        while (true) {
            C23004b.e eVar = (C23004b.e) it;
            if (!eVar.hasNext()) {
                return;
            }
            Map.Entry entry = (Map.Entry) eVar.next();
            if (((d) entry.getValue()).mo12784c(interfaceC9131C)) {
                removeObserver((InterfaceC9141K) entry.getKey());
            }
        }
    }

    public void setValue(T t9) {
        assertMainThread("setValue");
        this.mVersion++;
        this.mData = t9;
        dispatchingValue(null);
    }

    public AbstractC9138H() {
        this.mDataLock = new Object();
        this.mObservers = new C23004b<>();
        this.mActiveCount = 0;
        Object obj = NOT_SET;
        this.mPendingData = obj;
        this.mPostValueRunnable = new a();
        this.mData = obj;
        this.mVersion = -1;
    }

    /* JADX INFO: renamed from: androidx.lifecycle.H$d */
    /* JADX INFO: compiled from: MusicApp */
    public abstract class d {

        /* JADX INFO: renamed from: a */
        public final InterfaceC9141K<? super T> f31911a;

        /* JADX INFO: renamed from: b */
        public boolean f31912b;

        /* JADX INFO: renamed from: c */
        public int f31913c = -1;

        public d(InterfaceC9141K<? super T> interfaceC9141K) {
            this.f31911a = interfaceC9141K;
        }

        /* JADX INFO: renamed from: a */
        public final void m12785a(boolean z10) {
            if (z10 == this.f31912b) {
                return;
            }
            this.f31912b = z10;
            int i10 = z10 ? 1 : -1;
            AbstractC9138H abstractC9138H = AbstractC9138H.this;
            abstractC9138H.changeActiveCounter(i10);
            if (this.f31912b) {
                abstractC9138H.dispatchingValue(this);
            }
        }

        /* JADX INFO: renamed from: c */
        public boolean mo12784c(InterfaceC9131C interfaceC9131C) {
            return false;
        }

        /* JADX INFO: renamed from: d */
        public abstract boolean mo12782d();

        /* JADX INFO: renamed from: b */
        public void mo12783b() {
        }
    }

    public void onActive() {
    }

    public void onInactive() {
    }
}
