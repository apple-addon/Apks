package I5;

import androidx.window.extensions.layout.WindowLayoutInfo;
import androidx.window.layout.adapter.extensions.MulticastConsumer;
import kotlin.Unit;
import kotlin.jvm.internal.C5267k;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b extends C5267k implements l<WindowLayoutInfo, Unit> {
    @Override // p308oi.l
    public final Unit invoke(WindowLayoutInfo windowLayoutInfo) {
        WindowLayoutInfo p8 = windowLayoutInfo;
        kotlin.jvm.internal.l.g(p8, "p0");
        ((MulticastConsumer) this.receiver).accept(p8);
        return Unit.f62964a;
    }
}
