package ad;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.util.Log;
import bd.InterfaceC9949h;
import bd.InterfaceC9950i;
import cd.C10284a;
import com.bumptech.glide.C16268d;
import com.bumptech.glide.C16269e;
import com.bumptech.glide.EnumC16271g;
import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.Executor;
import p183Ic.EnumC2356a;
import p225Kc.C3272m;
import p225Kc.C3276q;
import p225Kc.InterfaceC3281v;
import p306Oc.InterfaceC4458o;
import p410Tc.C6441b;
import p622ed.C18275h;
import p622ed.C18279l;
import p642fd.AbstractC18458d;

/* JADX INFO: renamed from: ad.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8489i<R> implements InterfaceC8484d, InterfaceC9949h {

    /* JADX INFO: renamed from: B */
    public static final boolean f29432B = Log.isLoggable("GlideRequest", 2);

    /* JADX INFO: renamed from: A */
    public final RuntimeException f29433A;

    /* JADX INFO: renamed from: a */
    public final AbstractC18458d.a f29434a;

    /* JADX INFO: renamed from: b */
    public final Object f29435b;

    /* JADX INFO: renamed from: c */
    public final FutureC8486f f29436c;

    /* JADX INFO: renamed from: d */
    public final Object f29437d;

    /* JADX INFO: renamed from: e */
    public final Context f29438e;

    /* JADX INFO: renamed from: f */
    public final C16269e f29439f;

    /* JADX INFO: renamed from: g */
    public final Object f29440g;

    /* JADX INFO: renamed from: h */
    public final Class<R> f29441h;

    /* JADX INFO: renamed from: i */
    public final AbstractC8481a<?> f29442i;

    /* JADX INFO: renamed from: j */
    public final int f29443j;

    /* JADX INFO: renamed from: k */
    public final int f29444k;

    /* JADX INFO: renamed from: l */
    public final EnumC16271g f29445l;

    /* JADX INFO: renamed from: m */
    public final InterfaceC9950i<R> f29446m;

    /* JADX INFO: renamed from: n */
    public final ArrayList f29447n;

    /* JADX INFO: renamed from: o */
    public final C10284a.a f29448o;

    /* JADX INFO: renamed from: p */
    public final Executor f29449p;

    /* JADX INFO: renamed from: q */
    public InterfaceC3281v<R> f29450q;

    /* JADX INFO: renamed from: r */
    public C3272m.d f29451r;

    /* JADX INFO: renamed from: s */
    public volatile C3272m f29452s;

    /* JADX INFO: renamed from: t */
    public a f29453t;

    /* JADX INFO: renamed from: u */
    public Drawable f29454u;

    /* JADX INFO: renamed from: v */
    public Drawable f29455v;

    /* JADX INFO: renamed from: w */
    public Drawable f29456w;

    /* JADX INFO: renamed from: x */
    public int f29457x;

    /* JADX INFO: renamed from: y */
    public int f29458y;

    /* JADX INFO: renamed from: z */
    public boolean f29459z;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: ad.i$a */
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

    public C8489i(Context context, C16269e c16269e, Object obj, Object obj2, Class cls, AbstractC8481a abstractC8481a, int i10, int i11, EnumC16271g enumC16271g, InterfaceC9950i interfaceC9950i, FutureC8486f futureC8486f, ArrayList arrayList, InterfaceC8485e interfaceC8485e, C3272m c3272m, Executor executor) {
        C10284a.a aVar = C10284a.f37780a;
        if (f29432B) {
            String.valueOf(hashCode());
        }
        this.f29434a = new AbstractC18458d.a();
        this.f29435b = obj;
        this.f29438e = context;
        this.f29439f = c16269e;
        this.f29440g = obj2;
        this.f29441h = cls;
        this.f29442i = abstractC8481a;
        this.f29443j = i10;
        this.f29444k = i11;
        this.f29445l = enumC16271g;
        this.f29446m = interfaceC9950i;
        this.f29436c = futureC8486f;
        this.f29447n = arrayList;
        this.f29437d = interfaceC8485e;
        this.f29452s = c3272m;
        this.f29448o = aVar;
        this.f29449p = executor;
        this.f29453t = a.PENDING;
        if (this.f29433A == null && c16269e.f53789h.f53792a.containsKey(C16268d.c.class)) {
            this.f29433A = new RuntimeException("Glide request origin trace");
        }
    }

    @Override // ad.InterfaceC8484d
    /* JADX INFO: renamed from: a */
    public final boolean mo10984a() {
        boolean z10;
        synchronized (this.f29435b) {
            z10 = this.f29453t == a.COMPLETE;
        }
        return z10;
    }

    @Override // ad.InterfaceC8484d
    /* JADX INFO: renamed from: b */
    public final boolean mo10985b() {
        boolean z10;
        synchronized (this.f29435b) {
            z10 = this.f29453t == a.COMPLETE;
        }
        return z10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v2 */
    @Override // bd.InterfaceC9949h
    /* JADX INFO: renamed from: c */
    public final void mo11004c(int i10, int i11) throws Throwable {
        ?? r10;
        int i12 = i10;
        this.f29434a.m24596a();
        Object obj = this.f29435b;
        synchronized (obj) {
            try {
                try {
                    boolean z10 = f29432B;
                    if (z10) {
                        int i13 = C18275h.f58749a;
                        SystemClock.elapsedRealtimeNanos();
                    }
                    if (this.f29453t != a.WAITING_FOR_SIZE) {
                        return;
                    }
                    a aVar = a.RUNNING;
                    this.f29453t = aVar;
                    this.f29442i.getClass();
                    this.f29457x = i12 == Integer.MIN_VALUE ? i12 : Math.round(i12 * 1.0f);
                    this.f29458y = i11 == Integer.MIN_VALUE ? i11 : Math.round(1.0f * i11);
                    if (z10) {
                        int i14 = C18275h.f58749a;
                        SystemClock.elapsedRealtimeNanos();
                    }
                    C3272m c3272m = this.f29452s;
                    C16269e c16269e = this.f29439f;
                    Object obj2 = this.f29440g;
                    AbstractC8481a<?> abstractC8481a = this.f29442i;
                    this.f29451r = c3272m.m5147a(c16269e, obj2, abstractC8481a.f29414j, this.f29457x, this.f29458y, abstractC8481a.f29399H, this.f29441h, this.f29445l, abstractC8481a.f29407b, abstractC8481a.f29418y, abstractC8481a.f29415k, abstractC8481a.f29404U, abstractC8481a.f29417x, abstractC8481a.f29411f, abstractC8481a.f29405V, abstractC8481a.f29403T, this, this.f29449p);
                    if (this.f29453t != aVar) {
                        this.f29451r = null;
                    }
                    if (z10) {
                        int i15 = C18275h.f58749a;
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
    @Override // ad.InterfaceC8484d
    public final void clear() {
        synchronized (this.f29435b) {
            try {
                if (this.f29459z) {
                    throw new IllegalStateException("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
                }
                this.f29434a.m24596a();
                a aVar = this.f29453t;
                a aVar2 = a.CLEARED;
                if (aVar == aVar2) {
                    return;
                }
                m11005d();
                InterfaceC3281v<R> interfaceC3281v = this.f29450q;
                if (interfaceC3281v != null) {
                    this.f29450q = null;
                } else {
                    interfaceC3281v = null;
                }
                ?? r10 = this.f29437d;
                if (r10 == 0 || r10.mo10986c(this)) {
                    this.f29446m.mo9652g(m11006e());
                }
                this.f29453t = aVar2;
                if (interfaceC3281v != null) {
                    this.f29452s.getClass();
                    C3272m.m5146e(interfaceC3281v);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m11005d() {
        if (this.f29459z) {
            throw new IllegalStateException("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
        }
        this.f29434a.m24596a();
        this.f29446m.mo10998e(this);
        C3272m.d dVar = this.f29451r;
        if (dVar != null) {
            synchronized (C3272m.this) {
                dVar.f10995a.m5160h(dVar.f10996b);
            }
            this.f29451r = null;
        }
    }

    /* JADX INFO: renamed from: e */
    public final Drawable m11006e() {
        if (this.f29455v == null) {
            this.f29442i.getClass();
            this.f29455v = null;
        }
        return this.f29455v;
    }

    @Override // ad.InterfaceC8484d
    /* JADX INFO: renamed from: f */
    public final boolean mo10989f() {
        boolean z10;
        synchronized (this.f29435b) {
            z10 = this.f29453t == a.CLEARED;
        }
        return z10;
    }

    @Override // ad.InterfaceC8484d
    /* JADX INFO: renamed from: g */
    public final boolean mo10990g(InterfaceC8484d interfaceC8484d) {
        int i10;
        int i11;
        Object obj;
        Class<R> cls;
        AbstractC8481a<?> abstractC8481a;
        EnumC16271g enumC16271g;
        int size;
        int i12;
        int i13;
        Object obj2;
        Class<R> cls2;
        AbstractC8481a<?> abstractC8481a2;
        EnumC16271g enumC16271g2;
        int size2;
        boolean zM6788a;
        boolean zM10980l;
        if (interfaceC8484d instanceof C8489i) {
            synchronized (this.f29435b) {
                try {
                    i10 = this.f29443j;
                    i11 = this.f29444k;
                    obj = this.f29440g;
                    cls = this.f29441h;
                    abstractC8481a = this.f29442i;
                    enumC16271g = this.f29445l;
                    ArrayList arrayList = this.f29447n;
                    size = arrayList != null ? arrayList.size() : 0;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            C8489i c8489i = (C8489i) interfaceC8484d;
            synchronized (c8489i.f29435b) {
                try {
                    i12 = c8489i.f29443j;
                    i13 = c8489i.f29444k;
                    obj2 = c8489i.f29440g;
                    cls2 = c8489i.f29441h;
                    abstractC8481a2 = c8489i.f29442i;
                    enumC16271g2 = c8489i.f29445l;
                    ArrayList arrayList2 = c8489i.f29447n;
                    size2 = arrayList2 != null ? arrayList2.size() : 0;
                } catch (Throwable th3) {
                    throw th3;
                }
            }
            if (i10 == i12 && i11 == i13) {
                char[] cArr = C18279l.f58759a;
                if (obj == null) {
                    zM6788a = obj2 == null;
                } else {
                    zM6788a = obj instanceof InterfaceC4458o ? ((InterfaceC4458o) obj).m6788a() : obj.equals(obj2);
                }
                if (zM6788a && cls.equals(cls2)) {
                    if (abstractC8481a == null) {
                        zM10980l = abstractC8481a2 == null;
                    } else {
                        zM10980l = abstractC8481a.m10980l(abstractC8481a2);
                    }
                    if (zM10980l && enumC16271g == enumC16271g2 && size == size2) {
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
    /* JADX INFO: renamed from: h */
    public final void m11007h(C3276q c3276q, int i10) {
        int i11;
        this.f29434a.m24596a();
        synchronized (this.f29435b) {
            try {
                c3276q.getClass();
                int i12 = this.f29439f.f53790i;
                if (i12 <= i10) {
                    Objects.toString(this.f29440g);
                    if (i12 <= 4) {
                        ArrayList arrayList = new ArrayList();
                        C3276q.m5165a(c3276q, arrayList);
                        int size = arrayList.size();
                        int i13 = 0;
                        while (i13 < size) {
                            int i14 = i13 + 1;
                            i13 = i14;
                        }
                    }
                }
                Drawable drawableM11006e = null;
                this.f29451r = null;
                this.f29453t = a.FAILED;
                ?? r10 = this.f29437d;
                if (r10 != 0) {
                    r10.mo10988e(this);
                }
                boolean z10 = true;
                this.f29459z = true;
                try {
                    ArrayList<InterfaceC8487g> arrayList2 = this.f29447n;
                    if (arrayList2 != null) {
                        for (InterfaceC8487g interfaceC8487g : arrayList2) {
                            Object obj = this.f29440g;
                            InterfaceC9950i<R> interfaceC9950i = this.f29446m;
                            ?? r11 = this.f29437d;
                            if (r11 != 0) {
                                r11.getRoot().mo10985b();
                            }
                            interfaceC8487g.mo11002j(c3276q, obj, interfaceC9950i);
                        }
                    }
                    FutureC8486f futureC8486f = this.f29436c;
                    if (futureC8486f != null) {
                        Object obj2 = this.f29440g;
                        InterfaceC9950i<R> interfaceC9950i2 = this.f29446m;
                        ?? r12 = this.f29437d;
                        if (r12 != 0) {
                            r12.getRoot().mo10985b();
                        }
                        futureC8486f.mo11002j(c3276q, obj2, interfaceC9950i2);
                    }
                    ?? r13 = this.f29437d;
                    if (r13 != 0 && !r13.mo10992i(this)) {
                        z10 = false;
                    }
                    if (z10) {
                        if (this.f29440g == null) {
                            if (this.f29456w == null) {
                                this.f29442i.getClass();
                                this.f29456w = null;
                            }
                            drawableM11006e = this.f29456w;
                        }
                        if (drawableM11006e == null) {
                            if (this.f29454u == null) {
                                AbstractC8481a<?> abstractC8481a = this.f29442i;
                                Drawable drawable = abstractC8481a.f29409d;
                                this.f29454u = drawable;
                                if (drawable == null && (i11 = abstractC8481a.f29410e) > 0) {
                                    Resources.Theme theme = abstractC8481a.f29401M;
                                    Context context = this.f29438e;
                                    if (theme == null) {
                                        theme = context.getTheme();
                                    }
                                    this.f29454u = C6441b.m8686a(context, context, i11, theme);
                                }
                            }
                            drawableM11006e = this.f29454u;
                        }
                        if (drawableM11006e == null) {
                            drawableM11006e = m11006e();
                        }
                        this.f29446m.mo11001i(drawableM11006e);
                    }
                    this.f29459z = false;
                } catch (Throwable th2) {
                    this.f29459z = false;
                    throw th2;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [ad.e, java.lang.Object] */
    /* JADX INFO: renamed from: i */
    public final void m11008i(InterfaceC3281v<?> interfaceC3281v, EnumC2356a enumC2356a, boolean z10) {
        this.f29434a.m24596a();
        InterfaceC3281v<?> interfaceC3281v2 = null;
        try {
            synchronized (this.f29435b) {
                try {
                    this.f29451r = null;
                    if (interfaceC3281v == null) {
                        m11007h(new C3276q("Expected to receive a Resource<R> with an object of " + this.f29441h + " inside, but instead got null."), 5);
                        return;
                    }
                    Object obj = interfaceC3281v.get();
                    try {
                        if (obj == null || !this.f29441h.isAssignableFrom(obj.getClass())) {
                            this.f29450q = null;
                            StringBuilder sb2 = new StringBuilder("Expected to receive an object of ");
                            sb2.append(this.f29441h);
                            sb2.append(" but instead got ");
                            sb2.append(obj != null ? obj.getClass() : "");
                            sb2.append("{");
                            sb2.append(obj);
                            sb2.append("} inside Resource{");
                            sb2.append(interfaceC3281v);
                            sb2.append("}.");
                            sb2.append(obj != null ? "" : " To indicate failure return a null Resource object, rather than a Resource object containing null data.");
                            m11007h(new C3276q(sb2.toString()), 5);
                        } else {
                            ?? r10 = this.f29437d;
                            if (r10 == 0 || r10.mo10987d(this)) {
                                m11009k(interfaceC3281v, obj, enumC2356a, z10);
                                return;
                            } else {
                                this.f29450q = null;
                                this.f29453t = a.COMPLETE;
                            }
                        }
                        this.f29452s.getClass();
                        C3272m.m5146e(interfaceC3281v);
                    } catch (Throwable th2) {
                        interfaceC3281v2 = interfaceC3281v;
                        th = th2;
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            }
        } catch (Throwable th4) {
            if (interfaceC3281v2 != null) {
                this.f29452s.getClass();
                C3272m.m5146e(interfaceC3281v2);
            }
            throw th4;
        }
    }

    @Override // ad.InterfaceC8484d
    public final boolean isRunning() {
        boolean z10;
        synchronized (this.f29435b) {
            try {
                a aVar = this.f29453t;
                z10 = aVar == a.RUNNING || aVar == a.WAITING_FOR_SIZE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z10;
    }

    /* JADX WARN: Type inference failed for: r1v10, types: [ad.e, java.lang.Object] */
    @Override // ad.InterfaceC8484d
    /* JADX INFO: renamed from: j */
    public final void mo10993j() {
        synchronized (this.f29435b) {
            try {
                if (this.f29459z) {
                    throw new IllegalStateException("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
                }
                this.f29434a.m24596a();
                int i10 = C18275h.f58749a;
                SystemClock.elapsedRealtimeNanos();
                if (this.f29440g == null) {
                    if (C18279l.m24296i(this.f29443j, this.f29444k)) {
                        this.f29457x = this.f29443j;
                        this.f29458y = this.f29444k;
                    }
                    if (this.f29456w == null) {
                        this.f29442i.getClass();
                        this.f29456w = null;
                    }
                    m11007h(new C3276q("Received null model"), this.f29456w == null ? 5 : 3);
                    return;
                }
                a aVar = this.f29453t;
                if (aVar == a.RUNNING) {
                    throw new IllegalArgumentException("Cannot restart a running request");
                }
                if (aVar == a.COMPLETE) {
                    m11008i(this.f29450q, EnumC2356a.MEMORY_CACHE, false);
                    return;
                }
                ArrayList<InterfaceC8487g> arrayList = this.f29447n;
                if (arrayList != null) {
                    for (InterfaceC8487g interfaceC8487g : arrayList) {
                        if (interfaceC8487g instanceof AbstractC8483c) {
                            ((AbstractC8483c) interfaceC8487g).getClass();
                        }
                    }
                }
                a aVar2 = a.WAITING_FOR_SIZE;
                this.f29453t = aVar2;
                if (C18279l.m24296i(this.f29443j, this.f29444k)) {
                    mo11004c(this.f29443j, this.f29444k);
                } else {
                    this.f29446m.mo11000h(this);
                }
                a aVar3 = this.f29453t;
                if (aVar3 == a.RUNNING || aVar3 == aVar2) {
                    ?? r10 = this.f29437d;
                    if (r10 == 0 || r10.mo10992i(this)) {
                        this.f29446m.mo10999f(m11006e());
                    }
                }
                if (f29432B) {
                    SystemClock.elapsedRealtimeNanos();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r9v1, types: [ad.e, java.lang.Object] */
    /* JADX INFO: renamed from: k */
    public final void m11009k(InterfaceC3281v<R> interfaceC3281v, R r10, EnumC2356a enumC2356a, boolean z10) {
        boolean zM10994a;
        ?? r11 = this.f29437d;
        boolean z11 = r11 == 0 || !r11.getRoot().mo10985b();
        this.f29453t = a.COMPLETE;
        this.f29450q = interfaceC3281v;
        int i10 = this.f29439f.f53790i;
        Object obj = this.f29440g;
        if (i10 <= 3) {
            Objects.toString(enumC2356a);
            Objects.toString(obj);
            int i11 = C18275h.f58749a;
            SystemClock.elapsedRealtimeNanos();
        }
        if (r11 != 0) {
            r11.mo10991h(this);
        }
        this.f29459z = true;
        try {
            ArrayList<InterfaceC8487g> arrayList = this.f29447n;
            if (arrayList != null) {
                zM10994a = false;
                for (InterfaceC8487g interfaceC8487g : arrayList) {
                    interfaceC8487g.mo10997c(r10, obj, enumC2356a, z11);
                    if (interfaceC8487g instanceof AbstractC8483c) {
                        zM10994a |= ((AbstractC8483c) interfaceC8487g).m10994a();
                    }
                }
            } else {
                zM10994a = false;
            }
            FutureC8486f futureC8486f = this.f29436c;
            if (futureC8486f != null) {
                futureC8486f.mo10997c(r10, obj, enumC2356a, z11);
            }
            if (!zM10994a) {
                this.f29448o.getClass();
                this.f29446m.mo9651d(r10);
            }
        } finally {
            this.f29459z = false;
        }
    }

    @Override // ad.InterfaceC8484d
    public final void pause() {
        synchronized (this.f29435b) {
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
        synchronized (this.f29435b) {
            obj = this.f29440g;
            cls = this.f29441h;
        }
        return super.toString() + "[model=" + obj + ", transcodeClass=" + cls + "]";
    }
}
