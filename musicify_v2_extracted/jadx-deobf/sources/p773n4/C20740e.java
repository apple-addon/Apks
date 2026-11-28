package p773n4;

import com.google.android.exoplayer2.metadata.id3.CommentFrame;
import java.util.Objects;

/* JADX INFO: renamed from: n4.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20740e extends AbstractC20743h {

    /* JADX INFO: renamed from: b */
    public final String f67352b;

    /* JADX INFO: renamed from: c */
    public final String f67353c;

    /* JADX INFO: renamed from: d */
    public final String f67354d;

    public C20740e(String str, String str2, String str3) {
        super(CommentFrame.f53948ID);
        this.f67352b = str;
        this.f67353c = str2;
        this.f67354d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C20740e.class == obj.getClass()) {
            C20740e c20740e = (C20740e) obj;
            if (Objects.equals(this.f67353c, c20740e.f67353c) && Objects.equals(this.f67352b, c20740e.f67352b) && Objects.equals(this.f67354d, c20740e.f67354d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f67352b;
        int iHashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f67353c;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f67354d;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @Override // p773n4.AbstractC20743h
    public final String toString() {
        return this.f67364a + ": language=" + this.f67352b + ", description=" + this.f67353c + ", text=" + this.f67354d;
    }
}
