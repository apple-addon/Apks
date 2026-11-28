package F3;

import C3.d0;
import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: renamed from: F3.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1118a extends AbstractC1119b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AssetManager f3720e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Uri f3721f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public InputStream f3722g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f3723h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f3724i;

    /* JADX INFO: renamed from: F3.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0046a extends k {
    }

    public C1118a(Context context) {
        super(false);
        this.f3720e = context.getAssets();
    }

    @Override // F3.f
    public final long b(n nVar) throws C0046a {
        try {
            Uri uri = nVar.f3759a;
            long j10 = nVar.f3764f;
            this.f3721f = uri;
            String path = uri.getPath();
            path.getClass();
            if (path.startsWith("/android_asset/")) {
                path = path.substring(15);
            } else if (path.startsWith("/")) {
                path = path.substring(1);
            }
            e(nVar);
            InputStream inputStreamOpen = this.f3720e.open(path, 1);
            this.f3722g = inputStreamOpen;
            if (inputStreamOpen.skip(j10) < j10) {
                throw new C0046a(2008, null);
            }
            long j11 = nVar.f3765g;
            if (j11 != -1) {
                this.f3723h = j11;
            } else {
                long jAvailable = this.f3722g.available();
                this.f3723h = jAvailable;
                if (jAvailable == 2147483647L) {
                    this.f3723h = -1L;
                }
            }
            this.f3724i = true;
            f(nVar);
            return this.f3723h;
        } catch (C0046a e10) {
            throw e10;
        } catch (IOException e11) {
            throw new C0046a(e11 instanceof FileNotFoundException ? 2005 : 2000, e11);
        }
    }

    @Override // F3.f
    public final void close() throws C0046a {
        this.f3721f = null;
        try {
            try {
                InputStream inputStream = this.f3722g;
                if (inputStream != null) {
                    inputStream.close();
                }
                this.f3722g = null;
                if (this.f3724i) {
                    this.f3724i = false;
                    d();
                }
            } catch (IOException e10) {
                throw new C0046a(2000, e10);
            }
        } catch (Throwable th2) {
            this.f3722g = null;
            if (this.f3724i) {
                this.f3724i = false;
                d();
            }
            throw th2;
        }
    }

    @Override // F3.f
    public final Uri getUri() {
        return this.f3721f;
    }

    @Override // p509z3.InterfaceC7050m
    public final int read(byte[] bArr, int i10, int i11) throws C0046a {
        if (i11 == 0) {
            return 0;
        }
        long j10 = this.f3723h;
        if (j10 != 0) {
            if (j10 != -1) {
                try {
                    i11 = (int) Math.min(j10, i11);
                } catch (IOException e10) {
                    throw new C0046a(2000, e10);
                }
            }
            InputStream inputStream = this.f3722g;
            int i12 = d0.f1720a;
            int i13 = inputStream.read(bArr, i10, i11);
            if (i13 != -1) {
                long j11 = this.f3723h;
                if (j11 != -1) {
                    this.f3723h = j11 - ((long) i13);
                }
                c(i13);
                return i13;
            }
        }
        return -1;
    }
}
