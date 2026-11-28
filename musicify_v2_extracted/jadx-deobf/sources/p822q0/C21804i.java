package p822q0;

import fi.EnumC18475a;
import kotlin.Unit;
import p212K.EnumC2970O0;
import p293O.AbstractC4180T;
import p293O.C4201c0;
import p293O.InterfaceC4188X;
import p293O.InterfaceC4207e0;
import p902ui.C23539j;
import p984z0.C25641z0;

/* JADX INFO: renamed from: q0.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21804i implements InterfaceC4207e0 {

    /* JADX INFO: renamed from: a */
    public final a f70893a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C21807j<Object> f70894b;

    /* JADX INFO: renamed from: q0.i$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC4188X {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C21807j<Object> f70895a;

        public a(C21807j<Object> c21807j) {
            this.f70895a = c21807j;
        }

        @Override // p293O.InterfaceC4188X
        /* JADX INFO: renamed from: a */
        public final void mo6358a(float f10) {
            C21807j<Object> c21807j = this.f70895a;
            C21798g c21798g = c21807j.f70911k;
            C25641z0 c25641z0 = c21807j.f70907g;
            float fM29859g = C23539j.m29859g((Float.isNaN(c25641z0.mo31756a()) ? 0.0f : c25641z0.mo31756a()) + f10, c21807j.m28491b().mo28467d(), c21807j.m28491b().mo28468e());
            C21807j<Object> c21807j2 = c21798g.f70873a;
            c21807j2.f70907g.mo31896o(fM29859g);
            c21807j2.f70908h.mo31896o(0.0f);
        }
    }

    public C21804i(C21807j<Object> c21807j) {
        this.f70894b = c21807j;
        this.f70893a = new a(c21807j);
    }

    @Override // p293O.InterfaceC4207e0
    /* JADX INFO: renamed from: a */
    public final Object mo6371a(EnumC2970O0 enumC2970O0, C4201c0 c4201c0, AbstractC4180T.b bVar) {
        Object objM28490a = this.f70894b.m28490a(enumC2970O0, new C21801h(this, c4201c0, null), bVar);
        return objM28490a == EnumC18475a.COROUTINE_SUSPENDED ? objM28490a : Unit.f64582a;
    }
}
