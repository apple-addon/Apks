package hk;

import java.util.Arrays;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public char[] f59272a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f59273b;

    public final void a(int i10, int i11) {
        int i12 = i11 + i10;
        char[] cArr = this.f59272a;
        if (cArr.length <= i12) {
            int i13 = i10 * 2;
            if (i12 < i13) {
                i12 = i13;
            }
            char[] cArrCopyOf = Arrays.copyOf(cArr, i12);
            kotlin.jvm.internal.l.f(cArrCopyOf, "copyOf(...)");
            this.f59272a = cArrCopyOf;
        }
    }

    public final void b(String text) {
        kotlin.jvm.internal.l.g(text, "text");
        int length = text.length();
        if (length == 0) {
            return;
        }
        a(this.f59273b, length);
        text.getChars(0, text.length(), this.f59272a, this.f59273b);
        this.f59273b += length;
    }

    public final void c(long j10) {
        b(String.valueOf(j10));
    }

    public final String toString() {
        return new String(this.f59272a, 0, this.f59273b);
    }
}
