package p406th;

import E1.M;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class k<T, R> implements g<T, R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f76296a;

    public k(c cVar) {
        this.f76296a = cVar;
    }

    @Override // p406th.g
    public final R a(T t9) throws i {
        M.n(t9, "Encode argument cannot be null.");
        try {
            return (R) this.f76296a.a(t9);
        } catch (i e10) {
            throw e10;
        } catch (Exception e11) {
            throw new i("Unable to encode input: " + e11.getMessage(), e11);
        }
    }
}
