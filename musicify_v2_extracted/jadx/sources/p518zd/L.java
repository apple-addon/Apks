package p518zd;

import Ad.n;
import com.fasterxml.jackson.core.k;
import java.io.IOException;
import java.util.HashMap;
import p303od.l;
import p303od.v;
import p303od.w;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class L {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap<String, l<?>> f87379a;

    /* JADX INFO: compiled from: MusicApp */
    @p323pd.a
    public static class b extends U<char[]> {
        @Override // p303od.l
        public final boolean d(Object obj, w wVar) {
            return ((char[]) obj).length == 0;
        }

        @Override // p303od.l
        public final void f(Object obj, com.fasterxml.jackson.core.f fVar, w wVar) throws IOException {
            char[] cArr = (char[]) obj;
            boolean zJ = wVar.f67407a.j(v.WRITE_CHAR_ARRAYS_AS_JSON_ARRAYS);
            if (!zJ) {
                fVar.z0(cArr, 0, cArr.length);
                return;
            }
            int length = cArr.length;
            fVar.e0();
            fVar.h(cArr);
            int length2 = cArr.length;
            for (int i10 = 0; i10 < length2; i10++) {
                fVar.z0(cArr, i10, 1);
            }
            fVar.l();
        }

        @Override // p303od.l
        public final void g(Object obj, com.fasterxml.jackson.core.f fVar, w wVar, p440vd.d dVar) throws IOException {
            p264md.a aVarE;
            char[] cArr = (char[]) obj;
            boolean zJ = wVar.f67407a.j(v.WRITE_CHAR_ARRAYS_AS_JSON_ARRAYS);
            if (zJ) {
                aVarE = dVar.e(fVar, dVar.d(cArr, k.START_ARRAY));
                int length = cArr.length;
                for (int i10 = 0; i10 < length; i10++) {
                    fVar.z0(cArr, i10, 1);
                }
            } else {
                aVarE = dVar.e(fVar, dVar.d(cArr, k.VALUE_STRING));
                fVar.z0(cArr, 0, cArr.length);
            }
            dVar.f(fVar, aVarE);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p323pd.a
    public static class d extends h<float[]> {
        static {
            n.f463c.getClass();
            n.i(Float.TYPE);
        }

        @Override // p303od.l
        public final boolean d(Object obj, w wVar) {
            return ((float[]) obj).length == 0;
        }

        @Override // p303od.l
        public final void f(Object obj, com.fasterxml.jackson.core.f fVar, w wVar) throws IOException {
            float[] fArr = (float[]) obj;
            int i10 = 0;
            if (fArr.length == 1 && p(wVar)) {
                int length = fArr.length;
                while (i10 < length) {
                    fVar.t(fArr[i10]);
                    i10++;
                }
                return;
            }
            fVar.e0();
            fVar.h(fArr);
            int length2 = fArr.length;
            while (i10 < length2) {
                fVar.t(fArr[i10]);
                i10++;
            }
            fVar.l();
        }

        @Override // p518zd.AbstractC7060a
        public final l<?> q(p303od.c cVar, Boolean bool) {
            return new d(this, cVar, bool);
        }

        @Override // p518zd.AbstractC7060a
        public final void r(Object obj, com.fasterxml.jackson.core.f fVar, w wVar) throws IOException {
            for (float f10 : (float[]) obj) {
                fVar.t(f10);
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p323pd.a
    public static class f extends h<long[]> {
        static {
            n.f463c.getClass();
            n.i(Long.TYPE);
        }

        @Override // p303od.l
        public final boolean d(Object obj, w wVar) {
            return ((long[]) obj).length == 0;
        }

        @Override // p303od.l
        public final void f(Object obj, com.fasterxml.jackson.core.f fVar, w wVar) throws IOException {
            long[] jArr = (long[]) obj;
            int i10 = 0;
            if (jArr.length == 1 && p(wVar)) {
                int length = jArr.length;
                while (i10 < length) {
                    fVar.v(jArr[i10]);
                    i10++;
                }
                return;
            }
            fVar.h(jArr);
            int length2 = jArr.length;
            com.fasterxml.jackson.core.f.b(jArr.length, length2);
            fVar.e0();
            while (i10 < length2) {
                fVar.v(jArr[i10]);
                i10++;
            }
            fVar.l();
        }

        @Override // p518zd.AbstractC7060a
        public final l<?> q(p303od.c cVar, Boolean bool) {
            return new f(this, cVar, bool);
        }

        @Override // p518zd.AbstractC7060a
        public final void r(Object obj, com.fasterxml.jackson.core.f fVar, w wVar) throws IOException {
            for (long j10 : (long[]) obj) {
                fVar.v(j10);
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p323pd.a
    public static class g extends h<short[]> {
        static {
            n.f463c.getClass();
            n.i(Short.TYPE);
        }

        @Override // p303od.l
        public final boolean d(Object obj, w wVar) {
            return ((short[]) obj).length == 0;
        }

        @Override // p303od.l
        public final void f(Object obj, com.fasterxml.jackson.core.f fVar, w wVar) throws IOException {
            short[] sArr = (short[]) obj;
            int i10 = 0;
            if (sArr.length == 1 && p(wVar)) {
                int length = sArr.length;
                while (i10 < length) {
                    fVar.u(sArr[i10]);
                    i10++;
                }
                return;
            }
            fVar.e0();
            fVar.h(sArr);
            int length2 = sArr.length;
            while (i10 < length2) {
                fVar.u(sArr[i10]);
                i10++;
            }
            fVar.l();
        }

        @Override // p518zd.AbstractC7060a
        public final l<?> q(p303od.c cVar, Boolean bool) {
            return new g(this, cVar, bool);
        }

        @Override // p518zd.AbstractC7060a
        public final void r(Object obj, com.fasterxml.jackson.core.f fVar, w wVar) throws IOException {
            for (short s10 : (short[]) obj) {
                fVar.u(s10);
            }
        }
    }

    static {
        HashMap<String, l<?>> map = new HashMap<>();
        f87379a = map;
        map.put(boolean[].class.getName(), new a(boolean[].class));
        map.put(byte[].class.getName(), new C7065f(byte[].class));
        map.put(char[].class.getName(), new b(char[].class));
        map.put(short[].class.getName(), new g(short[].class));
        map.put(int[].class.getName(), new e(int[].class));
        map.put(long[].class.getName(), new f(long[].class));
        map.put(float[].class.getName(), new d(float[].class));
        map.put(double[].class.getName(), new c(double[].class));
    }

    /* JADX INFO: compiled from: MusicApp */
    @p323pd.a
    public static class a extends AbstractC7060a<boolean[]> {
        static {
            n.f463c.getClass();
            n.i(Boolean.class);
        }

        @Override // p303od.l
        public final boolean d(Object obj, w wVar) {
            return ((boolean[]) obj).length == 0;
        }

        @Override // p303od.l
        public final void f(Object obj, com.fasterxml.jackson.core.f fVar, w wVar) throws IOException {
            boolean[] zArr = (boolean[]) obj;
            int i10 = 0;
            if (zArr.length == 1 && p(wVar)) {
                int length = zArr.length;
                while (i10 < length) {
                    fVar.k(zArr[i10]);
                    i10++;
                }
                return;
            }
            fVar.e0();
            fVar.h(zArr);
            int length2 = zArr.length;
            while (i10 < length2) {
                fVar.k(zArr[i10]);
                i10++;
            }
            fVar.l();
        }

        @Override // p518zd.AbstractC7060a
        public final l<?> q(p303od.c cVar, Boolean bool) {
            return new a(this, cVar, bool);
        }

        @Override // p518zd.AbstractC7060a
        public final void r(boolean[] zArr, com.fasterxml.jackson.core.f fVar, w wVar) throws IOException {
            for (boolean z10 : zArr) {
                fVar.k(z10);
            }
        }

        @Override // p478xd.g
        public final p478xd.g<?> o(p440vd.d dVar) {
            return this;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p323pd.a
    public static class c extends AbstractC7060a<double[]> {
        static {
            n.f463c.getClass();
            n.i(Double.TYPE);
        }

        @Override // p303od.l
        public final boolean d(Object obj, w wVar) {
            return ((double[]) obj).length == 0;
        }

        @Override // p303od.l
        public final void f(Object obj, com.fasterxml.jackson.core.f fVar, w wVar) throws IOException {
            double[] dArr = (double[]) obj;
            int i10 = 0;
            if (dArr.length == 1 && p(wVar)) {
                int length = dArr.length;
                while (i10 < length) {
                    fVar.r(dArr[i10]);
                    i10++;
                }
                return;
            }
            fVar.h(dArr);
            int length2 = dArr.length;
            com.fasterxml.jackson.core.f.b(dArr.length, length2);
            fVar.e0();
            while (i10 < length2) {
                fVar.r(dArr[i10]);
                i10++;
            }
            fVar.l();
        }

        @Override // p518zd.AbstractC7060a
        public final l<?> q(p303od.c cVar, Boolean bool) {
            return new c(this, cVar, bool);
        }

        @Override // p518zd.AbstractC7060a
        public final void r(double[] dArr, com.fasterxml.jackson.core.f fVar, w wVar) throws IOException {
            for (double d10 : dArr) {
                fVar.r(d10);
            }
        }

        @Override // p478xd.g
        public final p478xd.g<?> o(p440vd.d dVar) {
            return this;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p323pd.a
    public static class e extends AbstractC7060a<int[]> {
        static {
            n.f463c.getClass();
            n.i(Integer.TYPE);
        }

        @Override // p303od.l
        public final boolean d(Object obj, w wVar) {
            return ((int[]) obj).length == 0;
        }

        @Override // p303od.l
        public final void f(Object obj, com.fasterxml.jackson.core.f fVar, w wVar) throws IOException {
            int[] iArr = (int[]) obj;
            int i10 = 0;
            if (iArr.length == 1 && p(wVar)) {
                int length = iArr.length;
                while (i10 < length) {
                    fVar.u(iArr[i10]);
                    i10++;
                }
                return;
            }
            fVar.h(iArr);
            int length2 = iArr.length;
            com.fasterxml.jackson.core.f.b(iArr.length, length2);
            fVar.e0();
            while (i10 < length2) {
                fVar.u(iArr[i10]);
                i10++;
            }
            fVar.l();
        }

        @Override // p518zd.AbstractC7060a
        public final l<?> q(p303od.c cVar, Boolean bool) {
            return new e(this, cVar, bool);
        }

        @Override // p518zd.AbstractC7060a
        public final void r(int[] iArr, com.fasterxml.jackson.core.f fVar, w wVar) throws IOException {
            for (int i10 : iArr) {
                fVar.u(i10);
            }
        }

        @Override // p478xd.g
        public final p478xd.g<?> o(p440vd.d dVar) {
            return this;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class h<T> extends AbstractC7060a<T> {
        @Override // p478xd.g
        public final p478xd.g<?> o(p440vd.d dVar) {
            return this;
        }
    }
}
