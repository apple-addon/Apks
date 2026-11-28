package p567b9;

import com.apple.android.music.icloud2.fragment.FamilyInviteFragment;
import kotlin.Unit;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: b9.M */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C9861M implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f35982a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f35983b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f35984c;

    public /* synthetic */ C9861M(Object obj, int i10, Object obj2) {
        this.f35982a = i10;
        this.f35983b = obj;
        this.f35984c = obj2;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        Object obj = this.f35984c;
        Object obj2 = this.f35983b;
        switch (this.f35982a) {
            case 0:
                int i10 = FamilyInviteFragment.f44588f;
                ((FamilyInviteFragment) obj2).m16378x1(((FamilyInviteFragment.C12486a) obj).f44591a, false);
                break;
            default:
                ((InterfaceC21233l) obj2).invoke((String) obj);
                break;
        }
        return Unit.f64582a;
    }
}
