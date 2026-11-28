package Qg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class j implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Ve.l<String> f15851a;

    public j(Ve.l<String> lVar) {
        this.f15851a = lVar;
    }

    @Override // Qg.m
    public final boolean a(Exception exc) {
        return false;
    }

    @Override // Qg.m
    public final boolean b(Sg.a aVar) {
        if (aVar.f() != Sg.c.a.UNREGISTERED && aVar.f() != Sg.c.a.REGISTERED && aVar.f() != Sg.c.a.REGISTER_ERROR) {
            return false;
        }
        this.f15851a.d(aVar.f20626b);
        return true;
    }
}
