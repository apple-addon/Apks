package p760m4;

import java.util.Arrays;
import p987z3.C25746y;
import p987z3.C25747z;

/* JADX INFO: renamed from: m4.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20575c implements C25747z.a {

    /* JADX INFO: renamed from: a */
    public final byte[] f66744a;

    /* JADX INFO: renamed from: b */
    public final String f66745b;

    /* JADX INFO: renamed from: c */
    public final String f66746c;

    public C20575c(byte[] bArr, String str, String str2) {
        this.f66744a = bArr;
        this.f66745b = str;
        this.f66746c = str2;
    }

    @Override // p987z3.C25747z.a
    /* JADX INFO: renamed from: a */
    public final void mo26666a(C25746y.a aVar) {
        String str = this.f66745b;
        if (str != null) {
            aVar.f89146a = str;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C20575c.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.f66744a, ((C20575c) obj).f66744a);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f66744a);
    }

    public final String toString() {
        return "ICY: title=\"" + this.f66745b + "\", url=\"" + this.f66746c + "\", rawMetadata.length=\"" + this.f66744a.length + "\"";
    }
}
