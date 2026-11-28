package p089E1;

import android.view.inputmethod.BaseInputConnection;
import androidx.fragment.app.ActivityC9033t;
import kotlin.jvm.internal.AbstractC19983n;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: E1.Q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0957Q extends AbstractC19983n implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3098a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f3099b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0957Q(Object obj, int i10) {
        super(0);
        this.f3098a = i10;
        this.f3099b = obj;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f3098a) {
            case 0:
                return new BaseInputConnection(((C0956P) this.f3099b).f3081a, false);
            default:
                return ((ActivityC9033t) this.f3099b).getDefaultViewModelCreationExtras();
        }
    }
}
