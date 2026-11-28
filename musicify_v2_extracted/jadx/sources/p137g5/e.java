package p137g5;

import android.database.Cursor;
import java.io.IOException;
import java.util.Arrays;
import kotlin.jvm.internal.l;
import p295o5.c;
import p316p5.d;
import p316p5.f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class e implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p316p5.b f58619a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f58620b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f58621c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int[] f58622d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long[] f58623e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public double[] f58624f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public String[] f58625g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public byte[][] f58626h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public Cursor f58627j;

        /* JADX INFO: renamed from: g5.e$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0692a implements p316p5.e {
            public C0692a() {
            }

            @Override // p316p5.e
            public final void a(d dVar) {
                a aVar = a.this;
                int length = aVar.f58622d.length;
                for (int i10 = 1; i10 < length; i10++) {
                    int i11 = aVar.f58622d[i10];
                    if (i11 == 1) {
                        dVar.y(i10, aVar.f58623e[i10]);
                    } else if (i11 == 2) {
                        dVar.f(i10, aVar.f58624f[i10]);
                    } else if (i11 == 3) {
                        String str = aVar.f58625g[i10];
                        l.d(str);
                        dVar.b0(i10, str);
                    } else if (i11 == 4) {
                        byte[] bArr = aVar.f58626h[i10];
                        l.d(bArr);
                        dVar.A(i10, bArr);
                    } else if (i11 == 5) {
                        dVar.B(i10);
                    }
                }
            }

            @Override // p316p5.e
            public final String b() {
                return a.this.f58620b;
            }
        }

        public static void h(Cursor cursor, int i10) {
            if (i10 < 0 || i10 >= cursor.getColumnCount()) {
                H1.a.o(25, "column index out of range");
                throw null;
            }
        }

        @Override // p295o5.c
        public final void A(int i10, byte[] bArr) {
            a();
            b(4, i10);
            this.f58622d[i10] = 4;
            this.f58626h[i10] = bArr;
        }

        @Override // p295o5.c
        public final void B(int i10) {
            a();
            b(5, i10);
            this.f58622d[i10] = 5;
        }

        @Override // p295o5.c
        public final boolean H0() {
            a();
            c();
            Cursor cursor = this.f58627j;
            if (cursor != null) {
                return cursor.moveToNext();
            }
            throw new IllegalStateException("Required value was null.");
        }

        @Override // p295o5.c
        public final void J(int i10, String value) {
            l.g(value, "value");
            a();
            b(3, i10);
            this.f58622d[i10] = 3;
            this.f58625g[i10] = value;
        }

        @Override // p295o5.c
        public final boolean N(int i10) {
            a();
            Cursor cursorI = i();
            h(cursorI, i10);
            return cursorI.isNull(i10);
        }

        @Override // p295o5.c
        public final int R() {
            a();
            c();
            Cursor cursor = this.f58627j;
            if (cursor != null) {
                return cursor.getColumnCount();
            }
            return 0;
        }

        public final void b(int i10, int i11) {
            int i12 = i11 + 1;
            int[] iArr = this.f58622d;
            if (iArr.length < i12) {
                int[] iArrCopyOf = Arrays.copyOf(iArr, i12);
                l.f(iArrCopyOf, "copyOf(...)");
                this.f58622d = iArrCopyOf;
            }
            if (i10 == 1) {
                long[] jArr = this.f58623e;
                if (jArr.length < i12) {
                    long[] jArrCopyOf = Arrays.copyOf(jArr, i12);
                    l.f(jArrCopyOf, "copyOf(...)");
                    this.f58623e = jArrCopyOf;
                    return;
                }
                return;
            }
            if (i10 == 2) {
                double[] dArr = this.f58624f;
                if (dArr.length < i12) {
                    double[] dArrCopyOf = Arrays.copyOf(dArr, i12);
                    l.f(dArrCopyOf, "copyOf(...)");
                    this.f58624f = dArrCopyOf;
                    return;
                }
                return;
            }
            if (i10 == 3) {
                String[] strArr = this.f58625g;
                if (strArr.length < i12) {
                    Object[] objArrCopyOf = Arrays.copyOf(strArr, i12);
                    l.f(objArrCopyOf, "copyOf(...)");
                    this.f58625g = (String[]) objArrCopyOf;
                    return;
                }
                return;
            }
            if (i10 != 4) {
                return;
            }
            byte[][] bArr = this.f58626h;
            if (bArr.length < i12) {
                Object[] objArrCopyOf2 = Arrays.copyOf(bArr, i12);
                l.f(objArrCopyOf2, "copyOf(...)");
                this.f58626h = (byte[][]) objArrCopyOf2;
            }
        }

        public final void c() {
            if (this.f58627j == null) {
                this.f58627j = this.f58619a.B0(new C0692a());
            }
        }

        @Override // java.lang.AutoCloseable
        public final void close() {
            if (!this.f58621c) {
                a();
                this.f58622d = new int[0];
                this.f58623e = new long[0];
                this.f58624f = new double[0];
                this.f58625g = new String[0];
                this.f58626h = new byte[0][];
                reset();
            }
            this.f58621c = true;
        }

        @Override // p295o5.c
        public final void f(int i10, double d10) {
            a();
            b(2, i10);
            this.f58622d[i10] = 2;
            this.f58624f[i10] = d10;
        }

        public final Cursor i() {
            Cursor cursor = this.f58627j;
            if (cursor != null) {
                return cursor;
            }
            H1.a.o(21, "no row");
            throw null;
        }

        @Override // p295o5.c
        public final byte[] i0(int i10) {
            a();
            Cursor cursorI = i();
            h(cursorI, i10);
            byte[] blob = cursorI.getBlob(i10);
            l.f(blob, "getBlob(...)");
            return blob;
        }

        @Override // p295o5.c
        public final long n0(int i10) {
            a();
            Cursor cursorI = i();
            h(cursorI, i10);
            return cursorI.getLong(i10);
        }

        @Override // p295o5.c
        public final void reset() {
            a();
            Cursor cursor = this.f58627j;
            if (cursor != null) {
                cursor.close();
            }
            this.f58627j = null;
        }

        @Override // p295o5.c
        public final String s0(int i10) {
            a();
            c();
            Cursor cursor = this.f58627j;
            if (cursor == null) {
                throw new IllegalStateException("Required value was null.");
            }
            h(cursor, i10);
            String columnName = cursor.getColumnName(i10);
            l.f(columnName, "getColumnName(...)");
            return columnName;
        }

        @Override // p295o5.c
        public final void y(int i10, long j10) {
            a();
            b(1, i10);
            this.f58622d[i10] = 1;
            this.f58623e[i10] = j10;
        }

        @Override // p295o5.c
        public final String y0(int i10) {
            a();
            Cursor cursorI = i();
            h(cursorI, i10);
            String string = cursorI.getString(i10);
            l.f(string, "getString(...)");
            return string;
        }
    }

    public e(p316p5.b bVar, String str) {
        this.f58619a = bVar;
        this.f58620b = str;
    }

    public final void a() {
        if (this.f58621c) {
            H1.a.o(21, "statement is closed");
            throw null;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final f f58629d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(p316p5.b db2, String sql) {
            super(db2, sql);
            l.g(db2, "db");
            l.g(sql, "sql");
            this.f58629d = db2.g0(sql);
        }

        @Override // p295o5.c
        public final void A(int i10, byte[] bArr) {
            a();
            this.f58629d.A(i10, bArr);
        }

        @Override // p295o5.c
        public final void B(int i10) {
            a();
            this.f58629d.B(i10);
        }

        @Override // p295o5.c
        public final boolean H0() {
            a();
            this.f58629d.d();
            return false;
        }

        @Override // p295o5.c
        public final void J(int i10, String value) {
            l.g(value, "value");
            a();
            this.f58629d.b0(i10, value);
        }

        @Override // p295o5.c
        public final boolean N(int i10) {
            a();
            H1.a.o(21, "no row");
            throw null;
        }

        @Override // p295o5.c
        public final int R() {
            a();
            return 0;
        }

        @Override // java.lang.AutoCloseable
        public final void close() throws IOException {
            this.f58629d.close();
            this.f58621c = true;
        }

        @Override // p295o5.c
        public final void f(int i10, double d10) {
            a();
            this.f58629d.f(i10, d10);
        }

        @Override // p295o5.c
        public final byte[] i0(int i10) {
            a();
            H1.a.o(21, "no row");
            throw null;
        }

        @Override // p295o5.c
        public final long n0(int i10) {
            a();
            H1.a.o(21, "no row");
            throw null;
        }

        @Override // p295o5.c
        public final String s0(int i10) {
            a();
            H1.a.o(21, "no row");
            throw null;
        }

        @Override // p295o5.c
        public final void y(int i10, long j10) {
            a();
            this.f58629d.y(i10, j10);
        }

        @Override // p295o5.c
        public final String y0(int i10) {
            a();
            H1.a.o(21, "no row");
            throw null;
        }

        @Override // p295o5.c
        public final void reset() {
        }
    }
}
