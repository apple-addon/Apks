package p249Lg;

import com.google.android.exoplayer2.C16311C;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.annotation.Annotation;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import p163Hd.C1938a;
import p163Hd.C1939b;
import p187Ig.C2397b;
import p187Ig.C2398c;
import p187Ig.InterfaceC2399d;
import p187Ig.InterfaceC2400e;
import p187Ig.InterfaceC2401f;

/* JADX INFO: renamed from: Lg.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3538f implements InterfaceC2400e {

    /* JADX INFO: renamed from: f */
    public static final Charset f11875f = Charset.forName(C16311C.UTF8_NAME);

    /* JADX INFO: renamed from: g */
    public static final C2398c f11876g;

    /* JADX INFO: renamed from: h */
    public static final C2398c f11877h;

    /* JADX INFO: renamed from: i */
    public static final C3537e f11878i;

    /* JADX INFO: renamed from: a */
    public OutputStream f11879a;

    /* JADX INFO: renamed from: b */
    public final HashMap f11880b;

    /* JADX INFO: renamed from: c */
    public final HashMap f11881c;

    /* JADX INFO: renamed from: d */
    public final C3539g f11882d;

    /* JADX INFO: renamed from: e */
    public final C3541i f11883e = new C3541i(this);

    /* JADX INFO: renamed from: Lg.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f11884a;

        static {
            int[] iArr = new int[InterfaceC3536d.a.values().length];
            f11884a = iArr;
            try {
                iArr[InterfaceC3536d.a.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11884a[InterfaceC3536d.a.SIGNED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f11884a[InterfaceC3536d.a.FIXED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    static {
        C3533a c3533aM5461b = C3533a.m5461b();
        c3533aM5461b.f11870a = 1;
        f11876g = new C2398c("key", C1939b.m3237b(C1938a.m3235f(InterfaceC3536d.class, c3533aM5461b.m5462a())));
        C3533a c3533aM5461b2 = C3533a.m5461b();
        c3533aM5461b2.f11870a = 2;
        f11877h = new C2398c("value", C1939b.m3237b(C1938a.m3235f(InterfaceC3536d.class, c3533aM5461b2.m5462a())));
        f11878i = new C3537e();
    }

    public C3538f(OutputStream outputStream, HashMap map, HashMap map2, C3539g c3539g) {
        this.f11879a = outputStream;
        this.f11880b = map;
        this.f11881c = map2;
        this.f11882d = c3539g;
    }

    /* JADX INFO: renamed from: k */
    public static int m5463k(C2398c c2398c) {
        InterfaceC3536d interfaceC3536d = (InterfaceC3536d) ((Annotation) c2398c.f7713b.get(InterfaceC3536d.class));
        if (interfaceC3536d != null) {
            return ((C3533a.a) interfaceC3536d).f11872a;
        }
        throw new C2397b("Field has no @Protobuf config");
    }

    @Override // p187Ig.InterfaceC2400e
    /* JADX INFO: renamed from: a */
    public final InterfaceC2400e mo3772a(C2398c c2398c, double d10) throws IOException {
        m5464f(c2398c, d10, true);
        return this;
    }

    @Override // p187Ig.InterfaceC2400e
    /* JADX INFO: renamed from: b */
    public final InterfaceC2400e mo3773b(C2398c c2398c, long j10) throws IOException {
        m5466h(c2398c, j10, true);
        return this;
    }

    @Override // p187Ig.InterfaceC2400e
    /* JADX INFO: renamed from: c */
    public final InterfaceC2400e mo3774c(C2398c c2398c, int i10) throws IOException {
        m5465g(c2398c, i10, true);
        return this;
    }

    @Override // p187Ig.InterfaceC2400e
    /* JADX INFO: renamed from: d */
    public final InterfaceC2400e mo3775d(C2398c c2398c, Object obj) throws IOException {
        m5467i(c2398c, obj, true);
        return this;
    }

    @Override // p187Ig.InterfaceC2400e
    /* JADX INFO: renamed from: e */
    public final InterfaceC2400e mo3776e(C2398c c2398c, boolean z10) throws IOException {
        m5465g(c2398c, z10 ? 1 : 0, true);
        return this;
    }

    /* JADX INFO: renamed from: f */
    public final void m5464f(C2398c c2398c, double d10, boolean z10) throws IOException {
        if (z10 && d10 == 0.0d) {
            return;
        }
        m5469l((m5463k(c2398c) << 3) | 1);
        this.f11879a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putDouble(d10).array());
    }

    /* JADX INFO: renamed from: g */
    public final void m5465g(C2398c c2398c, int i10, boolean z10) throws IOException {
        if (z10 && i10 == 0) {
            return;
        }
        InterfaceC3536d interfaceC3536d = (InterfaceC3536d) ((Annotation) c2398c.f7713b.get(InterfaceC3536d.class));
        if (interfaceC3536d == null) {
            throw new C2397b("Field has no @Protobuf config");
        }
        C3533a.a aVar = (C3533a.a) interfaceC3536d;
        int i11 = a.f11884a[aVar.f11873b.ordinal()];
        int i12 = aVar.f11872a;
        if (i11 == 1) {
            m5469l(i12 << 3);
            m5469l(i10);
        } else if (i11 == 2) {
            m5469l(i12 << 3);
            m5469l((i10 << 1) ^ (i10 >> 31));
        } else {
            if (i11 != 3) {
                return;
            }
            m5469l((i12 << 3) | 5);
            this.f11879a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putInt(i10).array());
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m5466h(C2398c c2398c, long j10, boolean z10) throws IOException {
        if (z10 && j10 == 0) {
            return;
        }
        InterfaceC3536d interfaceC3536d = (InterfaceC3536d) ((Annotation) c2398c.f7713b.get(InterfaceC3536d.class));
        if (interfaceC3536d == null) {
            throw new C2397b("Field has no @Protobuf config");
        }
        C3533a.a aVar = (C3533a.a) interfaceC3536d;
        int i10 = a.f11884a[aVar.f11873b.ordinal()];
        int i11 = aVar.f11872a;
        if (i10 == 1) {
            m5469l(i11 << 3);
            m5470m(j10);
        } else if (i10 == 2) {
            m5469l(i11 << 3);
            m5470m((j10 >> 63) ^ (j10 << 1));
        } else {
            if (i10 != 3) {
                return;
            }
            m5469l((i11 << 3) | 1);
            this.f11879a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(j10).array());
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m5467i(C2398c c2398c, Object obj, boolean z10) throws IOException {
        if (obj == null) {
            return;
        }
        if (obj instanceof CharSequence) {
            CharSequence charSequence = (CharSequence) obj;
            if (z10 && charSequence.length() == 0) {
                return;
            }
            m5469l((m5463k(c2398c) << 3) | 2);
            byte[] bytes = charSequence.toString().getBytes(f11875f);
            m5469l(bytes.length);
            this.f11879a.write(bytes);
            return;
        }
        if (obj instanceof Collection) {
            Iterator it = ((Collection) obj).iterator();
            while (it.hasNext()) {
                m5467i(c2398c, it.next(), false);
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                m5468j(f11878i, c2398c, (Map.Entry) it2.next(), false);
            }
            return;
        }
        if (obj instanceof Double) {
            m5464f(c2398c, ((Double) obj).doubleValue(), z10);
            return;
        }
        if (obj instanceof Float) {
            float fFloatValue = ((Float) obj).floatValue();
            if (z10 && fFloatValue == 0.0f) {
                return;
            }
            m5469l((m5463k(c2398c) << 3) | 5);
            this.f11879a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putFloat(fFloatValue).array());
            return;
        }
        if (obj instanceof Number) {
            m5466h(c2398c, ((Number) obj).longValue(), z10);
            return;
        }
        if (obj instanceof Boolean) {
            m5465g(c2398c, ((Boolean) obj).booleanValue() ? 1 : 0, z10);
            return;
        }
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            if (z10 && bArr.length == 0) {
                return;
            }
            m5469l((m5463k(c2398c) << 3) | 2);
            m5469l(bArr.length);
            this.f11879a.write(bArr);
            return;
        }
        InterfaceC2399d interfaceC2399d = (InterfaceC2399d) this.f11880b.get(obj.getClass());
        if (interfaceC2399d != null) {
            m5468j(interfaceC2399d, c2398c, obj, z10);
            return;
        }
        InterfaceC2401f interfaceC2401f = (InterfaceC2401f) this.f11881c.get(obj.getClass());
        if (interfaceC2401f != null) {
            C3541i c3541i = this.f11883e;
            c3541i.f11892a = false;
            c3541i.f11894c = c2398c;
            c3541i.f11893b = z10;
            interfaceC2401f.encode(obj, c3541i);
            return;
        }
        if (obj instanceof InterfaceC3535c) {
            m5465g(c2398c, ((InterfaceC3535c) obj).getNumber(), true);
        } else if (obj instanceof Enum) {
            m5465g(c2398c, ((Enum) obj).ordinal(), true);
        } else {
            m5468j(this.f11882d, c2398c, obj, z10);
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m5468j(InterfaceC2399d interfaceC2399d, C2398c c2398c, Object obj, boolean z10) throws IOException {
        C3534b c3534b = new C3534b();
        c3534b.f11874a = 0L;
        try {
            OutputStream outputStream = this.f11879a;
            this.f11879a = c3534b;
            try {
                interfaceC2399d.encode(obj, this);
                this.f11879a = outputStream;
                long j10 = c3534b.f11874a;
                c3534b.close();
                if (z10 && j10 == 0) {
                    return;
                }
                m5469l((m5463k(c2398c) << 3) | 2);
                m5470m(j10);
                interfaceC2399d.encode(obj, this);
            } catch (Throwable th2) {
                this.f11879a = outputStream;
                throw th2;
            }
        } catch (Throwable th3) {
            try {
                c3534b.close();
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
            }
            throw th3;
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m5469l(int i10) throws IOException {
        while ((i10 & (-128)) != 0) {
            this.f11879a.write((i10 & 127) | 128);
            i10 >>>= 7;
        }
        this.f11879a.write(i10 & 127);
    }

    /* JADX INFO: renamed from: m */
    public final void m5470m(long j10) throws IOException {
        while (((-128) & j10) != 0) {
            this.f11879a.write((((int) j10) & 127) | 128);
            j10 >>>= 7;
        }
        this.f11879a.write(((int) j10) & 127);
    }
}
