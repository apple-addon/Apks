package p493y7;

import C4.f;
import F7.z;
import G5.d;
import K.U;
import O0.e;
import O0.h;
import O0.i;
import O1.q;
import R6.b;
import Rb.n;
import S.C2062f1;
import S.C2076l;
import S.C2086q;
import Y5.r;
import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.K;
import androidx.lifecycle.MutableLiveData;
import com.apple.android.music.R;
import com.apple.android.music.common.N;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.extensions.DelegatingCollectionItemView;
import com.apple.android.music.playback.BR;
import com.apple.android.music.ui.modal.C4135z;
import com.apple.android.music.utils.ExtensionsKt;
import com.google.android.exoplayer2.C;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p036bc.a;
import p178i6.g;
import p202ja.L0;
import p252m1.InterfaceC5434a0;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.p;
import p333q3.c;
import p337q7.j;
import p378s7.y;
import p446w0.C6522w3;
import p446w0.R1;
import p506z0.C6994q;
import p506z0.C7012z0;
import p506z0.E1;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC6995q0;
import p506z0.InterfaceC7000t0;
import p506z0.J0;
import p506z0.S0;
import p506z0.V;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class O {
    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(i iVar, MediaEntity mediaEntity, final j playlistAudioPreviewState, String str, String str2, InterfaceC6988n interfaceC6988n, int i10) {
        int i11;
        Object fVar;
        InterfaceC7000t0 interfaceC7000t0;
        E1 e10;
        boolean z10;
        final MediaEntity mediaEntity2;
        boolean z11;
        Object objA;
        C2086q c2086q;
        C6994q c6994q;
        final InterfaceC6995q0 interfaceC6995q0;
        l.g(mediaEntity, "mediaEntity");
        l.g(playlistAudioPreviewState, "playlistAudioPreviewState");
        C6994q c6994qI = interfaceC6988n.i(954885841);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.O(iVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.C(mediaEntity) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.C(playlistAudioPreviewState) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c6994qI.O(str) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c6994qI.O(str2) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ;
        }
        int i12 = i11;
        if ((i12 & 9363) == 9362 && c6994qI.j()) {
            c6994qI.I();
        } else {
            Context context = (Context) c6994qI.y(AndroidCompositionLocals_androidKt.f29972b);
            androidx.lifecycle.C c10 = (androidx.lifecycle.C) c6994qI.y(c.f69365a);
            c6994qI.P(-253490787);
            Object objA2 = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (objA2 == c0912a) {
                objA2 = f.h(Boolean.FALSE);
                c6994qI.t(objA2);
            }
            final InterfaceC7000t0 interfaceC7000t1 = (InterfaceC7000t0) objA2;
            c6994qI.Y(false);
            c6994qI.P(-253489110);
            boolean zO = c6994qI.O(mediaEntity);
            Object objA3 = c6994qI.A();
            if (zO || objA3 == c0912a) {
                objA3 = f.h(mediaEntity.getImageUrl());
                c6994qI.t(objA3);
            }
            InterfaceC7000t0 interfaceC7000t2 = (InterfaceC7000t0) objA3;
            c6994qI.Y(false);
            E1 e11 = n.f17009d;
            String strA = ExtensionsKt.A(((a) c6994qI.y(e11)).f35658p);
            c6994qI.P(-253481316);
            boolean zO2 = c6994qI.O(interfaceC7000t2) | c6994qI.C(mediaEntity) | c6994qI.O(strA) | c6994qI.C(c10);
            Object objA4 = c6994qI.A();
            if (zO2 || objA4 == c0912a) {
                interfaceC7000t0 = interfaceC7000t2;
                e10 = e11;
                z10 = false;
                mediaEntity2 = mediaEntity;
                fVar = new R4.f(mediaEntity2, strA, c10, interfaceC7000t0, 2);
                c6994qI.t(fVar);
            } else {
                e10 = e11;
                interfaceC7000t0 = interfaceC7000t2;
                mediaEntity2 = mediaEntity;
                fVar = objA4;
                z10 = false;
            }
            c6994qI.Y(z10);
            V.a(mediaEntity2, c10, (p308oi.l) fVar, c6994qI);
            float f10 = str != null ? 32 : 48;
            i iVarN = C2062f1.n(iVar, 48);
            e eVar = O0.c.a.f14339a;
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(eVar, z10);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            i iVarC = h.c(iVarN, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            InterfaceC7000t0 interfaceC7000t3 = interfaceC7000t0;
            if (c6994qI.f86139S) {
                c6994qI.H(aVar);
            } else {
                c6994qI.r();
            }
            H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            C2086q c2086q2 = C2086q.f18836a;
            c6994qI.P(-289291650);
            Object objA5 = c6994qI.A();
            if (objA5 == c0912a) {
                objA5 = new C7012z0(0.0f);
                c6994qI.t(objA5);
            }
            InterfaceC6995q0 interfaceC6995q1 = (InterfaceC6995q0) objA5;
            c6994qI.Y(false);
            i iVarF = Kf.f.f(C2062f1.n(iVar, f10), p003a0.h.a(5));
            e eVar2 = O0.c.a.f14343e;
            i iVarW = C2062f1.w(iVarF, str != null ? eVar : eVar2, 2);
            c6994qI.P(-289279233);
            boolean zC = c6994qI.C(mediaEntity2) | c6994qI.C(playlistAudioPreviewState);
            Object objA6 = c6994qI.A();
            if (zC || objA6 == c0912a) {
                objA6 = new p308oi.a() { // from class: y7.J
                    @Override // p308oi.a
                    public final Object invoke() {
                        boolean zD = L0.d();
                        MediaEntity mediaEntity3 = mediaEntity2;
                        if (zD || !mediaEntity3.isExplicit()) {
                            playlistAudioPreviewState.f69507a.invoke(mediaEntity3);
                        } else {
                            interfaceC7000t1.setValue(Boolean.TRUE);
                        }
                        return Unit.f62964a;
                    }
                };
                c6994qI.t(objA6);
            }
            c6994qI.Y(false);
            i iVarC2 = U.c(iVarW, false, null, null, (p308oi.a) objA6, 15);
            g.a aVar2 = new g.a(context);
            if (p179i7.a.k((String) interfaceC7000t3.getValue())) {
                z11 = false;
                objA = p179i7.h.a(0, 0, (String) interfaceC7000t3.getValue());
            } else {
                z11 = false;
                objA = (String) interfaceC7000t3.getValue();
            }
            aVar2.f59616c = objA;
            aVar2.f59629q = Integer.valueOf(R.drawable.rounded_background_stroke);
            aVar2.f59630r = null;
            boolean z12 = z11;
            r.b(aVar2.a(), q.s(c6994qI, R.string.accessibility_audio_preview), iVarC2, null, null, c6994qI, 0, 4088);
            c6994qI.P(-289253099);
            e eVar3 = O0.c.a.f14347i;
            i.a aVar3 = i.a.f14365a;
            if (str != null) {
                c2086q = c2086q2;
                c6994q = c6994qI;
                y.a(c2086q2.a(aVar3, eVar3), str, str2, f10, c6994q, (i12 >> 6) & 1008);
            } else {
                c2086q = c2086q2;
                c6994q = c6994qI;
            }
            c6994q.Y(r20);
            final float fFloatValue = playlistAudioPreviewState.f69509c == mediaEntity2 ? ((Number) f.c(playlistAudioPreviewState.f69508b, c6994q).getValue()).floatValue() : 0.0f;
            c6994q.P(-289234727);
            boolean zD = c6994q.d(fFloatValue);
            Object objA7 = c6994q.A();
            if (zD || objA7 == c0912a) {
                interfaceC6995q0 = interfaceC6995q1;
                objA7 = new p308oi.a() { // from class: y7.K
                    @Override // p308oi.a
                    public final Object invoke() {
                        float f11 = fFloatValue;
                        InterfaceC6995q0 interfaceC6995q2 = interfaceC6995q0;
                        if (f11 != 0.0f && f11 < 1.0f) {
                            interfaceC6995q2.o(1.0f);
                        } else {
                            interfaceC6995q2.o(0.0f);
                        }
                        return Float.valueOf(f11);
                    }
                };
                c6994q.t(objA7);
            } else {
                interfaceC6995q0 = interfaceC6995q1;
            }
            c6994q.Y(r20);
            E1 e12 = e10;
            C6994q c6994q2 = c6994q;
            C6522w3.b((p308oi.a) objA7, b.d(c2086q.a(C2062f1.n(c2086q.a(aVar3, eVar2), 36), eVar3), interfaceC6995q0.a()), ((a) c6994q.y(e12)).l, 0.0f, ((a) c6994q.y(e12)).f35615B, 0, 0.0f, c6994q2, 0, 104);
            c6994qI = c6994q2;
            R1.b(p411u1.c.a(R.drawable.appwidget_pill_pause, c6994qI, 6), "", b.d(c2086q.a(aVar3, eVar2), interfaceC6995q0.a()), ((a) c6994qI.y(e12)).l, c6994qI, 56, 0);
            c6994qI.P(-289206534);
            if (((Boolean) interfaceC7000t1.getValue()).booleanValue()) {
                String strS = q.s(c6994qI, R.string.play_explicit_container_with_content_restriction_action_with_pin);
                String strS2 = q.s(c6994qI, R.string.ok);
                c6994qI.P(-289194951);
                Object objA8 = c6994qI.A();
                if (objA8 == r6) {
                    objA8 = new d(interfaceC7000t1, 12);
                    c6994qI.t(objA8);
                }
                p308oi.a aVar4 = (p308oi.a) objA8;
                Object objD = J3.C.d(-289198023, c6994qI, z12);
                if (objD == r6) {
                    objD = new G5.e(interfaceC7000t1, 9);
                    c6994qI.t(objD);
                }
                c6994qI.Y(z12);
                C4135z.a(null, strS, strS2, false, false, aVar4, (p308oi.a) objD, null, c6994qI, 14180352, BR.navBarHeight);
                c6994qI = c6994qI;
            }
            c6994qI.Y(z12);
            c6994qI.Y(true);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new Wb.i(iVar, mediaEntity, playlistAudioPreviewState, str, str2, i10, 1);
        }
    }

    public static final z b(final CollectionItemView collectionItemView, final String artworkBgColor, androidx.lifecycle.C lifecycleOwner, final p pVar) {
        l.g(artworkBgColor, "artworkBgColor");
        l.g(lifecycleOwner, "lifecycleOwner");
        DelegatingCollectionItemView delegatingCollectionItemView = new DelegatingCollectionItemView(collectionItemView, new MutableLiveData(), false, 4, null);
        K<? super String[]> k10 = new K() { // from class: y7.I
            @Override // androidx.lifecycle.K
            public final void onChanged(Object obj) {
                String[] urls = (String[]) obj;
                l.g(urls, "urls");
                String str = (String) p042bi.n.W(0, urls);
                collectionItemView.setImageUrl(str);
                pVar.invoke(str, artworkBgColor);
            }
        };
        delegatingCollectionItemView.getLiveImageUrls().observe(lifecycleOwner, k10);
        N.INSTANCE.w(delegatingCollectionItemView);
        delegatingCollectionItemView.notifyInitialImageUrl();
        return new z(delegatingCollectionItemView, 6, k10);
    }
}
