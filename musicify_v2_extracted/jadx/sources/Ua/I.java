package Ua;

import android.graphics.Bitmap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class I implements p506z0.Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Map f22318a;

    public I(Map map) {
        this.f22318a = map;
    }

    @Override // p506z0.Q
    public final void dispose() {
        Map map = this.f22318a;
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            ((Bitmap) it.next()).recycle();
        }
        map.clear();
    }
}
