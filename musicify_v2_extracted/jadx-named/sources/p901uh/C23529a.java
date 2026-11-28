package p901uh;

import com.fasterxml.jackson.core.C16305i;
import com.fasterxml.jackson.core.EnumC16299c;
import java.io.IOException;
import p035Bd.C0358g;
import p089E1.C0953M;
import p196J4.C2802w1;
import p780nd.C20797a;
import p780nd.C20799c;
import p798od.C21191i;
import p798od.C21197o;
import p798od.C21198p;
import th.C23355m;
import th.InterfaceC23356n;

/* JADX INFO: renamed from: uh.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23529a<T> implements InterfaceC23356n<T> {

    /* JADX INFO: renamed from: b */
    public static final C21198p f78728b = new C21198p();

    /* JADX INFO: renamed from: a */
    public final C21198p f78729a;

    public C23529a() {
        C21198p c21198p = f78728b;
        C0953M.m1673n(c21198p, "ObjectMapper cannot be null.");
        this.f78729a = c21198p;
    }

    /* JADX INFO: renamed from: a */
    public final byte[] m29853a(T t9) throws C16305i {
        byte[] bArr;
        C21198p c21198p = this.f78729a;
        c21198p.getClass();
        C21197o c21197o = c21198p.f69060a;
        C20799c c20799c = new C20799c(c21197o.m20132a());
        try {
            c21198p.m27951a(c21197o.m20133b(c20799c, EnumC16299c.UTF8), t9);
            byte[] bArrM27381c = c20799c.m27381c();
            c20799c.reset();
            C20797a c20797a = c20799c.f67520a;
            if (c20797a != null && (bArr = c20799c.f67523d) != null) {
                c20797a.f67514a[2] = bArr;
                c20799c.f67523d = null;
            }
            return bArrM27381c;
        } catch (C16305i e10) {
            throw e10;
        } catch (IOException e11) {
            throw new C21191i(null, C2802w1.m4655d("Unexpected IOException (of type ", e11.getClass().getName(), "): ", C0358g.m582f(e11)));
        }
    }

    @Override // th.InterfaceC23356n
    public final byte[] serialize(T t9) throws C23355m {
        C0953M.m1673n(t9, "Object to serialize cannot be null.");
        try {
            return m29853a(t9);
        } catch (C16305i e10) {
            throw new C23355m("Unable to serialize object: " + e10.getMessage(), e10);
        }
    }
}
