package p812p5;

import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: p5.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21517a implements InterfaceC21521e {

    /* JADX INFO: renamed from: a */
    public final String f69782a;

    /* JADX INFO: renamed from: b */
    public final Object[] f69783b;

    /* JADX INFO: renamed from: p5.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static void m28207a(InterfaceC21520d interfaceC21520d, Object[] objArr) {
            if (objArr == null) {
                return;
            }
            int length = objArr.length;
            int i10 = 0;
            while (i10 < length) {
                Object obj = objArr[i10];
                i10++;
                if (obj == null) {
                    interfaceC21520d.mo13805B(i10);
                } else if (obj instanceof byte[]) {
                    interfaceC21520d.mo13804A(i10, (byte[]) obj);
                } else if (obj instanceof Float) {
                    interfaceC21520d.mo13807f(i10, ((Number) obj).floatValue());
                } else if (obj instanceof Double) {
                    interfaceC21520d.mo13807f(i10, ((Number) obj).doubleValue());
                } else if (obj instanceof Long) {
                    interfaceC21520d.mo13808y(i10, ((Number) obj).longValue());
                } else if (obj instanceof Integer) {
                    interfaceC21520d.mo13808y(i10, ((Number) obj).intValue());
                } else if (obj instanceof Short) {
                    interfaceC21520d.mo13808y(i10, ((Number) obj).shortValue());
                } else if (obj instanceof Byte) {
                    interfaceC21520d.mo13808y(i10, ((Number) obj).byteValue());
                } else if (obj instanceof String) {
                    interfaceC21520d.mo13806b0(i10, (String) obj);
                } else {
                    if (!(obj instanceof Boolean)) {
                        throw new IllegalArgumentException("Cannot bind " + obj + " at index " + i10 + " Supported types: Null, ByteArray, Float, Double, Long, Int, Short, Byte, String");
                    }
                    interfaceC21520d.mo13808y(i10, ((Boolean) obj).booleanValue() ? 1L : 0L);
                }
            }
        }
    }

    public C21517a(String query, Object[] objArr) {
        C19981l.m26525g(query, "query");
        this.f69782a = query;
        this.f69783b = objArr;
    }

    @Override // p812p5.InterfaceC21521e
    /* JADX INFO: renamed from: a */
    public final void mo13809a(InterfaceC21520d interfaceC21520d) {
        a.m28207a(interfaceC21520d, this.f69783b);
    }

    @Override // p812p5.InterfaceC21521e
    /* JADX INFO: renamed from: b */
    public final String mo13810b() {
        return this.f69782a;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C21517a(String query) {
        this(query, null);
        C19981l.m26525g(query, "query");
    }
}
