package F3;

import C3.d0;
import J3.C1334e;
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

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class z extends AbstractC1119b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Context f3816e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public n f3817f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public AssetFileDescriptor f3818g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public FileInputStream f3819h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f3820i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f3821j;

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends k {
    }

    public z(Context context) {
        super(false);
        this.f3816e = context.getApplicationContext();
    }

    @Deprecated
    public static Uri buildRawResourceUri(int i10) {
        return Uri.parse("rawresource:///" + i10);
    }

    @Override // F3.f
    public final long b(n nVar) throws a {
        Resources resourcesForApplication;
        int identifier;
        int i10;
        Resources resources;
        this.f3817f = nVar;
        e(nVar);
        Uri uriNormalizeScheme = nVar.f3759a.normalizeScheme();
        boolean zEquals = TextUtils.equals(RawResourceDataSource.RAW_RESOURCE_SCHEME, uriNormalizeScheme.getScheme());
        Context context = this.f3816e;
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
                identifier = resourcesForApplication.getIdentifier(C1334e.a(packageName, ":", path), "raw", null);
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
                throw new a(J3.C.e(uriNormalizeScheme, "Resource is compressed: "), null, 2000);
            }
            this.f3818g = assetFileDescriptorOpenRawResourceFd;
            long length = assetFileDescriptorOpenRawResourceFd.getLength();
            FileInputStream fileInputStream = new FileInputStream(this.f3818g.getFileDescriptor());
            this.f3819h = fileInputStream;
            long j10 = nVar.f3764f;
            try {
                if (length != -1 && j10 > length) {
                    throw new a(null, null, 2008);
                }
                long startOffset = this.f3818g.getStartOffset();
                long jSkip = fileInputStream.skip(startOffset + j10) - startOffset;
                if (jSkip != j10) {
                    throw new a(null, null, 2008);
                }
                if (length == -1) {
                    FileChannel channel = fileInputStream.getChannel();
                    if (channel.size() == 0) {
                        this.f3820i = -1L;
                    } else {
                        long size = channel.size() - channel.position();
                        this.f3820i = size;
                        if (size < 0) {
                            throw new a(null, null, 2008);
                        }
                    }
                } else {
                    long j11 = length - jSkip;
                    this.f3820i = j11;
                    if (j11 < 0) {
                        throw new k(2008);
                    }
                }
                long j12 = nVar.f3765g;
                if (j12 != -1) {
                    long j13 = this.f3820i;
                    this.f3820i = j13 == -1 ? j12 : Math.min(j13, j12);
                }
                this.f3821j = true;
                f(nVar);
                return j12 != -1 ? j12 : this.f3820i;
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
    @Override // F3.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void close() throws F3.z.a {
        /*
            r5 = this;
            r0 = 0
            r5.f3817f = r0
            r1 = 2000(0x7d0, float:2.803E-42)
            r2 = 0
            java.io.FileInputStream r3 = r5.f3819h     // Catch: java.lang.Throwable -> Le java.io.IOException -> L10
            if (r3 == 0) goto L12
            r3.close()     // Catch: java.lang.Throwable -> Le java.io.IOException -> L10
            goto L12
        Le:
            r3 = move-exception
            goto L44
        L10:
            r3 = move-exception
            goto L3e
        L12:
            r5.f3819h = r0
            android.content.res.AssetFileDescriptor r3 = r5.f3818g     // Catch: java.lang.Throwable -> L1c java.io.IOException -> L1e
            if (r3 == 0) goto L20
            r3.close()     // Catch: java.lang.Throwable -> L1c java.io.IOException -> L1e
            goto L20
        L1c:
            r1 = move-exception
            goto L32
        L1e:
            r3 = move-exception
            goto L2c
        L20:
            r5.f3818g = r0
            boolean r0 = r5.f3821j
            if (r0 == 0) goto L2b
            r5.f3821j = r2
            r5.d()
        L2b:
            return
        L2c:
            F3.z$a r4 = new F3.z$a     // Catch: java.lang.Throwable -> L1c
            r4.<init>(r0, r3, r1)     // Catch: java.lang.Throwable -> L1c
            throw r4     // Catch: java.lang.Throwable -> L1c
        L32:
            r5.f3818g = r0
            boolean r0 = r5.f3821j
            if (r0 == 0) goto L3d
            r5.f3821j = r2
            r5.d()
        L3d:
            throw r1
        L3e:
            F3.z$a r4 = new F3.z$a     // Catch: java.lang.Throwable -> Le
            r4.<init>(r0, r3, r1)     // Catch: java.lang.Throwable -> Le
            throw r4     // Catch: java.lang.Throwable -> Le
        L44:
            r5.f3819h = r0
            android.content.res.AssetFileDescriptor r4 = r5.f3818g     // Catch: java.lang.Throwable -> L4e java.io.IOException -> L50
            if (r4 == 0) goto L52
            r4.close()     // Catch: java.lang.Throwable -> L4e java.io.IOException -> L50
            goto L52
        L4e:
            r1 = move-exception
            goto L64
        L50:
            r3 = move-exception
            goto L5e
        L52:
            r5.f3818g = r0
            boolean r0 = r5.f3821j
            if (r0 == 0) goto L5d
            r5.f3821j = r2
            r5.d()
        L5d:
            throw r3
        L5e:
            F3.z$a r4 = new F3.z$a     // Catch: java.lang.Throwable -> L4e
            r4.<init>(r0, r3, r1)     // Catch: java.lang.Throwable -> L4e
            throw r4     // Catch: java.lang.Throwable -> L4e
        L64:
            r5.f3818g = r0
            boolean r0 = r5.f3821j
            if (r0 == 0) goto L6f
            r5.f3821j = r2
            r5.d()
        L6f:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: F3.z.close():void");
    }

    @Override // F3.f
    public final Uri getUri() {
        n nVar = this.f3817f;
        if (nVar != null) {
            return nVar.f3759a;
        }
        return null;
    }

    @Override // p509z3.InterfaceC7050m
    public final int read(byte[] bArr, int i10, int i11) throws a {
        if (i11 == 0) {
            return 0;
        }
        long j10 = this.f3820i;
        if (j10 != 0) {
            if (j10 != -1) {
                try {
                    i11 = (int) Math.min(j10, i11);
                } catch (IOException e10) {
                    throw new a(null, e10, 2000);
                }
            }
            FileInputStream fileInputStream = this.f3819h;
            int i12 = d0.f1720a;
            int i13 = fileInputStream.read(bArr, i10, i11);
            if (i13 != -1) {
                long j11 = this.f3820i;
                if (j11 != -1) {
                    this.f3820i = j11 - ((long) i13);
                }
                c(i13);
                return i13;
            }
            if (this.f3820i != -1) {
                throw new a("End of stream reached having not read sufficient data.", new EOFException(), 2000);
            }
        }
        return -1;
    }
}
