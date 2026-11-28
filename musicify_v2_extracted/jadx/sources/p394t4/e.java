package p394t4;

import J3.C1340h;
import Z3.J;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e implements J {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final e f75966b = new e(true);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final e f75967c = new e(false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f75968a;

    public e(boolean z10) {
        this.f75968a = z10;
    }

    public final String toString() {
        return C1340h.b(new StringBuilder("IncorrectFragmentation{expected="), !this.f75968a, "}");
    }
}
