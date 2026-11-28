package com.apple.android.music.ui.modal;

import Sb.C2155a2;
import kotlin.Unit;
import p446w0.C6442l;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class A0 {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f50647a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p308oi.a<Unit> f50648b;

        public a(String str, p308oi.a<Unit> aVar) {
            this.f50647a = str;
            this.f50648b = aVar;
        }

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                p446w0.T.a(null, ((p036bc.f) interfaceC6988n2.y(Rb.n.f17011f)).f35676a, null, null, null, H0.i.c(-1081577461, true, new C4136z0(this.f50647a, this.f50648b), interfaceC6988n2), interfaceC6988n2, 196608, 29);
            }
            return Unit.f62964a;
        }
    }

    public static final void a(String str, p308oi.a<Unit> onDismissRequest, InterfaceC6988n interfaceC6988n, int i10) {
        p308oi.a<Unit> aVar;
        kotlin.jvm.internal.l.g(onDismissRequest, "onDismissRequest");
        C6994q c6994qI = interfaceC6988n.i(1716683907);
        int i11 = (c6994qI.O(str) ? 4 : 2) | i10 | (c6994qI.C(onDismissRequest) ? 32 : 16);
        if ((i11 & 19) == 18 && c6994qI.j()) {
            c6994qI.I();
            aVar = onDismissRequest;
        } else {
            aVar = onDismissRequest;
            C6442l.d(aVar, null, new S1.H(5, false, false), H0.i.c(-329510211, true, new a(str, onDismissRequest), c6994qI), c6994qI, ((i11 >> 3) & 14) | 3456, 2);
        }
        p506z0.S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new C2155a2(i10, 1, str, aVar);
        }
    }
}
