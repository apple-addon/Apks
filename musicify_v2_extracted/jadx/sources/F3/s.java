package F3;

import C3.d0;
import android.net.Uri;
import android.system.ErrnoException;
import android.system.OsConstants;
import android.text.TextUtils;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class s extends AbstractC1119b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public RandomAccessFile f3806e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Uri f3807f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f3808g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f3809h;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements f.a {
        @Override // F3.f.a
        public final f createDataSource() {
            return new s(false);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b extends k {
    }

    @Override // F3.f
    public final long b(n nVar) throws b {
        Uri uri = nVar.f3759a;
        long j10 = nVar.f3764f;
        this.f3807f = uri;
        e(nVar);
        try {
            String path = uri.getPath();
            path.getClass();
            RandomAccessFile randomAccessFile = new RandomAccessFile(path, "r");
            this.f3806e = randomAccessFile;
            try {
                randomAccessFile.seek(j10);
                long length = nVar.f3765g;
                if (length == -1) {
                    length = this.f3806e.length() - j10;
                }
                this.f3808g = length;
                if (length < 0) {
                    throw new b(null, null, 2008);
                }
                this.f3809h = true;
                f(nVar);
                return this.f3808g;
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
            StringBuilder sbB = A6.m.b("uri has query and/or fragment, which are not supported. Did you call Uri.parse() on a string containing '?' or '#'? Use Uri.fromFile(new File(path)) to avoid this. path=", path2, ",query=", query, ",fragment=");
            sbB.append(fragment);
            throw new b(sbB.toString(), e11, 1004);
        } catch (SecurityException e12) {
            throw new b(2006, e12);
        } catch (RuntimeException e13) {
            throw new b(2000, e13);
        }
    }

    @Override // F3.f
    public final void close() throws b {
        this.f3807f = null;
        try {
            try {
                RandomAccessFile randomAccessFile = this.f3806e;
                if (randomAccessFile != null) {
                    randomAccessFile.close();
                }
                this.f3806e = null;
                if (this.f3809h) {
                    this.f3809h = false;
                    d();
                }
            } catch (IOException e10) {
                throw new b(2000, e10);
            }
        } catch (Throwable th2) {
            this.f3806e = null;
            if (this.f3809h) {
                this.f3809h = false;
                d();
            }
            throw th2;
        }
    }

    @Override // F3.f
    public final Uri getUri() {
        return this.f3807f;
    }

    @Override // p509z3.InterfaceC7050m
    public final int read(byte[] bArr, int i10, int i11) throws b {
        if (i11 == 0) {
            return 0;
        }
        long j10 = this.f3808g;
        if (j10 == 0) {
            return -1;
        }
        try {
            RandomAccessFile randomAccessFile = this.f3806e;
            int i12 = d0.f1720a;
            int i13 = randomAccessFile.read(bArr, i10, (int) Math.min(j10, i11));
            if (i13 > 0) {
                this.f3808g -= (long) i13;
                c(i13);
            }
            return i13;
        } catch (IOException e10) {
            throw new b(2000, e10);
        }
    }
}
