package p283ne;

import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Boolean f65921a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f65922b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AbstractC5527b f65923c;

    public S(AbstractC5527b abstractC5527b) {
        Boolean bool = Boolean.TRUE;
        Objects.requireNonNull(abstractC5527b);
        this.f65923c = abstractC5527b;
        this.f65921a = bool;
        this.f65922b = false;
    }

    public abstract void a(Boolean bool);
}
