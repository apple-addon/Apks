package p996zd;

import com.fasterxml.jackson.core.AbstractC16302f;
import com.fasterxml.jackson.core.EnumC16307k;
import java.io.IOException;
import java.util.HashMap;
import md.C20652a;
import p013Ad.C0128n;
import p798od.AbstractC21194l;
import p798od.AbstractC21205w;
import p798od.EnumC21204v;
import p798od.InterfaceC21185c;
import p818pd.InterfaceC21625a;
import p915vd.AbstractC23742d;
import p954xd.AbstractC25104g;

/* JADX INFO: renamed from: zd.L */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25805L {

    /* JADX INFO: renamed from: a */
    public static final HashMap<String, AbstractC21194l<?>> f89326a;

    /* JADX INFO: renamed from: zd.L$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC21625a
    public static class b extends AbstractC25813U<char[]> {
        @Override // p798od.AbstractC21194l
        /* JADX INFO: renamed from: d */
        public final boolean mo27945d(Object obj, AbstractC21205w abstractC21205w) {
            return ((char[]) obj).length == 0;
        }

        @Override // p798od.AbstractC21194l
        /* JADX INFO: renamed from: f */
        public final void mo27947f(Object obj, AbstractC16302f abstractC16302f, AbstractC21205w abstractC21205w) throws IOException {
            char[] cArr = (char[]) obj;
            boolean zM27962j = abstractC21205w.f69085a.m27962j(EnumC21204v.WRITE_CHAR_ARRAYS_AS_JSON_ARRAYS);
            if (!zM27962j) {
                abstractC16302f.mo647z0(cArr, 0, cArr.length);
                return;
            }
            int length = cArr.length;
            abstractC16302f.mo627e0();
            abstractC16302f.mo20139h(cArr);
            int length2 = cArr.length;
            for (int i10 = 0; i10 < length2; i10++) {
                abstractC16302f.mo647z0(cArr, i10, 1);
            }
            abstractC16302f.mo632l();
        }

        @Override // p798od.AbstractC21194l
        /* JADX INFO: renamed from: g */
        public final void mo27948g(Object obj, AbstractC16302f abstractC16302f, AbstractC21205w abstractC21205w, AbstractC23742d abstractC23742d) throws IOException {
            C20652a c20652aMo30095e;
            char[] cArr = (char[]) obj;
            boolean zM27962j = abstractC21205w.f69085a.m27962j(EnumC21204v.WRITE_CHAR_ARRAYS_AS_JSON_ARRAYS);
            if (zM27962j) {
                c20652aMo30095e = abstractC23742d.mo30095e(abstractC16302f, abstractC23742d.m30094d(cArr, EnumC16307k.START_ARRAY));
                int length = cArr.length;
                for (int i10 = 0; i10 < length; i10++) {
                    abstractC16302f.mo647z0(cArr, i10, 1);
                }
            } else {
                c20652aMo30095e = abstractC23742d.mo30095e(abstractC16302f, abstractC23742d.m30094d(cArr, EnumC16307k.VALUE_STRING));
                abstractC16302f.mo647z0(cArr, 0, cArr.length);
            }
            abstractC23742d.mo30096f(abstractC16302f, c20652aMo30095e);
        }
    }

    /* JADX INFO: renamed from: zd.L$d */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC21625a
    public static class d extends h<float[]> {
        static {
            C0128n.f433c.getClass();
            C0128n.m300i(Float.TYPE);
        }

        @Override // p798od.AbstractC21194l
        /* JADX INFO: renamed from: d */
        public final boolean mo27945d(Object obj, AbstractC21205w abstractC21205w) {
            return ((float[]) obj).length == 0;
        }

        @Override // p798od.AbstractC21194l
        /* JADX INFO: renamed from: f */
        public final void mo27947f(Object obj, AbstractC16302f abstractC16302f, AbstractC21205w abstractC21205w) throws IOException {
            float[] fArr = (float[]) obj;
            int i10 = 0;
            if (fArr.length == 1 && m32216p(abstractC21205w)) {
                int length = fArr.length;
                while (i10 < length) {
                    abstractC16302f.mo640t(fArr[i10]);
                    i10++;
                }
                return;
            }
            abstractC16302f.mo627e0();
            abstractC16302f.mo20139h(fArr);
            int length2 = fArr.length;
            while (i10 < length2) {
                abstractC16302f.mo640t(fArr[i10]);
                i10++;
            }
            abstractC16302f.mo632l();
        }

        @Override // p996zd.AbstractC25819a
        /* JADX INFO: renamed from: q */
        public final AbstractC21194l<?> mo31406q(InterfaceC21185c interfaceC21185c, Boolean bool) {
            return new d(this, interfaceC21185c, bool);
        }

        @Override // p996zd.AbstractC25819a
        /* JADX INFO: renamed from: r */
        public final void mo31407r(Object obj, AbstractC16302f abstractC16302f, AbstractC21205w abstractC21205w) throws IOException {
            for (float f10 : (float[]) obj) {
                abstractC16302f.mo640t(f10);
            }
        }
    }

    /* JADX INFO: renamed from: zd.L$f */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC21625a
    public static class f extends h<long[]> {
        static {
            C0128n.f433c.getClass();
            C0128n.m300i(Long.TYPE);
        }

        @Override // p798od.AbstractC21194l
        /* JADX INFO: renamed from: d */
        public final boolean mo27945d(Object obj, AbstractC21205w abstractC21205w) {
            return ((long[]) obj).length == 0;
        }

        @Override // p798od.AbstractC21194l
        /* JADX INFO: renamed from: f */
        public final void mo27947f(Object obj, AbstractC16302f abstractC16302f, AbstractC21205w abstractC21205w) throws IOException {
            long[] jArr = (long[]) obj;
            int i10 = 0;
            if (jArr.length == 1 && m32216p(abstractC21205w)) {
                int length = jArr.length;
                while (i10 < length) {
                    abstractC16302f.mo642v(jArr[i10]);
                    i10++;
                }
                return;
            }
            abstractC16302f.mo20139h(jArr);
            int length2 = jArr.length;
            AbstractC16302f.m20136b(jArr.length, length2);
            abstractC16302f.mo627e0();
            while (i10 < length2) {
                abstractC16302f.mo642v(jArr[i10]);
                i10++;
            }
            abstractC16302f.mo632l();
        }

        @Override // p996zd.AbstractC25819a
        /* JADX INFO: renamed from: q */
        public final AbstractC21194l<?> mo31406q(InterfaceC21185c interfaceC21185c, Boolean bool) {
            return new f(this, interfaceC21185c, bool);
        }

        @Override // p996zd.AbstractC25819a
        /* JADX INFO: renamed from: r */
        public final void mo31407r(Object obj, AbstractC16302f abstractC16302f, AbstractC21205w abstractC21205w) throws IOException {
            for (long j10 : (long[]) obj) {
                abstractC16302f.mo642v(j10);
            }
        }
    }

    /* JADX INFO: renamed from: zd.L$g */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC21625a
    public static class g extends h<short[]> {
        static {
            C0128n.f433c.getClass();
            C0128n.m300i(Short.TYPE);
        }

        @Override // p798od.AbstractC21194l
        /* JADX INFO: renamed from: d */
        public final boolean mo27945d(Object obj, AbstractC21205w abstractC21205w) {
            return ((short[]) obj).length == 0;
        }

        @Override // p798od.AbstractC21194l
        /* JADX INFO: renamed from: f */
        public final void mo27947f(Object obj, AbstractC16302f abstractC16302f, AbstractC21205w abstractC21205w) throws IOException {
            short[] sArr = (short[]) obj;
            int i10 = 0;
            if (sArr.length == 1 && m32216p(abstractC21205w)) {
                int length = sArr.length;
                while (i10 < length) {
                    abstractC16302f.mo641u(sArr[i10]);
                    i10++;
                }
                return;
            }
            abstractC16302f.mo627e0();
            abstractC16302f.mo20139h(sArr);
            int length2 = sArr.length;
            while (i10 < length2) {
                abstractC16302f.mo641u(sArr[i10]);
                i10++;
            }
            abstractC16302f.mo632l();
        }

        @Override // p996zd.AbstractC25819a
        /* JADX INFO: renamed from: q */
        public final AbstractC21194l<?> mo31406q(InterfaceC21185c interfaceC21185c, Boolean bool) {
            return new g(this, interfaceC21185c, bool);
        }

        @Override // p996zd.AbstractC25819a
        /* JADX INFO: renamed from: r */
        public final void mo31407r(Object obj, AbstractC16302f abstractC16302f, AbstractC21205w abstractC21205w) throws IOException {
            for (short s10 : (short[]) obj) {
                abstractC16302f.mo641u(s10);
            }
        }
    }

    static {
        HashMap<String, AbstractC21194l<?>> map = new HashMap<>();
        f89326a = map;
        map.put(boolean[].class.getName(), new a(boolean[].class));
        map.put(byte[].class.getName(), new C25824f(byte[].class));
        map.put(char[].class.getName(), new b(char[].class));
        map.put(short[].class.getName(), new g(short[].class));
        map.put(int[].class.getName(), new e(int[].class));
        map.put(long[].class.getName(), new f(long[].class));
        map.put(float[].class.getName(), new d(float[].class));
        map.put(double[].class.getName(), new c(double[].class));
    }

    /* JADX INFO: renamed from: zd.L$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC21625a
    public static class a extends AbstractC25819a<boolean[]> {
        static {
            C0128n.f433c.getClass();
            C0128n.m300i(Boolean.class);
        }

        @Override // p798od.AbstractC21194l
        /* JADX INFO: renamed from: d */
        public final boolean mo27945d(Object obj, AbstractC21205w abstractC21205w) {
            return ((boolean[]) obj).length == 0;
        }

        @Override // p798od.AbstractC21194l
        /* JADX INFO: renamed from: f */
        public final void mo27947f(Object obj, AbstractC16302f abstractC16302f, AbstractC21205w abstractC21205w) throws IOException {
            boolean[] zArr = (boolean[]) obj;
            int i10 = 0;
            if (zArr.length == 1 && m32216p(abstractC21205w)) {
                int length = zArr.length;
                while (i10 < length) {
                    abstractC16302f.mo631k(zArr[i10]);
                    i10++;
                }
                return;
            }
            abstractC16302f.mo627e0();
            abstractC16302f.mo20139h(zArr);
            int length2 = zArr.length;
            while (i10 < length2) {
                abstractC16302f.mo631k(zArr[i10]);
                i10++;
            }
            abstractC16302f.mo632l();
        }

        @Override // p996zd.AbstractC25819a
        /* JADX INFO: renamed from: q */
        public final AbstractC21194l<?> mo31406q(InterfaceC21185c interfaceC21185c, Boolean bool) {
            return new a(this, interfaceC21185c, bool);
        }

        @Override // p996zd.AbstractC25819a
        /* JADX INFO: renamed from: r */
        public final void mo31407r(boolean[] zArr, AbstractC16302f abstractC16302f, AbstractC21205w abstractC21205w) throws IOException {
            for (boolean z10 : zArr) {
                abstractC16302f.mo631k(z10);
            }
        }

        @Override // p954xd.AbstractC25104g
        /* JADX INFO: renamed from: o */
        public final AbstractC25104g<?> mo31214o(AbstractC23742d abstractC23742d) {
            return this;
        }
    }

    /* JADX INFO: renamed from: zd.L$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC21625a
    public static class c extends AbstractC25819a<double[]> {
        static {
            C0128n.f433c.getClass();
            C0128n.m300i(Double.TYPE);
        }

        @Override // p798od.AbstractC21194l
        /* JADX INFO: renamed from: d */
        public final boolean mo27945d(Object obj, AbstractC21205w abstractC21205w) {
            return ((double[]) obj).length == 0;
        }

        @Override // p798od.AbstractC21194l
        /* JADX INFO: renamed from: f */
        public final void mo27947f(Object obj, AbstractC16302f abstractC16302f, AbstractC21205w abstractC21205w) throws IOException {
            double[] dArr = (double[]) obj;
            int i10 = 0;
            if (dArr.length == 1 && m32216p(abstractC21205w)) {
                int length = dArr.length;
                while (i10 < length) {
                    abstractC16302f.mo639r(dArr[i10]);
                    i10++;
                }
                return;
            }
            abstractC16302f.mo20139h(dArr);
            int length2 = dArr.length;
            AbstractC16302f.m20136b(dArr.length, length2);
            abstractC16302f.mo627e0();
            while (i10 < length2) {
                abstractC16302f.mo639r(dArr[i10]);
                i10++;
            }
            abstractC16302f.mo632l();
        }

        @Override // p996zd.AbstractC25819a
        /* JADX INFO: renamed from: q */
        public final AbstractC21194l<?> mo31406q(InterfaceC21185c interfaceC21185c, Boolean bool) {
            return new c(this, interfaceC21185c, bool);
        }

        @Override // p996zd.AbstractC25819a
        /* JADX INFO: renamed from: r */
        public final void mo31407r(double[] dArr, AbstractC16302f abstractC16302f, AbstractC21205w abstractC21205w) throws IOException {
            for (double d10 : dArr) {
                abstractC16302f.mo639r(d10);
            }
        }

        @Override // p954xd.AbstractC25104g
        /* JADX INFO: renamed from: o */
        public final AbstractC25104g<?> mo31214o(AbstractC23742d abstractC23742d) {
            return this;
        }
    }

    /* JADX INFO: renamed from: zd.L$e */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC21625a
    public static class e extends AbstractC25819a<int[]> {
        static {
            C0128n.f433c.getClass();
            C0128n.m300i(Integer.TYPE);
        }

        @Override // p798od.AbstractC21194l
        /* JADX INFO: renamed from: d */
        public final boolean mo27945d(Object obj, AbstractC21205w abstractC21205w) {
            return ((int[]) obj).length == 0;
        }

        @Override // p798od.AbstractC21194l
        /* JADX INFO: renamed from: f */
        public final void mo27947f(Object obj, AbstractC16302f abstractC16302f, AbstractC21205w abstractC21205w) throws IOException {
            int[] iArr = (int[]) obj;
            int i10 = 0;
            if (iArr.length == 1 && m32216p(abstractC21205w)) {
                int length = iArr.length;
                while (i10 < length) {
                    abstractC16302f.mo641u(iArr[i10]);
                    i10++;
                }
                return;
            }
            abstractC16302f.mo20139h(iArr);
            int length2 = iArr.length;
            AbstractC16302f.m20136b(iArr.length, length2);
            abstractC16302f.mo627e0();
            while (i10 < length2) {
                abstractC16302f.mo641u(iArr[i10]);
                i10++;
            }
            abstractC16302f.mo632l();
        }

        @Override // p996zd.AbstractC25819a
        /* JADX INFO: renamed from: q */
        public final AbstractC21194l<?> mo31406q(InterfaceC21185c interfaceC21185c, Boolean bool) {
            return new e(this, interfaceC21185c, bool);
        }

        @Override // p996zd.AbstractC25819a
        /* JADX INFO: renamed from: r */
        public final void mo31407r(int[] iArr, AbstractC16302f abstractC16302f, AbstractC21205w abstractC21205w) throws IOException {
            for (int i10 : iArr) {
                abstractC16302f.mo641u(i10);
            }
        }

        @Override // p954xd.AbstractC25104g
        /* JADX INFO: renamed from: o */
        public final AbstractC25104g<?> mo31214o(AbstractC23742d abstractC23742d) {
            return this;
        }
    }

    /* JADX INFO: renamed from: zd.L$h */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class h<T> extends AbstractC25819a<T> {
        @Override // p954xd.AbstractC25104g
        /* JADX INFO: renamed from: o */
        public final AbstractC25104g<?> mo31214o(AbstractC23742d abstractC23742d) {
            return this;
        }
    }
}
