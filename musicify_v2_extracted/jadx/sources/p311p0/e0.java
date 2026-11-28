package p311p0;

import F9.h;
import android.view.textclassifier.TextClassification;
import kotlin.jvm.internal.l;
import p507z1.W;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CharSequence f67593a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f67594b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextClassification f67595c;

    public e0(CharSequence charSequence, long j10, TextClassification textClassification) {
        this.f67593a = charSequence;
        this.f67594b = j10;
        this.f67595c = textClassification;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e0)) {
            return false;
        }
        e0 e0Var = (e0) obj;
        return l.c(this.f67593a, e0Var.f67593a) && W.c(this.f67594b, e0Var.f67594b) && l.c(this.f67595c, e0Var.f67595c);
    }

    public final int hashCode() {
        int iHashCode = this.f67593a.hashCode() * 31;
        int i10 = W.f86328c;
        return this.f67595c.hashCode() + h.b(iHashCode, 31, this.f67594b);
    }

    public final String toString() {
        return "TextClassificationResult(text=" + ((Object) this.f67593a) + ", selection=" + ((Object) W.i(this.f67594b)) + ", textClassification=" + this.f67595c + ')';
    }
}
