package mk;

import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: mk.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC20708a {

    /* JADX INFO: renamed from: a */
    public final String f67280a;

    /* JADX INFO: renamed from: b */
    public final boolean f67281b;

    /* JADX INFO: renamed from: c */
    public C20710c f67282c;

    /* JADX INFO: renamed from: d */
    public long f67283d;

    public AbstractC20708a(String name, boolean z10) {
        C19981l.m26525g(name, "name");
        this.f67280a = name;
        this.f67281b = z10;
        this.f67283d = -1L;
    }

    /* JADX INFO: renamed from: a */
    public abstract long mo26930a();

    public final String toString() {
        return this.f67280a;
    }
}
