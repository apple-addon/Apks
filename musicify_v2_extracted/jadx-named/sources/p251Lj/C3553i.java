package p251Lj;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.C19968J;
import kotlin.jvm.internal.C19981l;
import p272Mj.C3769b;
import p819pi.InterfaceC21665a;

/* JADX INFO: renamed from: Lj.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3553i<K, V> implements Iterator<C3545a<V>>, InterfaceC21665a {

    /* JADX INFO: renamed from: a */
    public Object f11971a;

    /* JADX INFO: renamed from: b */
    public final C3548d<K, V> f11972b;

    /* JADX INFO: renamed from: c */
    public Object f11973c;

    /* JADX INFO: renamed from: d */
    public boolean f11974d;

    /* JADX INFO: renamed from: e */
    public int f11975e;

    /* JADX INFO: renamed from: f */
    public int f11976f;

    public C3553i(Object obj, C3548d<K, V> builder) {
        C19981l.m26525g(builder, "builder");
        this.f11971a = obj;
        this.f11972b = builder;
        this.f11973c = C3769b.f12745a;
        this.f11975e = builder.f11962d.f11408e;
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C3545a<V> next() {
        C3548d<K, V> c3548d = this.f11972b;
        if (c3548d.f11962d.f11408e != this.f11975e) {
            throw new ConcurrentModificationException();
        }
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        Object obj = this.f11971a;
        this.f11973c = obj;
        this.f11974d = true;
        this.f11976f++;
        C3545a<V> c3545a = c3548d.f11962d.get(obj);
        if (c3545a != null) {
            C3545a<V> c3545a2 = c3545a;
            this.f11971a = c3545a2.f11949c;
            return c3545a2;
        }
        throw new ConcurrentModificationException("Hash code of a key (" + this.f11971a + ") has changed after it was added to the persistent map.");
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f11976f < this.f11972b.mo1602c();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f11974d) {
            throw new IllegalStateException();
        }
        Object obj = this.f11973c;
        C3548d<K, V> c3548d = this.f11972b;
        C19968J.m26504b(c3548d).remove(obj);
        this.f11973c = null;
        this.f11974d = false;
        this.f11975e = c3548d.f11962d.f11408e;
        this.f11976f--;
    }
}
