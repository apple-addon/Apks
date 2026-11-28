package p957xg;

import com.google.android.exoplayer2.C16311C;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.Locale;
import java.util.Objects;
import vg.C23789h;

/* JADX INFO: renamed from: xg.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25130k implements InterfaceC25123d {

    /* JADX INFO: renamed from: c */
    public static final Charset f85743c = Charset.forName(C16311C.UTF8_NAME);

    /* JADX INFO: renamed from: a */
    public final File f85744a;

    /* JADX INFO: renamed from: b */
    public C25128i f85745b;

    /* JADX INFO: renamed from: xg.k$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a */
        public final byte[] f85746a;

        /* JADX INFO: renamed from: b */
        public final int f85747b;

        public a(byte[] bArr, int i10) {
            this.f85746a = bArr;
            this.f85747b = i10;
        }
    }

    public C25130k(File file) {
        this.f85744a = file;
    }

    @Override // p957xg.InterfaceC25123d
    /* JADX INFO: renamed from: a */
    public final void mo31250a() {
        C23789h.m30148b(this.f85745b);
        this.f85745b = null;
    }

    @Override // p957xg.InterfaceC25123d
    /* JADX INFO: renamed from: b */
    public final String mo31251b() {
        byte[] bArrMo31252c = mo31252c();
        if (bArrMo31252c != null) {
            return new String(bArrMo31252c, f85743c);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:4:0x000a  */
    @Override // p957xg.InterfaceC25123d
    /* JADX INFO: renamed from: c */
    public final byte[] mo31252c() {
        a aVar;
        File file = this.f85744a;
        if (file.exists()) {
            if (this.f85745b == null) {
                try {
                    this.f85745b = new C25128i(file);
                } catch (IOException unused) {
                    Objects.toString(file);
                }
            }
            C25128i c25128i = this.f85745b;
            if (c25128i == null) {
                aVar = null;
            } else {
                int[] iArr = {0};
                byte[] bArr = new byte[c25128i.m31276n()];
                try {
                    this.f85745b.m31270c(new C25129j(bArr, iArr));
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
        int i10 = aVar.f85747b;
        byte[] bArr2 = new byte[i10];
        System.arraycopy(aVar.f85746a, 0, bArr2, 0, i10);
        return bArr2;
    }

    @Override // p957xg.InterfaceC25123d
    /* JADX INFO: renamed from: d */
    public final void mo31253d() {
        mo31250a();
        this.f85744a.delete();
    }

    @Override // p957xg.InterfaceC25123d
    /* JADX INFO: renamed from: e */
    public final void mo31254e(long j10, String str) {
        File file = this.f85744a;
        if (this.f85745b == null) {
            try {
                this.f85745b = new C25128i(file);
            } catch (IOException unused) {
                Objects.toString(file);
            }
        }
        if (this.f85745b == null) {
            return;
        }
        if (str == null) {
            str = "null";
        }
        try {
            if (str.length() > 16384) {
                str = "..." + str.substring(str.length() - C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK);
            }
            this.f85745b.m31268a(String.format(Locale.US, "%d %s%n", Long.valueOf(j10), str.replaceAll("\r", " ").replaceAll("\n", " ")).getBytes(f85743c));
            while (!this.f85745b.m31271h() && this.f85745b.m31276n() > 65536) {
                this.f85745b.m31273k();
            }
        } catch (IOException unused2) {
        }
    }
}
