package D0;

import Gj.p;
import Nj.H;
import Nj.InterfaceC1721r0;
import Nj.L0;
import Nj.Y;
import Qj.j0;
import Uj.q;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment;
import com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel;
import com.apple.android.music.icloud2.fragment.ChildAccountCreationAskToBuyFragment;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.search2.RecentlySearchedEpoxyController;
import com.apple.android.music.search2.RecentlySearchedFragment;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Unit;
import p233l0.b1;
import p242la.C5328d;
import p242la.F;
import p252m1.y0;
import p506z0.InterfaceC7000t0;
import p506z0.S;
import p507z1.Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2469a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2470b;

    public /* synthetic */ g(Object obj, int i10) {
        this.f2469a = i10;
        this.f2470b = obj;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) throws Exception {
        RecentlySearchedEpoxyController recentlySearchedEpoxyController;
        boolean z10 = true;
        Object obj2 = this.f2470b;
        switch (this.f2469a) {
            case 0:
                return Boolean.valueOf(((Collection) obj2).contains(obj));
            case 1:
                String str = (String) obj2;
                p295o5.a _connection = (p295o5.a) obj;
                kotlin.jvm.internal.l.g(_connection, "_connection");
                p295o5.c cVarJ0 = _connection.J0("SELECT name FROM workname WHERE work_spec_id=?");
                try {
                    cVarJ0.J(1, str);
                    ArrayList arrayList = new ArrayList();
                    while (cVarJ0.H0()) {
                        arrayList.add(cVarJ0.y0(0));
                    }
                    cVarJ0.close();
                    return arrayList;
                } catch (Throwable th2) {
                    cVarJ0.close();
                    throw th2;
                }
            case 2:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                int i10 = ChildAccountCreationAskToBuyFragment.f43313f;
                ((InterfaceC7000t0) obj2).setValue(bool);
                return Unit.f62964a;
            case 3:
                PlaylistFragment.a aVar = PlaylistFragment.f38916g0;
                ((PlaylistFragment) obj2).L1();
                return Unit.f62964a;
            case 4:
                MediaApiResponse mediaApiResponse = (MediaApiResponse) obj;
                MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                if (mediaLibraryD0 != null) {
                    if (mediaApiResponse != null && ((com.apple.android.medialibrary.library.a) mediaLibraryD0).isReady()) {
                        PlaylistEditViewModel playlistEditViewModel = (PlaylistEditViewModel) obj2;
                        playlistEditViewModel.setPageResponse(mediaApiResponse);
                        J9.a.b bVar = J9.a.b.EXISTING;
                        L0 l0C = p.c();
                        Xj.c cVar = Y.f13596a;
                        playlistEditViewModel.playlistEditSession = new I9.d(bVar, H.a(ei.e.a.C0675a.c(l0C, q.f22955a.z0())), playlistEditViewModel.getPageResponse(), playlistEditViewModel.getPid(), null, null, mediaLibraryD0, 48);
                        playlistEditViewModel._startEditSessionLiveData.setValue(playlistEditViewModel.playlistEditSession);
                        j0 j0Var = playlistEditViewModel._numOfItemsInSession;
                        J9.a aVar2 = playlistEditViewModel.playlistEditSession;
                        j0Var.setValue(Integer.valueOf(aVar2 != null ? aVar2.numOfItems() : 0));
                        PlaylistEditViewModel.updateEditStateOnQueryProcessingEvent$default(playlistEditViewModel, false, false, 3, null);
                        PlaylistEditViewModel.populateCoversData$default(playlistEditViewModel, false, 1, null);
                    }
                    return Boolean.valueOf(z10);
                }
                String unused = PlaylistEditViewModel.TAG;
                z10 = false;
                return Boolean.valueOf(z10);
            case 5:
                MediaEntity mediaEntity = (MediaEntity) obj;
                int i11 = RecentlySearchedFragment.f49053m0;
                if (mediaEntity != null) {
                    mediaEntity.getPersistentId();
                }
                if (mediaEntity != null && (recentlySearchedEpoxyController = ((RecentlySearchedFragment) obj2).f49055g0) != null) {
                    recentlySearchedEpoxyController.onPersistentIdUpdated(mediaEntity);
                }
                return Unit.f62964a;
            case 6:
                ((InterfaceC1721r0) obj2).a(null);
                return Unit.f62964a;
            case 7:
                List list = (List) obj;
                Q qC = ((b1) obj2).f63154T.c();
                return Boolean.valueOf(qC != null ? list.add(qC) : false);
            case 8:
                S DisposableEffect = (S) obj;
                kotlin.jvm.internal.l.g(DisposableEffect, "$this$DisposableEffect");
                ((C5328d) obj2).f63893b.invoke();
                return new F();
            case 9:
                y0.a aVar3 = (y0.a) obj;
                ArrayList arrayList2 = (ArrayList) obj2;
                int size = arrayList2.size();
                for (int i12 = 0; i12 < size; i12++) {
                    aVar3.h((y0) arrayList2.get(i12), 0, 0, 0.0f);
                }
                return Unit.f62964a;
            default:
                ((y0.a) obj).h((y0) obj2, 0, 0, 0.0f);
                return Unit.f62964a;
        }
    }
}
