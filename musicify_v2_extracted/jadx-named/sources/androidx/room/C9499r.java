package androidx.room;

import bi.C10087z;
import java.util.Set;
import kotlin.jvm.internal.C19981l;
import p129G.C1477b;

/* JADX INFO: renamed from: androidx.room.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9499r {

    /* JADX INFO: renamed from: a */
    public final C9491j.a f34315a;

    /* JADX INFO: renamed from: b */
    public final int[] f34316b;

    /* JADX INFO: renamed from: c */
    public final String[] f34317c;

    /* JADX INFO: renamed from: d */
    public final Set<String> f34318d;

    public C9499r(C9491j.a observer, int[] tableIds, String[] tableNames) {
        C19981l.m26525g(observer, "observer");
        C19981l.m26525g(tableIds, "tableIds");
        C19981l.m26525g(tableNames, "tableNames");
        this.f34315a = observer;
        this.f34316b = tableIds;
        this.f34317c = tableNames;
        if (tableIds.length != tableNames.length) {
            throw new IllegalStateException("Check failed.");
        }
        this.f34318d = !(tableNames.length == 0) ? C1477b.m2539m(tableNames[0]) : C10087z.f36821a;
    }
}
