package p634f5;

import ai.C8537n;
import ai.C8541r;
import android.database.SQLException;
import androidx.room.InterfaceC9463F;
import androidx.room.InterfaceC9464G;
import bi.C10073l;
import bi.C10080s;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p152H1.C1865a;
import p234L0.C3408a;
import p279N5.C3874b0;
import p615e5.C18241d;
import p790o5.InterfaceC21050a;
import p790o5.InterfaceC21052c;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: f5.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18400i implements InterfaceC9464G, InterfaceC18405n {

    /* JADX INFO: renamed from: a */
    public final C18396e f59497a;

    /* JADX INFO: renamed from: b */
    public final boolean f59498b;

    /* JADX INFO: renamed from: c */
    public final C10073l<c> f59499c = new C10073l<>();

    /* JADX INFO: renamed from: d */
    public final AtomicBoolean f59500d = new AtomicBoolean(false);

    /* JADX INFO: renamed from: f5.i$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a implements InterfaceC21052c {

        /* JADX INFO: renamed from: a */
        public final InterfaceC21052c f59501a;

        /* JADX INFO: renamed from: b */
        public final long f59502b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C18400i f59503c;

        public a(C18400i c18400i, InterfaceC21052c delegate) {
            C19981l.m26525g(delegate, "delegate");
            this.f59503c = c18400i;
            this.f59501a = delegate;
            this.f59502b = C18241d.m24254a();
        }

        @Override // p790o5.InterfaceC21052c
        /* JADX INFO: renamed from: A */
        public final void mo13837A(int i10, byte[] bArr) {
            if (this.f59503c.f59500d.get()) {
                C1865a.m3099o(21, "Statement is recycled");
                throw null;
            }
            if (this.f59502b == C18241d.m24254a()) {
                this.f59501a.mo13837A(i10, bArr);
            } else {
                C1865a.m3099o(21, "Attempted to use statement on a different thread");
                throw null;
            }
        }

        @Override // p790o5.InterfaceC21052c
        /* JADX INFO: renamed from: B */
        public final void mo13838B(int i10) {
            if (this.f59503c.f59500d.get()) {
                C1865a.m3099o(21, "Statement is recycled");
                throw null;
            }
            if (this.f59502b == C18241d.m24254a()) {
                this.f59501a.mo13838B(i10);
            } else {
                C1865a.m3099o(21, "Attempted to use statement on a different thread");
                throw null;
            }
        }

        @Override // p790o5.InterfaceC21052c
        /* JADX INFO: renamed from: H0 */
        public final boolean mo13839H0() {
            if (this.f59503c.f59500d.get()) {
                C1865a.m3099o(21, "Statement is recycled");
                throw null;
            }
            if (this.f59502b == C18241d.m24254a()) {
                return this.f59501a.mo13839H0();
            }
            C1865a.m3099o(21, "Attempted to use statement on a different thread");
            throw null;
        }

        @Override // p790o5.InterfaceC21052c
        /* JADX INFO: renamed from: J */
        public final void mo13840J(int i10, String value) {
            C19981l.m26525g(value, "value");
            if (this.f59503c.f59500d.get()) {
                C1865a.m3099o(21, "Statement is recycled");
                throw null;
            }
            if (this.f59502b == C18241d.m24254a()) {
                this.f59501a.mo13840J(i10, value);
            } else {
                C1865a.m3099o(21, "Attempted to use statement on a different thread");
                throw null;
            }
        }

        @Override // p790o5.InterfaceC21052c
        /* JADX INFO: renamed from: N */
        public final boolean mo13841N(int i10) {
            if (this.f59503c.f59500d.get()) {
                C1865a.m3099o(21, "Statement is recycled");
                throw null;
            }
            if (this.f59502b == C18241d.m24254a()) {
                return this.f59501a.mo13841N(i10);
            }
            C1865a.m3099o(21, "Attempted to use statement on a different thread");
            throw null;
        }

        @Override // p790o5.InterfaceC21052c
        /* JADX INFO: renamed from: R */
        public final int mo13842R() {
            if (this.f59503c.f59500d.get()) {
                C1865a.m3099o(21, "Statement is recycled");
                throw null;
            }
            if (this.f59502b == C18241d.m24254a()) {
                return this.f59501a.mo13842R();
            }
            C1865a.m3099o(21, "Attempted to use statement on a different thread");
            throw null;
        }

        @Override // java.lang.AutoCloseable
        public final void close() throws Exception {
            if (this.f59503c.f59500d.get()) {
                C1865a.m3099o(21, "Statement is recycled");
                throw null;
            }
            if (this.f59502b == C18241d.m24254a()) {
                this.f59501a.close();
            } else {
                C1865a.m3099o(21, "Attempted to use statement on a different thread");
                throw null;
            }
        }

        @Override // p790o5.InterfaceC21052c
        /* JADX INFO: renamed from: f */
        public final void mo13843f(int i10, double d10) {
            if (this.f59503c.f59500d.get()) {
                C1865a.m3099o(21, "Statement is recycled");
                throw null;
            }
            if (this.f59502b == C18241d.m24254a()) {
                this.f59501a.mo13843f(i10, d10);
            } else {
                C1865a.m3099o(21, "Attempted to use statement on a different thread");
                throw null;
            }
        }

        @Override // p790o5.InterfaceC21052c
        /* JADX INFO: renamed from: i0 */
        public final byte[] mo13844i0(int i10) {
            if (this.f59503c.f59500d.get()) {
                C1865a.m3099o(21, "Statement is recycled");
                throw null;
            }
            if (this.f59502b == C18241d.m24254a()) {
                return this.f59501a.mo13844i0(i10);
            }
            C1865a.m3099o(21, "Attempted to use statement on a different thread");
            throw null;
        }

        @Override // p790o5.InterfaceC21052c
        /* JADX INFO: renamed from: n0 */
        public final long mo13845n0(int i10) {
            if (this.f59503c.f59500d.get()) {
                C1865a.m3099o(21, "Statement is recycled");
                throw null;
            }
            if (this.f59502b == C18241d.m24254a()) {
                return this.f59501a.mo13845n0(i10);
            }
            C1865a.m3099o(21, "Attempted to use statement on a different thread");
            throw null;
        }

        @Override // p790o5.InterfaceC21052c
        public final void reset() {
            if (this.f59503c.f59500d.get()) {
                C1865a.m3099o(21, "Statement is recycled");
                throw null;
            }
            if (this.f59502b == C18241d.m24254a()) {
                this.f59501a.reset();
            } else {
                C1865a.m3099o(21, "Attempted to use statement on a different thread");
                throw null;
            }
        }

        @Override // p790o5.InterfaceC21052c
        /* JADX INFO: renamed from: s0 */
        public final String mo13847s0(int i10) {
            if (this.f59503c.f59500d.get()) {
                C1865a.m3099o(21, "Statement is recycled");
                throw null;
            }
            if (this.f59502b == C18241d.m24254a()) {
                return this.f59501a.mo13847s0(i10);
            }
            C1865a.m3099o(21, "Attempted to use statement on a different thread");
            throw null;
        }

        @Override // p790o5.InterfaceC21052c
        /* JADX INFO: renamed from: y */
        public final void mo13848y(int i10, long j10) {
            if (this.f59503c.f59500d.get()) {
                C1865a.m3099o(21, "Statement is recycled");
                throw null;
            }
            if (this.f59502b == C18241d.m24254a()) {
                this.f59501a.mo13848y(i10, j10);
            } else {
                C1865a.m3099o(21, "Attempted to use statement on a different thread");
                throw null;
            }
        }

        @Override // p790o5.InterfaceC21052c
        /* JADX INFO: renamed from: y0 */
        public final String mo13849y0(int i10) {
            if (this.f59503c.f59500d.get()) {
                C1865a.m3099o(21, "Statement is recycled");
                throw null;
            }
            if (this.f59502b == C18241d.m24254a()) {
                return this.f59501a.mo13849y0(i10);
            }
            C1865a.m3099o(21, "Attempted to use statement on a different thread");
            throw null;
        }
    }

    /* JADX INFO: renamed from: f5.i$b */
    /* JADX INFO: compiled from: MusicApp */
    public final class b<T> implements InterfaceC9463F<T>, InterfaceC18405n {
        public b() {
        }

        @Override // androidx.room.InterfaceC9500s
        /* JADX INFO: renamed from: c */
        public final Object mo13856c(String str, InterfaceC21233l interfaceC21233l, AbstractC18775c abstractC18775c) {
            return C18400i.this.mo13856c(str, interfaceC21233l, abstractC18775c);
        }

        @Override // p634f5.InterfaceC18405n
        /* JADX INFO: renamed from: d */
        public final InterfaceC21050a mo24564d() {
            return C18400i.this.f59497a;
        }
    }

    /* JADX INFO: renamed from: f5.i$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c {

        /* JADX INFO: renamed from: a */
        public final int f59505a;

        public c(int i10) {
            this.f59505a = i10;
        }
    }

    /* JADX INFO: renamed from: f5.i$d */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class d {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f59506a;

        static {
            int[] iArr = new int[InterfaceC9464G.a.values().length];
            try {
                iArr[InterfaceC9464G.a.DEFERRED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[InterfaceC9464G.a.IMMEDIATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[InterfaceC9464G.a.EXCLUSIVE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f59506a = iArr;
        }
    }

    public C18400i(C18396e c18396e, boolean z10) {
        this.f59497a = c18396e;
        this.f59498b = z10;
    }

    @Override // androidx.room.InterfaceC9464G
    /* JADX INFO: renamed from: a */
    public final Object mo13813a(InterfaceC9464G.a aVar, InterfaceC21237p interfaceC21237p, AbstractC18781i abstractC18781i) {
        if (this.f59500d.get()) {
            C1865a.m3099o(21, "Connection is recycled");
            throw null;
        }
        C18392a c18392a = (C18392a) abstractC18781i.getContext().get(C18392a.f59444b);
        if (c18392a != null && c18392a.f59445a == this) {
            return m24567g(aVar, interfaceC21237p, abstractC18781i);
        }
        C1865a.m3099o(21, "Attempted to use connection on a different coroutine");
        throw null;
    }

    @Override // androidx.room.InterfaceC9464G
    /* JADX INFO: renamed from: b */
    public final Object mo13814b(AbstractC18781i abstractC18781i) {
        if (this.f59500d.get()) {
            C1865a.m3099o(21, "Connection is recycled");
            throw null;
        }
        C18392a c18392a = (C18392a) abstractC18781i.getContext().get(C18392a.f59444b);
        if (c18392a != null && c18392a.f59445a == this) {
            return Boolean.valueOf(!this.f59499c.isEmpty());
        }
        C1865a.m3099o(21, "Attempted to use connection on a different coroutine");
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.room.InterfaceC9500s
    /* JADX INFO: renamed from: c */
    public final Object mo13856c(String str, InterfaceC21233l interfaceC21233l, AbstractC18775c abstractC18775c) {
        C18404m c18404m;
        C18396e c18396e;
        if (abstractC18775c instanceof C18404m) {
            c18404m = (C18404m) abstractC18775c;
            int i10 = c18404m.f59531g;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c18404m.f59531g = i10 - Integer.MIN_VALUE;
            } else {
                c18404m = new C18404m(this, abstractC18775c);
            }
        } else {
            c18404m = new C18404m(this, abstractC18775c);
        }
        Object obj = c18404m.f59529e;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c18404m.f59531g;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            if (this.f59500d.get()) {
                C1865a.m3099o(21, "Connection is recycled");
                throw null;
            }
            C18392a c18392a = (C18392a) c18404m.getContext().get(C18392a.f59444b);
            if (c18392a == null || c18392a.f59445a != this) {
                C1865a.m3099o(21, "Attempted to use connection on a different coroutine");
                throw null;
            }
            c18404m.f59525a = this;
            c18404m.f59526b = str;
            c18404m.f59527c = interfaceC21233l;
            c18396e = this.f59497a;
            c18404m.f59528d = c18396e;
            c18404m.f59531g = 1;
            if (c18396e.f59472b.mo10873a(c18404m) == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C18396e c18396e2 = c18404m.f59528d;
            interfaceC21233l = c18404m.f59527c;
            str = c18404m.f59526b;
            C18400i c18400i = c18404m.f59525a;
            C8541r.m11034b(obj);
            c18396e = c18396e2;
            this = c18400i;
        }
        try {
            a aVar = new a(this, this.f59497a.mo24558J0(str));
            try {
                Object objInvoke = interfaceC21233l.invoke(aVar);
                aVar.close();
                c18396e.mo10874b(null);
                return objInvoke;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    C3874b0.m5957b(aVar, th2);
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            c18396e.mo10874b(null);
            throw th4;
        }
    }

    @Override // p634f5.InterfaceC18405n
    /* JADX INFO: renamed from: d */
    public final InterfaceC21050a mo24564d() {
        return this.f59497a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX INFO: renamed from: e */
    public final Object m24565e(InterfaceC9464G.a aVar, AbstractC18775c abstractC18775c) {
        C18401j c18401j;
        C18396e c18396e;
        if (abstractC18775c instanceof C18401j) {
            c18401j = (C18401j) abstractC18775c;
            int i10 = c18401j.f59512f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c18401j.f59512f = i10 - Integer.MIN_VALUE;
            } else {
                c18401j = new C18401j(this, abstractC18775c);
            }
        } else {
            c18401j = new C18401j(this, abstractC18775c);
        }
        Object obj = c18401j.f59510d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c18401j.f59512f;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            c18401j.f59507a = this;
            c18401j.f59508b = aVar;
            c18396e = this.f59497a;
            c18401j.f59509c = c18396e;
            c18401j.f59512f = 1;
            if (c18396e.f59472b.mo10873a(c18401j) == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C18396e c18396e2 = c18401j.f59509c;
            aVar = c18401j.f59508b;
            C18400i c18400i = c18401j.f59507a;
            C8541r.m11034b(obj);
            c18396e = c18396e2;
            this = c18400i;
        }
        try {
            C10073l<c> c10073l = this.f59499c;
            int i12 = c10073l.f36811c;
            boolean zIsEmpty = c10073l.isEmpty();
            C18396e c18396e3 = this.f59497a;
            if (zIsEmpty) {
                int i13 = d.f59506a[aVar.ordinal()];
                if (i13 == 1) {
                    C1865a.m3094j("BEGIN DEFERRED TRANSACTION", c18396e3);
                } else if (i13 == 2) {
                    C1865a.m3094j("BEGIN IMMEDIATE TRANSACTION", c18396e3);
                } else {
                    if (i13 != 3) {
                        throw new C8537n();
                    }
                    C1865a.m3094j("BEGIN EXCLUSIVE TRANSACTION", c18396e3);
                }
            } else {
                C1865a.m3094j("SAVEPOINT '" + i12 + '\'', c18396e3);
            }
            c10073l.addLast(new c(i12));
            Unit unit = Unit.f64582a;
            c18396e.mo10874b(null);
            return unit;
        } catch (Throwable th2) {
            c18396e.mo10874b(null);
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX INFO: renamed from: f */
    public final Object m24566f(boolean z10, AbstractC18775c abstractC18775c) {
        C18402k c18402k;
        C18396e c18396e;
        if (abstractC18775c instanceof C18402k) {
            c18402k = (C18402k) abstractC18775c;
            int i10 = c18402k.f59518f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c18402k.f59518f = i10 - Integer.MIN_VALUE;
            } else {
                c18402k = new C18402k(this, abstractC18775c);
            }
        } else {
            c18402k = new C18402k(this, abstractC18775c);
        }
        Object obj = c18402k.f59516d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c18402k.f59518f;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            c18402k.f59513a = this;
            c18396e = this.f59497a;
            c18402k.f59514b = c18396e;
            c18402k.f59515c = z10;
            c18402k.f59518f = 1;
            if (c18396e.f59472b.mo10873a(c18402k) == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z10 = c18402k.f59515c;
            C18396e c18396e2 = c18402k.f59514b;
            C18400i c18400i = c18402k.f59513a;
            C8541r.m11034b(obj);
            c18396e = c18396e2;
            this = c18400i;
        }
        try {
            C10073l<c> c10073l = this.f59499c;
            if (c10073l.isEmpty()) {
                throw new IllegalStateException("Not in a transaction");
            }
            c cVar = (c) C10080s.m14409M(c10073l);
            C18396e c18396e3 = this.f59497a;
            if (z10) {
                cVar.getClass();
                if (c10073l.isEmpty()) {
                    C1865a.m3094j("END TRANSACTION", c18396e3);
                } else {
                    C1865a.m3094j("RELEASE SAVEPOINT '" + cVar.f59505a + '\'', c18396e3);
                }
            } else if (c10073l.isEmpty()) {
                C1865a.m3094j("ROLLBACK TRANSACTION", c18396e3);
            } else {
                C1865a.m3094j("ROLLBACK TRANSACTION TO SAVEPOINT '" + cVar.f59505a + '\'', c18396e3);
            }
            Unit unit = Unit.f64582a;
            c18396e.mo10874b(null);
            return unit;
        } catch (Throwable th2) {
            c18396e.mo10874b(null);
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:43:0x009a  */
    /* JADX WARN: Code duplicated, block: B:47:0x00a6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:52:0x00af  */
    /* JADX WARN: Code duplicated, block: B:55:0x00bc A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:67:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:69:0x00da  */
    /* JADX WARN: Code duplicated, block: B:76:0x00bd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00cd, code lost:
    
        if (r12.m24566f(false, r0) == r1) goto L62;
     */
    /* JADX INFO: renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m24567g(InterfaceC9464G.a aVar, InterfaceC21237p interfaceC21237p, AbstractC18775c abstractC18775c) throws Throwable {
        C18403l c18403l;
        C18400i c18400i;
        Throwable th2;
        int i10;
        Throwable th3;
        boolean z10;
        if (abstractC18775c instanceof C18403l) {
            c18403l = (C18403l) abstractC18775c;
            int i11 = c18403l.f59524f;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c18403l.f59524f = i11 - Integer.MIN_VALUE;
            } else {
                c18403l = new C18403l(this, abstractC18775c);
            }
        } else {
            c18403l = new C18403l(this, abstractC18775c);
        }
        Object objInvoke = c18403l.f59522d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i12 = c18403l.f59524f;
        Throwable th4 = null;
        try {
            if (i12 == 0) {
                C8541r.m11034b(objInvoke);
                if (aVar == null) {
                    aVar = InterfaceC9464G.a.DEFERRED;
                }
                c18403l.f59519a = this;
                c18403l.f59520b = interfaceC21237p;
                c18403l.f59524f = 1;
                if (m24565e(aVar, c18403l) != enumC18475a) {
                }
                return enumC18475a;
            }
            if (i12 == 1) {
                interfaceC21237p = (InterfaceC21237p) c18403l.f59520b;
                this = (C18400i) c18403l.f59519a;
                C8541r.m11034b(objInvoke);
            } else {
                if (i12 != 2) {
                    if (i12 == 3) {
                        Object obj = c18403l.f59519a;
                        C8541r.m11034b(objInvoke);
                        return obj;
                    }
                    if (i12 == 4) {
                        Object obj2 = c18403l.f59519a;
                        C8541r.m11034b(objInvoke);
                        return obj2;
                    }
                    if (i12 != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    th = (Throwable) c18403l.f59520b;
                    th3 = (Throwable) c18403l.f59519a;
                    try {
                        C8541r.m11034b(objInvoke);
                    } catch (SQLException e10) {
                        e = e10;
                        if (th3 != null) {
                            throw e;
                        }
                        C3408a.m5302g(th3, e);
                    }
                    throw th;
                }
                i10 = c18403l.f59521c;
                c18400i = (C18400i) c18403l.f59519a;
                try {
                    C8541r.m11034b(objInvoke);
                    z10 = i10 != 0;
                    c18403l.f59519a = objInvoke;
                    c18403l.f59524f = 3;
                    if (c18400i.m24566f(z10, c18403l) != enumC18475a) {
                        return enumC18475a;
                    }
                    return objInvoke;
                } catch (Throwable th5) {
                    th2 = th5;
                    try {
                        if (!(th2 instanceof InterfaceC18393b.a)) {
                            c18403l.f59519a = null;
                            c18403l.f59520b = null;
                            c18403l.f59524f = 4;
                            if (c18400i.m24566f(false, c18403l) == enumC18475a) {
                                return null;
                            }
                        } else {
                            try {
                                throw th2;
                            } catch (Throwable th6) {
                                th4 = th2;
                                th = th6;
                                try {
                                    c18403l.f59519a = th4;
                                    c18403l.f59520b = th;
                                    c18403l.f59524f = 5;
                                } catch (SQLException e11) {
                                    e = e11;
                                    th3 = th4;
                                    if (th3 != null) {
                                        throw e;
                                    }
                                    C3408a.m5302g(th3, e);
                                }
                            }
                        }
                    } catch (Throwable th7) {
                        th = th7;
                    }
                }
            }
            b bVar = this.new b();
            c18403l.f59519a = this;
            c18403l.f59520b = null;
            c18403l.f59521c = 1;
            c18403l.f59524f = 2;
            objInvoke = interfaceC21237p.invoke(bVar, c18403l);
            if (objInvoke != enumC18475a) {
                c18400i = this;
                i10 = 1;
                if (i10 != 0) {
                }
                c18403l.f59519a = objInvoke;
                c18403l.f59524f = 3;
                if (c18400i.m24566f(z10, c18403l) != enumC18475a) {
                    return objInvoke;
                }
            }
        } catch (Throwable th8) {
            c18400i = this;
            th2 = th8;
            if (!(th2 instanceof InterfaceC18393b.a)) {
                throw th2;
            }
            c18403l.f59519a = null;
            c18403l.f59520b = null;
            c18403l.f59524f = 4;
            if (c18400i.m24566f(false, c18403l) == enumC18475a) {
                return null;
            }
        }
        return enumC18475a;
    }
}
