package F3;

import C3.d0;
import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.Bundle;
import com.apple.android.music.playback.model.GetTracksResponseConstants;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.util.Objects;

/* JADX INFO: renamed from: F3.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1121d extends AbstractC1119b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ContentResolver f3729e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Uri f3730f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public AssetFileDescriptor f3731g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public FileInputStream f3732h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f3733i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f3734j;

    /* JADX INFO: renamed from: F3.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends k {
    }

    public C1121d(Context context) {
        super(false);
        this.f3729e = context.getContentResolver();
    }

    @Override // F3.f
    public final long b(n nVar) throws a {
        int i10;
        AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor;
        try {
            try {
                Uri uriNormalizeScheme = nVar.f3759a.normalizeScheme();
                this.f3730f = uriNormalizeScheme;
                e(nVar);
                boolean zEquals = Objects.equals(uriNormalizeScheme.getScheme(), GetTracksResponseConstants.RESPONSE_KEY_CONTENT);
                ContentResolver contentResolver = this.f3729e;
                if (zEquals) {
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("android.provider.extra.ACCEPT_ORIGINAL_MEDIA_FORMAT", true);
                    assetFileDescriptorOpenAssetFileDescriptor = contentResolver.openTypedAssetFileDescriptor(uriNormalizeScheme, "*/*", bundle);
                } else {
                    assetFileDescriptorOpenAssetFileDescriptor = contentResolver.openAssetFileDescriptor(uriNormalizeScheme, "r");
                }
                this.f3731g = assetFileDescriptorOpenAssetFileDescriptor;
                if (assetFileDescriptorOpenAssetFileDescriptor == null) {
                    i10 = 2000;
                    try {
                        throw new a(2000, new IOException("Could not open file descriptor for: " + uriNormalizeScheme));
                    } catch (IOException e10) {
                        e = e10;
                        throw new a(e instanceof FileNotFoundException ? 2005 : i10, e);
                    }
                }
                long length = assetFileDescriptorOpenAssetFileDescriptor.getLength();
                FileInputStream fileInputStream = new FileInputStream(assetFileDescriptorOpenAssetFileDescriptor.getFileDescriptor());
                this.f3732h = fileInputStream;
                long j10 = nVar.f3764f;
                if (length != -1 && j10 > length) {
                    throw new a(2008, null);
                }
                long startOffset = assetFileDescriptorOpenAssetFileDescriptor.getStartOffset();
                long jSkip = fileInputStream.skip(startOffset + j10) - startOffset;
                if (jSkip != j10) {
                    throw new a(2008, null);
                }
                if (length == -1) {
                    FileChannel channel = fileInputStream.getChannel();
                    long size = channel.size();
                    if (size == 0) {
                        this.f3733i = -1L;
                    } else {
                        long jPosition = size - channel.position();
                        this.f3733i = jPosition;
                        if (jPosition < 0) {
                            throw new a(2008, null);
                        }
                    }
                } else {
                    long j11 = length - jSkip;
                    this.f3733i = j11;
                    if (j11 < 0) {
                        throw new a(2008, null);
                    }
                }
                long j12 = nVar.f3765g;
                if (j12 != -1) {
                    long j13 = this.f3733i;
                    this.f3733i = j13 == -1 ? j12 : Math.min(j13, j12);
                }
                this.f3734j = true;
                f(nVar);
                return j12 != -1 ? j12 : this.f3733i;
            } catch (a e11) {
                throw e11;
            }
        } catch (IOException e12) {
            e = e12;
            i10 = 2000;
        }
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x000e */
    /* JADX WARN: Bottom block not found for handler: all -> 0x004e */
    @Override // F3.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void close() throws F3.C1121d.a {
        /*
            r5 = this;
            r0 = 0
            r5.f3730f = r0
            r1 = 2000(0x7d0, float:2.803E-42)
            r2 = 0
            java.io.FileInputStream r3 = r5.f3732h     // Catch: java.lang.Throwable -> Le java.io.IOException -> L10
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
            r5.f3732h = r0
            android.content.res.AssetFileDescriptor r3 = r5.f3731g     // Catch: java.lang.Throwable -> L1c java.io.IOException -> L1e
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
            r5.f3731g = r0
            boolean r0 = r5.f3734j
            if (r0 == 0) goto L2b
            r5.f3734j = r2
            r5.d()
        L2b:
            return
        L2c:
            F3.d$a r4 = new F3.d$a     // Catch: java.lang.Throwable -> L1c
            r4.<init>(r1, r3)     // Catch: java.lang.Throwable -> L1c
            throw r4     // Catch: java.lang.Throwable -> L1c
        L32:
            r5.f3731g = r0
            boolean r0 = r5.f3734j
            if (r0 == 0) goto L3d
            r5.f3734j = r2
            r5.d()
        L3d:
            throw r1
        L3e:
            F3.d$a r4 = new F3.d$a     // Catch: java.lang.Throwable -> Le
            r4.<init>(r1, r3)     // Catch: java.lang.Throwable -> Le
            throw r4     // Catch: java.lang.Throwable -> Le
        L44:
            r5.f3732h = r0
            android.content.res.AssetFileDescriptor r4 = r5.f3731g     // Catch: java.lang.Throwable -> L4e java.io.IOException -> L50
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
            r5.f3731g = r0
            boolean r0 = r5.f3734j
            if (r0 == 0) goto L5d
            r5.f3734j = r2
            r5.d()
        L5d:
            throw r3
        L5e:
            F3.d$a r4 = new F3.d$a     // Catch: java.lang.Throwable -> L4e
            r4.<init>(r1, r3)     // Catch: java.lang.Throwable -> L4e
            throw r4     // Catch: java.lang.Throwable -> L4e
        L64:
            r5.f3731g = r0
            boolean r0 = r5.f3734j
            if (r0 == 0) goto L6f
            r5.f3734j = r2
            r5.d()
        L6f:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: F3.C1121d.close():void");
    }

    @Override // F3.f
    public final Uri getUri() {
        return this.f3730f;
    }

    @Override // p509z3.InterfaceC7050m
    public final int read(byte[] bArr, int i10, int i11) throws a {
        if (i11 == 0) {
            return 0;
        }
        long j10 = this.f3733i;
        if (j10 != 0) {
            if (j10 != -1) {
                try {
                    i11 = (int) Math.min(j10, i11);
                } catch (IOException e10) {
                    throw new a(2000, e10);
                }
            }
            FileInputStream fileInputStream = this.f3732h;
            int i12 = d0.f1720a;
            int i13 = fileInputStream.read(bArr, i10, i11);
            if (i13 != -1) {
                long j11 = this.f3733i;
                if (j11 != -1) {
                    this.f3733i = j11 - ((long) i13);
                }
                c(i13);
                return i13;
            }
        }
        return -1;
    }
}
