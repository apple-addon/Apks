package p558b0;

import p649g1.C18622b;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: b0.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9707p implements InterfaceC21233l<C18622b, Boolean> {

    /* JADX INFO: renamed from: a */
    public static final C9707p f35160a = new C9707p();

    @Override // p803oi.InterfaceC21233l
    public final Boolean invoke(C18622b c18622b) {
        EnumC9621N0 enumC9621N0M13987a = C9627P0.f34865a.m13987a(c18622b.f60038a);
        return Boolean.valueOf(enumC9621N0M13987a == EnumC9621N0.COPY || enumC9621N0M13987a == EnumC9621N0.CUT);
    }
}
