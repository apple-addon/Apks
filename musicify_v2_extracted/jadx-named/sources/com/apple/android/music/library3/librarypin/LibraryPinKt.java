package com.apple.android.music.library3.librarypin;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import androidx.compose.p555ui.input.pointer.PointerInputEventHandler;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.AbstractC9138H;
import androidx.lifecycle.InterfaceC9131C;
import androidx.lifecycle.InterfaceC9141K;
import bi.C10076o;
import bi.C10083v;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.controller.C10746b;
import com.apple.android.music.common.C11950t0;
import com.apple.android.music.common.EnumC11551N;
import com.apple.android.music.common.actionsheet.C11663e;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.library.model.LibraryState;
import com.apple.android.music.mediaapi.models.Album;
import com.apple.android.music.mediaapi.models.Artist;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Playlist;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.model.ArtworkVariantType;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.extensions.DelegatingCollectionItemView;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.player.C13606L0;
import com.apple.android.music.utils.C15582q0;
import com.apple.android.music.utils.ExtensionsKt;
import com.google.android.exoplayer2.C16311C;
import fi.EnumC18475a;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p034Bc.C0349b;
import p035Bd.C0354c;
import p048C4.C0558f;
import p064Ck.C0685d0;
import p064Ck.C0699k0;
import p064Ck.C0701l0;
import p064Ck.InterfaceC0710q;
import p089E1.C0953M;
import p112F3.C1255m;
import p118F9.C1355a;
import p149Gj.C1708A;
import p151H0.C1853i;
import p170I.C2110g;
import p183Ic.InterfaceC2361f;
import p195J3.C2533x;
import p212K.C2942A0;
import p212K.C2965M;
import p212K.C2980U;
import p228Kf.C3300f;
import p282N8.C3931c;
import p292Nj.C4060K;
import p293O.C4235n1;
import p294O0.C4276e;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4303q;
import p368Rb.C5068n;
import p377S.C5540J0;
import p377S.C5569Y0;
import p377S.C5574a1;
import p377S.C5584e;
import p377S.C5585e0;
import p377S.C5589f1;
import p377S.C5605l;
import p377S.C5641x;
import p377S.C5642x0;
import p377S.C5647z;
import p377S.InterfaceC5512A;
import p378S0.C5673w;
import p389Sb.C5858F0;
import p389Sb.C5925O4;
import p397T.C6218a;
import p419U0.C6546f;
import p438V0.C6981a0;
import p438V0.C7010r;
import p438V0.InterfaceC6991f0;
import p457W.C7340n;
import p457W.C7354u;
import p466W8.EnumC7426c;
import p518Z0.AbstractC8041c;
import p539a0.C8364g;
import p539a0.C8365h;
import p568bc.C9916a;
import p568bc.C9921f;
import p568bc.C9922g;
import p568bc.C9927l;
import p581cb.C10182H0;
import p683i1.C19051M;
import p683i1.InterfaceC19043E;
import p689i7.C19120e;
import p709j7.EnumC19326a;
import p757m1.InterfaceC20508a0;
import p757m1.InterfaceC20527k;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p824q3.C21845c;
import p888u1.C23398c;
import p888u1.C23401f;
import p920w0.C23955N;
import p920w0.C23962O;
import p920w0.C23995S5;
import p920w0.C23996T;
import p921w1.C24281v;
import p984z0.C25519E1;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25516D1;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;
import p985z1.C25665X;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class LibraryPinKt {

    /* JADX INFO: renamed from: com.apple.android.music.library3.librarypin.LibraryPinKt$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12998a implements InterfaceC21238q<InterfaceC5512A, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ MediaEntity f45892a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ boolean f45893b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ long f45894c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ InterfaceC25623t0<String> f45895d;

        public C12998a(String str, String str2, MediaEntity mediaEntity, boolean z10, long j10, InterfaceC25623t0<String> interfaceC25623t0) {
            this.f45892a = mediaEntity;
            this.f45893b = z10;
            this.f45894c = j10;
            this.f45895d = interfaceC25623t0;
        }

        @Override // p803oi.InterfaceC21238q
        public final Unit invoke(InterfaceC5512A interfaceC5512A, InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC6991f0 interfaceC6991f0;
            InterfaceC20527k interfaceC20527k;
            InterfaceC5512A Card = interfaceC5512A;
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            int iIntValue = num.intValue();
            C19981l.m26525g(Card, "$this$Card");
            if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
                InterfaceC4280i interfaceC4280iM8192c = C5589f1.m8192c(C5589f1.m8194e(aVar, 1.0f), 1.0f);
                InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14524e, false);
                int iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
                InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
                InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8192c, interfaceC25604n2);
                InterfaceC21000g.f68439I.getClass();
                C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
                if (interfaceC25604n2.mo31821k() == null) {
                    C4060K.m6155g();
                    throw null;
                }
                interfaceC25604n2.mo31801G();
                if (interfaceC25604n2.mo31817g()) {
                    interfaceC25604n2.mo31802H(aVar2);
                } else {
                    interfaceC25604n2.mo31828r();
                }
                C25528H1.m31692c(interfaceC20508a0M8225d, InterfaceC21000g.a.f68445f, interfaceC25604n2);
                C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n2);
                C25528H1.m31690a(interfaceC25604n2, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
                C25528H1.m31691b(interfaceC25604n2, InterfaceC21000g.a.f68447h);
                C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n2);
                MediaEntity mediaEntity = this.f45892a;
                mediaEntity.getImageAspectRatio();
                ColorDrawable colorDrawable = new ColorDrawable(C1255m.m2187L(((C9916a) interfaceC25604n2.mo31835y(C5068n.f17225d)).f36184X));
                InterfaceC4280i interfaceC4280iM8136a = C5540J0.m8136a(aVar, mediaEntity.getImageAspectRatio(), false);
                interfaceC25604n2.mo31810P(41153867);
                int contentType = mediaEntity.getContentType();
                if (contentType != 2) {
                    interfaceC6991f0 = contentType != 6 ? ((C9921f) interfaceC25604n2.mo31835y(C5068n.f17227f)).f36231g : C8365h.f29043a;
                } else {
                    interfaceC6991f0 = C6981a0.f23513a;
                }
                interfaceC25604n2.mo31804J();
                InterfaceC4280i interfaceC4280iM5179f = C3300f.m5179f(interfaceC4280iM8136a, interfaceC6991f0);
                String strM25649a = mediaEntity.getContentType() == 2 ? EnumC19326a.BOUNDED_BOX.m25649a() : EnumC19326a.SPECIFIC_RECTANGLE.m25649a();
                InterfaceC25623t0<String> interfaceC25623t0 = this.f45895d;
                String value = interfaceC25623t0.getValue();
                if (this.f45893b) {
                    interfaceC20527k = InterfaceC20527k.a.f66633d;
                } else {
                    interfaceC20527k = mediaEntity.getContentType() == 2 ? InterfaceC20527k.a.f66630a : InterfaceC20527k.a.f66631b;
                }
                AbstractC8041c abstractC8041cM29691a = C23398c.m29691a(C15582q0.m19468c(mediaEntity), interfaceC25604n2, 0);
                C6546f c6546f = new C6546f(this.f45894c);
                interfaceC25604n2.mo31810P(-87369327);
                boolean zMo31797C = interfaceC25604n2.mo31797C(mediaEntity) | interfaceC25604n2.mo31809O(interfaceC25623t0);
                Object objMo31795A = interfaceC25604n2.mo31795A();
                if (zMo31797C || objMo31795A == InterfaceC25604n.a.f87992a) {
                    objMo31795A = new C7354u(mediaEntity, 1, interfaceC25623t0);
                    interfaceC25604n2.mo31830t(objMo31795A);
                }
                interfaceC25604n2.mo31804J();
                C5858F0.m8328a(interfaceC4280iM5179f, 0.0f, value, strM25649a, null, interfaceC20527k, colorDrawable, null, 3, null, abstractC8041cM29691a, c6546f, (InterfaceC21233l) objMo31795A, interfaceC25604n2, 0, 8, 658);
                interfaceC25604n2.mo31831u();
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library3.librarypin.LibraryPinKt$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12999b {
    }

    /* JADX INFO: renamed from: com.apple.android.music.library3.librarypin.LibraryPinKt$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13000c implements PointerInputEventHandler {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC21222a<Unit> f45896a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC21222a<Unit> f45897b;

        public C13000c(InterfaceC21222a<Unit> interfaceC21222a, InterfaceC21222a<Unit> interfaceC21222a2) {
            this.f45896a = interfaceC21222a;
            this.f45897b = interfaceC21222a2;
        }

        @Override // androidx.compose.p555ui.input.pointer.PointerInputEventHandler
        public final Object invoke(InterfaceC19043E interfaceC19043E, Continuation<? super Unit> continuation) {
            Object objM6399e = C4235n1.m6399e(interfaceC19043E, new C0699k0(this.f45896a, 4), null, new C0701l0(this.f45897b, 5), continuation, 5);
            return objM6399e == EnumC18475a.COROUTINE_SUSPENDED ? objM6399e : Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library3.librarypin.LibraryPinKt$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13001d {
    }

    /* JADX INFO: renamed from: com.apple.android.music.library3.librarypin.LibraryPinKt$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13002e {
    }

    /* JADX INFO: renamed from: a */
    public static final void m16711a(MediaEntity mediaEntity, InterfaceC25604n interfaceC25604n, int i10) {
        int i11;
        CollectionItemView collectionItemView;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-345339190);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31797C(mediaEntity) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i11 & 3) == 2 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            c25613qMo31819i.mo31810P(-1020992273);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a) {
                Method enclosingMethod = C12999b.class.getEnclosingMethod();
                objMo31795A = enclosingMethod != null ? enclosingMethod.getName() : null;
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            String str = (String) objMo31795A;
            c25613qMo31819i.m31917Y(false);
            EnumC11551N enumC11551N = EnumC11551N.INSTANCE;
            enumC11551N.getClass();
            String strM15825s = EnumC11551N.m15825s(mediaEntity);
            InterfaceC9131C interfaceC9131C = (InterfaceC9131C) c25613qMo31819i.mo31835y(C21845c.f71070a);
            mediaEntity.getTitle();
            mediaEntity.getId();
            mediaEntity.getPersistentId();
            LibraryAttributes libraryAttributes = mediaEntity.getLibraryAttributes();
            if (libraryAttributes != null) {
                libraryAttributes.getPinAction();
            }
            mediaEntity.getFetchableArtworkToken();
            String id2 = mediaEntity.getId();
            c25613qMo31819i.mo31810P(-1020974430);
            boolean zMo31809O = c25613qMo31819i.mo31809O(id2);
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (zMo31809O || objMo31795A2 == c26305a) {
                objMo31795A2 = C0558f.m1093h(strM15825s);
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            InterfaceC25623t0 interfaceC25623t0 = (InterfaceC25623t0) objMo31795A2;
            c25613qMo31819i.m31917Y(false);
            boolean zIsUserCreatedPlaylist = mediaEntity.isUserCreatedPlaylist();
            c25613qMo31819i.mo31810P(-1020969226);
            if ((strM15825s == null || strM15825s.length() == 0) && (collectionItemView = mediaEntity.toCollectionItemView(null, false)) != null) {
                DelegatingCollectionItemView delegatingCollectionItemView = new DelegatingCollectionItemView(collectionItemView);
                Map<ArtworkVariantType, String> allArtworkTokens = mediaEntity.getAllArtworkTokens();
                ArtworkVariantType artworkVariantType = ArtworkVariantType.DEFAULT;
                if (!allArtworkTokens.containsKey(artworkVariantType)) {
                    artworkVariantType = ArtworkVariantType.PORTRAIT;
                }
                enumC11551N.m15831x(delegatingCollectionItemView, artworkVariantType);
                AbstractC9138H<String[]> liveImageUrls = delegatingCollectionItemView.getLiveImageUrls();
                c25613qMo31819i.mo31810P(-971780175);
                boolean zMo31809O2 = c25613qMo31819i.mo31809O(interfaceC25623t0);
                Object objMo31795A3 = c25613qMo31819i.mo31795A();
                if (zMo31809O2 || objMo31795A3 == c26305a) {
                    objMo31795A3 = new LibraryPinKt$sam$androidx_lifecycle_Observer$0(new C7340n(interfaceC25623t0, 7));
                    c25613qMo31819i.mo31830t(objMo31795A3);
                }
                c25613qMo31819i.m31917Y(false);
                liveImageUrls.observe(interfaceC9131C, (InterfaceC9141K) objMo31795A3);
                delegatingCollectionItemView.notifyInitialImageUrl();
            }
            c25613qMo31819i.m31917Y(false);
            int contentType = mediaEntity.getContentType();
            c25613qMo31819i.mo31810P(1551841360);
            float fM19294B = ExtensionsKt.m19294B(((Configuration) c25613qMo31819i.mo31835y(AndroidCompositionLocals_androidKt.f30408a)).screenWidthDp, c25613qMo31819i);
            c25613qMo31819i.mo31810P(-494547876);
            int i12 = (int) ((C9927l) c25613qMo31819i.mo31835y(C5068n.f17224c)).f36369a.invoke(EnumC7426c.lsm6, c25613qMo31819i, 6).f25133c;
            c25613qMo31819i.m31917Y(false);
            int i13 = (int) (fM19294B / i12);
            AtomicReference<InterfaceC2361f> atomicReference = C19120e.f61258a;
            int i14 = i13 % 50;
            if (i14 != 0) {
                i13 += 50 - i14;
            }
            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(i13)) << 32) | (((long) Float.floatToRawIntBits(contentType == 2 ? i13 / 2 : i13)) & 4294967295L);
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iM8136a = C5540J0.m8136a(InterfaceC4280i.a.f14547a, 1.0f, false);
            C25519E1 c25519e1 = C5068n.f17225d;
            C23955N c23955nM30311a = C23962O.m30311a(((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36183W, ((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36183W, c25613qMo31819i, 0, 12);
            C2965M c2965mM558b = C0354c.m558b(((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36176P, C0953M.m1665f(c25613qMo31819i, R.dimen.library_pin_item_card_border));
            c25613qMo31819i.mo31810P(-1020913292);
            C8364g c8364g = mediaEntity.getContentType() == 6 ? C8365h.f29043a : ((C9921f) c25613qMo31819i.mo31835y(C5068n.f17227f)).f36231g;
            c25613qMo31819i.m31917Y(false);
            C23996T.m30327a(interfaceC4280iM8136a, c8364g, c23955nM30311a, null, c2965mM558b, C1853i.m3073c(130601752, true, new C12998a(str, strM15825s, mediaEntity, zIsUserCreatedPlaylist, jFloatToRawIntBits, interfaceC25623t0), c25613qMo31819i), c25613qMo31819i, 196614, 8);
            c25613qMo31819i = c25613qMo31819i;
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C13016n(i10, 0, mediaEntity);
        }
    }

    /* JADX WARN: Code duplicated, block: B:135:0x030c  */
    /* JADX INFO: renamed from: b */
    public static final void m16712b(final InterfaceC0710q interfaceC0710q, final MediaEntity mediaEntity, final InterfaceC21222a<Unit> saveNewItemPositions, final InterfaceC21222a<Unit> onClickItem, final InterfaceC21222a<Unit> onLongClickItem, final boolean z10, InterfaceC21233l<? super MediaEntity, Unit> onUnpinItem, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        float f10;
        C25613q c25613q;
        C20956E.a aVar;
        int i12;
        boolean z11;
        int i13;
        final InterfaceC21233l<? super MediaEntity, Unit> interfaceC21233l;
        long j10;
        LibraryAttributes libraryAttributes;
        C19981l.m26525g(interfaceC0710q, "<this>");
        C19981l.m26525g(saveNewItemPositions, "saveNewItemPositions");
        C19981l.m26525g(onClickItem, "onClickItem");
        C19981l.m26525g(onLongClickItem, "onLongClickItem");
        C19981l.m26525g(onUnpinItem, "onUnpinItem");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(107201593);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31809O(interfaceC0710q) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31797C(mediaEntity) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31797C(saveNewItemPositions) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c25613qMo31819i.mo31797C(onClickItem) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c25613qMo31819i.mo31797C(onLongClickItem) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i10) == 0) {
            i11 |= c25613qMo31819i.mo31813c(z10) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i10) == 0) {
            i11 |= c25613qMo31819i.mo31797C(onUnpinItem) ? 1048576 : 524288;
        }
        if ((599187 & i11) == 599186 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            c25613q = c25613qMo31819i;
            interfaceC21233l = onUnpinItem;
        } else {
            c25613qMo31819i.mo31810P(-1550219229);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a) {
                Method enclosingMethod = C13001d.class.getEnclosingMethod();
                objMo31795A = enclosingMethod != null ? enclosingMethod.getName() : null;
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            String str = (String) objMo31795A;
            c25613qMo31819i.m31917Y(false);
            mediaEntity.getTitle();
            mediaEntity.getId();
            LibraryAttributes libraryAttributes2 = mediaEntity.getLibraryAttributes();
            if (libraryAttributes2 != null) {
                libraryAttributes2.getPinAction();
            }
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
            InterfaceC21000g.a.c cVar = InterfaceC21000g.a.f68445f;
            C25528H1.m31692c(interfaceC20508a0M8225d, cVar, c25613qMo31819i);
            InterfaceC21000g.a.e eVar = InterfaceC21000g.a.f68444e;
            C25528H1.m31692c(interfaceC25533J0M31912T, eVar, c25613qMo31819i);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC21000g.a.b bVar = InterfaceC21000g.a.f68446g;
            C25528H1.m31690a(c25613qMo31819i, numValueOf, bVar);
            InterfaceC21000g.a.C26255a c26255a = InterfaceC21000g.a.f68447h;
            C25528H1.m31691b(c25613qMo31819i, c26255a);
            InterfaceC21000g.a.d dVar = InterfaceC21000g.a.f68443d;
            C25528H1.m31692c(interfaceC4280iM6435c, dVar, c25613qMo31819i);
            if (z10) {
                float f11 = C13014l.f45942a;
                f10 = 0.87f;
            } else {
                float f12 = C13014l.f45942a;
                f10 = 1.0f;
            }
            InterfaceC25516D1 interfaceC25516D1M3487b = C2110g.m3487b(f10, null, "scale", c25613qMo31819i, 3072, 22);
            c25613q = c25613qMo31819i;
            Long persistentId = mediaEntity.getPersistentId();
            LibraryAttributes libraryAttributes3 = mediaEntity.getLibraryAttributes();
            String str2 = persistentId + "-" + (libraryAttributes3 != null ? Integer.valueOf(libraryAttributes3.getPinAction()) : null);
            c25613q.mo31810P(-1497922301);
            boolean z12 = ((57344 & i11) == 16384) | ((i11 & 7168) == 2048);
            Object objMo31795A2 = c25613q.mo31795A();
            if (z12 || objMo31795A2 == c26305a) {
                objMo31795A2 = new C13000c(onLongClickItem, onClickItem);
                c25613q.mo31830t(objMo31795A2);
            }
            c25613q.m31917Y(false);
            InterfaceC4280i interfaceC4280iM25265b = C19051M.m25265b(aVar2, str2, (PointerInputEventHandler) objMo31795A2);
            c25613q.mo31810P(-1497912491);
            Object objMo31795A3 = c25613q.mo31795A();
            if (objMo31795A3 == c26305a) {
                objMo31795A3 = new C5925O4(2);
                c25613q.mo31830t(objMo31795A3);
            }
            InterfaceC21233l interfaceC21233l2 = (InterfaceC21233l) objMo31795A3;
            c25613q.m31917Y(false);
            c25613q.mo31810P(-1497911163);
            boolean z13 = (i11 & 896) == 256;
            Object objMo31795A4 = c25613q.mo31795A();
            if (z13 || objMo31795A4 == c26305a) {
                objMo31795A4 = new C0685d0(str, saveNewItemPositions);
                c25613q.mo31830t(objMo31795A4);
            }
            c25613q.m31917Y(false);
            int i14 = i11;
            InterfaceC4280i interfaceC4280iM1291a = InterfaceC0710q.a.m1291a(interfaceC0710q, interfaceC4280iM25265b, z10, interfaceC21233l2, (InterfaceC21222a) objMo31795A4, 16);
            c25613q.mo31810P(-1497906461);
            Object objMo31795A5 = c25613q.mo31795A();
            if (objMo31795A5 == c26305a) {
                objMo31795A5 = new C0349b(2);
                c25613q.mo31830t(objMo31795A5);
            }
            c25613q.m31917Y(false);
            InterfaceC4280i interfaceC4280iM30492a = C24281v.m30492a(interfaceC4280iM1291a, (InterfaceC21233l) objMo31795A5);
            C4276e.a aVar4 = InterfaceC4274c.a.f14533n;
            float fFloatValue = ((Number) interfaceC25516D1M3487b.getValue()).floatValue();
            InterfaceC4280i interfaceC4280iM2184I = C1255m.m2184I(interfaceC4280iM30492a, fFloatValue, fFloatValue);
            C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, aVar4, c25613q, 48);
            int iHashCode2 = Long.hashCode(c25613q.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T2 = c25613q.m31912T();
            InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(interfaceC4280iM2184I, c25613q);
            c25613q.mo31801G();
            if (c25613q.f88052S) {
                aVar = aVar3;
                c25613q.mo31802H(aVar);
            } else {
                aVar = aVar3;
                c25613q.mo31828r();
            }
            C25528H1.m31692c(c5647zM8244a, cVar, c25613q);
            C25528H1.m31692c(interfaceC25533J0M31912T2, eVar, c25613q);
            C2533x.m4044f(iHashCode2, c25613q, bVar, c25613q, c26255a);
            C25528H1.m31692c(interfaceC4280iM6435c2, dVar, c25613q);
            m16711a(mediaEntity, c25613q, (i14 >> 3) & 14);
            C0953M.m1662c(C5589f1.m8194e(C5589f1.m8195f(aVar2, C0953M.m1665f(c25613q, R.dimen.library_pin_item_title_spacer)), 1.0f), c25613q);
            LibraryAttributes libraryAttributes4 = mediaEntity.getLibraryAttributes();
            Integer numValueOf2 = libraryAttributes4 != null ? Integer.valueOf(libraryAttributes4.getPinAction()) : null;
            if (numValueOf2 != null && numValueOf2.intValue() == 1) {
                i12 = R.drawable.library_pins_play;
            } else {
                i12 = (numValueOf2 != 0 && numValueOf2.intValue() == 2) ? R.drawable.library_pins_shuffle : -1;
            }
            Method enclosingMethod2 = C13019q.class.getEnclosingMethod();
            if (enclosingMethod2 != null) {
                enclosingMethod2.getName();
            }
            if (m16716f(mediaEntity)) {
                boolean zM16717g = m16717g(mediaEntity);
                mediaEntity.getTitle();
                if (zM16717g) {
                    z11 = true;
                } else {
                    z11 = (mediaEntity instanceof Artist) && (libraryAttributes = mediaEntity.getLibraryAttributes()) != null && libraryAttributes.getPinAction() == 3 && C10746b.c.m15436g(mediaEntity);
                    mediaEntity.getTitle();
                }
            } else {
                z11 = true;
            }
            C5585e0 c5585e0 = new C5585e0(aVar4);
            boolean z14 = z11;
            C5574a1 c5574a1M8172a = C5569Y0.m8172a(C5584e.f18972a, InterfaceC4274c.a.f14530k, c25613q, 48);
            int iHashCode3 = Long.hashCode(c25613q.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T3 = c25613q.m31912T();
            InterfaceC4280i interfaceC4280iM6435c3 = C4279h.m6435c(c5585e0, c25613q);
            c25613q.mo31801G();
            if (c25613q.f88052S) {
                c25613q.mo31802H(aVar);
            } else {
                c25613q.mo31828r();
            }
            C25528H1.m31692c(c5574a1M8172a, cVar, c25613q);
            C25528H1.m31692c(interfaceC25533J0M31912T3, eVar, c25613q);
            C2533x.m4044f(iHashCode3, c25613q, bVar, c25613q, c26255a);
            C25528H1.m31692c(interfaceC4280iM6435c3, dVar, c25613q);
            c25613q.mo31810P(943053426);
            if (i12 != -1) {
                i13 = 6;
                C2942A0.m4780b(C23401f.m29694b(i12, c25613q, 6), "", C5589f1.m8212w(aVar2, null, 3), new C7010r(((C9916a) c25613q.mo31835y(C5068n.f17225d)).f36189b, 5), c25613q, 3504, 48);
                c25613q = c25613q;
            } else {
                i13 = 6;
            }
            c25613q.m31917Y(false);
            String title = mediaEntity.getTitle();
            c25613q.mo31810P(943073848);
            if (title != null && !C1708A.m2860Q(title)) {
                if (1.0f <= 0.0d) {
                    C6218a.m8500a("invalid weight; must be greater than zero");
                }
                C5642x0 c5642x0 = new C5642x0(1.0f, false);
                C25665X c25665xM24823d = ((C9922g) c25613q.mo31835y(C5068n.f17226e)).f36237A.m24823d(c25613q);
                if (z14) {
                    c25613q.mo31810P(-829096917);
                    j10 = ((C9916a) c25613q.mo31835y(C5068n.f17225d)).f36216z;
                    c25613q.m31917Y(false);
                } else {
                    c25613q.mo31810P(-829002522);
                    j10 = ((C9916a) c25613q.mo31835y(C5068n.f17225d)).f36189b;
                    c25613q.m31917Y(false);
                }
                C25613q c25613q2 = c25613q;
                C23995S5.m30325b(title, c5642x0, j10, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, c25665xM24823d, c25613q2, 0, 24960, 110584);
                c25613q = c25613q2;
            }
            c25613q.m31917Y(false);
            c25613q.m31917Y(true);
            c25613q.m31917Y(true);
            c25613q.mo31810P(-1497841616);
            if (z10) {
                AbstractC8041c abstractC8041cM29691a = C23398c.m29691a(R.drawable.library_pin_edit_mode_minus, c25613q, i13);
                String strM6520s = C4303q.m6520s(c25613q, R.string.ax_close_button);
                InterfaceC4280i interfaceC4280iM8203n = C5589f1.m8203n(aVar2, C13014l.f45942a);
                C8364g c8364g = C8365h.f29043a;
                InterfaceC4280i interfaceC4280iM5179f = C3300f.m5179f(interfaceC4280iM8203n, c8364g);
                c25613q.mo31810P(-1497830936);
                boolean zMo31797C = ((i14 & 3670016) == 1048576) | c25613q.mo31797C(mediaEntity);
                Object objMo31795A6 = c25613q.mo31795A();
                if (zMo31797C || objMo31795A6 == c26305a) {
                    interfaceC21233l = onUnpinItem;
                    objMo31795A6 = new C10182H0(mediaEntity, interfaceC21233l);
                    c25613q.mo31830t(objMo31795A6);
                } else {
                    interfaceC21233l = onUnpinItem;
                }
                c25613q.m31917Y(false);
                C25613q c25613q3 = c25613q;
                C2942A0.m4779a(abstractC8041cM29691a, strM6520s, C5673w.m8268a(C2980U.m4801c(interfaceC4280iM5179f, false, null, null, (InterfaceC21222a) objMo31795A6, 15), C0953M.m1665f(c25613q, R.dimen.library_pin_item_remove_icon_elevation), c8364g, false, 0L, 28), null, null, 0.0f, null, c25613q3, 8, 120);
                c25613q = c25613q3;
            } else {
                interfaceC21233l = onUnpinItem;
            }
            c25613q.m31917Y(false);
            c25613q.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.android.music.library3.librarypin.m
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    LibraryPinKt.m16712b(interfaceC0710q, mediaEntity, saveNewItemPositions, onClickItem, onLongClickItem, z10, interfaceC21233l, (InterfaceC25604n) obj, C13017o.m16738m(i10 | 1));
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: c */
    public static final C1355a m16713c(LibraryState libraryState) {
        boolean z10 = libraryState == LibraryState.DOWNLOADED_MUSIC;
        C1355a.b bVar = new C1355a.b();
        bVar.f4125a = z10;
        bVar.f4129e = true;
        return new C1355a(bVar);
    }

    /* JADX INFO: renamed from: d */
    public static final void m16714d(MediaEntity mediaEntity, C11950t0 c11950t0, Context context, int i10, List pins) {
        Album album;
        LibraryAttributes libraryAttributes;
        C19981l.m26525g(pins, "pins");
        CollectionItemView collectionItemView$default = MediaEntity.toCollectionItemView$default(mediaEntity, null, 1, null);
        if ((collectionItemView$default != null ? collectionItemView$default.getCollectionId() : null) == null) {
            album = null;
        } else {
            album = new Album();
            album.setId(collectionItemView$default.getCollectionId());
            Attributes attributes = album.getAttributes();
            if (attributes != null) {
                attributes.setUrl(collectionItemView$default.getUrl());
            }
            LibraryAttributes libraryAttributes2 = album.getLibraryAttributes();
            if (libraryAttributes2 != null) {
                libraryAttributes2.setInMyLibrary(collectionItemView$default.isInLibrary());
            }
            if (collectionItemView$default.isInLibrary() && (libraryAttributes = album.getLibraryAttributes()) != null) {
                libraryAttributes.setPersistentId(collectionItemView$default.getCollectionPersistentId());
            }
        }
        View view = new View(context);
        if (album != null) {
            mediaEntity.getId();
            if (c11950t0 != null) {
                c11950t0.f42886M = mediaEntity.getId();
            }
            if (c11950t0 != null) {
                c11950t0.m16077a0(MediaEntity.toCollectionItemView$default(album, null, 1, null), view, i10, null);
            }
        } else if (c11950t0 != null) {
            c11950t0.m16077a0(MediaEntity.toCollectionItemView$default(mediaEntity, null, 1, null), view, i10, null);
        }
        EnumC13331b.m16922u(context, ClickEvent.ClickTargetType.pin, album != null ? ClickEvent.ClickActionType.NAVIGATE : ClickEvent.ClickActionType.PLAY, mediaEntity.getId(), null, m16715e(mediaEntity, i10, pins), C11663e.m15923x0(mediaEntity.getContentType()), null, EnumC13331b.ACTION_CONTEXT_CONTEXTUAL_ACTION);
    }

    /* JADX INFO: renamed from: e */
    public static final ArrayList m16715e(MediaEntity item, int i10, List originalList) {
        C19981l.m26525g(item, "item");
        C19981l.m26525g(originalList, "originalList");
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        map.put("id", item.getId());
        map.put("locationType", "pin");
        map.put("locationPosition", Integer.valueOf(i10));
        map.put("name", item.getTitle());
        C3931c.c cVar = C3931c.Companion;
        int contentType = item.getContentType();
        cVar.getClass();
        map.put("kind", C3931c.c.m6024a(contentType));
        arrayList.add(map);
        ArrayList arrayListM14428O0 = C10083v.m14428O0(originalList);
        arrayListM14428O0.remove(item);
        int i11 = 0;
        for (Object obj : arrayListM14428O0) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                C10076o.m14396z();
                throw null;
            }
            MediaEntity mediaEntity = (MediaEntity) obj;
            HashMap map2 = new HashMap();
            map2.put("id", mediaEntity.getId());
            map2.put("locationType", "pin");
            map2.put("locationPosition", Integer.valueOf(i12));
            map2.put("name", item.getTitle());
            C3931c.c cVar2 = C3931c.Companion;
            int contentType2 = mediaEntity.getContentType();
            cVar2.getClass();
            map2.put("kind", C3931c.c.m6024a(contentType2));
            arrayList.add(map2);
            i11 = i12;
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m16716f(MediaEntity mediaEntity) {
        int contentType = mediaEntity.getContentType();
        return contentType == 3 || contentType == 4 || contentType == 5 || contentType == 6;
    }

    /* JADX INFO: renamed from: g */
    public static final boolean m16717g(MediaEntity mediaEntity) {
        Method enclosingMethod = C13002e.class.getEnclosingMethod();
        if (enclosingMethod != null) {
            enclosingMethod.getName();
        }
        if (mediaEntity instanceof Artist) {
            Artist artist = (Artist) mediaEntity;
            artist.getTitle();
            artist.getId();
            artist.getLibraryItemCount();
            return artist.getLibraryItemCount() > 0;
        }
        if (mediaEntity instanceof Playlist) {
            Playlist playlist = (Playlist) mediaEntity;
            playlist.getTitle();
            playlist.getId();
            playlist.getItemCount();
            return playlist.getItemCount() > 0;
        }
        if (mediaEntity instanceof Album) {
            Album album = (Album) mediaEntity;
            album.getTitle();
            album.getId();
            album.getLibraryItemCount();
            if (album.getLibraryItemCount() > 0) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: h */
    public static final void m16718h(CollectionItemView collectionItemView, boolean z10, Context context, LibraryState libraryState) {
        C19981l.m26525g(context, "context");
        C1355a.b bVar = new C1355a.b();
        bVar.f4129e = true;
        long persistentId = collectionItemView != null ? collectionItemView.getPersistentId() : 0L;
        bVar.f4126b = 6;
        bVar.f4128d = persistentId;
        bVar.f4125a = libraryState == LibraryState.DOWNLOADED_MUSIC;
        bVar.f4131g = false;
        bVar.f4127c = 0;
        C1355a c1355a = new C1355a(bVar);
        if (z10) {
            float f10 = C13014l.f45942a;
            C13606L0.m17217L(c1355a, context, "library / pins");
        } else {
            float f11 = C13014l.f45942a;
            C13606L0.m17251z(c1355a, context, "library / pins");
        }
    }
}
