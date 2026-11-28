package p721jk;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.regex.Pattern;
import kotlin.jvm.internal.C19981l;
import p939wk.C24742f;
import p939wk.C24745i;
import p939wk.InterfaceC24743g;

/* JADX INFO: renamed from: jk.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C19603x extends AbstractC19574C {

    /* JADX INFO: renamed from: e */
    public static final C19602w f63071e;

    /* JADX INFO: renamed from: f */
    public static final C19602w f63072f;

    /* JADX INFO: renamed from: g */
    public static final byte[] f63073g;

    /* JADX INFO: renamed from: h */
    public static final byte[] f63074h;

    /* JADX INFO: renamed from: i */
    public static final byte[] f63075i;

    /* JADX INFO: renamed from: a */
    public final C24745i f63076a;

    /* JADX INFO: renamed from: b */
    public final List<b> f63077b;

    /* JADX INFO: renamed from: c */
    public final C19602w f63078c;

    /* JADX INFO: renamed from: d */
    public long f63079d;

    /* JADX INFO: renamed from: jk.x$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final C24745i f63080a;

        /* JADX INFO: renamed from: b */
        public C19602w f63081b;

        /* JADX INFO: renamed from: c */
        public final ArrayList f63082c;

        public a() {
            String string = UUID.randomUUID().toString();
            C19981l.m26524f(string, "randomUUID().toString()");
            C24745i c24745i = C24745i.f84261d;
            this.f63080a = C24745i.a.m30820c(string);
            this.f63081b = C19603x.f63071e;
            this.f63082c = new ArrayList();
        }
    }

    /* JADX INFO: renamed from: jk.x$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final C19599t f63083a;

        /* JADX INFO: renamed from: b */
        public final AbstractC19574C f63084b;

        public b(C19599t c19599t, AbstractC19574C abstractC19574C) {
            this.f63083a = c19599t;
            this.f63084b = abstractC19574C;
        }
    }

    static {
        Pattern pattern = C19602w.f63065e;
        f63071e = C19602w.a.m26062a("multipart/mixed");
        C19602w.a.m26062a("multipart/alternative");
        C19602w.a.m26062a("multipart/digest");
        C19602w.a.m26062a("multipart/parallel");
        f63072f = C19602w.a.m26062a("multipart/form-data");
        f63073g = new byte[]{58, 32};
        f63074h = new byte[]{13, 10};
        f63075i = new byte[]{45, 45};
    }

    public C19603x(C24745i boundaryByteString, C19602w type, List<b> list) {
        C19981l.m26525g(boundaryByteString, "boundaryByteString");
        C19981l.m26525g(type, "type");
        this.f63076a = boundaryByteString;
        this.f63077b = list;
        Pattern pattern = C19602w.f63065e;
        this.f63078c = C19602w.a.m26062a(type + "; boundary=" + boundaryByteString.m30816A());
        this.f63079d = -1L;
    }

    @Override // p721jk.AbstractC19574C
    /* JADX INFO: renamed from: a */
    public final long mo345a() throws IOException {
        long j10 = this.f63079d;
        if (j10 != -1) {
            return j10;
        }
        long jM26064d = m26064d(null, true);
        this.f63079d = jM26064d;
        return jM26064d;
    }

    @Override // p721jk.AbstractC19574C
    /* JADX INFO: renamed from: b */
    public final C19602w mo346b() {
        return this.f63078c;
    }

    @Override // p721jk.AbstractC19574C
    /* JADX INFO: renamed from: c */
    public final void mo347c(InterfaceC24743g interfaceC24743g) throws IOException {
        m26064d(interfaceC24743g, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: d */
    public final long m26064d(InterfaceC24743g interfaceC24743g, boolean z10) throws IOException {
        C24742f c24742f;
        InterfaceC24743g c24742f2;
        if (z10) {
            c24742f2 = new C24742f();
            c24742f = c24742f2;
        } else {
            c24742f = 0;
            c24742f2 = interfaceC24743g;
        }
        List<b> list = this.f63077b;
        int size = list.size();
        long j10 = 0;
        int i10 = 0;
        while (true) {
            C24745i c24745i = this.f63076a;
            byte[] bArr = f63075i;
            byte[] bArr2 = f63074h;
            if (i10 >= size) {
                C19981l.m26522d(c24742f2);
                c24742f2.mo30721W(bArr);
                c24742f2.mo30722X(c24745i);
                c24742f2.mo30721W(bArr);
                c24742f2.mo30721W(bArr2);
                if (!z10) {
                    return j10;
                }
                C19981l.m26522d(c24742f);
                long j11 = j10 + c24742f.f84259b;
                c24742f.m30790a();
                return j11;
            }
            b bVar = list.get(i10);
            C19599t c19599t = bVar.f63083a;
            C19981l.m26522d(c24742f2);
            c24742f2.mo30721W(bArr);
            c24742f2.mo30722X(c24745i);
            c24742f2.mo30721W(bArr2);
            int size2 = c19599t.size();
            for (int i11 = 0; i11 < size2; i11++) {
                c24742f2.mo30720P(c19599t.m26023e(i11)).mo30721W(f63073g).mo30720P(c19599t.m26026q(i11)).mo30721W(bArr2);
            }
            AbstractC19574C abstractC19574C = bVar.f63084b;
            C19602w c19602wMo346b = abstractC19574C.mo346b();
            if (c19602wMo346b != null) {
                c24742f2.mo30720P("Content-Type: ").mo30720P(c19602wMo346b.f63067a).mo30721W(bArr2);
            }
            long jMo345a = abstractC19574C.mo345a();
            if (jMo345a != -1) {
                c24742f2.mo30720P("Content-Length: ").mo30723Z(jMo345a).mo30721W(bArr2);
            } else if (z10) {
                C19981l.m26522d(c24742f);
                c24742f.m30790a();
                return -1L;
            }
            c24742f2.mo30721W(bArr2);
            if (z10) {
                j10 += jMo345a;
            } else {
                abstractC19574C.mo347c(c24742f2);
            }
            c24742f2.mo30721W(bArr2);
            i10++;
        }
    }
}
