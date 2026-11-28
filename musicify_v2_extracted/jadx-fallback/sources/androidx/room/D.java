package androidx.room;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class D implements ei.e.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.room.D.a f33617a = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements ei.e.b<androidx.room.D> {
    }

    static {
            androidx.room.D$a r0 = new androidx.room.D$a
            r0.<init>()
            androidx.room.D.f33617a = r0
            return
    }

    @Override // p108ei.e
    public final <R> R fold(R r1, p308oi.p<? super R, ? super ei.e.a, ? extends R> r2) {
            r0 = this;
            java.lang.Object r0 = r2.invoke(r1, r0)
            return r0
    }

    @Override // p108ei.e
    public final <E extends ei.e.a> E get(ei.e.b<E> r1) {
            r0 = this;
            ei.e$a r0 = ei.e.a.C0675a.a(r0, r1)
            return r0
    }

    @Override // ei.e.a
    public final ei.e.b<androidx.room.D> getKey() {
            r0 = this;
            androidx.room.D$a r0 = androidx.room.D.f33617a
            return r0
    }

    @Override // p108ei.e
    public final p108ei.e minusKey(ei.e.b<?> r1) {
            r0 = this;
            ei.e r0 = ei.e.a.C0675a.b(r0, r1)
            return r0
    }

    @Override // p108ei.e
    public final p108ei.e plus(p108ei.e r1) {
            r0 = this;
            ei.e r0 = ei.e.a.C0675a.c(r0, r1)
            return r0
    }
}
