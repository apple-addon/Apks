package Kg;

import Ig.g;
import android.util.Base64;
import android.util.JsonWriter;
import java.io.IOException;
import java.io.Writer;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e implements Ig.e, g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f11019a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final JsonWriter f11020b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f11021c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap f11022d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f11023e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f11024f;

    public e(Writer writer, HashMap map, HashMap map2, a aVar, boolean z10) {
        this.f11020b = new JsonWriter(writer);
        this.f11021c = map;
        this.f11022d = map2;
        this.f11023e = aVar;
        this.f11024f = z10;
    }

    @Override // Ig.e
    public final Ig.e a(Ig.c cVar, double d10) throws IOException {
        String str = cVar.f7631a;
        j();
        JsonWriter jsonWriter = this.f11020b;
        jsonWriter.name(str);
        j();
        jsonWriter.value(d10);
        return this;
    }

    @Override // Ig.e
    public final Ig.e b(Ig.c cVar, long j10) throws IOException {
        String str = cVar.f7631a;
        j();
        JsonWriter jsonWriter = this.f11020b;
        jsonWriter.name(str);
        j();
        jsonWriter.value(j10);
        return this;
    }

    @Override // Ig.e
    public final Ig.e c(Ig.c cVar, int i10) throws IOException {
        String str = cVar.f7631a;
        j();
        JsonWriter jsonWriter = this.f11020b;
        jsonWriter.name(str);
        j();
        jsonWriter.value(i10);
        return this;
    }

    @Override // Ig.e
    public final Ig.e d(Ig.c cVar, Object obj) throws IOException {
        i(obj, cVar.f7631a);
        return this;
    }

    @Override // Ig.e
    public final Ig.e e(Ig.c cVar, boolean z10) throws IOException {
        String str = cVar.f7631a;
        j();
        JsonWriter jsonWriter = this.f11020b;
        jsonWriter.name(str);
        j();
        jsonWriter.value(z10);
        return this;
    }

    @Override // Ig.g
    public final g f(String str) throws IOException {
        j();
        this.f11020b.value(str);
        return this;
    }

    @Override // Ig.g
    public final g g(boolean z10) throws IOException {
        j();
        this.f11020b.value(z10);
        return this;
    }

    public final e h(Object obj) throws IOException {
        JsonWriter jsonWriter = this.f11020b;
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
                    h(it.next());
                }
                jsonWriter.endArray();
                return this;
            }
            if (obj instanceof Map) {
                jsonWriter.beginObject();
                for (Map.Entry entry : ((Map) obj).entrySet()) {
                    Object key = entry.getKey();
                    try {
                        i(entry.getValue(), (String) key);
                    } catch (ClassCastException e10) {
                        throw new Ig.b(String.format("Only String keys are currently supported in maps, got %s of type %s instead.", key, key.getClass()), e10);
                    }
                }
                jsonWriter.endObject();
                return this;
            }
            Ig.d dVar = (Ig.d) this.f11021c.get(obj.getClass());
            if (dVar != null) {
                jsonWriter.beginObject();
                dVar.encode(obj, this);
                jsonWriter.endObject();
                return this;
            }
            Ig.f fVar = (Ig.f) this.f11022d.get(obj.getClass());
            if (fVar != null) {
                fVar.encode(obj, this);
                return this;
            }
            if (!(obj instanceof Enum)) {
                jsonWriter.beginObject();
                this.f11023e.encode(obj, this);
                throw null;
            }
            if (obj instanceof f) {
                int number = ((f) obj).getNumber();
                j();
                jsonWriter.value(number);
                return this;
            }
            String strName = ((Enum) obj).name();
            j();
            jsonWriter.value(strName);
            return this;
        }
        if (obj instanceof byte[]) {
            j();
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
                j();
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
                h(numberArr[i10]);
                i10++;
            }
        } else {
            Object[] objArr = (Object[]) obj;
            int length6 = objArr.length;
            while (i10 < length6) {
                h(objArr[i10]);
                i10++;
            }
        }
        jsonWriter.endArray();
        return this;
    }

    public final e i(Object obj, String str) throws IOException {
        boolean z10 = this.f11024f;
        JsonWriter jsonWriter = this.f11020b;
        if (z10) {
            if (obj == null) {
                return this;
            }
            j();
            jsonWriter.name(str);
            h(obj);
            return this;
        }
        j();
        jsonWriter.name(str);
        if (obj == null) {
            jsonWriter.nullValue();
            return this;
        }
        h(obj);
        return this;
    }

    public final void j() throws IOException {
        if (!this.f11019a) {
            throw new IllegalStateException("Parent context used since this context was created. Cannot use this context anymore.");
        }
    }
}
