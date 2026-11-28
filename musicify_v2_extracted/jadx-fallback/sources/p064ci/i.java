package p064ci;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class i<E> extends p042bi.AbstractC3145i<E> implements java.io.Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p064ci.i f37344b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p064ci.c<E, ?> f37345a;

    static {
            ci.i r0 = new ci.i
            ci.c r1 = p064ci.c.f37318H
            ci.c r1 = p064ci.c.f37318H
            r0.<init>(r1)
            p064ci.i.f37344b = r0
            return
    }

    public i() {
            r1 = this;
            ci.c r0 = new ci.c
            r0.<init>()
            r1.<init>(r0)
            return
    }

    public i(p064ci.c<E, ?> r2) {
            r1 = this;
            java.lang.String r0 = "backing"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f37345a = r2
            return
    }

    private final java.lang.Object writeReplace() {
            r2 = this;
            ci.c<E, ?> r0 = r2.f37345a
            boolean r0 = r0.f37330y
            if (r0 == 0) goto Ld
            ci.g r0 = new ci.g
            r1 = 1
            r0.<init>(r1, r2)
            return r0
        Ld:
            java.io.NotSerializableException r2 = new java.io.NotSerializableException
            java.lang.String r0 = "The set cannot be serialized while it is being built."
            r2.<init>(r0)
            throw r2
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(E r1) {
            r0 = this;
            ci.c<E, ?> r0 = r0.f37345a
            int r0 = r0.a(r1)
            if (r0 < 0) goto La
            r0 = 1
            return r0
        La:
            r0 = 0
            return r0
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean addAll(java.util.Collection<? extends E> r2) {
            r1 = this;
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.l.g(r2, r0)
            ci.c<E, ?> r0 = r1.f37345a
            r0.c()
            boolean r1 = super.addAll(r2)
            return r1
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
            r0 = this;
            ci.c<E, ?> r0 = r0.f37345a
            r0.clear()
            return
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(java.lang.Object r1) {
            r0 = this;
            ci.c<E, ?> r0 = r0.f37345a
            boolean r0 = r0.containsKey(r1)
            return r0
    }

    @Override // p042bi.AbstractC3145i
    public final int d() {
            r0 = this;
            ci.c<E, ?> r0 = r0.f37345a
            int r0 = r0.f37327j
            return r0
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
            r0 = this;
            ci.c<E, ?> r0 = r0.f37345a
            boolean r0 = r0.isEmpty()
            return r0
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final java.util.Iterator<E> iterator() {
            r1 = this;
            ci.c<E, ?> r1 = r1.f37345a
            r1.getClass()
            ci.c$e r0 = new ci.c$e
            r0.<init>(r1)
            return r0
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(java.lang.Object r1) {
            r0 = this;
            ci.c<E, ?> r0 = r0.f37345a
            r0.c()
            int r1 = r0.j(r1)
            if (r1 >= 0) goto Ld
            r0 = 0
            return r0
        Ld:
            r0.o(r1)
            r0 = 1
            return r0
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean removeAll(java.util.Collection<?> r2) {
            r1 = this;
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.l.g(r2, r0)
            ci.c<E, ?> r0 = r1.f37345a
            r0.c()
            boolean r1 = super.removeAll(r2)
            return r1
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean retainAll(java.util.Collection<?> r2) {
            r1 = this;
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.l.g(r2, r0)
            ci.c<E, ?> r0 = r1.f37345a
            r0.c()
            boolean r1 = super.retainAll(r2)
            return r1
    }
}
