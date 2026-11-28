package p149Gj;

import android.content.Context;
import com.apple.android.music.icloud2.fragment.FamilyMemberDetailsFragment;
import com.apple.android.music.icloud2.model.FamilyMemberDetailsViewModel;
import com.apple.android.music.player2.EnumC13977m;
import com.apple.android.music.player2.EnumC13983p;
import kotlin.Unit;
import p194J2.C2443a;
import p334Pj.InterfaceC4682h;
import p592d1.InterfaceC18030a;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: Gj.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C1722m implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5609a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f5610b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f5611c;

    public /* synthetic */ C1722m(Object obj, int i10, Object obj2) {
        this.f5609a = i10;
        this.f5610b = obj;
        this.f5611c = obj2;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        Object obj = this.f5611c;
        Object obj2 = this.f5610b;
        switch (this.f5609a) {
            case 0:
                return ((C1723n) obj2).m2936b((String) obj);
            case 1:
                ((InterfaceC4682h) obj2).mo6950e(obj);
                return Unit.f64582a;
            case 2:
                return C2443a.m3841d((Context) obj2, (String) obj);
            case 3:
                int i10 = FamilyMemberDetailsFragment.f44602e;
                FamilyMemberDetailsFragment familyMemberDetailsFragment = (FamilyMemberDetailsFragment) obj2;
                familyMemberDetailsFragment.m16381x1().performAction(familyMemberDetailsFragment.m14175t1(), (FamilyMemberDetailsViewModel.EnumC12547b) obj);
                return Unit.f64582a;
            case 4:
                ((InterfaceC21237p) obj2).invoke(EnumC13977m.SUBTITLES, Integer.valueOf(((EnumC13983p) obj).getId()));
                return Unit.f64582a;
            default:
                ((InterfaceC21222a) obj2).invoke();
                ((InterfaceC18030a) obj).mo24018a(13);
                return Unit.f64582a;
        }
    }
}
