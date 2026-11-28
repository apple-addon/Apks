package p035Bd;

import p195J3.C2446B;

/* JADX INFO: renamed from: Bd.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0362k extends AbstractC0365n {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f1241b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f1242c;

    public C0362k(String str, String str2) {
        this.f1241b = str;
        this.f1242c = str2;
    }

    @Override // p035Bd.AbstractC0365n
    /* JADX INFO: renamed from: a */
    public final String mo601a(String str) {
        return this.f1241b + str + this.f1242c;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("[PreAndSuffixTransformer('");
        sb2.append(this.f1241b);
        sb2.append("','");
        return C2446B.m3847a(sb2, this.f1242c, "')]");
    }
}
