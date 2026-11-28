package p903uj;

import dj.C18164c;
import p040Bi.C0428s;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: uj.j0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23584j0 implements InterfaceC21233l<C18164c, Boolean> {
    @Override // p803oi.InterfaceC21233l
    public final Boolean invoke(C18164c c18164c) {
        C18164c c18164c2 = c18164c;
        if (c18164c2 != null) {
            return Boolean.valueOf(!c18164c2.equals(C0428s.a.f1536y));
        }
        throw new IllegalArgumentException("Argument for @NotNull parameter 'name' of kotlin/reflect/jvm/internal/impl/types/TypeSubstitutor$1.invoke must not be null");
    }
}
