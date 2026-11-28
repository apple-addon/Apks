package p112F3;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import com.google.android.exoplayer2.upstream.RawResourceDataSource;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.util.List;
import p047C3.C0519d0;
import p195J3.C2448C;
import p195J3.C2495e;

/* JADX INFO: renamed from: F3.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1268z extends AbstractC1244b {

    /* JADX INFO: renamed from: e */
    public final Context f3828e;

    /* JADX INFO: renamed from: f */
    public C1256n f3829f;

    /* JADX INFO: renamed from: g */
    public AssetFileDescriptor f3830g;

    /* JADX INFO: renamed from: h */
    public FileInputStream f3831h;

    /* JADX INFO: renamed from: i */
    public long f3832i;

    /* JADX INFO: renamed from: j */
    public boolean f3833j;

    /* JADX INFO: renamed from: F3.z$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends C1253k {
    }

    public C1268z(Context context) {
        super(false);
        this.f3828e = context.getApplicationContext();
    }

    @Deprecated
    public static Uri buildRawResourceUri(int i10) {
        return Uri.parse("rawresource:///" + i10);
    }

    @Override // p112F3.InterfaceC1248f
    /* JADX INFO: renamed from: b */
    public final long mo2166b(C1256n c1256n) throws a {
        Resources resourcesForApplication;
        int identifier;
        int i10;
        Resources resources;
        this.f3829f = c1256n;
        m2172e(c1256n);
        Uri uriNormalizeScheme = c1256n.f3770a.normalizeScheme();
        boolean zEquals = TextUtils.equals(RawResourceDataSource.RAW_RESOURCE_SCHEME, uriNormalizeScheme.getScheme());
        Context context = this.f3828e;
        if (zEquals) {
            resources = context.getResources();
            List<String> pathSegments = uriNormalizeScheme.getPathSegments();
            if (pathSegments.size() != 1) {
                throw new a("rawresource:// URI must have exactly one path element, found " + pathSegments.size(), null, 2000);
            }
            try {
                i10 = Integer.parseInt(pathSegments.get(0));
            } catch (NumberFormatException unused) {
                throw new a("Resource identifier must be an integer.", null, 1004);
            }
        } else {
            if (!TextUtils.equals("android.resource", uriNormalizeScheme.getScheme())) {
                throw new a("Unsupported URI scheme (" + uriNormalizeScheme.getScheme() + "). Only android.resource is supported.", null, 1004);
            }
            String path = uriNormalizeScheme.getPath();
            path.getClass();
            if (path.startsWith("/")) {
                path = path.substring(1);
            }
            String packageName = TextUtils.isEmpty(uriNormalizeScheme.getHost()) ? context.getPackageName() : uriNormalizeScheme.getHost();
            if (packageName.equals(context.getPackageName())) {
                resourcesForApplication = context.getResources();
            } else {
                try {
                    resourcesForApplication = context.getPackageManager().getResourcesForApplication(packageName);
                } catch (PackageManager.NameNotFoundException e10) {
                    throw new a("Package in android.resource:// URI not found. Check http://g.co/dev/packagevisibility.", e10, 2005);
                }
            }
            if (path.matches("\\d+")) {
                try {
                    identifier = Integer.parseInt(path);
                } catch (NumberFormatException unused2) {
                    throw new a("Resource identifier must be an integer.", null, 1004);
                }
            } else {
                identifier = resourcesForApplication.getIdentifier(C2495e.m3980a(packageName, ":", path), "raw", null);
                if (identifier == 0) {
                    throw new a("Resource not found.", null, 2005);
                }
            }
            i10 = identifier;
            resources = resourcesForApplication;
        }
        try {
            AssetFileDescriptor assetFileDescriptorOpenRawResourceFd = resources.openRawResourceFd(i10);
            if (assetFileDescriptorOpenRawResourceFd == null) {
                throw new a(C2448C.m3856e(uriNormalizeScheme, "Resource is compressed: "), null, 2000);
            }
            this.f3830g = assetFileDescriptorOpenRawResourceFd;
            long length = assetFileDescriptorOpenRawResourceFd.getLength();
            FileInputStream fileInputStream = new FileInputStream(this.f3830g.getFileDescriptor());
            this.f3831h = fileInputStream;
            long j10 = c1256n.f3775f;
            try {
                if (length != -1 && j10 > length) {
                    throw new a(null, null, 2008);
                }
                long startOffset = this.f3830g.getStartOffset();
                long jSkip = fileInputStream.skip(startOffset + j10) - startOffset;
                if (jSkip != j10) {
                    throw new a(null, null, 2008);
                }
                if (length == -1) {
                    FileChannel channel = fileInputStream.getChannel();
                    if (channel.size() == 0) {
                        this.f3832i = -1L;
                    } else {
                        long size = channel.size() - channel.position();
                        this.f3832i = size;
                        if (size < 0) {
                            throw new a(null, null, 2008);
                        }
                    }
                } else {
                    long j11 = length - jSkip;
                    this.f3832i = j11;
                    if (j11 < 0) {
                        throw new C1253k(2008);
                    }
                }
                long j12 = c1256n.f3776g;
                if (j12 != -1) {
                    long j13 = this.f3832i;
                    this.f3832i = j13 == -1 ? j12 : Math.min(j13, j12);
                }
                this.f3833j = true;
                m2173f(c1256n);
                return j12 != -1 ? j12 : this.f3832i;
            } catch (a e11) {
                throw e11;
            } catch (IOException e12) {
                throw new a(null, e12, 2000);
            }
        } catch (Resources.NotFoundException e13) {
            throw new a(null, e13, 2005);
        }
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x000e */
    /* JADX WARN: Bottom block not found for handler: all -> 0x004e */
    @Override // p112F3.InterfaceC1248f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void close() throws a {
        this.f3829f = null;
        try {
            FileInputStream fileInputStream = this.f3831h;
            if (fileInputStream != null) {
                fileInputStream.close();
            }
            this.f3831h = null;
            try {
                try {
                    AssetFileDescriptor assetFileDescriptor = this.f3830g;
                    if (assetFileDescriptor != null) {
                        assetFileDescriptor.close();
                    }
                    this.f3830g = null;
                    if (this.f3833j) {
                        this.f3833j = false;
                        m2171d();
                    }
                } catch (IOException e10) {
                    throw new a(null, e10, 2000);
                }
            } catch (Throwable th2) {
                this.f3830g = null;
                if (this.f3833j) {
                    this.f3833j = false;
                    m2171d();
                }
                throw th2;
            }
        } catch (IOException e11) {
            throw new a(null, e11, 2000);
        }
    }

    @Override // p112F3.InterfaceC1248f
    public final Uri getUri() {
        C1256n c1256n = this.f3829f;
        if (c1256n != null) {
            return c1256n.f3770a;
        }
        return null;
    }

    @Override // p987z3.InterfaceC25734m
    public final int read(byte[] bArr, int i10, int i11) throws a {
        if (i11 == 0) {
            return 0;
        }
        long j10 = this.f3832i;
        if (j10 != 0) {
            if (j10 != -1) {
                try {
                    i11 = (int) Math.min(j10, i11);
                } catch (IOException e10) {
                    throw new a(null, e10, 2000);
                }
            }
            FileInputStream fileInputStream = this.f3831h;
            int i12 = C0519d0.f1713a;
            int i13 = fileInputStream.read(bArr, i10, i11);
            if (i13 != -1) {
                long j11 = this.f3832i;
                if (j11 != -1) {
                    this.f3832i = j11 - ((long) i13);
                }
                m2170c(i13);
                return i13;
            }
            if (this.f3832i != -1) {
                throw new a("End of stream reached having not read sufficient data.", new EOFException(), 2000);
            }
        }
        return -1;
    }
}
