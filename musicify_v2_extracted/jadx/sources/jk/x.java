package jk;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.regex.Pattern;
import wk.C6716f;
import wk.C6719i;
import wk.InterfaceC6717g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class x extends C {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final w f61476e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final w f61477f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final byte[] f61478g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final byte[] f61479h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final byte[] f61480i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C6719i f61481a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<b> f61482b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final w f61483c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f61484d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final C6719i f61485a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public w f61486b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final ArrayList f61487c;

        public a() {
            String string = UUID.randomUUID().toString();
            kotlin.jvm.internal.l.f(string, "randomUUID().toString()");
            C6719i c6719i = C6719i.f82416d;
            this.f61485a = C6719i.a.c(string);
            this.f61486b = x.f61476e;
            this.f61487c = new ArrayList();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final t f61488a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final C f61489b;

        public b(t tVar, C c10) {
            this.f61488a = tVar;
            this.f61489b = c10;
        }
    }

    static {
        Pattern pattern = w.f61470e;
        f61476e = w.a.a("multipart/mixed");
        w.a.a("multipart/alternative");
        w.a.a("multipart/digest");
        w.a.a("multipart/parallel");
        f61477f = w.a.a("multipart/form-data");
        f61478g = new byte[]{58, 32};
        f61479h = new byte[]{13, 10};
        f61480i = new byte[]{45, 45};
    }

    public x(C6719i boundaryByteString, w type, List<b> list) {
        kotlin.jvm.internal.l.g(boundaryByteString, "boundaryByteString");
        kotlin.jvm.internal.l.g(type, "type");
        this.f61481a = boundaryByteString;
        this.f61482b = list;
        Pattern pattern = w.f61470e;
        this.f61483c = w.a.a(type + "; boundary=" + boundaryByteString.A());
        this.f61484d = -1L;
    }

    @Override // jk.C
    public final long a() throws IOException {
        long j10 = this.f61484d;
        if (j10 != -1) {
            return j10;
        }
        long jD = d(null, true);
        this.f61484d = jD;
        return jD;
    }

    @Override // jk.C
    public final w b() {
        return this.f61483c;
    }

    @Override // jk.C
    public final void c(InterfaceC6717g interfaceC6717g) throws IOException {
        d(interfaceC6717g, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long d(InterfaceC6717g interfaceC6717g, boolean z10) throws IOException {
        C6716f c6716f;
        InterfaceC6717g c6716f2;
        if (z10) {
            c6716f2 = new C6716f();
            c6716f = c6716f2;
        } else {
            c6716f = 0;
            c6716f2 = interfaceC6717g;
        }
        List<b> list = this.f61482b;
        int size = list.size();
        long j10 = 0;
        int i10 = 0;
        while (true) {
            C6719i c6719i = this.f61481a;
            byte[] bArr = f61480i;
            byte[] bArr2 = f61479h;
            if (i10 >= size) {
                kotlin.jvm.internal.l.d(c6716f2);
                c6716f2.W(bArr);
                c6716f2.X(c6719i);
                c6716f2.W(bArr);
                c6716f2.W(bArr2);
                if (!z10) {
                    return j10;
                }
                kotlin.jvm.internal.l.d(c6716f);
                long j11 = j10 + c6716f.f82414b;
                c6716f.a();
                return j11;
            }
            b bVar = list.get(i10);
            t tVar = bVar.f61488a;
            kotlin.jvm.internal.l.d(c6716f2);
            c6716f2.W(bArr);
            c6716f2.X(c6719i);
            c6716f2.W(bArr2);
            int size2 = tVar.size();
            for (int i11 = 0; i11 < size2; i11++) {
                c6716f2.P(tVar.e(i11)).W(f61478g).P(tVar.q(i11)).W(bArr2);
            }
            C c10 = bVar.f61489b;
            w wVarB = c10.b();
            if (wVarB != null) {
                c6716f2.P("Content-Type: ").P(wVarB.f61472a).W(bArr2);
            }
            long jA = c10.a();
            if (jA != -1) {
                c6716f2.P("Content-Length: ").Z(jA).W(bArr2);
            } else if (z10) {
                kotlin.jvm.internal.l.d(c6716f);
                c6716f.a();
                return -1L;
            }
            c6716f2.W(bArr2);
            if (z10) {
                j10 += jA;
            } else {
                c10.c(c6716f2);
            }
            c6716f2.W(bArr2);
            i10++;
        }
    }
}
