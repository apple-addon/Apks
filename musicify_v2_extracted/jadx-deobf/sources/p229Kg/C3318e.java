package p229Kg;

import android.util.Base64;
import android.util.JsonWriter;
import java.io.IOException;
import java.io.Writer;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import p187Ig.C2397b;
import p187Ig.C2398c;
import p187Ig.InterfaceC2399d;
import p187Ig.InterfaceC2400e;
import p187Ig.InterfaceC2401f;
import p187Ig.InterfaceC2402g;

/* JADX INFO: renamed from: Kg.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3318e implements InterfaceC2400e, InterfaceC2402g {

    /* JADX INFO: renamed from: a */
    public final boolean f11144a = true;

    /* JADX INFO: renamed from: b */
    public final JsonWriter f11145b;

    /* JADX INFO: renamed from: c */
    public final HashMap f11146c;

    /* JADX INFO: renamed from: d */
    public final HashMap f11147d;

    /* JADX INFO: renamed from: e */
    public final C3314a f11148e;

    /* JADX INFO: renamed from: f */
    public final boolean f11149f;

    public C3318e(Writer writer, HashMap map, HashMap map2, C3314a c3314a, boolean z10) {
        this.f11145b = new JsonWriter(writer);
        this.f11146c = map;
        this.f11147d = map2;
        this.f11148e = c3314a;
        this.f11149f = z10;
    }

    @Override // p187Ig.InterfaceC2400e
    /* JADX INFO: renamed from: a */
    public final InterfaceC2400e mo3772a(C2398c c2398c, double d10) throws IOException {
        String str = c2398c.f7712a;
        m5203j();
        JsonWriter jsonWriter = this.f11145b;
        jsonWriter.name(str);
        m5203j();
        jsonWriter.value(d10);
        return this;
    }

    @Override // p187Ig.InterfaceC2400e
    /* JADX INFO: renamed from: b */
    public final InterfaceC2400e mo3773b(C2398c c2398c, long j10) throws IOException {
        String str = c2398c.f7712a;
        m5203j();
        JsonWriter jsonWriter = this.f11145b;
        jsonWriter.name(str);
        m5203j();
        jsonWriter.value(j10);
        return this;
    }

    @Override // p187Ig.InterfaceC2400e
    /* JADX INFO: renamed from: c */
    public final InterfaceC2400e mo3774c(C2398c c2398c, int i10) throws IOException {
        String str = c2398c.f7712a;
        m5203j();
        JsonWriter jsonWriter = this.f11145b;
        jsonWriter.name(str);
        m5203j();
        jsonWriter.value(i10);
        return this;
    }

    @Override // p187Ig.InterfaceC2400e
    /* JADX INFO: renamed from: d */
    public final InterfaceC2400e mo3775d(C2398c c2398c, Object obj) throws IOException {
        m5202i(obj, c2398c.f7712a);
        return this;
    }

    @Override // p187Ig.InterfaceC2400e
    /* JADX INFO: renamed from: e */
    public final InterfaceC2400e mo3776e(C2398c c2398c, boolean z10) throws IOException {
        String str = c2398c.f7712a;
        m5203j();
        JsonWriter jsonWriter = this.f11145b;
        jsonWriter.name(str);
        m5203j();
        jsonWriter.value(z10);
        return this;
    }

    @Override // p187Ig.InterfaceC2402g
    /* JADX INFO: renamed from: f */
    public final InterfaceC2402g mo3777f(String str) throws IOException {
        m5203j();
        this.f11145b.value(str);
        return this;
    }

    @Override // p187Ig.InterfaceC2402g
    /* JADX INFO: renamed from: g */
    public final InterfaceC2402g mo3778g(boolean z10) throws IOException {
        m5203j();
        this.f11145b.value(z10);
        return this;
    }

    /* JADX INFO: renamed from: h */
    public final C3318e m5201h(Object obj) throws IOException {
        JsonWriter jsonWriter = this.f11145b;
        if (obj == null) {
            jsonWriter.nullValue();
            return this;
        }
        if (obj instanceof Number) {
            jsonWriter.value((Number) obj);
            return this;
        }
        if (!obj.getClass().isArray()) {
            if (obj instanceof Collection) {
                jsonWriter.beginArray();
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    m5201h(it.next());
                }
                jsonWriter.endArray();
                return this;
            }
            if (obj instanceof Map) {
                jsonWriter.beginObject();
                for (Map.Entry entry : ((Map) obj).entrySet()) {
                    Object key = entry.getKey();
                    try {
                        m5202i(entry.getValue(), (String) key);
                    } catch (ClassCastException e10) {
                        throw new C2397b(String.format("Only String keys are currently supported in maps, got %s of type %s instead.", key, key.getClass()), e10);
                    }
                }
                jsonWriter.endObject();
                return this;
            }
            InterfaceC2399d interfaceC2399d = (InterfaceC2399d) this.f11146c.get(obj.getClass());
            if (interfaceC2399d != null) {
                jsonWriter.beginObject();
                interfaceC2399d.encode(obj, this);
                jsonWriter.endObject();
                return this;
            }
            InterfaceC2401f interfaceC2401f = (InterfaceC2401f) this.f11147d.get(obj.getClass());
            if (interfaceC2401f != null) {
                interfaceC2401f.encode(obj, this);
                return this;
            }
            if (!(obj instanceof Enum)) {
                jsonWriter.beginObject();
                this.f11148e.encode(obj, this);
                throw null;
            }
            if (obj instanceof InterfaceC3319f) {
                int number = ((InterfaceC3319f) obj).getNumber();
                m5203j();
                jsonWriter.value(number);
                return this;
            }
            String strName = ((Enum) obj).name();
            m5203j();
            jsonWriter.value(strName);
            return this;
        }
        if (obj instanceof byte[]) {
            m5203j();
            jsonWriter.value(Base64.encodeToString((byte[]) obj, 2));
            return this;
        }
        jsonWriter.beginArray();
        int i10 = 0;
        if (obj instanceof int[]) {
            int[] iArr = (int[]) obj;
            int length = iArr.length;
            while (i10 < length) {
                jsonWriter.value(iArr[i10]);
                i10++;
            }
        } else if (obj instanceof long[]) {
            long[] jArr = (long[]) obj;
            int length2 = jArr.length;
            while (i10 < length2) {
                long j10 = jArr[i10];
                m5203j();
                jsonWriter.value(j10);
                i10++;
            }
        } else if (obj instanceof double[]) {
            double[] dArr = (double[]) obj;
            int length3 = dArr.length;
            while (i10 < length3) {
                jsonWriter.value(dArr[i10]);
                i10++;
            }
        } else if (obj instanceof boolean[]) {
            boolean[] zArr = (boolean[]) obj;
            int length4 = zArr.length;
            while (i10 < length4) {
                jsonWriter.value(zArr[i10]);
                i10++;
            }
        } else if (obj instanceof Number[]) {
            Number[] numberArr = (Number[]) obj;
            int length5 = numberArr.length;
            while (i10 < length5) {
                m5201h(numberArr[i10]);
                i10++;
            }
        } else {
            Object[] objArr = (Object[]) obj;
            int length6 = objArr.length;
            while (i10 < length6) {
                m5201h(objArr[i10]);
                i10++;
            }
        }
        jsonWriter.endArray();
        return this;
    }

    /* JADX INFO: renamed from: i */
    public final C3318e m5202i(Object obj, String str) throws IOException {
        boolean z10 = this.f11149f;
        JsonWriter jsonWriter = this.f11145b;
        if (z10) {
            if (obj == null) {
                return this;
            }
            m5203j();
            jsonWriter.name(str);
            m5201h(obj);
            return this;
        }
        m5203j();
        jsonWriter.name(str);
        if (obj == null) {
            jsonWriter.nullValue();
            return this;
        }
        m5201h(obj);
        return this;
    }

    /* JADX INFO: renamed from: j */
    public final void m5203j() throws IOException {
        if (!this.f11144a) {
            throw new IllegalStateException("Parent context used since this context was created. Cannot use this context anymore.");
        }
    }
}
