package androidx.room;

import android.annotation.SuppressLint;
import java.util.Map;
import java.util.TreeMap;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p812p5.C21517a;
import p812p5.InterfaceC21520d;
import p812p5.InterfaceC21521e;

/* JADX INFO: renamed from: androidx.room.B */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"WrongConstant"})
public final class C9459B implements InterfaceC21521e, InterfaceC21520d {

    /* JADX INFO: renamed from: h */
    public static final TreeMap<Integer, C9459B> f34120h = new TreeMap<>();

    /* JADX INFO: renamed from: a */
    public volatile String f34121a;

    /* JADX INFO: renamed from: b */
    public final long[] f34122b;

    /* JADX INFO: renamed from: c */
    public final double[] f34123c;

    /* JADX INFO: renamed from: d */
    public final String[] f34124d;

    /* JADX INFO: renamed from: e */
    public final byte[][] f34125e;

    /* JADX INFO: renamed from: f */
    public final int[] f34126f;

    /* JADX INFO: renamed from: g */
    public int f34127g;

    /* JADX INFO: renamed from: androidx.room.B$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static C9459B m13811a(C21517a supportSQLiteQuery) {
            C9459B c9459b;
            C19981l.m26525g(supportSQLiteQuery, "supportSQLiteQuery");
            String query = supportSQLiteQuery.f69782a;
            Object[] objArr = supportSQLiteQuery.f69783b;
            int length = objArr != null ? objArr.length : 0;
            C19981l.m26525g(query, "query");
            TreeMap<Integer, C9459B> treeMap = C9459B.f34120h;
            synchronized (treeMap) {
                Map.Entry<Integer, C9459B> entryCeilingEntry = treeMap.ceilingEntry(Integer.valueOf(length));
                if (entryCeilingEntry != null) {
                    treeMap.remove(entryCeilingEntry.getKey());
                    c9459b = entryCeilingEntry.getValue();
                    c9459b.f34121a = query;
                    c9459b.f34127g = length;
                } else {
                    Unit unit = Unit.f64582a;
                    c9459b = new C9459B(length);
                    c9459b.f34121a = query;
                    c9459b.f34127g = length;
                }
            }
            C21517a.a.m28207a(new C9458A(c9459b), supportSQLiteQuery.f69783b);
            return c9459b;
        }
    }

    public C9459B(int i10) {
        int i11 = i10 + 1;
        this.f34126f = new int[i11];
        this.f34122b = new long[i11];
        this.f34123c = new double[i11];
        this.f34124d = new String[i11];
        this.f34125e = new byte[i11][];
    }

    @Override // p812p5.InterfaceC21520d
    /* JADX INFO: renamed from: A */
    public final void mo13804A(int i10, byte[] bArr) {
        this.f34126f[i10] = 5;
        this.f34125e[i10] = bArr;
    }

    @Override // p812p5.InterfaceC21520d
    /* JADX INFO: renamed from: B */
    public final void mo13805B(int i10) {
        this.f34126f[i10] = 1;
    }

    @Override // p812p5.InterfaceC21521e
    /* JADX INFO: renamed from: a */
    public final void mo13809a(InterfaceC21520d interfaceC21520d) {
        int i10 = this.f34127g;
        if (1 > i10) {
            return;
        }
        int i11 = 1;
        while (true) {
            int i12 = this.f34126f[i11];
            if (i12 == 1) {
                interfaceC21520d.mo13805B(i11);
            } else if (i12 == 2) {
                interfaceC21520d.mo13808y(i11, this.f34122b[i11]);
            } else if (i12 == 3) {
                interfaceC21520d.mo13807f(i11, this.f34123c[i11]);
            } else if (i12 == 4) {
                String str = this.f34124d[i11];
                if (str == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                interfaceC21520d.mo13806b0(i11, str);
            } else if (i12 == 5) {
                byte[] bArr = this.f34125e[i11];
                if (bArr == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                interfaceC21520d.mo13804A(i11, bArr);
            }
            if (i11 == i10) {
                return;
            } else {
                i11++;
            }
        }
    }

    @Override // p812p5.InterfaceC21521e
    /* JADX INFO: renamed from: b */
    public final String mo13810b() {
        String str = this.f34121a;
        if (str != null) {
            return str;
        }
        throw new IllegalStateException("Required value was null.");
    }

    @Override // p812p5.InterfaceC21520d
    /* JADX INFO: renamed from: b0 */
    public final void mo13806b0(int i10, String str) {
        this.f34126f[i10] = 4;
        this.f34124d[i10] = str;
    }

    @Override // p812p5.InterfaceC21520d
    /* JADX INFO: renamed from: f */
    public final void mo13807f(int i10, double d10) {
        this.f34126f[i10] = 3;
        this.f34123c[i10] = d10;
    }

    @Override // p812p5.InterfaceC21520d
    /* JADX INFO: renamed from: y */
    public final void mo13808y(int i10, long j10) {
        this.f34126f[i10] = 2;
        this.f34122b[i10] = j10;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
