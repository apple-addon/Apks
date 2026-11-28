package p274n4;

import com.google.android.exoplayer2.metadata.id3.CommentFrame;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e extends h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f65696b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f65697c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f65698d;

    public e(String str, String str2, String str3) {
        super(CommentFrame.ID);
        this.f65696b = str;
        this.f65697c = str2;
        this.f65698d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && e.class == obj.getClass()) {
            e eVar = (e) obj;
            if (Objects.equals(this.f65697c, eVar.f65697c) && Objects.equals(this.f65696b, eVar.f65696b) && Objects.equals(this.f65698d, eVar.f65698d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f65696b;
        int iHashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f65697c;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f65698d;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @Override // p274n4.h
    public final String toString() {
        return this.f65708a + ": language=" + this.f65696b + ", description=" + this.f65697c + ", text=" + this.f65698d;
    }
}
