package p653g5;

import android.database.Cursor;
import java.io.IOException;
import java.util.Arrays;
import kotlin.jvm.internal.C19981l;
import p152H1.C1865a;
import p790o5.InterfaceC21052c;
import p812p5.InterfaceC21518b;
import p812p5.InterfaceC21520d;
import p812p5.InterfaceC21521e;
import p812p5.InterfaceC21522f;

/* JADX INFO: renamed from: g5.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC18674e implements InterfaceC21052c {

    /* JADX INFO: renamed from: a */
    public final InterfaceC21518b f60174a;

    /* JADX INFO: renamed from: b */
    public final String f60175b;

    /* JADX INFO: renamed from: c */
    public boolean f60176c;

    /* JADX INFO: renamed from: g5.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC18674e {

        /* JADX INFO: renamed from: d */
        public int[] f60177d;

        /* JADX INFO: renamed from: e */
        public long[] f60178e;

        /* JADX INFO: renamed from: f */
        public double[] f60179f;

        /* JADX INFO: renamed from: g */
        public String[] f60180g;

        /* JADX INFO: renamed from: h */
        public byte[][] f60181h;

        /* JADX INFO: renamed from: j */
        public Cursor f60182j;

        /* JADX INFO: renamed from: g5.e$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C26220a implements InterfaceC21521e {
            public C26220a() {
            }

            @Override // p812p5.InterfaceC21521e
            /* JADX INFO: renamed from: a */
            public final void mo13809a(InterfaceC21520d interfaceC21520d) {
                a aVar = a.this;
                int length = aVar.f60177d.length;
                for (int i10 = 1; i10 < length; i10++) {
                    int i11 = aVar.f60177d[i10];
                    if (i11 == 1) {
                        interfaceC21520d.mo13808y(i10, aVar.f60178e[i10]);
                    } else if (i11 == 2) {
                        interfaceC21520d.mo13807f(i10, aVar.f60179f[i10]);
                    } else if (i11 == 3) {
                        String str = aVar.f60180g[i10];
                        C19981l.m26522d(str);
                        interfaceC21520d.mo13806b0(i10, str);
                    } else if (i11 == 4) {
                        byte[] bArr = aVar.f60181h[i10];
                        C19981l.m26522d(bArr);
                        interfaceC21520d.mo13804A(i10, bArr);
                    } else if (i11 == 5) {
                        interfaceC21520d.mo13805B(i10);
                    }
                }
            }

            @Override // p812p5.InterfaceC21521e
            /* JADX INFO: renamed from: b */
            public final String mo13810b() {
                return a.this.f60175b;
            }
        }

        /* JADX INFO: renamed from: h */
        public static void m24796h(Cursor cursor, int i10) {
            if (i10 < 0 || i10 >= cursor.getColumnCount()) {
                C1865a.m3099o(25, "column index out of range");
                throw null;
            }
        }

        @Override // p790o5.InterfaceC21052c
        /* JADX INFO: renamed from: A */
        public final void mo13837A(int i10, byte[] bArr) {
            m24795a();
            m24797b(4, i10);
            this.f60177d[i10] = 4;
            this.f60181h[i10] = bArr;
        }

        @Override // p790o5.InterfaceC21052c
        /* JADX INFO: renamed from: B */
        public final void mo13838B(int i10) {
            m24795a();
            m24797b(5, i10);
            this.f60177d[i10] = 5;
        }

        @Override // p790o5.InterfaceC21052c
        /* JADX INFO: renamed from: H0 */
        public final boolean mo13839H0() {
            m24795a();
            m24798c();
            Cursor cursor = this.f60182j;
            if (cursor != null) {
                return cursor.moveToNext();
            }
            throw new IllegalStateException("Required value was null.");
        }

        @Override // p790o5.InterfaceC21052c
        /* JADX INFO: renamed from: J */
        public final void mo13840J(int i10, String value) {
            C19981l.m26525g(value, "value");
            m24795a();
            m24797b(3, i10);
            this.f60177d[i10] = 3;
            this.f60180g[i10] = value;
        }

        @Override // p790o5.InterfaceC21052c
        /* JADX INFO: renamed from: N */
        public final boolean mo13841N(int i10) {
            m24795a();
            Cursor cursorM24799i = m24799i();
            m24796h(cursorM24799i, i10);
            return cursorM24799i.isNull(i10);
        }

        @Override // p790o5.InterfaceC21052c
        /* JADX INFO: renamed from: R */
        public final int mo13842R() {
            m24795a();
            m24798c();
            Cursor cursor = this.f60182j;
            if (cursor != null) {
                return cursor.getColumnCount();
            }
            return 0;
        }

        /* JADX INFO: renamed from: b */
        public final void m24797b(int i10, int i11) {
            int i12 = i11 + 1;
            int[] iArr = this.f60177d;
            if (iArr.length < i12) {
                int[] iArrCopyOf = Arrays.copyOf(iArr, i12);
                C19981l.m26524f(iArrCopyOf, "copyOf(...)");
                this.f60177d = iArrCopyOf;
            }
            if (i10 == 1) {
                long[] jArr = this.f60178e;
                if (jArr.length < i12) {
                    long[] jArrCopyOf = Arrays.copyOf(jArr, i12);
                    C19981l.m26524f(jArrCopyOf, "copyOf(...)");
                    this.f60178e = jArrCopyOf;
                    return;
                }
                return;
            }
            if (i10 == 2) {
                double[] dArr = this.f60179f;
                if (dArr.length < i12) {
                    double[] dArrCopyOf = Arrays.copyOf(dArr, i12);
                    C19981l.m26524f(dArrCopyOf, "copyOf(...)");
                    this.f60179f = dArrCopyOf;
                    return;
                }
                return;
            }
            if (i10 == 3) {
                String[] strArr = this.f60180g;
                if (strArr.length < i12) {
                    Object[] objArrCopyOf = Arrays.copyOf(strArr, i12);
                    C19981l.m26524f(objArrCopyOf, "copyOf(...)");
                    this.f60180g = (String[]) objArrCopyOf;
                    return;
                }
                return;
            }
            if (i10 != 4) {
                return;
            }
            byte[][] bArr = this.f60181h;
            if (bArr.length < i12) {
                Object[] objArrCopyOf2 = Arrays.copyOf(bArr, i12);
                C19981l.m26524f(objArrCopyOf2, "copyOf(...)");
                this.f60181h = (byte[][]) objArrCopyOf2;
            }
        }

        /* JADX INFO: renamed from: c */
        public final void m24798c() {
            if (this.f60182j == null) {
                this.f60182j = this.f60174a.mo28208B0(new C26220a());
            }
        }

        @Override // java.lang.AutoCloseable
        public final void close() {
            if (!this.f60176c) {
                m24795a();
                this.f60177d = new int[0];
                this.f60178e = new long[0];
                this.f60179f = new double[0];
                this.f60180g = new String[0];
                this.f60181h = new byte[0][];
                reset();
            }
            this.f60176c = true;
        }

        @Override // p790o5.InterfaceC21052c
        /* JADX INFO: renamed from: f */
        public final void mo13843f(int i10, double d10) {
            m24795a();
            m24797b(2, i10);
            this.f60177d[i10] = 2;
            this.f60179f[i10] = d10;
        }

        /* JADX INFO: renamed from: i */
        public final Cursor m24799i() {
            Cursor cursor = this.f60182j;
            if (cursor != null) {
                return cursor;
            }
            C1865a.m3099o(21, "no row");
            throw null;
        }

        @Override // p790o5.InterfaceC21052c
        /* JADX INFO: renamed from: i0 */
        public final byte[] mo13844i0(int i10) {
            m24795a();
            Cursor cursorM24799i = m24799i();
            m24796h(cursorM24799i, i10);
            byte[] blob = cursorM24799i.getBlob(i10);
            C19981l.m26524f(blob, "getBlob(...)");
            return blob;
        }

        @Override // p790o5.InterfaceC21052c
        /* JADX INFO: renamed from: n0 */
        public final long mo13845n0(int i10) {
            m24795a();
            Cursor cursorM24799i = m24799i();
            m24796h(cursorM24799i, i10);
            return cursorM24799i.getLong(i10);
        }

        @Override // p790o5.InterfaceC21052c
        public final void reset() {
            m24795a();
            Cursor cursor = this.f60182j;
            if (cursor != null) {
                cursor.close();
            }
            this.f60182j = null;
        }

        @Override // p790o5.InterfaceC21052c
        /* JADX INFO: renamed from: s0 */
        public final String mo13847s0(int i10) {
            m24795a();
            m24798c();
            Cursor cursor = this.f60182j;
            if (cursor == null) {
                throw new IllegalStateException("Required value was null.");
            }
            m24796h(cursor, i10);
            String columnName = cursor.getColumnName(i10);
            C19981l.m26524f(columnName, "getColumnName(...)");
            return columnName;
        }

        @Override // p790o5.InterfaceC21052c
        /* JADX INFO: renamed from: y */
        public final void mo13848y(int i10, long j10) {
            m24795a();
            m24797b(1, i10);
            this.f60177d[i10] = 1;
            this.f60178e[i10] = j10;
        }

        @Override // p790o5.InterfaceC21052c
        /* JADX INFO: renamed from: y0 */
        public final String mo13849y0(int i10) {
            m24795a();
            Cursor cursorM24799i = m24799i();
            m24796h(cursorM24799i, i10);
            String string = cursorM24799i.getString(i10);
            C19981l.m26524f(string, "getString(...)");
            return string;
        }
    }

    public AbstractC18674e(InterfaceC21518b interfaceC21518b, String str) {
        this.f60174a = interfaceC21518b;
        this.f60175b = str;
    }

    /* JADX INFO: renamed from: a */
    public final void m24795a() {
        if (this.f60176c) {
            C1865a.m3099o(21, "statement is closed");
            throw null;
        }
    }

    /* JADX INFO: renamed from: g5.e$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC18674e {

        /* JADX INFO: renamed from: d */
        public final InterfaceC21522f f60184d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC21518b db2, String sql) {
            super(db2, sql);
            C19981l.m26525g(db2, "db");
            C19981l.m26525g(sql, "sql");
            this.f60184d = db2.mo28218g0(sql);
        }

        @Override // p790o5.InterfaceC21052c
        /* JADX INFO: renamed from: A */
        public final void mo13837A(int i10, byte[] bArr) {
            m24795a();
            this.f60184d.mo13804A(i10, bArr);
        }

        @Override // p790o5.InterfaceC21052c
        /* JADX INFO: renamed from: B */
        public final void mo13838B(int i10) {
            m24795a();
            this.f60184d.mo13805B(i10);
        }

        @Override // p790o5.InterfaceC21052c
        /* JADX INFO: renamed from: H0 */
        public final boolean mo13839H0() {
            m24795a();
            this.f60184d.mo28222d();
            return false;
        }

        @Override // p790o5.InterfaceC21052c
        /* JADX INFO: renamed from: J */
        public final void mo13840J(int i10, String value) {
            C19981l.m26525g(value, "value");
            m24795a();
            this.f60184d.mo13806b0(i10, value);
        }

        @Override // p790o5.InterfaceC21052c
        /* JADX INFO: renamed from: N */
        public final boolean mo13841N(int i10) {
            m24795a();
            C1865a.m3099o(21, "no row");
            throw null;
        }

        @Override // p790o5.InterfaceC21052c
        /* JADX INFO: renamed from: R */
        public final int mo13842R() {
            m24795a();
            return 0;
        }

        @Override // java.lang.AutoCloseable
        public final void close() throws IOException {
            this.f60184d.close();
            this.f60176c = true;
        }

        @Override // p790o5.InterfaceC21052c
        /* JADX INFO: renamed from: f */
        public final void mo13843f(int i10, double d10) {
            m24795a();
            this.f60184d.mo13807f(i10, d10);
        }

        @Override // p790o5.InterfaceC21052c
        /* JADX INFO: renamed from: i0 */
        public final byte[] mo13844i0(int i10) {
            m24795a();
            C1865a.m3099o(21, "no row");
            throw null;
        }

        @Override // p790o5.InterfaceC21052c
        /* JADX INFO: renamed from: n0 */
        public final long mo13845n0(int i10) {
            m24795a();
            C1865a.m3099o(21, "no row");
            throw null;
        }

        @Override // p790o5.InterfaceC21052c
        /* JADX INFO: renamed from: s0 */
        public final String mo13847s0(int i10) {
            m24795a();
            C1865a.m3099o(21, "no row");
            throw null;
        }

        @Override // p790o5.InterfaceC21052c
        /* JADX INFO: renamed from: y */
        public final void mo13848y(int i10, long j10) {
            m24795a();
            this.f60184d.mo13808y(i10, j10);
        }

        @Override // p790o5.InterfaceC21052c
        /* JADX INFO: renamed from: y0 */
        public final String mo13849y0(int i10) {
            m24795a();
            C1865a.m3099o(21, "no row");
            throw null;
        }

        @Override // p790o5.InterfaceC21052c
        public final void reset() {
        }
    }
}
