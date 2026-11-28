package J3;

import C3.C1004w;
import android.os.Bundle;
import android.os.Parcelable;
import com.apple.android.music.pushnotifications.controllers.PushNotificationsService;
import java.util.ArrayList;

/* JADX INFO: renamed from: J3.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1350m implements C1004w.a, Tf.e, Dh.e, p311p0.E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7966a;

    public /* synthetic */ C1350m(int i10) {
        this.f7966a = i10;
    }

    @Override // Dh.e
    public void accept(Object obj) throws Throwable {
        PushNotificationsService.lambda$updateSubscribedPlaylist$2((com.apple.android.medialibrary.results.j) obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // Tf.e
    public Object apply(Object obj) {
        switch (this.f7966a) {
            case 1:
                return Long.valueOf(((p450w4.c) obj).f80212c);
            default:
                R3.T t9 = (R3.T) obj;
                t9.getClass();
                Bundle bundle = new Bundle();
                Uf.l0 l0Var = t9.f16697b;
                ArrayList<? extends Parcelable> arrayList = new ArrayList<>(l0Var.f22822d);
                Uf.E.b bVarListIterator = l0Var.listIterator(0);
                while (bVarListIterator.hasNext()) {
                    arrayList.add(((p509z3.N) bVarListIterator.next()).d());
                }
                bundle.putParcelableArrayList(R3.T.f16695e, arrayList);
                return bundle;
        }
    }

    @Override // p311p0.E
    public p311p0.D c(p311p0.d0 d0Var) {
        return p311p0.H.a(d0Var, p0.E.a.b.f67509a);
    }

    @Override // C3.C1004w.a
    public void invoke(Object obj) {
        ((InterfaceC1328b) obj).getClass();
    }

    public /* synthetic */ C1350m(InterfaceC1328b.a aVar) {
        this.f7966a = 0;
    }
}
