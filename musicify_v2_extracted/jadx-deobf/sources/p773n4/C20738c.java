package p773n4;

import com.google.android.exoplayer2.metadata.id3.ChapterFrame;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: renamed from: n4.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20738c extends AbstractC20743h {

    /* JADX INFO: renamed from: b */
    public final String f67341b;

    /* JADX INFO: renamed from: c */
    public final int f67342c;

    /* JADX INFO: renamed from: d */
    public final int f67343d;

    /* JADX INFO: renamed from: e */
    public final long f67344e;

    /* JADX INFO: renamed from: f */
    public final long f67345f;

    /* JADX INFO: renamed from: g */
    public final AbstractC20743h[] f67346g;

    public C20738c(String str, int i10, int i11, long j10, long j11, AbstractC20743h[] abstractC20743hArr) {
        super(ChapterFrame.f53946ID);
        this.f67341b = str;
        this.f67342c = i10;
        this.f67343d = i11;
        this.f67344e = j10;
        this.f67345f = j11;
        this.f67346g = abstractC20743hArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C20738c.class == obj.getClass()) {
            C20738c c20738c = (C20738c) obj;
            if (this.f67342c == c20738c.f67342c && this.f67343d == c20738c.f67343d && this.f67344e == c20738c.f67344e && this.f67345f == c20738c.f67345f && Objects.equals(this.f67341b, c20738c.f67341b) && Arrays.equals(this.f67346g, c20738c.f67346g)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i10 = (((((((527 + this.f67342c) * 31) + this.f67343d) * 31) + ((int) this.f67344e)) * 31) + ((int) this.f67345f)) * 31;
        String str = this.f67341b;
        return i10 + (str != null ? str.hashCode() : 0);
    }
}
