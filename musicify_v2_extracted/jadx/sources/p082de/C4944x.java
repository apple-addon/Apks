package p082de;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicLong;
import p038be.Q;
import p146ge.C4992a;

/* JADX INFO: renamed from: de.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4944x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Q f56865a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicLong f56866b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C4929h f56867c;

    public C4944x(C4929h c4929h) {
        Objects.requireNonNull(c4929h);
        this.f56867c = c4929h;
        this.f56866b = new AtomicLong((C4992a.f58769b.nextLong() & 65535) * 10000);
    }
}
