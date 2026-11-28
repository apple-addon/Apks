package p355Qj;

import ai.C8537n;
import ai.C8541r;
import bi.C10085x;
import com.apple.android.music.library3.C12957W;
import fi.EnumC18475a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p292Nj.C4092b0;
import p292Nj.C4111l;
import p292Nj.InterfaceC4090a0;
import p292Nj.InterfaceC4124r0;
import p334Pj.EnumC4675a;
import p376Rj.AbstractC5487b;
import p376Rj.AbstractC5489d;
import p376Rj.C5488c;
import p376Rj.InterfaceC5503r;
import p436Uj.C6898y;
import p625ei.InterfaceC18310e;

/* JADX INFO: renamed from: Qj.o0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C4881o0<T> extends AbstractC5487b<C4887r0> implements InterfaceC4869i0<T>, InterfaceC4864g, InterfaceC5503r<T> {

    /* JADX INFO: renamed from: e */
    public final int f16342e;

    /* JADX INFO: renamed from: f */
    public final int f16343f;

    /* JADX INFO: renamed from: g */
    public final EnumC4675a f16344g;

    /* JADX INFO: renamed from: h */
    public Object[] f16345h;

    /* JADX INFO: renamed from: j */
    public long f16346j;

    /* JADX INFO: renamed from: k */
    public long f16347k;

    /* JADX INFO: renamed from: l */
    public int f16348l;

    /* JADX INFO: renamed from: x */
    public int f16349x;

    /* JADX INFO: renamed from: Qj.o0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC4090a0 {

        /* JADX INFO: renamed from: a */
        public final C4881o0<?> f16350a;

        /* JADX INFO: renamed from: b */
        public final long f16351b;

        /* JADX INFO: renamed from: c */
        public final Object f16352c;

        /* JADX INFO: renamed from: d */
        public final C4111l f16353d;

        public a(C4881o0 c4881o0, long j10, Object obj, C4111l c4111l) {
            this.f16350a = c4881o0;
            this.f16351b = j10;
            this.f16352c = obj;
            this.f16353d = c4111l;
        }

        @Override // p292Nj.InterfaceC4090a0
        public final void dispose() {
            C4881o0<?> c4881o0 = this.f16350a;
            synchronized (c4881o0) {
                if (this.f16351b < c4881o0.m7117p()) {
                    return;
                }
                Object[] objArr = c4881o0.f16345h;
                C19981l.m26522d(objArr);
                long j10 = this.f16351b;
                if (objArr[((int) j10) & (objArr.length - 1)] != this) {
                    return;
                }
                C4885q0.m7126c(objArr, j10, C4885q0.f16386a);
                c4881o0.m7113k();
                Unit unit = Unit.f64582a;
            }
        }
    }

    /* JADX INFO: renamed from: Qj.o0$b */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f16354a;

        static {
            int[] iArr = new int[EnumC4675a.values().length];
            try {
                iArr[EnumC4675a.SUSPEND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC4675a.DROP_LATEST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC4675a.DROP_OLDEST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f16354a = iArr;
        }
    }

    public C4881o0(int i10, int i11, EnumC4675a enumC4675a) {
        this.f16342e = i10;
        this.f16343f = i11;
        this.f16344g = enumC4675a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0079, code lost:
    
        if (((p355Qj.C4827C0) r9).m7096c(r0) == r1) goto L54;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static EnumC18475a m7109l(C4881o0 c4881o0, InterfaceC4866h interfaceC4866h, Continuation continuation) throws Throwable {
        C4883p0 c4883p0;
        C4881o0 c4881o1;
        Throwable th2;
        C4887r0 c4887r0;
        InterfaceC4866h interfaceC4866h2;
        InterfaceC4124r0 interfaceC4124r0;
        InterfaceC4866h interfaceC4866h3;
        if (continuation instanceof C4883p0) {
            c4883p0 = (C4883p0) continuation;
            int i10 = c4883p0.f16383g;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c4883p0.f16383g = i10 - Integer.MIN_VALUE;
            } else {
                c4883p0 = new C4883p0(c4881o0, continuation);
            }
        } else {
            c4883p0 = new C4883p0(c4881o0, continuation);
        }
        Object obj = c4883p0.f16381e;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c4883p0.f16383g;
        if (i11 != 0) {
            if (i11 == 1) {
                c4887r0 = c4883p0.f16379c;
                InterfaceC4866h interfaceC4866h4 = c4883p0.f16378b;
                C4881o0 c4881o2 = c4883p0.f16377a;
                try {
                    C8541r.m11034b(obj);
                    interfaceC4866h2 = interfaceC4866h4;
                    c4881o0 = c4881o2;
                    try {
                        interfaceC4124r0 = (InterfaceC4124r0) c4883p0.getContext().get(InterfaceC4124r0.a.f13827a);
                        interfaceC4866h3 = interfaceC4866h2;
                    } catch (Throwable th3) {
                        c4881o1 = c4881o0;
                        th2 = th3;
                    }
                } catch (Throwable th4) {
                    th2 = th4;
                    c4881o1 = c4881o2;
                }
            } else {
                if (i11 != 2 && i11 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                InterfaceC4124r0 interfaceC4124r1 = c4883p0.f16380d;
                c4887r0 = c4883p0.f16379c;
                InterfaceC4866h interfaceC4866h5 = c4883p0.f16378b;
                c4881o1 = c4883p0.f16377a;
                try {
                    C8541r.m11034b(obj);
                    interfaceC4866h3 = interfaceC4866h5;
                    interfaceC4124r0 = interfaceC4124r1;
                    c4881o0 = c4881o1;
                } catch (Throwable th5) {
                    th2 = th5;
                }
            }
            c4881o1.m8116i(c4887r0);
            throw th2;
        }
        C8541r.m11034b(obj);
        C4887r0 c4887r0M8115e = c4881o0.m8115e();
        try {
            if (interfaceC4866h instanceof C4827C0) {
                c4883p0.f16377a = c4881o0;
                c4883p0.f16378b = interfaceC4866h;
                c4883p0.f16379c = c4887r0M8115e;
                c4883p0.f16383g = 1;
            }
            interfaceC4866h2 = interfaceC4866h;
            c4887r0 = c4887r0M8115e;
            interfaceC4124r0 = (InterfaceC4124r0) c4883p0.getContext().get(InterfaceC4124r0.a.f13827a);
            interfaceC4866h3 = interfaceC4866h2;
        } catch (Throwable th6) {
            c4881o1 = c4881o0;
            th2 = th6;
            c4887r0 = c4887r0M8115e;
        }
        while (true) {
            Object objM7121t = c4881o0.m7121t(c4887r0);
            if (objM7121t == C4885q0.f16386a) {
                c4883p0.f16377a = c4881o0;
                c4883p0.f16378b = interfaceC4866h3;
                c4883p0.f16379c = c4887r0;
                c4883p0.f16380d = interfaceC4124r0;
                c4883p0.f16383g = 2;
                if (c4881o0.m7112j(c4887r0, c4883p0) == enumC18475a) {
                    break;
                }
            } else {
                if (interfaceC4124r0 != null && !interfaceC4124r0.isActive()) {
                    throw interfaceC4124r0.mo6134i();
                }
                c4883p0.f16377a = c4881o0;
                c4883p0.f16378b = interfaceC4866h3;
                c4883p0.f16379c = c4887r0;
                c4883p0.f16380d = interfaceC4124r0;
                c4883p0.f16383g = 3;
                if (interfaceC4866h3.emit(objM7121t, c4883p0) == enumC18475a) {
                    break;
                }
            }
        }
        return enumC18475a;
    }

    @Override // p355Qj.InterfaceC4869i0
    /* JADX INFO: renamed from: a */
    public final boolean mo7104a(T t9) {
        int i10;
        boolean z10;
        Continuation<Unit>[] continuationArrM7116o = C5488c.f18707a;
        synchronized (this) {
            if (m7119r(t9)) {
                continuationArrM7116o = m7116o(continuationArrM7116o);
                z10 = true;
            } else {
                z10 = false;
            }
        }
        for (Continuation<Unit> continuation : continuationArrM7116o) {
            if (continuation != null) {
                continuation.resumeWith(Unit.f64582a);
            }
        }
        return z10;
    }

    @Override // p376Rj.InterfaceC5503r
    /* JADX INFO: renamed from: c */
    public final InterfaceC4864g<T> mo7108c(InterfaceC18310e interfaceC18310e, int i10, EnumC4675a enumC4675a) {
        return C4885q0.m7127d(this, interfaceC18310e, i10, enumC4675a);
    }

    @Override // p355Qj.InterfaceC4864g
    public final Object collect(InterfaceC4866h<? super T> interfaceC4866h, Continuation<?> continuation) {
        return m7109l(this, interfaceC4866h, continuation);
    }

    @Override // p355Qj.InterfaceC4879n0
    /* JADX INFO: renamed from: d */
    public final List<T> mo7097d() {
        synchronized (this) {
            int iM7117p = (int) ((m7117p() + ((long) this.f16348l)) - this.f16346j);
            if (iM7117p == 0) {
                return C10085x.f36819a;
            }
            ArrayList arrayList = new ArrayList(iM7117p);
            Object[] objArr = this.f16345h;
            C19981l.m26522d(objArr);
            for (int i10 = 0; i10 < iM7117p; i10++) {
                arrayList.add(objArr[((int) (this.f16346j + ((long) i10))) & (objArr.length - 1)]);
            }
            return arrayList;
        }
    }

    @Override // p355Qj.InterfaceC4869i0, p355Qj.InterfaceC4866h
    public final Object emit(T t9, Continuation<? super Unit> continuation) throws Throwable {
        C4881o0<T> c4881o0;
        Throwable th2;
        Continuation<Unit>[] continuationArrM7116o;
        a aVar;
        if (mo7104a(t9)) {
            return Unit.f64582a;
        }
        C4111l c4111l = new C4111l(1, C12957W.m16698c(continuation));
        c4111l.m6245s();
        Continuation<Unit>[] continuationArrM7116o2 = C5488c.f18707a;
        synchronized (this) {
            try {
                if (m7119r(t9)) {
                    try {
                        c4111l.resumeWith(Unit.f64582a);
                        continuationArrM7116o = m7116o(continuationArrM7116o2);
                        aVar = null;
                        c4881o0 = this;
                    } catch (Throwable th3) {
                        th2 = th3;
                        c4881o0 = this;
                        throw th2;
                    }
                } else {
                    try {
                        c4881o0 = this;
                        try {
                            a aVar2 = new a(c4881o0, m7117p() + ((long) (this.f16348l + this.f16349x)), t9, c4111l);
                            c4881o0.m7115n(aVar2);
                            c4881o0.f16349x++;
                            if (c4881o0.f16343f == 0) {
                                continuationArrM7116o2 = c4881o0.m7116o(continuationArrM7116o2);
                            }
                            continuationArrM7116o = continuationArrM7116o2;
                            aVar = aVar2;
                        } catch (Throwable th4) {
                            th = th4;
                            th2 = th;
                            throw th2;
                        }
                    } catch (Throwable th5) {
                        c4881o0 = this;
                        th2 = th5;
                        throw th2;
                    }
                }
                if (aVar != null) {
                    c4111l.m6248v(new C4092b0(aVar));
                }
                for (Continuation<Unit> continuation2 : continuationArrM7116o) {
                    if (continuation2 != null) {
                        continuation2.resumeWith(Unit.f64582a);
                    }
                }
                Object objM6244r = c4111l.m6244r();
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                if (objM6244r != enumC18475a) {
                    objM6244r = Unit.f64582a;
                }
                return objM6244r == enumC18475a ? objM6244r : Unit.f64582a;
            } catch (Throwable th6) {
                th = th6;
                c4881o0 = this;
            }
        }
    }

    @Override // p376Rj.AbstractC5487b
    /* JADX INFO: renamed from: f */
    public final AbstractC5489d mo7110f() {
        return new C4887r0();
    }

    @Override // p376Rj.AbstractC5487b
    /* JADX INFO: renamed from: g */
    public final AbstractC5489d[] mo7111g() {
        return new C4887r0[2];
    }

    @Override // p355Qj.InterfaceC4869i0
    /* JADX INFO: renamed from: h */
    public final void mo7106h() throws Throwable {
        C4881o0<T> c4881o0;
        synchronized (this) {
            try {
                c4881o0 = this;
                try {
                    c4881o0.m7122u(m7117p() + ((long) this.f16348l), this.f16347k, m7117p() + ((long) this.f16348l), m7117p() + ((long) this.f16348l) + ((long) this.f16349x));
                    Unit unit = Unit.f64582a;
                } catch (Throwable th2) {
                    th = th2;
                    Throwable th3 = th;
                    throw th3;
                }
            } catch (Throwable th4) {
                th = th4;
                c4881o0 = this;
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public final Object m7112j(C4887r0 c4887r0, C4883p0 c4883p0) throws Throwable {
        C4111l c4111l = new C4111l(1, C12957W.m16698c(c4883p0));
        c4111l.m6245s();
        synchronized (this) {
            if (m7120s(c4887r0) < 0) {
                c4887r0.f16407b = c4111l;
            } else {
                c4111l.resumeWith(Unit.f64582a);
            }
            Unit unit = Unit.f64582a;
        }
        Object objM6244r = c4111l.m6244r();
        return objM6244r == EnumC18475a.COROUTINE_SUSPENDED ? objM6244r : Unit.f64582a;
    }

    /* JADX INFO: renamed from: k */
    public final void m7113k() {
        if (this.f16343f != 0 || this.f16349x > 1) {
            Object[] objArr = this.f16345h;
            C19981l.m26522d(objArr);
            while (this.f16349x > 0) {
                long jM7117p = m7117p();
                int i10 = this.f16348l;
                int i11 = this.f16349x;
                if (objArr[((int) ((jM7117p + ((long) (i10 + i11))) - 1)) & (objArr.length - 1)] != C4885q0.f16386a) {
                    return;
                }
                this.f16349x = i11 - 1;
                C4885q0.m7126c(objArr, m7117p() + ((long) (this.f16348l + this.f16349x)), null);
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m7114m() {
        Object[] objArr;
        Object[] objArr2 = this.f16345h;
        C19981l.m26522d(objArr2);
        C4885q0.m7126c(objArr2, m7117p(), null);
        this.f16348l--;
        long jM7117p = m7117p() + 1;
        if (this.f16346j < jM7117p) {
            this.f16346j = jM7117p;
        }
        if (this.f16347k < jM7117p) {
            if (this.f18704b != 0 && (objArr = this.f18703a) != null) {
                for (Object obj : objArr) {
                    if (obj != null) {
                        C4887r0 c4887r0 = (C4887r0) obj;
                        long j10 = c4887r0.f16406a;
                        if (j10 >= 0 && j10 < jM7117p) {
                            c4887r0.f16406a = jM7117p;
                        }
                    }
                }
            }
            this.f16347k = jM7117p;
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m7115n(Object obj) {
        int i10 = this.f16348l + this.f16349x;
        Object[] objArrM7118q = this.f16345h;
        if (objArrM7118q == null) {
            objArrM7118q = m7118q(null, 0, 2);
        } else if (i10 >= objArrM7118q.length) {
            objArrM7118q = m7118q(objArrM7118q, i10, objArrM7118q.length * 2);
        }
        C4885q0.m7126c(objArrM7118q, m7117p() + ((long) i10), obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [kotlin.coroutines.Continuation<kotlin.Unit>[]] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX INFO: renamed from: o */
    public final Continuation<Unit>[] m7116o(Continuation<Unit>[] continuationArr) {
        Object[] objArr;
        C4887r0 c4887r0;
        C4111l c4111l;
        int length = continuationArr.length;
        if (this.f18704b != 0 && (objArr = this.f18703a) != null) {
            int length2 = objArr.length;
            int i10 = 0;
            continuationArr = continuationArr;
            while (i10 < length2) {
                Object obj = objArr[i10];
                if (obj != null && (c4111l = (c4887r0 = (C4887r0) obj).f16407b) != null && m7120s(c4887r0) >= 0) {
                    int length3 = continuationArr.length;
                    continuationArr = continuationArr;
                    if (length >= length3) {
                        Object[] objArrCopyOf = Arrays.copyOf((Object[]) continuationArr, Math.max(2, continuationArr.length * 2));
                        C19981l.m26524f(objArrCopyOf, "copyOf(...)");
                        continuationArr = objArrCopyOf;
                    }
                    ((Continuation[]) continuationArr)[length] = c4111l;
                    c4887r0.f16407b = null;
                    length++;
                }
                i10++;
                continuationArr = continuationArr;
            }
        }
        return (Continuation[]) continuationArr;
    }

    /* JADX INFO: renamed from: p */
    public final long m7117p() {
        return Math.min(this.f16347k, this.f16346j);
    }

    /* JADX INFO: renamed from: q */
    public final Object[] m7118q(Object[] objArr, int i10, int i11) {
        if (i11 <= 0) {
            throw new IllegalStateException("Buffer size overflow");
        }
        Object[] objArr2 = new Object[i11];
        this.f16345h = objArr2;
        if (objArr != null) {
            long jM7117p = m7117p();
            for (int i12 = 0; i12 < i10; i12++) {
                long j10 = ((long) i12) + jM7117p;
                C4885q0.m7126c(objArr2, j10, objArr[((int) j10) & (objArr.length - 1)]);
            }
        }
        return objArr2;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0056  */
    /* JADX WARN: Code duplicated, block: B:31:0x0067  */
    /* JADX INFO: renamed from: r */
    public final boolean m7119r(T t9) {
        int i10;
        long jM7117p;
        long j10;
        int i11 = this.f18704b;
        int i12 = this.f16342e;
        if (i11 != 0) {
            int i13 = this.f16348l;
            int i14 = this.f16343f;
            if (i13 < i14 || this.f16347k > this.f16346j) {
                m7115n(t9);
                i10 = this.f16348l + 1;
                this.f16348l = i10;
                if (i10 > i14) {
                    m7114m();
                }
                jM7117p = m7117p() + ((long) this.f16348l);
                j10 = this.f16346j;
                if (((int) (jM7117p - j10)) > i12) {
                    m7122u(1 + j10, this.f16347k, m7117p() + ((long) this.f16348l), m7117p() + ((long) this.f16348l) + ((long) this.f16349x));
                }
            } else {
                int i15 = b.f16354a[this.f16344g.ordinal()];
                if (i15 == 1) {
                    return false;
                }
                if (i15 != 2) {
                    if (i15 != 3) {
                        throw new C8537n();
                    }
                    m7115n(t9);
                    i10 = this.f16348l + 1;
                    this.f16348l = i10;
                    if (i10 > i14) {
                        m7114m();
                    }
                    jM7117p = m7117p() + ((long) this.f16348l);
                    j10 = this.f16346j;
                    if (((int) (jM7117p - j10)) > i12) {
                        m7122u(1 + j10, this.f16347k, m7117p() + ((long) this.f16348l), m7117p() + ((long) this.f16348l) + ((long) this.f16349x));
                    }
                }
            }
        } else if (i12 != 0) {
            m7115n(t9);
            int i16 = this.f16348l + 1;
            this.f16348l = i16;
            if (i16 > i12) {
                m7114m();
            }
            this.f16347k = m7117p() + ((long) this.f16348l);
            return true;
        }
        return true;
    }

    /* JADX INFO: renamed from: s */
    public final long m7120s(C4887r0 c4887r0) {
        long j10 = c4887r0.f16406a;
        if (j10 >= m7117p() + ((long) this.f16348l) && (this.f16343f > 0 || j10 > m7117p() || this.f16349x == 0)) {
            return -1L;
        }
        return j10;
    }

    /* JADX INFO: renamed from: t */
    public final Object m7121t(C4887r0 c4887r0) {
        Object obj;
        Continuation<Unit>[] continuationArrM7123v = C5488c.f18707a;
        synchronized (this) {
            try {
                long jM7120s = m7120s(c4887r0);
                if (jM7120s < 0) {
                    obj = C4885q0.f16386a;
                } else {
                    long j10 = c4887r0.f16406a;
                    Object[] objArr = this.f16345h;
                    C19981l.m26522d(objArr);
                    Object obj2 = objArr[((int) jM7120s) & (objArr.length - 1)];
                    if (obj2 instanceof a) {
                        obj2 = ((a) obj2).f16352c;
                    }
                    c4887r0.f16406a = jM7120s + 1;
                    Object obj3 = obj2;
                    continuationArrM7123v = m7123v(j10);
                    obj = obj3;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        for (Continuation<Unit> continuation : continuationArrM7123v) {
            if (continuation != null) {
                continuation.resumeWith(Unit.f64582a);
            }
        }
        return obj;
    }

    /* JADX INFO: renamed from: u */
    public final void m7122u(long j10, long j11, long j12, long j13) {
        long jMin = Math.min(j11, j10);
        for (long jM7117p = m7117p(); jM7117p < jMin; jM7117p++) {
            Object[] objArr = this.f16345h;
            C19981l.m26522d(objArr);
            C4885q0.m7126c(objArr, jM7117p, null);
        }
        this.f16346j = j10;
        this.f16347k = j11;
        this.f16348l = (int) (j12 - jMin);
        this.f16349x = (int) (j13 - j12);
    }

    /* JADX INFO: renamed from: v */
    public final Continuation<Unit>[] m7123v(long j10) {
        long j11;
        long j12;
        long j13;
        Continuation<Unit>[] continuationArr;
        Object[] objArr;
        long j14 = this.f16347k;
        Continuation<Unit>[] continuationArr2 = C5488c.f18707a;
        if (j10 <= j14) {
            long jM7117p = m7117p();
            long j15 = ((long) this.f16348l) + jM7117p;
            int i10 = this.f16343f;
            if (i10 == 0 && this.f16349x > 0) {
                j15++;
            }
            int i11 = 0;
            if (this.f18704b != 0 && (objArr = this.f18703a) != null) {
                for (Object obj : objArr) {
                    if (obj != null) {
                        long j16 = ((C4887r0) obj).f16406a;
                        if (j16 >= 0 && j16 < j15) {
                            j15 = j16;
                        }
                    }
                }
            }
            if (j15 > this.f16347k) {
                long jM7117p2 = m7117p() + ((long) this.f16348l);
                int iMin = this.f18704b > 0 ? Math.min(this.f16349x, i10 - ((int) (jM7117p2 - j15))) : this.f16349x;
                long j17 = ((long) this.f16349x) + jM7117p2;
                C6898y c6898y = C4885q0.f16386a;
                if (iMin > 0) {
                    Continuation<Unit>[] continuationArr3 = new Continuation[iMin];
                    j13 = 1;
                    Object[] objArr2 = this.f16345h;
                    C19981l.m26522d(objArr2);
                    long j18 = jM7117p2;
                    while (true) {
                        if (jM7117p2 >= j17) {
                            j11 = jM7117p;
                            j12 = j15;
                            break;
                        }
                        j11 = jM7117p;
                        Object obj2 = objArr2[((int) jM7117p2) & (objArr2.length - 1)];
                        if (obj2 != c6898y) {
                            C19981l.m26523e(obj2, "null cannot be cast to non-null type kotlinx.coroutines.flow.SharedFlowImpl.Emitter");
                            a aVar = (a) obj2;
                            int i12 = i11 + 1;
                            j12 = j15;
                            continuationArr3[i11] = aVar.f16353d;
                            C4885q0.m7126c(objArr2, jM7117p2, c6898y);
                            C4885q0.m7126c(objArr2, j18, aVar.f16352c);
                            j18++;
                            if (i12 >= iMin) {
                                break;
                            }
                            i11 = i12;
                        } else {
                            j12 = j15;
                        }
                        jM7117p2++;
                        jM7117p = j11;
                        j15 = j12;
                    }
                    jM7117p2 = j18;
                    continuationArr = continuationArr3;
                } else {
                    j11 = jM7117p;
                    j12 = j15;
                    j13 = 1;
                    continuationArr = continuationArr2;
                }
                int i13 = (int) (jM7117p2 - j11);
                long j19 = this.f18704b == 0 ? jM7117p2 : j12;
                long jMax = Math.max(this.f16346j, jM7117p2 - ((long) Math.min(this.f16342e, i13)));
                if (i10 == 0 && jMax < j17) {
                    Object[] objArr3 = this.f16345h;
                    C19981l.m26522d(objArr3);
                    if (C19981l.m26521c(objArr3[((int) jMax) & (objArr3.length - 1)], c6898y)) {
                        jM7117p2 += j13;
                        jMax += j13;
                    }
                }
                m7122u(jMax, j19, jM7117p2, j17);
                m7113k();
                return continuationArr.length == 0 ? continuationArr : m7116o(continuationArr);
            }
        }
        return continuationArr2;
    }
}
