package androidx.paging;

import java.util.List;
import kotlin.jvm.internal.C19981l;
import p292Nj.C4111l;

/* JADX INFO: renamed from: androidx.paging.P */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9296P extends AbstractC9295O.a<Object, Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C4111l f33092a;

    public C9296P(C4111l c4111l, boolean z10) {
        this.f33092a = c4111l;
    }

    @Override // androidx.paging.AbstractC9295O.a
    /* JADX INFO: renamed from: a */
    public final void mo13152a(List data) {
        C19981l.m26525g(data, "data");
        this.f33092a.resumeWith(new AbstractC9320h.a(data, null, null, Integer.MIN_VALUE, Integer.MIN_VALUE));
    }
}
