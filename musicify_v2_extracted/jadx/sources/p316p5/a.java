package p316p5;

import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f68095a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object[] f68096b;

    /* JADX INFO: renamed from: p5.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0798a {
        public static void a(d dVar, Object[] objArr) {
            if (objArr == null) {
                return;
            }
            int length = objArr.length;
            int i10 = 0;
            while (i10 < length) {
                Object obj = objArr[i10];
                i10++;
                if (obj == null) {
                    dVar.B(i10);
                } else if (obj instanceof byte[]) {
                    dVar.A(i10, (byte[]) obj);
                } else if (obj instanceof Float) {
                    dVar.f(i10, ((Number) obj).floatValue());
                } else if (obj instanceof Double) {
                    dVar.f(i10, ((Number) obj).doubleValue());
                } else if (obj instanceof Long) {
                    dVar.y(i10, ((Number) obj).longValue());
                } else if (obj instanceof Integer) {
                    dVar.y(i10, ((Number) obj).intValue());
                } else if (obj instanceof Short) {
                    dVar.y(i10, ((Number) obj).shortValue());
                } else if (obj instanceof Byte) {
                    dVar.y(i10, ((Number) obj).byteValue());
                } else if (obj instanceof String) {
                    dVar.b0(i10, (String) obj);
                } else {
                    if (!(obj instanceof Boolean)) {
                        throw new IllegalArgumentException("Cannot bind " + obj + " at index " + i10 + " Supported types: Null, ByteArray, Float, Double, Long, Int, Short, Byte, String");
                    }
                    dVar.y(i10, ((Boolean) obj).booleanValue() ? 1L : 0L);
                }
            }
        }
    }

    public a(String query, Object[] objArr) {
        l.g(query, "query");
        this.f68095a = query;
        this.f68096b = objArr;
    }

    @Override // p316p5.e
    public final void a(d dVar) {
        C0798a.a(dVar, this.f68096b);
    }

    @Override // p316p5.e
    public final String b() {
        return this.f68095a;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a(String query) {
        this(query, null);
        l.g(query, "query");
    }
}
