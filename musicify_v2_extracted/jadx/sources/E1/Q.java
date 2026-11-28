package E1;

import android.view.inputmethod.BaseInputConnection;
import androidx.fragment.app.ActivityC2871t;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Q extends kotlin.jvm.internal.n implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3094a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f3095b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Q(Object obj, int i10) {
        super(0);
        this.f3094a = i10;
        this.f3095b = obj;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f3094a) {
            case 0:
                return new BaseInputConnection(((P) this.f3095b).f3078a, false);
            default:
                return ((ActivityC2871t) this.f3095b).getDefaultViewModelCreationExtras();
        }
    }
}
