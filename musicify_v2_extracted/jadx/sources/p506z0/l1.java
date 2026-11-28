package p506z0;

import F.B;
import F.C;
import N0.e;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.jvm.internal.l;
import p328pi.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class l1 implements e, Iterable<Object>, a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f86068b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f86070d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f86071e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f86073g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f86074h;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public HashMap<C6953a, C6954a0> f86076k;
    public B<C> l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f86067a = new int[0];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object[] f86069c = new Object[0];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f86072f = new Object();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ArrayList<C6953a> f86075j = new ArrayList<>();

    public final int d(C6953a c6953a) {
        if (this.f86073g) {
            C7003v.a("Use active SlotWriter to determine anchor location instead");
        }
        if (!c6953a.a()) {
            K0.a("Anchor refers to a group that was removed");
        }
        return c6953a.f85995a;
    }

    public final void e() {
        this.f86076k = new HashMap<>();
    }

    public final k1 f() {
        if (this.f86073g) {
            throw new IllegalStateException("Cannot read while a writer is pending");
        }
        this.f86071e++;
        return new k1(this);
    }

    public final o1 g() {
        if (this.f86073g) {
            C7003v.a("Cannot start a writer when another writer is pending");
        }
        if (this.f86071e > 0) {
            C7003v.a("Cannot start a writer when a reader is pending");
        }
        this.f86073g = true;
        this.f86074h++;
        return new o1(this);
    }

    @Override // java.lang.Iterable
    public final Iterator<Object> iterator() {
        return new Z(this, 0, this.f86068b);
    }

    public final boolean q(C6953a c6953a) {
        int iE;
        return c6953a.a() && (iE = n1.e(this.f86075j, c6953a.f85995a, this.f86068b)) >= 0 && l.c(this.f86075j.get(iE), c6953a);
    }

    public final C6954a0 s(int i10) {
        int i11;
        ArrayList<C6953a> arrayList;
        int iE;
        HashMap<C6953a, C6954a0> map = this.f86076k;
        if (map != null) {
            if (this.f86073g) {
                C7003v.a("use active SlotWriter to crate an anchor for location instead");
            }
            C6953a c6953a = (i10 < 0 || i10 >= (i11 = this.f86068b) || (iE = n1.e((arrayList = this.f86075j), i10, i11)) < 0) ? null : arrayList.get(iE);
            if (c6953a != null) {
                return map.get(c6953a);
            }
        }
        return null;
    }
}
