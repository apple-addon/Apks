package androidx.room;

import java.util.Set;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C2976j.a f33800a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f33801b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String[] f33802c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Set<String> f33803d;

    public r(C2976j.a observer, int[] tableIds, String[] tableNames) {
        kotlin.jvm.internal.l.g(observer, "observer");
        kotlin.jvm.internal.l.g(tableIds, "tableIds");
        kotlin.jvm.internal.l.g(tableNames, "tableNames");
        this.f33800a = observer;
        this.f33801b = tableIds;
        this.f33802c = tableNames;
        if (tableIds.length != tableNames.length) {
            throw new IllegalStateException("Check failed.");
        }
        this.f33803d = !(tableNames.length == 0) ? G.b.m(tableNames[0]) : p042bi.z.f36260a;
    }
}
