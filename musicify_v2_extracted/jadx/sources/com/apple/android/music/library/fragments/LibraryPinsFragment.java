package com.apple.android.music.library.fragments;

import Ck.InterfaceC1032q;
import I.A0;
import I.E0;
import I.F0;
import J3.C1366x;
import K.K0;
import Nj.C1699g;
import Nj.J0;
import Qj.InterfaceC1833h;
import Qj.k0;
import S.C2047a1;
import S.C2057e;
import S.C2062f1;
import S.C2076l;
import S.C2086q;
import S.C2099x;
import S.C2103z;
import S.O0;
import S.T0;
import S.Y0;
import Sb.C2298v;
import Sb.Z0;
import V.C2517h;
import V.InterfaceC2511b;
import V.InterfaceC2523n;
import V.InterfaceC2530v;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.fragment.app.ActivityC2871t;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.lifecycle.InterfaceC2919q;
import com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.R;
import com.apple.android.music.collection.fragment.DialogHostFragmentKt;
import com.apple.android.music.collection.mediaapi.fragment.U0;
import com.apple.android.music.commerce.fragments.C3368b;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.library.LibraryPinsViewModel;
import com.apple.android.music.library.fragments.LibraryPinsFragment.b;
import com.apple.android.music.library2.LibraryViewModel;
import com.apple.android.music.library3.librarypin.LibraryPinKt;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.medialibrary.BaseLibraryChildrenFragment;
import com.apple.android.music.medialibrary.events.AddToLibrarySuccessMLEvent;
import com.apple.android.music.medialibrary.events.RemoveFromLibrarySuccessMLEvent;
import com.apple.android.music.medialibrary.events.RemoveOfflineAvailableSuccessMLEvent;
import com.apple.android.music.medialibrary.events.SetOfflineAvailableSuccessMLEvent;
import com.apple.android.music.playback.BR;
import com.apple.android.music.utils.ExtensionsKt;
import com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver;
import com.apple.android.music.viewmodel.payloads.CommerceUIPageEventPayload;
import com.google.android.gms.internal.measurement.C4625j2;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p252m1.InterfaceC5434a0;
import p291o1.InterfaceC5563g;
import p312p1.M0;
import p506z0.C6994q;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0012²\u0006\f\u0010\u0005\u001a\u00020\u00048\nX\u008a\u0084\u0002²\u0006\f\u0010\u0007\u001a\u00020\u00068\nX\u008a\u0084\u0002²\u0006\f\u0010\b\u001a\u00020\u00068\nX\u008a\u0084\u0002²\u0006\u0012\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\nX\u008a\u0084\u0002²\u0006\f\u0010\r\u001a\u00020\f8\nX\u008a\u0084\u0002²\u0006\f\u0010\u000e\u001a\u00020\f8\nX\u008a\u0084\u0002²\u0006\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\t8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0010\u001a\u00020\f8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0011\u001a\u00020\f8\n@\nX\u008a\u008e\u0002"}, d2 = {"Lcom/apple/android/music/library/fragments/LibraryPinsFragment;", "Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;", "<init>", "()V", "Lcom/apple/android/music/library2/LibraryViewModel;", "libraryViewModel", "", "errorTitle", "errorDescription", "", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "pinItems", "", "isRefreshing", "isEditMode", "pinnedItems", "isRefreshingWorkaround", "showBottomMenu", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class LibraryPinsFragment extends BaseLibraryChildrenFragment {

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public static final /* synthetic */ int f43875Q = 0;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final androidx.lifecycle.d0 f43876H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public com.apple.android.music.commerce.fragments.Y f43877L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public J0 f43878M;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public U f43879x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public h9.a f43880y;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.r<InterfaceC1032q, Boolean, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ MediaEntity f43881a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ LibraryPinsFragment f43882b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p308oi.l<MediaEntity, Unit> f43883c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p308oi.a<Unit> f43884d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ int f43885e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0<List<MediaEntity>> f43886f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0 f43887g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ Context f43888h;

        public a(MediaEntity mediaEntity, LibraryPinsFragment libraryPinsFragment, p308oi.l lVar, p308oi.a aVar, int i10, InterfaceC7000t0 interfaceC7000t0, InterfaceC7000t0 interfaceC7000t1, Context context) {
            this.f43881a = mediaEntity;
            this.f43882b = libraryPinsFragment;
            this.f43883c = lVar;
            this.f43884d = aVar;
            this.f43885e = i10;
            this.f43886f = interfaceC7000t0;
            this.f43887g = interfaceC7000t1;
            this.f43888h = context;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p308oi.r
        public final Unit invoke(InterfaceC1032q interfaceC1032q, Boolean bool, InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC1032q ReorderableItem = interfaceC1032q;
            bool.getClass();
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num.intValue();
            kotlin.jvm.internal.l.g(ReorderableItem, "$this$ReorderableItem");
            if ((iIntValue & 6) == 0) {
                iIntValue |= interfaceC6988n2.O(ReorderableItem) ? 4 : 2;
            }
            if ((iIntValue & 131) == 130 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                MediaEntity mediaEntity = this.f43881a;
                String id2 = mediaEntity.getId();
                interfaceC6988n2.P(-899920314);
                boolean zO = interfaceC6988n2.O(id2);
                Object objA = interfaceC6988n2.A();
                InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
                if (zO || objA == c0912a) {
                    objA = C4.f.h(Boolean.FALSE);
                    interfaceC6988n2.t(objA);
                }
                InterfaceC7000t0 interfaceC7000t0 = (InterfaceC7000t0) objA;
                interfaceC6988n2.J();
                O0.i.a aVar = O0.i.a.f14365a;
                InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14339a, false);
                int iHashCode = Long.hashCode(interfaceC6988n2.m());
                p506z0.J0 j0Q = interfaceC6988n2.q();
                O0.i iVarC = O0.h.c(aVar, interfaceC6988n2);
                InterfaceC5563g.f66765I.getClass();
                o1.E.a aVar2 = InterfaceC5563g.a.f66767b;
                if (interfaceC6988n2.k() == null) {
                    Nj.K.g();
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
                H1.c(iVarC, InterfaceC5563g.a.f66769d, interfaceC6988n2);
                int i10 = LibraryPinsFragment.f43875Q;
                mediaEntity.getId();
                mediaEntity.getTitle();
                ((Boolean) interfaceC7000t0.getValue()).getClass();
                mediaEntity.getImageUrl();
                mediaEntity.getFetchableArtworkToken();
                interfaceC6988n2.P(-305627963);
                boolean zBooleanValue = ((Boolean) interfaceC7000t0.getValue()).booleanValue();
                LibraryPinsFragment libraryPinsFragment = this.f43882b;
                if (zBooleanValue) {
                    LibraryViewModel libraryViewModel = libraryPinsFragment.getLibraryViewModel();
                    U u9 = libraryPinsFragment.f43879x;
                    interfaceC6988n2.P(-305617047);
                    boolean zC = interfaceC6988n2.C(libraryPinsFragment);
                    Object objA2 = interfaceC6988n2.A();
                    if (zC || objA2 == c0912a) {
                        objA2 = new S(libraryPinsFragment);
                        interfaceC6988n2.t(objA2);
                    }
                    p308oi.a aVar3 = (p308oi.a) objA2;
                    interfaceC6988n2.J();
                    interfaceC6988n2.P(-305609364);
                    boolean zC2 = interfaceC6988n2.C(libraryPinsFragment);
                    Object objA3 = interfaceC6988n2.A();
                    if (zC2 || objA3 == c0912a) {
                        objA3 = new T(libraryPinsFragment);
                        interfaceC6988n2.t(objA3);
                    }
                    interfaceC6988n2.J();
                    libraryPinsFragment.showModalBottomSheet(com.apple.android.music.library3.librarypin.k.b(mediaEntity, libraryViewModel, u9, aVar3, this.f43883c, (p308oi.l) objA3, libraryPinsFragment, interfaceC6988n2));
                    interfaceC7000t0.setValue(Boolean.FALSE);
                }
                interfaceC6988n2.J();
                interfaceC6988n2.P(-305586012);
                boolean zC3 = interfaceC6988n2.C(libraryPinsFragment) | interfaceC6988n2.C(mediaEntity);
                int i11 = this.f43885e;
                boolean zE = zC3 | interfaceC6988n2.e(i11);
                InterfaceC7000t0<List<MediaEntity>> interfaceC7000t1 = this.f43886f;
                boolean zO2 = zE | interfaceC6988n2.O(interfaceC7000t1);
                Object objA4 = interfaceC6988n2.A();
                if (zO2 || objA4 == c0912a) {
                    objA4 = new O(libraryPinsFragment, mediaEntity, i11, interfaceC7000t1);
                    interfaceC6988n2.t(objA4);
                }
                p308oi.a aVar4 = (p308oi.a) objA4;
                interfaceC6988n2.J();
                interfaceC6988n2.P(-305571768);
                boolean zO3 = interfaceC6988n2.O(interfaceC7000t0);
                InterfaceC7000t0 interfaceC7000t2 = this.f43887g;
                boolean zO4 = zO3 | interfaceC6988n2.O(interfaceC7000t2);
                Object objA5 = interfaceC6988n2.A();
                if (zO4 || objA5 == c0912a) {
                    objA5 = new P(interfaceC7000t2, interfaceC7000t0);
                    interfaceC6988n2.t(objA5);
                }
                p308oi.a aVar5 = (p308oi.a) objA5;
                interfaceC6988n2.J();
                boolean zBooleanValue2 = ((Boolean) interfaceC7000t2.getValue()).booleanValue();
                interfaceC6988n2.P(-305561879);
                boolean zC4 = interfaceC6988n2.C(libraryPinsFragment);
                Context context = this.f43888h;
                boolean zC5 = zC4 | interfaceC6988n2.C(context);
                Object objA6 = interfaceC6988n2.A();
                if (zC5 || objA6 == c0912a) {
                    objA6 = new Q(libraryPinsFragment, context);
                    interfaceC6988n2.t(objA6);
                }
                interfaceC6988n2.J();
                LibraryPinKt.b(ReorderableItem, mediaEntity, this.f43884d, aVar4, aVar5, zBooleanValue2, (p308oi.l) objA6, interfaceC6988n2, iIntValue & 14);
                interfaceC6988n2.u();
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p308oi.q<InterfaceC2530v, InterfaceC6988n, Integer, Unit> {
        public b() {
        }

        @Override // p308oi.q
        public final Unit invoke(InterfaceC2530v interfaceC2530v, InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC2530v item = interfaceC2530v;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num.intValue();
            kotlin.jvm.internal.l.g(item, "$this$item");
            if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                int i10 = LibraryPinsFragment.f43875Q;
                LibraryPinsFragment.this.w1(interfaceC6988n2, 0);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements p308oi.l<Integer, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ M f43890a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ List f43891b;

        public d(M m10, List list) {
            this.f43890a = m10;
            this.f43891b = list;
        }

        @Override // p308oi.l
        public final Object invoke(Integer num) {
            int iIntValue = num.intValue();
            return this.f43890a.invoke(Integer.valueOf(iIntValue), this.f43891b.get(iIntValue));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e implements p308oi.l<Integer, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ List f43892a;

        public e(List list) {
            this.f43892a = list;
        }

        @Override // p308oi.l
        public final Object invoke(Integer num) {
            this.f43892a.get(num.intValue());
            return null;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f implements p308oi.r<InterfaceC2530v, Integer, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ List f43893a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Ck.c0 f43894b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ LibraryPinsFragment f43895c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p308oi.l f43896d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ p308oi.a f43897e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0 f43898f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0 f43899g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ Context f43900h;

        public f(List list, Ck.c0 c0Var, LibraryPinsFragment libraryPinsFragment, p308oi.l lVar, p308oi.a aVar, InterfaceC7000t0 interfaceC7000t0, InterfaceC7000t0 interfaceC7000t1, Context context) {
            this.f43893a = list;
            this.f43894b = c0Var;
            this.f43895c = libraryPinsFragment;
            this.f43896d = lVar;
            this.f43897e = aVar;
            this.f43898f = interfaceC7000t0;
            this.f43899g = interfaceC7000t1;
            this.f43900h = context;
        }

        @Override // p308oi.r
        public final Unit invoke(InterfaceC2530v interfaceC2530v, Integer num, InterfaceC6988n interfaceC6988n, Integer num2) {
            int i10;
            InterfaceC2530v interfaceC2530v2 = interfaceC2530v;
            int iIntValue = num.intValue();
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue2 = num2.intValue();
            if ((iIntValue2 & 6) == 0) {
                i10 = (interfaceC6988n2.O(interfaceC2530v2) ? 4 : 2) | iIntValue2;
            } else {
                i10 = iIntValue2;
            }
            if ((iIntValue2 & 48) == 0) {
                i10 |= interfaceC6988n2.e(iIntValue) ? 32 : 16;
            }
            int i11 = i10;
            if (interfaceC6988n2.s(i11 & 1, (i11 & BR.forceLyricsButtonEnabled) != 146)) {
                MediaEntity mediaEntity = (MediaEntity) this.f43893a.get(iIntValue);
                interfaceC6988n2.P(327682350);
                Ck.Y.a(interfaceC2530v2, this.f43894b, "library-pin_item-key-type:" + mediaEntity.getContentType() + "-pid:" + mediaEntity.getPersistentId(), O0.j(O0.i.a.f14365a, 0.0f, 0.0f, 0.0f, E1.M.f(interfaceC6988n2, R.dimen.grid_bottom_padding), 7), false, null, H0.i.c(55713759, true, new a(mediaEntity, this.f43895c, this.f43896d, this.f43897e, iIntValue, this.f43898f, this.f43899g, this.f43900h), interfaceC6988n2), interfaceC6988n2, (i11 & 14) | 1572864, 24);
                interfaceC6988n2.J();
            } else {
                interfaceC6988n2.I();
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.library.fragments.LibraryPinsFragment$LibraryPinItemsContent$reorderableLazyGridState$1$1", f = "LibraryPinsFragment.kt", l = {}, m = "invokeSuspend")
    public static final class g extends p150gi.i implements p308oi.r<Nj.G, InterfaceC2523n, InterfaceC2523n, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ InterfaceC2523n f43901a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ InterfaceC2523n f43902b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0<List<MediaEntity>> f43903c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(InterfaceC7000t0<List<MediaEntity>> interfaceC7000t0, Continuation<? super g> continuation) {
            super(4, continuation);
            this.f43903c = interfaceC7000t0;
        }

        @Override // p308oi.r
        public final Object invoke(Nj.G g10, InterfaceC2523n interfaceC2523n, InterfaceC2523n interfaceC2523n2, Continuation<? super Unit> continuation) {
            g gVar = new g(this.f43903c, continuation);
            gVar.f43901a = interfaceC2523n;
            gVar.f43902b = interfaceC2523n2;
            return gVar.invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            p020ai.r.b(obj);
            InterfaceC2523n interfaceC2523n = this.f43901a;
            InterfaceC2523n interfaceC2523n2 = this.f43902b;
            int i10 = LibraryPinsFragment.f43875Q;
            InterfaceC7000t0<List<MediaEntity>> interfaceC7000t0 = this.f43903c;
            ArrayList arrayListO0 = p042bi.v.O0(interfaceC7000t0.getValue());
            ExtensionsKt.s(arrayListO0, interfaceC2523n.getIndex(), interfaceC2523n2.getIndex());
            interfaceC7000t0.setValue(arrayListO0);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {
        public h() {
            super(0);
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
            return LibraryPinsFragment.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {
        public i() {
            super(0);
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
            return LibraryPinsFragment.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class j extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {
        public j() {
            super(0);
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
            androidx.lifecycle.e0.c defaultViewModelProviderFactory = LibraryPinsFragment.this.requireActivity().getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.l.f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.library.fragments.LibraryPinsFragment$onViewCreated$1", f = "LibraryPinsFragment.kt", l = {BR.imageUrl}, m = "invokeSuspend")
    public static final class k extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f43907a;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ LibraryPinsFragment f43909a;

            /* JADX INFO: renamed from: com.apple.android.music.library.fragments.LibraryPinsFragment$k$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            public /* synthetic */ class C0527a {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final /* synthetic */ int[] f43910a;

                static {
                    int[] iArr = new int[com.apple.android.music.viewmodel.g.values().length];
                    try {
                        iArr[com.apple.android.music.viewmodel.g.LIBRARY_EDIT_PINS.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[com.apple.android.music.viewmodel.g.LIBRARY_PINS_FORCE_NEW_QUERY.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    f43910a = iArr;
                }
            }

            public a(LibraryPinsFragment libraryPinsFragment) {
                this.f43909a = libraryPinsFragment;
            }

            @Override // Qj.InterfaceC1833h
            public final Object emit(Object obj, Continuation continuation) {
                P9.e eVar = (P9.e) obj;
                int i10 = LibraryPinsFragment.f43875Q;
                Objects.toString(eVar.f15332a);
                int i11 = C0527a.f43910a[eVar.f15332a.ordinal()];
                LibraryPinsFragment libraryPinsFragment = this.f43909a;
                if (i11 == 1) {
                    libraryPinsFragment.z1().setEditMode(true);
                } else if (i11 != 2) {
                    Nj.K.c(Log.d("LibraryPinsFragment", "No handling event"));
                } else {
                    libraryPinsFragment.loadData();
                }
                return Unit.f62964a;
            }
        }

        public k(Continuation<? super k> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LibraryPinsFragment.this.new k(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((k) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f43907a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                P9.f.f15333a.getClass();
                k0 k0Var = P9.f.f15341i;
                a aVar2 = new a(LibraryPinsFragment.this);
                this.f43907a = 1;
                if (k0Var.f16132a.collect(aVar2, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            throw new p020ai.h();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class l extends kotlin.jvm.internal.n implements p308oi.a<ComponentCallbacksC2867o> {
        public l() {
            super(0);
        }

        @Override // p308oi.a
        public final ComponentCallbacksC2867o invoke() {
            return LibraryPinsFragment.this;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class m extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ l f43912a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(l lVar) {
            super(0);
            this.f43912a = lVar;
        }

        @Override // p308oi.a
        public final androidx.lifecycle.g0 invoke() {
            return (androidx.lifecycle.g0) this.f43912a.invoke();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class n extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f43913a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(p020ai.k kVar) {
            super(0);
            this.f43913a = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
            return ((androidx.lifecycle.g0) this.f43913a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class o extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f43914a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(p020ai.k kVar) {
            super(0);
            this.f43914a = kVar;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final p374s3.a invoke() {
            androidx.lifecycle.g0 g0Var = (androidx.lifecycle.g0) this.f43914a.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            return interfaceC2919q != null ? interfaceC2919q.getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class p extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Object f43916b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(p020ai.k kVar) {
            super(0);
            this.f43916b = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
            androidx.lifecycle.e0.c defaultViewModelProviderFactory;
            androidx.lifecycle.g0 g0Var = (androidx.lifecycle.g0) this.f43916b.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            if (interfaceC2919q != null && (defaultViewModelProviderFactory = interfaceC2919q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            androidx.lifecycle.e0.c defaultViewModelProviderFactory2 = LibraryPinsFragment.this.getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.l.f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    public LibraryPinsFragment() {
        p020ai.k kVarA = p020ai.l.a(p020ai.m.NONE, new m(new l()));
        this.f43876H = androidx.fragment.app.a0.a(this, kotlin.jvm.internal.G.f62970a.b(LibraryPinsViewModel.class), new n(kVarA), new o(kVarA), new p(kVarA));
    }

    public final void A1(MediaEntity mediaEntity) {
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        if (mediaLibraryD0 != null && ((com.apple.android.medialibrary.library.a) mediaLibraryD0).isReady()) {
            getLibraryViewModel().unpinItem(mediaEntity, z1().isEditMode(), new N(this, 0, mediaEntity));
            return;
        }
        if (A.b.g()) {
            Qb.a.f15781a.getClass();
            if (Qb.a.j()) {
                ActivityC2871t activity = getActivity();
                if (activity != null) {
                    com.apple.android.music.common.r.u0(activity);
                    return;
                }
                return;
            }
        }
        notifyActivityOfEvent(15, new CommerceUIPageEventPayload("subscribe", null, null));
    }

    public final void B1() {
        ActivityC2871t activity = getActivity();
        BaseActivity baseActivity = activity instanceof BaseActivity ? (BaseActivity) activity : null;
        if (baseActivity != null) {
            C3368b.c cVar = new C3368b.c();
            cVar.f40223a = baseActivity.getString(R.string.library_pins_collection_no_content_dialog_title);
            cVar.f40224b = baseActivity.getString(R.string.library_pins_collection_no_content_dialog_msg);
            baseActivity.l0(cVar);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, Yb.f
    public final void PageContent(InterfaceC6988n interfaceC6988n, int i10) {
        InterfaceC6988n interfaceC6988n2;
        interfaceC6988n.P(-1600762771);
        InterfaceC7000t0 interfaceC7000t0C = p333q3.b.c(z1().getErrorTitle(), interfaceC6988n);
        InterfaceC7000t0 interfaceC7000t0C2 = p333q3.b.c(z1().getErrorDescription(), interfaceC6988n);
        InterfaceC7000t0 interfaceC7000t0C3 = p333q3.b.c(z1().getPinItems(), interfaceC6988n);
        if (((List) interfaceC7000t0C3.getValue()).isEmpty()) {
            interfaceC6988n.P(1342548498);
            interfaceC6988n2 = interfaceC6988n;
            Z0.b(0, 10, null, (String) interfaceC7000t0C2.getValue(), (String) interfaceC7000t0C.getValue(), interfaceC6988n2);
            interfaceC6988n2.J();
        } else {
            interfaceC6988n.P(1342486188);
            x1((List) interfaceC7000t0C3.getValue(), interfaceC6988n, (i10 << 3) & 112);
            interfaceC6988n.J();
            interfaceC6988n2 = interfaceC6988n;
        }
        interfaceC6988n2.J();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final int getOptionsMenuLayout() {
        Bundle arguments;
        if (getArguments() == null || (arguments = getArguments()) == null || !DialogHostFragmentKt.c(arguments)) {
            return R.menu.app_bar_main;
        }
        return 0;
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final void loadData() {
        z1().loadData();
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment
    public final void observeChangesForNavigationFragment() {
        super.observeChangesForNavigationFragment();
        com.apple.android.music.viewmodel.d dVar = this.observeChangesFromActivity;
        if (dVar == null || dVar == null) {
            return;
        }
        dVar.observeEvent(60, new BasePropertiesChangeViewModelObserver<UpdateLibraryEvent>(getViewLifecycleOwner()) { // from class: com.apple.android.music.library.fragments.LibraryPinsFragment.observeChangesForNavigationFragment.1
            @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
            public void onUpdate(UpdateLibraryEvent event) {
                LibraryPinsFragment libraryPinsFragment = LibraryPinsFragment.this;
                int i10 = LibraryPinsFragment.f43875Q;
                libraryPinsFragment.getClass();
                Integer numValueOf = event != null ? Integer.valueOf(event.f37761a) : null;
                if ((numValueOf != null && numValueOf.intValue() == 51) || (numValueOf != null && numValueOf.intValue() == 50)) {
                    LibraryPinsViewModel libraryPinsViewModelZ1 = libraryPinsFragment.z1();
                    String string = libraryPinsFragment.getResources().getString(R.string.empty_library_empty_title);
                    kotlin.jvm.internal.l.f(string, "getString(...)");
                    String string2 = libraryPinsFragment.getResources().getString(R.string.empty_library_empty_desc);
                    kotlin.jvm.internal.l.f(string2, "getString(...)");
                    libraryPinsViewModelZ1.setError(string, string2);
                    return;
                }
                if ((numValueOf != null && numValueOf.intValue() == 60) || ((numValueOf != null && numValueOf.intValue() == 61) || (numValueOf != null && numValueOf.intValue() == 30))) {
                    libraryPinsFragment.loadData();
                }
            }
        });
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onAddToLibrarySuccessMLEvent(AddToLibrarySuccessMLEvent event) {
        kotlin.jvm.internal.l.g(event, "event");
        loadData();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        z1().setCurrentLibraryState(((LibraryViewModel) androidx.fragment.app.a0.a(this, kotlin.jvm.internal.G.f62970a.b(LibraryViewModel.class), new h(), new i(), new j()).getValue()).getCurrentLibraryState());
        Bundle arguments = getArguments();
        if (arguments != null) {
            z1().parseArguments(arguments);
        }
    }

    @Override // Yb.f, com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        kotlin.jvm.internal.l.g(inflater, "inflater");
        View viewOnCreateView = super.onCreateView(inflater, viewGroup, bundle);
        Context contextRequireContext = requireContext();
        androidx.lifecycle.C viewLifecycleOwner = getViewLifecycleOwner();
        LibraryViewModel libraryViewModel = getLibraryViewModel();
        kotlin.jvm.internal.l.d(contextRequireContext);
        kotlin.jvm.internal.l.d(viewLifecycleOwner);
        this.f43879x = new U(contextRequireContext, viewLifecycleOwner, libraryViewModel);
        Context contextRequireContext2 = requireContext();
        kotlin.jvm.internal.l.f(contextRequireContext2, "requireContext(...)");
        this.f43880y = new h9.a(contextRequireContext2, null, getPlaylistSession(), null);
        z1().createView();
        com.apple.android.music.commerce.fragments.Y y10 = new com.apple.android.music.commerce.fragments.Y(this, 1);
        this.f43877L = y10;
        getLibraryViewModel().getLibraryStateLiveResult().observe(getViewLifecycleOwner(), y10);
        StringBuffer stringBuffer = new StringBuffer("library / ");
        if (isDownloadedMusicMode()) {
            stringBuffer.append("downloaded_music / ");
        }
        stringBuffer.append("pins");
        String string = stringBuffer.toString();
        kotlin.jvm.internal.l.f(string, "toString(...)");
        setPlayActivityFeatureName(string);
        return viewOnCreateView;
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroyView() {
        super.onDestroyView();
        com.apple.android.music.commerce.fragments.Y y10 = this.f43877L;
        if (y10 != null) {
            getLibraryViewModel().getLibraryStateLiveResult().removeObserver(y10);
            this.f43877L = null;
        }
        this.f43879x = null;
        this.f43880y = null;
        J0 j10 = this.f43878M;
        if (j10 != null) {
            j10.Q(new CancellationException("fragment view destroyed"));
        }
        this.f43878M = null;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final boolean onOptionsItemSelected(MenuItem item) {
        kotlin.jvm.internal.l.g(item, "item");
        if (item.getItemId() != R.id.library_edit) {
            return super.onOptionsItemSelected(item);
        }
        setIsShowLibrarySectionEditMode(true);
        return true;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onPause() {
        super.onPause();
        if (isTablet()) {
            setHasOptionsMenu(false);
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onPrepareOptionsMenu(Menu menu) {
        kotlin.jvm.internal.l.g(menu, "menu");
        MenuItem menuItemFindItem = menu.findItem(R.id.library_edit);
        boolean zG = A.b.g();
        if (menuItemFindItem != null) {
            menuItemFindItem.setVisible(zG && !isDownloadedMusicMode() && isTablet());
        }
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onRemoveFromLibrarySuccessMLEvent(RemoveFromLibrarySuccessMLEvent e10) {
        kotlin.jvm.internal.l.g(e10, "e");
        loadData();
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onRemoveOfflineAvailableSuccessMLEvent(RemoveOfflineAvailableSuccessMLEvent event) {
        kotlin.jvm.internal.l.g(event, "event");
        if (isDownloadedMusicMode()) {
            loadData();
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onResume() {
        super.onResume();
        if (!isTablet() || getOptionsMenuLayout() == 0) {
            return;
        }
        setHasOptionsMenu(true);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onSaveInstanceState(Bundle outState) {
        kotlin.jvm.internal.l.g(outState, "outState");
        super.onSaveInstanceState(outState);
        outState.putBoolean("intent_key_library_downloaded_music", isDownloadedMusicMode());
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onSetOfflineAvailableSuccessMLEvent(SetOfflineAvailableSuccessMLEvent e10) {
        kotlin.jvm.internal.l.g(e10, "e");
        if (isDownloadedMusicMode()) {
            loadData();
        }
    }

    @Override // com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onStart() {
        super.onStart();
        z1().onStart();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(View view, Bundle bundle) {
        kotlin.jvm.internal.l.g(view, "view");
        super.onViewCreated(view, bundle);
        Yb.f.dismissModalBottomSheet$default(this, null, 1, null);
        androidx.lifecycle.C viewLifecycleOwner = getViewLifecycleOwner();
        kotlin.jvm.internal.l.f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        this.f43878M = C1699g.c(E.a.g(viewLifecycleOwner), null, null, new k(null), 3);
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment
    public final void t1() {
        z1().onDownloadedLibraryStateChanged();
        loadData();
    }

    public final void w1(InterfaceC6988n interfaceC6988n, int i10) {
        C6994q c6994qI = interfaceC6988n.i(-601697184);
        if ((((c6994qI.C(this) ? 4 : 2) | i10) & 3) == 2 && c6994qI.j()) {
            c6994qI.I();
        } else {
            c6994qI.P(1663065803);
            float f10 = ((Configuration) c6994qI.y(AndroidCompositionLocals_androidKt.f29971a)).screenWidthDp;
            c6994qI.Y(false);
            float f11 = f10 * 0.3333f;
            O0.i.a aVar = O0.i.a.f14365a;
            E1.M.c(C2062f1.f(aVar, E1.M.f(c6994qI, R.dimen.buttona_tablet_padding)), c6994qI);
            O0.i iVarH = O0.h(C2062f1.e(aVar, 1.0f), E1.M.f(c6994qI, R.dimen.endMargin), 0.0f, 2);
            C2047a1 c2047a1A = Y0.a(C2057e.f18735e, O0.c.a.f14348j, c6994qI, 6);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            p506z0.J0 j0T = c6994qI.T();
            O0.i iVarC = O0.h.c(iVarH, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            o1.E.a aVar2 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            H1.c(c2047a1A, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            c6994qI.P(-761946773);
            boolean zC = c6994qI.C(this);
            Object objA = c6994qI.A();
            if (zC || objA == InterfaceC6988n.a.f86081a) {
                objA = new A0(this, 8);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            p446w0.L.a((p308oi.a) objA, C2062f1.t(C2062f1.h(aVar, E1.M.f(c6994qI, R.dimen.button_a_height), 0.0f, 2), f11, 0.0f, 2), false, p003a0.h.a(E1.M.f(c6994qI, R.dimen.corner_radius_l)), new p446w0.B(p411u1.a.a(c6994qI, R.color.color_primary), p411u1.a.a(c6994qI, R.color.white), p411u1.a.a(c6994qI, R.color.white), p411u1.a.a(c6994qI, R.color.color_primary)), null, null, null, null, C3619b.f43986a, c6994qI, com.google.android.exoplayer2.C.ENCODING_PCM_32BIT, 484);
            c6994qI.Y(true);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new com.apple.android.music.commerce.fragments.Z(i10, 1, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void x1(final List<? extends MediaEntity> list, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        C6994q c6994q;
        C6994q c6994qI = interfaceC6988n.i(-2030610444);
        if ((i10 & 6) == 0) {
            i11 = i10 | (c6994qI.C(list) ? 4 : 2);
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.C(this) ? 32 : 16;
        }
        if ((i11 & 19) == 18 && c6994qI.j()) {
            c6994qI.I();
            c6994q = c6994qI;
        } else {
            InterfaceC7000t0 interfaceC7000t0C = p333q3.b.c(z1().getLibraryRefreshingState(), c6994qI);
            final InterfaceC7000t0 interfaceC7000t0C2 = p333q3.b.c(z1().getLibraryPinsState(), c6994qI);
            list.size();
            ((Boolean) interfaceC7000t0C.getValue()).getClass();
            c6994qI.P(804207598);
            boolean zO = c6994qI.O(list);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (zO || objA == c0912a) {
                objA = C4.f.h(list);
                c6994qI.t(objA);
            }
            final InterfaceC7000t0 interfaceC7000t0 = (InterfaceC7000t0) objA;
            c6994qI.Y(false);
            V.Z zA = V.c0.a(c6994qI);
            c6994qI.P(804213825);
            boolean zO2 = c6994qI.O(interfaceC7000t0);
            Object objA2 = c6994qI.A();
            if (zO2 || objA2 == c0912a) {
                objA2 = new g(interfaceC7000t0, null);
                c6994qI.t(objA2);
            }
            c6994qI.Y(false);
            final Ck.c0 c0VarB = Ck.Y.b(zA, (p308oi.r) objA2, c6994qI);
            c6994qI.P(804223654);
            boolean zO3 = c6994qI.O(interfaceC7000t0) | c6994qI.C(this);
            Object objA3 = c6994qI.A();
            if (zO3 || objA3 == c0912a) {
                objA3 = new U0(this, 1, interfaceC7000t0);
                c6994qI.t(objA3);
            }
            final p308oi.a aVar = (p308oi.a) objA3;
            c6994qI.Y(false);
            c6994qI.P(804238962);
            boolean zC = c6994qI.C(this);
            Object objA4 = c6994qI.A();
            if (zC || objA4 == c0912a) {
                objA4 = new E0(this, 5);
                c6994qI.t(objA4);
            }
            final p308oi.l lVar = (p308oi.l) objA4;
            Object objD = J3.C.d(804246056, c6994qI, false);
            if (objD == c0912a) {
                Boolean bool = (Boolean) interfaceC7000t0C.getValue();
                bool.getClass();
                objD = C4.f.h(bool);
                c6994qI.t(objD);
            }
            InterfaceC7000t0 interfaceC7000t1 = (InterfaceC7000t0) objD;
            c6994qI.Y(false);
            Boolean bool2 = (Boolean) interfaceC7000t0C.getValue();
            bool2.getClass();
            c6994qI.P(804248918);
            boolean zO4 = c6994qI.O(interfaceC7000t0C);
            Object objA5 = c6994qI.A();
            if (zO4 || objA5 == c0912a) {
                objA5 = new F0(interfaceC7000t0C, 2, interfaceC7000t1);
                c6994qI.t(objA5);
            }
            c6994qI.Y(false);
            p506z0.V.c(bool2, (p308oi.l) objA5, c6994qI);
            boolean zBooleanValue = ((Boolean) interfaceC7000t1.getValue()).booleanValue();
            c6994qI.P(804254199);
            boolean zC2 = c6994qI.C(this);
            Object objA6 = c6994qI.A();
            if (zC2 || objA6 == c0912a) {
                objA6 = new K0(this, 5);
                c6994qI.t(objA6);
            }
            c6994qI.Y(false);
            p410u0.m mVarI = Ei.k0.i(zBooleanValue, (p308oi.a) objA6, c6994qI);
            M0 m0N = com.apple.android.music.library3.librarypin.q.n(c6994qI);
            final Context context = (Context) c6994qI.y(AndroidCompositionLocals_androidKt.f29972b);
            O0.i.a aVar2 = O0.i.a.f14365a;
            O0.i iVarG = C4625j2.g(mVarI, !((Boolean) interfaceC7000t1.getValue()).booleanValue());
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14339a, false);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            p506z0.J0 j0T = c6994qI.T();
            O0.i iVarC = O0.h.c(iVarG, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            o1.E.a aVar3 = InterfaceC5563g.a.f66767b;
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
            C2086q c2086q = C2086q.f18836a;
            O0.i iVarH = O0.h(O0.j(C2062f1.d(aVar2, 1.0f), 0.0f, E1.M.f(c6994qI, R.dimen.middleMargin), 0.0f, E1.M.f(c6994qI, R.dimen.padding_14), 5), E1.M.f(c6994qI, R.dimen.endMargin), 0.0f, 2);
            C2103z c2103zA = C2099x.a(C2057e.f18733c, O0.c.a.f14350m, c6994qI, 0);
            int iHashCode2 = Long.hashCode(c6994qI.f86140T);
            p506z0.J0 j0T2 = c6994qI.T();
            O0.i iVarC2 = O0.h.c(iVarH, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar3);
            } else {
                c6994qI.r();
            }
            H1.c(c2103zA, cVar, c6994qI);
            H1.c(j0T2, eVar, c6994qI);
            C1366x.f(iHashCode2, c6994qI, bVar, c6994qI, c0784a);
            H1.c(iVarC2, dVar, c6994qI);
            C2298v.f20504a.getClass();
            T0 t0D = C2298v.d(0.0f, c6994qI, 48, 1);
            InterfaceC2511b.a aVar4 = new InterfaceC2511b.a(y1(context));
            O0.i iVarA = p154h1.f.a(C2062f1.e(aVar2, 1.0f), m0N, null);
            C2057e.j jVarG = C2057e.g(E1.M.f(c6994qI, R.dimen.middleMargin));
            C2057e.j jVarG2 = C2057e.g(E1.M.f(c6994qI, R.dimen.middleMargin));
            c6994qI.P(613371055);
            boolean zO5 = c6994qI.O(interfaceC7000t0) | c6994qI.O(c0VarB) | c6994qI.C(this) | c6994qI.O(lVar) | c6994qI.O(aVar) | c6994qI.O(interfaceC7000t0C2) | c6994qI.C(context);
            Object objA7 = c6994qI.A();
            if (zO5 || objA7 == c0912a) {
                p308oi.l lVar2 = new p308oi.l() { // from class: com.apple.android.music.library.fragments.K
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // p308oi.l
                    public final Object invoke(Object obj) {
                        V.M LazyVerticalGrid = (V.M) obj;
                        int i12 = LibraryPinsFragment.f43875Q;
                        kotlin.jvm.internal.l.g(LazyVerticalGrid, "$this$LazyVerticalGrid");
                        InterfaceC7000t0 interfaceC7000t2 = interfaceC7000t0;
                        List list2 = (List) interfaceC7000t2.getValue();
                        M m10 = new M(0);
                        int size = list2.size();
                        LibraryPinsFragment.d dVar2 = new LibraryPinsFragment.d(m10, list2);
                        LibraryPinsFragment.e eVar2 = new LibraryPinsFragment.e(list2);
                        Context context2 = context;
                        Ck.c0 c0Var = c0VarB;
                        LibraryPinsFragment libraryPinsFragment = this;
                        p308oi.l lVar3 = lVar;
                        p308oi.a aVar5 = aVar;
                        InterfaceC7000t0 interfaceC7000t3 = interfaceC7000t0C2;
                        LazyVerticalGrid.h(size, dVar2, null, eVar2, new H0.h(-1942245546, new LibraryPinsFragment.f(list2, c0Var, libraryPinsFragment, lVar3, aVar5, interfaceC7000t2, interfaceC7000t3, context2), true));
                        if (((Boolean) interfaceC7000t3.getValue()).booleanValue()) {
                            V.M.c(LazyVerticalGrid, null, new D1.h(libraryPinsFragment, 4, context2), new H0.h(-865471673, libraryPinsFragment.new b(), true), 5);
                        }
                        return Unit.f62964a;
                    }
                };
                c6994qI.t(lVar2);
                objA7 = lVar2;
            }
            c6994qI.Y(false);
            C2517h.a(aVar4, iVarA, zA, t0D, jVarG2, jVarG, null, false, null, (p308oi.l) objA7, c6994qI, 0, 912);
            c6994q = c6994qI;
            c6994q.Y(true);
            p410u0.h.b(((Boolean) interfaceC7000t1.getValue()).booleanValue(), mVarI, c2086q.a(aVar2, O0.c.a.f14340b), 0L, 0L, c6994q, 64);
            c6994q.Y(true);
        }
        S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: com.apple.android.music.library.fragments.L
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int i12 = LibraryPinsFragment.f43875Q;
                    int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                    this.f43775a.x1(list, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public final int y1(Context context) {
        Bundle arguments;
        return (getArguments() == null || (arguments = getArguments()) == null || !DialogHostFragmentKt.c(arguments)) ? W.K.e(3, context, true) : context.getResources().getInteger(R.integer.playlist_flow_column_count);
    }

    public final LibraryPinsViewModel z1() {
        return (LibraryPinsViewModel) this.f43876H.getValue();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements p506z0.Q {
        @Override // p506z0.Q
        public final void dispose() {
        }
    }
}
