package com.apple.android.music.p586ui.modal;

import android.content.Context;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.AbstractC9138H;
import androidx.lifecycle.InterfaceC9131C;
import androidx.lifecycle.InterfaceC9141K;
import com.apple.android.music.R;
import com.apple.android.music.commerce.fragments.C11375Z;
import com.apple.android.music.common.EnumC11551N;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.extensions.DelegatingCollectionItemView;
import com.apple.android.music.utils.C15582q0;
import java.io.File;
import kotlin.jvm.internal.C19981l;
import p048C4.C0558f;
import p118F9.C1365k;
import p212K.C2942A0;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4303q;
import p295O1.InterfaceC4289c;
import p368Rb.C5068n;
import p377S.C5540J0;
import p377S.C5589f1;
import p377S.C5605l;
import p377S.C5620q;
import p389Sb.C5858F0;
import p438V0.C7017y;
import p503Y5.C7935r;
import p503Y5.C7936s;
import p518Z0.AbstractC8041c;
import p568bc.C9916a;
import p688i6.C19102g;
import p709j7.EnumC19326a;
import p757m1.InterfaceC20508a0;
import p757m1.InterfaceC20527k;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p808p1.C21471o0;
import p824q3.C21845c;
import p888u1.C23398c;
import p920w0.C23984R1;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class ContextMenuImageKt {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static final void m19246a(C15406X contextMenuImageState, InterfaceC25604n interfaceC25604n, int i10) {
        C19981l.m26525g(contextMenuImageState, "contextMenuImageState");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1882013202);
        if (((i10 | (c25613qMo31819i.mo31797C(contextMenuImageState) ? 4 : 2)) & 3) == 2 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            Integer num = contextMenuImageState.f52184a;
            InterfaceC4280i interfaceC4280i = contextMenuImageState.f52187d;
            if (num != null) {
                c25613qMo31819i.mo31810P(-1002335417);
                InterfaceC4280i interfaceC4280iM8203n = C5589f1.m8203n(interfaceC4280i, contextMenuImageState.f52189f * ((InterfaceC4289c) c25613qMo31819i.mo31835y(C21471o0.f69651h)).mo6325y1());
                Float f10 = contextMenuImageState.f52192i;
                if (f10 != null) {
                    interfaceC4280iM8203n = C5540J0.m8136a(interfaceC4280iM8203n, f10.floatValue(), false);
                }
                InterfaceC4280i interfaceC4280i2 = interfaceC4280iM8203n;
                AbstractC8041c abstractC8041cM29691a = C23398c.m29691a(num.intValue(), c25613qMo31819i, 0);
                c25613qMo31819i.mo31810P(-447957470);
                long j10 = C7017y.f23612i;
                long j11 = contextMenuImageState.f52188e;
                if (C7017y.m9470c(j11, j10)) {
                    j11 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36170J;
                }
                c25613qMo31819i.m31917Y(false);
                C23984R1.m30321b(abstractC8041cM29691a, null, interfaceC4280i2, j11, c25613qMo31819i, 8, 0);
                c25613qMo31819i.m31917Y(false);
            } else {
                InterfaceC20527k interfaceC20527k = InterfaceC20527k.a.f66631b;
                String str = contextMenuImageState.f52185b;
                String strM25649a = contextMenuImageState.f52191h;
                InterfaceC20527k interfaceC20527k2 = contextMenuImageState.f52196m;
                if (str != null) {
                    c25613qMo31819i.mo31810P(-1001464038);
                    C19102g.a aVar = new C19102g.a((Context) c25613qMo31819i.mo31835y(AndroidCompositionLocals_androidKt.f30409b));
                    aVar.f61181c = str;
                    aVar.m25312b(true);
                    C19102g.a.m25310d(aVar, "coil_crop_code", strM25649a);
                    C19102g.a.m25310d(aVar, "coil_file_format", null);
                    C7935r.m10399b(aVar.m25311a(), null, C5589f1.m8203n(interfaceC4280i, C15408Y.f52204a), interfaceC20527k2 == null ? interfaceC20527k : interfaceC20527k2, null, c25613qMo31819i, 48, 3752);
                    c25613qMo31819i.m31917Y(false);
                } else {
                    File file = contextMenuImageState.f52186c;
                    if (file != null) {
                        c25613qMo31819i.mo31810P(-1000628867);
                        C2942A0.m4779a(C7936s.m10400a(file, c25613qMo31819i), null, C5589f1.m8203n(interfaceC4280i, C15408Y.f52204a), null, InterfaceC20527k.a.f66630a, 0.0f, null, c25613qMo31819i, 24624, 40);
                        c25613qMo31819i = c25613qMo31819i;
                        c25613qMo31819i.m31917Y(false);
                    } else {
                        c25613qMo31819i.mo31810P(-1000175399);
                        InterfaceC9131C interfaceC9131C = (InterfaceC9131C) c25613qMo31819i.mo31835y(C21845c.f71070a);
                        EnumC11551N enumC11551N = EnumC11551N.INSTANCE;
                        enumC11551N.getClass();
                        MediaEntity mediaEntity = contextMenuImageState.f52197n;
                        String strM15825s = EnumC11551N.m15825s(mediaEntity);
                        c25613qMo31819i.mo31810P(-447899004);
                        Object objMo31795A = c25613qMo31819i.mo31795A();
                        InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
                        if (objMo31795A == c26305a) {
                            objMo31795A = C0558f.m1093h(strM15825s);
                            c25613qMo31819i.mo31830t(objMo31795A);
                        }
                        InterfaceC25623t0 interfaceC25623t0 = (InterfaceC25623t0) objMo31795A;
                        c25613qMo31819i.m31917Y(false);
                        c25613qMo31819i.mo31810P(-447896846);
                        String str2 = (String) interfaceC25623t0.getValue();
                        if (str2 == null || str2.length() == 0) {
                            CollectionItemView collectionItemView = mediaEntity != null ? mediaEntity.toCollectionItemView(null, false) : null;
                            if (collectionItemView != null) {
                                DelegatingCollectionItemView delegatingCollectionItemView = new DelegatingCollectionItemView(collectionItemView);
                                enumC11551N.m15830w(delegatingCollectionItemView);
                                AbstractC9138H<String[]> liveImageUrls = delegatingCollectionItemView.getLiveImageUrls();
                                c25613qMo31819i.mo31810P(-1903699117);
                                Object objMo31795A2 = c25613qMo31819i.mo31795A();
                                if (objMo31795A2 == c26305a) {
                                    ContextMenuImageKt$sam$androidx_lifecycle_Observer$0 contextMenuImageKt$sam$androidx_lifecycle_Observer$0 = new ContextMenuImageKt$sam$androidx_lifecycle_Observer$0(new C15404W(interfaceC25623t0, 0));
                                    c25613qMo31819i.mo31830t(contextMenuImageKt$sam$androidx_lifecycle_Observer$0);
                                    objMo31795A2 = contextMenuImageKt$sam$androidx_lifecycle_Observer$0;
                                }
                                c25613qMo31819i.m31917Y(false);
                                liveImageUrls.observe(interfaceC9131C, (InterfaceC9141K) objMo31795A2);
                                delegatingCollectionItemView.notifyInitialImageUrl();
                            }
                        }
                        c25613qMo31819i.m31917Y(false);
                        InterfaceC4280i.a aVar2 = InterfaceC4280i.a.f14547a;
                        InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
                        int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
                        InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
                        InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(aVar2, c25613qMo31819i);
                        InterfaceC21000g.f68439I.getClass();
                        C20956E.a aVar3 = InterfaceC21000g.a.f68441b;
                        c25613qMo31819i.mo31801G();
                        if (c25613qMo31819i.f88052S) {
                            c25613qMo31819i.mo31802H(aVar3);
                        } else {
                            c25613qMo31819i.mo31828r();
                        }
                        C25528H1.m31692c(interfaceC20508a0M8225d, InterfaceC21000g.a.f68445f, c25613qMo31819i);
                        C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613qMo31819i);
                        C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
                        C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
                        C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
                        C5620q c5620q = C5620q.f19077a;
                        String str3 = (String) interfaceC25623t0.getValue();
                        if (strM25649a == null) {
                            strM25649a = EnumC19326a.SPECIFIC_RECTANGLE.m25649a();
                        }
                        if (interfaceC20527k2 != null) {
                            interfaceC20527k = interfaceC20527k2;
                        }
                        C5858F0.m8328a(contextMenuImageState.f52187d, 0.0f, str3, strM25649a, null, interfaceC20527k, null, null, 3, null, C23398c.m29691a(mediaEntity != null ? C15582q0.m19468c(mediaEntity) : R.drawable.placeholder_music_default_artwork, c25613qMo31819i, 0), null, null, c25613qMo31819i, 0, 8, 6738);
                        c25613qMo31819i = c25613qMo31819i;
                        c25613qMo31819i.mo31810P(-1903658364);
                        if (contextMenuImageState.f52194k) {
                            C2942A0.m4779a(C23398c.m29691a(R.drawable.actionitem_playsmall, c25613qMo31819i, 6), C4303q.m6520s(c25613qMo31819i, R.string.play_button), c5620q.mo8226a(contextMenuImageState.f52195l, InterfaceC4274c.a.f14524e), null, null, 0.0f, null, c25613qMo31819i, 8, 120);
                            c25613qMo31819i = c25613qMo31819i;
                        }
                        C1365k.m2303g(c25613qMo31819i, false, true, false);
                    }
                }
            }
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C11375Z(i10, 2, contextMenuImageState);
        }
    }
}
