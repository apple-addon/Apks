package p064Ck;

import android.net.ConnectivityManager;
import com.apple.android.music.icloud2.fragment.FamilyMemberDetailsFragment;
import com.apple.android.music.icloud2.model.FamilyMemberDetailsViewModel;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p258M5.AbstractC3639r;
import p341Q5.C4730c;
import p341Q5.C4735h;
import p341Q5.C4738k;
import p388Sa.C5780Q;
import p398T0.C6219A;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p808p1.InterfaceC21430a1;

/* JADX INFO: renamed from: Ck.E */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C0657E implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2203a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f2204b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f2205c;

    public /* synthetic */ C0657E(Object obj, int i10, Object obj2) {
        this.f2203a = i10;
        this.f2204b = obj;
        this.f2205c = obj2;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f2203a) {
            case 0:
                return Boolean.valueOf(C19981l.m26521c(this.f2204b, ((C0663K) this.f2205c).f2226k.getValue()));
            case 1:
                C4730c c4730c = (C4730c) this.f2204b;
                ConnectivityManager connectivityManager = (ConnectivityManager) this.f2205c;
                synchronized (C4735h.f15873b) {
                    LinkedHashMap linkedHashMap = C4735h.f15874c;
                    linkedHashMap.remove(c4730c);
                    if (linkedHashMap.isEmpty()) {
                        AbstractC3639r abstractC3639rM5643a = AbstractC3639r.m5643a();
                        int i10 = C4738k.f15890a;
                        abstractC3639rM5643a.getClass();
                        connectivityManager.unregisterNetworkCallback(C4735h.f15872a);
                        C4735h.f15877f = false;
                        C4735h.f15875d = null;
                        C4735h.f15876e = false;
                    }
                    break;
                }
                return Unit.f64582a;
            case 2:
                ((InterfaceC21233l) this.f2204b).invoke(((C5780Q) this.f2205c).f19479a);
                return Unit.f64582a;
            case 3:
                int i11 = FamilyMemberDetailsFragment.f44602e;
                FamilyMemberDetailsFragment familyMemberDetailsFragment = (FamilyMemberDetailsFragment) this.f2204b;
                familyMemberDetailsFragment.m16381x1().performAction(familyMemberDetailsFragment.m14175t1(), (FamilyMemberDetailsViewModel.EnumC12547b) this.f2205c);
                return Unit.f64582a;
            default:
                C6219A.m8502a((C6219A) this.f2204b);
                InterfaceC21430a1 interfaceC21430a1 = (InterfaceC21430a1) this.f2205c;
                if (interfaceC21430a1 != null) {
                    interfaceC21430a1.mo28177a();
                }
                return Unit.f64582a;
        }
    }
}
