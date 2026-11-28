package J4;

import android.os.RemoteException;
import com.apple.android.music.player.mediarouter.cast.MusicTokenProvider;

/* JADX INFO: renamed from: J4.l0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1425l0 implements C1391e1.c, p522zh.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f8698a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8699b;

    public /* synthetic */ C1425l0(Object obj, boolean z10) {
        this.f8699b = obj;
        this.f8698a = z10;
    }

    @Override // J4.C1391e1.c
    public void e(r rVar, int i10) throws RemoteException {
        rVar.a0(((C1391e1) this.f8699b).f8499c, i10, this.f8698a);
    }

    @Override // p522zh.p
    public void subscribe(p522zh.n nVar) throws Throwable {
        ((MusicTokenProvider) this.f8699b).lambda$fetchCastBag$2(this.f8698a, (Mh.a.C0120a) nVar);
    }
}
