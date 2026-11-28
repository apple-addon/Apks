package p424U5;

import android.content.Context;
import androidx.lifecycle.MediatorLiveData;
import com.apple.android.music.R;
import com.apple.android.music.player.viewmodel.PlayerLyricsViewModel;
import kotlin.Unit;
import kotlin.jvm.internal.C19960B;
import kotlin.jvm.internal.C19981l;
import p418U.InterfaceC6502E;
import p790o5.InterfaceC21050a;
import p790o5.InterfaceC21052c;
import p803oi.InterfaceC21233l;
import p921w1.C24249H;
import p921w1.InterfaceC24253L;

/* JADX INFO: renamed from: U5.L */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C6628L implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f22384a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f22385b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f22386c;

    public /* synthetic */ C6628L(Object obj, int i10, Object obj2) {
        this.f22384a = i10;
        this.f22385b = obj;
        this.f22386c = obj2;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) throws Exception {
        String string;
        switch (this.f22384a) {
            case 0:
                InterfaceC21050a _connection = (InterfaceC21050a) obj;
                C19981l.m26525g(_connection, "_connection");
                ((C6634S) this.f22385b).f22400c.handle(_connection, (C6665z) this.f22386c);
                return Unit.f64582a;
            case 1:
                return PlayerLyricsViewModel.translationOrPronunciationSelectedLiveResult$lambda$4$lambda$3((MediatorLiveData) this.f22385b, (PlayerLyricsViewModel) this.f22386c, (Boolean) obj);
            case 2:
                InterfaceC6502E LazyColumn = (InterfaceC6502E) obj;
                C19981l.m26525g(LazyColumn, "$this$LazyColumn");
                InterfaceC21233l interfaceC21233l = (InterfaceC21233l) this.f22385b;
                if (interfaceC21233l != null) {
                    interfaceC21233l.invoke(LazyColumn);
                }
                ((InterfaceC21233l) this.f22386c).invoke(LazyColumn);
                return Unit.f64582a;
            case 3:
                String str = (String) this.f22385b;
                String str2 = (String) this.f22386c;
                InterfaceC21050a _connection2 = (InterfaceC21050a) obj;
                C19981l.m26525g(_connection2, "_connection");
                InterfaceC21052c interfaceC21052cMo24558J0 = _connection2.mo24558J0("DELETE FROM cached_recommendation WHERE parentId = ? AND type = ?");
                try {
                    interfaceC21052cMo24558J0.mo13840J(1, str);
                    interfaceC21052cMo24558J0.mo13840J(2, str2);
                    interfaceC21052cMo24558J0.mo13839H0();
                    return Unit.f64582a;
                } finally {
                    interfaceC21052cMo24558J0.close();
                }
            default:
                InterfaceC24253L semantics = (InterfaceC24253L) obj;
                C19981l.m26525g(semantics, "$this$semantics");
                boolean z10 = ((C19960B) this.f22385b).f64583a;
                Context context = (Context) this.f22386c;
                if (z10) {
                    string = context.getString(R.string.selected);
                    C19981l.m26522d(string);
                } else {
                    string = context.getString(R.string.unselected);
                    C19981l.m26522d(string);
                }
                C24249H.m30476p(string, semantics);
                return Unit.f64582a;
        }
    }
}
