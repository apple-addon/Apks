package p015ad;

import Kc.m;
import Kc.q;
import Kc.v;
import Oc.o;
import Tc.b;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.util.Log;
import com.bumptech.glide.e;
import com.bumptech.glide.g;
import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.Executor;
import p037bd.h;
import p103ed.l;
import p124fd.d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i<R> implements d, h {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final boolean f29020B = Log.isLoggable("GlideRequest", 2);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final RuntimeException f29021A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d.a f29022a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f29023b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f f29024c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f29025d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Context f29026e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final e f29027f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f29028g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Class<R> f29029h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final p015ad.a<?> f29030i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f29031j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f29032k;
    public final g l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final p037bd.i<R> f29033m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final ArrayList f29034n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final p059cd.a.C0452a f29035o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Executor f29036p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public v<R> f29037q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public m.d f29038r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public volatile m f29039s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public a f29040t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Drawable f29041u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Drawable f29042v;
    public Drawable w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f29043x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f29044y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f29045z;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        private static final /* synthetic */ a[] $VALUES;
        public static final a CLEARED;
        public static final a COMPLETE;
        public static final a FAILED;
        public static final a PENDING;
        public static final a RUNNING;
        public static final a WAITING_FOR_SIZE;

        static {
            a aVar = new a("PENDING", 0);
            PENDING = aVar;
            a aVar2 = new a("RUNNING", 1);
            RUNNING = aVar2;
            a aVar3 = new a("WAITING_FOR_SIZE", 2);
            WAITING_FOR_SIZE = aVar3;
            a aVar4 = new a("COMPLETE", 3);
            COMPLETE = aVar4;
            a aVar5 = new a("FAILED", 4);
            FAILED = aVar5;
            a aVar6 = new a("CLEARED", 5);
            CLEARED = aVar6;
            $VALUES = new a[]{aVar, aVar2, aVar3, aVar4, aVar5, aVar6};
        }

        public a() {
            throw null;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }
    }

    public i(Context context, e eVar, Object obj, Object obj2, Class cls, p015ad.a aVar, int i10, int i11, g gVar, p037bd.i iVar, f fVar, ArrayList arrayList, e eVar2, m mVar, Executor executor) {
        p059cd.a.C0452a c0452a = p059cd.a.f37201a;
        if (f29020B) {
            String.valueOf(hashCode());
        }
        this.f29022a = new d.a();
        this.f29023b = obj;
        this.f29026e = context;
        this.f29027f = eVar;
        this.f29028g = obj2;
        this.f29029h = cls;
        this.f29030i = aVar;
        this.f29031j = i10;
        this.f29032k = i11;
        this.l = gVar;
        this.f29033m = iVar;
        this.f29024c = fVar;
        this.f29034n = arrayList;
        this.f29025d = eVar2;
        this.f29039s = mVar;
        this.f29035o = c0452a;
        this.f29036p = executor;
        this.f29040t = a.PENDING;
        if (this.f29021A == null && eVar.f52374h.f52377a.containsKey(com.bumptech.glide.d.c.class)) {
            this.f29021A = new RuntimeException("Glide request origin trace");
        }
    }

    @Override // p015ad.d
    public final boolean a() {
        boolean z10;
        synchronized (this.f29023b) {
            z10 = this.f29040t == a.COMPLETE;
        }
        return z10;
    }

    @Override // p015ad.d
    public final boolean b() {
        boolean z10;
        synchronized (this.f29023b) {
            z10 = this.f29040t == a.COMPLETE;
        }
        return z10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v2 */
    @Override // p037bd.h
    public final void c(int i10, int i11) throws Throwable {
        ?? r10;
        int i12 = i10;
        this.f29022a.a();
        Object obj = this.f29023b;
        synchronized (obj) {
            try {
                try {
                    boolean z10 = f29020B;
                    if (z10) {
                        int i13 = p103ed.h.f57232a;
                        SystemClock.elapsedRealtimeNanos();
                    }
                    if (this.f29040t != a.WAITING_FOR_SIZE) {
                        return;
                    }
                    a aVar = a.RUNNING;
                    this.f29040t = aVar;
                    this.f29030i.getClass();
                    this.f29043x = i12 == Integer.MIN_VALUE ? i12 : Math.round(i12 * 1.0f);
                    this.f29044y = i11 == Integer.MIN_VALUE ? i11 : Math.round(1.0f * i11);
                    if (z10) {
                        int i14 = p103ed.h.f57232a;
                        SystemClock.elapsedRealtimeNanos();
                    }
                    m mVar = this.f29039s;
                    e eVar = this.f29027f;
                    Object obj2 = this.f29028g;
                    p015ad.a<?> aVar2 = this.f29030i;
                    this.f29038r = mVar.a(eVar, obj2, aVar2.f29003j, this.f29043x, this.f29044y, aVar2.f28988H, this.f29029h, this.l, aVar2.f28996b, aVar2.f29006y, aVar2.f29004k, aVar2.f28993U, aVar2.f29005x, aVar2.f29000f, aVar2.f28994V, aVar2.f28992T, this, this.f29036p);
                    if (this.f29040t != aVar) {
                        this.f29038r = null;
                    }
                    if (z10) {
                        int i15 = p103ed.h.f57232a;
                        SystemClock.elapsedRealtimeNanos();
                    }
                } catch (Throwable th2) {
                    th = th2;
                    r10 = obj;
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                r10 = i12;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [ad.e, java.lang.Object] */
    @Override // p015ad.d
    public final void clear() {
        synchronized (this.f29023b) {
            try {
                if (this.f29045z) {
                    throw new IllegalStateException("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
                }
                this.f29022a.a();
                a aVar = this.f29040t;
                a aVar2 = a.CLEARED;
                if (aVar == aVar2) {
                    return;
                }
                d();
                v<R> vVar = this.f29037q;
                if (vVar != null) {
                    this.f29037q = null;
                } else {
                    vVar = null;
                }
                ?? r10 = this.f29025d;
                if (r10 == 0 || r10.c(this)) {
                    this.f29033m.g(e());
                }
                this.f29040t = aVar2;
                if (vVar != null) {
                    this.f29039s.getClass();
                    m.e(vVar);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void d() {
        if (this.f29045z) {
            throw new IllegalStateException("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
        }
        this.f29022a.a();
        this.f29033m.e(this);
        m.d dVar = this.f29038r;
        if (dVar != null) {
            synchronized (m.this) {
                dVar.f10871a.h(dVar.f10872b);
            }
            this.f29038r = null;
        }
    }

    public final Drawable e() {
        if (this.f29042v == null) {
            this.f29030i.getClass();
            this.f29042v = null;
        }
        return this.f29042v;
    }

    @Override // p015ad.d
    public final boolean f() {
        boolean z10;
        synchronized (this.f29023b) {
            z10 = this.f29040t == a.CLEARED;
        }
        return z10;
    }

    @Override // p015ad.d
    public final boolean g(d dVar) {
        int i10;
        int i11;
        Object obj;
        Class<R> cls;
        p015ad.a<?> aVar;
        g gVar;
        int size;
        int i12;
        int i13;
        Object obj2;
        Class<R> cls2;
        p015ad.a<?> aVar2;
        g gVar2;
        int size2;
        boolean zA;
        boolean zL;
        if (dVar instanceof i) {
            synchronized (this.f29023b) {
                try {
                    i10 = this.f29031j;
                    i11 = this.f29032k;
                    obj = this.f29028g;
                    cls = this.f29029h;
                    aVar = this.f29030i;
                    gVar = this.l;
                    ArrayList arrayList = this.f29034n;
                    size = arrayList != null ? arrayList.size() : 0;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            i iVar = (i) dVar;
            synchronized (iVar.f29023b) {
                try {
                    i12 = iVar.f29031j;
                    i13 = iVar.f29032k;
                    obj2 = iVar.f29028g;
                    cls2 = iVar.f29029h;
                    aVar2 = iVar.f29030i;
                    gVar2 = iVar.l;
                    ArrayList arrayList2 = iVar.f29034n;
                    size2 = arrayList2 != null ? arrayList2.size() : 0;
                } catch (Throwable th3) {
                    throw th3;
                }
            }
            if (i10 == i12 && i11 == i13) {
                char[] cArr = l.f57242a;
                if (obj == null) {
                    zA = obj2 == null;
                } else {
                    zA = obj instanceof o ? ((o) obj).a() : obj.equals(obj2);
                }
                if (zA && cls.equals(cls2)) {
                    if (aVar == null) {
                        zL = aVar2 == null;
                    } else {
                        zL = aVar.l(aVar2);
                    }
                    if (zL && gVar == gVar2 && size == size2) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [ad.e, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v0, types: [ad.e, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v0, types: [ad.e, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v2, types: [ad.e, java.lang.Object] */
    public final void h(q qVar, int i10) {
        int i11;
        this.f29022a.a();
        synchronized (this.f29023b) {
            try {
                qVar.getClass();
                int i12 = this.f29027f.f52375i;
                if (i12 <= i10) {
                    Objects.toString(this.f29028g);
                    if (i12 <= 4) {
                        ArrayList arrayList = new ArrayList();
                        q.a(qVar, arrayList);
                        int size = arrayList.size();
                        int i13 = 0;
                        while (i13 < size) {
                            int i14 = i13 + 1;
                            i13 = i14;
                        }
                    }
                }
                Drawable drawableE = null;
                this.f29038r = null;
                this.f29040t = a.FAILED;
                ?? r10 = this.f29025d;
                if (r10 != 0) {
                    r10.e(this);
                }
                boolean z10 = true;
                this.f29045z = true;
                try {
                    ArrayList<g> arrayList2 = this.f29034n;
                    if (arrayList2 != null) {
                        for (g gVar : arrayList2) {
                            Object obj = this.f29028g;
                            p037bd.i<R> iVar = this.f29033m;
                            ?? r11 = this.f29025d;
                            if (r11 != 0) {
                                r11.getRoot().b();
                            }
                            gVar.j(qVar, obj, iVar);
                        }
                    }
                    f fVar = this.f29024c;
                    if (fVar != null) {
                        Object obj2 = this.f29028g;
                        p037bd.i<R> iVar2 = this.f29033m;
                        ?? r12 = this.f29025d;
                        if (r12 != 0) {
                            r12.getRoot().b();
                        }
                        fVar.j(qVar, obj2, iVar2);
                    }
                    ?? r13 = this.f29025d;
                    if (r13 != 0 && !r13.i(this)) {
                        z10 = false;
                    }
                    if (z10) {
                        if (this.f29028g == null) {
                            if (this.w == null) {
                                this.f29030i.getClass();
                                this.w = null;
                            }
                            drawableE = this.w;
                        }
                        if (drawableE == null) {
                            if (this.f29041u == null) {
                                p015ad.a<?> aVar = this.f29030i;
                                Drawable drawable = aVar.f28998d;
                                this.f29041u = drawable;
                                if (drawable == null && (i11 = aVar.f28999e) > 0) {
                                    Resources.Theme theme = aVar.f28990M;
                                    Context context = this.f29026e;
                                    if (theme == null) {
                                        theme = context.getTheme();
                                    }
                                    this.f29041u = b.a(context, context, i11, theme);
                                }
                            }
                            drawableE = this.f29041u;
                        }
                        if (drawableE == null) {
                            drawableE = e();
                        }
                        this.f29033m.i(drawableE);
                    }
                    this.f29045z = false;
                } catch (Throwable th2) {
                    this.f29045z = false;
                    throw th2;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [ad.e, java.lang.Object] */
    public final void i(v<?> vVar, Ic.a aVar, boolean z10) {
        this.f29022a.a();
        v<?> vVar2 = null;
        try {
            synchronized (this.f29023b) {
                try {
                    this.f29038r = null;
                    if (vVar == null) {
                        h(new q("Expected to receive a Resource<R> with an object of " + this.f29029h + " inside, but instead got null."), 5);
                        return;
                    }
                    Object obj = vVar.get();
                    try {
                        if (obj == null || !this.f29029h.isAssignableFrom(obj.getClass())) {
                            this.f29037q = null;
                            StringBuilder sb2 = new StringBuilder("Expected to receive an object of ");
                            sb2.append(this.f29029h);
                            sb2.append(" but instead got ");
                            sb2.append(obj != null ? obj.getClass() : "");
                            sb2.append("{");
                            sb2.append(obj);
                            sb2.append("} inside Resource{");
                            sb2.append(vVar);
                            sb2.append("}.");
                            sb2.append(obj != null ? "" : " To indicate failure return a null Resource object, rather than a Resource object containing null data.");
                            h(new q(sb2.toString()), 5);
                        } else {
                            ?? r10 = this.f29025d;
                            if (r10 == 0 || r10.d(this)) {
                                k(vVar, obj, aVar, z10);
                                return;
                            } else {
                                this.f29037q = null;
                                this.f29040t = a.COMPLETE;
                            }
                        }
                        this.f29039s.getClass();
                        m.e(vVar);
                    } catch (Throwable th2) {
                        vVar2 = vVar;
                        th = th2;
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            }
        } catch (Throwable th4) {
            if (vVar2 != null) {
                this.f29039s.getClass();
                m.e(vVar2);
            }
            throw th4;
        }
    }

    @Override // p015ad.d
    public final boolean isRunning() {
        boolean z10;
        synchronized (this.f29023b) {
            try {
                a aVar = this.f29040t;
                z10 = aVar == a.RUNNING || aVar == a.WAITING_FOR_SIZE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z10;
    }

    /* JADX WARN: Type inference failed for: r1v10, types: [ad.e, java.lang.Object] */
    @Override // p015ad.d
    public final void j() {
        synchronized (this.f29023b) {
            try {
                if (this.f29045z) {
                    throw new IllegalStateException("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
                }
                this.f29022a.a();
                int i10 = p103ed.h.f57232a;
                SystemClock.elapsedRealtimeNanos();
                if (this.f29028g == null) {
                    if (l.i(this.f29031j, this.f29032k)) {
                        this.f29043x = this.f29031j;
                        this.f29044y = this.f29032k;
                    }
                    if (this.w == null) {
                        this.f29030i.getClass();
                        this.w = null;
                    }
                    h(new q("Received null model"), this.w == null ? 5 : 3);
                    return;
                }
                a aVar = this.f29040t;
                if (aVar == a.RUNNING) {
                    throw new IllegalArgumentException("Cannot restart a running request");
                }
                if (aVar == a.COMPLETE) {
                    i(this.f29037q, Ic.a.MEMORY_CACHE, false);
                    return;
                }
                ArrayList<g> arrayList = this.f29034n;
                if (arrayList != null) {
                    for (g gVar : arrayList) {
                        if (gVar instanceof c) {
                            ((c) gVar).getClass();
                        }
                    }
                }
                a aVar2 = a.WAITING_FOR_SIZE;
                this.f29040t = aVar2;
                if (l.i(this.f29031j, this.f29032k)) {
                    c(this.f29031j, this.f29032k);
                } else {
                    this.f29033m.h(this);
                }
                a aVar3 = this.f29040t;
                if (aVar3 == a.RUNNING || aVar3 == aVar2) {
                    ?? r10 = this.f29025d;
                    if (r10 == 0 || r10.i(this)) {
                        this.f29033m.f(e());
                    }
                }
                if (f29020B) {
                    SystemClock.elapsedRealtimeNanos();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r9v1, types: [ad.e, java.lang.Object] */
    public final void k(v<R> vVar, R r10, Ic.a aVar, boolean z10) {
        boolean zA;
        ?? r11 = this.f29025d;
        boolean z11 = r11 == 0 || !r11.getRoot().b();
        this.f29040t = a.COMPLETE;
        this.f29037q = vVar;
        int i10 = this.f29027f.f52375i;
        Object obj = this.f29028g;
        if (i10 <= 3) {
            Objects.toString(aVar);
            Objects.toString(obj);
            int i11 = p103ed.h.f57232a;
            SystemClock.elapsedRealtimeNanos();
        }
        if (r11 != 0) {
            r11.h(this);
        }
        this.f29045z = true;
        try {
            ArrayList<g> arrayList = this.f29034n;
            if (arrayList != null) {
                zA = false;
                for (g gVar : arrayList) {
                    gVar.c(r10, obj, aVar, z11);
                    if (gVar instanceof c) {
                        zA |= ((c) gVar).a();
                    }
                }
            } else {
                zA = false;
            }
            f fVar = this.f29024c;
            if (fVar != null) {
                fVar.c(r10, obj, aVar, z11);
            }
            if (!zA) {
                this.f29035o.getClass();
                this.f29033m.d(r10);
            }
        } finally {
            this.f29045z = false;
        }
    }

    @Override // p015ad.d
    public final void pause() {
        synchronized (this.f29023b) {
            try {
                if (isRunning()) {
                    clear();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final String toString() {
        Object obj;
        Class<R> cls;
        synchronized (this.f29023b) {
            obj = this.f29028g;
            cls = this.f29029h;
        }
        return super.toString() + "[model=" + obj + ", transcodeClass=" + cls + "]";
    }
}
