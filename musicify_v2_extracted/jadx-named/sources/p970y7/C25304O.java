package p970y7;

import android.content.Context;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.InterfaceC9131C;
import androidx.lifecycle.InterfaceC9141K;
import androidx.lifecycle.MutableLiveData;
import bi.C10075n;
import com.apple.android.music.R;
import com.apple.android.music.common.EnumC11551N;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.extensions.DelegatingCollectionItemView;
import com.apple.android.music.p586ui.modal.C15478z;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.utils.ExtensionsKt;
import com.google.android.exoplayer2.C16311C;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p048C4.C0558f;
import p116F7.C1343z;
import p135G5.C1548d;
import p135G5.C1549e;
import p195J3.C2448C;
import p212K.C2980U;
import p228Kf.C3300f;
import p294O0.C4276e;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4303q;
import p361R4.C5009f;
import p363R6.C5033b;
import p368Rb.C5068n;
import p377S.C5589f1;
import p377S.C5605l;
import p377S.C5620q;
import p469Wb.C7446i;
import p503Y5.C7935r;
import p539a0.C8365h;
import p568bc.C9916a;
import p688i6.C19102g;
import p689i7.C19116a;
import p689i7.C19123h;
import p712ja.C19388L0;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p824q3.C21845c;
import p828q7.C21866j;
import p869s7.C23117y;
import p888u1.C23398c;
import p920w0.C23984R1;
import p920w0.C24218w3;
import p984z0.C25519E1;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25555V;
import p984z0.C25613q;
import p984z0.C25641z0;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25614q0;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: y7.O */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C25304O {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static final void m31370a(InterfaceC4280i interfaceC4280i, MediaEntity mediaEntity, final C21866j playlistAudioPreviewState, String str, String str2, InterfaceC25604n interfaceC25604n, int i10) {
        int i11;
        Object c5009f;
        InterfaceC25623t0 interfaceC25623t0;
        C25519E1 c25519e1;
        boolean z10;
        final MediaEntity mediaEntity2;
        boolean z11;
        Object objM25355a;
        C5620q c5620q;
        C25613q c25613q;
        final InterfaceC25614q0 interfaceC25614q0;
        C19981l.m26525g(mediaEntity, "mediaEntity");
        C19981l.m26525g(playlistAudioPreviewState, "playlistAudioPreviewState");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(954885841);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31809O(interfaceC4280i) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31797C(mediaEntity) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31797C(playlistAudioPreviewState) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c25613qMo31819i.mo31809O(str) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c25613qMo31819i.mo31809O(str2) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        int i12 = i11;
        if ((i12 & 9363) == 9362 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            Context context = (Context) c25613qMo31819i.mo31835y(AndroidCompositionLocals_androidKt.f30409b);
            InterfaceC9131C interfaceC9131C = (InterfaceC9131C) c25613qMo31819i.mo31835y(C21845c.f71070a);
            c25613qMo31819i.mo31810P(-253490787);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a) {
                objMo31795A = C0558f.m1093h(Boolean.FALSE);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            final InterfaceC25623t0 interfaceC25623t1 = (InterfaceC25623t0) objMo31795A;
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.mo31810P(-253489110);
            boolean zMo31809O = c25613qMo31819i.mo31809O(mediaEntity);
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (zMo31809O || objMo31795A2 == c26305a) {
                objMo31795A2 = C0558f.m1093h(mediaEntity.getImageUrl());
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            InterfaceC25623t0 interfaceC25623t2 = (InterfaceC25623t0) objMo31795A2;
            c25613qMo31819i.m31917Y(false);
            C25519E1 c25519e2 = C5068n.f17225d;
            String strM19293A = ExtensionsKt.m19293A(((C9916a) c25613qMo31819i.mo31835y(c25519e2)).f36206p);
            c25613qMo31819i.mo31810P(-253481316);
            boolean zMo31809O2 = c25613qMo31819i.mo31809O(interfaceC25623t2) | c25613qMo31819i.mo31797C(mediaEntity) | c25613qMo31819i.mo31809O(strM19293A) | c25613qMo31819i.mo31797C(interfaceC9131C);
            Object objMo31795A3 = c25613qMo31819i.mo31795A();
            if (zMo31809O2 || objMo31795A3 == c26305a) {
                interfaceC25623t0 = interfaceC25623t2;
                c25519e1 = c25519e2;
                z10 = false;
                mediaEntity2 = mediaEntity;
                c5009f = new C5009f(mediaEntity2, strM19293A, interfaceC9131C, interfaceC25623t0, 2);
                c25613qMo31819i.mo31830t(c5009f);
            } else {
                c25519e1 = c25519e2;
                interfaceC25623t0 = interfaceC25623t2;
                mediaEntity2 = mediaEntity;
                c5009f = objMo31795A3;
                z10 = false;
            }
            c25613qMo31819i.m31917Y(z10);
            C25555V.m31748a(mediaEntity2, interfaceC9131C, (InterfaceC21233l) c5009f, c25613qMo31819i);
            float f10 = str != null ? 32 : 48;
            InterfaceC4280i interfaceC4280iM8203n = C5589f1.m8203n(interfaceC4280i, 48);
            C4276e c4276e = InterfaceC4274c.a.f14520a;
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(c4276e, z10);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8203n, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            InterfaceC25623t0 interfaceC25623t3 = interfaceC25623t0;
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(interfaceC20508a0M8225d, InterfaceC21000g.a.f68445f, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613qMo31819i);
            C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            C5620q c5620q2 = C5620q.f19077a;
            c25613qMo31819i.mo31810P(-289291650);
            Object objMo31795A4 = c25613qMo31819i.mo31795A();
            if (objMo31795A4 == c26305a) {
                objMo31795A4 = new C25641z0(0.0f);
                c25613qMo31819i.mo31830t(objMo31795A4);
            }
            InterfaceC25614q0 interfaceC25614q1 = (InterfaceC25614q0) objMo31795A4;
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iM5179f = C3300f.m5179f(C5589f1.m8203n(interfaceC4280i, f10), C8365h.m10884a(5));
            C4276e c4276e2 = InterfaceC4274c.a.f14524e;
            InterfaceC4280i interfaceC4280iM8212w = C5589f1.m8212w(interfaceC4280iM5179f, str != null ? c4276e : c4276e2, 2);
            c25613qMo31819i.mo31810P(-289279233);
            boolean zMo31797C = c25613qMo31819i.mo31797C(mediaEntity2) | c25613qMo31819i.mo31797C(playlistAudioPreviewState);
            Object objMo31795A5 = c25613qMo31819i.mo31795A();
            if (zMo31797C || objMo31795A5 == c26305a) {
                objMo31795A5 = new InterfaceC21222a() { // from class: y7.J
                    @Override // p803oi.InterfaceC21222a
                    public final Object invoke() {
                        boolean zM25697d = C19388L0.m25697d();
                        MediaEntity mediaEntity3 = mediaEntity2;
                        if (zM25697d || !mediaEntity3.isExplicit()) {
                            playlistAudioPreviewState.f71215a.invoke(mediaEntity3);
                        } else {
                            interfaceC25623t1.setValue(Boolean.TRUE);
                        }
                        return Unit.f64582a;
                    }
                };
                c25613qMo31819i.mo31830t(objMo31795A5);
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iM4801c = C2980U.m4801c(interfaceC4280iM8212w, false, null, null, (InterfaceC21222a) objMo31795A5, 15);
            C19102g.a aVar2 = new C19102g.a(context);
            if (C19116a.m25333k((String) interfaceC25623t3.getValue())) {
                z11 = false;
                objM25355a = C19123h.m25355a(0, 0, (String) interfaceC25623t3.getValue());
            } else {
                z11 = false;
                objM25355a = (String) interfaceC25623t3.getValue();
            }
            aVar2.f61181c = objM25355a;
            aVar2.f61195q = Integer.valueOf(R.drawable.rounded_background_stroke);
            aVar2.f61196r = null;
            boolean z12 = z11;
            C7935r.m10399b(aVar2.m25311a(), C4303q.m6520s(c25613qMo31819i, R.string.accessibility_audio_preview), interfaceC4280iM4801c, null, null, c25613qMo31819i, 0, 4088);
            c25613qMo31819i.mo31810P(-289253099);
            C4276e c4276e3 = InterfaceC4274c.a.f14528i;
            InterfaceC4280i.a aVar3 = InterfaceC4280i.a.f14547a;
            if (str != null) {
                c5620q = c5620q2;
                c25613q = c25613qMo31819i;
                C23117y.m29410a(c5620q2.mo8226a(aVar3, c4276e3), str, str2, f10, c25613q, (i12 >> 6) & 1008);
            } else {
                c5620q = c5620q2;
                c25613q = c25613qMo31819i;
            }
            c25613q.m31917Y(r20);
            final float fFloatValue = playlistAudioPreviewState.f71217c == mediaEntity2 ? ((Number) C0558f.m1089c(playlistAudioPreviewState.f71216b, c25613q).getValue()).floatValue() : 0.0f;
            c25613q.mo31810P(-289234727);
            boolean zMo31814d = c25613q.mo31814d(fFloatValue);
            Object objMo31795A6 = c25613q.mo31795A();
            if (zMo31814d || objMo31795A6 == c26305a) {
                interfaceC25614q0 = interfaceC25614q1;
                objMo31795A6 = new InterfaceC21222a() { // from class: y7.K
                    @Override // p803oi.InterfaceC21222a
                    public final Object invoke() {
                        float f11 = fFloatValue;
                        InterfaceC25614q0 interfaceC25614q2 = interfaceC25614q0;
                        if (f11 != 0.0f && f11 < 1.0f) {
                            interfaceC25614q2.mo31896o(1.0f);
                        } else {
                            interfaceC25614q2.mo31896o(0.0f);
                        }
                        return Float.valueOf(f11);
                    }
                };
                c25613q.mo31830t(objMo31795A6);
            } else {
                interfaceC25614q0 = interfaceC25614q1;
            }
            c25613q.m31917Y(r20);
            C25519E1 c25519e3 = c25519e1;
            C25613q c25613q2 = c25613q;
            C24218w3.m30443b((InterfaceC21222a) objMo31795A6, C5033b.m7328d(c5620q.mo8226a(C5589f1.m8203n(c5620q.mo8226a(aVar3, c4276e2), 36), c4276e3), interfaceC25614q0.mo31756a()), ((C9916a) c25613q.mo31835y(c25519e3)).f36202l, 0.0f, ((C9916a) c25613q.mo31835y(c25519e3)).f36162B, 0, 0.0f, c25613q2, 0, 104);
            c25613qMo31819i = c25613q2;
            C23984R1.m30321b(C23398c.m29691a(R.drawable.appwidget_pill_pause, c25613qMo31819i, 6), "", C5033b.m7328d(c5620q.mo8226a(aVar3, c4276e2), interfaceC25614q0.mo31756a()), ((C9916a) c25613qMo31819i.mo31835y(c25519e3)).f36202l, c25613qMo31819i, 56, 0);
            c25613qMo31819i.mo31810P(-289206534);
            if (((Boolean) interfaceC25623t1.getValue()).booleanValue()) {
                String strM6520s = C4303q.m6520s(c25613qMo31819i, R.string.play_explicit_container_with_content_restriction_action_with_pin);
                String strM6520s2 = C4303q.m6520s(c25613qMo31819i, R.string.ok);
                c25613qMo31819i.mo31810P(-289194951);
                Object objMo31795A7 = c25613qMo31819i.mo31795A();
                if (objMo31795A7 == r6) {
                    objMo31795A7 = new C1548d(interfaceC25623t1, 12);
                    c25613qMo31819i.mo31830t(objMo31795A7);
                }
                InterfaceC21222a interfaceC21222a = (InterfaceC21222a) objMo31795A7;
                Object objM3855d = C2448C.m3855d(-289198023, c25613qMo31819i, z12);
                if (objM3855d == r6) {
                    objM3855d = new C1549e(interfaceC25623t1, 9);
                    c25613qMo31819i.mo31830t(objM3855d);
                }
                c25613qMo31819i.m31917Y(z12);
                C15478z.m19266a(null, strM6520s, strM6520s2, false, false, interfaceC21222a, (InterfaceC21222a) objM3855d, null, c25613qMo31819i, 14180352, C13449BR.navBarHeight);
                c25613qMo31819i = c25613qMo31819i;
            }
            c25613qMo31819i.m31917Y(z12);
            c25613qMo31819i.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C7446i(interfaceC4280i, mediaEntity, playlistAudioPreviewState, str, str2, i10, 1);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final C1343z m31371b(final CollectionItemView collectionItemView, final String artworkBgColor, InterfaceC9131C lifecycleOwner, final InterfaceC21237p interfaceC21237p) {
        C19981l.m26525g(artworkBgColor, "artworkBgColor");
        C19981l.m26525g(lifecycleOwner, "lifecycleOwner");
        DelegatingCollectionItemView delegatingCollectionItemView = new DelegatingCollectionItemView(collectionItemView, new MutableLiveData(), false, 4, null);
        InterfaceC9141K<? super String[]> interfaceC9141K = new InterfaceC9141K() { // from class: y7.I
            @Override // androidx.lifecycle.InterfaceC9141K
            public final void onChanged(Object obj) {
                String[] urls = (String[]) obj;
                C19981l.m26525g(urls, "urls");
                String str = (String) C10075n.m14363W(0, urls);
                collectionItemView.setImageUrl(str);
                interfaceC21237p.invoke(str, artworkBgColor);
            }
        };
        delegatingCollectionItemView.getLiveImageUrls().observe(lifecycleOwner, interfaceC9141K);
        EnumC11551N.INSTANCE.m15830w(delegatingCollectionItemView);
        delegatingCollectionItemView.notifyInitialImageUrl();
        return new C1343z(delegatingCollectionItemView, 6, interfaceC9141K);
    }
}
