package p274n4;

import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class l extends h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f65718b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f65719c;

    public l(String str, byte[] bArr) {
        super("PRIV");
        this.f65718b = str;
        this.f65719c = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && l.class == obj.getClass()) {
            l lVar = (l) obj;
            if (Objects.equals(this.f65718b, lVar.f65718b) && Arrays.equals(this.f65719c, lVar.f65719c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f65718b;
        return Arrays.hashCode(this.f65719c) + ((527 + (str != null ? str.hashCode() : 0)) * 31);
    }

    @Override // p274n4.h
    public final String toString() {
        return this.f65708a + ": owner=" + this.f65718b;
    }
}
