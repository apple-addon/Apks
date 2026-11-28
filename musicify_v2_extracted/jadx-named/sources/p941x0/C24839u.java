package p941x0;

import fi.EnumC18475a;
import kotlin.Unit;
import p212K.EnumC2970O0;
import p293O.AbstractC4180T;
import p293O.C4201c0;
import p293O.InterfaceC4188X;
import p293O.InterfaceC4207e0;

/* JADX INFO: renamed from: x0.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24839u implements InterfaceC4207e0 {

    /* JADX INFO: renamed from: a */
    public final a f84553a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C24841v<Object> f84554b;

    /* JADX INFO: renamed from: x0.u$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC4188X {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C24841v<Object> f84555a;

        public a(C24841v<Object> c24841v) {
            this.f84555a = c24841v;
        }

        @Override // p293O.InterfaceC4188X
        /* JADX INFO: renamed from: a */
        public final void mo6358a(float f10) {
            C24841v<Object> c24841v = this.f84555a;
            c24841v.f84569n.mo30884a(c24841v.m30892f(f10), 0.0f);
        }
    }

    public C24839u(C24841v<Object> c24841v) {
        this.f84554b = c24841v;
        this.f84553a = new a(c24841v);
    }

    @Override // p293O.InterfaceC4207e0
    /* JADX INFO: renamed from: a */
    public final Object mo6371a(EnumC2970O0 enumC2970O0, C4201c0 c4201c0, AbstractC4180T.b bVar) {
        Object objM30887a = this.f84554b.m30887a(enumC2970O0, new C24837t(this, c4201c0, null), bVar);
        return objM30887a == EnumC18475a.COROUTINE_SUSPENDED ? objM30887a : Unit.f64582a;
    }
}
