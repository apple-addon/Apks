package p798od;

import java.io.Serializable;
import p674hd.InterfaceC18939i;
import p674hd.InterfaceC18946p;
import p832qd.AbstractC22801f;
import p832qd.AbstractC22802g;
import p898ud.AbstractC23492g;

/* JADX INFO: renamed from: od.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC21185c {

    /* JADX INFO: renamed from: J */
    public static final InterfaceC18939i.d f69043J = new InterfaceC18939i.d();

    /* JADX INFO: renamed from: od.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a implements InterfaceC21185c, Serializable {
        private static final long serialVersionUID = 1;

        /* JADX INFO: renamed from: a */
        public final AbstractC21189g f69044a;

        /* JADX INFO: renamed from: b */
        public final AbstractC23492g f69045b;

        public a(AbstractC21189g abstractC21189g, AbstractC23492g abstractC23492g, C21199q c21199q) {
            this.f69044a = abstractC21189g;
            this.f69045b = abstractC23492g;
        }

        @Override // p798od.InterfaceC21185c
        /* JADX INFO: renamed from: a */
        public final AbstractC23492g mo27931a() {
            return this.f69045b;
        }

        @Override // p798od.InterfaceC21185c
        /* JADX INFO: renamed from: b */
        public final InterfaceC18939i.d mo27932b(AbstractC22801f<?> abstractC22801f, Class<?> cls) {
            InterfaceC18939i.d dVarMo27912h;
            InterfaceC18939i.d dVarMo29122d = abstractC22801f.mo29122d(cls);
            AbstractC21183a abstractC21183aM29121c = abstractC22801f.m29121c();
            AbstractC23492g abstractC23492g = this.f69045b;
            return (abstractC23492g == null || (dVarMo27912h = abstractC21183aM29121c.mo27912h(abstractC23492g)) == null) ? dVarMo29122d : dVarMo29122d.m25143d(dVarMo27912h);
        }

        @Override // p798od.InterfaceC21185c
        /* JADX INFO: renamed from: c */
        public final InterfaceC18946p.b mo27933c(AbstractC22801f<?> abstractC22801f, Class<?> cls) {
            InterfaceC18946p.b bVarMo27929y;
            AbstractC22802g abstractC22802g = (AbstractC22802g) abstractC22801f;
            abstractC22802g.m29126h(this.f69044a.f69047b).getClass();
            abstractC22802g.m29126h(cls).getClass();
            InterfaceC18946p.b bVar = abstractC22802g.f76003h.f75988a;
            if (bVar == null) {
                bVar = null;
            }
            InterfaceC18946p.b bVar2 = bVar != null ? bVar : null;
            AbstractC21183a abstractC21183aM29121c = abstractC22801f.m29121c();
            AbstractC23492g abstractC23492g = this.f69045b;
            return (abstractC23492g == null || (bVarMo27929y = abstractC21183aM29121c.mo27929y(abstractC23492g)) == null) ? bVar2 : bVar2.m25145a(bVarMo27929y);
        }
    }

    static {
        InterfaceC18946p.b bVar = InterfaceC18946p.b.f60776e;
    }

    /* JADX INFO: renamed from: a */
    AbstractC23492g mo27931a();

    /* JADX INFO: renamed from: b */
    InterfaceC18939i.d mo27932b(AbstractC22801f<?> abstractC22801f, Class<?> cls);

    /* JADX INFO: renamed from: c */
    InterfaceC18946p.b mo27933c(AbstractC22801f<?> abstractC22801f, Class<?> cls);
}
