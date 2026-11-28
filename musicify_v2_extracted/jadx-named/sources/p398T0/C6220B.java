package p398T0;

import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p294O0.InterfaceC4280i;
import p786o1.AbstractC20986Y;

/* JADX INFO: renamed from: T0.B */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m26487d2 = {"LT0/B;", "Lo1/Y;", "LT0/F;", "ui"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
final /* data */ class C6220B extends AbstractC20986Y<C6224F> {

    /* JADX INFO: renamed from: a */
    public final C6219A f20944a;

    public C6220B(C6219A c6219a) {
        this.f20944a = c6219a;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: a */
    public final InterfaceC4280i.c mo3013a() {
        C6224F c6224f = new C6224F();
        c6224f.f20945L = this.f20944a;
        return c6224f;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: c */
    public final void mo3014c(InterfaceC4280i.c cVar) {
        C6224F c6224f = (C6224F) cVar;
        c6224f.f20945L.f20943a.m411s(c6224f);
        C6219A c6219a = this.f20944a;
        c6224f.f20945L = c6219a;
        c6219a.f20943a.m403e(c6224f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C6220B) && C19981l.m26521c(this.f20944a, ((C6220B) obj).f20944a);
    }

    public final int hashCode() {
        return this.f20944a.hashCode();
    }

    public final String toString() {
        return "FocusRequesterElement(focusRequester=" + this.f20944a + ')';
    }
}
