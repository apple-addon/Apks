package p157H6;

import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.InterfaceC9141K;
import androidx.lifecycle.MutableLiveData;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10423g0;
import com.airbnb.epoxy.InterfaceC10427i0;
import com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.medialibrary.utils.DeorphaningException;
import com.apple.android.music.C10581M0;
import com.apple.android.music.C15603v1;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.controller.AlbumPageController;
import com.apple.android.music.listennow.ListenNowEpoxyController;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.metrics.C13332c;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import java.util.HashMap;
import java.util.List;
import java.util.Vector;
import java.util.concurrent.Semaphore;
import kotlin.jvm.internal.C19964F;
import kotlin.jvm.internal.C19981l;
import p083Dh.InterfaceC0873e;
import p083Dh.InterfaceC0875g;
import p1000zh.InterfaceC25929o;
import p136G6.InterfaceC1572k;
import p177I6.C2308u;
import p259M6.C3651d;
import p360R3.C4991n;
import p485X8.C7735m0;
import p521Z3.InterfaceC8200n;
import p521Z3.InterfaceC8204r;
import p829q8.AbstractC21986Ge;
import p911v6.C23670a;
import p924w4.C24299e;
import p924w4.C24305k;
import p969y6.C25287a;
import p987z3.C25739r;

/* JADX INFO: renamed from: H6.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1901b implements InterfaceC0873e, InterfaceC1572k, InterfaceC8204r, InterfaceC10427i0, InterfaceC0875g, InterfaceC10423g0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6182a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f6183b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f6184c;

    public /* synthetic */ C1901b(Object obj, int i10, Object obj2) {
        this.f6182a = i10;
        this.f6183b = obj;
        this.f6184c = obj2;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [T, com.apple.android.medialibrary.results.l, java.lang.Object] */
    @Override // p083Dh.InterfaceC0873e
    public void accept(Object obj) {
        ?? it = (AbstractC10525l) obj;
        C19981l.m26525g(it, "it");
        it.getItemCount();
        ((C19964F) this.f6183b).f64587a = it;
        ((Semaphore) this.f6184c).release();
    }

    @Override // p083Dh.InterfaceC0875g
    /* JADX INFO: renamed from: apply */
    public Object mo32311apply(Object obj) {
        C23670a c23670a = (C23670a) obj;
        HashMap map = (HashMap) this.f6184c;
        if (c23670a != null && !c23670a.f79151a.keySet().isEmpty()) {
            for (C3651d c3651d : (List) this.f6183b) {
                Vector<C23670a.a> vectorM30043a = c23670a.m30043a(c3651d);
                if (!vectorM30043a.isEmpty()) {
                    map.put(String.valueOf(c3651d.f12459a.get().itemID()), vectorM30043a);
                }
            }
        }
        return map;
    }

    @Override // p136G6.InterfaceC1572k
    /* JADX INFO: renamed from: b */
    public void mo1781b(UpdateLibraryEvent updateLibraryEvent) {
        DeorphaningException deorphaningException;
        C2308u c2308u = (C2308u) this.f6183b;
        c2308u.getClass();
        if (updateLibraryEvent == null) {
            return;
        }
        if (updateLibraryEvent.m15051a()) {
            if (c2308u.f7424i) {
                c2308u.f7425j = updateLibraryEvent;
                return;
            }
            c2308u.m3641v(updateLibraryEvent);
            if (c2308u.f7347d.mo318e()) {
                return;
            }
            ((InterfaceC25929o) this.f6184c).onSuccess(updateLibraryEvent.f38355b);
            return;
        }
        int i10 = updateLibraryEvent.f38354a;
        if (i10 > 100) {
            if (updateLibraryEvent instanceof C25287a) {
                C25287a c25287a = (C25287a) updateLibraryEvent;
                deorphaningException = new DeorphaningException(c25287a.toString());
                c25287a.toString();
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
            c2308u.m3642w(MediaLibrary.MediaLibraryState.VALIDATING);
        } else if (i10 == 2) {
            c2308u.m3642w(MediaLibrary.MediaLibraryState.INITIAL_IMPORT_IN_PROGRESS);
        } else if (i10 == 3) {
            c2308u.m3642w(MediaLibrary.MediaLibraryState.IMPORT_IN_PROGRESS);
        } else if (i10 != 5) {
            switch (i10) {
                case 60:
                    c2308u.m3642w(MediaLibrary.MediaLibraryState.ITEMS_INITIALIZED);
                    break;
                case 61:
                    c2308u.m3642w(MediaLibrary.MediaLibraryState.CONTAINERS_INITIALIZED);
                    break;
                case 62:
                    c2308u.m3642w(MediaLibrary.MediaLibraryState.LYRICS_INITIALIZED);
                    break;
                case 63:
                    c2308u.m3642w(MediaLibrary.MediaLibraryState.TASTES_INITIALIZED);
                    break;
            }
        } else {
            c2308u.m3642w(MediaLibrary.MediaLibraryState.RESET_SYNC_IMPORT_IN_PROGRESS);
        }
        c2308u.m3643x(updateLibraryEvent);
    }

    @Override // p521Z3.InterfaceC8204r
    public InterfaceC8200n[] createExtractors() {
        C4991n c4991n = (C4991n) this.f6183b;
        C24299e c24299e = c4991n.f16983c;
        C25739r c25739r = (C25739r) this.f6184c;
        return new InterfaceC8200n[]{c24299e.mo30516a(c25739r) ? new C24305k(c4991n.f16983c.mo30518c(c25739r)) : new C4991n.b(c25739r)};
    }

    @Override // com.airbnb.epoxy.InterfaceC10423g0
    /* JADX INFO: renamed from: d */
    public void mo220d(AbstractC10469w abstractC10469w, Object obj) {
        switch (this.f6182a) {
            case 5:
                MutableLiveData mutableLiveData = (MutableLiveData) this.f6184c;
                ListenNowEpoxyController.buildPowerSwoosh$lambda$40$lambda$37$lambda$36$lambda$35((InterfaceC9141K) this.f6183b, mutableLiveData, (C10581M0) abstractC10469w, (AbstractC10432l.a) obj);
                break;
            default:
                AlbumPageController albumPageController = (AlbumPageController) this.f6184c;
                AlbumPageController.addExtraSection$lambda$124$lambda$123$lambda$122$lambda$121((String) this.f6183b, albumPageController, (C15603v1) abstractC10469w, (AbstractC10432l.a) obj);
                break;
        }
    }

    @Override // com.airbnb.epoxy.InterfaceC10427i0
    /* JADX INFO: renamed from: g */
    public void mo218g(AbstractC10469w abstractC10469w, Object obj, int i10) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) obj;
        if (i10 == 0) {
            ViewDataBinding viewDataBinding = aVar != null ? aVar.f38088a : null;
            AbstractC21986Ge abstractC21986Ge = viewDataBinding instanceof AbstractC21986Ge ? (AbstractC21986Ge) viewDataBinding : null;
            if (abstractC21986Ge != null) {
                Object tag = abstractC21986Ge.f31017d.getTag(R.id.metrics_position_index);
                Integer num = tag instanceof Integer ? (Integer) tag : null;
                int iIntValue = num != null ? num.intValue() : -1;
                MediaEntity mediaEntity = (MediaEntity) this.f6183b;
                C13332c.m16932c(mediaEntity, abstractC21986Ge.f31017d, iIntValue, "ShelfItem", mediaEntity.getId(), null, 96);
                ((C7735m0) this.f6184c).getClass();
            }
        }
    }
}
