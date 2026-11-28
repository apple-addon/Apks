package p468x2;

import Fj.i;
import android.view.View;
import android.widget.LinearLayout;
import java.util.Iterator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class H implements i<View> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LinearLayout f82794a;

    public H(LinearLayout linearLayout) {
        this.f82794a = linearLayout;
    }

    @Override // Fj.i
    public final Iterator<View> iterator() {
        return new J(this.f82794a);
    }
}
