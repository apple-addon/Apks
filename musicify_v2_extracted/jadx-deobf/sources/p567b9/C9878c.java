package p567b9;

import com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment;
import com.apple.android.music.icloud2.fragment.ChildAccountCreationAskToBuyFragment;
import java.util.HashMap;
import kotlin.Unit;
import p066D0.C0737g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: b9.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C9878c implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f36031a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f36032b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC21233l f36033c;

    public /* synthetic */ C9878c(int i10, InterfaceC21233l interfaceC21233l, boolean z10) {
        this.f36031a = i10;
        this.f36033c = interfaceC21233l;
        this.f36032b = z10;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() throws Exception {
        InterfaceC21233l interfaceC21233l = this.f36033c;
        boolean z10 = this.f36032b;
        switch (this.f36031a) {
            case 0:
                int i10 = ChildAccountCreationAskToBuyFragment.f44531f;
                ((C0737g) interfaceC21233l).invoke(Boolean.valueOf(z10));
                break;
            default:
                HashMap<String, String> map = PlaylistEditFragment.f40032e;
                interfaceC21233l.invoke(Boolean.valueOf(z10));
                break;
        }
        return Unit.f64582a;
    }
}
