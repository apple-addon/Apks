package p634f5;

import ai.C8541r;
import bi.C10083v;
import ci.C10359b;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p035Bd.C0354c;
import p087E.C0911a;
import p108F.C1203c;
import p152H1.C1865a;
import p537Zj.C8352g;
import p537Zj.C8354i;
import p537Zj.C8355j;
import p790o5.InterfaceC21050a;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: f5.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18399h {

    /* JADX INFO: renamed from: a */
    public final int f59489a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC21222a<InterfaceC21050a> f59490b;

    /* JADX INFO: renamed from: c */
    public final ReentrantLock f59491c = new ReentrantLock();

    /* JADX INFO: renamed from: d */
    public int f59492d;

    /* JADX INFO: renamed from: e */
    public boolean f59493e;

    /* JADX INFO: renamed from: f */
    public final C18396e[] f59494f;

    /* JADX INFO: renamed from: g */
    public final C8354i f59495g;

    /* JADX INFO: renamed from: h */
    public final C1203c<C18396e> f59496h;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2, types: [E[], java.lang.Object[]] */
    public C18399h(int i10, InterfaceC21222a<? extends InterfaceC21050a> interfaceC21222a) {
        this.f59489a = i10;
        this.f59490b = interfaceC21222a;
        this.f59494f = new C18396e[i10];
        int i11 = C8355j.f29029a;
        this.f59495g = new C8354i(i10, 0);
        C1203c<C18396e> c1203c = new C1203c<>();
        if (i10 < 1) {
            C0911a.m1579l("capacity must be >= 1");
            throw null;
        }
        if (i10 > 1073741824) {
            C0911a.m1579l("capacity must be <= 2^30");
            throw null;
        }
        i10 = Integer.bitCount(i10) != 1 ? Integer.highestOneBit(i10 - 1) << 1 : i10;
        c1203c.f3604d = i10 - 1;
        c1203c.f3601a = new Object[i10];
        this.f59496h = c1203c;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public final Object m24560a(AbstractC18775c abstractC18775c) {
        C18398g c18398g;
        if (abstractC18775c instanceof C18398g) {
            c18398g = (C18398g) abstractC18775c;
            int i10 = c18398g.f59488d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c18398g.f59488d = i10 - Integer.MIN_VALUE;
            } else {
                c18398g = new C18398g(this, abstractC18775c);
            }
        } else {
            c18398g = new C18398g(this, abstractC18775c);
        }
        Object obj = c18398g.f59486b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c18398g.f59488d;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            c18398g.f59485a = this;
            c18398g.f59488d = 1;
            if (this.f59495g.m10878c(c18398g) == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = c18398g.f59485a;
            C8541r.m11034b(obj);
        }
        try {
            ReentrantLock reentrantLock = this.f59491c;
            C1203c<C18396e> c1203c = this.f59496h;
            reentrantLock.lock();
            try {
                if (this.f59493e) {
                    C1865a.m3099o(21, "Connection pool is closed");
                    throw null;
                }
                if (c1203c.f3602b == c1203c.f3603c && this.f59492d < this.f59489a) {
                    C18396e c18396e = new C18396e(this.f59490b.invoke());
                    int i12 = this.f59492d;
                    this.f59492d = i12 + 1;
                    this.f59494f[i12] = c18396e;
                    c1203c.m2100a(c18396e);
                }
                int i13 = c1203c.f3602b;
                if (i13 == c1203c.f3603c) {
                    throw new ArrayIndexOutOfBoundsException();
                }
                C18396e[] c18396eArr = c1203c.f3601a;
                C18396e c18396e2 = c18396eArr[i13];
                c18396eArr[i13] = null;
                c1203c.f3602b = (i13 + 1) & c1203c.f3604d;
                C18396e c18396e3 = c18396e2;
                reentrantLock.unlock();
                return c18396e3;
            } catch (Throwable th2) {
                reentrantLock.unlock();
                throw th2;
            }
        } catch (Throwable th3) {
            this.f59495g.release();
            throw th3;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m24561b() {
        ReentrantLock reentrantLock = this.f59491c;
        reentrantLock.lock();
        try {
            this.f59493e = true;
            for (C18396e c18396e : this.f59494f) {
                if (c18396e != null) {
                    c18396e.close();
                }
            }
            Unit unit = Unit.f64582a;
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m24562c(StringBuilder sb2) {
        C1203c<C18396e> c1203c = this.f59496h;
        ReentrantLock reentrantLock = this.f59491c;
        reentrantLock.lock();
        try {
            C10359b c10359bM565i = C0354c.m565i();
            int i10 = (c1203c.f3603c - c1203c.f3602b) & c1203c.f3604d;
            for (int i11 = 0; i11 < i10; i11++) {
                if (i11 >= 0) {
                    int i12 = c1203c.f3603c;
                    int i13 = c1203c.f3602b;
                    int i14 = c1203c.f3604d;
                    if (i11 < ((i12 - i13) & i14)) {
                        C18396e c18396e = c1203c.f3601a[(i13 + i11) & i14];
                        C19981l.m26522d(c18396e);
                        c10359bM565i.add(c18396e);
                    }
                }
                throw new ArrayIndexOutOfBoundsException();
            }
            C10359b c10359bM560d = C0354c.m560d(c10359bM565i);
            sb2.append('\t' + toString() + " (");
            sb2.append("capacity=" + this.f59489a + ", ");
            StringBuilder sb3 = new StringBuilder();
            sb3.append("permits=");
            C8354i c8354i = this.f59495g;
            c8354i.getClass();
            sb3.append(Math.max(C8352g.f29024g.get(c8354i), 0));
            sb3.append(", ");
            sb2.append(sb3.toString());
            sb2.append("queue=(size=" + c10359bM560d.mo1339d() + ")[" + C10083v.m14454j0(c10359bM560d, null, null, null, null, 63) + "], ");
            sb2.append(")");
            sb2.append('\n');
            C18396e[] c18396eArr = this.f59494f;
            int length = c18396eArr.length;
            int i15 = 0;
            for (int i16 = 0; i16 < length; i16++) {
                C18396e c18396e2 = c18396eArr[i16];
                i15++;
                StringBuilder sb4 = new StringBuilder();
                sb4.append("\t\t[");
                sb4.append(i15);
                sb4.append("] - ");
                sb4.append(c18396e2 != null ? c18396e2.f59471a.toString() : null);
                sb2.append(sb4.toString());
                sb2.append('\n');
                if (c18396e2 != null) {
                    c18396e2.m24559c(sb2);
                }
            }
            Unit unit = Unit.f64582a;
            reentrantLock.unlock();
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m24563d(C18396e c18396e) {
        ReentrantLock reentrantLock = this.f59491c;
        reentrantLock.lock();
        try {
            this.f59496h.m2100a(c18396e);
            Unit unit = Unit.f64582a;
            reentrantLock.unlock();
            this.f59495g.release();
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }
}
