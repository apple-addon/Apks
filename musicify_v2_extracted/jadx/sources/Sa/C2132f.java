package Sa;

import Ta.C2376a;
import Ta.C2393s;
import Ta.EnumC2382g;
import android.os.Bundle;
import com.apple.android.music.R;
import com.apple.android.music.radio2.RadioViewModel;
import kotlin.Unit;

/* JADX INFO: renamed from: Sa.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2132f implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19286a;

    public /* synthetic */ C2132f(int i10) {
        this.f19286a = i10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f19286a) {
            case 0:
                return Unit.f62964a;
            case 1:
                C2393s.f21386a.getClass();
                return (EnumC2382g) ((C2376a) C2393s.f21389d.f16135a.getValue()).f21256a;
            case 2:
                return new Bundle();
            case 3:
                return RadioViewModel.mStateInterpreter_delegate$lambda$0();
            default:
                return Integer.valueOf(R.drawable.placeholder_emptyplaylist);
        }
    }
}
