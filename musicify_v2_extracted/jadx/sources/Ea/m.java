package Ea;

import C3.C1004w;
import G8.x;
import I3.s0;
import I6.C1320p;
import J4.m4;
import com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent;
import com.apple.android.medialibrary.utils.PeriodicDeorphaningException;
import com.apple.android.music.library.LibraryBaseViewModel;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import p509z3.F;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class m implements Dh.e, C1004w.a, G6.k, Dh.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3351a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f3352b;

    public /* synthetic */ m(Object obj, int i10) {
        this.f3351a = i10;
        this.f3352b = obj;
    }

    @Override // Dh.e
    public void accept(Object obj) {
        Throwable it = (Throwable) obj;
        switch (this.f3351a) {
            case 0:
                b bVar = b.f3295a;
                String str = b.f3297c;
                bVar.getClass();
                b.k(str, (b.InterfaceC0038b) this.f3352b);
                break;
            default:
                kotlin.jvm.internal.l.g(it, "it");
                ((x) this.f3352b).k("removeDownloadableArtist query operation resulted in ERROR ");
                break;
        }
    }

    @Override // Dh.g
    /* JADX INFO: renamed from: apply */
    public Object mo3apply(Object obj) {
        return ((LibraryBaseViewModel) this.f3352b).lambda$observeForLibraryUpdateEvents$0((Boolean) obj);
    }

    @Override // G6.k
    public void b(UpdateLibraryEvent updateLibraryEvent) {
        ((C1320p) this.f3352b).getClass();
        if (updateLibraryEvent.f37761a > 100) {
            PeriodicDeorphaningException periodicDeorphaningException = new PeriodicDeorphaningException(updateLibraryEvent.toString());
            periodicDeorphaningException.toString();
            if (FirebaseCrashlytics.getInstance() != null) {
                FirebaseCrashlytics.getInstance().recordException(periodicDeorphaningException);
            }
            updateLibraryEvent.toString();
        }
    }

    @Override // C3.C1004w.a
    public void invoke(Object obj) {
        F.c cVar = (F.c) obj;
        switch (this.f3351a) {
            case 2:
                s0 s0Var = (s0) this.f3352b;
                cVar.onLoadingChanged(s0Var.f7146g);
                cVar.onIsLoadingChanged(s0Var.f7146g);
                break;
            default:
                cVar.onMediaMetadataChanged(((m4) this.f3352b).f8791B);
                break;
        }
    }
}
