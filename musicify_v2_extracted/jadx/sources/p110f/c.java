package p110f;

import java.util.UUID;
import kotlin.jvm.internal.n;
import p308oi.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c extends n implements a<String> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f57445a = new c(0);

    @Override // p308oi.a
    public final String invoke() {
        return UUID.randomUUID().toString();
    }
}
