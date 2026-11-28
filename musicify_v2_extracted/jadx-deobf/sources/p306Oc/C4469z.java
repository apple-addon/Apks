package p306Oc;

import com.bumptech.glide.EnumC16271g;
import com.bumptech.glide.load.data.InterfaceC16285d;
import p183Ic.C2364i;
import p183Ic.EnumC2356a;
import p604dd.C18096d;

/* JADX INFO: renamed from: Oc.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4469z<Model> implements InterfaceC4461r<Model, Model> {

    /* JADX INFO: renamed from: a */
    public static final C4469z<?> f15197a = new C4469z<>();

    /* JADX INFO: renamed from: Oc.z$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a<Model> implements InterfaceC4462s<Model, Model> {

        /* JADX INFO: renamed from: a */
        public static final a<?> f15198a = new a<>();

        @Override // p306Oc.InterfaceC4462s
        /* JADX INFO: renamed from: c */
        public final InterfaceC4461r<Model, Model> mo6762c(C4465v c4465v) {
            return C4469z.f15197a;
        }
    }

    @Override // p306Oc.InterfaceC4461r
    /* JADX INFO: renamed from: a */
    public final boolean mo6759a(Model model) {
        return true;
    }

    @Override // p306Oc.InterfaceC4461r
    /* JADX INFO: renamed from: b */
    public final InterfaceC4461r.a<Model> mo6760b(Model model, int i10, int i11, C2364i c2364i) {
        return new InterfaceC4461r.a<>(new C18096d(model), new b(model));
    }

    /* JADX INFO: renamed from: Oc.z$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b<Model> implements InterfaceC16285d<Model> {

        /* JADX INFO: renamed from: a */
        public final Model f15199a;

        public b(Model model) {
            this.f15199a = model;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC16285d
        /* JADX INFO: renamed from: a */
        public final Class<Model> mo3227a() {
            return (Class<Model>) this.f15199a.getClass();
        }

        @Override // com.bumptech.glide.load.data.InterfaceC16285d
        /* JADX INFO: renamed from: d */
        public final EnumC2356a mo3229d() {
            return EnumC2356a.LOCAL;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC16285d
        /* JADX INFO: renamed from: e */
        public final void mo3230e(EnumC16271g enumC16271g, InterfaceC16285d.a<? super Model> aVar) {
            aVar.mo5121f(this.f15199a);
        }

        @Override // com.bumptech.glide.load.data.InterfaceC16285d
        /* JADX INFO: renamed from: b */
        public final void mo3228b() {
        }

        @Override // com.bumptech.glide.load.data.InterfaceC16285d
        public final void cancel() {
        }
    }
}
