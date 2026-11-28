package p481xg;

import com.google.android.exoplayer2.C;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.Locale;
import java.util.Objects;
import p443vg.C6353h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class k implements d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Charset f83886c = Charset.forName(C.UTF8_NAME);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f83887a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public i f83888b;

    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final byte[] f83889a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f83890b;

        public a(byte[] bArr, int i10) {
            this.f83889a = bArr;
            this.f83890b = i10;
        }
    }

    public k(File file) {
        this.f83887a = file;
    }

    @Override // p481xg.d
    public final void a() {
        C6353h.b(this.f83888b);
        this.f83888b = null;
    }

    @Override // p481xg.d
    public final String b() {
        byte[] bArrC = c();
        if (bArrC != null) {
            return new String(bArrC, f83886c);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:4:0x000a  */
    @Override // p481xg.d
    public final byte[] c() {
        a aVar;
        File file = this.f83887a;
        if (file.exists()) {
            if (this.f83888b == null) {
                try {
                    this.f83888b = new i(file);
                } catch (IOException unused) {
                    Objects.toString(file);
                }
            }
            i iVar = this.f83888b;
            if (iVar == null) {
                aVar = null;
            } else {
                int[] iArr = {0};
                byte[] bArr = new byte[iVar.n()];
                try {
                    this.f83888b.c(new j(bArr, iArr));
                } catch (IOException unused2) {
                }
                aVar = new a(bArr, iArr[0]);
            }
        } else {
            aVar = null;
        }
        if (aVar == null) {
            return null;
        }
        int i10 = aVar.f83890b;
        byte[] bArr2 = new byte[i10];
        System.arraycopy(aVar.f83889a, 0, bArr2, 0, i10);
        return bArr2;
    }

    @Override // p481xg.d
    public final void d() {
        a();
        this.f83887a.delete();
    }

    @Override // p481xg.d
    public final void e(long j10, String str) {
        File file = this.f83887a;
        if (this.f83888b == null) {
            try {
                this.f83888b = new i(file);
            } catch (IOException unused) {
                Objects.toString(file);
            }
        }
        if (this.f83888b == null) {
            return;
        }
        if (str == null) {
            str = "null";
        }
        try {
            if (str.length() > 16384) {
                str = "..." + str.substring(str.length() - C.ROLE_FLAG_HAS_CHAPTER_TRACK);
            }
            this.f83888b.a(String.format(Locale.US, "%d %s%n", Long.valueOf(j10), str.replaceAll("\r", " ").replaceAll("\n", " ")).getBytes(f83886c));
            while (!this.f83888b.h() && this.f83888b.n() > 65536) {
                this.f83888b.k();
            }
        } catch (IOException unused2) {
        }
    }
}
