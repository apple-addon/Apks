package p462wg;

import kotlin.jvm.internal.n;
import p308oi.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class h extends n implements a<String> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f82336a = new h(0);

    @Override // p308oi.a
    public final String invoke() {
        StringBuilder sb2 = new StringBuilder("Must not be called on a main thread, was called on ");
        i.f82337d.getClass();
        sb2.append(i.a.b());
        sb2.append('.');
        return sb2.toString();
    }
}
