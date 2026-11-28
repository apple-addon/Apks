package com.apple.android.music.ui.modal;

import com.apple.android.music.playback.BR;
import kotlin.Unit;
import p446w0.C6442l;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.s0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C4122s0 {

    /* JADX INFO: renamed from: com.apple.android.music.ui.modal.s0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f51016a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f51017b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p308oi.a<Unit> f51018c;

        public a(String str, String str2, p308oi.a<Unit> aVar) {
            this.f51016a = str;
            this.f51017b = str2;
            this.f51018c = aVar;
        }

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                p446w0.T.a(null, ((p036bc.f) interfaceC6988n2.y(Rb.n.f17011f)).f35676a, null, null, null, H0.i.c(124471090, true, new C4120r0(this.f51016a, this.f51017b, this.f51018c), interfaceC6988n2), interfaceC6988n2, 196608, 29);
            }
            return Unit.f62964a;
        }
    }

    public static final void a(final String str, final String str2, p308oi.a<Unit> onDismissRequest, InterfaceC6988n interfaceC6988n, final int i10) {
        final p308oi.a<Unit> aVar;
        kotlin.jvm.internal.l.g(onDismissRequest, "onDismissRequest");
        C6994q c6994qI = interfaceC6988n.i(2108637114);
        int i11 = (c6994qI.O(str) ? 4 : 2) | i10 | (c6994qI.O(str2) ? 32 : 16) | (c6994qI.C(onDismissRequest) ? 256 : 128);
        if ((i11 & BR.forceLyricsButtonEnabled) == 146 && c6994qI.j()) {
            c6994qI.I();
            aVar = onDismissRequest;
        } else {
            aVar = onDismissRequest;
            C6442l.d(aVar, null, new S1.H(5, false, false), H0.i.c(-1884467392, true, new a(str, str2, onDismissRequest), c6994qI), c6994qI, ((i11 >> 6) & 14) | 3456, 2);
        }
        p506z0.S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p(str, str2, aVar, i10) { // from class: com.apple.android.music.ui.modal.q0

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ String f51005a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ String f51006b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ p308oi.a f51007c;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(1);
                    String str3 = this.f51006b;
                    p308oi.a aVar2 = this.f51007c;
                    C4122s0.a(this.f51005a, str3, aVar2, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
