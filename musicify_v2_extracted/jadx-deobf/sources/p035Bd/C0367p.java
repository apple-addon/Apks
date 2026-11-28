package p035Bd;

import java.io.Serializable;
import p013Ad.C0116b;
import p798od.C21200r;

/* JADX INFO: renamed from: Bd.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0367p implements Serializable {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a */
    public final transient C0361j<C0116b, C21200r> f1248a = new C0361j<>(20, 200);

    public Object readResolve() {
        return new C0367p();
    }
}
