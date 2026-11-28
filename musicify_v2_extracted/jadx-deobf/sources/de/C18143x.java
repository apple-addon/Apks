package de;

import be.C9969Q;
import ge.C18731a;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: renamed from: de.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18143x {

    /* JADX INFO: renamed from: a */
    public C9969Q f58374a;

    /* JADX INFO: renamed from: b */
    public final AtomicLong f58375b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C18127h f58376c;

    public C18143x(C18127h c18127h) {
        Objects.requireNonNull(c18127h);
        this.f58376c = c18127h;
        this.f58375b = new AtomicLong((C18731a.f60327b.nextLong() & 65535) * 10000);
    }
}
