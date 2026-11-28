package p429Ua;

import android.graphics.Bitmap;
import java.util.Iterator;
import java.util.Map;
import p984z0.InterfaceC25546Q;

/* JADX INFO: renamed from: Ua.I */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C6684I implements InterfaceC25546Q {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Map f22604a;

    public C6684I(Map map) {
        this.f22604a = map;
    }

    @Override // p984z0.InterfaceC25546Q
    public final void dispose() {
        Map map = this.f22604a;
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            ((Bitmap) it.next()).recycle();
        }
        map.clear();
    }
}
