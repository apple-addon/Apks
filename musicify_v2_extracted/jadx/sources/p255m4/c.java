package p255m4;

import java.util.Arrays;
import p509z3.y;
import p509z3.z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c implements z.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f65093a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f65094b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f65095c;

    public c(byte[] bArr, String str, String str2) {
        this.f65093a = bArr;
        this.f65094b = str;
        this.f65095c = str2;
    }

    @Override // z3.z.a
    public final void a(y.a aVar) {
        String str = this.f65094b;
        if (str != null) {
            aVar.f87203a = str;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || c.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.f65093a, ((c) obj).f65093a);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f65093a);
    }

    public final String toString() {
        return "ICY: title=\"" + this.f65094b + "\", url=\"" + this.f65095c + "\", rawMetadata.length=\"" + this.f65093a.length + "\"";
    }
}
