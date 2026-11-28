package p780nd;

import com.fasterxml.jackson.core.AbstractC16302f;
import java.io.IOException;

/* JADX INFO: renamed from: nd.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20800d extends C20801e.b {

    /* JADX INFO: renamed from: d */
    public static final C20800d f67525d;
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: c */
    public final String f67528c;

    /* JADX INFO: renamed from: b */
    public final int f67527b = 2;

    /* JADX INFO: renamed from: a */
    public final char[] f67526a = new char[32];

    static {
        String property;
        try {
            property = System.getProperty("line.separator");
        } catch (Throwable unused) {
            property = "\n";
        }
        f67525d = new C20800d(property);
    }

    public C20800d(String str) {
        int i10 = 0;
        for (int i11 = 0; i11 < 16; i11++) {
            "  ".getChars(0, 2, this.f67526a, i10);
            i10 += 2;
        }
        this.f67528c = str;
    }

    /* JADX INFO: renamed from: a */
    public final void m27382a(AbstractC16302f abstractC16302f, int i10) throws IOException {
        abstractC16302f.mo622L(this.f67528c);
        if (i10 <= 0) {
            return;
        }
        int length = i10 * this.f67527b;
        while (true) {
            char[] cArr = this.f67526a;
            if (length <= cArr.length) {
                abstractC16302f.mo625c0(cArr, length);
                return;
            } else {
                abstractC16302f.mo625c0(cArr, cArr.length);
                length -= cArr.length;
            }
        }
    }
}
