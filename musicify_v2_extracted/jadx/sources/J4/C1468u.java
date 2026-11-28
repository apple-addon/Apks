package J4;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.IBinder;
import android.os.SystemClock;
import android.text.TextUtils;
import java.util.Iterator;
import java.util.List;
import p509z3.BinderC7046i;
import p509z3.C7059w;

/* JADX INFO: renamed from: J4.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1468u<V> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f9018g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f9019h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String f9020i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final String f9021j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final String f9022k;
    public static final String l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9023a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f9024b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final V f9025c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f9026d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final A1.a f9027e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final t4 f9028f;

    static {
        int i10 = C3.d0.f1720a;
        f9018g = Integer.toString(0, 36);
        f9019h = Integer.toString(1, 36);
        f9020i = Integer.toString(2, 36);
        f9021j = Integer.toString(3, 36);
        f9022k = Integer.toString(4, 36);
        l = Integer.toString(5, 36);
    }

    public C1468u(int i10, long j10, A1.a aVar, t4 t4Var, V v9, int i11) {
        this.f9023a = i10;
        this.f9024b = j10;
        this.f9027e = aVar;
        this.f9028f = t4Var;
        this.f9025c = v9;
        this.f9026d = i11;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0041  */
    /* JADX WARN: Code duplicated, block: B:17:0x0046  */
    /* JADX WARN: Code duplicated, block: B:19:0x0049  */
    /* JADX WARN: Code duplicated, block: B:22:0x004d  */
    /* JADX WARN: Code duplicated, block: B:24:0x0053  */
    /* JADX WARN: Code duplicated, block: B:27:0x005a  */
    /* JADX WARN: Code duplicated, block: B:30:0x006b A[LOOP:0: B:28:0x0065->B:30:0x006b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:33:0x0083  */
    /* JADX WARN: Code duplicated, block: B:36:0x008a  */
    public static C1468u a(int i10, Bundle bundle) {
        t4 t4Var;
        t4 t4Var2;
        int i11;
        String str;
        Bundle bundle2;
        IBinder binder;
        Uf.E<Bundle> eA;
        Uf.E.a aVar;
        int i12 = bundle.getInt(f9018g, 0);
        long j10 = bundle.getLong(f9019h, SystemClock.elapsedRealtime());
        Bundle bundle3 = bundle.getBundle(f9020i);
        Object objB = null;
        A1.a aVarA = bundle3 == null ? null : A1.a.a(bundle3);
        Bundle bundle4 = bundle.getBundle(l);
        if (bundle4 == null) {
            if (i12 != 0) {
                t4Var2 = new t4(i12);
            } else {
                t4Var = null;
            }
            i11 = bundle.getInt(f9022k);
            if (i11 != 1) {
                str = f9021j;
                if (i11 != 2) {
                    bundle2 = bundle.getBundle(str);
                    if (bundle2 != null) {
                        objB = C7059w.b(i10, bundle2);
                    }
                } else if (i11 != 3) {
                    binder = bundle.getBinder(str);
                    if (binder != null) {
                        eA = BinderC7046i.a(binder);
                        Uf.E.b bVar = Uf.E.f22670b;
                        aVar = new Uf.E.a();
                        for (int i13 = 0; i13 < eA.size(); i13++) {
                            Bundle bundle5 = eA.get(i13);
                            bundle5.getClass();
                            aVar.c(C7059w.b(i10, bundle5));
                        }
                        objB = aVar.g();
                    }
                } else if (i11 != 4) {
                    throw new IllegalStateException();
                }
            }
            return new C1468u(i12, j10, aVarA, t4Var, objB, i11);
        }
        t4Var2 = t4.a(bundle4);
        t4Var = t4Var2;
        i11 = bundle.getInt(f9022k);
        if (i11 != 1) {
            str = f9021j;
            if (i11 != 2) {
                bundle2 = bundle.getBundle(str);
                if (bundle2 != null) {
                    objB = C7059w.b(i10, bundle2);
                }
            } else if (i11 != 3) {
                binder = bundle.getBinder(str);
                if (binder != null) {
                    eA = BinderC7046i.a(binder);
                    Uf.E.b bVar2 = Uf.E.f22670b;
                    aVar = new Uf.E.a();
                    while (i13 < eA.size()) {
                        Bundle bundle6 = eA.get(i13);
                        bundle6.getClass();
                        aVar.c(C7059w.b(i10, bundle6));
                    }
                    objB = aVar.g();
                }
            } else if (i11 != 4) {
                throw new IllegalStateException();
            }
        }
        return new C1468u(i12, j10, aVarA, t4Var, objB, i11);
    }

    @SuppressLint({"WrongConstant"})
    public static <V> C1468u<V> b(int i10) {
        t4 t4Var = new t4("no error message provided", i10, Bundle.EMPTY);
        return new C1468u<>(t4Var.f9015a, SystemClock.elapsedRealtime(), null, t4Var, null, 4);
    }

    public static C1468u<C7059w> c(C7059w c7059w, A1.a aVar) {
        e(c7059w);
        return new C1468u<>(0, SystemClock.elapsedRealtime(), aVar, null, c7059w, 2);
    }

    public static C1468u<Uf.E<C7059w>> d(List<C7059w> list, A1.a aVar) {
        Iterator<C7059w> it = list.iterator();
        while (it.hasNext()) {
            e(it.next());
        }
        return new C1468u<>(0, SystemClock.elapsedRealtime(), aVar, null, Uf.E.y(list), 3);
    }

    public static void e(C7059w c7059w) {
        F3.m.m("mediaId must not be empty", !TextUtils.isEmpty(c7059w.f86989a));
        p509z3.y yVar = c7059w.f86992d;
        F3.m.m("mediaMetadata must specify isBrowsable", yVar.f87185r != null);
        F3.m.m("mediaMetadata must specify isPlayable", yVar.f87186s != null);
    }
}
