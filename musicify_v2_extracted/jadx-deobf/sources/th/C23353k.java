package th;

import p089E1.C0953M;

/* JADX INFO: renamed from: th.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23353k<T, R> implements InterfaceC23349g<T, R> {

    /* JADX INFO: renamed from: a */
    public final C23345c f78042a;

    public C23353k(C23345c c23345c) {
        this.f78042a = c23345c;
    }

    @Override // th.InterfaceC23349g
    /* JADX INFO: renamed from: a */
    public final R mo29652a(T t9) throws C23351i {
        C0953M.m1673n(t9, "Encode argument cannot be null.");
        try {
            return (R) this.f78042a.mo29652a(t9);
        } catch (C23351i e10) {
            throw e10;
        } catch (Exception e11) {
            throw new C23351i("Unable to encode input: " + e11.getMessage(), e11);
        }
    }
}
