package fk;

import java.util.Arrays;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class F extends C4958b0 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f58267m;

    public F(String str, G g10) {
        super(str, g10, 1);
        this.f58267m = true;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [ai.k, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v2, types: [ai.k, java.lang.Object] */
    @Override // fk.C4958b0
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof F) {
            p088dk.e eVar = (p088dk.e) obj;
            if (this.f58297a.equals(eVar.h())) {
                F f10 = (F) obj;
                if (f10.f58267m && Arrays.equals((p088dk.e[]) this.f58307k.getValue(), (p088dk.e[]) f10.f58307k.getValue())) {
                    int iD = eVar.d();
                    int i10 = this.f58299c;
                    if (i10 == iD) {
                        for (int i11 = 0; i11 < i10; i11++) {
                            if (kotlin.jvm.internal.l.c(g(i11).h(), eVar.g(i11).h()) && kotlin.jvm.internal.l.c(g(i11).getKind(), eVar.g(i11).getKind())) {
                            }
                        }
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // fk.C4958b0
    public final int hashCode() {
        return super.hashCode() * 31;
    }

    @Override // p088dk.e
    public final boolean isInline() {
        return this.f58267m;
    }
}
