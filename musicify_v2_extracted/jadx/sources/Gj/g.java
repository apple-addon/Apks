package Gj;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class g implements Iterator<String>, p328pi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5548a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5549b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f5550c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f5551d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f5552e;

    public g(String string) {
        kotlin.jvm.internal.l.g(string, "string");
        this.f5548a = string;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i10;
        int i11;
        int i12 = this.f5549b;
        if (i12 != 0) {
            return i12 == 1;
        }
        if (this.f5552e < 0) {
            this.f5549b = 2;
            return false;
        }
        String str = this.f5548a;
        int length = str.length();
        int length2 = str.length();
        for (int i13 = this.f5550c; i13 < length2; i13++) {
            char cCharAt = str.charAt(i13);
            if (cCharAt == '\n' || cCharAt == '\r') {
                i10 = (cCharAt == '\r' && (i11 = i13 + 1) < str.length() && str.charAt(i11) == '\n') ? 2 : 1;
                length = i13;
                this.f5549b = 1;
                this.f5552e = i10;
                this.f5551d = length;
                return true;
            }
        }
        i10 = -1;
        this.f5549b = 1;
        this.f5552e = i10;
        this.f5551d = length;
        return true;
    }

    @Override // java.util.Iterator
    public final String next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f5549b = 0;
        int i10 = this.f5551d;
        int i11 = this.f5550c;
        this.f5550c = this.f5552e + i10;
        return this.f5548a.subSequence(i11, i10).toString();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
