package p020Ak;

import java.io.IOException;
import java.util.ArrayList;
import kotlin.jvm.internal.C19981l;
import p138G8.C1592m;
import p195J3.C2495e;
import p721jk.AbstractC19574C;
import p721jk.AbstractC19577F;
import p721jk.C19572A;
import p721jk.C19575D;
import p721jk.C19576E;
import p721jk.C19596q;
import p721jk.C19599t;
import p721jk.C19600u;
import p721jk.C19602w;
import p721jk.C19603x;
import p721jk.InterfaceC19584e;
import p721jk.InterfaceC19585f;
import p739kk.C19958b;
import p939wk.AbstractC24750n;
import p939wk.C24728C;
import p939wk.C24742f;
import p939wk.C24758v;
import p939wk.InterfaceC24744h;

/* JADX INFO: renamed from: Ak.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0204v<T> implements InterfaceC0186d<T> {

    /* JADX INFO: renamed from: a */
    public final C0175D f668a;

    /* JADX INFO: renamed from: b */
    public final Object f669b;

    /* JADX INFO: renamed from: c */
    public final Object[] f670c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC19584e.a f671d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC0190h<AbstractC19577F, T> f672e;

    /* JADX INFO: renamed from: f */
    public volatile boolean f673f;

    /* JADX INFO: renamed from: g */
    public InterfaceC19584e f674g;

    /* JADX INFO: renamed from: h */
    public Throwable f675h;

    /* JADX INFO: renamed from: j */
    public boolean f676j;

    /* JADX INFO: renamed from: Ak.v$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements InterfaceC19585f {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC0188f f677a;

        public a(InterfaceC0188f interfaceC0188f) {
            this.f677a = interfaceC0188f;
        }

        @Override // p721jk.InterfaceC19585f
        public final void onFailure(InterfaceC19584e interfaceC19584e, IOException iOException) {
            try {
                this.f677a.mo231c(C0204v.this, iOException);
            } catch (Throwable th2) {
                C0182K.m370n(th2);
                th2.printStackTrace();
            }
        }

        @Override // p721jk.InterfaceC19585f
        public final void onResponse(InterfaceC19584e interfaceC19584e, C19575D c19575d) {
            InterfaceC0188f interfaceC0188f = this.f677a;
            C0204v c0204v = C0204v.this;
            try {
                try {
                    interfaceC0188f.mo234g(c0204v, c0204v.m391c(c19575d));
                } catch (Throwable th2) {
                    C0182K.m370n(th2);
                    th2.printStackTrace();
                }
            } catch (Throwable th3) {
                C0182K.m370n(th3);
                try {
                    interfaceC0188f.mo231c(c0204v, th3);
                } catch (Throwable th4) {
                    C0182K.m370n(th4);
                    th4.printStackTrace();
                }
            }
        }
    }

    /* JADX INFO: renamed from: Ak.v$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC19577F {

        /* JADX INFO: renamed from: a */
        public final AbstractC19577F f679a;

        /* JADX INFO: renamed from: b */
        public final C24728C f680b;

        /* JADX INFO: renamed from: c */
        public IOException f681c;

        /* JADX INFO: renamed from: Ak.v$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a extends AbstractC24750n {
            public a(InterfaceC24744h interfaceC24744h) {
                super(interfaceC24744h);
            }

            @Override // p939wk.AbstractC24750n, p939wk.InterfaceC24734I
            /* JADX INFO: renamed from: m0 */
            public final long mo395m0(C24742f c24742f, long j10) throws IOException {
                try {
                    return super.mo395m0(c24742f, j10);
                } catch (IOException e10) {
                    b.this.f681c = e10;
                    throw e10;
                }
            }
        }

        public b(AbstractC19577F abstractC19577F) {
            this.f679a = abstractC19577F;
            this.f680b = C24758v.m30835b(new a(abstractC19577F.mo394h()));
        }

        @Override // p721jk.AbstractC19577F
        /* JADX INFO: renamed from: b */
        public final long mo392b() {
            return this.f679a.mo392b();
        }

        @Override // p721jk.AbstractC19577F
        /* JADX INFO: renamed from: c */
        public final C19602w mo393c() {
            return this.f679a.mo393c();
        }

        @Override // p721jk.AbstractC19577F, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            this.f679a.close();
        }

        @Override // p721jk.AbstractC19577F
        /* JADX INFO: renamed from: h */
        public final InterfaceC24744h mo394h() {
            return this.f680b;
        }
    }

    /* JADX INFO: renamed from: Ak.v$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends AbstractC19577F {

        /* JADX INFO: renamed from: a */
        public final C19602w f683a;

        /* JADX INFO: renamed from: b */
        public final long f684b;

        public c(C19602w c19602w, long j10) {
            this.f683a = c19602w;
            this.f684b = j10;
        }

        @Override // p721jk.AbstractC19577F
        /* JADX INFO: renamed from: b */
        public final long mo392b() {
            return this.f684b;
        }

        @Override // p721jk.AbstractC19577F
        /* JADX INFO: renamed from: c */
        public final C19602w mo393c() {
            return this.f683a;
        }

        @Override // p721jk.AbstractC19577F
        /* JADX INFO: renamed from: h */
        public final InterfaceC24744h mo394h() {
            throw new IllegalStateException("Cannot read raw response body of a converted body.");
        }
    }

    public C0204v(C0175D c0175d, Object obj, Object[] objArr, InterfaceC19584e.a aVar, InterfaceC0190h<AbstractC19577F, T> interfaceC0190h) {
        this.f668a = c0175d;
        this.f669b = obj;
        this.f670c = objArr;
        this.f671d = aVar;
        this.f672e = interfaceC0190h;
    }

    @Override // p020Ak.InterfaceC0186d
    /* JADX INFO: renamed from: L */
    public final synchronized boolean mo376L() {
        return this.f676j;
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceC19584e m389a() throws IOException {
        C19600u c19600uM26048b;
        C0175D c0175d = this.f668a;
        c0175d.getClass();
        Object[] objArr = this.f670c;
        int length = objArr.length;
        AbstractC0208z<?>[] abstractC0208zArr = c0175d.f572j;
        if (length != abstractC0208zArr.length) {
            throw new IllegalArgumentException(C1592m.m2677b(abstractC0208zArr.length, ")", C2495e.m3981c(length, "Argument count (", ") doesn't match expected count (")));
        }
        C0174C c0174c = new C0174C(c0175d.f565c, c0175d.f564b, c0175d.f566d, c0175d.f567e, c0175d.f568f, c0175d.f569g, c0175d.f570h, c0175d.f571i);
        if (c0175d.f573k) {
            length--;
        }
        ArrayList arrayList = new ArrayList(length);
        for (int i10 = 0; i10 < length; i10++) {
            arrayList.add(objArr[i10]);
            abstractC0208zArr[i10].mo396a(c0174c, objArr[i10]);
        }
        C19600u.a aVar = c0174c.f553d;
        if (aVar != null) {
            c19600uM26048b = aVar.m26048b();
        } else {
            String link = c0174c.f552c;
            C19600u c19600u = c0174c.f551b;
            c19600u.getClass();
            C19981l.m26525g(link, "link");
            C19600u.a aVarM26044g = c19600u.m26044g(link);
            c19600uM26048b = aVarM26044g != null ? aVarM26044g.m26048b() : null;
            if (c19600uM26048b == null) {
                throw new IllegalArgumentException("Malformed URL. Base: " + c19600u + ", Relative: " + c0174c.f552c);
            }
        }
        AbstractC19574C aVar2 = c0174c.f560k;
        if (aVar2 == null) {
            C19596q.a aVar3 = c0174c.f559j;
            if (aVar3 != null) {
                aVar2 = new C19596q(aVar3.f63035a, aVar3.f63036b);
            } else {
                C19603x.a aVar4 = c0174c.f558i;
                if (aVar4 != null) {
                    ArrayList arrayList2 = aVar4.f63082c;
                    if (arrayList2.isEmpty()) {
                        throw new IllegalStateException("Multipart body must have at least one part.");
                    }
                    aVar2 = new C19603x(aVar4.f63080a, aVar4.f63081b, C19958b.m26482x(arrayList2));
                } else if (c0174c.f557h) {
                    aVar2 = AbstractC19574C.a.m25971a(0, null, new byte[0]);
                }
            }
        }
        C19602w c19602w = c0174c.f556g;
        C19599t.a aVar5 = c0174c.f555f;
        if (c19602w != null) {
            if (aVar2 != null) {
                aVar2 = new C0174C.a(aVar2, c19602w);
            } else {
                aVar5.m26028a("Content-Type", c19602w.f63067a);
            }
        }
        C19572A.a aVar6 = c0174c.f554e;
        aVar6.getClass();
        aVar6.f62873a = c19600uM26048b;
        aVar6.m25967e(aVar5.m26032e());
        aVar6.m25968f(c0174c.f550a, aVar2);
        aVar6.m25969g(C0198p.class, new C0198p(this.f669b, c0175d.f563a, arrayList));
        return this.f671d.mo25998a(aVar6.m25964b());
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceC19584e m390b() throws IOException {
        InterfaceC19584e interfaceC19584e = this.f674g;
        if (interfaceC19584e != null) {
            return interfaceC19584e;
        }
        Throwable th2 = this.f675h;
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
            InterfaceC19584e interfaceC19584eM389a = m389a();
            this.f674g = interfaceC19584eM389a;
            return interfaceC19584eM389a;
        } catch (IOException | Error | RuntimeException e10) {
            C0182K.m370n(e10);
            this.f675h = e10;
            throw e10;
        }
    }

    /* JADX INFO: renamed from: c */
    public final C0176E<T> m391c(C19575D c19575d) throws IOException {
        AbstractC19577F abstractC19577F = c19575d.f62888g;
        C19575D.a aVarM25976h = c19575d.m25976h();
        aVarM25976h.f62901g = new c(abstractC19577F.mo393c(), abstractC19577F.mo392b());
        C19575D c19575dM25978a = aVarM25976h.m25978a();
        int i10 = c19575dM25978a.f62885d;
        if (i10 < 200 || i10 >= 300) {
            try {
                C24742f c24742f = new C24742f();
                abstractC19577F.mo394h().mo30730T(c24742f);
                new C19576E(abstractC19577F.mo393c(), abstractC19577F.mo392b(), c24742f);
                if (c19575dM25978a.m25975c()) {
                    throw new IllegalArgumentException("rawResponse should not be successful response");
                }
                C0176E<T> c0176e = new C0176E<>(c19575dM25978a, null);
                abstractC19577F.close();
                return c0176e;
            } catch (Throwable th2) {
                abstractC19577F.close();
                throw th2;
            }
        }
        if (i10 == 204 || i10 == 205) {
            abstractC19577F.close();
            if (c19575dM25978a.m25975c()) {
                return new C0176E<>(c19575dM25978a, null);
            }
            throw new IllegalArgumentException("rawResponse must be successful response");
        }
        b bVar = new b(abstractC19577F);
        try {
            T tConvert = this.f672e.convert(bVar);
            if (c19575dM25978a.m25975c()) {
                return new C0176E<>(c19575dM25978a, tConvert);
            }
            throw new IllegalArgumentException("rawResponse must be successful response");
        } catch (RuntimeException e10) {
            IOException iOException = bVar.f681c;
            if (iOException == null) {
                throw e10;
            }
            throw iOException;
        }
    }

    @Override // p020Ak.InterfaceC0186d
    public final void cancel() {
        InterfaceC19584e interfaceC19584e;
        this.f673f = true;
        synchronized (this) {
            interfaceC19584e = this.f674g;
        }
        if (interfaceC19584e != null) {
            interfaceC19584e.cancel();
        }
    }

    @Override // p020Ak.InterfaceC0186d
    /* JADX INFO: renamed from: clone */
    public final InterfaceC0186d m32308clone() {
        return new C0204v(this.f668a, this.f669b, this.f670c, this.f671d, this.f672e);
    }

    @Override // p020Ak.InterfaceC0186d
    /* JADX INFO: renamed from: d */
    public final C0176E<T> mo377d() throws IOException {
        InterfaceC19584e interfaceC19584eM390b;
        synchronized (this) {
            if (this.f676j) {
                throw new IllegalStateException("Already executed.");
            }
            this.f676j = true;
            interfaceC19584eM390b = m390b();
        }
        if (this.f673f) {
            interfaceC19584eM390b.cancel();
        }
        return m391c(interfaceC19584eM390b.mo25995d());
    }

    @Override // p020Ak.InterfaceC0186d
    public final boolean isCanceled() {
        boolean z10 = true;
        if (this.f673f) {
            return true;
        }
        synchronized (this) {
            try {
                InterfaceC19584e interfaceC19584e = this.f674g;
                if (interfaceC19584e == null || !interfaceC19584e.isCanceled()) {
                    z10 = false;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z10;
    }

    @Override // p020Ak.InterfaceC0186d
    /* JADX INFO: renamed from: l0 */
    public final void mo378l0(InterfaceC0188f<T> interfaceC0188f) {
        InterfaceC19584e interfaceC19584e;
        Throwable th2;
        synchronized (this) {
            try {
                if (this.f676j) {
                    throw new IllegalStateException("Already executed.");
                }
                this.f676j = true;
                interfaceC19584e = this.f674g;
                th2 = this.f675h;
                if (interfaceC19584e == null && th2 == null) {
                    try {
                        InterfaceC19584e interfaceC19584eM389a = m389a();
                        this.f674g = interfaceC19584eM389a;
                        interfaceC19584e = interfaceC19584eM389a;
                    } catch (Throwable th3) {
                        th2 = th3;
                        C0182K.m370n(th2);
                        this.f675h = th2;
                    }
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        if (th2 != null) {
            interfaceC0188f.mo231c(this, th2);
            return;
        }
        if (this.f673f) {
            interfaceC19584e.cancel();
        }
        interfaceC19584e.mo25997z0(new a(interfaceC0188f));
    }

    @Override // p020Ak.InterfaceC0186d
    /* JADX INFO: renamed from: u */
    public final synchronized C19572A mo379u() {
        try {
        } catch (IOException e10) {
            throw new RuntimeException("Unable to create request.", e10);
        }
        return m390b().mo25996u();
    }

    /* JADX INFO: renamed from: clone, reason: collision with other method in class */
    public final Object m32309clone() throws CloneNotSupportedException {
        return new C0204v(this.f668a, this.f669b, this.f670c, this.f671d, this.f672e);
    }
}
