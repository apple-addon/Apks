package p040bg;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import p187ig.I;
import p187ig.z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class l<P> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f36135a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public a<P> f36136b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Class<P> f36137c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<P> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final P f36138a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final byte[] f36139b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final z f36140c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final I f36141d;

        /* JADX WARN: Multi-variable type inference failed */
        public a(Object obj, byte[] bArr, z zVar, I i10) {
            this.f36138a = obj;
            this.f36139b = Arrays.copyOf(bArr, bArr.length);
            this.f36140c = zVar;
            this.f36141d = i10;
        }

        public final byte[] a() {
            byte[] bArr = this.f36139b;
            if (bArr == null) {
                return null;
            }
            return Arrays.copyOf(bArr, bArr.length);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b implements Comparable<b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final byte[] f36142a;

        public b(byte[] bArr) {
            this.f36142a = Arrays.copyOf(bArr, bArr.length);
        }

        @Override // java.lang.Comparable
        public final int compareTo(b bVar) {
            b bVar2 = bVar;
            byte[] bArr = this.f36142a;
            int length = bArr.length;
            byte[] bArr2 = bVar2.f36142a;
            if (length != bArr2.length) {
                return bArr.length - bArr2.length;
            }
            for (int i10 = 0; i10 < bArr.length; i10++) {
                byte b10 = bArr[i10];
                byte b11 = bVar2.f36142a[i10];
                if (b10 != b11) {
                    return b10 - b11;
                }
            }
            return 0;
        }

        public final boolean equals(Object obj) {
            if (obj instanceof b) {
                return Arrays.equals(this.f36142a, ((b) obj).f36142a);
            }
            return false;
        }

        public final int hashCode() {
            return Arrays.hashCode(this.f36142a);
        }

        public final String toString() {
            return J2.a.f(this.f36142a);
        }
    }

    public l(Class<P> cls) {
        this.f36137c = cls;
    }

    public final List<a<P>> a(byte[] bArr) {
        List<a<P>> list = (List) this.f36135a.get(new b(bArr));
        return list != null ? list : Collections.EMPTY_LIST;
    }
}
