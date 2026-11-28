package p035Bd;

import p133G3.C1491f;
import p195J3.C2446B;

/* JADX INFO: renamed from: Bd.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0364m extends AbstractC0365n {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f1244b;

    public C0364m(String str) {
        this.f1244b = str;
    }

    @Override // p035Bd.AbstractC0365n
    /* JADX INFO: renamed from: a */
    public final String mo601a(String str) {
        StringBuilder sbM2562c = C1491f.m2562c(str);
        sbM2562c.append(this.f1244b);
        return sbM2562c.toString();
    }

    public final String toString() {
        return C2446B.m3847a(new StringBuilder("[SuffixTransformer('"), this.f1244b, "')]");
    }
}
