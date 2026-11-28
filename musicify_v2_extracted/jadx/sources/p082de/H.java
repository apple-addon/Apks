package p082de;

import java.util.HashSet;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashSet f56753a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f56754b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final G f56755c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f56756d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C4929h f56757e;

    public H(C4929h c4929h) {
        Objects.requireNonNull(c4929h);
        this.f56757e = c4929h;
        this.f56753a = new HashSet();
        this.f56754b = 500L;
        this.f56755c = new G(this);
    }
}
