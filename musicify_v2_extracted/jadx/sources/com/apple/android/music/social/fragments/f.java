package com.apple.android.music.social.fragments;

import com.apple.android.music.R;
import com.apple.android.music.ui.modal.m1;
import com.google.android.exoplayer2.C;
import kotlin.Unit;
import p446w0.L;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class f implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f50107a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.a f50108b;

    public /* synthetic */ f(int i10, p308oi.a aVar) {
        this.f50107a = i10;
        this.f50108b = aVar;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f50107a) {
            case 0:
                InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && interfaceC6988n.j()) {
                    interfaceC6988n.I();
                } else {
                    p014ac.b.a(O1.q.s(interfaceC6988n, R.string.ok), this.f50108b, null, 0L, null, interfaceC6988n, 0, 28);
                }
                break;
            default:
                InterfaceC6988n interfaceC6988n2 = (InterfaceC6988n) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && interfaceC6988n2.j()) {
                    interfaceC6988n2.I();
                } else {
                    L.c(this.f50108b, null, false, null, null, null, H0.i.c(-958318425, true, new m1(), interfaceC6988n2), interfaceC6988n2, C.ENCODING_PCM_32BIT, 510);
                }
                break;
        }
        return Unit.f62964a;
    }
}
