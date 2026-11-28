package p112F3;

import android.net.Uri;
import android.system.ErrnoException;
import android.system.OsConstants;
import android.text.TextUtils;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import p006A6.C0087m;
import p047C3.C0519d0;

/* JADX INFO: renamed from: F3.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1261s extends AbstractC1244b {

    /* JADX INFO: renamed from: e */
    public RandomAccessFile f3818e;

    /* JADX INFO: renamed from: f */
    public Uri f3819f;

    /* JADX INFO: renamed from: g */
    public long f3820g;

    /* JADX INFO: renamed from: h */
    public boolean f3821h;

    /* JADX INFO: renamed from: F3.s$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC1248f.a {
        @Override // p112F3.InterfaceC1248f.a
        public final InterfaceC1248f createDataSource() {
            return new C1261s(false);
        }
    }

    /* JADX INFO: renamed from: F3.s$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b extends C1253k {
    }

    @Override // p112F3.InterfaceC1248f
    /* JADX INFO: renamed from: b */
    public final long mo2166b(C1256n c1256n) throws b {
        Uri uri = c1256n.f3770a;
        long j10 = c1256n.f3775f;
        this.f3819f = uri;
        m2172e(c1256n);
        try {
            String path = uri.getPath();
            path.getClass();
            RandomAccessFile randomAccessFile = new RandomAccessFile(path, "r");
            this.f3818e = randomAccessFile;
            try {
                randomAccessFile.seek(j10);
                long length = c1256n.f3776g;
                if (length == -1) {
                    length = this.f3818e.length() - j10;
                }
                this.f3820g = length;
                if (length < 0) {
                    throw new b(null, null, 2008);
                }
                this.f3821h = true;
                m2173f(c1256n);
                return this.f3820g;
            } catch (IOException e10) {
                throw new b(2000, e10);
            }
        } catch (FileNotFoundException e11) {
            if (TextUtils.isEmpty(uri.getQuery()) && TextUtils.isEmpty(uri.getFragment())) {
                throw new b(((e11.getCause() instanceof ErrnoException) && ((ErrnoException) e11.getCause()).errno == OsConstants.EACCES) ? 2006 : 2005, e11);
            }
            String path2 = uri.getPath();
            String query = uri.getQuery();
            String fragment = uri.getFragment();
            StringBuilder sbM226b = C0087m.m226b("uri has query and/or fragment, which are not supported. Did you call Uri.parse() on a string containing '?' or '#'? Use Uri.fromFile(new File(path)) to avoid this. path=", path2, ",query=", query, ",fragment=");
            sbM226b.append(fragment);
            throw new b(sbM226b.toString(), e11, 1004);
        } catch (SecurityException e12) {
            throw new b(2006, e12);
        } catch (RuntimeException e13) {
            throw new b(2000, e13);
        }
    }

    @Override // p112F3.InterfaceC1248f
    public final void close() throws b {
        this.f3819f = null;
        try {
            try {
                RandomAccessFile randomAccessFile = this.f3818e;
                if (randomAccessFile != null) {
                    randomAccessFile.close();
                }
                this.f3818e = null;
                if (this.f3821h) {
                    this.f3821h = false;
                    m2171d();
                }
            } catch (IOException e10) {
                throw new b(2000, e10);
            }
        } catch (Throwable th2) {
            this.f3818e = null;
            if (this.f3821h) {
                this.f3821h = false;
                m2171d();
            }
            throw th2;
        }
    }

    @Override // p112F3.InterfaceC1248f
    public final Uri getUri() {
        return this.f3819f;
    }

    @Override // p987z3.InterfaceC25734m
    public final int read(byte[] bArr, int i10, int i11) throws b {
        if (i11 == 0) {
            return 0;
        }
        long j10 = this.f3820g;
        if (j10 == 0) {
            return -1;
        }
        try {
            RandomAccessFile randomAccessFile = this.f3818e;
            int i12 = C0519d0.f1713a;
            int i13 = randomAccessFile.read(bArr, i10, (int) Math.min(j10, i11));
            if (i13 > 0) {
                this.f3820g -= (long) i13;
                m2170c(i13);
            }
            return i13;
        } catch (IOException e10) {
            throw new b(2000, e10);
        }
    }
}
