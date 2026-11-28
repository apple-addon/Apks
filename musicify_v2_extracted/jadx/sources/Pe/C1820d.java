package Pe;

import Ve.InterfaceC2599b;
import java.util.Objects;

/* JADX INFO: renamed from: Pe.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C1820d implements InterfaceC2599b, Ve.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f15408a;

    @Override // Ve.InterfaceC2599b
    public Object c(Ve.k kVar) {
        boolean zO = kVar.o();
        Ve.l lVar = (Ve.l) this.f15408a;
        if (!zO) {
            if (kVar.j() != null) {
                Exception excJ = kVar.j();
                if (excJ != null) {
                    lVar.a(excJ);
                }
            } else {
                lVar.d(null);
            }
        }
        return lVar.f24187a;
    }

    @Override // Ve.h
    public void onCanceled() {
        ((Ve.l) this.f15408a).f24187a.u();
    }

    public C1820d(Ve.l lVar) {
        Objects.requireNonNull(lVar);
        this.f15408a = lVar;
    }
}
