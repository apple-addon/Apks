package mk;

import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f65624a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f65625b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public c f65626c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f65627d;

    public a(String name, boolean z10) {
        l.g(name, "name");
        this.f65624a = name;
        this.f65625b = z10;
        this.f65627d = -1L;
    }

    public abstract long a();

    public final String toString() {
        return this.f65624a;
    }
}
