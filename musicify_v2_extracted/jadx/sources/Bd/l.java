package Bd;

import J3.B;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class l extends n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f1261b;

    public l(String str) {
        this.f1261b = str;
    }

    @Override // Bd.n
    public final String a(String str) {
        return B.a(new StringBuilder(), this.f1261b, str);
    }

    public final String toString() {
        return B.a(new StringBuilder("[PrefixTransformer('"), this.f1261b, "')]");
    }
}
