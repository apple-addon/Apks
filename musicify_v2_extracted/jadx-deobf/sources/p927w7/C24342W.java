package p927w7;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.R;
import com.apple.android.music.collection2.fragment.C11192b;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.remoteclient.generated.Item;
import com.apple.android.music.remoteclient.generated.ItemKt;
import com.google.android.exoplayer2.C16311C;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19960B;
import kotlin.jvm.internal.C19981l;
import p035Bd.C0354c;
import p064Ck.C0705n0;
import p064Ck.C0713r0;
import p089E1.C0953M;
import p150H.C1780W0;
import p151H0.C1852h;
import p151H0.C1853i;
import p170I.C2047D;
import p170I.C2128m;
import p195J3.C2448C;
import p195J3.C2505j;
import p212K.C2949E;
import p212K.C2980U;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p335Q.InterfaceC4709k;
import p363R6.C5033b;
import p368Rb.C5068n;
import p377S.C5589f1;
import p377S.C5605l;
import p377S.C5625r1;
import p389Sb.C5834B4;
import p389Sb.C6081k0;
import p389Sb.C6099m4;
import p398T0.C6219A;
import p418U.InterfaceC6518d;
import p424U5.C6628L;
import p438V0.C7017y;
import p539a0.C8365h;
import p568bc.C9916a;
import p592d1.InterfaceC18030a;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p828q7.C21866j;
import p828q7.C21867k;
import p888u1.C23396a;
import p888u1.C23401f;
import p920w0.C23984R1;
import p921w1.C24281v;
import p984z0.C25506A0;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25516D1;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25617r0;

/* JADX INFO: renamed from: w7.W */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C24342W {
    /* JADX INFO: renamed from: a */
    public static final void m30541a(final boolean z10, final InterfaceC21233l onCheckChanged, InterfaceC25604n interfaceC25604n, final int i10) {
        C19981l.m26525g(onCheckChanged, "onCheckChanged");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1086676159);
        if ((((c25613qMo31819i.mo31813c(z10) ? 32 : 16) | i10 | (c25613qMo31819i.mo31797C(onCheckChanged) ? 256 : 128)) & C13449BR.forceLyricsButtonEnabled) == 146 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            Context context = (Context) c25613qMo31819i.mo31835y(AndroidCompositionLocals_androidKt.f30409b);
            C19960B c19960b = new C19960B();
            c19960b.f64583a = z10;
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            float f10 = 20;
            InterfaceC4280i interfaceC4280iM4801c = C2980U.m4801c(C24281v.m30493b(C2949E.m4782a(1, C7017y.f23608e, C5589f1.m8203n(aVar, f10).mo6436d1(new C5625r1()), C8365h.f29043a), false, new C6628L(c19960b, 4, context)), false, null, null, new C11192b(c19960b, 3, onCheckChanged), 15);
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM4801c, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(interfaceC20508a0M8225d, InterfaceC21000g.a.f68445f, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613qMo31819i);
            C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            C23984R1.m30322c(C23401f.m29694b(R.drawable.playlist_editing_anthem_track_check, c25613qMo31819i, 54), null, C5033b.m7328d(C5589f1.m8203n(aVar, f10), c19960b.f64583a ? 1.0f : 0.0f), ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36202l, c25613qMo31819i, 48, 0);
            c25613qMo31819i.m31917Y(true);
            C0953M.m1662c(C5589f1.m8208s(aVar, 10), c25613qMo31819i);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(i10, onCheckChanged, z10) { // from class: w7.J

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ boolean f82204a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ InterfaceC21233l f82205b;

                {
                    this.f82204a = z10;
                    this.f82205b = onCheckChanged;
                }

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(7);
                    C24342W.m30541a(this.f82204a, this.f82205b, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    @SuppressLint({"UnrememberedMutableState"})
    /* JADX INFO: renamed from: b */
    public static final void m30542b(final MediaEntity mediaEntity, final C21867k c21867k, final C21866j c21866j, final int i10, final int i11, final boolean z10, final InterfaceC21222a interfaceC21222a, final InterfaceC21233l interfaceC21233l, final boolean z11, final C1852h c1852h, InterfaceC25604n interfaceC25604n, final int i12) {
        int i13;
        InterfaceC21222a interfaceC21222a2;
        C1852h c1852h2;
        C25613q c25613q;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-511526598);
        if ((i12 & 6) == 0) {
            i13 = (c25613qMo31819i.mo31797C(mediaEntity) ? 4 : 2) | i12;
        } else {
            i13 = i12;
        }
        if ((i12 & 48) == 0) {
            i13 |= c25613qMo31819i.mo31797C(c21867k) ? 32 : 16;
        }
        if ((i12 & C13449BR.showDescription) == 0) {
            i13 |= c25613qMo31819i.mo31797C(c21866j) ? 256 : 128;
        }
        if ((i12 & 3072) == 0) {
            i13 |= c25613qMo31819i.mo31815e(i10) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((196608 & i12) == 0) {
            i13 |= c25613qMo31819i.mo31813c(z10) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i12) == 0) {
            interfaceC21222a2 = interfaceC21222a;
            i13 |= c25613qMo31819i.mo31797C(interfaceC21222a2) ? 1048576 : 524288;
        } else {
            interfaceC21222a2 = interfaceC21222a;
        }
        if ((12582912 & i12) == 0) {
            i13 |= c25613qMo31819i.mo31797C(interfaceC21233l) ? 8388608 : 4194304;
        }
        if ((100663296 & i12) == 0) {
            i13 |= c25613qMo31819i.mo31813c(z11) ? 67108864 : 33554432;
        }
        if ((805306368 & i12) == 0) {
            c1852h2 = c1852h;
            i13 |= c25613qMo31819i.mo31797C(c1852h2) ? 536870912 : 268435456;
        } else {
            c1852h2 = c1852h;
        }
        if ((306775187 & i13) == 306775186 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            c25613q = c25613qMo31819i;
        } else {
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            ItemKt.Dsl.Companion companion = ItemKt.Dsl.INSTANCE;
            Item.Builder builderNewBuilder = Item.newBuilder();
            C19981l.m26524f(builderNewBuilder, "newBuilder(...)");
            ItemKt.Dsl dsl_create = companion._create(builderNewBuilder);
            c25613qMo31819i.mo31810P(138043066);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (objMo31795A == c26305a) {
                objMo31795A = new C6219A();
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            C6219A c6219a = (C6219A) objMo31795A;
            Object objM3855d = C2448C.m3855d(138048356, c25613qMo31819i, false);
            if (objM3855d == c26305a) {
                objM3855d = C2505j.m3997c(c25613qMo31819i);
            }
            InterfaceC4709k interfaceC4709k = (InterfaceC4709k) objM3855d;
            c25613qMo31819i.m31917Y(false);
            long j10 = ((C7017y) interfaceC21222a2.invoke()).f23614a;
            c25613qMo31819i.mo31810P(138050969);
            boolean zMo31816f = c25613qMo31819i.mo31816f(j10) | ((458752 & i13) == 131072);
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (zMo31816f || objMo31795A2 == c26305a) {
                C7017y c7017y = new C7017y(z10 ? ((C7017y) interfaceC21222a.invoke()).f23614a : C7017y.f23611h);
                c25613qMo31819i.mo31830t(c7017y);
                objMo31795A2 = c7017y;
            }
            long j11 = ((C7017y) objMo31795A2).f23614a;
            c25613qMo31819i.m31917Y(false);
            InterfaceC25516D1 interfaceC25516D1M3012a = C1780W0.m3012a(j11, C2128m.m3509f(100, 0, C2047D.f6662d, 2), c25613qMo31819i);
            c25613qMo31819i.mo31810P(138063538);
            Object objMo31795A3 = c25613qMo31819i.mo31795A();
            if (objMo31795A3 == c26305a) {
                objMo31795A3 = new C25506A0(0);
                c25613qMo31819i.mo31830t(objMo31795A3);
            }
            InterfaceC25617r0 interfaceC25617r0 = (InterfaceC25617r0) objMo31795A3;
            c25613qMo31819i.m31917Y(false);
            Context context = (Context) c25613qMo31819i.mo31835y(AndroidCompositionLocals_androidKt.f30409b);
            StringBuilder sb2 = new StringBuilder();
            String title = mediaEntity.getTitle();
            if (title == null) {
                title = "";
            }
            sb2.append(title);
            sb2.append(", ");
            String subtitle = mediaEntity.getSubtitle();
            sb2.append(subtitle != null ? subtitle : "");
            sb2.append(". ");
            sb2.append(context.getString(R.string.acccessibility_track_position, Integer.valueOf(i10 + 1)));
            String string = sb2.toString();
            float f10 = 80;
            int i14 = c21867k.f71224g;
            long j12 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36204n;
            C1852h c1852h3 = C24350c.f82299a;
            c25613qMo31819i.mo31810P(138094056);
            int i15 = i13 & 7168;
            int i16 = i13;
            boolean zMo31797C = (i15 == 2048) | c25613qMo31819i.mo31797C(c21867k);
            Object objMo31795A4 = c25613qMo31819i.mo31795A();
            if (zMo31797C || objMo31795A4 == c26305a) {
                objMo31795A4 = new InterfaceC21222a() { // from class: w7.L
                    @Override // p803oi.InterfaceC21222a
                    public final Object invoke() {
                        C21867k c21867k2 = c21867k;
                        c21867k2.f71220c.invoke(Integer.valueOf(i10), Boolean.TRUE);
                        c21867k2.f71225h.invoke(-1);
                        return Unit.f64582a;
                    }
                };
                c25613qMo31819i.mo31830t(objMo31795A4);
            }
            c25613qMo31819i.m31917Y(false);
            List listM568l = C0354c.m568l(new C6099m4(c1852h3, (InterfaceC21222a) objMo31795A4, j12, f10));
            long jM29690a = C23396a.m29690a(c25613qMo31819i, R.color.swipe_selector_delete);
            C1852h c1852h4 = C24350c.f82300b;
            c25613qMo31819i.mo31810P(138120805);
            boolean zMo31797C2 = c25613qMo31819i.mo31797C(c21867k) | (i15 == 2048);
            Object objMo31795A5 = c25613qMo31819i.mo31795A();
            if (zMo31797C2 || objMo31795A5 == c26305a) {
                objMo31795A5 = new InterfaceC21222a() { // from class: w7.M
                    @Override // p803oi.InterfaceC21222a
                    public final Object invoke() {
                        C21867k c21867k2 = c21867k;
                        c21867k2.f71225h.invoke(-1);
                        c21867k2.f71221d.invoke(Integer.valueOf(i10));
                        return Unit.f64582a;
                    }
                };
                c25613qMo31819i.mo31830t(objMo31795A5);
            }
            c25613qMo31819i.m31917Y(false);
            List listM568l2 = C0354c.m568l(new C6099m4(c1852h4, (InterfaceC21222a) objMo31795A5, jM29690a, f10));
            c25613qMo31819i.mo31810P(138084045);
            boolean zMo31797C3 = c25613qMo31819i.mo31797C(c21867k);
            Object objMo31795A6 = c25613qMo31819i.mo31795A();
            if (zMo31797C3 || objMo31795A6 == c26305a) {
                objMo31795A6 = new C6081k0(c21867k, 8);
                c25613qMo31819i.mo31830t(objMo31795A6);
            }
            c25613qMo31819i.m31917Y(false);
            c25613q = c25613qMo31819i;
            C5834B4.m8313a(i10, z11, f10, listM568l, listM568l2, i14, (InterfaceC21233l) objMo31795A6, null, C1853i.m3073c(-1155255880, true, new C24339T(c6219a, interfaceC4709k, string, c21867k, i10, context, interfaceC21233l, z10, interfaceC25516D1M3012a, mediaEntity, c21866j, c1852h2, interfaceC25617r0), c25613qMo31819i), c25613q, ((i16 >> 9) & 14) | 100663680 | ((i16 >> 21) & 112));
            dsl_create._build();
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: w7.N
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i12 | 1);
                    MediaEntity mediaEntity2 = mediaEntity;
                    C21867k c21867k2 = c21867k;
                    C1852h c1852h5 = c1852h;
                    C24342W.m30542b(mediaEntity2, c21867k2, c21866j, i10, i11, z10, interfaceC21222a, interfaceC21233l, z11, c1852h5, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m30543c(final InterfaceC6518d interfaceC6518d, final InterfaceC4280i interfaceC4280i, final C21866j playlistAudioPreviewState, final C21867k c21867k, final C0713r0 playlistVerticalDragState, final int i10, final int i11, final MediaEntity mediaEntity, final InterfaceC21222a onMoveItemStarted, final InterfaceC21222a onMoveItemEnd, final InterfaceC18030a hapticFeedback, final InterfaceC21222a firstTrackBgColor, final boolean z10, final boolean z11, final InterfaceC21233l interfaceC21233l, InterfaceC25604n interfaceC25604n, final int i12) {
        int i13;
        C21867k c21867k2;
        int i14;
        C25613q c25613q;
        C19981l.m26525g(interfaceC6518d, "<this>");
        C19981l.m26525g(playlistAudioPreviewState, "playlistAudioPreviewState");
        C19981l.m26525g(playlistVerticalDragState, "playlistVerticalDragState");
        C19981l.m26525g(onMoveItemStarted, "onMoveItemStarted");
        C19981l.m26525g(onMoveItemEnd, "onMoveItemEnd");
        C19981l.m26525g(hapticFeedback, "hapticFeedback");
        C19981l.m26525g(firstTrackBgColor, "firstTrackBgColor");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-476999644);
        if ((i12 & 6) == 0) {
            i13 = (c25613qMo31819i.mo31809O(interfaceC6518d) ? 4 : 2) | i12;
        } else {
            i13 = i12;
        }
        if ((i12 & C13449BR.showDescription) == 0) {
            i13 |= c25613qMo31819i.mo31797C(playlistAudioPreviewState) ? 256 : 128;
        }
        if ((i12 & 3072) == 0) {
            c21867k2 = c21867k;
            i13 |= c25613qMo31819i.mo31797C(c21867k2) ? 2048 : 1024;
        } else {
            c21867k2 = c21867k;
        }
        if ((i12 & 24576) == 0) {
            i13 |= c25613qMo31819i.mo31809O(playlistVerticalDragState) ? 16384 : 8192;
        }
        if ((196608 & i12) == 0) {
            i14 = i10;
            i13 |= c25613qMo31819i.mo31815e(i14) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
        } else {
            i14 = i10;
        }
        if ((i12 & 1572864) == 0) {
            i13 |= c25613qMo31819i.mo31815e(i11) ? 1048576 : 524288;
        }
        if ((i12 & 12582912) == 0) {
            i13 |= c25613qMo31819i.mo31797C(mediaEntity) ? 8388608 : 4194304;
        }
        if ((i12 & 100663296) == 0) {
            i13 |= c25613qMo31819i.mo31797C(onMoveItemStarted) ? 67108864 : 33554432;
        }
        if ((i12 & C16311C.ENCODING_PCM_32BIT) == 0) {
            i13 |= c25613qMo31819i.mo31797C(onMoveItemEnd) ? 536870912 : 268435456;
        }
        int i15 = i13;
        int i16 = (c25613qMo31819i.mo31797C(hapticFeedback) ? (char) 4 : (char) 2) | (c25613qMo31819i.mo31797C(firstTrackBgColor) ? ' ' : (char) 16) | (c25613qMo31819i.mo31813c(z10) ? 256 : 128) | (c25613qMo31819i.mo31813c(z11) ? (char) 2048 : (char) 1024) | (c25613qMo31819i.mo31797C(interfaceC21233l) ? (char) 16384 : (char) 8192);
        if ((i15 & 306783363) == 306783362 && (i16 & 9363) == 9362 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            c25613q = c25613qMo31819i;
        } else {
            Context context = (Context) c25613qMo31819i.mo31835y(AndroidCompositionLocals_androidKt.f30409b);
            Integer numValueOf = Integer.valueOf(i14);
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            C1852h c1852hM3073c = C1853i.m3073c(1187052810, true, new C24341V(mediaEntity, c21867k2, playlistAudioPreviewState, i14, i11, firstTrackBgColor, interfaceC21233l, z11, z10, onMoveItemStarted, hapticFeedback, onMoveItemEnd, context), c25613qMo31819i);
            int i17 = i15 >> 9;
            C0705n0.m1288a(interfaceC6518d, playlistVerticalDragState, numValueOf, null, false, aVar, c1852hM3073c, c25613qMo31819i, (i15 & 14) | 1769472 | (i17 & 112) | (i17 & 896));
            c25613q = c25613qMo31819i;
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: w7.K
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i12 | 1);
                    C21867k c21867k3 = c21867k;
                    MediaEntity mediaEntity2 = mediaEntity;
                    boolean z12 = z11;
                    InterfaceC21233l interfaceC21233l2 = interfaceC21233l;
                    C24342W.m30543c(interfaceC6518d, interfaceC4280i, playlistAudioPreviewState, c21867k3, playlistVerticalDragState, i10, i11, mediaEntity2, onMoveItemStarted, onMoveItemEnd, hapticFeedback, firstTrackBgColor, z10, z12, interfaceC21233l2, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }
}
