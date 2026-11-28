package p312p1;

import Aj.C;

/* JADX INFO: renamed from: p1.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5654e extends C {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static C5654e f67902c;

    @Override // Aj.C
    public final int[] e(int i10) {
        int length = g().length();
        if (length <= 0 || i10 >= length) {
            return null;
        }
        if (i10 < 0) {
            i10 = 0;
        }
        while (i10 < length && g().charAt(i10) == '\n' && (g().charAt(i10) == '\n' || (i10 != 0 && g().charAt(i10 - 1) != '\n'))) {
            i10++;
        }
        if (i10 >= length) {
            return null;
        }
        int i11 = i10 + 1;
        while (i11 < length && !j(i11)) {
            i11++;
        }
        return f(i10, i11);
    }

    @Override // Aj.C
    public final int[] h(int i10) {
        int length = g().length();
        if (length <= 0 || i10 <= 0) {
            return null;
        }
        if (i10 > length) {
            i10 = length;
        }
        while (i10 > 0 && g().charAt(i10 - 1) == '\n' && !j(i10)) {
            i10--;
        }
        if (i10 <= 0) {
            return null;
        }
        int i11 = i10 - 1;
        while (i11 > 0 && (g().charAt(i11) == '\n' || (i11 != 0 && g().charAt(i11 - 1) != '\n'))) {
            i11--;
        }
        return f(i11, i10);
    }

    public final boolean j(int i10) {
        if (i10 <= 0 || g().charAt(i10 - 1) == '\n') {
            return false;
        }
        return i10 == g().length() || g().charAt(i10) == '\n';
    }
}
