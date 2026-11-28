package p098Ea;

import com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent;
import com.apple.android.medialibrary.utils.PeriodicDeorphaningException;
import com.apple.android.music.library.LibraryBaseViewModel;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import kotlin.jvm.internal.C19981l;
import p047C3.C0549w;
import p083Dh.InterfaceC0873e;
import p083Dh.InterfaceC0875g;
import p136G6.InterfaceC1572k;
import p138G8.C1603x;
import p174I3.C2243s0;
import p177I6.C2303p;
import p196J4.C2745m4;
import p987z3.InterfaceC25705F;

/* JADX INFO: renamed from: Ea.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C1054m implements InterfaceC0873e, C0549w.a, InterfaceC1572k, InterfaceC0875g {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3357a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f3358b;

    public /* synthetic */ C1054m(Object obj, int i10) {
        this.f3357a = i10;
        this.f3358b = obj;
    }

    @Override // p083Dh.InterfaceC0873e
    public void accept(Object obj) {
        Throwable it = (Throwable) obj;
        switch (this.f3357a) {
            case 0:
                C1043b c1043b = C1043b.f3301a;
                String str = C1043b.f3303c;
                c1043b.getClass();
                C1043b.m1774k(str, (C1043b.b) this.f3358b);
                break;
            default:
                C19981l.m26525g(it, "it");
                ((C1603x) this.f3358b).m2688k("removeDownloadableArtist query operation resulted in ERROR ");
                break;
        }
    }

    @Override // p083Dh.InterfaceC0875g
    /* JADX INFO: renamed from: apply */
    public Object mo32311apply(Object obj) {
        return ((LibraryBaseViewModel) this.f3358b).lambda$observeForLibraryUpdateEvents$0((Boolean) obj);
    }

    @Override // p136G6.InterfaceC1572k
    /* JADX INFO: renamed from: b */
    public void mo1781b(UpdateLibraryEvent updateLibraryEvent) {
        ((C2303p) this.f3358b).getClass();
        if (updateLibraryEvent.f38354a > 100) {
            PeriodicDeorphaningException periodicDeorphaningException = new PeriodicDeorphaningException(updateLibraryEvent.toString());
            periodicDeorphaningException.toString();
            if (FirebaseCrashlytics.getInstance() != null) {
                FirebaseCrashlytics.getInstance().recordException(periodicDeorphaningException);
            }
            updateLibraryEvent.toString();
        }
    }

    @Override // p047C3.C0549w.a
    public void invoke(Object obj) {
        InterfaceC25705F.c cVar = (InterfaceC25705F.c) obj;
        switch (this.f3357a) {
            case 2:
                C2243s0 c2243s0 = (C2243s0) this.f3358b;
                cVar.onLoadingChanged(c2243s0.f7218g);
                cVar.onIsLoadingChanged(c2243s0.f7218g);
                break;
            default:
                cVar.onMediaMetadataChanged(((C2745m4) this.f3358b).f8893B);
                break;
        }
    }
}
