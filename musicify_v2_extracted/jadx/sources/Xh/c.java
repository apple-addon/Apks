package Xh;

import Rh.f;
import Rh.g;
import com.apple.android.music.library3.librarypin.j;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import p522zh.k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c<T> extends Xh.d<T> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C0280c[] f26414d = new C0280c[0];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C0280c[] f26415e = new C0280c[0];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Object[] f26416f = new Object[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicReference f26417a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicReference<C0280c<T>[]> f26418b = new AtomicReference<>(f26414d);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f26419c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> extends AtomicReference<a<T>> {
        private static final long serialVersionUID = 6404226426336033100L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final T f26420a;

        public a(T t9) {
            this.f26420a = t9;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface b<T> {
        void a(C0280c<T> c0280c);

        void add(T t9);

        void b(Serializable serializable);

        boolean compareAndSet(Object obj, Object obj2);
    }

    /* JADX INFO: renamed from: Xh.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0280c<T> extends AtomicInteger implements Ah.b {
        private static final long serialVersionUID = 466549804534799122L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final k<? super T> f26421a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final c<T> f26422b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Serializable f26423c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public volatile boolean f26424d;

        public C0280c(k<? super T> kVar, c<T> cVar) {
            this.f26421a = kVar;
            this.f26422b = cVar;
        }

        @Override // Ah.b
        public final void dispose() {
            if (this.f26424d) {
                return;
            }
            this.f26424d = true;
            this.f26422b.r(this);
        }

        @Override // Ah.b
        public final boolean e() {
            return this.f26424d;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d<T> extends AtomicReference<Object> implements b<T> {
        private static final long serialVersionUID = 1107649250281456395L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f26425a = 1;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f26426b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public volatile a<Object> f26427c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public a<Object> f26428d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public volatile boolean f26429e;

        public d() {
            a<Object> aVar = new a<>(null);
            this.f26428d = aVar;
            this.f26427c = aVar;
        }

        @Override // Xh.c.b
        public final void a(C0280c<T> c0280c) {
            if (c0280c.getAndIncrement() != 0) {
                return;
            }
            k<? super T> kVar = c0280c.f26421a;
            a<Object> aVar = (a) c0280c.f26423c;
            if (aVar == null) {
                aVar = this.f26427c;
            }
            int iAddAndGet = 1;
            while (!c0280c.f26424d) {
                a<T> aVar2 = aVar.get();
                if (aVar2 != null) {
                    T t9 = aVar2.f26420a;
                    if (this.f26429e && aVar2.get() == null) {
                        if (t9 == g.COMPLETE) {
                            kVar.b();
                        } else {
                            kVar.onError(((g.b) t9).f18302a);
                        }
                        c0280c.f26423c = null;
                        c0280c.f26424d = true;
                        return;
                    }
                    kVar.c(t9);
                    aVar = aVar2;
                } else if (aVar.get() != null) {
                    continue;
                } else {
                    c0280c.f26423c = aVar;
                    iAddAndGet = c0280c.addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
            c0280c.f26423c = null;
        }

        @Override // Xh.c.b
        public final void add(T t9) {
            a<Object> aVar = new a<>(t9);
            a<Object> aVar2 = this.f26428d;
            this.f26428d = aVar;
            this.f26426b++;
            aVar2.set(aVar);
            int i10 = this.f26426b;
            if (i10 > this.f26425a) {
                this.f26426b = i10 - 1;
                this.f26427c = this.f26427c.get();
            }
        }

        @Override // Xh.c.b
        public final void b(Serializable serializable) {
            a<Object> aVar = new a<>(serializable);
            a<Object> aVar2 = this.f26428d;
            this.f26428d = aVar;
            this.f26426b++;
            aVar2.lazySet(aVar);
            a<Object> aVar3 = this.f26427c;
            if (aVar3.f26420a != null) {
                a<Object> aVar4 = new a<>(null);
                aVar4.lazySet(aVar3.get());
                this.f26427c = aVar4;
            }
            this.f26429e = true;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e<T> extends AtomicReference<Object> implements b<T> {
        private static final long serialVersionUID = -733876083048047795L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ArrayList f26430a = new ArrayList(1);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public volatile boolean f26431b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public volatile int f26432c;

        @Override // Xh.c.b
        public final void a(C0280c<T> c0280c) {
            int iIntValue;
            int i10;
            if (c0280c.getAndIncrement() != 0) {
                return;
            }
            ArrayList arrayList = this.f26430a;
            k<? super T> kVar = c0280c.f26421a;
            Integer num = (Integer) c0280c.f26423c;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
                c0280c.f26423c = 0;
            }
            int iAddAndGet = 1;
            while (!c0280c.f26424d) {
                int i11 = this.f26432c;
                while (i11 != iIntValue) {
                    if (c0280c.f26424d) {
                        c0280c.f26423c = null;
                        return;
                    }
                    g.b bVar = (Object) arrayList.get(iIntValue);
                    if (this.f26431b && (i10 = iIntValue + 1) == i11 && i10 == (i11 = this.f26432c)) {
                        if (bVar == g.COMPLETE) {
                            kVar.b();
                        } else {
                            kVar.onError(bVar.f18302a);
                        }
                        c0280c.f26423c = null;
                        c0280c.f26424d = true;
                        return;
                    }
                    kVar.c(bVar);
                    iIntValue++;
                }
                if (iIntValue == this.f26432c) {
                    c0280c.f26423c = Integer.valueOf(iIntValue);
                    iAddAndGet = c0280c.addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
            c0280c.f26423c = null;
        }

        @Override // Xh.c.b
        public final void add(T t9) {
            this.f26430a.add(t9);
            this.f26432c++;
        }

        @Override // Xh.c.b
        public final void b(Serializable serializable) {
            this.f26430a.add(serializable);
            this.f26432c++;
            this.f26431b = true;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public c(b<T> bVar) {
        this.f26417a = (AtomicReference) bVar;
    }

    public static c p() {
        j.i(1, "maxSize");
        return new c(new d());
    }

    @Override // p522zh.k
    public final void a(Ah.b bVar) {
        if (this.f26419c) {
            bVar.dispose();
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [Xh.c$b, java.util.concurrent.atomic.AtomicReference] */
    @Override // p522zh.k
    public final void b() {
        if (this.f26419c) {
            return;
        }
        this.f26419c = true;
        g gVar = g.COMPLETE;
        ?? r10 = this.f26417a;
        r10.b(gVar);
        r10.compareAndSet(null, gVar);
        for (C0280c<T> c0280c : this.f26418b.getAndSet(f26415e)) {
            r10.a(c0280c);
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [Xh.c$b, java.util.concurrent.atomic.AtomicReference] */
    @Override // p522zh.k
    public final void c(T t9) {
        f.b(t9, "onNext called with a null value.");
        if (this.f26419c) {
            return;
        }
        ?? r10 = this.f26417a;
        r10.add(t9);
        for (C0280c<T> c0280c : this.f26418b.get()) {
            r10.a(c0280c);
        }
    }

    /* JADX WARN: Type inference failed for: r5v1, types: [Xh.c$b, java.util.concurrent.atomic.AtomicReference] */
    @Override // p522zh.i
    public final void k(k<? super T> kVar) {
        C0280c<T> c0280c = new C0280c<>(kVar, this);
        kVar.a(c0280c);
        loop0: while (true) {
            AtomicReference<C0280c<T>[]> atomicReference = this.f26418b;
            C0280c<T>[] c0280cArr = atomicReference.get();
            if (c0280cArr == f26415e) {
                break;
            }
            int length = c0280cArr.length;
            C0280c<T>[] c0280cArr2 = new C0280c[length + 1];
            System.arraycopy(c0280cArr, 0, c0280cArr2, 0, length);
            c0280cArr2[length] = c0280c;
            do {
                if (atomicReference.compareAndSet(c0280cArr, c0280cArr2)) {
                    if (!c0280c.f26424d) {
                        break loop0;
                    }
                    r(c0280c);
                    return;
                }
            } while (atomicReference.get() == c0280cArr);
        }
        this.f26417a.a(c0280c);
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [Xh.c$b, java.util.concurrent.atomic.AtomicReference] */
    @Override // p522zh.k
    public final void onError(Throwable th2) {
        f.b(th2, "onError called with a null Throwable.");
        if (this.f26419c) {
            Vh.a.a(th2);
            return;
        }
        this.f26419c = true;
        g.b bVar = new g.b(th2);
        ?? r10 = this.f26417a;
        r10.b(bVar);
        r10.compareAndSet(null, bVar);
        for (C0280c<T> c0280c : this.f26418b.getAndSet(f26415e)) {
            r10.a(c0280c);
        }
    }

    public final boolean q() {
        return this.f26418b.get().length != 0;
    }

    public final void r(C0280c<T> c0280c) {
        C0280c<T>[] c0280cArr;
        while (true) {
            AtomicReference<C0280c<T>[]> atomicReference = this.f26418b;
            C0280c<T>[] c0280cArr2 = atomicReference.get();
            if (c0280cArr2 == f26415e || c0280cArr2 == (c0280cArr = f26414d)) {
                return;
            }
            int length = c0280cArr2.length;
            int i10 = 0;
            while (true) {
                if (i10 >= length) {
                    i10 = -1;
                    break;
                } else if (c0280cArr2[i10] == c0280c) {
                    break;
                } else {
                    i10++;
                }
            }
            if (i10 < 0) {
                return;
            }
            if (length != 1) {
                c0280cArr = new C0280c[length - 1];
                System.arraycopy(c0280cArr2, 0, c0280cArr, 0, i10);
                System.arraycopy(c0280cArr2, i10 + 1, c0280cArr, i10, (length - i10) - 1);
            }
            while (!atomicReference.compareAndSet(c0280cArr2, c0280cArr)) {
                if (atomicReference.get() != c0280cArr2) {
                }
            }
            return;
        }
    }
}
