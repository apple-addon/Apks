package p116F7;

import androidx.room.AbstractC9482a;
import com.apple.android.music.R;
import com.apple.android.music.account.DialogConnectorViewModel;
import com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel;
import com.apple.android.music.social.fragments.SocialProfileFragment;
import com.apple.android.music.utils.C15512O;
import com.apple.android.music.utils.C15532W;
import kotlin.Unit;
import la.C20292v0;
import p089E1.C0953M;
import p262M9.C3671p;
import p298O4.C4348E;
import p334Pj.C4677c;
import p418U.C6509L;
import p803oi.InterfaceC21222a;
import p927w7.C24363i0;
import p984z0.InterfaceC25614q0;

/* JADX INFO: renamed from: F7.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1332o implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4024a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f4025b;

    public /* synthetic */ C1332o(Object obj, int i10) {
        this.f4024a = i10;
        this.f4025b = obj;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        Object obj = this.f4025b;
        switch (this.f4024a) {
            case 0:
                return BaseCollectionViewModel.trackDisplayItems_delegate$lambda$14((BaseCollectionViewModel) obj);
            case 1:
                String str = ((C4348E) obj).f14793a;
                return Boolean.valueOf(str != null && C4348E.f14792v.m2938e(str));
            case 2:
                DialogConnectorViewModel dialogConnectorViewModel = (DialogConnectorViewModel) obj;
                dialogConnectorViewModel.hideAMSAuthWithType();
                C4677c c4677c = C15532W.f52575a;
                C15532W.m19381a(C15512O.f52536a);
                dialogConnectorViewModel.cancelAction();
                return Unit.f64582a;
            case 3:
                int i10 = SocialProfileFragment.f51437g;
                C3671p.m5699p(C0953M.m1666g((SocialProfileFragment) obj), R.id.social_profile_follow_fragment, null, null, null, 14);
                return Unit.f64582a;
            case 4:
                return ((AbstractC9482a.a) obj).mo1515a(":memory:");
            case 5:
                InterfaceC21222a<Unit> interfaceC21222a = ((C20292v0) obj).f65838i;
                if (interfaceC21222a != null) {
                    interfaceC21222a.invoke();
                }
                return Unit.f64582a;
            case 6:
                C6509L c6509l = (C6509L) obj;
                return Float.valueOf(c6509l.m8757h() == 0 ? c6509l.m8758i() : Float.MAX_VALUE);
            case 7:
                int i11 = C24363i0.f82327a;
                ((InterfaceC21222a) obj).invoke();
                return Unit.f64582a;
            default:
                return Float.valueOf(((InterfaceC25614q0) obj).mo31756a());
        }
    }
}
