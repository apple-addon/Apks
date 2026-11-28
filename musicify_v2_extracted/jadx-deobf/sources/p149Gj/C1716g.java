package p149Gj;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.C19981l;
import p819pi.InterfaceC21665a;

/* JADX INFO: renamed from: Gj.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1716g implements Iterator<String>, InterfaceC21665a {

    /* JADX INFO: renamed from: a */
    public final String f5594a;

    /* JADX INFO: renamed from: b */
    public int f5595b;

    /* JADX INFO: renamed from: c */
    public int f5596c;

    /* JADX INFO: renamed from: d */
    public int f5597d;

    /* JADX INFO: renamed from: e */
    public int f5598e;

    public C1716g(String string) {
        C19981l.m26525g(string, "string");
        this.f5594a = string;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i10;
        int i11;
        int i12 = this.f5595b;
        if (i12 != 0) {
            return i12 == 1;
        }
        if (this.f5598e < 0) {
            this.f5595b = 2;
            return false;
        }
        String str = this.f5594a;
        int length = str.length();
        int length2 = str.length();
        for (int i13 = this.f5596c; i13 < length2; i13++) {
            char cCharAt = str.charAt(i13);
            if (cCharAt == '\n' || cCharAt == '\r') {
                i10 = (cCharAt == '\r' && (i11 = i13 + 1) < str.length() && str.charAt(i11) == '\n') ? 2 : 1;
                length = i13;
                this.f5595b = 1;
                this.f5598e = i10;
                this.f5597d = length;
                return true;
            }
        }
        i10 = -1;
        this.f5595b = 1;
        this.f5598e = i10;
        this.f5597d = length;
        return true;
    }

    @Override // java.util.Iterator
    public final String next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f5595b = 0;
        int i10 = this.f5597d;
        int i11 = this.f5596c;
        this.f5596c = this.f5598e + i10;
        return this.f5594a.subSequence(i11, i10).toString();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
