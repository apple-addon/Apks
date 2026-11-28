package p786o1;

import p195J3.C2497f;
import p398T0.InterfaceC6258v;

/* JADX INFO: renamed from: o1.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20998f implements InterfaceC6258v {

    /* JADX INFO: renamed from: a */
    public static final C20998f f68429a = new C20998f();

    /* JADX INFO: renamed from: b */
    public static Boolean f68430b;

    @Override // p398T0.InterfaceC6258v
    /* JADX INFO: renamed from: b */
    public final void mo8583b(boolean z10) {
        f68430b = Boolean.valueOf(z10);
    }

    @Override // p398T0.InterfaceC6258v
    /* JADX INFO: renamed from: d */
    public final boolean mo8585d() {
        Boolean bool = f68430b;
        if (bool != null) {
            return bool.booleanValue();
        }
        throw C2497f.m3983a("canFocus is read before it is written");
    }
}
