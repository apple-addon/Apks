package androidx.room;

import android.annotation.SuppressLint;
import java.util.Map;
import java.util.TreeMap;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"WrongConstant"})
public final class B implements p316p5.e, p316p5.d {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final TreeMap<Integer, B> f33607h = new TreeMap<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile String f33608a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long[] f33609b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final double[] f33610c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String[] f33611d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[][] f33612e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int[] f33613f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f33614g;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static B a(p316p5.a supportSQLiteQuery) {
            B b10;
            kotlin.jvm.internal.l.g(supportSQLiteQuery, "supportSQLiteQuery");
            String query = supportSQLiteQuery.f68095a;
            Object[] objArr = supportSQLiteQuery.f68096b;
            int length = objArr != null ? objArr.length : 0;
            kotlin.jvm.internal.l.g(query, "query");
            TreeMap<Integer, B> treeMap = B.f33607h;
            synchronized (treeMap) {
                Map.Entry<Integer, B> entryCeilingEntry = treeMap.ceilingEntry(Integer.valueOf(length));
                if (entryCeilingEntry != null) {
                    treeMap.remove(entryCeilingEntry.getKey());
                    b10 = entryCeilingEntry.getValue();
                    b10.f33608a = query;
                    b10.f33614g = length;
                } else {
                    Unit unit = Unit.f62964a;
                    b10 = new B(length);
                    b10.f33608a = query;
                    b10.f33614g = length;
                }
            }
            p316p5.a.C0798a.a(new A(b10), supportSQLiteQuery.f68096b);
            return b10;
        }
    }

    public B(int i10) {
        int i11 = i10 + 1;
        this.f33613f = new int[i11];
        this.f33609b = new long[i11];
        this.f33610c = new double[i11];
        this.f33611d = new String[i11];
        this.f33612e = new byte[i11][];
    }

    @Override // p316p5.d
    public final void A(int i10, byte[] bArr) {
        this.f33613f[i10] = 5;
        this.f33612e[i10] = bArr;
    }

    @Override // p316p5.d
    public final void B(int i10) {
        this.f33613f[i10] = 1;
    }

    @Override // p316p5.e
    public final void a(p316p5.d dVar) {
        int i10 = this.f33614g;
        if (1 > i10) {
            return;
        }
        int i11 = 1;
        while (true) {
            int i12 = this.f33613f[i11];
            if (i12 == 1) {
                dVar.B(i11);
            } else if (i12 == 2) {
                dVar.y(i11, this.f33609b[i11]);
            } else if (i12 == 3) {
                dVar.f(i11, this.f33610c[i11]);
            } else if (i12 == 4) {
                String str = this.f33611d[i11];
                if (str == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                dVar.b0(i11, str);
            } else if (i12 == 5) {
                byte[] bArr = this.f33612e[i11];
                if (bArr == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                dVar.A(i11, bArr);
            }
            if (i11 == i10) {
                return;
            } else {
                i11++;
            }
        }
    }

    @Override // p316p5.e
    public final String b() {
        String str = this.f33608a;
        if (str != null) {
            return str;
        }
        throw new IllegalStateException("Required value was null.");
    }

    @Override // p316p5.d
    public final void b0(int i10, String str) {
        this.f33613f[i10] = 4;
        this.f33611d[i10] = str;
    }

    @Override // p316p5.d
    public final void f(int i10, double d10) {
        this.f33613f[i10] = 3;
        this.f33610c[i10] = d10;
    }

    @Override // p316p5.d
    public final void y(int i10, long j10) {
        this.f33613f[i10] = 2;
        this.f33609b[i10] = j10;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
