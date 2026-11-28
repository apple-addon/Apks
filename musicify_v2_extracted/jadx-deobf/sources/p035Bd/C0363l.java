package p035Bd;

import p195J3.C2446B;

/* JADX INFO: renamed from: Bd.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0363l extends AbstractC0365n {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f1243b;

    public C0363l(String str) {
        this.f1243b = str;
    }

    @Override // p035Bd.AbstractC0365n
    /* JADX INFO: renamed from: a */
    public final String mo601a(String str) {
        return C2446B.m3847a(new StringBuilder(), this.f1243b, str);
    }

    public final String toString() {
        return C2446B.m3847a(new StringBuilder("[PrefixTransformer('"), this.f1243b, "')]");
    }
}
