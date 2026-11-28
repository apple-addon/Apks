package H6;

import Dh.e;
import Dh.g;
import G6.k;
import I6.C1324u;
import R3.C1864n;
import X8.m0;
import Z3.InterfaceC2806n;
import Z3.r;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.K;
import androidx.lifecycle.MutableLiveData;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3245w;
import com.airbnb.epoxy.g0;
import com.airbnb.epoxy.i0;
import com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.l;
import com.apple.android.medialibrary.utils.DeorphaningException;
import com.apple.android.music.M0;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.controller.AlbumPageController;
import com.apple.android.music.listennow.ListenNowEpoxyController;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.v1;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import java.util.HashMap;
import java.util.List;
import java.util.Vector;
import java.util.concurrent.Semaphore;
import kotlin.jvm.internal.F;
import p338q8.Ge;
import p522zh.o;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements e, k, r, i0, g, g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6130a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f6131b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f6132c;

    public /* synthetic */ b(Object obj, int i10, Object obj2) {
        this.f6130a = i10;
        this.f6131b = obj;
        this.f6132c = obj2;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [T, com.apple.android.medialibrary.results.l, java.lang.Object] */
    @Override // Dh.e
    public void accept(Object obj) {
        ?? it = (l) obj;
        kotlin.jvm.internal.l.g(it, "it");
        it.getItemCount();
        ((F) this.f6131b).f62969a = it;
        ((Semaphore) this.f6132c).release();
    }

    @Override // Dh.g
    /* JADX INFO: renamed from: apply */
    public Object mo3apply(Object obj) {
        p434v6.a aVar = (p434v6.a) obj;
        HashMap map = (HashMap) this.f6132c;
        if (aVar != null && !aVar.f77394a.keySet().isEmpty()) {
            for (M6.d dVar : (List) this.f6131b) {
                Vector<p434v6.a.C0853a> vectorA = aVar.a(dVar);
                if (!vectorA.isEmpty()) {
                    map.put(String.valueOf(dVar.f12307a.get().itemID()), vectorA);
                }
            }
        }
        return map;
    }

    @Override // G6.k
    public void b(UpdateLibraryEvent updateLibraryEvent) {
        DeorphaningException deorphaningException;
        C1324u c1324u = (C1324u) this.f6131b;
        c1324u.getClass();
        if (updateLibraryEvent == null) {
            return;
        }
        if (updateLibraryEvent.a()) {
            if (c1324u.f7348i) {
                c1324u.f7349j = updateLibraryEvent;
                return;
            }
            c1324u.v(updateLibraryEvent);
            if (c1324u.f7272d.e()) {
                return;
            }
            ((o) this.f6132c).onSuccess(updateLibraryEvent.f37762b);
            return;
        }
        int i10 = updateLibraryEvent.f37761a;
        if (i10 > 100) {
            if (updateLibraryEvent instanceof p492y6.a) {
                p492y6.a aVar = (p492y6.a) updateLibraryEvent;
                deorphaningException = new DeorphaningException(aVar.toString());
                aVar.toString();
            } else {
                deorphaningException = null;
            }
            if (deorphaningException != null) {
                deorphaningException.toString();
                if (FirebaseCrashlytics.getInstance() != null) {
                    FirebaseCrashlytics.getInstance().recordException(deorphaningException);
                    return;
                }
                return;
            }
            return;
        }
        if (i10 == 1) {
            c1324u.w(MediaLibrary.MediaLibraryState.VALIDATING);
        } else if (i10 == 2) {
            c1324u.w(MediaLibrary.MediaLibraryState.INITIAL_IMPORT_IN_PROGRESS);
        } else if (i10 == 3) {
            c1324u.w(MediaLibrary.MediaLibraryState.IMPORT_IN_PROGRESS);
        } else if (i10 != 5) {
            switch (i10) {
                case 60:
                    c1324u.w(MediaLibrary.MediaLibraryState.ITEMS_INITIALIZED);
                    break;
                case 61:
                    c1324u.w(MediaLibrary.MediaLibraryState.CONTAINERS_INITIALIZED);
                    break;
                case 62:
                    c1324u.w(MediaLibrary.MediaLibraryState.LYRICS_INITIALIZED);
                    break;
                case 63:
                    c1324u.w(MediaLibrary.MediaLibraryState.TASTES_INITIALIZED);
                    break;
            }
        } else {
            c1324u.w(MediaLibrary.MediaLibraryState.RESET_SYNC_IMPORT_IN_PROGRESS);
        }
        c1324u.x(updateLibraryEvent);
    }

    @Override // Z3.r
    public InterfaceC2806n[] createExtractors() {
        C1864n c1864n = (C1864n) this.f6131b;
        p450w4.e eVar = c1864n.f16771c;
        p509z3.r rVar = (p509z3.r) this.f6132c;
        return new InterfaceC2806n[]{eVar.a(rVar) ? new p450w4.k(c1864n.f16771c.c(rVar)) : new C1864n.b(rVar)};
    }

    @Override // com.airbnb.epoxy.g0
    public void d(AbstractC3245w abstractC3245w, Object obj) {
        switch (this.f6130a) {
            case 5:
                MutableLiveData mutableLiveData = (MutableLiveData) this.f6132c;
                ListenNowEpoxyController.buildPowerSwoosh$lambda$40$lambda$37$lambda$36$lambda$35((K) this.f6131b, mutableLiveData, (M0) abstractC3245w, (AbstractC3235l.a) obj);
                break;
            default:
                AlbumPageController albumPageController = (AlbumPageController) this.f6132c;
                AlbumPageController.addExtraSection$lambda$124$lambda$123$lambda$122$lambda$121((String) this.f6131b, albumPageController, (v1) abstractC3245w, (AbstractC3235l.a) obj);
                break;
        }
    }

    @Override // com.airbnb.epoxy.i0
    public void g(AbstractC3245w abstractC3245w, Object obj, int i10) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) obj;
        if (i10 == 0) {
            ViewDataBinding viewDataBinding = aVar != null ? aVar.f37500a : null;
            Ge ge2 = viewDataBinding instanceof Ge ? (Ge) viewDataBinding : null;
            if (ge2 != null) {
                Object tag = ge2.f30564d.getTag(R.id.metrics_position_index);
                Integer num = tag instanceof Integer ? (Integer) tag : null;
                int iIntValue = num != null ? num.intValue() : -1;
                MediaEntity mediaEntity = (MediaEntity) this.f6131b;
                com.apple.android.music.metrics.c.c(mediaEntity, ge2.f30564d, iIntValue, "ShelfItem", mediaEntity.getId(), null, 96);
                ((m0) this.f6132c).getClass();
            }
        }
    }
}
