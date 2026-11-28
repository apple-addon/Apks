package com.apple.android.music.ui.modal;

import S.C2062f1;
import S.InterfaceC2050b1;
import kotlin.Unit;
import p446w0.S5;
import p446w0.n6;
import p446w0.o6;
import p506z0.C6994q;
import p506z0.E1;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class D0 {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.q<InterfaceC2050b1, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f50665a;

        public a(String str) {
            this.f50665a = str;
        }

        @Override // p308oi.q
        public final Unit invoke(InterfaceC2050b1 interfaceC2050b1, InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC2050b1 Button = interfaceC2050b1;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num.intValue();
            kotlin.jvm.internal.l.g(Button, "$this$Button");
            if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                S5.b(this.f50665a, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((n6) interfaceC6988n2.y(o6.f79570a)).f79456h, interfaceC6988n2, 0, 0, 131070);
            }
            return Unit.f62964a;
        }
    }

    public static final void a(String label, p308oi.a<Unit> onClick, InterfaceC6988n interfaceC6988n, int i10) {
        int i11;
        kotlin.jvm.internal.l.g(label, "label");
        kotlin.jvm.internal.l.g(onClick, "onClick");
        C6994q c6994qI = interfaceC6988n.i(-388421377);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.O(label) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.C(onClick) ? 32 : 16;
        }
        if ((i11 & 19) == 18 && c6994qI.j()) {
            c6994qI.I();
        } else {
            O0.i iVarE = C2062f1.e(O0.i.a.f14365a, 1.0f);
            float f10 = M.f50731a;
            O0.i iVarF = C2062f1.f(S.O0.i(iVarE, f10, M.f50732b, f10, f10), M.f50733c);
            E1 e10 = Rb.n.f17009d;
            p446w0.L.a(onClick, iVarF, false, ((p036bc.f) c6994qI.y(Rb.n.f17011f)).f35685j, new p446w0.B(((p036bc.a) c6994qI.y(e10)).f35623J, ((p036bc.a) c6994qI.y(e10)).l, ((p036bc.a) c6994qI.y(e10)).w, ((p036bc.a) c6994qI.y(e10)).f35614A), null, null, null, null, H0.i.c(-1339780337, true, new a(label), c6994qI), c6994qI, ((i11 >> 3) & 14) | com.google.android.exoplayer2.C.ENCODING_PCM_32BIT, 484);
        }
        p506z0.S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new C0(i10, 0, label, onClick);
        }
    }
}
