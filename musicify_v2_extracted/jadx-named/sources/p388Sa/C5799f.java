package p388Sa;

import android.os.Bundle;
import com.apple.android.music.R;
import com.apple.android.music.radio2.RadioViewModel;
import kotlin.Unit;
import p408Ta.C6397a;
import p408Ta.C6429s;
import p408Ta.EnumC6409g;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: Sa.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C5799f implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f19533a;

    public /* synthetic */ C5799f(int i10) {
        this.f19533a = i10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f19533a) {
            case 0:
                return Unit.f64582a;
            case 1:
                C6429s.f21652a.getClass();
                return (EnumC6409g) ((C6397a) C6429s.f21655d.f16334a.getValue()).f21521a;
            case 2:
                return new Bundle();
            case 3:
                return RadioViewModel.mStateInterpreter_delegate$lambda$0();
            default:
                return Integer.valueOf(R.drawable.placeholder_emptyplaylist);
        }
    }
}
