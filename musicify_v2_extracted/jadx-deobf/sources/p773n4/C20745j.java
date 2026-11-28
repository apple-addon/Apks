package p773n4;

import com.google.android.exoplayer2.metadata.id3.InternalFrame;
import java.util.Objects;

/* JADX INFO: renamed from: n4.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20745j extends AbstractC20743h {

    /* JADX INFO: renamed from: b */
    public final String f67366b;

    /* JADX INFO: renamed from: c */
    public final String f67367c;

    /* JADX INFO: renamed from: d */
    public final String f67368d;

    public C20745j(String str, String str2, String str3) {
        super(InternalFrame.f53951ID);
        this.f67366b = str;
        this.f67367c = str2;
        this.f67368d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C20745j.class == obj.getClass()) {
            C20745j c20745j = (C20745j) obj;
            if (Objects.equals(this.f67367c, c20745j.f67367c) && Objects.equals(this.f67366b, c20745j.f67366b) && Objects.equals(this.f67368d, c20745j.f67368d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f67366b;
        int iHashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f67367c;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f67368d;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @Override // p773n4.AbstractC20743h
    public final String toString() {
        return this.f67364a + ": domain=" + this.f67366b + ", description=" + this.f67367c;
    }
}
