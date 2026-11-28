package p506z0;

import java.util.ArrayList;
import java.util.Iterator;
import p020ai.h;
import p328pi.a;
import p426uj.AbstractC6315g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class B1 implements Iterator<Object>, a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l1 f85850a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f85851b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C6954a0 f85852c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AbstractC6315g f85853d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f85854e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f85855f;

    public B1(l1 l1Var, int i10, C6954a0 c6954a0, AbstractC6315g abstractC6315g) {
        this.f85850a = l1Var;
        this.f85851b = i10;
        this.f85852c = c6954a0;
        this.f85853d = abstractC6315g;
        this.f85854e = l1Var.f86074h;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        ArrayList<Object> arrayList = this.f85852c.f85996a;
        return arrayList != null && this.f85855f < arrayList.size();
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object obj;
        ArrayList<Object> arrayList = this.f85852c.f85996a;
        if (arrayList != null) {
            int i10 = this.f85855f;
            this.f85855f = i10 + 1;
            obj = arrayList.get(i10);
        } else {
            obj = null;
        }
        boolean z10 = obj instanceof C6953a;
        l1 l1Var = this.f85850a;
        if (z10) {
            return new m1(l1Var, ((C6953a) obj).f85995a, this.f85854e);
        }
        if (!(obj instanceof C6954a0)) {
            C7003v.b("Unexpected group information structure");
            throw new h();
        }
        return new C1(l1Var, this.f85851b, (C6954a0) obj, new C6958b1(this.f85853d, this.f85855f - 1));
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
