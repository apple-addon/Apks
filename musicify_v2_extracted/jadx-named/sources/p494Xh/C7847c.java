package p494Xh;

import com.apple.android.music.library3.librarypin.C13012j;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import p017Ah.InterfaceC0136b;
import p1000zh.InterfaceC25925k;
import p374Rh.C5434f;
import p374Rh.EnumC5435g;
import p455Vh.C7220a;

/* JADX INFO: renamed from: Xh.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C7847c<T> extends AbstractC7848d<T> {

    /* JADX INFO: renamed from: d */
    public static final c[] f26767d = new c[0];

    /* JADX INFO: renamed from: e */
    public static final c[] f26768e = new c[0];

    /* JADX INFO: renamed from: f */
    public static final Object[] f26769f = new Object[0];

    /* JADX INFO: renamed from: a */
    public final AtomicReference f26770a;

    /* JADX INFO: renamed from: b */
    public final AtomicReference<c<T>[]> f26771b = new AtomicReference<>(f26767d);

    /* JADX INFO: renamed from: c */
    public boolean f26772c;

    /* JADX INFO: renamed from: Xh.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> extends AtomicReference<a<T>> {
        private static final long serialVersionUID = 6404226426336033100L;

        /* JADX INFO: renamed from: a */
        public final T f26773a;

        public a(T t9) {
            this.f26773a = t9;
        }
    }

    /* JADX INFO: renamed from: Xh.c$b */
    /* JADX INFO: compiled from: MusicApp */
    public interface b<T> {
        /* JADX INFO: renamed from: a */
        void mo10293a(c<T> cVar);

        void add(T t9);

        /* JADX INFO: renamed from: b */
        void mo10294b(Serializable serializable);

        boolean compareAndSet(Object obj, Object obj2);
    }

    /* JADX INFO: renamed from: Xh.c$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c<T> extends AtomicInteger implements InterfaceC0136b {
        private static final long serialVersionUID = 466549804534799122L;

        /* JADX INFO: renamed from: a */
        public final InterfaceC25925k<? super T> f26774a;

        /* JADX INFO: renamed from: b */
        public final C7847c<T> f26775b;

        /* JADX INFO: renamed from: c */
        public Serializable f26776c;

        /* JADX INFO: renamed from: d */
        public volatile boolean f26777d;

        public c(InterfaceC25925k<? super T> interfaceC25925k, C7847c<T> c7847c) {
            this.f26774a = interfaceC25925k;
            this.f26775b = c7847c;
        }

        @Override // p017Ah.InterfaceC0136b
        public final void dispose() {
            if (this.f26777d) {
                return;
            }
            this.f26777d = true;
            this.f26775b.m10292r(this);
        }

        @Override // p017Ah.InterfaceC0136b
        /* JADX INFO: renamed from: e */
        public final boolean mo318e() {
            return this.f26777d;
        }
    }

    /* JADX INFO: renamed from: Xh.c$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d<T> extends AtomicReference<Object> implements b<T> {
        private static final long serialVersionUID = 1107649250281456395L;

        /* JADX INFO: renamed from: a */
        public final int f26778a = 1;

        /* JADX INFO: renamed from: b */
        public int f26779b;

        /* JADX INFO: renamed from: c */
        public volatile a<Object> f26780c;

        /* JADX INFO: renamed from: d */
        public a<Object> f26781d;

        /* JADX INFO: renamed from: e */
        public volatile boolean f26782e;

        public d() {
            a<Object> aVar = new a<>(null);
            this.f26781d = aVar;
            this.f26780c = aVar;
        }

        @Override // p494Xh.C7847c.b
        /* JADX INFO: renamed from: a */
        public final void mo10293a(c<T> cVar) {
            if (cVar.getAndIncrement() != 0) {
                return;
            }
            InterfaceC25925k<? super T> interfaceC25925k = cVar.f26774a;
            a<Object> aVar = (a) cVar.f26776c;
            if (aVar == null) {
                aVar = this.f26780c;
            }
            int iAddAndGet = 1;
            while (!cVar.f26777d) {
                a<T> aVar2 = aVar.get();
                if (aVar2 != null) {
                    T t9 = aVar2.f26773a;
                    if (this.f26782e && aVar2.get() == null) {
                        if (t9 == EnumC5435g.COMPLETE) {
                            interfaceC25925k.mo1743b();
                        } else {
                            interfaceC25925k.onError(((EnumC5435g.b) t9).f18539a);
                        }
                        cVar.f26776c = null;
                        cVar.f26777d = true;
                        return;
                    }
                    interfaceC25925k.mo1744c(t9);
                    aVar = aVar2;
                } else if (aVar.get() != null) {
                    continue;
                } else {
                    cVar.f26776c = aVar;
                    iAddAndGet = cVar.addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
            cVar.f26776c = null;
        }

        @Override // p494Xh.C7847c.b
        public final void add(T t9) {
            a<Object> aVar = new a<>(t9);
            a<Object> aVar2 = this.f26781d;
            this.f26781d = aVar;
            this.f26779b++;
            aVar2.set(aVar);
            int i10 = this.f26779b;
            if (i10 > this.f26778a) {
                this.f26779b = i10 - 1;
                this.f26780c = this.f26780c.get();
            }
        }

        @Override // p494Xh.C7847c.b
        /* JADX INFO: renamed from: b */
        public final void mo10294b(Serializable serializable) {
            a<Object> aVar = new a<>(serializable);
            a<Object> aVar2 = this.f26781d;
            this.f26781d = aVar;
            this.f26779b++;
            aVar2.lazySet(aVar);
            a<Object> aVar3 = this.f26780c;
            if (aVar3.f26773a != null) {
                a<Object> aVar4 = new a<>(null);
                aVar4.lazySet(aVar3.get());
                this.f26780c = aVar4;
            }
            this.f26782e = true;
        }
    }

    /* JADX INFO: renamed from: Xh.c$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e<T> extends AtomicReference<Object> implements b<T> {
        private static final long serialVersionUID = -733876083048047795L;

        /* JADX INFO: renamed from: a */
        public final ArrayList f26783a = new ArrayList(1);

        /* JADX INFO: renamed from: b */
        public volatile boolean f26784b;

        /* JADX INFO: renamed from: c */
        public volatile int f26785c;

        @Override // p494Xh.C7847c.b
        /* JADX INFO: renamed from: a */
        public final void mo10293a(c<T> cVar) {
            int iIntValue;
            int i10;
            if (cVar.getAndIncrement() != 0) {
                return;
            }
            ArrayList arrayList = this.f26783a;
            InterfaceC25925k<? super T> interfaceC25925k = cVar.f26774a;
            Integer num = (Integer) cVar.f26776c;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
                cVar.f26776c = 0;
            }
            int iAddAndGet = 1;
            while (!cVar.f26777d) {
                int i11 = this.f26785c;
                while (i11 != iIntValue) {
                    if (cVar.f26777d) {
                        cVar.f26776c = null;
                        return;
                    }
                    EnumC5435g.b bVar = (Object) arrayList.get(iIntValue);
                    if (this.f26784b && (i10 = iIntValue + 1) == i11 && i10 == (i11 = this.f26785c)) {
                        if (bVar == EnumC5435g.COMPLETE) {
                            interfaceC25925k.mo1743b();
                        } else {
                            interfaceC25925k.onError(bVar.f18539a);
                        }
                        cVar.f26776c = null;
                        cVar.f26777d = true;
                        return;
                    }
                    interfaceC25925k.mo1744c(bVar);
                    iIntValue++;
                }
                if (iIntValue == this.f26785c) {
                    cVar.f26776c = Integer.valueOf(iIntValue);
                    iAddAndGet = cVar.addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
            cVar.f26776c = null;
        }

        @Override // p494Xh.C7847c.b
        public final void add(T t9) {
            this.f26783a.add(t9);
            this.f26785c++;
        }

        @Override // p494Xh.C7847c.b
        /* JADX INFO: renamed from: b */
        public final void mo10294b(Serializable serializable) {
            this.f26783a.add(serializable);
            this.f26785c++;
            this.f26784b = true;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C7847c(b<T> bVar) {
        this.f26770a = (AtomicReference) bVar;
    }

    /* JADX INFO: renamed from: p */
    public static C7847c m10290p() {
        C13012j.m16724i(1, "maxSize");
        return new C7847c(new d());
    }

    @Override // p1000zh.InterfaceC25925k
    /* JADX INFO: renamed from: a */
    public final void mo1742a(InterfaceC0136b interfaceC0136b) {
        if (this.f26772c) {
            interfaceC0136b.dispose();
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [Xh.c$b, java.util.concurrent.atomic.AtomicReference] */
    @Override // p1000zh.InterfaceC25925k
    /* JADX INFO: renamed from: b */
    public final void mo1743b() {
        if (this.f26772c) {
            return;
        }
        this.f26772c = true;
        EnumC5435g enumC5435g = EnumC5435g.COMPLETE;
        ?? r10 = this.f26770a;
        r10.mo10294b(enumC5435g);
        r10.compareAndSet(null, enumC5435g);
        for (c<T> cVar : this.f26771b.getAndSet(f26768e)) {
            r10.mo10293a(cVar);
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [Xh.c$b, java.util.concurrent.atomic.AtomicReference] */
    @Override // p1000zh.InterfaceC25925k
    /* JADX INFO: renamed from: c */
    public final void mo1744c(T t9) {
        C5434f.m8061b(t9, "onNext called with a null value.");
        if (this.f26772c) {
            return;
        }
        ?? r10 = this.f26770a;
        r10.add(t9);
        for (c<T> cVar : this.f26771b.get()) {
            r10.mo10293a(cVar);
        }
    }

    /* JADX WARN: Type inference failed for: r5v1, types: [Xh.c$b, java.util.concurrent.atomic.AtomicReference] */
    @Override // p1000zh.AbstractC25923i
    /* JADX INFO: renamed from: k */
    public final void mo5204k(InterfaceC25925k<? super T> interfaceC25925k) {
        c<T> cVar = new c<>(interfaceC25925k, this);
        interfaceC25925k.mo1742a(cVar);
        loop0: while (true) {
            AtomicReference<c<T>[]> atomicReference = this.f26771b;
            c<T>[] cVarArr = atomicReference.get();
            if (cVarArr == f26768e) {
                break;
            }
            int length = cVarArr.length;
            c<T>[] cVarArr2 = new c[length + 1];
            System.arraycopy(cVarArr, 0, cVarArr2, 0, length);
            cVarArr2[length] = cVar;
            do {
                if (atomicReference.compareAndSet(cVarArr, cVarArr2)) {
                    if (!cVar.f26777d) {
                        break loop0;
                    }
                    m10292r(cVar);
                    return;
                }
            } while (atomicReference.get() == cVarArr);
        }
        this.f26770a.mo10293a(cVar);
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [Xh.c$b, java.util.concurrent.atomic.AtomicReference] */
    @Override // p1000zh.InterfaceC25925k
    public final void onError(Throwable th2) {
        C5434f.m8061b(th2, "onError called with a null Throwable.");
        if (this.f26772c) {
            C7220a.m9702a(th2);
            return;
        }
        this.f26772c = true;
        EnumC5435g.b bVar = new EnumC5435g.b(th2);
        ?? r10 = this.f26770a;
        r10.mo10294b(bVar);
        r10.compareAndSet(null, bVar);
        for (c<T> cVar : this.f26771b.getAndSet(f26768e)) {
            r10.mo10293a(cVar);
        }
    }

    /* JADX INFO: renamed from: q */
    public final boolean m10291q() {
        return this.f26771b.get().length != 0;
    }

    /* JADX INFO: renamed from: r */
    public final void m10292r(c<T> cVar) {
        c<T>[] cVarArr;
        while (true) {
            AtomicReference<c<T>[]> atomicReference = this.f26771b;
            c<T>[] cVarArr2 = atomicReference.get();
            if (cVarArr2 == f26768e || cVarArr2 == (cVarArr = f26767d)) {
                return;
            }
            int length = cVarArr2.length;
            int i10 = 0;
            while (true) {
                if (i10 >= length) {
                    i10 = -1;
                    break;
                } else if (cVarArr2[i10] == cVar) {
                    break;
                } else {
                    i10++;
                }
            }
            if (i10 < 0) {
                return;
            }
            if (length != 1) {
                cVarArr = new c[length - 1];
                System.arraycopy(cVarArr2, 0, cVarArr, 0, i10);
                System.arraycopy(cVarArr2, i10 + 1, cVarArr, i10, (length - i10) - 1);
            }
            while (!atomicReference.compareAndSet(cVarArr2, cVarArr)) {
                if (atomicReference.get() != cVarArr2) {
                }
            }
            return;
        }
    }
}
