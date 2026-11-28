package p480X2;

import p377S.C5649z1;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: X2.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC7616s {

    /* JADX INFO: renamed from: X2.s$b */
    /* JADX INFO: compiled from: MusicApp */
    public interface b extends InterfaceC7616s {
        @Override // p480X2.InterfaceC7616s
        /* JADX INFO: renamed from: a */
        default boolean mo10103a(InterfaceC21233l<? super b, Boolean> interfaceC21233l) {
            return interfaceC21233l.invoke(this).booleanValue();
        }

        @Override // p480X2.InterfaceC7616s
        /* JADX INFO: renamed from: b */
        default <R> R mo10104b(R r10, InterfaceC21237p<? super R, ? super b, ? extends R> interfaceC21237p) {
            return interfaceC21237p.invoke(r10, this);
        }

        @Override // p480X2.InterfaceC7616s
        /* JADX INFO: renamed from: c */
        default boolean mo10105c(C5649z1 c5649z1) {
            return ((Boolean) c5649z1.invoke(this)).booleanValue();
        }
    }

    /* JADX INFO: renamed from: a */
    boolean mo10103a(InterfaceC21233l<? super b, Boolean> interfaceC21233l);

    /* JADX INFO: renamed from: b */
    <R> R mo10104b(R r10, InterfaceC21237p<? super R, ? super b, ? extends R> interfaceC21237p);

    /* JADX INFO: renamed from: c */
    boolean mo10105c(C5649z1 c5649z1);

    /* JADX INFO: renamed from: d */
    default InterfaceC7616s mo10110d(InterfaceC7616s interfaceC7616s) {
        return interfaceC7616s == a.f25880a ? this : new C7605h(this, interfaceC7616s);
    }

    /* JADX INFO: renamed from: X2.s$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC7616s {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ a f25880a = new a();

        @Override // p480X2.InterfaceC7616s
        /* JADX INFO: renamed from: a */
        public final boolean mo10103a(InterfaceC21233l<? super b, Boolean> interfaceC21233l) {
            return false;
        }

        @Override // p480X2.InterfaceC7616s
        /* JADX INFO: renamed from: c */
        public final boolean mo10105c(C5649z1 c5649z1) {
            return true;
        }

        public final String toString() {
            return "Modifier";
        }

        @Override // p480X2.InterfaceC7616s
        /* JADX INFO: renamed from: d */
        public final InterfaceC7616s mo10110d(InterfaceC7616s interfaceC7616s) {
            return interfaceC7616s;
        }

        @Override // p480X2.InterfaceC7616s
        /* JADX INFO: renamed from: b */
        public final <R> R mo10104b(R r10, InterfaceC21237p<? super R, ? super b, ? extends R> interfaceC21237p) {
            return r10;
        }
    }
}
