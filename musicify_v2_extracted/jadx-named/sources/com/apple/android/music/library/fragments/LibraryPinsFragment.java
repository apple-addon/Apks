package com.apple.android.music.library.fragments;

import ai.C8531h;
import ai.C8535l;
import ai.C8541r;
import ai.EnumC8536m;
import ai.InterfaceC8534k;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import androidx.fragment.app.ActivityC9033t;
import androidx.fragment.app.C9009a0;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.lifecycle.C9163d0;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.InterfaceC9131C;
import androidx.lifecycle.InterfaceC9169g0;
import androidx.lifecycle.InterfaceC9183q;
import bi.C10083v;
import com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.R;
import com.apple.android.music.collection.fragment.DialogHostFragmentKt;
import com.apple.android.music.collection.mediaapi.fragment.C10938U0;
import com.apple.android.music.commerce.fragments.C11374Y;
import com.apple.android.music.commerce.fragments.C11375Z;
import com.apple.android.music.commerce.fragments.C11378b;
import com.apple.android.music.common.C11931r;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.library.LibraryPinsViewModel;
import com.apple.android.music.library.fragments.LibraryPinsFragment.C12690b;
import com.apple.android.music.library2.LibraryViewModel;
import com.apple.android.music.library3.librarypin.C13013k;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.library3.librarypin.C13019q;
import com.apple.android.music.library3.librarypin.LibraryPinKt;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.medialibrary.BaseLibraryChildrenFragment;
import com.apple.android.music.medialibrary.events.AddToLibrarySuccessMLEvent;
import com.apple.android.music.medialibrary.events.RemoveFromLibrarySuccessMLEvent;
import com.apple.android.music.medialibrary.events.RemoveOfflineAvailableSuccessMLEvent;
import com.apple.android.music.medialibrary.events.SetOfflineAvailableSuccessMLEvent;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.utils.ExtensionsKt;
import com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver;
import com.apple.android.music.viewmodel.EnumC15620g;
import com.apple.android.music.viewmodel.InterfaceC15617d;
import com.apple.android.music.viewmodel.payloads.CommerceUIPageEventPayload;
import com.google.android.exoplayer2.C16311C;
import com.google.android.gms.internal.measurement.C17183j2;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;
import p048C4.C0558f;
import p064Ck.C0676Y;
import p064Ck.C0683c0;
import p064Ck.InterfaceC0710q;
import p067D1.C0753h;
import p087E.C0911a;
import p089E1.C0953M;
import p106Ei.C1151k0;
import p151H0.C1852h;
import p151H0.C1853i;
import p170I.C2042A0;
import p170I.C2050E0;
import p170I.C2052F0;
import p195J3.C2448C;
import p195J3.C2533x;
import p212K.C2962K0;
import p292Nj.C4059J0;
import p292Nj.C4060K;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p324P9.C4593e;
import p324P9.C4594f;
import p347Qb.C4777a;
import p355Qj.C4873k0;
import p355Qj.InterfaceC4866h;
import p377S.C5550O0;
import p377S.C5559T0;
import p377S.C5569Y0;
import p377S.C5574a1;
import p377S.C5584e;
import p377S.C5589f1;
import p377S.C5605l;
import p377S.C5620q;
import p377S.C5641x;
import p377S.C5647z;
import p389Sb.C5997Z0;
import p389Sb.C6157v;
import p437V.C6924Z;
import p437V.C6930c0;
import p437V.C6936h;
import p437V.InterfaceC6912M;
import p437V.InterfaceC6927b;
import p437V.InterfaceC6942n;
import p437V.InterfaceC6950v;
import p457W.C7296K;
import p508Yb.AbstractC7972f;
import p539a0.C8365h;
import p663h1.C18866f;
import p670h9.C18886a;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p803oi.InterfaceC21239r;
import p808p1.C21402M0;
import p824q3.C21844b;
import p865s3.AbstractC23015a;
import p887u0.C23389h;
import p887u0.C23394m;
import p888u1.C23396a;
import p920w0.C23871B;
import p920w0.C23941L;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25555V;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25546Q;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0012²\u0006\f\u0010\u0005\u001a\u00020\u00048\nX\u008a\u0084\u0002²\u0006\f\u0010\u0007\u001a\u00020\u00068\nX\u008a\u0084\u0002²\u0006\f\u0010\b\u001a\u00020\u00068\nX\u008a\u0084\u0002²\u0006\u0012\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\nX\u008a\u0084\u0002²\u0006\f\u0010\r\u001a\u00020\f8\nX\u008a\u0084\u0002²\u0006\f\u0010\u000e\u001a\u00020\f8\nX\u008a\u0084\u0002²\u0006\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\t8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0010\u001a\u00020\f8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0011\u001a\u00020\f8\n@\nX\u008a\u008e\u0002"}, m26487d2 = {"Lcom/apple/android/music/library/fragments/LibraryPinsFragment;", "Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;", "<init>", "()V", "Lcom/apple/android/music/library2/LibraryViewModel;", "libraryViewModel", "", "errorTitle", "errorDescription", "", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "pinItems", "", "isRefreshing", "isEditMode", "pinnedItems", "isRefreshingWorkaround", "showBottomMenu", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public class LibraryPinsFragment extends BaseLibraryChildrenFragment {

    /* JADX INFO: renamed from: Q */
    public static final /* synthetic */ int f45101Q = 0;

    /* JADX INFO: renamed from: H */
    public final C9163d0 f45102H;

    /* JADX INFO: renamed from: L */
    public C11374Y f45103L;

    /* JADX INFO: renamed from: M */
    public C4059J0 f45104M;

    /* JADX INFO: renamed from: x */
    public C12731U f45105x;

    /* JADX INFO: renamed from: y */
    public C18886a f45106y;

    /* JADX INFO: renamed from: com.apple.android.music.library.fragments.LibraryPinsFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12689a implements InterfaceC21239r<InterfaceC0710q, Boolean, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ MediaEntity f45107a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ LibraryPinsFragment f45108b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC21233l<MediaEntity, Unit> f45109c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ InterfaceC21222a<Unit> f45110d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ int f45111e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ InterfaceC25623t0<List<MediaEntity>> f45112f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ InterfaceC25623t0 f45113g;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ Context f45114h;

        public C12689a(MediaEntity mediaEntity, LibraryPinsFragment libraryPinsFragment, InterfaceC21233l interfaceC21233l, InterfaceC21222a interfaceC21222a, int i10, InterfaceC25623t0 interfaceC25623t0, InterfaceC25623t0 interfaceC25623t1, Context context) {
            this.f45107a = mediaEntity;
            this.f45108b = libraryPinsFragment;
            this.f45109c = interfaceC21233l;
            this.f45110d = interfaceC21222a;
            this.f45111e = i10;
            this.f45112f = interfaceC25623t0;
            this.f45113g = interfaceC25623t1;
            this.f45114h = context;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p803oi.InterfaceC21239r
        public final Unit invoke(InterfaceC0710q interfaceC0710q, Boolean bool, InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC0710q ReorderableItem = interfaceC0710q;
            bool.getClass();
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            int iIntValue = num.intValue();
            C19981l.m26525g(ReorderableItem, "$this$ReorderableItem");
            if ((iIntValue & 6) == 0) {
                iIntValue |= interfaceC25604n2.mo31809O(ReorderableItem) ? 4 : 2;
            }
            if ((iIntValue & 131) == 130 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                MediaEntity mediaEntity = this.f45107a;
                String id2 = mediaEntity.getId();
                interfaceC25604n2.mo31810P(-899920314);
                boolean zMo31809O = interfaceC25604n2.mo31809O(id2);
                Object objMo31795A = interfaceC25604n2.mo31795A();
                InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
                if (zMo31809O || objMo31795A == c26305a) {
                    objMo31795A = C0558f.m1093h(Boolean.FALSE);
                    interfaceC25604n2.mo31830t(objMo31795A);
                }
                InterfaceC25623t0 interfaceC25623t0 = (InterfaceC25623t0) objMo31795A;
                interfaceC25604n2.mo31804J();
                InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
                InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
                int iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
                InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
                InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(aVar, interfaceC25604n2);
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
                int i10 = LibraryPinsFragment.f45101Q;
                mediaEntity.getId();
                mediaEntity.getTitle();
                ((Boolean) interfaceC25623t0.getValue()).getClass();
                mediaEntity.getImageUrl();
                mediaEntity.getFetchableArtworkToken();
                interfaceC25604n2.mo31810P(-305627963);
                boolean zBooleanValue = ((Boolean) interfaceC25623t0.getValue()).booleanValue();
                LibraryPinsFragment libraryPinsFragment = this.f45108b;
                if (zBooleanValue) {
                    LibraryViewModel libraryViewModel = libraryPinsFragment.getLibraryViewModel();
                    C12731U c12731u = libraryPinsFragment.f45105x;
                    interfaceC25604n2.mo31810P(-305617047);
                    boolean zMo31797C = interfaceC25604n2.mo31797C(libraryPinsFragment);
                    Object objMo31795A2 = interfaceC25604n2.mo31795A();
                    if (zMo31797C || objMo31795A2 == c26305a) {
                        objMo31795A2 = new C12729S(libraryPinsFragment);
                        interfaceC25604n2.mo31830t(objMo31795A2);
                    }
                    InterfaceC21222a interfaceC21222a = (InterfaceC21222a) objMo31795A2;
                    interfaceC25604n2.mo31804J();
                    interfaceC25604n2.mo31810P(-305609364);
                    boolean zMo31797C2 = interfaceC25604n2.mo31797C(libraryPinsFragment);
                    Object objMo31795A3 = interfaceC25604n2.mo31795A();
                    if (zMo31797C2 || objMo31795A3 == c26305a) {
                        objMo31795A3 = new C12730T(libraryPinsFragment);
                        interfaceC25604n2.mo31830t(objMo31795A3);
                    }
                    interfaceC25604n2.mo31804J();
                    libraryPinsFragment.showModalBottomSheet(C13013k.m16726b(mediaEntity, libraryViewModel, c12731u, interfaceC21222a, this.f45109c, (InterfaceC21233l) objMo31795A3, libraryPinsFragment, interfaceC25604n2));
                    interfaceC25623t0.setValue(Boolean.FALSE);
                }
                interfaceC25604n2.mo31804J();
                interfaceC25604n2.mo31810P(-305586012);
                boolean zMo31797C3 = interfaceC25604n2.mo31797C(libraryPinsFragment) | interfaceC25604n2.mo31797C(mediaEntity);
                int i11 = this.f45111e;
                boolean zMo31815e = zMo31797C3 | interfaceC25604n2.mo31815e(i11);
                InterfaceC25623t0<List<MediaEntity>> interfaceC25623t1 = this.f45112f;
                boolean zMo31809O2 = zMo31815e | interfaceC25604n2.mo31809O(interfaceC25623t1);
                Object objMo31795A4 = interfaceC25604n2.mo31795A();
                if (zMo31809O2 || objMo31795A4 == c26305a) {
                    objMo31795A4 = new C12726O(libraryPinsFragment, mediaEntity, i11, interfaceC25623t1);
                    interfaceC25604n2.mo31830t(objMo31795A4);
                }
                InterfaceC21222a interfaceC21222a2 = (InterfaceC21222a) objMo31795A4;
                interfaceC25604n2.mo31804J();
                interfaceC25604n2.mo31810P(-305571768);
                boolean zMo31809O3 = interfaceC25604n2.mo31809O(interfaceC25623t0);
                InterfaceC25623t0 interfaceC25623t2 = this.f45113g;
                boolean zMo31809O4 = zMo31809O3 | interfaceC25604n2.mo31809O(interfaceC25623t2);
                Object objMo31795A5 = interfaceC25604n2.mo31795A();
                if (zMo31809O4 || objMo31795A5 == c26305a) {
                    objMo31795A5 = new C12727P(interfaceC25623t2, interfaceC25623t0);
                    interfaceC25604n2.mo31830t(objMo31795A5);
                }
                InterfaceC21222a interfaceC21222a3 = (InterfaceC21222a) objMo31795A5;
                interfaceC25604n2.mo31804J();
                boolean zBooleanValue2 = ((Boolean) interfaceC25623t2.getValue()).booleanValue();
                interfaceC25604n2.mo31810P(-305561879);
                boolean zMo31797C4 = interfaceC25604n2.mo31797C(libraryPinsFragment);
                Context context = this.f45114h;
                boolean zMo31797C5 = zMo31797C4 | interfaceC25604n2.mo31797C(context);
                Object objMo31795A6 = interfaceC25604n2.mo31795A();
                if (zMo31797C5 || objMo31795A6 == c26305a) {
                    objMo31795A6 = new C12728Q(libraryPinsFragment, context);
                    interfaceC25604n2.mo31830t(objMo31795A6);
                }
                interfaceC25604n2.mo31804J();
                LibraryPinKt.m16712b(ReorderableItem, mediaEntity, this.f45110d, interfaceC21222a2, interfaceC21222a3, zBooleanValue2, (InterfaceC21233l) objMo31795A6, interfaceC25604n2, iIntValue & 14);
                interfaceC25604n2.mo31831u();
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library.fragments.LibraryPinsFragment$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12690b implements InterfaceC21238q<InterfaceC6950v, InterfaceC25604n, Integer, Unit> {
        public C12690b() {
        }

        @Override // p803oi.InterfaceC21238q
        public final Unit invoke(InterfaceC6950v interfaceC6950v, InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC6950v item = interfaceC6950v;
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            int iIntValue = num.intValue();
            C19981l.m26525g(item, "$this$item");
            if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                int i10 = LibraryPinsFragment.f45101Q;
                LibraryPinsFragment.this.m16515w1(interfaceC25604n2, 0);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library.fragments.LibraryPinsFragment$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12692d implements InterfaceC21233l<Integer, Object> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C12724M f45116a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ List f45117b;

        public C12692d(C12724M c12724m, List list) {
            this.f45116a = c12724m;
            this.f45117b = list;
        }

        @Override // p803oi.InterfaceC21233l
        public final Object invoke(Integer num) {
            int iIntValue = num.intValue();
            return this.f45116a.invoke(Integer.valueOf(iIntValue), this.f45117b.get(iIntValue));
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library.fragments.LibraryPinsFragment$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12693e implements InterfaceC21233l<Integer, Object> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ List f45118a;

        public C12693e(List list) {
            this.f45118a = list;
        }

        @Override // p803oi.InterfaceC21233l
        public final Object invoke(Integer num) {
            this.f45118a.get(num.intValue());
            return null;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library.fragments.LibraryPinsFragment$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12694f implements InterfaceC21239r<InterfaceC6950v, Integer, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ List f45119a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C0683c0 f45120b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ LibraryPinsFragment f45121c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ InterfaceC21233l f45122d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC21222a f45123e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ InterfaceC25623t0 f45124f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ InterfaceC25623t0 f45125g;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ Context f45126h;

        public C12694f(List list, C0683c0 c0683c0, LibraryPinsFragment libraryPinsFragment, InterfaceC21233l interfaceC21233l, InterfaceC21222a interfaceC21222a, InterfaceC25623t0 interfaceC25623t0, InterfaceC25623t0 interfaceC25623t1, Context context) {
            this.f45119a = list;
            this.f45120b = c0683c0;
            this.f45121c = libraryPinsFragment;
            this.f45122d = interfaceC21233l;
            this.f45123e = interfaceC21222a;
            this.f45124f = interfaceC25623t0;
            this.f45125g = interfaceC25623t1;
            this.f45126h = context;
        }

        @Override // p803oi.InterfaceC21239r
        public final Unit invoke(InterfaceC6950v interfaceC6950v, Integer num, InterfaceC25604n interfaceC25604n, Integer num2) {
            int i10;
            InterfaceC6950v interfaceC6950v2 = interfaceC6950v;
            int iIntValue = num.intValue();
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            int iIntValue2 = num2.intValue();
            if ((iIntValue2 & 6) == 0) {
                i10 = (interfaceC25604n2.mo31809O(interfaceC6950v2) ? 4 : 2) | iIntValue2;
            } else {
                i10 = iIntValue2;
            }
            if ((iIntValue2 & 48) == 0) {
                i10 |= interfaceC25604n2.mo31815e(iIntValue) ? 32 : 16;
            }
            int i11 = i10;
            if (interfaceC25604n2.mo31829s(i11 & 1, (i11 & C13449BR.forceLyricsButtonEnabled) != 146)) {
                MediaEntity mediaEntity = (MediaEntity) this.f45119a.get(iIntValue);
                interfaceC25604n2.mo31810P(327682350);
                C0676Y.m1262a(interfaceC6950v2, this.f45120b, "library-pin_item-key-type:" + mediaEntity.getContentType() + "-pid:" + mediaEntity.getPersistentId(), C5550O0.m8152j(InterfaceC4280i.a.f14547a, 0.0f, 0.0f, 0.0f, C0953M.m1665f(interfaceC25604n2, R.dimen.grid_bottom_padding), 7), false, null, C1853i.m3073c(55713759, true, new C12689a(mediaEntity, this.f45121c, this.f45122d, this.f45123e, iIntValue, this.f45124f, this.f45125g, this.f45126h), interfaceC25604n2), interfaceC25604n2, (i11 & 14) | 1572864, 24);
                interfaceC25604n2.mo31804J();
            } else {
                interfaceC25604n2.mo31803I();
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library.fragments.LibraryPinsFragment$g */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.library.fragments.LibraryPinsFragment$LibraryPinItemsContent$reorderableLazyGridState$1$1", m24904f = "LibraryPinsFragment.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class C12695g extends AbstractC18781i implements InterfaceC21239r<InterfaceC4052G, InterfaceC6942n, InterfaceC6942n, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ InterfaceC6942n f45127a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ InterfaceC6942n f45128b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC25623t0<List<MediaEntity>> f45129c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12695g(InterfaceC25623t0<List<MediaEntity>> interfaceC25623t0, Continuation<? super C12695g> continuation) {
            super(4, continuation);
            this.f45129c = interfaceC25623t0;
        }

        @Override // p803oi.InterfaceC21239r
        public final Object invoke(InterfaceC4052G interfaceC4052G, InterfaceC6942n interfaceC6942n, InterfaceC6942n interfaceC6942n2, Continuation<? super Unit> continuation) {
            C12695g c12695g = new C12695g(this.f45129c, continuation);
            c12695g.f45127a = interfaceC6942n;
            c12695g.f45128b = interfaceC6942n2;
            return c12695g.invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            InterfaceC6942n interfaceC6942n = this.f45127a;
            InterfaceC6942n interfaceC6942n2 = this.f45128b;
            int i10 = LibraryPinsFragment.f45101Q;
            InterfaceC25623t0<List<MediaEntity>> interfaceC25623t0 = this.f45129c;
            ArrayList arrayListM14428O0 = C10083v.m14428O0(interfaceC25623t0.getValue());
            ExtensionsKt.m19313s(arrayListM14428O0, interfaceC6942n.getIndex(), interfaceC6942n2.getIndex());
            interfaceC25623t0.setValue(arrayListM14428O0);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library.fragments.LibraryPinsFragment$h */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12696h extends AbstractC19983n implements InterfaceC21222a<C9167f0> {
        public C12696h() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return LibraryPinsFragment.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library.fragments.LibraryPinsFragment$i */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12697i extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {
        public C12697i() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            return LibraryPinsFragment.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library.fragments.LibraryPinsFragment$j */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12698j extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {
        public C12698j() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory = LibraryPinsFragment.this.requireActivity().getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library.fragments.LibraryPinsFragment$k */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.library.fragments.LibraryPinsFragment$onViewCreated$1", m24904f = "LibraryPinsFragment.kt", m24905l = {C13449BR.imageUrl}, m24906m = "invokeSuspend")
    public static final class C12699k extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f45133a;

        /* JADX INFO: renamed from: com.apple.android.music.library.fragments.LibraryPinsFragment$k$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC4866h {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ LibraryPinsFragment f45135a;

            /* JADX INFO: renamed from: com.apple.android.music.library.fragments.LibraryPinsFragment$k$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            public /* synthetic */ class C26168a {

                /* JADX INFO: renamed from: a */
                public static final /* synthetic */ int[] f45136a;

                static {
                    int[] iArr = new int[EnumC15620g.values().length];
                    try {
                        iArr[EnumC15620g.LIBRARY_EDIT_PINS.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[EnumC15620g.LIBRARY_PINS_FORCE_NEW_QUERY.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    f45136a = iArr;
                }
            }

            public a(LibraryPinsFragment libraryPinsFragment) {
                this.f45135a = libraryPinsFragment;
            }

            @Override // p355Qj.InterfaceC4866h
            public final Object emit(Object obj, Continuation continuation) {
                C4593e c4593e = (C4593e) obj;
                int i10 = LibraryPinsFragment.f45101Q;
                Objects.toString(c4593e.f15521a);
                int i11 = C26168a.f45136a[c4593e.f15521a.ordinal()];
                LibraryPinsFragment libraryPinsFragment = this.f45135a;
                if (i11 == 1) {
                    libraryPinsFragment.m16518z1().setEditMode(true);
                } else if (i11 != 2) {
                    C4060K.m6151c(Log.d("LibraryPinsFragment", "No handling event"));
                } else {
                    libraryPinsFragment.loadData();
                }
                return Unit.f64582a;
            }
        }

        public C12699k(Continuation<? super C12699k> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LibraryPinsFragment.this.new C12699k(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C12699k) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f45133a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C4594f.f15522a.getClass();
                C4873k0 c4873k0 = C4594f.f15530i;
                a aVar = new a(LibraryPinsFragment.this);
                this.f45133a = 1;
                if (c4873k0.f16331a.collect(aVar, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            throw new C8531h();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library.fragments.LibraryPinsFragment$l */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12700l extends AbstractC19983n implements InterfaceC21222a<ComponentCallbacksC9028o> {
        public C12700l() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final ComponentCallbacksC9028o invoke() {
            return LibraryPinsFragment.this;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library.fragments.LibraryPinsFragment$m */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12701m extends AbstractC19983n implements InterfaceC21222a<InterfaceC9169g0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C12700l f45138a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12701m(C12700l c12700l) {
            super(0);
            this.f45138a = c12700l;
        }

        @Override // p803oi.InterfaceC21222a
        public final InterfaceC9169g0 invoke() {
            return (InterfaceC9169g0) this.f45138a.invoke();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library.fragments.LibraryPinsFragment$n */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12702n extends AbstractC19983n implements InterfaceC21222a<C9167f0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f45139a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12702n(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f45139a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return ((InterfaceC9169g0) this.f45139a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library.fragments.LibraryPinsFragment$o */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12703o extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f45140a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12703o(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f45140a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f45140a.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            return interfaceC9183q != null ? interfaceC9183q.getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library.fragments.LibraryPinsFragment$p */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12705p extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Object f45142b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12705p(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f45142b = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory;
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f45142b.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            if (interfaceC9183q != null && (defaultViewModelProviderFactory = interfaceC9183q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            C9165e0.c defaultViewModelProviderFactory2 = LibraryPinsFragment.this.getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    public LibraryPinsFragment() {
        InterfaceC8534k interfaceC8534kM11030a = C8535l.m11030a(EnumC8536m.NONE, new C12701m(new C12700l()));
        this.f45102H = C9009a0.m12306a(this, C19965G.f64588a.mo26494b(LibraryPinsViewModel.class), new C12702n(interfaceC8534kM11030a), new C12703o(interfaceC8534kM11030a), new C12705p(interfaceC8534kM11030a));
    }

    /* JADX INFO: renamed from: A1 */
    public final void m16513A1(MediaEntity mediaEntity) {
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        if (mediaLibraryM15114d0 != null && ((C10503a) mediaLibraryM15114d0).isReady()) {
            getLibraryViewModel().unpinItem(mediaEntity, m16518z1().isEditMode(), new C12725N(this, 0, mediaEntity));
            return;
        }
        if (C0001b.m7g()) {
            C4777a.f15977a.getClass();
            if (C4777a.m7056j()) {
                ActivityC9033t activity = getActivity();
                if (activity != null) {
                    C11931r.m16059u0(activity);
                    return;
                }
                return;
            }
        }
        notifyActivityOfEvent(15, new CommerceUIPageEventPayload("subscribe", null, null));
    }

    /* JADX INFO: renamed from: B1 */
    public final void m16514B1() {
        ActivityC9033t activity = getActivity();
        BaseActivity baseActivity = activity instanceof BaseActivity ? (BaseActivity) activity : null;
        if (baseActivity != null) {
            C11378b.c cVar = new C11378b.c();
            cVar.f41406a = baseActivity.getString(R.string.library_pins_collection_no_content_dialog_title);
            cVar.f41407b = baseActivity.getString(R.string.library_pins_collection_no_content_dialog_msg);
            baseActivity.mo15647l0(cVar);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, p508Yb.AbstractC7972f
    public final void PageContent(InterfaceC25604n interfaceC25604n, int i10) {
        InterfaceC25604n interfaceC25604n2;
        interfaceC25604n.mo31810P(-1600762771);
        InterfaceC25623t0 interfaceC25623t0M28510c = C21844b.m28510c(m16518z1().getErrorTitle(), interfaceC25604n);
        InterfaceC25623t0 interfaceC25623t0M28510c2 = C21844b.m28510c(m16518z1().getErrorDescription(), interfaceC25604n);
        InterfaceC25623t0 interfaceC25623t0M28510c3 = C21844b.m28510c(m16518z1().getPinItems(), interfaceC25604n);
        if (((List) interfaceC25623t0M28510c3.getValue()).isEmpty()) {
            interfaceC25604n.mo31810P(1342548498);
            interfaceC25604n2 = interfaceC25604n;
            C5997Z0.m8384b(0, 10, null, (String) interfaceC25623t0M28510c2.getValue(), (String) interfaceC25623t0M28510c.getValue(), interfaceC25604n2);
            interfaceC25604n2.mo31804J();
        } else {
            interfaceC25604n.mo31810P(1342486188);
            m16516x1((List) interfaceC25623t0M28510c3.getValue(), interfaceC25604n, (i10 << 3) & 112);
            interfaceC25604n.mo31804J();
            interfaceC25604n2 = interfaceC25604n;
        }
        interfaceC25604n2.mo31804J();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final int getOptionsMenuLayout() {
        Bundle arguments;
        if (getArguments() == null || (arguments = getArguments()) == null || !DialogHostFragmentKt.m15260c(arguments)) {
            return R.menu.app_bar_main;
        }
        return 0;
    }

    @Override // com.apple.android.music.common.fragment.C11883a
    public final void loadData() {
        m16518z1().loadData();
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment
    public final void observeChangesForNavigationFragment() {
        super.observeChangesForNavigationFragment();
        InterfaceC15617d interfaceC15617d = this.observeChangesFromActivity;
        if (interfaceC15617d == null || interfaceC15617d == null) {
            return;
        }
        interfaceC15617d.observeEvent(60, new BasePropertiesChangeViewModelObserver<UpdateLibraryEvent>(getViewLifecycleOwner()) { // from class: com.apple.android.music.library.fragments.LibraryPinsFragment.observeChangesForNavigationFragment.1
            @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
            public void onUpdate(UpdateLibraryEvent event) {
                LibraryPinsFragment libraryPinsFragment = LibraryPinsFragment.this;
                int i10 = LibraryPinsFragment.f45101Q;
                libraryPinsFragment.getClass();
                Integer numValueOf = event != null ? Integer.valueOf(event.f38354a) : null;
                if ((numValueOf != null && numValueOf.intValue() == 51) || (numValueOf != null && numValueOf.intValue() == 50)) {
                    LibraryPinsViewModel libraryPinsViewModelM16518z1 = libraryPinsFragment.m16518z1();
                    String string = libraryPinsFragment.getResources().getString(R.string.empty_library_empty_title);
                    C19981l.m26524f(string, "getString(...)");
                    String string2 = libraryPinsFragment.getResources().getString(R.string.empty_library_empty_desc);
                    C19981l.m26524f(string2, "getString(...)");
                    libraryPinsViewModelM16518z1.setError(string, string2);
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
        C19981l.m26525g(event, "event");
        loadData();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        m16518z1().setCurrentLibraryState(((LibraryViewModel) C9009a0.m12306a(this, C19965G.f64588a.mo26494b(LibraryViewModel.class), new C12696h(), new C12697i(), new C12698j()).getValue()).getCurrentLibraryState());
        Bundle arguments = getArguments();
        if (arguments != null) {
            m16518z1().parseArguments(arguments);
        }
    }

    @Override // p508Yb.AbstractC7972f, com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        C19981l.m26525g(inflater, "inflater");
        View viewOnCreateView = super.onCreateView(inflater, viewGroup, bundle);
        Context contextRequireContext = requireContext();
        InterfaceC9131C viewLifecycleOwner = getViewLifecycleOwner();
        LibraryViewModel libraryViewModel = getLibraryViewModel();
        C19981l.m26522d(contextRequireContext);
        C19981l.m26522d(viewLifecycleOwner);
        this.f45105x = new C12731U(contextRequireContext, viewLifecycleOwner, libraryViewModel);
        Context contextRequireContext2 = requireContext();
        C19981l.m26524f(contextRequireContext2, "requireContext(...)");
        this.f45106y = new C18886a(contextRequireContext2, null, getPlaylistSession(), null);
        m16518z1().createView();
        C11374Y c11374y = new C11374Y(this, 1);
        this.f45103L = c11374y;
        getLibraryViewModel().getLibraryStateLiveResult().observe(getViewLifecycleOwner(), c11374y);
        StringBuffer stringBuffer = new StringBuffer("library / ");
        if (isDownloadedMusicMode()) {
            stringBuffer.append("downloaded_music / ");
        }
        stringBuffer.append("pins");
        String string = stringBuffer.toString();
        C19981l.m26524f(string, "toString(...)");
        setPlayActivityFeatureName(string);
        return viewOnCreateView;
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onDestroyView() {
        super.onDestroyView();
        C11374Y c11374y = this.f45103L;
        if (c11374y != null) {
            getLibraryViewModel().getLibraryStateLiveResult().removeObserver(c11374y);
            this.f45103L = null;
        }
        this.f45105x = null;
        this.f45106y = null;
        C4059J0 c4059j0 = this.f45104M;
        if (c4059j0 != null) {
            c4059j0.mo6280Q(new CancellationException("fragment view destroyed"));
        }
        this.f45104M = null;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final boolean onOptionsItemSelected(MenuItem item) {
        C19981l.m26525g(item, "item");
        if (item.getItemId() != R.id.library_edit) {
            return super.onOptionsItemSelected(item);
        }
        setIsShowLibrarySectionEditMode(true);
        return true;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final void onPause() {
        super.onPause();
        if (isTablet()) {
            setHasOptionsMenu(false);
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final void onPrepareOptionsMenu(Menu menu) {
        C19981l.m26525g(menu, "menu");
        MenuItem menuItemFindItem = menu.findItem(R.id.library_edit);
        boolean zM7g = C0001b.m7g();
        if (menuItemFindItem != null) {
            menuItemFindItem.setVisible(zM7g && !isDownloadedMusicMode() && isTablet());
        }
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onRemoveFromLibrarySuccessMLEvent(RemoveFromLibrarySuccessMLEvent e10) {
        C19981l.m26525g(e10, "e");
        loadData();
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onRemoveOfflineAvailableSuccessMLEvent(RemoveOfflineAvailableSuccessMLEvent event) {
        C19981l.m26525g(event, "event");
        if (isDownloadedMusicMode()) {
            loadData();
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onResume() {
        super.onResume();
        if (!isTablet() || getOptionsMenuLayout() == 0) {
            return;
        }
        setHasOptionsMenu(true);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onSaveInstanceState(Bundle outState) {
        C19981l.m26525g(outState, "outState");
        super.onSaveInstanceState(outState);
        outState.putBoolean("intent_key_library_downloaded_music", isDownloadedMusicMode());
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onSetOfflineAvailableSuccessMLEvent(SetOfflineAvailableSuccessMLEvent e10) {
        C19981l.m26525g(e10, "e");
        if (isDownloadedMusicMode()) {
            loadData();
        }
    }

    @Override // com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onStart() {
        super.onStart();
        m16518z1().onStart();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onViewCreated(View view, Bundle bundle) {
        C19981l.m26525g(view, "view");
        super.onViewCreated(view, bundle);
        AbstractC7972f.dismissModalBottomSheet$default(this, null, 1, null);
        InterfaceC9131C viewLifecycleOwner = getViewLifecycleOwner();
        C19981l.m26524f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        this.f45104M = C4101g.m6221c(C0911a.m1575g(viewLifecycleOwner), null, null, new C12699k(null), 3);
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment
    /* JADX INFO: renamed from: t1 */
    public final void mo16490t1() {
        m16518z1().onDownloadedLibraryStateChanged();
        loadData();
    }

    /* JADX INFO: renamed from: w1 */
    public final void m16515w1(InterfaceC25604n interfaceC25604n, int i10) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-601697184);
        if ((((c25613qMo31819i.mo31797C(this) ? 4 : 2) | i10) & 3) == 2 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            c25613qMo31819i.mo31810P(1663065803);
            float f10 = ((Configuration) c25613qMo31819i.mo31835y(AndroidCompositionLocals_androidKt.f30408a)).screenWidthDp;
            c25613qMo31819i.m31917Y(false);
            float f11 = f10 * 0.3333f;
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            C0953M.m1662c(C5589f1.m8195f(aVar, C0953M.m1665f(c25613qMo31819i, R.dimen.buttona_tablet_padding)), c25613qMo31819i);
            InterfaceC4280i interfaceC4280iM8150h = C5550O0.m8150h(C5589f1.m8194e(aVar, 1.0f), C0953M.m1665f(c25613qMo31819i, R.dimen.endMargin), 0.0f, 2);
            C5574a1 c5574a1M8172a = C5569Y0.m8172a(C5584e.f18976e, InterfaceC4274c.a.f14529j, c25613qMo31819i, 6);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8150h, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(c5574a1M8172a, InterfaceC21000g.a.f68445f, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613qMo31819i);
            C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            c25613qMo31819i.mo31810P(-761946773);
            boolean zMo31797C = c25613qMo31819i.mo31797C(this);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (zMo31797C || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C2042A0(this, 8);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            C23941L.m30292a((InterfaceC21222a) objMo31795A, C5589f1.m8209t(C5589f1.m8197h(aVar, C0953M.m1665f(c25613qMo31819i, R.dimen.button_a_height), 0.0f, 2), f11, 0.0f, 2), false, C8365h.m10884a(C0953M.m1665f(c25613qMo31819i, R.dimen.corner_radius_l)), new C23871B(C23396a.m29690a(c25613qMo31819i, R.color.color_primary), C23396a.m29690a(c25613qMo31819i, R.color.white), C23396a.m29690a(c25613qMo31819i, R.color.white), C23396a.m29690a(c25613qMo31819i, R.color.color_primary)), null, null, null, null, C12739b.f45212a, c25613qMo31819i, C16311C.ENCODING_PCM_32BIT, 484);
            c25613qMo31819i.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C11375Z(i10, 1, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: x1 */
    public final void m16516x1(final List<? extends MediaEntity> list, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        C25613q c25613q;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-2030610444);
        if ((i10 & 6) == 0) {
            i11 = i10 | (c25613qMo31819i.mo31797C(list) ? 4 : 2);
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31797C(this) ? 32 : 16;
        }
        if ((i11 & 19) == 18 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            c25613q = c25613qMo31819i;
        } else {
            InterfaceC25623t0 interfaceC25623t0M28510c = C21844b.m28510c(m16518z1().getLibraryRefreshingState(), c25613qMo31819i);
            final InterfaceC25623t0 interfaceC25623t0M28510c2 = C21844b.m28510c(m16518z1().getLibraryPinsState(), c25613qMo31819i);
            list.size();
            ((Boolean) interfaceC25623t0M28510c.getValue()).getClass();
            c25613qMo31819i.mo31810P(804207598);
            boolean zMo31809O = c25613qMo31819i.mo31809O(list);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (zMo31809O || objMo31795A == c26305a) {
                objMo31795A = C0558f.m1093h(list);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            final InterfaceC25623t0 interfaceC25623t0 = (InterfaceC25623t0) objMo31795A;
            c25613qMo31819i.m31917Y(false);
            C6924Z c6924zM9323a = C6930c0.m9323a(c25613qMo31819i);
            c25613qMo31819i.mo31810P(804213825);
            boolean zMo31809O2 = c25613qMo31819i.mo31809O(interfaceC25623t0);
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (zMo31809O2 || objMo31795A2 == c26305a) {
                objMo31795A2 = new C12695g(interfaceC25623t0, null);
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            c25613qMo31819i.m31917Y(false);
            final C0683c0 c0683c0M1263b = C0676Y.m1263b(c6924zM9323a, (InterfaceC21239r) objMo31795A2, c25613qMo31819i);
            c25613qMo31819i.mo31810P(804223654);
            boolean zMo31809O3 = c25613qMo31819i.mo31809O(interfaceC25623t0) | c25613qMo31819i.mo31797C(this);
            Object objMo31795A3 = c25613qMo31819i.mo31795A();
            if (zMo31809O3 || objMo31795A3 == c26305a) {
                objMo31795A3 = new C10938U0(this, 1, interfaceC25623t0);
                c25613qMo31819i.mo31830t(objMo31795A3);
            }
            final InterfaceC21222a interfaceC21222a = (InterfaceC21222a) objMo31795A3;
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.mo31810P(804238962);
            boolean zMo31797C = c25613qMo31819i.mo31797C(this);
            Object objMo31795A4 = c25613qMo31819i.mo31795A();
            if (zMo31797C || objMo31795A4 == c26305a) {
                objMo31795A4 = new C2050E0(this, 5);
                c25613qMo31819i.mo31830t(objMo31795A4);
            }
            final InterfaceC21233l interfaceC21233l = (InterfaceC21233l) objMo31795A4;
            Object objM3855d = C2448C.m3855d(804246056, c25613qMo31819i, false);
            if (objM3855d == c26305a) {
                Boolean bool = (Boolean) interfaceC25623t0M28510c.getValue();
                bool.getClass();
                objM3855d = C0558f.m1093h(bool);
                c25613qMo31819i.mo31830t(objM3855d);
            }
            InterfaceC25623t0 interfaceC25623t1 = (InterfaceC25623t0) objM3855d;
            c25613qMo31819i.m31917Y(false);
            Boolean bool2 = (Boolean) interfaceC25623t0M28510c.getValue();
            bool2.getClass();
            c25613qMo31819i.mo31810P(804248918);
            boolean zMo31809O4 = c25613qMo31819i.mo31809O(interfaceC25623t0M28510c);
            Object objMo31795A5 = c25613qMo31819i.mo31795A();
            if (zMo31809O4 || objMo31795A5 == c26305a) {
                objMo31795A5 = new C2052F0(interfaceC25623t0M28510c, 2, interfaceC25623t1);
                c25613qMo31819i.mo31830t(objMo31795A5);
            }
            c25613qMo31819i.m31917Y(false);
            C25555V.m31750c(bool2, (InterfaceC21233l) objMo31795A5, c25613qMo31819i);
            boolean zBooleanValue = ((Boolean) interfaceC25623t1.getValue()).booleanValue();
            c25613qMo31819i.mo31810P(804254199);
            boolean zMo31797C2 = c25613qMo31819i.mo31797C(this);
            Object objMo31795A6 = c25613qMo31819i.mo31795A();
            if (zMo31797C2 || objMo31795A6 == c26305a) {
                objMo31795A6 = new C2962K0(this, 5);
                c25613qMo31819i.mo31830t(objMo31795A6);
            }
            c25613qMo31819i.m31917Y(false);
            C23394m c23394mM1886i = C1151k0.m1886i(zBooleanValue, (InterfaceC21222a) objMo31795A6, c25613qMo31819i);
            C21402M0 c21402m0M16766n = C13019q.m16766n(c25613qMo31819i);
            final Context context = (Context) c25613qMo31819i.mo31835y(AndroidCompositionLocals_androidKt.f30409b);
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM21556g = C17183j2.m21556g(c23394mM1886i, !((Boolean) interfaceC25623t1.getValue()).booleanValue());
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM21556g, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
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
            C5620q c5620q = C5620q.f19077a;
            InterfaceC4280i interfaceC4280iM8150h = C5550O0.m8150h(C5550O0.m8152j(C5589f1.m8193d(aVar, 1.0f), 0.0f, C0953M.m1665f(c25613qMo31819i, R.dimen.middleMargin), 0.0f, C0953M.m1665f(c25613qMo31819i, R.dimen.padding_14), 5), C0953M.m1665f(c25613qMo31819i, R.dimen.endMargin), 0.0f, 2);
            C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14532m, c25613qMo31819i, 0);
            int iHashCode2 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T2 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(interfaceC4280iM8150h, c25613qMo31819i);
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(c5647zM8244a, cVar, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T2, eVar, c25613qMo31819i);
            C2533x.m4044f(iHashCode2, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
            C25528H1.m31692c(interfaceC4280iM6435c2, dVar, c25613qMo31819i);
            C6157v.f20766a.getClass();
            C5559T0 c5559t0M8444d = C6157v.m8444d(0.0f, c25613qMo31819i, 48, 1);
            InterfaceC6927b.a aVar3 = new InterfaceC6927b.a(m16517y1(context));
            InterfaceC4280i interfaceC4280iM25102a = C18866f.m25102a(C5589f1.m8194e(aVar, 1.0f), c21402m0M16766n, null);
            C5584e.j jVarM8186g = C5584e.m8186g(C0953M.m1665f(c25613qMo31819i, R.dimen.middleMargin));
            C5584e.j jVarM8186g2 = C5584e.m8186g(C0953M.m1665f(c25613qMo31819i, R.dimen.middleMargin));
            c25613qMo31819i.mo31810P(613371055);
            boolean zMo31809O5 = c25613qMo31819i.mo31809O(interfaceC25623t0) | c25613qMo31819i.mo31809O(c0683c0M1263b) | c25613qMo31819i.mo31797C(this) | c25613qMo31819i.mo31809O(interfaceC21233l) | c25613qMo31819i.mo31809O(interfaceC21222a) | c25613qMo31819i.mo31809O(interfaceC25623t0M28510c2) | c25613qMo31819i.mo31797C(context);
            Object objMo31795A7 = c25613qMo31819i.mo31795A();
            if (zMo31809O5 || objMo31795A7 == c26305a) {
                InterfaceC21233l interfaceC21233l2 = new InterfaceC21233l() { // from class: com.apple.android.music.library.fragments.K
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj) {
                        InterfaceC6912M LazyVerticalGrid = (InterfaceC6912M) obj;
                        int i12 = LibraryPinsFragment.f45101Q;
                        C19981l.m26525g(LazyVerticalGrid, "$this$LazyVerticalGrid");
                        InterfaceC25623t0 interfaceC25623t2 = interfaceC25623t0;
                        List list2 = (List) interfaceC25623t2.getValue();
                        C12724M c12724m = new C12724M(0);
                        int size = list2.size();
                        LibraryPinsFragment.C12692d c12692d = new LibraryPinsFragment.C12692d(c12724m, list2);
                        LibraryPinsFragment.C12693e c12693e = new LibraryPinsFragment.C12693e(list2);
                        Context context2 = context;
                        C0683c0 c0683c0 = c0683c0M1263b;
                        LibraryPinsFragment libraryPinsFragment = this;
                        InterfaceC21233l interfaceC21233l3 = interfaceC21233l;
                        InterfaceC21222a interfaceC21222a2 = interfaceC21222a;
                        InterfaceC25623t0 interfaceC25623t3 = interfaceC25623t0M28510c2;
                        LazyVerticalGrid.mo9303h(size, c12692d, null, c12693e, new C1852h(-1942245546, new LibraryPinsFragment.C12694f(list2, c0683c0, libraryPinsFragment, interfaceC21233l3, interfaceC21222a2, interfaceC25623t2, interfaceC25623t3, context2), true));
                        if (((Boolean) interfaceC25623t3.getValue()).booleanValue()) {
                            InterfaceC6912M.m9301c(LazyVerticalGrid, null, new C0753h(libraryPinsFragment, 4, context2), new C1852h(-865471673, libraryPinsFragment.new C12690b(), true), 5);
                        }
                        return Unit.f64582a;
                    }
                };
                c25613qMo31819i.mo31830t(interfaceC21233l2);
                objMo31795A7 = interfaceC21233l2;
            }
            c25613qMo31819i.m31917Y(false);
            C6936h.m9324a(aVar3, interfaceC4280iM25102a, c6924zM9323a, c5559t0M8444d, jVarM8186g2, jVarM8186g, null, false, null, (InterfaceC21233l) objMo31795A7, c25613qMo31819i, 0, 912);
            c25613q = c25613qMo31819i;
            c25613q.m31917Y(true);
            C23389h.m29686b(((Boolean) interfaceC25623t1.getValue()).booleanValue(), c23394mM1886i, c5620q.mo8226a(aVar, InterfaceC4274c.a.f14521b), 0L, 0L, c25613q, 64);
            c25613q.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.android.music.library.fragments.L
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int i12 = LibraryPinsFragment.f45101Q;
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    this.f45001a.m16516x1(list, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: y1 */
    public final int m16517y1(Context context) {
        Bundle arguments;
        return (getArguments() == null || (arguments = getArguments()) == null || !DialogHostFragmentKt.m15260c(arguments)) ? C7296K.m9762e(3, context, true) : context.getResources().getInteger(R.integer.playlist_flow_column_count);
    }

    /* JADX INFO: renamed from: z1 */
    public final LibraryPinsViewModel m16518z1() {
        return (LibraryPinsViewModel) this.f45102H.getValue();
    }

    /* JADX INFO: renamed from: com.apple.android.music.library.fragments.LibraryPinsFragment$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12691c implements InterfaceC25546Q {
        @Override // p984z0.InterfaceC25546Q
        public final void dispose() {
        }
    }
}
