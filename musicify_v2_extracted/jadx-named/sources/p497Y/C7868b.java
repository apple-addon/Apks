package p497Y;

import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p294O0.InterfaceC4280i;
import p786o1.AbstractC20986Y;

/* JADX INFO: renamed from: Y.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m26487d2 = {"LY/b;", "Lo1/Y;", "LY/f;", "foundation"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
final class C7868b extends AbstractC20986Y<C7872f> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC7867a f26854a;

    public C7868b(InterfaceC7867a interfaceC7867a) {
        this.f26854a = interfaceC7867a;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: a */
    public final InterfaceC4280i.c mo3013a() {
        return new C7872f(this.f26854a);
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: c */
    public final void mo3014c(InterfaceC4280i.c cVar) {
        ((C7872f) cVar).m10317r2(this.f26854a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C7868b) {
            return C19981l.m26521c(this.f26854a, ((C7868b) obj).f26854a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f26854a.hashCode();
    }
}
