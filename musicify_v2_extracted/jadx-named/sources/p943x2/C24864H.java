package p943x2;

import android.view.View;
import android.widget.LinearLayout;
import java.util.Iterator;
import p128Fj.InterfaceC1460i;

/* JADX INFO: renamed from: x2.H */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24864H implements InterfaceC1460i<View> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ LinearLayout f84642a;

    public C24864H(LinearLayout linearLayout) {
        this.f84642a = linearLayout;
    }

    @Override // p128Fj.InterfaceC1460i
    public final Iterator<View> iterator() {
        return new C24866J(this.f84642a);
    }
}
