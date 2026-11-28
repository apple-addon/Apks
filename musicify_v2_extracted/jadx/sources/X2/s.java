package X2;

import S.z1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface s {

    /* JADX INFO: compiled from: MusicApp */
    public interface b extends s {
        @Override // X2.s
        default boolean a(p308oi.l<? super b, Boolean> lVar) {
            return lVar.invoke(this).booleanValue();
        }

        @Override // X2.s
        default <R> R b(R r10, p308oi.p<? super R, ? super b, ? extends R> pVar) {
            return pVar.invoke(r10, this);
        }

        @Override // X2.s
        default boolean c(z1 z1Var) {
            return ((Boolean) z1Var.invoke(this)).booleanValue();
        }
    }

    boolean a(p308oi.l<? super b, Boolean> lVar);

    <R> R b(R r10, p308oi.p<? super R, ? super b, ? extends R> pVar);

    boolean c(z1 z1Var);

    default s d(s sVar) {
        return sVar == a.f25535a ? this : new C2706h(this, sVar);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ a f25535a = new a();

        @Override // X2.s
        public final boolean a(p308oi.l<? super b, Boolean> lVar) {
            return false;
        }

        @Override // X2.s
        public final boolean c(z1 z1Var) {
            return true;
        }

        public final String toString() {
            return "Modifier";
        }

        @Override // X2.s
        public final s d(s sVar) {
            return sVar;
        }

        @Override // X2.s
        public final <R> R b(R r10, p308oi.p<? super R, ? super b, ? extends R> pVar) {
            return r10;
        }
    }
}
