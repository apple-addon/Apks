package Lg;

import com.google.android.exoplayer2.C;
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

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f implements Ig.e {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Charset f11739f = Charset.forName(C.UTF8_NAME);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Ig.c f11740g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Ig.c f11741h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final e f11742i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public OutputStream f11743a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f11744b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f11745c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final g f11746d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final i f11747e = new i(this);

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f11748a;

        static {
            int[] iArr = new int[d.a.values().length];
            f11748a = iArr;
            try {
                iArr[d.a.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11748a[d.a.SIGNED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f11748a[d.a.FIXED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    static {
        Lg.a aVarB = Lg.a.b();
        aVarB.f11734a = 1;
        f11740g = new Ig.c("key", Hd.b.b(Hd.a.f(d.class, aVarB.a())));
        Lg.a aVarB2 = Lg.a.b();
        aVarB2.f11734a = 2;
        f11741h = new Ig.c("value", Hd.b.b(Hd.a.f(d.class, aVarB2.a())));
        f11742i = new e();
    }

    public f(OutputStream outputStream, HashMap map, HashMap map2, g gVar) {
        this.f11743a = outputStream;
        this.f11744b = map;
        this.f11745c = map2;
        this.f11746d = gVar;
    }

    public static int k(Ig.c cVar) {
        d dVar = (d) ((Annotation) cVar.f7632b.get(d.class));
        if (dVar != null) {
            return ((Lg.a.C0103a) dVar).f11736a;
        }
        throw new Ig.b("Field has no @Protobuf config");
    }

    @Override // Ig.e
    public final Ig.e a(Ig.c cVar, double d10) throws IOException {
        f(cVar, d10, true);
        return this;
    }

    @Override // Ig.e
    public final Ig.e b(Ig.c cVar, long j10) throws IOException {
        h(cVar, j10, true);
        return this;
    }

    @Override // Ig.e
    public final Ig.e c(Ig.c cVar, int i10) throws IOException {
        g(cVar, i10, true);
        return this;
    }

    @Override // Ig.e
    public final Ig.e d(Ig.c cVar, Object obj) throws IOException {
        i(cVar, obj, true);
        return this;
    }

    @Override // Ig.e
    public final Ig.e e(Ig.c cVar, boolean z10) throws IOException {
        g(cVar, z10 ? 1 : 0, true);
        return this;
    }

    public final void f(Ig.c cVar, double d10, boolean z10) throws IOException {
        if (z10 && d10 == 0.0d) {
            return;
        }
        l((k(cVar) << 3) | 1);
        this.f11743a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putDouble(d10).array());
    }

    public final void g(Ig.c cVar, int i10, boolean z10) throws IOException {
        if (z10 && i10 == 0) {
            return;
        }
        d dVar = (d) ((Annotation) cVar.f7632b.get(d.class));
        if (dVar == null) {
            throw new Ig.b("Field has no @Protobuf config");
        }
        Lg.a.C0103a c0103a = (Lg.a.C0103a) dVar;
        int i11 = a.f11748a[c0103a.f11737b.ordinal()];
        int i12 = c0103a.f11736a;
        if (i11 == 1) {
            l(i12 << 3);
            l(i10);
        } else if (i11 == 2) {
            l(i12 << 3);
            l((i10 << 1) ^ (i10 >> 31));
        } else {
            if (i11 != 3) {
                return;
            }
            l((i12 << 3) | 5);
            this.f11743a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putInt(i10).array());
        }
    }

    public final void h(Ig.c cVar, long j10, boolean z10) throws IOException {
        if (z10 && j10 == 0) {
            return;
        }
        d dVar = (d) ((Annotation) cVar.f7632b.get(d.class));
        if (dVar == null) {
            throw new Ig.b("Field has no @Protobuf config");
        }
        Lg.a.C0103a c0103a = (Lg.a.C0103a) dVar;
        int i10 = a.f11748a[c0103a.f11737b.ordinal()];
        int i11 = c0103a.f11736a;
        if (i10 == 1) {
            l(i11 << 3);
            m(j10);
        } else if (i10 == 2) {
            l(i11 << 3);
            m((j10 >> 63) ^ (j10 << 1));
        } else {
            if (i10 != 3) {
                return;
            }
            l((i11 << 3) | 1);
            this.f11743a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(j10).array());
        }
    }

    public final void i(Ig.c cVar, Object obj, boolean z10) throws IOException {
        if (obj == null) {
            return;
        }
        if (obj instanceof CharSequence) {
            CharSequence charSequence = (CharSequence) obj;
            if (z10 && charSequence.length() == 0) {
                return;
            }
            l((k(cVar) << 3) | 2);
            byte[] bytes = charSequence.toString().getBytes(f11739f);
            l(bytes.length);
            this.f11743a.write(bytes);
            return;
        }
        if (obj instanceof Collection) {
            Iterator it = ((Collection) obj).iterator();
            while (it.hasNext()) {
                i(cVar, it.next(), false);
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                j(f11742i, cVar, (Map.Entry) it2.next(), false);
            }
            return;
        }
        if (obj instanceof Double) {
            f(cVar, ((Double) obj).doubleValue(), z10);
            return;
        }
        if (obj instanceof Float) {
            float fFloatValue = ((Float) obj).floatValue();
            if (z10 && fFloatValue == 0.0f) {
                return;
            }
            l((k(cVar) << 3) | 5);
            this.f11743a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putFloat(fFloatValue).array());
            return;
        }
        if (obj instanceof Number) {
            h(cVar, ((Number) obj).longValue(), z10);
            return;
        }
        if (obj instanceof Boolean) {
            g(cVar, ((Boolean) obj).booleanValue() ? 1 : 0, z10);
            return;
        }
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            if (z10 && bArr.length == 0) {
                return;
            }
            l((k(cVar) << 3) | 2);
            l(bArr.length);
            this.f11743a.write(bArr);
            return;
        }
        Ig.d dVar = (Ig.d) this.f11744b.get(obj.getClass());
        if (dVar != null) {
            j(dVar, cVar, obj, z10);
            return;
        }
        Ig.f fVar = (Ig.f) this.f11745c.get(obj.getClass());
        if (fVar != null) {
            i iVar = this.f11747e;
            iVar.f11756a = false;
            iVar.f11758c = cVar;
            iVar.f11757b = z10;
            fVar.encode(obj, iVar);
            return;
        }
        if (obj instanceof c) {
            g(cVar, ((c) obj).getNumber(), true);
        } else if (obj instanceof Enum) {
            g(cVar, ((Enum) obj).ordinal(), true);
        } else {
            j(this.f11746d, cVar, obj, z10);
        }
    }

    public final void j(Ig.d dVar, Ig.c cVar, Object obj, boolean z10) throws IOException {
        b bVar = new b();
        bVar.f11738a = 0L;
        try {
            OutputStream outputStream = this.f11743a;
            this.f11743a = bVar;
            try {
                dVar.encode(obj, this);
                this.f11743a = outputStream;
                long j10 = bVar.f11738a;
                bVar.close();
                if (z10 && j10 == 0) {
                    return;
                }
                l((k(cVar) << 3) | 2);
                m(j10);
                dVar.encode(obj, this);
            } catch (Throwable th2) {
                this.f11743a = outputStream;
                throw th2;
            }
        } catch (Throwable th3) {
            try {
                bVar.close();
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
            }
            throw th3;
        }
    }

    public final void l(int i10) throws IOException {
        while ((i10 & (-128)) != 0) {
            this.f11743a.write((i10 & 127) | 128);
            i10 >>>= 7;
        }
        this.f11743a.write(i10 & 127);
    }

    public final void m(long j10) throws IOException {
        while (((-128) & j10) != 0) {
            this.f11743a.write((((int) j10) & 127) | 128);
            j10 >>>= 7;
        }
        this.f11743a.write(((int) j10) & 127);
    }
}
