package bg;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import p194J2.C2443a;
import p696ig.EnumC19183I;
import p696ig.EnumC19212z;

/* JADX INFO: renamed from: bg.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C10033l<P> {

    /* JADX INFO: renamed from: a */
    public final ConcurrentHashMap f36696a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: b */
    public a<P> f36697b;

    /* JADX INFO: renamed from: c */
    public final Class<P> f36698c;

    /* JADX INFO: renamed from: bg.l$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<P> {

        /* JADX INFO: renamed from: a */
        public final P f36699a;

        /* JADX INFO: renamed from: b */
        public final byte[] f36700b;

        /* JADX INFO: renamed from: c */
        public final EnumC19212z f36701c;

        /* JADX INFO: renamed from: d */
        public final EnumC19183I f36702d;

        /* JADX WARN: Multi-variable type inference failed */
        public a(Object obj, byte[] bArr, EnumC19212z enumC19212z, EnumC19183I enumC19183I) {
            this.f36699a = obj;
            this.f36700b = Arrays.copyOf(bArr, bArr.length);
            this.f36701c = enumC19212z;
            this.f36702d = enumC19183I;
        }

        /* JADX INFO: renamed from: a */
        public final byte[] m14289a() {
            byte[] bArr = this.f36700b;
            if (bArr == null) {
                return null;
            }
            return Arrays.copyOf(bArr, bArr.length);
        }
    }

    /* JADX INFO: renamed from: bg.l$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b implements Comparable<b> {

        /* JADX INFO: renamed from: a */
        public final byte[] f36703a;

        public b(byte[] bArr) {
            this.f36703a = Arrays.copyOf(bArr, bArr.length);
        }

        @Override // java.lang.Comparable
        public final int compareTo(b bVar) {
            b bVar2 = bVar;
            byte[] bArr = this.f36703a;
            int length = bArr.length;
            byte[] bArr2 = bVar2.f36703a;
            if (length != bArr2.length) {
                return bArr.length - bArr2.length;
            }
            for (int i10 = 0; i10 < bArr.length; i10++) {
                byte b10 = bArr[i10];
                byte b11 = bVar2.f36703a[i10];
                if (b10 != b11) {
                    return b10 - b11;
                }
            }
            return 0;
        }

        public final boolean equals(Object obj) {
            if (obj instanceof b) {
                return Arrays.equals(this.f36703a, ((b) obj).f36703a);
            }
            return false;
        }

        public final int hashCode() {
            return Arrays.hashCode(this.f36703a);
        }

        public final String toString() {
            return C2443a.m3843f(this.f36703a);
        }
    }

    public C10033l(Class<P> cls) {
        this.f36698c = cls;
    }

    /* JADX INFO: renamed from: a */
    public final List<a<P>> m14288a(byte[] bArr) {
        List<a<P>> list = (List) this.f36696a.get(new b(bArr));
        return list != null ? list : Collections.EMPTY_LIST;
    }
}
