package p195J3;

import android.os.Bundle;
import android.os.Parcelable;
import com.apple.android.medialibrary.results.C10523j;
import com.apple.android.music.pushnotifications.controllers.PushNotificationsService;
import java.util.ArrayList;
import p047C3.C0549w;
import p083Dh.InterfaceC0873e;
import p360R3.C4975T;
import p413Tf.InterfaceC6463e;
import p434Uf.AbstractC6765E;
import p434Uf.C6809l0;
import p807p0.C21300D;
import p807p0.C21304H;
import p807p0.C21329d0;
import p807p0.InterfaceC21301E;
import p924w4.C24297c;
import p987z3.C25713N;

/* JADX INFO: renamed from: J3.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2511m implements C0549w.a, InterfaceC6463e, InterfaceC0873e, InterfaceC21301E {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f8057a;

    public /* synthetic */ C2511m(int i10) {
        this.f8057a = i10;
    }

    @Override // p083Dh.InterfaceC0873e
    public void accept(Object obj) throws Throwable {
        PushNotificationsService.lambda$updateSubscribedPlaylist$2((C10523j) obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p413Tf.InterfaceC6463e
    public Object apply(Object obj) {
        switch (this.f8057a) {
            case 1:
                return Long.valueOf(((C24297c) obj).f82039c);
            default:
                C4975T c4975t = (C4975T) obj;
                c4975t.getClass();
                Bundle bundle = new Bundle();
                C6809l0 c6809l0 = c4975t.f16907b;
                ArrayList<? extends Parcelable> arrayList = new ArrayList<>(c6809l0.f23114d);
                AbstractC6765E.b bVarListIterator = c6809l0.listIterator(0);
                while (bVarListIterator.hasNext()) {
                    arrayList.add(((C25713N) bVarListIterator.next()).m32107d());
                }
                bundle.putParcelableArrayList(C4975T.f16905e, arrayList);
                return bundle;
        }
    }

    @Override // p807p0.InterfaceC21301E
    /* JADX INFO: renamed from: c */
    public C21300D mo3580c(C21329d0 c21329d0) {
        return C21304H.m28059a(c21329d0, InterfaceC21301E.a.b.f69189a);
    }

    @Override // p047C3.C0549w.a
    public void invoke(Object obj) {
        ((InterfaceC2489b) obj).getClass();
    }

    public /* synthetic */ C2511m(InterfaceC2489b.a aVar) {
        this.f8057a = 0;
    }
}
