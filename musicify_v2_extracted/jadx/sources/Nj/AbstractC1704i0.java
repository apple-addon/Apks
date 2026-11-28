package Nj;

import java.io.Closeable;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: Nj.i0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC1704i0 extends C implements Closeable, AutoCloseable {
    static {
        C.a baseKey = C.f13559a;
        kotlin.jvm.internal.l.g(baseKey, "baseKey");
    }

    public abstract Executor z0();
}
