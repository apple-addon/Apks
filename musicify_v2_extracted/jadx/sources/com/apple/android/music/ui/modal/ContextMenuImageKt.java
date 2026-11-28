package com.apple.android.music.ui.modal;

import S.C2062f1;
import S.C2076l;
import S.C2086q;
import V0.C2558y;
import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.R;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.extensions.DelegatingCollectionItemView;
import com.apple.android.music.utils.C4170q0;
import java.io.File;
import p252m1.InterfaceC5434a0;
import p252m1.InterfaceC5453k;
import p291o1.InterfaceC5563g;
import p312p1.C5675o0;
import p446w0.R1;
import p506z0.C6994q;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class ContextMenuImageKt {
    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(X contextMenuImageState, InterfaceC6988n interfaceC6988n, int i10) {
        kotlin.jvm.internal.l.g(contextMenuImageState, "contextMenuImageState");
        C6994q c6994qI = interfaceC6988n.i(1882013202);
        if (((i10 | (c6994qI.C(contextMenuImageState) ? 4 : 2)) & 3) == 2 && c6994qI.j()) {
            c6994qI.I();
        } else {
            Integer num = contextMenuImageState.f50809a;
            O0.i iVar = contextMenuImageState.f50812d;
            if (num != null) {
                c6994qI.P(-1002335417);
                O0.i iVarN = C2062f1.n(iVar, contextMenuImageState.f50814f * ((O1.c) c6994qI.y(C5675o0.f67966h)).y1());
                Float f10 = contextMenuImageState.f50817i;
                if (f10 != null) {
                    iVarN = S.J0.a(iVarN, f10.floatValue(), false);
                }
                O0.i iVar2 = iVarN;
                Z0.c cVarA = p411u1.c.a(num.intValue(), c6994qI, 0);
                c6994qI.P(-447957470);
                long j10 = C2558y.f23311i;
                long j11 = contextMenuImageState.f50813e;
                if (C2558y.c(j11, j10)) {
                    j11 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35623J;
                }
                c6994qI.Y(false);
                R1.b(cVarA, null, iVar2, j11, c6994qI, 8, 0);
                c6994qI.Y(false);
            } else {
                InterfaceC5453k interfaceC5453k = InterfaceC5453k.a.f64980b;
                String str = contextMenuImageState.f50810b;
                String strA = contextMenuImageState.f50816h;
                InterfaceC5453k interfaceC5453k2 = contextMenuImageState.f50820m;
                if (str != null) {
                    c6994qI.P(-1001464038);
                    i6.g.a aVar = new i6.g.a((Context) c6994qI.y(AndroidCompositionLocals_androidKt.f29972b));
                    aVar.f59616c = str;
                    aVar.b(true);
                    i6.g.a.d(aVar, "coil_crop_code", strA);
                    i6.g.a.d(aVar, "coil_file_format", null);
                    Y5.r.b(aVar.a(), null, C2062f1.n(iVar, Y.f50828a), interfaceC5453k2 == null ? interfaceC5453k : interfaceC5453k2, null, c6994qI, 48, 3752);
                    c6994qI.Y(false);
                } else {
                    File file = contextMenuImageState.f50811c;
                    if (file != null) {
                        c6994qI.P(-1000628867);
                        K.A0.a(Y5.s.a(file, c6994qI), null, C2062f1.n(iVar, Y.f50828a), null, InterfaceC5453k.a.f64979a, 0.0f, null, c6994qI, 24624, 40);
                        c6994qI = c6994qI;
                        c6994qI.Y(false);
                    } else {
                        c6994qI.P(-1000175399);
                        androidx.lifecycle.C c10 = (androidx.lifecycle.C) c6994qI.y(p333q3.c.f69365a);
                        com.apple.android.music.common.N n10 = com.apple.android.music.common.N.INSTANCE;
                        n10.getClass();
                        MediaEntity mediaEntity = contextMenuImageState.f50821n;
                        String strS = com.apple.android.music.common.N.s(mediaEntity);
                        c6994qI.P(-447899004);
                        Object objA = c6994qI.A();
                        InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
                        if (objA == c0912a) {
                            objA = C4.f.h(strS);
                            c6994qI.t(objA);
                        }
                        InterfaceC7000t0 interfaceC7000t0 = (InterfaceC7000t0) objA;
                        c6994qI.Y(false);
                        c6994qI.P(-447896846);
                        String str2 = (String) interfaceC7000t0.getValue();
                        if (str2 == null || str2.length() == 0) {
                            CollectionItemView collectionItemView = mediaEntity != null ? mediaEntity.toCollectionItemView(null, false) : null;
                            if (collectionItemView != null) {
                                DelegatingCollectionItemView delegatingCollectionItemView = new DelegatingCollectionItemView(collectionItemView);
                                n10.w(delegatingCollectionItemView);
                                androidx.lifecycle.H<String[]> liveImageUrls = delegatingCollectionItemView.getLiveImageUrls();
                                c6994qI.P(-1903699117);
                                Object objA2 = c6994qI.A();
                                if (objA2 == c0912a) {
                                    ContextMenuImageKt$sam$androidx_lifecycle_Observer$0 contextMenuImageKt$sam$androidx_lifecycle_Observer$0 = new ContextMenuImageKt$sam$androidx_lifecycle_Observer$0(new W(interfaceC7000t0, 0));
                                    c6994qI.t(contextMenuImageKt$sam$androidx_lifecycle_Observer$0);
                                    objA2 = contextMenuImageKt$sam$androidx_lifecycle_Observer$0;
                                }
                                c6994qI.Y(false);
                                liveImageUrls.observe(c10, (androidx.lifecycle.K) objA2);
                                delegatingCollectionItemView.notifyInitialImageUrl();
                            }
                        }
                        c6994qI.Y(false);
                        O0.i.a aVar2 = O0.i.a.f14365a;
                        InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14339a, false);
                        int iHashCode = Long.hashCode(c6994qI.f86140T);
                        p506z0.J0 j0T = c6994qI.T();
                        O0.i iVarC = O0.h.c(aVar2, c6994qI);
                        InterfaceC5563g.f66765I.getClass();
                        o1.E.a aVar3 = InterfaceC5563g.a.f66767b;
                        c6994qI.G();
                        if (c6994qI.f86139S) {
                            c6994qI.H(aVar3);
                        } else {
                            c6994qI.r();
                        }
                        H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, c6994qI);
                        H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
                        H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
                        H1.b(c6994qI, InterfaceC5563g.a.f66773h);
                        H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
                        C2086q c2086q = C2086q.f18836a;
                        String str3 = (String) interfaceC7000t0.getValue();
                        if (strA == null) {
                            strA = p199j7.a.SPECIFIC_RECTANGLE.a();
                        }
                        if (interfaceC5453k2 != null) {
                            interfaceC5453k = interfaceC5453k2;
                        }
                        Sb.F0.a(contextMenuImageState.f50812d, 0.0f, str3, strA, null, interfaceC5453k, null, null, 3, null, p411u1.c.a(mediaEntity != null ? C4170q0.c(mediaEntity) : R.drawable.placeholder_music_default_artwork, c6994qI, 0), null, null, c6994qI, 0, 8, 6738);
                        c6994qI = c6994qI;
                        c6994qI.P(-1903658364);
                        if (contextMenuImageState.f50819k) {
                            K.A0.a(p411u1.c.a(R.drawable.actionitem_playsmall, c6994qI, 6), O1.q.s(c6994qI, R.string.play_button), c2086q.a(contextMenuImageState.l, O0.c.a.f14343e), null, null, 0.0f, null, c6994qI, 8, 120);
                            c6994qI = c6994qI;
                        }
                        F9.k.g(c6994qI, false, true, false);
                    }
                }
            }
        }
        p506z0.S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new com.apple.android.music.commerce.fragments.Z(i10, 2, contextMenuImageState);
        }
    }
}
