package Of;

import Ve.l;
import android.os.RemoteException;
import android.util.Log;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class g extends Pf.h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l f15057b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ i f15058c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(i iVar, l lVar, l lVar2) {
        super(lVar);
        this.f15058c = iVar;
        this.f15057b = lVar2;
    }

    @Override // Pf.h
    public final void a() {
        l lVar = this.f15057b;
        i iVar = this.f15058c;
        try {
            iVar.f15063a.f15457m.c3(iVar.f15064b, j.a(), new h(iVar, lVar));
        } catch (RemoteException e10) {
            Pf.g gVar = i.f15062c;
            Object[] objArr = {iVar.f15064b};
            gVar.getClass();
            if (Log.isLoggable("PlayCore", 6)) {
                Pf.g.b(gVar.f15435a, "error requesting in-app review for %s", objArr);
            }
            lVar.c(new RuntimeException(e10));
        }
    }
}
