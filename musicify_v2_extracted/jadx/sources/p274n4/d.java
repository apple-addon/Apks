package p274n4;

import com.google.android.exoplayer2.metadata.id3.ChapterTocFrame;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d extends h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f65691b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f65692c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f65693d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String[] f65694e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final h[] f65695f;

    public d(String str, boolean z10, boolean z11, String[] strArr, h[] hVarArr) {
        super(ChapterTocFrame.ID);
        this.f65691b = str;
        this.f65692c = z10;
        this.f65693d = z11;
        this.f65694e = strArr;
        this.f65695f = hVarArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && d.class == obj.getClass()) {
            d dVar = (d) obj;
            if (this.f65692c == dVar.f65692c && this.f65693d == dVar.f65693d && Objects.equals(this.f65691b, dVar.f65691b) && Arrays.equals(this.f65694e, dVar.f65694e) && Arrays.equals(this.f65695f, dVar.f65695f)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i10 = (((527 + (this.f65692c ? 1 : 0)) * 31) + (this.f65693d ? 1 : 0)) * 31;
        String str = this.f65691b;
        return i10 + (str != null ? str.hashCode() : 0);
    }
}
