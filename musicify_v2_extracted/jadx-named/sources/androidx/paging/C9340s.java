package androidx.paging;

import kotlin.jvm.internal.C19981l;
import p292Nj.C4101g;
import p402T4.C6303W;
import p402T4.EnumC6285D;

/* JADX INFO: renamed from: androidx.paging.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9340s extends AbstractC9299T.e {

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C9339r<Object, Object> f33354d;

    public C9340s(C9339r<Object, Object> c9339r) {
        this.f33354d = c9339r;
    }

    @Override // androidx.paging.AbstractC9299T.e
    /* JADX INFO: renamed from: a */
    public final void mo13180a(EnumC6285D type, AbstractC9345x state) {
        C19981l.m26525g(type, "type");
        C19981l.m26525g(state, "state");
        C9318g c9318g = this.f33354d.f33349f;
        C6303W c6303w = new C6303W(c9318g, type, state, null);
        C4101g.m6221c(c9318g.f33102b, c9318g.f33103c, null, c6303w, 2);
    }
}
