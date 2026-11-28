package p808p1;

import p019Aj.AbstractC0144C;

/* JADX INFO: renamed from: p1.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21440e extends AbstractC0144C {

    /* JADX INFO: renamed from: c */
    public static C21440e f69587c;

    @Override // p019Aj.AbstractC0144C
    /* JADX INFO: renamed from: e */
    public final int[] mo324e(int i10) {
        int length = m326g().length();
        if (length <= 0 || i10 >= length) {
            return null;
        }
        if (i10 < 0) {
            i10 = 0;
        }
        while (i10 < length && m326g().charAt(i10) == '\n' && (m326g().charAt(i10) == '\n' || (i10 != 0 && m326g().charAt(i10 - 1) != '\n'))) {
            i10++;
        }
        if (i10 >= length) {
            return null;
        }
        int i11 = i10 + 1;
        while (i11 < length && !m28183j(i11)) {
            i11++;
        }
        return m325f(i10, i11);
    }

    @Override // p019Aj.AbstractC0144C
    /* JADX INFO: renamed from: h */
    public final int[] mo327h(int i10) {
        int length = m326g().length();
        if (length <= 0 || i10 <= 0) {
            return null;
        }
        if (i10 > length) {
            i10 = length;
        }
        while (i10 > 0 && m326g().charAt(i10 - 1) == '\n' && !m28183j(i10)) {
            i10--;
        }
        if (i10 <= 0) {
            return null;
        }
        int i11 = i10 - 1;
        while (i11 > 0 && (m326g().charAt(i11) == '\n' || (i11 != 0 && m326g().charAt(i11 - 1) != '\n'))) {
            i11--;
        }
        return m325f(i11, i10);
    }

    /* JADX INFO: renamed from: j */
    public final boolean m28183j(int i10) {
        if (i10 <= 0 || m326g().charAt(i10 - 1) == '\n') {
            return false;
        }
        return i10 == m326g().length() || m326g().charAt(i10) == '\n';
    }
}
