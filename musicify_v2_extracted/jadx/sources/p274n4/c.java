package p274n4;

import com.google.android.exoplayer2.metadata.id3.ChapterFrame;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c extends h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f65685b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f65686c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f65687d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f65688e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f65689f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final h[] f65690g;

    public c(String str, int i10, int i11, long j10, long j11, h[] hVarArr) {
        super(ChapterFrame.ID);
        this.f65685b = str;
        this.f65686c = i10;
        this.f65687d = i11;
        this.f65688e = j10;
        this.f65689f = j11;
        this.f65690g = hVarArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && c.class == obj.getClass()) {
            c cVar = (c) obj;
            if (this.f65686c == cVar.f65686c && this.f65687d == cVar.f65687d && this.f65688e == cVar.f65688e && this.f65689f == cVar.f65689f && Objects.equals(this.f65685b, cVar.f65685b) && Arrays.equals(this.f65690g, cVar.f65690g)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i10 = (((((((527 + this.f65686c) * 31) + this.f65687d) * 31) + ((int) this.f65688e)) * 31) + ((int) this.f65689f)) * 31;
        String str = this.f65685b;
        return i10 + (str != null ? str.hashCode() : 0);
    }
}
