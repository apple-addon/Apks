package p270Mh;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import p017Ah.InterfaceC0136b;
import p039Bh.C0404b;
import p083Dh.InterfaceC0875g;
import p1000zh.AbstractC25927m;
import p1000zh.InterfaceC25929o;
import p1000zh.InterfaceC25931q;
import p105Eh.EnumC1101b;
import p455Vh.C7220a;

/* JADX INFO: renamed from: Mh.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3764r<T, R> extends AbstractC25927m<R> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC25931q<? extends T>[] f12734a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC0875g<? super Object[], ? extends R> f12735b;

    /* JADX INFO: renamed from: Mh.r$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a implements InterfaceC0875g<T, R> {
        public a() {
        }

        @Override // p083Dh.InterfaceC0875g
        /* JADX INFO: renamed from: apply */
        public final R mo32311apply(T t9) throws Throwable {
            R rMo32311apply = C3764r.this.f12735b.mo32311apply(new Object[]{t9});
            Objects.requireNonNull(rMo32311apply, "The zipper returned a null value");
            return rMo32311apply;
        }
    }

    /* JADX INFO: renamed from: Mh.r$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T, R> extends AtomicInteger implements InterfaceC0136b {
        private static final long serialVersionUID = -5556924161382950569L;

        /* JADX INFO: renamed from: a */
        public final InterfaceC25929o<? super R> f12737a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC0875g<? super Object[], ? extends R> f12738b;

        /* JADX INFO: renamed from: c */
        public final c<T>[] f12739c;

        /* JADX INFO: renamed from: d */
        public Object[] f12740d;

        public b(InterfaceC25929o<? super R> interfaceC25929o, int i10, InterfaceC0875g<? super Object[], ? extends R> interfaceC0875g) {
            super(i10);
            this.f12737a = interfaceC25929o;
            this.f12738b = interfaceC0875g;
            c<T>[] cVarArr = new c[i10];
            for (int i11 = 0; i11 < i10; i11++) {
                cVarArr[i11] = new c<>(this, i11);
            }
            this.f12739c = cVarArr;
            this.f12740d = new Object[i10];
        }

        /* JADX INFO: renamed from: a */
        public final void m5762a(int i10, Throwable th2) {
            if (getAndSet(0) <= 0) {
                C7220a.m9702a(th2);
                return;
            }
            c<T>[] cVarArr = this.f12739c;
            int length = cVarArr.length;
            for (int i11 = 0; i11 < i10; i11++) {
                c<T> cVar = cVarArr[i11];
                cVar.getClass();
                EnumC1101b.m1809a(cVar);
            }
            while (true) {
                i10++;
                if (i10 >= length) {
                    this.f12740d = null;
                    this.f12737a.onError(th2);
                    return;
                } else {
                    c<T> cVar2 = cVarArr[i10];
                    cVar2.getClass();
                    EnumC1101b.m1809a(cVar2);
                }
            }
        }

        @Override // p017Ah.InterfaceC0136b
        public final void dispose() {
            if (getAndSet(0) > 0) {
                for (c<T> cVar : this.f12739c) {
                    cVar.getClass();
                    EnumC1101b.m1809a(cVar);
                }
                this.f12740d = null;
            }
        }

        @Override // p017Ah.InterfaceC0136b
        /* JADX INFO: renamed from: e */
        public final boolean mo318e() {
            return get() <= 0;
        }
    }

    /* JADX INFO: renamed from: Mh.r$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c<T> extends AtomicReference<InterfaceC0136b> implements InterfaceC25929o<T> {
        private static final long serialVersionUID = 3323743579927613702L;

        /* JADX INFO: renamed from: a */
        public final b<T, ?> f12741a;

        /* JADX INFO: renamed from: b */
        public final int f12742b;

        public c(b<T, ?> bVar, int i10) {
            this.f12741a = bVar;
            this.f12742b = i10;
        }

        @Override // p1000zh.InterfaceC25929o
        /* JADX INFO: renamed from: a */
        public final void mo1545a(InterfaceC0136b interfaceC0136b) {
            EnumC1101b.m1812o(this, interfaceC0136b);
        }

        @Override // p1000zh.InterfaceC25929o
        public final void onError(Throwable th2) {
            this.f12741a.m5762a(this.f12742b, th2);
        }

        @Override // p1000zh.InterfaceC25929o, p452Ve.InterfaceC7197g
        public final void onSuccess(T t9) {
            b<T, ?> bVar = this.f12741a;
            InterfaceC25929o<? super Object> interfaceC25929o = bVar.f12737a;
            Object[] objArr = bVar.f12740d;
            if (objArr != null) {
                objArr[this.f12742b] = t9;
            }
            if (bVar.decrementAndGet() == 0) {
                try {
                    Object objMo32311apply = bVar.f12738b.mo32311apply(objArr);
                    Objects.requireNonNull(objMo32311apply, "The zipper returned a null value");
                    bVar.f12740d = null;
                    interfaceC25929o.onSuccess(objMo32311apply);
                } catch (Throwable th2) {
                    C0404b.m729j(th2);
                    bVar.f12740d = null;
                    interfaceC25929o.onError(th2);
                }
            }
        }
    }

    public C3764r(InterfaceC25931q<? extends T>[] interfaceC25931qArr, InterfaceC0875g<? super Object[], ? extends R> interfaceC0875g) {
        this.f12734a = interfaceC25931qArr;
        this.f12735b = interfaceC0875g;
    }

    @Override // p1000zh.AbstractC25927m
    /* JADX INFO: renamed from: k */
    public final void mo2252k(InterfaceC25929o<? super R> interfaceC25929o) {
        InterfaceC25931q<? extends T>[] interfaceC25931qArr = this.f12734a;
        int length = interfaceC25931qArr.length;
        if (length == 1) {
            interfaceC25931qArr[0].mo32290b(new C3758l.a(interfaceC25929o, new a()));
            return;
        }
        b bVar = new b(interfaceC25929o, length, this.f12735b);
        interfaceC25929o.mo1545a(bVar);
        for (int i10 = 0; i10 < length && !bVar.mo318e(); i10++) {
            InterfaceC25931q<? extends T> interfaceC25931q = interfaceC25931qArr[i10];
            if (interfaceC25931q == null) {
                bVar.m5762a(i10, new NullPointerException("One of the sources is null"));
                return;
            }
            interfaceC25931q.mo32290b(bVar.f12739c[i10]);
        }
    }
}
