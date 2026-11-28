package Bd;

import J3.B;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class m extends n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f1262b;

    public m(String str) {
        this.f1262b = str;
    }

    @Override // Bd.n
    public final String a(String str) {
        StringBuilder sbC = G3.f.c(str);
        sbC.append(this.f1262b);
        return sbC.toString();
    }

    public final String toString() {
        return B.a(new StringBuilder("[SuffixTransformer('"), this.f1262b, "')]");
    }
}
