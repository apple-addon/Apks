package com.airbnb.epoxy;

/* JADX INFO: renamed from: com.airbnb.epoxy.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3231h implements java.lang.Iterable<com.airbnb.epoxy.J> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final F.C1112u<com.airbnb.epoxy.J> f37491a;

    /* JADX INFO: renamed from: com.airbnb.epoxy.h$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements java.util.Iterator<com.airbnb.epoxy.J> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f37492a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.airbnb.epoxy.C3231h f37493b;

        public a(com.airbnb.epoxy.C3231h r1) {
                r0 = this;
                r0.<init>()
                r0.f37493b = r1
                r1 = 0
                r0.f37492a = r1
                return
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
                r1 = this;
                int r0 = r1.f37492a
                com.airbnb.epoxy.h r1 = r1.f37493b
                F.u<com.airbnb.epoxy.J> r1 = r1.f37491a
                int r1 = r1.k()
                if (r0 >= r1) goto Le
                r1 = 1
                return r1
            Le:
                r1 = 0
                return r1
        }

        @Override // java.util.Iterator
        public final com.airbnb.epoxy.J next() {
                r3 = this;
                boolean r0 = r3.hasNext()
                if (r0 == 0) goto L17
                com.airbnb.epoxy.h r0 = r3.f37493b
                F.u<com.airbnb.epoxy.J> r0 = r0.f37491a
                int r1 = r3.f37492a
                int r2 = r1 + 1
                r3.f37492a = r2
                java.lang.Object r3 = r0.l(r1)
                com.airbnb.epoxy.J r3 = (com.airbnb.epoxy.J) r3
                return r3
            L17:
                java.util.NoSuchElementException r3 = new java.util.NoSuchElementException
                r3.<init>()
                throw r3
        }

        @Override // java.util.Iterator
        public final void remove() {
                r0 = this;
                java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
                r0.<init>()
                throw r0
        }
    }

    public C3231h() {
            r1 = this;
            r1.<init>()
            F.u r0 = new F.u
            r0.<init>()
            r1.f37491a = r0
            return
    }

    @Override // java.lang.Iterable
    public final java.util.Iterator<com.airbnb.epoxy.J> iterator() {
            r1 = this;
            com.airbnb.epoxy.h$a r0 = new com.airbnb.epoxy.h$a
            r0.<init>(r1)
            return r0
    }
}
