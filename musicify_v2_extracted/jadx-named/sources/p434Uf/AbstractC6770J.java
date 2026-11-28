package p434Uf;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: renamed from: Uf.J */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC6770J<E> extends AbstractC6771K<E> implements InterfaceC6797f0<E> {

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ int f22987d = 0;

    /* JADX INFO: renamed from: b */
    public transient C6809l0 f22988b;

    /* JADX INFO: renamed from: c */
    public transient AbstractC6772L<InterfaceC6797f0.a<E>> f22989c;

    /* JADX INFO: renamed from: Uf.J$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends AbstractC6837z0<E> {

        /* JADX INFO: renamed from: a */
        public int f22990a;

        /* JADX INFO: renamed from: b */
        public E f22991b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ AbstractC6837z0 f22992c;

        public a(AbstractC6837z0 abstractC6837z0) {
            this.f22992c = abstractC6837z0;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f22990a > 0 || this.f22992c.hasNext();
        }

        @Override // java.util.Iterator
        public final E next() {
            if (this.f22990a <= 0) {
                InterfaceC6797f0.a aVar = (InterfaceC6797f0.a) this.f22992c.next();
                this.f22991b = (E) aVar.mo9183a();
                this.f22990a = aVar.getCount();
            }
            this.f22990a--;
            E e10 = this.f22991b;
            Objects.requireNonNull(e10);
            return e10;
        }
    }

    /* JADX INFO: renamed from: Uf.J$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b<E> extends AbstractC6763C.b<E> {

        /* JADX INFO: renamed from: a */
        public C6803i0<E> f22993a;

        /* JADX INFO: renamed from: b */
        public boolean f22994b;

        @Override // p434Uf.AbstractC6763C.b
        /* JADX INFO: renamed from: a */
        public final AbstractC6763C.b mo9116a(Object obj) {
            m9149c(1, obj);
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:12:0x0022  */
        /* JADX WARN: Code duplicated, block: B:18:0x0039 A[SYNTHETIC] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0036 -> B:9:0x001d). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:7:0x000c
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        /* JADX INFO: renamed from: c */
        public final void m9149c(int r7, java.lang.Object r8) {
            /*
                r6 = this;
                Uf.i0<E> r0 = r6.f22993a
                java.util.Objects.requireNonNull(r0)
                if (r7 != 0) goto L8
                return
            L8:
                boolean r0 = r6.f22994b
                if (r0 == 0) goto L3b
                Uf.i0 r0 = new Uf.i0
                Uf.i0<E> r1 = r6.f22993a
                r0.<init>()
                int r2 = r1.f23087c
                r0.m9193e(r2)
                int r2 = r1.f23087c
                r3 = -1
                if (r2 != 0) goto L1f
            L1d:
                r2 = r3
                goto L20
            L1f:
                r2 = 0
            L20:
                if (r2 == r3) goto L39
                int r4 = r1.f23087c
                p112F3.C1255m.m2205s(r2, r4)
                java.lang.Object[] r4 = r1.f23085a
                r4 = r4[r2]
                int r5 = r1.m9191c(r2)
                r0.m9194f(r5, r4)
                int r2 = r2 + 1
                int r4 = r1.f23087c
                if (r2 >= r4) goto L1d
                goto L20
            L39:
                r6.f22993a = r0
            L3b:
                r0 = 0
                r6.f22994b = r0
                r8.getClass()
                Uf.i0<E> r6 = r6.f22993a
                int r0 = r6.m9190b(r8)
                int r0 = r0 + r7
                r6.m9194f(r0, r8)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: p434Uf.AbstractC6770J.b.m9149c(int, java.lang.Object):void");
        }
    }

    /* JADX INFO: renamed from: Uf.J$c */
    /* JADX INFO: compiled from: MusicApp */
    public final class c extends AbstractC6773M<InterfaceC6797f0.a<E>> {
        private static final long serialVersionUID = 0;

        public c() {
        }

        @Override // p434Uf.AbstractC6763C, java.util.AbstractCollection, java.util.Collection
        public final boolean contains(Object obj) {
            if (!(obj instanceof InterfaceC6797f0.a)) {
                return false;
            }
            InterfaceC6797f0.a aVar = (InterfaceC6797f0.a) obj;
            if (aVar.getCount() <= 0) {
                return false;
            }
            return ((C6813n0) AbstractC6770J.this).f23132e.m9190b(aVar.mo9183a()) == aVar.getCount();
        }

        @Override // p434Uf.AbstractC6773M
        public final Object get(int i10) {
            return AbstractC6770J.this.mo9148y(i10);
        }

        @Override // p434Uf.AbstractC6772L, java.util.Collection, java.util.Set
        public final int hashCode() {
            return AbstractC6770J.this.hashCode();
        }

        @Override // p434Uf.AbstractC6763C
        /* JADX INFO: renamed from: q */
        public final boolean mo9109q() {
            return AbstractC6770J.this.mo9109q();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            return AbstractC6770J.this.mo9145e0().size();
        }

        @Override // p434Uf.AbstractC6772L, p434Uf.AbstractC6763C
        public Object writeReplace() {
            return new d(AbstractC6770J.this);
        }
    }

    /* JADX INFO: renamed from: Uf.J$d */
    /* JADX INFO: compiled from: MusicApp */
    public static class d<E> implements Serializable {

        /* JADX INFO: renamed from: a */
        public final AbstractC6770J<E> f22996a;

        public d(AbstractC6770J<E> abstractC6770J) {
            this.f22996a = abstractC6770J;
        }

        public Object readResolve() {
            return this.f22996a.entrySet();
        }
    }

    @Override // p434Uf.AbstractC6763C, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return ((C6813n0) this).f23132e.m9190b(obj) > 0;
    }

    @Override // p434Uf.AbstractC6763C
    /* JADX INFO: renamed from: d */
    public final AbstractC6765E<E> mo9104d() {
        C6809l0 c6809l0 = this.f22988b;
        if (c6809l0 != null) {
            return c6809l0;
        }
        AbstractC6765E<E> abstractC6765EMo9104d = super.mo9104d();
        this.f22988b = (C6809l0) abstractC6765EMo9104d;
        return abstractC6765EMo9104d;
    }

    @Override // p434Uf.AbstractC6763C
    /* JADX INFO: renamed from: e */
    public final int mo9105e(int i10, Object[] objArr) {
        AbstractC6837z0<InterfaceC6797f0.a<E>> it = entrySet().iterator();
        while (it.hasNext()) {
            InterfaceC6797f0.a<E> next = it.next();
            Arrays.fill(objArr, i10, next.getCount() + i10, next.mo9183a());
            i10 += next.getCount();
        }
        return i10;
    }

    @Override // java.util.Collection
    public final boolean equals(Object obj) {
        return C6799g0.m9184a(this, obj);
    }

    @Override // java.util.Collection
    public final int hashCode() {
        return C6829v0.m9234c(entrySet());
    }

    @Override // p434Uf.AbstractC6763C, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* JADX INFO: renamed from: r */
    public final AbstractC6837z0<E> iterator() {
        return new a(entrySet().iterator());
    }

    @Override // p434Uf.InterfaceC6797f0
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public abstract AbstractC6772L<E> mo9145e0();

    @Override // java.util.AbstractCollection
    public final String toString() {
        return entrySet().toString();
    }

    @Override // p434Uf.InterfaceC6797f0
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public final AbstractC6772L<InterfaceC6797f0.a<E>> entrySet() {
        AbstractC6772L<InterfaceC6797f0.a<E>> cVar = this.f22989c;
        if (cVar == null) {
            cVar = isEmpty() ? C6815o0.f23141k : new c();
            this.f22989c = cVar;
        }
        return cVar;
    }

    @Override // p434Uf.AbstractC6763C
    public abstract Object writeReplace();

    /* JADX INFO: renamed from: y */
    public abstract C6803i0.a mo9148y(int i10);
}
