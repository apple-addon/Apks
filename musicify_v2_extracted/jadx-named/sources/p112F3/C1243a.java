package p112F3;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import p047C3.C0519d0;

/* JADX INFO: renamed from: F3.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1243a extends AbstractC1244b {

    /* JADX INFO: renamed from: e */
    public final AssetManager f3731e;

    /* JADX INFO: renamed from: f */
    public Uri f3732f;

    /* JADX INFO: renamed from: g */
    public InputStream f3733g;

    /* JADX INFO: renamed from: h */
    public long f3734h;

    /* JADX INFO: renamed from: i */
    public boolean f3735i;

    /* JADX INFO: renamed from: F3.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends C1253k {
    }

    public C1243a(Context context) {
        super(false);
        this.f3731e = context.getAssets();
    }

    @Override // p112F3.InterfaceC1248f
    /* JADX INFO: renamed from: b */
    public final long mo2166b(C1256n c1256n) throws a {
        try {
            Uri uri = c1256n.f3770a;
            long j10 = c1256n.f3775f;
            this.f3732f = uri;
            String path = uri.getPath();
            path.getClass();
            if (path.startsWith("/android_asset/")) {
                path = path.substring(15);
            } else if (path.startsWith("/")) {
                path = path.substring(1);
            }
            m2172e(c1256n);
            InputStream inputStreamOpen = this.f3731e.open(path, 1);
            this.f3733g = inputStreamOpen;
            if (inputStreamOpen.skip(j10) < j10) {
                throw new a(2008, null);
            }
            long j11 = c1256n.f3776g;
            if (j11 != -1) {
                this.f3734h = j11;
            } else {
                long jAvailable = this.f3733g.available();
                this.f3734h = jAvailable;
                if (jAvailable == 2147483647L) {
                    this.f3734h = -1L;
                }
            }
            this.f3735i = true;
            m2173f(c1256n);
            return this.f3734h;
        } catch (a e10) {
            throw e10;
        } catch (IOException e11) {
            throw new a(e11 instanceof FileNotFoundException ? 2005 : 2000, e11);
        }
    }

    @Override // p112F3.InterfaceC1248f
    public final void close() throws a {
        this.f3732f = null;
        try {
            try {
                InputStream inputStream = this.f3733g;
                if (inputStream != null) {
                    inputStream.close();
                }
                this.f3733g = null;
                if (this.f3735i) {
                    this.f3735i = false;
                    m2171d();
                }
            } catch (IOException e10) {
                throw new a(2000, e10);
            }
        } catch (Throwable th2) {
            this.f3733g = null;
            if (this.f3735i) {
                this.f3735i = false;
                m2171d();
            }
            throw th2;
        }
    }

    @Override // p112F3.InterfaceC1248f
    public final Uri getUri() {
        return this.f3732f;
    }

    @Override // p987z3.InterfaceC25734m
    public final int read(byte[] bArr, int i10, int i11) throws a {
        if (i11 == 0) {
            return 0;
        }
        long j10 = this.f3734h;
        if (j10 != 0) {
            if (j10 != -1) {
                try {
                    i11 = (int) Math.min(j10, i11);
                } catch (IOException e10) {
                    throw new a(2000, e10);
                }
            }
            InputStream inputStream = this.f3733g;
            int i12 = C0519d0.f1713a;
            int i13 = inputStream.read(bArr, i10, i11);
            if (i13 != -1) {
                long j11 = this.f3734h;
                if (j11 != -1) {
                    this.f3734h = j11 - ((long) i13);
                }
                m2170c(i13);
                return i13;
            }
        }
        return -1;
    }
}
