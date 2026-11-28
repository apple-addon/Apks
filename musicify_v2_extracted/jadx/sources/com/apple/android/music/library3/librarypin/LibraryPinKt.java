package com.apple.android.music.library3.librarypin;

import Ck.InterfaceC1032q;
import Ck.d0;
import Ck.k0;
import Ck.l0;
import I.C1239g;
import J3.C1366x;
import K.A0;
import K.M;
import K.U;
import Nj.K;
import O.n1;
import S.A;
import S.C2047a1;
import S.C2057e;
import S.C2058e0;
import S.C2062f1;
import S.C2076l;
import S.C2099x;
import S.C2100x0;
import S.C2103z;
import S.Y0;
import S0.w;
import Sb.F0;
import Sb.O4;
import V0.a0;
import V0.f0;
import V0.r;
import W.C2655n;
import W.C2661u;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.C;
import androidx.lifecycle.H;
import com.apple.android.music.R;
import com.apple.android.music.common.C3492t0;
import com.apple.android.music.common.N;
import com.apple.android.music.common.actionsheet.C3413e;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.library.model.LibraryState;
import com.apple.android.music.mediaapi.models.Album;
import com.apple.android.music.mediaapi.models.Artist;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Playlist;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.apple.android.music.model.ArtworkVariantType;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.extensions.DelegatingCollectionItemView;
import com.apple.android.music.playback.BR;
import com.apple.android.music.player.L0;
import com.apple.android.music.utils.C4170q0;
import com.apple.android.music.utils.ExtensionsKt;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p057cb.H0;
import p252m1.InterfaceC5434a0;
import p252m1.InterfaceC5453k;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p446w0.O;
import p446w0.S5;
import p446w0.T;
import p447w1.v;
import p506z0.C6994q;
import p506z0.D1;
import p506z0.E1;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.J0;
import p506z0.S0;
import p507z1.X;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class LibraryPinKt {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.q<A, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ MediaEntity f44661a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f44662b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ long f44663c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0<String> f44664d;

        public a(String str, String str2, MediaEntity mediaEntity, boolean z10, long j10, InterfaceC7000t0<String> interfaceC7000t0) {
            this.f44661a = mediaEntity;
            this.f44662b = z10;
            this.f44663c = j10;
            this.f44664d = interfaceC7000t0;
        }

        @Override // p308oi.q
        public final Unit invoke(A a10, InterfaceC6988n interfaceC6988n, Integer num) {
            f0 f0Var;
            InterfaceC5453k interfaceC5453k;
            A Card = a10;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num.intValue();
            kotlin.jvm.internal.l.g(Card, "$this$Card");
            if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                O0.i.a aVar = O0.i.a.f14365a;
                O0.i iVarC = C2062f1.c(C2062f1.e(aVar, 1.0f), 1.0f);
                InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14343e, false);
                int iHashCode = Long.hashCode(interfaceC6988n2.m());
                J0 j0Q = interfaceC6988n2.q();
                O0.i iVarC2 = O0.h.c(iVarC, interfaceC6988n2);
                InterfaceC5563g.f66765I.getClass();
                E.a aVar2 = InterfaceC5563g.a.f66767b;
                if (interfaceC6988n2.k() == null) {
                    K.g();
                    throw null;
                }
                interfaceC6988n2.G();
                if (interfaceC6988n2.g()) {
                    interfaceC6988n2.H(aVar2);
                } else {
                    interfaceC6988n2.r();
                }
                H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, interfaceC6988n2);
                H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n2);
                H1.a(interfaceC6988n2, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
                H1.b(interfaceC6988n2, InterfaceC5563g.a.f66773h);
                H1.c(iVarC2, InterfaceC5563g.a.f66769d, interfaceC6988n2);
                MediaEntity mediaEntity = this.f44661a;
                mediaEntity.getImageAspectRatio();
                ColorDrawable colorDrawable = new ColorDrawable(F3.m.L(((p036bc.a) interfaceC6988n2.y(Rb.n.f17009d)).f35637X));
                O0.i iVarA = S.J0.a(aVar, mediaEntity.getImageAspectRatio(), false);
                interfaceC6988n2.P(41153867);
                int contentType = mediaEntity.getContentType();
                if (contentType != 2) {
                    f0Var = contentType != 6 ? ((p036bc.f) interfaceC6988n2.y(Rb.n.f17011f)).f35682g : p003a0.h.f28635a;
                } else {
                    f0Var = a0.f23213a;
                }
                interfaceC6988n2.J();
                O0.i iVarF = Kf.f.f(iVarA, f0Var);
                String strA = mediaEntity.getContentType() == 2 ? p199j7.a.BOUNDED_BOX.a() : p199j7.a.SPECIFIC_RECTANGLE.a();
                InterfaceC7000t0<String> interfaceC7000t0 = this.f44664d;
                String value = interfaceC7000t0.getValue();
                if (this.f44662b) {
                    interfaceC5453k = InterfaceC5453k.a.f64982d;
                } else {
                    interfaceC5453k = mediaEntity.getContentType() == 2 ? InterfaceC5453k.a.f64979a : InterfaceC5453k.a.f64980b;
                }
                Z0.c cVarA = p411u1.c.a(C4170q0.c(mediaEntity), interfaceC6988n2, 0);
                U0.f fVar = new U0.f(this.f44663c);
                interfaceC6988n2.P(-87369327);
                boolean zC = interfaceC6988n2.C(mediaEntity) | interfaceC6988n2.O(interfaceC7000t0);
                Object objA = interfaceC6988n2.A();
                if (zC || objA == InterfaceC6988n.a.f86081a) {
                    objA = new C2661u(mediaEntity, 1, interfaceC7000t0);
                    interfaceC6988n2.t(objA);
                }
                interfaceC6988n2.J();
                F0.a(iVarF, 0.0f, value, strA, null, interfaceC5453k, colorDrawable, null, 3, null, cVarA, fVar, (p308oi.l) objA, interfaceC6988n2, 0, 8, 658);
                interfaceC6988n2.u();
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements PointerInputEventHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p308oi.a<Unit> f44665a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p308oi.a<Unit> f44666b;

        public c(p308oi.a<Unit> aVar, p308oi.a<Unit> aVar2) {
            this.f44665a = aVar;
            this.f44666b = aVar2;
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(p173i1.E e10, Continuation<? super Unit> continuation) {
            Object objE = n1.e(e10, new k0(this.f44665a, 4), null, new l0(this.f44666b, 5), continuation, 5);
            return objE == p129fi.a.COROUTINE_SUSPENDED ? objE : Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e {
    }

    public static final void a(MediaEntity mediaEntity, InterfaceC6988n interfaceC6988n, int i10) {
        int i11;
        CollectionItemView collectionItemView;
        C6994q c6994qI = interfaceC6988n.i(-345339190);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.C(mediaEntity) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i11 & 3) == 2 && c6994qI.j()) {
            c6994qI.I();
        } else {
            c6994qI.P(-1020992273);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                Method enclosingMethod = b.class.getEnclosingMethod();
                objA = enclosingMethod != null ? enclosingMethod.getName() : null;
                c6994qI.t(objA);
            }
            String str = (String) objA;
            c6994qI.Y(false);
            N n10 = N.INSTANCE;
            n10.getClass();
            String strS = N.s(mediaEntity);
            C c10 = (C) c6994qI.y(p333q3.c.f69365a);
            mediaEntity.getTitle();
            mediaEntity.getId();
            mediaEntity.getPersistentId();
            LibraryAttributes libraryAttributes = mediaEntity.getLibraryAttributes();
            if (libraryAttributes != null) {
                libraryAttributes.getPinAction();
            }
            mediaEntity.getFetchableArtworkToken();
            String id2 = mediaEntity.getId();
            c6994qI.P(-1020974430);
            boolean zO = c6994qI.O(id2);
            Object objA2 = c6994qI.A();
            if (zO || objA2 == c0912a) {
                objA2 = C4.f.h(strS);
                c6994qI.t(objA2);
            }
            InterfaceC7000t0 interfaceC7000t0 = (InterfaceC7000t0) objA2;
            c6994qI.Y(false);
            boolean zIsUserCreatedPlaylist = mediaEntity.isUserCreatedPlaylist();
            c6994qI.P(-1020969226);
            if ((strS == null || strS.length() == 0) && (collectionItemView = mediaEntity.toCollectionItemView(null, false)) != null) {
                DelegatingCollectionItemView delegatingCollectionItemView = new DelegatingCollectionItemView(collectionItemView);
                Map<ArtworkVariantType, String> allArtworkTokens = mediaEntity.getAllArtworkTokens();
                ArtworkVariantType artworkVariantType = ArtworkVariantType.DEFAULT;
                if (!allArtworkTokens.containsKey(artworkVariantType)) {
                    artworkVariantType = ArtworkVariantType.PORTRAIT;
                }
                n10.x(delegatingCollectionItemView, artworkVariantType);
                H<String[]> liveImageUrls = delegatingCollectionItemView.getLiveImageUrls();
                c6994qI.P(-971780175);
                boolean zO2 = c6994qI.O(interfaceC7000t0);
                Object objA3 = c6994qI.A();
                if (zO2 || objA3 == c0912a) {
                    objA3 = new LibraryPinKt$sam$androidx_lifecycle_Observer$0(new C2655n(interfaceC7000t0, 7));
                    c6994qI.t(objA3);
                }
                c6994qI.Y(false);
                liveImageUrls.observe(c10, (androidx.lifecycle.K) objA3);
                delegatingCollectionItemView.notifyInitialImageUrl();
            }
            c6994qI.Y(false);
            int contentType = mediaEntity.getContentType();
            c6994qI.P(1551841360);
            float fB = ExtensionsKt.B(((Configuration) c6994qI.y(AndroidCompositionLocals_androidKt.f29971a)).screenWidthDp, c6994qI);
            c6994qI.P(-494547876);
            int i12 = (int) ((p036bc.l) c6994qI.y(Rb.n.f17008c)).f35816a.invoke(W8.c.lsm6, c6994qI, 6).f24803c;
            c6994qI.Y(false);
            int i13 = (int) (fB / i12);
            AtomicReference<Ic.f> atomicReference = p179i7.e.f59690a;
            int i14 = i13 % 50;
            if (i14 != 0) {
                i13 += 50 - i14;
            }
            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(i13)) << 32) | (((long) Float.floatToRawIntBits(contentType == 2 ? i13 / 2 : i13)) & 4294967295L);
            c6994qI.Y(false);
            O0.i iVarA = S.J0.a(O0.i.a.f14365a, 1.0f, false);
            E1 e10 = Rb.n.f17009d;
            p446w0.N nA = O.a(((p036bc.a) c6994qI.y(e10)).f35636W, ((p036bc.a) c6994qI.y(e10)).f35636W, c6994qI, 0, 12);
            M mB = Bd.c.b(((p036bc.a) c6994qI.y(e10)).f35629P, E1.M.f(c6994qI, R.dimen.library_pin_item_card_border));
            c6994qI.P(-1020913292);
            p003a0.g gVar = mediaEntity.getContentType() == 6 ? p003a0.h.f28635a : ((p036bc.f) c6994qI.y(Rb.n.f17011f)).f35682g;
            c6994qI.Y(false);
            T.a(iVarA, gVar, nA, null, mB, H0.i.c(130601752, true, new a(str, strS, mediaEntity, zIsUserCreatedPlaylist, jFloatToRawIntBits, interfaceC7000t0), c6994qI), c6994qI, 196614, 8);
            c6994qI = c6994qI;
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new n(i10, 0, mediaEntity);
        }
    }

    /* JADX WARN: Code duplicated, block: B:135:0x030c  */
    public static final void b(final InterfaceC1032q interfaceC1032q, final MediaEntity mediaEntity, final p308oi.a<Unit> saveNewItemPositions, final p308oi.a<Unit> onClickItem, final p308oi.a<Unit> onLongClickItem, final boolean z10, p308oi.l<? super MediaEntity, Unit> onUnpinItem, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        float f10;
        C6994q c6994q;
        E.a aVar;
        int i12;
        boolean z11;
        int i13;
        final p308oi.l<? super MediaEntity, Unit> lVar;
        long j10;
        LibraryAttributes libraryAttributes;
        kotlin.jvm.internal.l.g(interfaceC1032q, "<this>");
        kotlin.jvm.internal.l.g(saveNewItemPositions, "saveNewItemPositions");
        kotlin.jvm.internal.l.g(onClickItem, "onClickItem");
        kotlin.jvm.internal.l.g(onLongClickItem, "onLongClickItem");
        kotlin.jvm.internal.l.g(onUnpinItem, "onUnpinItem");
        C6994q c6994qI = interfaceC6988n.i(107201593);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.O(interfaceC1032q) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.C(mediaEntity) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.C(saveNewItemPositions) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c6994qI.C(onClickItem) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c6994qI.C(onLongClickItem) ? com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK : com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i10) == 0) {
            i11 |= c6994qI.c(z10) ? 131072 : com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i10) == 0) {
            i11 |= c6994qI.C(onUnpinItem) ? 1048576 : 524288;
        }
        if ((599187 & i11) == 599186 && c6994qI.j()) {
            c6994qI.I();
            c6994q = c6994qI;
            lVar = onUnpinItem;
        } else {
            c6994qI.P(-1550219229);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                Method enclosingMethod = d.class.getEnclosingMethod();
                objA = enclosingMethod != null ? enclosingMethod.getName() : null;
                c6994qI.t(objA);
            }
            String str = (String) objA;
            c6994qI.Y(false);
            mediaEntity.getTitle();
            mediaEntity.getId();
            LibraryAttributes libraryAttributes2 = mediaEntity.getLibraryAttributes();
            if (libraryAttributes2 != null) {
                libraryAttributes2.getPinAction();
            }
            O0.i.a aVar2 = O0.i.a.f14365a;
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14339a, false);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            O0.i iVarC = O0.h.c(aVar2, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar3 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar3);
            } else {
                c6994qI.r();
            }
            InterfaceC5563g.a.c cVar = InterfaceC5563g.a.f66771f;
            H1.c(interfaceC5434a0D, cVar, c6994qI);
            InterfaceC5563g.a.e eVar = InterfaceC5563g.a.f66770e;
            H1.c(j0T, eVar, c6994qI);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
            H1.a(c6994qI, numValueOf, bVar);
            InterfaceC5563g.a.C0784a c0784a = InterfaceC5563g.a.f66773h;
            H1.b(c6994qI, c0784a);
            InterfaceC5563g.a.d dVar = InterfaceC5563g.a.f66769d;
            H1.c(iVarC, dVar, c6994qI);
            if (z10) {
                float f11 = l.f44711a;
                f10 = 0.87f;
            } else {
                float f12 = l.f44711a;
                f10 = 1.0f;
            }
            D1 d1B = C1239g.b(f10, null, "scale", c6994qI, 3072, 22);
            c6994q = c6994qI;
            Long persistentId = mediaEntity.getPersistentId();
            LibraryAttributes libraryAttributes3 = mediaEntity.getLibraryAttributes();
            String str2 = persistentId + "-" + (libraryAttributes3 != null ? Integer.valueOf(libraryAttributes3.getPinAction()) : null);
            c6994q.P(-1497922301);
            boolean z12 = ((57344 & i11) == 16384) | ((i11 & 7168) == 2048);
            Object objA2 = c6994q.A();
            if (z12 || objA2 == c0912a) {
                objA2 = new c(onLongClickItem, onClickItem);
                c6994q.t(objA2);
            }
            c6994q.Y(false);
            O0.i iVarB = p173i1.M.b(aVar2, str2, (PointerInputEventHandler) objA2);
            c6994q.P(-1497912491);
            Object objA3 = c6994q.A();
            if (objA3 == c0912a) {
                objA3 = new O4(2);
                c6994q.t(objA3);
            }
            p308oi.l lVar2 = (p308oi.l) objA3;
            c6994q.Y(false);
            c6994q.P(-1497911163);
            boolean z13 = (i11 & 896) == 256;
            Object objA4 = c6994q.A();
            if (z13 || objA4 == c0912a) {
                objA4 = new d0(str, saveNewItemPositions);
                c6994q.t(objA4);
            }
            c6994q.Y(false);
            int i14 = i11;
            O0.i iVarA = InterfaceC1032q.a.a(interfaceC1032q, iVarB, z10, lVar2, (p308oi.a) objA4, 16);
            c6994q.P(-1497906461);
            Object objA5 = c6994q.A();
            if (objA5 == c0912a) {
                objA5 = new Bc.b(2);
                c6994q.t(objA5);
            }
            c6994q.Y(false);
            O0.i iVarA2 = v.a(iVarA, (p308oi.l) objA5);
            O0.e.a aVar4 = O0.c.a.f14351n;
            float fFloatValue = ((Number) d1B.getValue()).floatValue();
            O0.i iVarI = F3.m.I(iVarA2, fFloatValue, fFloatValue);
            C2103z c2103zA = C2099x.a(C2057e.f18733c, aVar4, c6994q, 48);
            int iHashCode2 = Long.hashCode(c6994q.f86140T);
            J0 j0T2 = c6994q.T();
            O0.i iVarC2 = O0.h.c(iVarI, c6994q);
            c6994q.G();
            if (c6994q.f86139S) {
                aVar = aVar3;
                c6994q.H(aVar);
            } else {
                aVar = aVar3;
                c6994q.r();
            }
            H1.c(c2103zA, cVar, c6994q);
            H1.c(j0T2, eVar, c6994q);
            C1366x.f(iHashCode2, c6994q, bVar, c6994q, c0784a);
            H1.c(iVarC2, dVar, c6994q);
            a(mediaEntity, c6994q, (i14 >> 3) & 14);
            E1.M.c(C2062f1.e(C2062f1.f(aVar2, E1.M.f(c6994q, R.dimen.library_pin_item_title_spacer)), 1.0f), c6994q);
            LibraryAttributes libraryAttributes4 = mediaEntity.getLibraryAttributes();
            Integer numValueOf2 = libraryAttributes4 != null ? Integer.valueOf(libraryAttributes4.getPinAction()) : null;
            if (numValueOf2 != null && numValueOf2.intValue() == 1) {
                i12 = R.drawable.library_pins_play;
            } else {
                i12 = (numValueOf2 != 0 && numValueOf2.intValue() == 2) ? R.drawable.library_pins_shuffle : -1;
            }
            Method enclosingMethod2 = q.class.getEnclosingMethod();
            if (enclosingMethod2 != null) {
                enclosingMethod2.getName();
            }
            if (f(mediaEntity)) {
                boolean zG = g(mediaEntity);
                mediaEntity.getTitle();
                if (zG) {
                    z11 = true;
                } else {
                    z11 = (mediaEntity instanceof Artist) && (libraryAttributes = mediaEntity.getLibraryAttributes()) != null && libraryAttributes.getPinAction() == 3 && com.apple.android.music.collection.mediaapi.controller.b.c.g(mediaEntity);
                    mediaEntity.getTitle();
                }
            } else {
                z11 = true;
            }
            C2058e0 c2058e0 = new C2058e0(aVar4);
            boolean z14 = z11;
            C2047a1 c2047a1A = Y0.a(C2057e.f18731a, O0.c.a.f14349k, c6994q, 48);
            int iHashCode3 = Long.hashCode(c6994q.f86140T);
            J0 j0T3 = c6994q.T();
            O0.i iVarC3 = O0.h.c(c2058e0, c6994q);
            c6994q.G();
            if (c6994q.f86139S) {
                c6994q.H(aVar);
            } else {
                c6994q.r();
            }
            H1.c(c2047a1A, cVar, c6994q);
            H1.c(j0T3, eVar, c6994q);
            C1366x.f(iHashCode3, c6994q, bVar, c6994q, c0784a);
            H1.c(iVarC3, dVar, c6994q);
            c6994q.P(943053426);
            if (i12 != -1) {
                i13 = 6;
                A0.b(p411u1.f.b(i12, c6994q, 6), "", C2062f1.w(aVar2, null, 3), new r(((p036bc.a) c6994q.y(Rb.n.f17009d)).f35642b, 5), c6994q, 3504, 48);
                c6994q = c6994q;
            } else {
                i13 = 6;
            }
            c6994q.Y(false);
            String title = mediaEntity.getTitle();
            c6994q.P(943073848);
            if (title != null && !Gj.A.Q(title)) {
                if (1.0f <= 0.0d) {
                    T.a.a("invalid weight; must be greater than zero");
                }
                C2100x0 c2100x0 = new C2100x0(1.0f, false);
                X xD = ((p036bc.g) c6994q.y(Rb.n.f17010e)).f35688A.d(c6994q);
                if (z14) {
                    c6994q.P(-829096917);
                    j10 = ((p036bc.a) c6994q.y(Rb.n.f17009d)).f35667z;
                    c6994q.Y(false);
                } else {
                    c6994q.P(-829002522);
                    j10 = ((p036bc.a) c6994q.y(Rb.n.f17009d)).f35642b;
                    c6994q.Y(false);
                }
                C6994q c6994q2 = c6994q;
                S5.b(title, c2100x0, j10, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, xD, c6994q2, 0, 24960, 110584);
                c6994q = c6994q2;
            }
            c6994q.Y(false);
            c6994q.Y(true);
            c6994q.Y(true);
            c6994q.P(-1497841616);
            if (z10) {
                Z0.c cVarA = p411u1.c.a(R.drawable.library_pin_edit_mode_minus, c6994q, i13);
                String strS = O1.q.s(c6994q, R.string.ax_close_button);
                O0.i iVarN = C2062f1.n(aVar2, l.f44711a);
                p003a0.g gVar = p003a0.h.f28635a;
                O0.i iVarF = Kf.f.f(iVarN, gVar);
                c6994q.P(-1497830936);
                boolean zC = ((i14 & 3670016) == 1048576) | c6994q.C(mediaEntity);
                Object objA6 = c6994q.A();
                if (zC || objA6 == c0912a) {
                    lVar = onUnpinItem;
                    objA6 = new H0(mediaEntity, lVar);
                    c6994q.t(objA6);
                } else {
                    lVar = onUnpinItem;
                }
                c6994q.Y(false);
                C6994q c6994q3 = c6994q;
                A0.a(cVarA, strS, w.a(U.c(iVarF, false, null, null, (p308oi.a) objA6, 15), E1.M.f(c6994q, R.dimen.library_pin_item_remove_icon_elevation), gVar, false, 0L, 28), null, null, 0.0f, null, c6994q3, 8, 120);
                c6994q = c6994q3;
            } else {
                lVar = onUnpinItem;
            }
            c6994q.Y(false);
            c6994q.Y(true);
        }
        S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: com.apple.android.music.library3.librarypin.m
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    LibraryPinKt.b(interfaceC1032q, mediaEntity, saveNewItemPositions, onClickItem, onLongClickItem, z10, lVar, (InterfaceC6988n) obj, o.m(i10 | 1));
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final F9.a c(LibraryState libraryState) {
        boolean z10 = libraryState == LibraryState.DOWNLOADED_MUSIC;
        F9.a.b bVar = new F9.a.b();
        bVar.f4110a = z10;
        bVar.f4114e = true;
        return new F9.a(bVar);
    }

    public static final void d(MediaEntity mediaEntity, C3492t0 c3492t0, Context context, int i10, List pins) {
        Album album;
        LibraryAttributes libraryAttributes;
        kotlin.jvm.internal.l.g(pins, "pins");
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
            if (c3492t0 != null) {
                c3492t0.f41693M = mediaEntity.getId();
            }
            if (c3492t0 != null) {
                c3492t0.a0(MediaEntity.toCollectionItemView$default(album, null, 1, null), view, i10, null);
            }
        } else if (c3492t0 != null) {
            c3492t0.a0(MediaEntity.toCollectionItemView$default(mediaEntity, null, 1, null), view, i10, null);
        }
        com.apple.android.music.metrics.b.u(context, ClickEvent.ClickTargetType.pin, album != null ? ClickEvent.ClickActionType.NAVIGATE : ClickEvent.ClickActionType.PLAY, mediaEntity.getId(), null, e(mediaEntity, i10, pins), C3413e.x0(mediaEntity.getContentType()), null, com.apple.android.music.metrics.b.ACTION_CONTEXT_CONTEXTUAL_ACTION);
    }

    public static final ArrayList e(MediaEntity item, int i10, List originalList) {
        kotlin.jvm.internal.l.g(item, "item");
        kotlin.jvm.internal.l.g(originalList, "originalList");
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        map.put("id", item.getId());
        map.put("locationType", "pin");
        map.put("locationPosition", Integer.valueOf(i10));
        map.put("name", item.getTitle());
        N8.c.C0128c c0128c = N8.c.Companion;
        int contentType = item.getContentType();
        c0128c.getClass();
        map.put("kind", N8.c.C0128c.a(contentType));
        arrayList.add(map);
        ArrayList arrayListO0 = p042bi.v.O0(originalList);
        arrayListO0.remove(item);
        int i11 = 0;
        for (Object obj : arrayListO0) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                p042bi.o.z();
                throw null;
            }
            MediaEntity mediaEntity = (MediaEntity) obj;
            HashMap map2 = new HashMap();
            map2.put("id", mediaEntity.getId());
            map2.put("locationType", "pin");
            map2.put("locationPosition", Integer.valueOf(i12));
            map2.put("name", item.getTitle());
            N8.c.C0128c c0128c2 = N8.c.Companion;
            int contentType2 = mediaEntity.getContentType();
            c0128c2.getClass();
            map2.put("kind", N8.c.C0128c.a(contentType2));
            arrayList.add(map2);
            i11 = i12;
        }
        return arrayList;
    }

    public static final boolean f(MediaEntity mediaEntity) {
        int contentType = mediaEntity.getContentType();
        return contentType == 3 || contentType == 4 || contentType == 5 || contentType == 6;
    }

    public static final boolean g(MediaEntity mediaEntity) {
        Method enclosingMethod = e.class.getEnclosingMethod();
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

    public static final void h(CollectionItemView collectionItemView, boolean z10, Context context, LibraryState libraryState) {
        kotlin.jvm.internal.l.g(context, "context");
        F9.a.b bVar = new F9.a.b();
        bVar.f4114e = true;
        long persistentId = collectionItemView != null ? collectionItemView.getPersistentId() : 0L;
        bVar.f4111b = 6;
        bVar.f4113d = persistentId;
        bVar.f4110a = libraryState == LibraryState.DOWNLOADED_MUSIC;
        bVar.f4116g = false;
        bVar.f4112c = 0;
        F9.a aVar = new F9.a(bVar);
        if (z10) {
            float f10 = l.f44711a;
            L0.L(aVar, context, "library / pins");
        } else {
            float f11 = l.f44711a;
            L0.z(aVar, context, "library / pins");
        }
    }
}
