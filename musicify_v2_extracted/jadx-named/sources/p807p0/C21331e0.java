package p807p0;

import android.view.textclassifier.TextClassification;
import kotlin.jvm.internal.C19981l;
import p118F9.C1362h;
import p985z1.C25664W;

/* JADX INFO: renamed from: p0.e0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21331e0 {

    /* JADX INFO: renamed from: a */
    public final CharSequence f69273a;

    /* JADX INFO: renamed from: b */
    public final long f69274b;

    /* JADX INFO: renamed from: c */
    public final TextClassification f69275c;

    public C21331e0(CharSequence charSequence, long j10, TextClassification textClassification) {
        this.f69273a = charSequence;
        this.f69274b = j10;
        this.f69275c = textClassification;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21331e0)) {
            return false;
        }
        C21331e0 c21331e0 = (C21331e0) obj;
        return C19981l.m26521c(this.f69273a, c21331e0.f69273a) && C25664W.m31987c(this.f69274b, c21331e0.f69274b) && C19981l.m26521c(this.f69275c, c21331e0.f69275c);
    }

    public final int hashCode() {
        int iHashCode = this.f69273a.hashCode() * 31;
        int i10 = C25664W.f88246c;
        return this.f69275c.hashCode() + C1362h.m2292b(iHashCode, 31, this.f69274b);
    }

    public final String toString() {
        return "TextClassificationResult(text=" + ((Object) this.f69273a) + ", selection=" + ((Object) C25664W.m31993i(this.f69274b)) + ", textClassification=" + this.f69275c + ')';
    }
}
