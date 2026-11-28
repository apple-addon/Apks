package p112F3;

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
import p047C3.C0519d0;

/* JADX INFO: renamed from: F3.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1246d extends AbstractC1244b {

    /* JADX INFO: renamed from: e */
    public final ContentResolver f3740e;

    /* JADX INFO: renamed from: f */
    public Uri f3741f;

    /* JADX INFO: renamed from: g */
    public AssetFileDescriptor f3742g;

    /* JADX INFO: renamed from: h */
    public FileInputStream f3743h;

    /* JADX INFO: renamed from: i */
    public long f3744i;

    /* JADX INFO: renamed from: j */
    public boolean f3745j;

    /* JADX INFO: renamed from: F3.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends C1253k {
    }

    public C1246d(Context context) {
        super(false);
        this.f3740e = context.getContentResolver();
    }

    @Override // p112F3.InterfaceC1248f
    /* JADX INFO: renamed from: b */
    public final long mo2166b(C1256n c1256n) throws a {
        int i10;
        AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor;
        try {
            try {
                Uri uriNormalizeScheme = c1256n.f3770a.normalizeScheme();
                this.f3741f = uriNormalizeScheme;
                m2172e(c1256n);
                boolean zEquals = Objects.equals(uriNormalizeScheme.getScheme(), GetTracksResponseConstants.RESPONSE_KEY_CONTENT);
                ContentResolver contentResolver = this.f3740e;
                if (zEquals) {
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("android.provider.extra.ACCEPT_ORIGINAL_MEDIA_FORMAT", true);
                    assetFileDescriptorOpenAssetFileDescriptor = contentResolver.openTypedAssetFileDescriptor(uriNormalizeScheme, "*/*", bundle);
                } else {
                    assetFileDescriptorOpenAssetFileDescriptor = contentResolver.openAssetFileDescriptor(uriNormalizeScheme, "r");
                }
                this.f3742g = assetFileDescriptorOpenAssetFileDescriptor;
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
                this.f3743h = fileInputStream;
                long j10 = c1256n.f3775f;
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
                        this.f3744i = -1L;
                    } else {
                        long jPosition = size - channel.position();
                        this.f3744i = jPosition;
                        if (jPosition < 0) {
                            throw new a(2008, null);
                        }
                    }
                } else {
                    long j11 = length - jSkip;
                    this.f3744i = j11;
                    if (j11 < 0) {
                        throw new a(2008, null);
                    }
                }
                long j12 = c1256n.f3776g;
                if (j12 != -1) {
                    long j13 = this.f3744i;
                    this.f3744i = j13 == -1 ? j12 : Math.min(j13, j12);
                }
                this.f3745j = true;
                m2173f(c1256n);
                return j12 != -1 ? j12 : this.f3744i;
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
    @Override // p112F3.InterfaceC1248f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void close() throws a {
        this.f3741f = null;
        try {
            FileInputStream fileInputStream = this.f3743h;
            if (fileInputStream != null) {
                fileInputStream.close();
            }
            this.f3743h = null;
            try {
                try {
                    AssetFileDescriptor assetFileDescriptor = this.f3742g;
                    if (assetFileDescriptor != null) {
                        assetFileDescriptor.close();
                    }
                    this.f3742g = null;
                    if (this.f3745j) {
                        this.f3745j = false;
                        m2171d();
                    }
                } catch (IOException e10) {
                    throw new a(2000, e10);
                }
            } catch (Throwable th2) {
                this.f3742g = null;
                if (this.f3745j) {
                    this.f3745j = false;
                    m2171d();
                }
                throw th2;
            }
        } catch (IOException e11) {
            throw new a(2000, e11);
        }
    }

    @Override // p112F3.InterfaceC1248f
    public final Uri getUri() {
        return this.f3741f;
    }

    @Override // p987z3.InterfaceC25734m
    public final int read(byte[] bArr, int i10, int i11) throws a {
        if (i11 == 0) {
            return 0;
        }
        long j10 = this.f3744i;
        if (j10 != 0) {
            if (j10 != -1) {
                try {
                    i11 = (int) Math.min(j10, i11);
                } catch (IOException e10) {
                    throw new a(2000, e10);
                }
            }
            FileInputStream fileInputStream = this.f3743h;
            int i12 = C0519d0.f1713a;
            int i13 = fileInputStream.read(bArr, i10, i11);
            if (i13 != -1) {
                long j11 = this.f3744i;
                if (j11 != -1) {
                    this.f3744i = j11 - ((long) i13);
                }
                m2170c(i13);
                return i13;
            }
        }
        return -1;
    }
}
