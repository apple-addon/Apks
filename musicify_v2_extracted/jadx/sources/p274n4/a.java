package p274n4;

import com.google.android.exoplayer2.metadata.id3.ApicFrame;
import java.util.Arrays;
import java.util.Objects;
import p509z3.y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a extends h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f65680b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f65681c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f65682d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f65683e;

    public a(String str, String str2, int i10, byte[] bArr) {
        super(ApicFrame.ID);
        this.f65680b = str;
        this.f65681c = str2;
        this.f65682d = i10;
        this.f65683e = bArr;
    }

    @Override // z3.z.a
    public final void a(y.a aVar) {
        aVar.a(this.f65682d, this.f65683e);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && a.class == obj.getClass()) {
            a aVar = (a) obj;
            if (this.f65682d == aVar.f65682d && Objects.equals(this.f65680b, aVar.f65680b) && Objects.equals(this.f65681c, aVar.f65681c) && Arrays.equals(this.f65683e, aVar.f65683e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i10 = (527 + this.f65682d) * 31;
        String str = this.f65680b;
        int iHashCode = (i10 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f65681c;
        return Arrays.hashCode(this.f65683e) + ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    @Override // p274n4.h
    public final String toString() {
        return this.f65708a + ": mimeType=" + this.f65680b + ", description=" + this.f65681c;
    }
}
