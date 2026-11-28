package Ak;

import J3.C1334e;
import java.io.IOException;
import java.util.ArrayList;
import jk.InterfaceC5166e;
import jk.InterfaceC5167f;
import wk.C6716f;
import wk.InterfaceC6718h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class v<T> implements InterfaceC0950d<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final D f691a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f692b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object[] f693c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final InterfaceC5166e.a f694d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final InterfaceC0954h<jk.F, T> f695e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile boolean f696f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public InterfaceC5166e f697g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Throwable f698h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f699j;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements InterfaceC5167f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ InterfaceC0952f f700a;

        public a(InterfaceC0952f interfaceC0952f) {
            this.f700a = interfaceC0952f;
        }

        @Override // jk.InterfaceC5167f
        public final void onFailure(InterfaceC5166e interfaceC5166e, IOException iOException) {
            try {
                this.f700a.c(v.this, iOException);
            } catch (Throwable th2) {
                K.n(th2);
                th2.printStackTrace();
            }
        }

        @Override // jk.InterfaceC5167f
        public final void onResponse(InterfaceC5166e interfaceC5166e, jk.D d10) {
            InterfaceC0952f interfaceC0952f = this.f700a;
            v vVar = v.this;
            try {
                try {
                    interfaceC0952f.g(vVar, vVar.c(d10));
                } catch (Throwable th2) {
                    K.n(th2);
                    th2.printStackTrace();
                }
            } catch (Throwable th3) {
                K.n(th3);
                try {
                    interfaceC0952f.c(vVar, th3);
                } catch (Throwable th4) {
                    K.n(th4);
                    th4.printStackTrace();
                }
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends jk.F {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final jk.F f702a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final wk.C f703b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public IOException f704c;

        /* JADX INFO: compiled from: MusicApp */
        public class a extends wk.n {
            public a(InterfaceC6718h interfaceC6718h) {
                super(interfaceC6718h);
            }

            @Override // wk.n, wk.I
            public final long m0(C6716f c6716f, long j10) throws IOException {
                try {
                    return super.m0(c6716f, j10);
                } catch (IOException e10) {
                    b.this.f704c = e10;
                    throw e10;
                }
            }
        }

        public b(jk.F f10) {
            this.f702a = f10;
            this.f703b = wk.v.b(new a(f10.h()));
        }

        @Override // jk.F
        public final long b() {
            return this.f702a.b();
        }

        @Override // jk.F
        public final jk.w c() {
            return this.f702a.c();
        }

        @Override // jk.F, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            this.f702a.close();
        }

        @Override // jk.F
        public final InterfaceC6718h h() {
            return this.f703b;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends jk.F {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final jk.w f706a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f707b;

        public c(jk.w wVar, long j10) {
            this.f706a = wVar;
            this.f707b = j10;
        }

        @Override // jk.F
        public final long b() {
            return this.f707b;
        }

        @Override // jk.F
        public final jk.w c() {
            return this.f706a;
        }

        @Override // jk.F
        public final InterfaceC6718h h() {
            throw new IllegalStateException("Cannot read raw response body of a converted body.");
        }
    }

    public v(D d10, Object obj, Object[] objArr, InterfaceC5166e.a aVar, InterfaceC0954h<jk.F, T> interfaceC0954h) {
        this.f691a = d10;
        this.f692b = obj;
        this.f693c = objArr;
        this.f694d = aVar;
        this.f695e = interfaceC0954h;
    }

    @Override // Ak.InterfaceC0950d
    public final synchronized boolean L() {
        return this.f699j;
    }

    public final InterfaceC5166e a() throws IOException {
        jk.u uVarB;
        D d10 = this.f691a;
        d10.getClass();
        Object[] objArr = this.f693c;
        int length = objArr.length;
        z<?>[] zVarArr = d10.f597j;
        if (length != zVarArr.length) {
            throw new IllegalArgumentException(G8.m.b(zVarArr.length, ")", C1334e.c(length, "Argument count (", ") doesn't match expected count (")));
        }
        C c10 = new C(d10.f590c, d10.f589b, d10.f591d, d10.f592e, d10.f593f, d10.f594g, d10.f595h, d10.f596i);
        if (d10.f598k) {
            length--;
        }
        ArrayList arrayList = new ArrayList(length);
        for (int i10 = 0; i10 < length; i10++) {
            arrayList.add(objArr[i10]);
            zVarArr[i10].a(c10, objArr[i10]);
        }
        jk.u.a aVar = c10.f578d;
        if (aVar != null) {
            uVarB = aVar.b();
        } else {
            String link = c10.f577c;
            jk.u uVar = c10.f576b;
            uVar.getClass();
            kotlin.jvm.internal.l.g(link, "link");
            jk.u.a aVarG = uVar.g(link);
            uVarB = aVarG != null ? aVarG.b() : null;
            if (uVarB == null) {
                throw new IllegalArgumentException("Malformed URL. Base: " + uVar + ", Relative: " + c10.f577c);
            }
        }
        jk.C aVar2 = c10.f585k;
        if (aVar2 == null) {
            jk.q.a aVar3 = c10.f584j;
            if (aVar3 != null) {
                aVar2 = new jk.q(aVar3.f61440a, aVar3.f61441b);
            } else {
                jk.x.a aVar4 = c10.f583i;
                if (aVar4 != null) {
                    ArrayList arrayList2 = aVar4.f61487c;
                    if (arrayList2.isEmpty()) {
                        throw new IllegalStateException("Multipart body must have at least one part.");
                    }
                    aVar2 = new jk.x(aVar4.f61485a, aVar4.f61486b, kk.b.x(arrayList2));
                } else if (c10.f582h) {
                    aVar2 = jk.C.a.a(0, null, new byte[0]);
                }
            }
        }
        jk.w wVar = c10.f581g;
        jk.t.a aVar5 = c10.f580f;
        if (wVar != null) {
            if (aVar2 != null) {
                aVar2 = new C.a(aVar2, wVar);
            } else {
                aVar5.a("Content-Type", wVar.f61472a);
            }
        }
        jk.A.a aVar6 = c10.f579e;
        aVar6.getClass();
        aVar6.f61284a = uVarB;
        aVar6.e(aVar5.e());
        aVar6.f(c10.f575a, aVar2);
        aVar6.g(p.class, new p(this.f692b, d10.f588a, arrayList));
        return this.f694d.a(aVar6.b());
    }

    public final InterfaceC5166e b() throws IOException {
        InterfaceC5166e interfaceC5166e = this.f697g;
        if (interfaceC5166e != null) {
            return interfaceC5166e;
        }
        Throwable th2 = this.f698h;
        if (th2 != null) {
            if (th2 instanceof IOException) {
                throw ((IOException) th2);
            }
            if (th2 instanceof RuntimeException) {
                throw ((RuntimeException) th2);
            }
            throw ((Error) th2);
        }
        try {
            InterfaceC5166e interfaceC5166eA = a();
            this.f697g = interfaceC5166eA;
            return interfaceC5166eA;
        } catch (IOException | Error | RuntimeException e10) {
            K.n(e10);
            this.f698h = e10;
            throw e10;
        }
    }

    public final E<T> c(jk.D d10) throws IOException {
        jk.F f10 = d10.f61299g;
        jk.D.a aVarH = d10.h();
        aVarH.f61311g = new c(f10.c(), f10.b());
        jk.D dA = aVarH.a();
        int i10 = dA.f61296d;
        if (i10 < 200 || i10 >= 300) {
            try {
                C6716f c6716f = new C6716f();
                f10.h().T(c6716f);
                new jk.E(f10.c(), f10.b(), c6716f);
                if (dA.c()) {
                    throw new IllegalArgumentException("rawResponse should not be successful response");
                }
                E<T> e10 = new E<>(dA, null);
                f10.close();
                return e10;
            } catch (Throwable th2) {
                f10.close();
                throw th2;
            }
        }
        if (i10 == 204 || i10 == 205) {
            f10.close();
            if (dA.c()) {
                return new E<>(dA, null);
            }
            throw new IllegalArgumentException("rawResponse must be successful response");
        }
        b bVar = new b(f10);
        try {
            T tConvert = this.f695e.convert(bVar);
            if (dA.c()) {
                return new E<>(dA, tConvert);
            }
            throw new IllegalArgumentException("rawResponse must be successful response");
        } catch (RuntimeException e11) {
            IOException iOException = bVar.f704c;
            if (iOException == null) {
                throw e11;
            }
            throw iOException;
        }
    }

    @Override // Ak.InterfaceC0950d
    public final void cancel() {
        InterfaceC5166e interfaceC5166e;
        this.f696f = true;
        synchronized (this) {
            interfaceC5166e = this.f697g;
        }
        if (interfaceC5166e != null) {
            interfaceC5166e.cancel();
        }
    }

    @Override // Ak.InterfaceC0950d
    /* JADX INFO: renamed from: clone */
    public final InterfaceC0950d m0clone() {
        return new v(this.f691a, this.f692b, this.f693c, this.f694d, this.f695e);
    }

    @Override // Ak.InterfaceC0950d
    public final E<T> d() throws IOException {
        InterfaceC5166e interfaceC5166eB;
        synchronized (this) {
            if (this.f699j) {
                throw new IllegalStateException("Already executed.");
            }
            this.f699j = true;
            interfaceC5166eB = b();
        }
        if (this.f696f) {
            interfaceC5166eB.cancel();
        }
        return c(interfaceC5166eB.d());
    }

    @Override // Ak.InterfaceC0950d
    public final boolean isCanceled() {
        boolean z10 = true;
        if (this.f696f) {
            return true;
        }
        synchronized (this) {
            try {
                InterfaceC5166e interfaceC5166e = this.f697g;
                if (interfaceC5166e == null || !interfaceC5166e.isCanceled()) {
                    z10 = false;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z10;
    }

    @Override // Ak.InterfaceC0950d
    public final void l0(InterfaceC0952f<T> interfaceC0952f) {
        InterfaceC5166e interfaceC5166e;
        Throwable th2;
        synchronized (this) {
            try {
                if (this.f699j) {
                    throw new IllegalStateException("Already executed.");
                }
                this.f699j = true;
                interfaceC5166e = this.f697g;
                th2 = this.f698h;
                if (interfaceC5166e == null && th2 == null) {
                    try {
                        InterfaceC5166e interfaceC5166eA = a();
                        this.f697g = interfaceC5166eA;
                        interfaceC5166e = interfaceC5166eA;
                    } catch (Throwable th3) {
                        th2 = th3;
                        K.n(th2);
                        this.f698h = th2;
                    }
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        if (th2 != null) {
            interfaceC0952f.c(this, th2);
            return;
        }
        if (this.f696f) {
            interfaceC5166e.cancel();
        }
        interfaceC5166e.z0(new a(interfaceC0952f));
    }

    @Override // Ak.InterfaceC0950d
    public final synchronized jk.A u() {
        try {
        } catch (IOException e10) {
            throw new RuntimeException("Unable to create request.", e10);
        }
        return b().u();
    }

    /* JADX INFO: renamed from: clone, reason: collision with other method in class */
    public final Object m1clone() throws CloneNotSupportedException {
        return new v(this.f691a, this.f692b, this.f693c, this.f694d, this.f695e);
    }
}
