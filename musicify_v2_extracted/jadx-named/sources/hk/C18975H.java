package hk;

import java.util.Arrays;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: hk.H */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18975H {

    /* JADX INFO: renamed from: a */
    public char[] f60833a;

    /* JADX INFO: renamed from: b */
    public int f60834b;

    /* JADX INFO: renamed from: a */
    public final void m25176a(int i10, int i11) {
        int i12 = i11 + i10;
        char[] cArr = this.f60833a;
        if (cArr.length <= i12) {
            int i13 = i10 * 2;
            if (i12 < i13) {
                i12 = i13;
            }
            char[] cArrCopyOf = Arrays.copyOf(cArr, i12);
            C19981l.m26524f(cArrCopyOf, "copyOf(...)");
            this.f60833a = cArrCopyOf;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m25177b(String text) {
        C19981l.m26525g(text, "text");
        int length = text.length();
        if (length == 0) {
            return;
        }
        m25176a(this.f60834b, length);
        text.getChars(0, text.length(), this.f60833a, this.f60834b);
        this.f60834b += length;
    }

    /* JADX INFO: renamed from: c */
    public final void m25178c(long j10) {
        m25177b(String.valueOf(j10));
    }

    public final String toString() {
        return new String(this.f60833a, 0, this.f60834b);
    }
}
