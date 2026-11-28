package com.apple.android.music.replayinapp;

import U.InterfaceC2404d;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import p456wa.y0;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class j implements p308oi.q<InterfaceC2404d, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f48518a;

    public j(b bVar) {
        this.f48518a = bVar;
    }

    @Override // p308oi.q
    public final Unit invoke(InterfaceC2404d interfaceC2404d, InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC2404d item = interfaceC2404d;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        kotlin.jvm.internal.l.g(item, "$this$item");
        if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            y0.b(null, ((b.C0565b) this.f48518a).f48499a, interfaceC6988n2, BR.showDescription);
        }
        return Unit.f62964a;
    }
}
