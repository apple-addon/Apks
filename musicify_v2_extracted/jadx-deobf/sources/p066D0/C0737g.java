package p066D0;

import com.apple.android.medialibrary.library.C10503a;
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
import kotlin.jvm.internal.C19981l;
import la.C20153F;
import la.C20227d;
import p149Gj.C1725p;
import p180I9.C2322d;
import p201J9.InterfaceC2854a;
import p292Nj.C4054H;
import p292Nj.C4063L0;
import p292Nj.C4087Y;
import p292Nj.InterfaceC4124r0;
import p355Qj.InterfaceC4871j0;
import p436Uj.C6890q;
import p496Xj.C7858c;
import p625ei.InterfaceC18310e;
import p740l0.C20052b1;
import p757m1.AbstractC20556y0;
import p790o5.InterfaceC21050a;
import p790o5.InterfaceC21052c;
import p803oi.InterfaceC21233l;
import p984z0.C25549S;
import p984z0.InterfaceC25623t0;
import p985z1.C25659Q;

/* JADX INFO: renamed from: D0.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0737g implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2468a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f2469b;

    public /* synthetic */ C0737g(Object obj, int i10) {
        this.f2468a = i10;
        this.f2469b = obj;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) throws Exception {
        RecentlySearchedEpoxyController recentlySearchedEpoxyController;
        boolean z10 = true;
        Object obj2 = this.f2469b;
        switch (this.f2468a) {
            case 0:
                return Boolean.valueOf(((Collection) obj2).contains(obj));
            case 1:
                String str = (String) obj2;
                InterfaceC21050a _connection = (InterfaceC21050a) obj;
                C19981l.m26525g(_connection, "_connection");
                InterfaceC21052c interfaceC21052cMo24558J0 = _connection.mo24558J0("SELECT name FROM workname WHERE work_spec_id=?");
                try {
                    interfaceC21052cMo24558J0.mo13840J(1, str);
                    ArrayList arrayList = new ArrayList();
                    while (interfaceC21052cMo24558J0.mo13839H0()) {
                        arrayList.add(interfaceC21052cMo24558J0.mo13849y0(0));
                    }
                    interfaceC21052cMo24558J0.close();
                    return arrayList;
                } catch (Throwable th2) {
                    interfaceC21052cMo24558J0.close();
                    throw th2;
                }
            case 2:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                int i10 = ChildAccountCreationAskToBuyFragment.f44531f;
                ((InterfaceC25623t0) obj2).setValue(bool);
                return Unit.f64582a;
            case 3:
                PlaylistFragment.C10894a c10894a = PlaylistFragment.f40088g0;
                ((PlaylistFragment) obj2).m15541L1();
                return Unit.f64582a;
            case 4:
                MediaApiResponse mediaApiResponse = (MediaApiResponse) obj;
                MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
                if (mediaLibraryM15114d0 != null) {
                    if (mediaApiResponse != null && ((C10503a) mediaLibraryM15114d0).isReady()) {
                        PlaylistEditViewModel playlistEditViewModel = (PlaylistEditViewModel) obj2;
                        playlistEditViewModel.setPageResponse(mediaApiResponse);
                        InterfaceC2854a.b bVar = InterfaceC2854a.b.EXISTING;
                        C4063L0 c4063l0M2943c = C1725p.m2943c();
                        C7858c c7858c = C4087Y.f13770a;
                        playlistEditViewModel.playlistEditSession = new C2322d(bVar, C4054H.m6142a(InterfaceC18310e.a.C26213a.m24332c(c4063l0M2943c, C6890q.f23247a.mo6852z0())), playlistEditViewModel.getPageResponse(), playlistEditViewModel.getPid(), null, null, mediaLibraryM15114d0, 48);
                        playlistEditViewModel._startEditSessionLiveData.setValue(playlistEditViewModel.playlistEditSession);
                        InterfaceC4871j0 interfaceC4871j0 = playlistEditViewModel._numOfItemsInSession;
                        InterfaceC2854a interfaceC2854a = playlistEditViewModel.playlistEditSession;
                        interfaceC4871j0.setValue(Integer.valueOf(interfaceC2854a != null ? interfaceC2854a.numOfItems() : 0));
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
                int i11 = RecentlySearchedFragment.f50420m0;
                if (mediaEntity != null) {
                    mediaEntity.getPersistentId();
                }
                if (mediaEntity != null && (recentlySearchedEpoxyController = ((RecentlySearchedFragment) obj2).f50422g0) != null) {
                    recentlySearchedEpoxyController.onPersistentIdUpdated(mediaEntity);
                }
                return Unit.f64582a;
            case 6:
                ((InterfaceC4124r0) obj2).mo6132a(null);
                return Unit.f64582a;
            case 7:
                List list = (List) obj;
                C25659Q c25659qM26617c = ((C20052b1) obj2).f64775T.m26617c();
                return Boolean.valueOf(c25659qM26617c != null ? list.add(c25659qM26617c) : false);
            case 8:
                C25549S DisposableEffect = (C25549S) obj;
                C19981l.m26525g(DisposableEffect, "$this$DisposableEffect");
                ((C20227d) obj2).f65527b.invoke();
                return new C20153F();
            case 9:
                AbstractC20556y0.a aVar = (AbstractC20556y0.a) obj;
                ArrayList arrayList2 = (ArrayList) obj2;
                int size = arrayList2.size();
                for (int i12 = 0; i12 < size; i12++) {
                    aVar.m27094h((AbstractC20556y0) arrayList2.get(i12), 0, 0, 0.0f);
                }
                return Unit.f64582a;
            default:
                ((AbstractC20556y0.a) obj).m27094h((AbstractC20556y0) obj2, 0, 0, 0.0f);
                return Unit.f64582a;
        }
    }
}
