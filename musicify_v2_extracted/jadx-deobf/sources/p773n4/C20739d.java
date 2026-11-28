package p773n4;

import com.google.android.exoplayer2.metadata.id3.ChapterTocFrame;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: renamed from: n4.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20739d extends AbstractC20743h {

    /* JADX INFO: renamed from: b */
    public final String f67347b;

    /* JADX INFO: renamed from: c */
    public final boolean f67348c;

    /* JADX INFO: renamed from: d */
    public final boolean f67349d;

    /* JADX INFO: renamed from: e */
    public final String[] f67350e;

    /* JADX INFO: renamed from: f */
    public final AbstractC20743h[] f67351f;

    public C20739d(String str, boolean z10, boolean z11, String[] strArr, AbstractC20743h[] abstractC20743hArr) {
        super(ChapterTocFrame.f53947ID);
        this.f67347b = str;
        this.f67348c = z10;
        this.f67349d = z11;
        this.f67350e = strArr;
        this.f67351f = abstractC20743hArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C20739d.class == obj.getClass()) {
            C20739d c20739d = (C20739d) obj;
            if (this.f67348c == c20739d.f67348c && this.f67349d == c20739d.f67349d && Objects.equals(this.f67347b, c20739d.f67347b) && Arrays.equals(this.f67350e, c20739d.f67350e) && Arrays.equals(this.f67351f, c20739d.f67351f)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i10 = (((527 + (this.f67348c ? 1 : 0)) * 31) + (this.f67349d ? 1 : 0)) * 31;
        String str = this.f67347b;
        return i10 + (str != null ? str.hashCode() : 0);
    }
}
