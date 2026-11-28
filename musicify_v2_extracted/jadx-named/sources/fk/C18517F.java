package fk;

import dk.InterfaceC18177e;
import java.util.Arrays;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: fk.F */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18517F extends C18540b0 {

    /* JADX INFO: renamed from: m */
    public final boolean f59817m;

    public C18517F(String str, C18518G c18518g) {
        super(str, c18518g, 1);
        this.f59817m = true;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [ai.k, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v2, types: [ai.k, java.lang.Object] */
    @Override // fk.C18540b0
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C18517F) {
            InterfaceC18177e interfaceC18177e = (InterfaceC18177e) obj;
            if (this.f59847a.equals(interfaceC18177e.mo24201h())) {
                C18517F c18517f = (C18517F) obj;
                if (c18517f.f59817m && Arrays.equals((InterfaceC18177e[]) this.f59857k.getValue(), (InterfaceC18177e[]) c18517f.f59857k.getValue())) {
                    int iMo24197d = interfaceC18177e.mo24197d();
                    int i10 = this.f59849c;
                    if (i10 == iMo24197d) {
                        for (int i11 = 0; i11 < i10; i11++) {
                            if (C19981l.m26521c(mo24200g(i11).mo24201h(), interfaceC18177e.mo24200g(i11).mo24201h()) && C19981l.m26521c(mo24200g(i11).getKind(), interfaceC18177e.mo24200g(i11).getKind())) {
                            }
                        }
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // fk.C18540b0
    public final int hashCode() {
        return super.hashCode() * 31;
    }

    @Override // dk.InterfaceC18177e
    public final boolean isInline() {
        return this.f59817m;
    }
}
