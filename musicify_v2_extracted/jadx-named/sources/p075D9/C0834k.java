package p075D9;

import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.library2.InterfaceC12784J;
import com.apple.android.music.medialibrary.actions.RemoveOfflineAvailableMLAction;
import com.google.firebase.messaging.FirebaseMessagingRegistrar;
import kotlin.jvm.internal.C19981l;
import p047C3.C0549w;
import p083Dh.InterfaceC0873e;
import p196J4.C2754o1;
import p603dc.C18088c;
import p987z3.C25715P;
import p987z3.InterfaceC25705F;
import pg.C21659u;
import pg.C21660v;
import pg.InterfaceC21642d;

/* JADX INFO: renamed from: D9.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0834k implements InterfaceC0873e, C0549w.a, InterfaceC21642d {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2817a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f2818b;

    public /* synthetic */ C0834k(Object obj, int i10) {
        this.f2817a = i10;
        this.f2818b = obj;
    }

    @Override // p083Dh.InterfaceC0873e
    public void accept(Object obj) throws Throwable {
        Object obj2 = this.f2818b;
        switch (this.f2817a) {
            case 0:
                RemoveOfflineAvailableMLAction removeOfflineAvailableMLAction = (RemoveOfflineAvailableMLAction) obj2;
                removeOfflineAvailableMLAction.m16893q(removeOfflineAvailableMLAction.f46647g, "RemoveOfflineAvailableMLAction555 ERROR there was an exception while trying to get the contentItem from an entity, most likely this has not been clear the downloaded flag ");
                break;
            case 3:
                SVMediaError updateLibraryResult = (SVMediaError) obj;
                InterfaceC12784J.a aVar = InterfaceC12784J.f45292t;
                C19981l.m26525g(updateLibraryResult, "updateLibraryResult");
                C18088c.m24077d("BaseVM", "updateLibrary: " + updateLibraryResult.code().name(), true);
                InterfaceC12784J interfaceC12784J = (InterfaceC12784J) obj2;
                interfaceC12784J.showLoader(false);
                interfaceC12784J.getLibraryViewModel().updatePullToRefreshState(false);
                if (interfaceC12784J.getViewLifecycleOwnerLiveData().getValue() != null) {
                    if (updateLibraryResult.code() != SVMediaError.EnumC10513a.NoError) {
                        updateLibraryResult.code().name();
                        SVMediaError.EnumC10513a enumC10513aCode = updateLibraryResult.code();
                        C19981l.m26524f(enumC10513aCode, "code(...)");
                        interfaceC12784J.m16571a1(enumC10513aCode);
                    } else {
                        interfaceC12784J.mo16542F();
                    }
                }
                break;
            default:
                ((InterfaceC0873e) obj2).accept((AbstractC10525l) obj);
                break;
        }
    }

    @Override // pg.InterfaceC21642d
    /* JADX INFO: renamed from: c */
    public Object mo135c(C21660v c21660v) {
        return FirebaseMessagingRegistrar.lambda$getComponents$0((C21659u) this.f2818b, c21660v);
    }

    @Override // p047C3.C0549w.a
    public void invoke(Object obj) {
        InterfaceC25705F.c cVar = (InterfaceC25705F.c) obj;
        switch (this.f2817a) {
            case 1:
                cVar.onTrackSelectionParametersChanged((C25715P) this.f2818b);
                break;
            default:
                cVar.onPlaybackParametersChanged(((C2754o1.c) this.f2818b).f8969a.f8905g);
                break;
        }
    }
}
