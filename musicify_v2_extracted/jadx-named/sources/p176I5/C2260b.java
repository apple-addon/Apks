package p176I5;

import androidx.window.extensions.layout.WindowLayoutInfo;
import androidx.window.layout.adapter.extensions.MulticastConsumer;
import kotlin.Unit;
import kotlin.jvm.internal.C19980k;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: I5.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2260b extends C19980k implements InterfaceC21233l<WindowLayoutInfo, Unit> {
    @Override // p803oi.InterfaceC21233l
    public final Unit invoke(WindowLayoutInfo windowLayoutInfo) {
        WindowLayoutInfo p8 = windowLayoutInfo;
        C19981l.m26525g(p8, "p0");
        ((MulticastConsumer) this.receiver).accept(p8);
        return Unit.f64582a;
    }
}
