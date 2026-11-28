package p877t4;

import p195J3.C2501h;
import p521Z3.InterfaceC8180J;

/* JADX INFO: renamed from: t4.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23270e implements InterfaceC8180J {

    /* JADX INFO: renamed from: b */
    public static final C23270e f77706b = new C23270e(true);

    /* JADX INFO: renamed from: c */
    public static final C23270e f77707c = new C23270e(false);

    /* JADX INFO: renamed from: a */
    public final boolean f77708a;

    public C23270e(boolean z10) {
        this.f77708a = z10;
    }

    public final String toString() {
        return C2501h.m3991b(new StringBuilder("IncorrectFragmentation{expected="), !this.f77708a, "}");
    }
}
