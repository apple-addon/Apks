package p282nd;

import com.fasterxml.jackson.core.f;
import java.io.IOException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d extends e.b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final d f65869d;
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f65872c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f65871b = 2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final char[] f65870a = new char[32];

    static {
        String property;
        try {
            property = System.getProperty("line.separator");
        } catch (Throwable unused) {
            property = "\n";
        }
        f65869d = new d(property);
    }

    public d(String str) {
        int i10 = 0;
        for (int i11 = 0; i11 < 16; i11++) {
            "  ".getChars(0, 2, this.f65870a, i10);
            i10 += 2;
        }
        this.f65872c = str;
    }

    public final void a(f fVar, int i10) throws IOException {
        fVar.L(this.f65872c);
        if (i10 <= 0) {
            return;
        }
        int length = i10 * this.f65871b;
        while (true) {
            char[] cArr = this.f65870a;
            if (length <= cArr.length) {
                fVar.c0(cArr, length);
                return;
            } else {
                fVar.c0(cArr, cArr.length);
                length -= cArr.length;
            }
        }
    }
}
