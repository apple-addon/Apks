package Bd;

import java.io.Serializable;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class p implements Serializable {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final transient j<Ad.b, p303od.r> f1266a = new j<>(20, 200);

    public Object readResolve() {
        return new p();
    }
}
