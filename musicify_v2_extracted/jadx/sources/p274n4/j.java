package p274n4;

import com.google.android.exoplayer2.metadata.id3.InternalFrame;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j extends h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f65710b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f65711c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f65712d;

    public j(String str, String str2, String str3) {
        super(InternalFrame.ID);
        this.f65710b = str;
        this.f65711c = str2;
        this.f65712d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && j.class == obj.getClass()) {
            j jVar = (j) obj;
            if (Objects.equals(this.f65711c, jVar.f65711c) && Objects.equals(this.f65710b, jVar.f65710b) && Objects.equals(this.f65712d, jVar.f65712d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f65710b;
        int iHashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f65711c;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f65712d;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @Override // p274n4.h
    public final String toString() {
        return this.f65708a + ": domain=" + this.f65710b + ", description=" + this.f65711c;
    }
}
