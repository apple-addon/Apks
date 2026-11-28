package com.airbnb.epoxy;

import F.C1112u;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.airbnb.epoxy.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3231h implements Iterable<J> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C1112u<J> f37491a = new C1112u<>();

    /* JADX INFO: renamed from: com.airbnb.epoxy.h$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements Iterator<J> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f37492a = 0;

        public a() {
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f37492a < C3231h.this.f37491a.k();
        }

        @Override // java.util.Iterator
        public final J next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            C1112u<J> c1112u = C3231h.this.f37491a;
            int i10 = this.f37492a;
            this.f37492a = i10 + 1;
            return c1112u.l(i10);
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.lang.Iterable
    public final Iterator<J> iterator() {
        return new a();
    }
}
