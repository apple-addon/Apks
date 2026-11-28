package N9;

import android.net.Uri;
import android.os.Bundle;
import java.util.Map;
import kotlin.Unit;
import p308oi.r;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class j implements r {
    @Override // p308oi.r
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        String str = (String) obj3;
        Bundle bundle = (Bundle) obj4;
        kotlin.jvm.internal.l.g((Uri) obj, "<unused var>");
        kotlin.jvm.internal.l.g((Map) obj2, "<unused var>");
        kotlin.jvm.internal.l.g(bundle, "bundle");
        if (str != null) {
            bundle.putString("highlightItemId", str);
        }
        return Unit.f62964a;
    }
}
