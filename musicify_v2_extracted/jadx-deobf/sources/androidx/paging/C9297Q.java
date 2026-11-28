package androidx.paging;

import java.util.List;
import p292Nj.C4111l;

/* JADX INFO: renamed from: androidx.paging.Q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9297Q extends AbstractC9295O.b<Object, Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C4111l f33093a;

    public C9297Q(C4111l c4111l) {
        this.f33093a = c4111l;
    }

    @Override // androidx.paging.AbstractC9295O.b
    /* JADX INFO: renamed from: a */
    public final void mo13153a(List list) {
        this.f33093a.resumeWith(new AbstractC9320h.a(list, null, null, 0, 0 - list.size()));
    }
}
