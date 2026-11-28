package Bd;

import J3.B;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class k extends n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f1259b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f1260c;

    public k(String str, String str2) {
        this.f1259b = str;
        this.f1260c = str2;
    }

    @Override // Bd.n
    public final String a(String str) {
        return this.f1259b + str + this.f1260c;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("[PreAndSuffixTransformer('");
        sb2.append(this.f1259b);
        sb2.append("','");
        return B.a(sb2, this.f1260c, "')]");
    }
}
