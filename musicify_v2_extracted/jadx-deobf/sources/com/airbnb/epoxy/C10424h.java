package com.airbnb.epoxy;

import java.util.Iterator;
import java.util.NoSuchElementException;
import p108F.C1226u;

/* JADX INFO: renamed from: com.airbnb.epoxy.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C10424h implements Iterable<C10392J> {

    /* JADX INFO: renamed from: a */
    public final C1226u<C10392J> f38079a = new C1226u<>();

    /* JADX INFO: renamed from: com.airbnb.epoxy.h$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements Iterator<C10392J> {

        /* JADX INFO: renamed from: a */
        public int f38080a = 0;

        public a() {
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f38080a < C10424h.this.f38079a.m2131k();
        }

        @Override // java.util.Iterator
        public final C10392J next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            C1226u<C10392J> c1226u = C10424h.this.f38079a;
            int i10 = this.f38080a;
            this.f38080a = i10 + 1;
            return c1226u.m2132l(i10);
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.lang.Iterable
    public final Iterator<C10392J> iterator() {
        return new a();
    }
}
