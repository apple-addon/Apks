package p773n4;

import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: renamed from: n4.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20747l extends AbstractC20743h {

    /* JADX INFO: renamed from: b */
    public final String f67374b;

    /* JADX INFO: renamed from: c */
    public final byte[] f67375c;

    public C20747l(String str, byte[] bArr) {
        super("PRIV");
        this.f67374b = str;
        this.f67375c = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C20747l.class == obj.getClass()) {
            C20747l c20747l = (C20747l) obj;
            if (Objects.equals(this.f67374b, c20747l.f67374b) && Arrays.equals(this.f67375c, c20747l.f67375c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f67374b;
        return Arrays.hashCode(this.f67375c) + ((527 + (str != null ? str.hashCode() : 0)) * 31);
    }

    @Override // p773n4.AbstractC20743h
    public final String toString() {
        return this.f67364a + ": owner=" + this.f67374b;
    }
}
