package p462wg;

import kotlin.jvm.internal.n;
import p308oi.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d extends n implements a<String> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f82334a = new d(0);

    @Override // p308oi.a
    public final String invoke() {
        StringBuilder sb2 = new StringBuilder("Must be called on a background thread, was called on ");
        i.f82337d.getClass();
        sb2.append(i.a.b());
        sb2.append('.');
        return sb2.toString();
    }
}
