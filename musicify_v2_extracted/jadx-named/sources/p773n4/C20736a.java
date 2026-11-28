package p773n4;

import com.google.android.exoplayer2.metadata.id3.ApicFrame;
import java.util.Arrays;
import java.util.Objects;
import p987z3.C25746y;

/* JADX INFO: renamed from: n4.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20736a extends AbstractC20743h {

    /* JADX INFO: renamed from: b */
    public final String f67336b;

    /* JADX INFO: renamed from: c */
    public final String f67337c;

    /* JADX INFO: renamed from: d */
    public final int f67338d;

    /* JADX INFO: renamed from: e */
    public final byte[] f67339e;

    public C20736a(String str, String str2, int i10, byte[] bArr) {
        super(ApicFrame.f53945ID);
        this.f67336b = str;
        this.f67337c = str2;
        this.f67338d = i10;
        this.f67339e = bArr;
    }

    @Override // p987z3.C25747z.a
    /* JADX INFO: renamed from: a */
    public final void mo26666a(C25746y.a aVar) {
        aVar.m32173a(this.f67338d, this.f67339e);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C20736a.class == obj.getClass()) {
            C20736a c20736a = (C20736a) obj;
            if (this.f67338d == c20736a.f67338d && Objects.equals(this.f67336b, c20736a.f67336b) && Objects.equals(this.f67337c, c20736a.f67337c) && Arrays.equals(this.f67339e, c20736a.f67339e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i10 = (527 + this.f67338d) * 31;
        String str = this.f67336b;
        int iHashCode = (i10 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f67337c;
        return Arrays.hashCode(this.f67339e) + ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    @Override // p773n4.AbstractC20743h
    public final String toString() {
        return this.f67364a + ": mimeType=" + this.f67336b + ", description=" + this.f67337c;
    }
}
