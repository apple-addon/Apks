package p762m6;

import p688i6.AbstractC19103h;
import p688i6.C19100e;
import p688i6.C19110o;

/* JADX INFO: renamed from: m6.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20579b implements InterfaceC20580c {

    /* JADX INFO: renamed from: a */
    public final InterfaceC20581d f66760a;

    /* JADX INFO: renamed from: b */
    public final AbstractC19103h f66761b;

    /* JADX INFO: renamed from: m6.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC20580c.a {
        @Override // p762m6.InterfaceC20580c.a
        /* JADX INFO: renamed from: a */
        public final InterfaceC20580c mo27125a(InterfaceC20581d interfaceC20581d, AbstractC19103h abstractC19103h) {
            return new C20579b(interfaceC20581d, abstractC19103h);
        }

        public final boolean equals(Object obj) {
            return obj instanceof a;
        }

        public final int hashCode() {
            return a.class.hashCode();
        }
    }

    public C20579b(InterfaceC20581d interfaceC20581d, AbstractC19103h abstractC19103h) {
        this.f66760a = interfaceC20581d;
        this.f66761b = abstractC19103h;
    }

    @Override // p762m6.InterfaceC20580c
    /* JADX INFO: renamed from: a */
    public final void mo27124a() {
        AbstractC19103h abstractC19103h = this.f66761b;
        boolean z10 = abstractC19103h instanceof C19110o;
        InterfaceC20581d interfaceC20581d = this.f66760a;
        if (z10) {
            interfaceC20581d.mo10386a(((C19110o) abstractC19103h).f61225a);
        } else if (abstractC19103h instanceof C19100e) {
            abstractC19103h.getClass();
            interfaceC20581d.getClass();
        }
    }
}
