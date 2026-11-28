package com.apple.android.music.collection.mediaapi.fragment;

import ai.C8531h;
import ai.C8535l;
import ai.C8541r;
import ai.C8543t;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import androidx.fragment.app.ActivityC9033t;
import bi.C10056H;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel;
import com.apple.android.music.common.EnumC11551N;
import com.apple.android.music.figarometrics.events.Event;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.extensions.DelegatingCollectionItemView;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.utils.ExtensionsKt;
import com.apple.mediaservices.amskit.AMSException;
import com.google.android.exoplayer2.C16311C;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19961C;
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;
import p010Aa.C0100f;
import p048C4.C0558f;
import p053C9.C0595k;
import p087E.C0911a;
import p089E1.C0953M;
import p116F7.C1322e;
import p116F7.C1329l;
import p116F7.C1335r;
import p151H0.C1853i;
import p170I.C2042A0;
import p170I.C2044B0;
import p195J3.C2454F;
import p195J3.C2495e;
import p198J6.InterfaceC2836f;
import p201J9.InterfaceC2854a;
import p212K.C2980U;
import p212K.C2991Z0;
import p212K.C3033n1;
import p212K.C3058w;
import p212K.C3065y0;
import p228Kf.C3300f;
import p292Nj.C4060K;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p292Nj.InterfaceC4124r0;
import p294O0.C4276e;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.InterfaceC4289c;
import p298O4.C4347D;
import p355Qj.InterfaceC4866h;
import p355Qj.InterfaceC4899x0;
import p361R4.C5012i;
import p368Rb.C5068n;
import p377S.C5550O0;
import p377S.C5569Y0;
import p377S.C5574a1;
import p377S.C5584e;
import p377S.C5585e0;
import p377S.C5589f1;
import p377S.C5605l;
import p377S.C5625r1;
import p377S.C5641x;
import p377S.C5647z;
import p388Sa.C5767D;
import p388Sa.C5775L;
import p389Sb.C5852E1;
import p389Sb.C5863F5;
import p389Sb.C5894K1;
import p389Sb.C5939Q4;
import p389Sb.C6124q1;
import p389Sb.C6138s1;
import p408Ta.C6429s;
import p424U5.C6625I;
import p424U5.C6630N;
import p429Ua.C6698X;
import p429Ua.C6705c;
import p438V0.C6981a0;
import p438V0.C7017y;
import p477X.C7513A;
import p477X.C7535X;
import p477X.C7541d;
import p477X.InterfaceC7551n;
import p488Xb.C7789m;
import p507Y9.C7957h;
import p508Yb.AbstractC7972f;
import p529Zb.C8264k;
import p539a0.C8365h;
import p568bc.C9916a;
import p568bc.C9922g;
import p568bc.C9927l;
import p757m1.C20534n0;
import p757m1.InterfaceC20508a0;
import p776n7.C20765a;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p808p1.C21471o0;
import p808p1.InterfaceC21430a1;
import p808p1.InterfaceC21481r1;
import p888u1.C23398c;
import p920w0.C23973P3;
import p920w0.C23984R1;
import p920w0.C23995S5;
import p920w0.C23996T;
import p920w0.C24206u5;
import p921w1.C24281v;
import p943x2.C24861E;
import p943x2.C24873Q;
import p943x2.C24875T;
import p984z0.C25512C0;
import p984z0.C25519E1;
import p984z0.C25528H1;
import p984z0.C25549S;
import p984z0.C25550S0;
import p984z0.C25551T;
import p984z0.C25555V;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25546Q;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;
import p985z1.C25665X;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u000f²\u0006\u000e\u0010\u0006\u001a\u00020\u00058\n@\nX\u008a\u008e\u0002²\u0006\f\u0010\u0007\u001a\u00020\u00058\nX\u008a\u0084\u0002²\u0006\f\u0010\t\u001a\u00020\b8\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u000b\u001a\u00020\n8\n@\nX\u008a\u008e\u0002²\u0006\u0014\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f8\nX\u008a\u0084\u0002²\u0006\f\u0010\u0007\u001a\u00020\u00058\nX\u008a\u0084\u0002"}, m26487d2 = {"Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;", "LYb/f;", "<init>", "()V", "d", "", AMSException.ErrorDescription, "title", "LV0/y;", "firstTrackColor", "", "saveClicked", "", "Ln7/a$a;", "coversData", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class PlaylistEditCoverFragment extends AbstractC7972f {

    /* JADX INFO: renamed from: g */
    public static final HashMap<String, String> f40012g = C10056H.m14323r(new Pair(Event.PAGE_TYPE, "MetadataEditor"));

    /* JADX INFO: renamed from: d */
    public C6138s1 f40016d;

    /* JADX INFO: renamed from: a */
    public final C25512C0 f40013a = C0558f.m1093h(Boolean.FALSE);

    /* JADX INFO: renamed from: b */
    public final C8543t f40014b = C8535l.m11031b(new C0100f(this, 4));

    /* JADX INFO: renamed from: c */
    public final float f40015c = C13449BR.horizontalMargin;

    /* JADX INFO: renamed from: e */
    public final String f40017e = "save_in_progress";

    /* JADX INFO: renamed from: f */
    public final String f40018f = "is_edit_fragment_present";

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10868a implements InterfaceC21222a<C7017y> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC25623t0 f40019a;

        public C10868a(InterfaceC25623t0 interfaceC25623t0) {
            this.f40019a = interfaceC25623t0;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p803oi.InterfaceC21222a
        public final C7017y invoke() {
            HashMap<String, String> map = PlaylistEditCoverFragment.f40012g;
            return new C7017y(((C7017y) this.f40019a.getValue()).f23614a);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10869b implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC25623t0<Boolean> f40020a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ PlaylistEditCoverFragment f40021b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC25623t0 f40022c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ InterfaceC25623t0<String> f40023d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC25623t0<Boolean> f40024e;

        public C10869b(InterfaceC25623t0 interfaceC25623t0, PlaylistEditCoverFragment playlistEditCoverFragment, InterfaceC25623t0 interfaceC25623t1, InterfaceC25623t0 interfaceC25623t2, InterfaceC25623t0 interfaceC25623t3) {
            this.f40020a = interfaceC25623t0;
            this.f40021b = playlistEditCoverFragment;
            this.f40022c = interfaceC25623t1;
            this.f40023d = interfaceC25623t2;
            this.f40024e = interfaceC25623t3;
        }

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                InterfaceC21430a1 interfaceC21430a1 = (InterfaceC21430a1) interfaceC25604n2.mo31835y(C21471o0.f69659p);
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
                C25551T c25551t = C6698X.f22675a;
                C6698X.m9048c(((C6705c) interfaceC25604n2.mo31835y(c25551t)).f22708b, ((C6705c) interfaceC25604n2.mo31835y(c25551t)).f22709c, false, interfaceC25604n2, 0, 4);
                ArrayList arrayList = new ArrayList();
                PlaylistEditCoverFragment playlistEditCoverFragment = this.f40021b;
                InterfaceC25623t0 interfaceC25623t0 = this.f40022c;
                InterfaceC25623t0<Boolean> interfaceC25623t1 = this.f40020a;
                InterfaceC25623t0<String> interfaceC25623t2 = this.f40023d;
                arrayList.add(C1853i.m3073c(1000108845, true, new C11027u0(interfaceC21430a1, playlistEditCoverFragment, interfaceC25623t0, interfaceC25623t1, interfaceC25623t2), interfaceC25604n2));
                InterfaceC4280i interfaceC4280iM8193d = C5589f1.m8193d(aVar, 1.0f);
                long j10 = C7017y.f23611h;
                C23973P3.m30318a(interfaceC4280iM8193d, C1853i.m3073c(-54175909, true, new C11033w0(playlistEditCoverFragment, arrayList, interfaceC25623t2), interfaceC25604n2), null, null, null, 0, j10, j10, null, C1853i.m3073c(1490253798, true, new C11036x0(playlistEditCoverFragment, interfaceC25623t2, this.f40024e, interfaceC25623t1), interfaceC25604n2), interfaceC25604n2, 819462198, 316);
                interfaceC25604n2.mo31810P(893975764);
                if (interfaceC25623t1.getValue().booleanValue()) {
                    C5852E1.m8325a(null, interfaceC25604n2, 0, 1);
                }
                interfaceC25604n2.mo31804J();
                interfaceC25604n2.mo31831u();
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10871d {

        /* JADX INFO: renamed from: a */
        public static final float f40025a = 14;

        /* JADX INFO: renamed from: b */
        public static final float f40026b = 25;

        /* JADX INFO: renamed from: c */
        public static final float f40027c = 40;

        /* JADX INFO: renamed from: d */
        public static final float f40028d = 9;
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment$e */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment$onCreateView$1", m24904f = "PlaylistEditCoverFragment.kt", m24905l = {C13449BR.genre}, m24906m = "invokeSuspend")
    public static final class C10872e extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f40029a;

        /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment$e$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC4866h {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ PlaylistEditCoverFragment f40031a;

            public a(PlaylistEditCoverFragment playlistEditCoverFragment) {
                this.f40031a = playlistEditCoverFragment;
            }

            @Override // p355Qj.InterfaceC4866h
            public final Object emit(Object obj, Continuation continuation) {
                MediaEntity mediaEntityMo3686k;
                CollectionItemView collectionItemView;
                if (((Boolean) obj).booleanValue()) {
                    HashMap<String, String> map = PlaylistEditCoverFragment.f40012g;
                    PlaylistEditCoverFragment playlistEditCoverFragment = this.f40031a;
                    PlaylistEditViewModel.populateCoversData$default(playlistEditCoverFragment.m15511x1(), false, 1, null);
                    InterfaceC2854a playlistEditSession = playlistEditCoverFragment.m15511x1().getPlaylistEditSession();
                    if (playlistEditSession != null && (mediaEntityMo3686k = playlistEditSession.mo3686k(0)) != null && (collectionItemView = mediaEntityMo3686k.toCollectionItemView(null)) != null) {
                        DelegatingCollectionItemView delegatingCollectionItemView = new DelegatingCollectionItemView(collectionItemView);
                        EnumC11551N.INSTANCE.m15830w(delegatingCollectionItemView);
                        delegatingCollectionItemView.getLiveImageUrls().observe(playlistEditCoverFragment.getViewLifecycleOwner(), new PlaylistEditCoverFragment$sam$androidx_lifecycle_Observer$0(new C7957h(collectionItemView, 1, playlistEditCoverFragment)));
                        delegatingCollectionItemView.notifyInitialImageUrl();
                    }
                }
                return Unit.f64582a;
            }
        }

        public C10872e(Continuation<? super C10872e> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PlaylistEditCoverFragment.this.new C10872e(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C10872e) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f40029a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                HashMap<String, String> map = PlaylistEditCoverFragment.f40012g;
                PlaylistEditCoverFragment playlistEditCoverFragment = PlaylistEditCoverFragment.this;
                InterfaceC4899x0<Boolean> data = playlistEditCoverFragment.m15511x1().getData();
                a aVar = new a(playlistEditCoverFragment);
                this.f40029a = 1;
                if (data.collect(aVar, this) == enumC18475a) {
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

    /* JADX INFO: renamed from: w1 */
    public static final void m15506w1(PlaylistEditCoverFragment playlistEditCoverFragment, String str, String str2, InterfaceC25623t0 interfaceC25623t0) {
        InterfaceC2854a playlistEditSession;
        if (str != null && (playlistEditSession = playlistEditCoverFragment.m15511x1().getPlaylistEditSession()) != null) {
            playlistEditSession.setPlaylistProperty(InterfaceC2836f.a.PLAYLIST_ARTWORK_URL, str);
        }
        InterfaceC4124r0 interfaceC4124r0OnSavePlaylist = playlistEditCoverFragment.m15511x1().onSavePlaylist(str2);
        interfaceC25623t0.setValue(Boolean.valueOf(interfaceC4124r0OnSavePlaylist.isActive()));
        interfaceC4124r0OnSavePlaylist.mo6129G(new C5012i(playlistEditCoverFragment, 4));
    }

    @Override // p508Yb.AbstractC7972f
    public final void PageContent(InterfaceC25604n interfaceC25604n, int i10) {
        interfaceC25604n.mo31810P(749690295);
        interfaceC25604n.mo31810P(-1005124580);
        Object objMo31795A = interfaceC25604n.mo31795A();
        Object obj = InterfaceC25604n.a.f87992a;
        if (objMo31795A == obj) {
            objMo31795A = C0558f.m1093h(Boolean.FALSE);
            interfaceC25604n.mo31830t(objMo31795A);
        }
        InterfaceC25623t0 interfaceC25623t0 = (InterfaceC25623t0) objMo31795A;
        Object objM3c = C0001b.m3c(interfaceC25604n, -1005122569);
        if (objM3c == obj) {
            String newDescription = m15511x1().getNewDescription();
            if (newDescription == null) {
                newDescription = "";
            }
            objM3c = C0558f.m1093h(newDescription);
            interfaceC25604n.mo31830t(objM3c);
        }
        InterfaceC25623t0 interfaceC25623t1 = (InterfaceC25623t0) objM3c;
        interfaceC25604n.mo31804J();
        InterfaceC25623t0 interfaceC25623t0M1089c = C0558f.m1089c(m15511x1().getTitleToShow(), interfaceC25604n);
        InterfaceC25623t0 interfaceC25623t0M1089c2 = C0558f.m1089c(m15511x1().getFirstTrackColor(), interfaceC25604n);
        Unit unit = Unit.f64582a;
        interfaceC25604n.mo31810P(-1005115174);
        Object objMo31795A2 = interfaceC25604n.mo31795A();
        if (objMo31795A2 == obj) {
            objMo31795A2 = new C5767D(2);
            interfaceC25604n.mo31830t(objMo31795A2);
        }
        interfaceC25604n.mo31804J();
        C25555V.m31750c(unit, (InterfaceC21233l) objMo31795A2, interfaceC25604n);
        interfaceC25604n.mo31810P(-1005105896);
        Object objMo31795A3 = interfaceC25604n.mo31795A();
        if (objMo31795A3 == obj) {
            objMo31795A3 = this.f40013a;
            interfaceC25604n.mo31830t(objMo31795A3);
        }
        InterfaceC25623t0 interfaceC25623t2 = (InterfaceC25623t0) objMo31795A3;
        interfaceC25604n.mo31804J();
        interfaceC25604n.mo31810P(-1005103041);
        boolean zMo31797C = interfaceC25604n.mo31797C(this);
        Object objMo31795A4 = interfaceC25604n.mo31795A();
        if (zMo31797C || objMo31795A4 == obj) {
            objMo31795A4 = new C1329l(this, 4);
            interfaceC25604n.mo31830t(objMo31795A4);
        }
        InterfaceC21222a interfaceC21222a = (InterfaceC21222a) objMo31795A4;
        interfaceC25604n.mo31804J();
        interfaceC25604n.mo31810P(-1005101011);
        boolean zMo31809O = interfaceC25604n.mo31809O(interfaceC25623t0M1089c2);
        Object objMo31795A5 = interfaceC25604n.mo31795A();
        if (zMo31809O || objMo31795A5 == obj) {
            objMo31795A5 = new C10868a(interfaceC25623t0M1089c2);
            interfaceC25604n.mo31830t(objMo31795A5);
        }
        interfaceC25604n.mo31804J();
        C6698X.m9047b(interfaceC21222a, (InterfaceC21222a) objMo31795A5, C1853i.m3073c(-633211759, true, new C10869b(interfaceC25623t0, this, interfaceC25623t0M1089c, interfaceC25623t1, interfaceC25623t2), interfaceC25604n), interfaceC25604n, C13449BR.showDescription);
        interfaceC25604n.mo31804J();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPageId() {
        return m15511x1().getMetricsPageId();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPageType() {
        return "MetadataEditor";
    }

    @Override // p508Yb.AbstractC7972f
    public final boolean isDarkTheme(InterfaceC25604n interfaceC25604n, int i10) {
        interfaceC25604n.mo31810P(1059933132);
        interfaceC25604n.mo31804J();
        return true;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a
    public final boolean onBackPressed() {
        m15512y1(null);
        return true;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f40016d = C6124q1.m8437a(this, "temp_playlist_image_upload.png", getString(R.string.edit_user_playlist_actionbartitle), new C3033n1(this, 3), null, null, 24);
    }

    @Override // p508Yb.AbstractC7972f, com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        C19981l.m26525g(inflater, "inflater");
        C4101g.m6221c(C0911a.m1575g(this), null, null, new C10872e(null), 3);
        return super.onCreateView(inflater, viewGroup, bundle);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onDestroyView() {
        Window window;
        super.onDestroyView();
        ActivityC9033t activity = getActivity();
        if (activity == null || (window = activity.getWindow()) == null) {
            return;
        }
        window.setNavigationBarContrastEnforced(false);
        C24875T.m30975a(window, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onSaveInstanceState(Bundle outState) {
        boolean z10;
        C19981l.m26525g(outState, "outState");
        super.onSaveInstanceState(outState);
        outState.putBoolean(this.f40017e, ((Boolean) this.f40013a.getValue()).booleanValue());
        try {
            C0953M.m1666g(this).f14923b.m7306e(R.id.action_new_playlist);
            z10 = true;
        } catch (IllegalArgumentException unused) {
            z10 = false;
        }
        outState.putBoolean(this.f40018f, z10);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onViewCreated(View view, Bundle bundle) {
        Window window;
        int i10 = 3;
        C19981l.m26525g(view, "view");
        super.onViewCreated(view, bundle);
        ActivityC9033t activity = getActivity();
        if (activity != null && (window = activity.getWindow()) != null) {
            C24875T.m30975a(window, false);
            window.setNavigationBarContrastEnforced(true);
            C2454F c2454f = new C2454F(3);
            WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
            C24861E.d.m30944m(view, c2454f);
        }
        m15511x1().getStartEditSessionLiveData().observe(getViewLifecycleOwner(), new PlaylistEditCoverFragment$sam$androidx_lifecycle_Observer$0(new C4347D(this, i10)));
        m15511x1().getEndEditSessionLiveData().observe(getViewLifecycleOwner(), new PlaylistEditCoverFragment$sam$androidx_lifecycle_Observer$0(new C6630N(this, 2)));
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final void onViewStateRestored(Bundle bundle) {
        super.onViewStateRestored(bundle);
        boolean z10 = false;
        if (bundle != null ? bundle.getBoolean(this.f40017e, false) : false) {
            Boolean boolValueOf = bundle != null ? Boolean.valueOf(bundle.getBoolean(this.f40018f, false)) : null;
            InterfaceC4124r0 playlistSaveJob = m15511x1().getPlaylistSaveJob();
            if (playlistSaveJob != null && playlistSaveJob.isActive()) {
                z10 = true;
            }
            if (!z10) {
                m15512y1(boolValueOf);
                return;
            }
            InterfaceC4124r0 playlistSaveJob2 = m15511x1().getPlaylistSaveJob();
            if (playlistSaveJob2 != null) {
                playlistSaveJob2.mo6129G(new C10996k0(this, 0, boolValueOf));
            }
        }
    }

    /* JADX INFO: renamed from: s1 */
    public final void m15507s1(final C20765a.a aVar, final int i10, final C7541d c7541d, final boolean z10, final InterfaceC21233l interfaceC21233l, InterfaceC25604n interfaceC25604n, final int i11) {
        int i12;
        PlaylistEditCoverFragment playlistEditCoverFragment;
        C25613q c25613q;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(458473933);
        if ((i11 & 6) == 0) {
            i12 = (c25613qMo31819i.mo31797C(aVar) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= c25613qMo31819i.mo31815e(i10) ? 32 : 16;
        }
        if ((i11 & C13449BR.showDescription) == 0) {
            i12 |= c25613qMo31819i.mo31809O(c7541d) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i12 |= c25613qMo31819i.mo31813c(z10) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i11 & 24576) == 0) {
            i12 |= c25613qMo31819i.mo31797C(interfaceC21233l) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i11) == 0) {
            playlistEditCoverFragment = this;
            i12 |= c25613qMo31819i.mo31797C(playlistEditCoverFragment) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
        } else {
            playlistEditCoverFragment = this;
        }
        if ((i12 & 74899) == 74898 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            c25613q = c25613qMo31819i;
        } else {
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a) {
                C25549S c25549s = C25555V.f87862a;
                objMo31795A = C2044B0.m3392f(c25613qMo31819i.mo31826p(), c25613qMo31819i);
            }
            InterfaceC4052G interfaceC4052G = (InterfaceC4052G) objMo31795A;
            String string = null;
            if (i10 == 0) {
                Context context = playlistEditCoverFragment.getContext();
                if (context != null) {
                    string = context.getString(R.string.accessibility_choose_custom_cover);
                }
            } else {
                Context context2 = playlistEditCoverFragment.getContext();
                if (context2 != null) {
                    string = context2.getString(R.string.accessibility_cover_page, Integer.valueOf(i10 + 1), Integer.valueOf(c7541d.mo9986o()));
                }
            }
            InterfaceC4280i.a aVar2 = InterfaceC4280i.a.f14547a;
            c25613qMo31819i.mo31810P(1775181662);
            boolean zMo31809O = c25613qMo31819i.mo31809O(string);
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (zMo31809O || objMo31795A2 == c26305a) {
                objMo31795A2 = new C5775L(string, 3);
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            c25613qMo31819i.m31917Y(false);
            c25613q = c25613qMo31819i;
            C23996T.m30327a(C24281v.m30492a(aVar2, (InterfaceC21233l) objMo31795A2), null, null, null, null, C1853i.m3073c(-693396069, true, new C11009o0(playlistEditCoverFragment, i10, interfaceC4052G, c7541d, aVar, z10, interfaceC21233l), c25613qMo31819i), c25613q, 196608, 30);
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.android.music.collection.mediaapi.fragment.j0
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    InterfaceC25604n interfaceC25604n2 = (InterfaceC25604n) obj;
                    ((Integer) obj2).getClass();
                    HashMap<String, String> map = PlaylistEditCoverFragment.f40012g;
                    int iM16738m = C13017o.m16738m(i11 | 1);
                    this.f40370a.m15507s1(aVar, i10, c7541d, z10, interfaceC21233l, interfaceC25604n2, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:78:0x038d  */
    /* JADX WARN: Code duplicated, block: B:80:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: t1 */
    public final void m15508t1(final String description, final InterfaceC21233l onCoverSelected, final InterfaceC21233l onCoverSaved, final InterfaceC21233l onSetDescription, final boolean z10, InterfaceC25604n interfaceC25604n, final int i10) {
        C25550S0 c25550s0M31919a0;
        C19981l.m26525g(description, "description");
        C19981l.m26525g(onCoverSelected, "onCoverSelected");
        C19981l.m26525g(onCoverSaved, "onCoverSaved");
        C19981l.m26525g(onSetDescription, "onSetDescription");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-712542073);
        int i11 = i10 | (c25613qMo31819i.mo31809O(description) ? 32 : 16) | (c25613qMo31819i.mo31797C(onCoverSelected) ? 256 : 128) | (c25613qMo31819i.mo31797C(onCoverSaved) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c25613qMo31819i.mo31813c(z10) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE) | (c25613qMo31819i.mo31797C(this) ? 1048576 : 524288);
        if ((599187 & i11) != 599186 || !c25613qMo31819i.mo31820j()) {
            if (((Boolean) C0558f.m1089c(m15511x1().getData(), c25613qMo31819i).getValue()).booleanValue()) {
                float fM19316v = ExtensionsKt.m19316v(c25613qMo31819i, (int) (((InterfaceC21481r1) c25613qMo31819i.mo31835y(C21471o0.f69663t)).mo28150a() >> 32));
                InterfaceC4289c interfaceC4289c = (InterfaceC4289c) c25613qMo31819i.mo31835y(C21471o0.f69651h);
                C25519E1 c25519e1 = C5068n.f17224c;
                float f10 = ((C9927l) c25613qMo31819i.mo31835y(c25519e1)).f36375g;
                C19961C c19961c = new C19961C();
                float f11 = this.f40015c;
                c19961c.f64584a = (fM19316v - f11) / 2;
                InterfaceC25623t0 interfaceC25623t0M1089c = C0558f.m1089c(m15511x1().getArtworkCovers(), c25613qMo31819i);
                int currentCoverIndex = m15511x1().getCurrentCoverIndex();
                c25613qMo31819i.mo31810P(1708965611);
                boolean zMo31809O = c25613qMo31819i.mo31809O(interfaceC25623t0M1089c);
                Object objMo31795A = c25613qMo31819i.mo31795A();
                InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
                if (zMo31809O || objMo31795A == c26305a) {
                    objMo31795A = new C2042A0(interfaceC25623t0M1089c, 6);
                    c25613qMo31819i.mo31830t(objMo31795A);
                }
                c25613qMo31819i.m31917Y(false);
                C7541d c7541dM9994b = C7535X.m9994b((InterfaceC21222a) objMo31795A, currentCoverIndex, c25613qMo31819i, 0);
                Long lValueOf = Long.valueOf(m15511x1().getPid());
                c25613qMo31819i.mo31810P(1708968401);
                boolean zMo31797C = c25613qMo31819i.mo31797C(this);
                Object objMo31795A2 = c25613qMo31819i.mo31795A();
                if (zMo31797C || objMo31795A2 == c26305a) {
                    objMo31795A2 = new C1322e(this, 3);
                    c25613qMo31819i.mo31830t(objMo31795A2);
                }
                c25613qMo31819i.m31917Y(false);
                C25555V.m31750c(lValueOf, (InterfaceC21233l) objMo31795A2, c25613qMo31819i);
                c25613qMo31819i.mo31810P(1708973991);
                boolean zMo31809O2 = c25613qMo31819i.mo31809O(c7541dM9994b) | ((i11 & 896) == 256);
                Object objMo31795A3 = c25613qMo31819i.mo31795A();
                if (zMo31809O2 || objMo31795A3 == c26305a) {
                    objMo31795A3 = new C11012p0(c7541dM9994b, onCoverSelected, null);
                    c25613qMo31819i.mo31830t(objMo31795A3);
                }
                c25613qMo31819i.m31917Y(false);
                C25555V.m31754g(c7541dM9994b, (InterfaceC21237p) objMo31795A3, c25613qMo31819i);
                InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
                C4276e.a aVar2 = InterfaceC4274c.a.f14533n;
                InterfaceC4280i interfaceC4280iM8194e = C5589f1.m8194e(new C5585e0(aVar2), 1.0f);
                c25613qMo31819i.mo31810P(1708985642);
                Object objMo31795A4 = c25613qMo31819i.mo31795A();
                if (objMo31795A4 == c26305a) {
                    objMo31795A4 = new C3065y0(3);
                    c25613qMo31819i.mo31830t(objMo31795A4);
                }
                c25613qMo31819i.m31917Y(false);
                C7513A.m9964a(c7541dM9994b, C20534n0.m27074a(C24281v.m30493b(interfaceC4280iM8194e, false, (InterfaceC21233l) objMo31795A4), new C10968d0(0, c19961c, interfaceC4289c, this)), C5550O0.m8143a(c19961c.f64584a, 2), new InterfaceC7551n.a(f11), 1, f10, null, null, false, null, null, null, null, C1853i.m3073c(-706050909, true, new C11015q0(this, c7541dM9994b, z10, currentCoverIndex, onCoverSaved, interfaceC25623t0M1089c), c25613qMo31819i), c25613qMo31819i, 24576, 16320);
                c25613qMo31819i = c25613qMo31819i;
                InterfaceC4280i interfaceC4280iM8152j = C5550O0.m8152j(aVar, ((C9927l) c25613qMo31819i.mo31835y(c25519e1)).f36375g, 0.0f, ((C9927l) c25613qMo31819i.mo31835y(c25519e1)).f36375g, 0.0f, 10);
                c25613qMo31819i.mo31810P(1709036214);
                InterfaceC4280i interfaceC4280iM8194e2 = !((C9927l) c25613qMo31819i.mo31835y(c25519e1)).f36392x ? C5589f1.m8194e(aVar, 1.0f) : C5589f1.m8208s(aVar, ((C9927l) c25613qMo31819i.mo31835y(c25519e1)).f36386r).mo6436d1(new C5585e0(aVar2));
                c25613qMo31819i.m31917Y(false);
                InterfaceC4280i interfaceC4280iMo6436d1 = interfaceC4280iM8152j.mo6436d1(interfaceC4280iM8194e2);
                m15509u1(c7541dM9994b, c25613qMo31819i, (i11 >> 15) & 112);
                InterfaceC25623t0 interfaceC25623t0M1089c2 = C0558f.m1089c(m15511x1().getTitleToShow(), c25613qMo31819i);
                c25613qMo31819i.mo31810P(1709062170);
                if (m15511x1().getIsEditMetaDataOnly()) {
                    InterfaceC4280i interfaceC4280iM8152j2 = C5550O0.m8152j(C5589f1.m8211v(C5589f1.m8213x(aVar, 2), InterfaceC4274c.a.f14530k, 2).mo6436d1(new C5585e0(aVar2)), f10, 0.0f, f10, 6, 2);
                    c25613qMo31819i.mo31810P(1709075273);
                    boolean zMo31797C2 = c25613qMo31819i.mo31797C(this);
                    Object objMo31795A5 = c25613qMo31819i.mo31795A();
                    if (zMo31797C2 || objMo31795A5 == c26305a) {
                        objMo31795A5 = new C0595k(this, 7);
                        c25613qMo31819i.mo31830t(objMo31795A5);
                    }
                    c25613qMo31819i.m31917Y(false);
                    InterfaceC4280i interfaceC4280iM30493b = C24281v.m30493b(interfaceC4280iM8152j2, false, (InterfaceC21233l) objMo31795A5);
                    String str = (String) interfaceC25623t0M1089c2.getValue();
                    C25665X c25665xM24823d = ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36247a.m24823d(c25613qMo31819i);
                    C24206u5 c24206u5M10250b = C7789m.m10250b(c25613qMo31819i);
                    C24206u5 c24206u5M30436a = c24206u5M10250b.m30436a(((-1025) & 1) != 0 ? c24206u5M10250b.f81652a : C7017y.m9469b(((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36202l, 0.7f), c24206u5M10250b.f81653b, c24206u5M10250b.f81654c, c24206u5M10250b.f81655d, c24206u5M10250b.f81656e, c24206u5M10250b.f81657f, c24206u5M10250b.f81658g, c24206u5M10250b.f81659h, c24206u5M10250b.f81660i, c24206u5M10250b.f81661j, ((-1025) & 1024) != 0 ? c24206u5M10250b.f81662k : null, c24206u5M10250b.f81663l, c24206u5M10250b.f81664m, c24206u5M10250b.f81665n, c24206u5M10250b.f81666o, c24206u5M10250b.f81667p, c24206u5M10250b.f81668q, c24206u5M10250b.f81669r, c24206u5M10250b.f81670s, c24206u5M10250b.f81671t, c24206u5M10250b.f81672u, c24206u5M10250b.f81673v, c24206u5M10250b.f81674w, c24206u5M10250b.f81675x, c24206u5M10250b.f81676y, c24206u5M10250b.f81677z, c24206u5M10250b.f81635A, c24206u5M10250b.f81636B, c24206u5M10250b.f81637C, c24206u5M10250b.f81638D, c24206u5M10250b.f81639E, c24206u5M10250b.f81640F, c24206u5M10250b.f81641G, c24206u5M10250b.f81642H, c24206u5M10250b.f81643I, c24206u5M10250b.f81644J, c24206u5M10250b.f81645K, c24206u5M10250b.f81646L, c24206u5M10250b.f81647M, c24206u5M10250b.f81648N, c24206u5M10250b.f81649O, c24206u5M10250b.f81650P, c24206u5M10250b.f81651Q);
                    c25613qMo31819i.mo31810P(1709081352);
                    boolean zMo31797C3 = c25613qMo31819i.mo31797C(this);
                    Object objMo31795A6 = c25613qMo31819i.mo31795A();
                    if (zMo31797C3 || objMo31795A6 == c26305a) {
                        objMo31795A6 = new C5894K1(this, 3);
                        c25613qMo31819i.mo31830t(objMo31795A6);
                    }
                    c25613qMo31819i.m31917Y(false);
                    C7789m.m10249a(interfaceC4280iM30493b, str, (InterfaceC21233l) objMo31795A6, c25665xM24823d, 0, null, C10820H.f39904a, false, false, false, 0, 0, null, null, c24206u5M30436a, c25613qMo31819i, 1572864, 0, 16304);
                    c25613qMo31819i = c25613qMo31819i;
                }
                c25613qMo31819i.m31917Y(false);
                m15510v1(interfaceC4280iMo6436d1, description, onSetDescription, c25613qMo31819i, (i11 & 112) | C13449BR.showDescription | ((i11 >> 9) & 7168));
                if (!m15511x1().getHidePublicSwitch()) {
                    Context context = getContext();
                    String string = context != null ? context.getString(R.string.playlist_public_label) : null;
                    boolean zBooleanValue = m15511x1().getPlaylistPublicSwitchState().getValue().booleanValue();
                    c25613qMo31819i.mo31810P(1709110158);
                    boolean zMo31797C4 = c25613qMo31819i.mo31797C(this);
                    Object objMo31795A7 = c25613qMo31819i.mo31795A();
                    if (zMo31797C4 || objMo31795A7 == c26305a) {
                        objMo31795A7 = new C5863F5(this, 5);
                        c25613qMo31819i.mo31830t(objMo31795A7);
                    }
                    c25613qMo31819i.m31917Y(false);
                    C5939Q4.m8356a(interfaceC4280iMo6436d1, string, zBooleanValue, (InterfaceC21233l) objMo31795A7, c25613qMo31819i, 0);
                }
            }
            c25550s0M31919a0 = c25613qMo31819i.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p(description, onCoverSelected, onCoverSaved, onSetDescription, z10, i10) { // from class: com.apple.android.music.collection.mediaapi.fragment.e0

                    /* JADX INFO: renamed from: b */
                    public final /* synthetic */ String f40302b;

                    /* JADX INFO: renamed from: c */
                    public final /* synthetic */ InterfaceC21233l f40303c;

                    /* JADX INFO: renamed from: d */
                    public final /* synthetic */ InterfaceC21233l f40304d;

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ InterfaceC21233l f40305e;

                    /* JADX INFO: renamed from: f */
                    public final /* synthetic */ boolean f40306f;

                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        InterfaceC25604n interfaceC25604n2 = (InterfaceC25604n) obj;
                        ((Integer) obj2).getClass();
                        HashMap<String, String> map = PlaylistEditCoverFragment.f40012g;
                        int iM16738m = C13017o.m16738m(24583);
                        this.f40301a.m15508t1(this.f40302b, this.f40303c, this.f40304d, this.f40305e, this.f40306f, interfaceC25604n2, iM16738m);
                        return Unit.f64582a;
                    }
                };
            }
        }
        c25613qMo31819i.mo31803I();
        c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(description, onCoverSelected, onCoverSaved, onSetDescription, z10, i10) { // from class: com.apple.android.music.collection.mediaapi.fragment.e0

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ String f40302b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ InterfaceC21233l f40303c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ InterfaceC21233l f40304d;

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ InterfaceC21233l f40305e;

                /* JADX INFO: renamed from: f */
                public final /* synthetic */ boolean f40306f;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    InterfaceC25604n interfaceC25604n2 = (InterfaceC25604n) obj;
                    ((Integer) obj2).getClass();
                    HashMap<String, String> map = PlaylistEditCoverFragment.f40012g;
                    int iM16738m = C13017o.m16738m(24583);
                    this.f40301a.m15508t1(this.f40302b, this.f40303c, this.f40304d, this.f40305e, this.f40306f, interfaceC25604n2, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00dc  */
    /* JADX INFO: renamed from: u1 */
    public final void m15509u1(final C7541d c7541d, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        String string;
        long jM9469b;
        InterfaceC4052G interfaceC4052G;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1287955151);
        int i12 = 4;
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31809O(c7541d) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31797C(this) ? 32 : 16;
        }
        int i13 = i11;
        if ((i13 & 19) == 18 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a) {
                C25549S c25549s = C25555V.f87862a;
                objMo31795A = C2044B0.m3392f(c25613qMo31819i.mo31826p(), c25613qMo31819i);
            }
            InterfaceC4052G interfaceC4052G2 = (InterfaceC4052G) objMo31795A;
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM8152j = C5550O0.m8152j(C5589f1.m8194e(C5589f1.m8211v(aVar, null, 3), 1.0f), 0.0f, C10871d.f40026b, 0.0f, C10871d.f40027c, 5);
            C5574a1 c5574a1M8172a = C5569Y0.m8172a(C5584e.f18976e, InterfaceC4274c.a.f14529j, c25613qMo31819i, 6);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8152j, c25613qMo31819i);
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
            c25613qMo31819i.mo31810P(567273776);
            int iMo9986o = c7541d.mo9986o();
            int i14 = 0;
            while (i14 < iMo9986o) {
                if (i14 == 0) {
                    Context context = getContext();
                    if (context != null) {
                        string = context.getString(R.string.accessibility_choose_custom_cover);
                    } else {
                        string = null;
                    }
                } else {
                    Context context2 = getContext();
                    if (context2 != null) {
                        string = context2.getString(R.string.accessibility_cover_page, Integer.valueOf(i14 + 1), Integer.valueOf(c7541d.mo9986o()));
                    } else {
                        string = null;
                    }
                }
                C5625r1 c5625r1 = new C5625r1();
                c25613qMo31819i.mo31810P(-57130293);
                boolean zMo31809O = c25613qMo31819i.mo31809O(string);
                Object objMo31795A2 = c25613qMo31819i.mo31795A();
                if (zMo31809O || objMo31795A2 == c26305a) {
                    objMo31795A2 = new C10976f0(string, 0);
                    c25613qMo31819i.mo31830t(objMo31795A2);
                }
                c25613qMo31819i.m31917Y(false);
                InterfaceC4280i interfaceC4280iM30492a = C24281v.m30492a(c5625r1, (InterfaceC21233l) objMo31795A2);
                c25613qMo31819i.mo31810P(-57124228);
                boolean zMo31797C = c25613qMo31819i.mo31797C(interfaceC4052G2) | ((i13 & 14) == i12) | c25613qMo31819i.mo31815e(i14);
                Object objMo31795A3 = c25613qMo31819i.mo31795A();
                if (zMo31797C || objMo31795A3 == c26305a) {
                    objMo31795A3 = new C8264k(i14, interfaceC4052G2, c7541d);
                    c25613qMo31819i.mo31830t(objMo31795A3);
                }
                c25613qMo31819i.m31917Y(false);
                InterfaceC4280i interfaceC4280iM4801c = C2980U.m4801c(interfaceC4280iM30492a, false, null, null, (InterfaceC21222a) objMo31795A3, 15);
                if (((Number) c7541d.f25590u.getValue()).intValue() == i14) {
                    c25613qMo31819i.mo31810P(-57114951);
                    jM9469b = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36202l;
                } else {
                    c25613qMo31819i.mo31810P(-57113074);
                    jM9469b = C7017y.m9469b(((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36202l, 0.2f);
                }
                c25613qMo31819i.m31917Y(false);
                if (i14 == 0) {
                    c25613qMo31819i.mo31810P(-1770396141);
                    interfaceC4052G = interfaceC4052G2;
                    C23984R1.m30321b(C23398c.m29691a(R.drawable.playlistcollaboration_camera_pagecontrol, c25613qMo31819i, 6), null, C5589f1.m8203n(interfaceC4280iM4801c, C10871d.f40025a), jM9469b, c25613qMo31819i, 56, 0);
                    c25613qMo31819i.m31917Y(false);
                } else {
                    interfaceC4052G = interfaceC4052G2;
                    c25613qMo31819i.mo31810P(-1770042617);
                    C5605l.m8222a(C3058w.m4886b(C3300f.m5179f(C5589f1.m8203n(interfaceC4280iM4801c, C10871d.f40028d), C8365h.f29043a), jM9469b, C6981a0.f23513a), c25613qMo31819i, 0);
                    c25613qMo31819i.m31917Y(false);
                }
                C0953M.m1662c(C5589f1.m8203n(aVar, 10), c25613qMo31819i);
                i14++;
                aVar = aVar;
                c26305a = c26305a;
                interfaceC4052G2 = interfaceC4052G;
                i12 = 4;
            }
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.android.music.collection.mediaapi.fragment.g0
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    HashMap<String, String> map = PlaylistEditCoverFragment.f40012g;
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    this.f40319a.m15509u1(c7541d, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: v1 */
    public final void m15510v1(final InterfaceC4280i interfaceC4280i, final String str, final InterfaceC21233l<? super String, Unit> interfaceC21233l, InterfaceC25604n interfaceC25604n, final int i10) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1438448046);
        int i11 = (c25613qMo31819i.mo31809O(interfaceC4280i) ? 4 : 2) | i10 | (c25613qMo31819i.mo31809O(str) ? 32 : 16);
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31797C(interfaceC21233l) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c25613qMo31819i.mo31797C(this) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        int i12 = i11;
        if ((i12 & 1171) == 1170 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            Context context = (Context) c25613qMo31819i.mo31835y(AndroidCompositionLocals_androidKt.f30409b);
            String strM3980a = C2495e.m3980a(context.getString(R.string.ploptions_description), " ", str);
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            c25613qMo31819i.mo31810P(-304865801);
            boolean zMo31809O = c25613qMo31819i.mo31809O(strM3980a);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (zMo31809O || objMo31795A == c26305a) {
                objMo31795A = new C6625I(strM3980a, 1);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iM30493b = C24281v.m30493b(aVar, true, (InterfaceC21233l) objMo31795A);
            C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14532m, c25613qMo31819i, 0);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM30493b, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(c5647zM8244a, InterfaceC21000g.a.f68445f, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613qMo31819i);
            C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            String string = context.getString(R.string.ploptions_description);
            C19981l.m26524f(string, "getString(...)");
            C25519E1 c25519e1 = C5068n.f17224c;
            InterfaceC4280i interfaceC4280iM8195f = C5589f1.m8195f(C5550O0.m8152j(interfaceC4280i, 0.0f, ((C9927l) c25613qMo31819i.mo31835y(c25519e1)).f36375g, 0.0f, 0.0f, 13), ((C9927l) c25613qMo31819i.mo31835y(c25519e1)).f36382n);
            c25613qMo31819i.mo31810P(50641627);
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (objMo31795A2 == c26305a) {
                objMo31795A2 = new C2991Z0(1);
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iM8211v = C5589f1.m8211v(C24281v.m30492a(interfaceC4280iM8195f, (InterfaceC21233l) objMo31795A2), InterfaceC4274c.a.f14530k, 2);
            C25519E1 c25519e2 = C5068n.f17225d;
            long j10 = ((C9916a) c25613qMo31819i.mo31835y(c25519e2)).f36162B;
            C25519E1 c25519e3 = C5068n.f17226e;
            C23995S5.m30325b(string, interfaceC4280iM8211v, j10, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((C9922g) c25613qMo31819i.mo31835y(c25519e3)).f36267u.m24823d(c25613qMo31819i), c25613qMo31819i, 0, 0, 131064);
            c25613qMo31819i = c25613qMo31819i;
            c25613qMo31819i.mo31810P(50652763);
            Object objMo31795A3 = c25613qMo31819i.mo31795A();
            if (objMo31795A3 == c26305a) {
                objMo31795A3 = new C10984h0(0);
                c25613qMo31819i.mo31830t(objMo31795A3);
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iM8195f2 = C5589f1.m8195f(C24281v.m30492a(interfaceC4280i, (InterfaceC21233l) objMo31795A3), ((C9927l) c25613qMo31819i.mo31835y(c25519e1)).f36382n);
            boolean z10 = !m15511x1().getIsCollaboratedPlaylist() || m15511x1().isPlaylistHost();
            C25665X c25665xM24823d = ((C9922g) c25613qMo31819i.mo31835y(c25519e3)).f36266t.m24823d(c25613qMo31819i);
            C24206u5 c24206u5M10250b = C7789m.m10250b(c25613qMo31819i);
            C24206u5 c24206u5M30436a = c24206u5M10250b.m30436a(((-1025) & 1) != 0 ? c24206u5M10250b.f81652a : ((C9916a) c25613qMo31819i.mo31835y(c25519e2)).f36202l, c24206u5M10250b.f81653b, c24206u5M10250b.f81654c, c24206u5M10250b.f81655d, c24206u5M10250b.f81656e, c24206u5M10250b.f81657f, c24206u5M10250b.f81658g, c24206u5M10250b.f81659h, c24206u5M10250b.f81660i, c24206u5M10250b.f81661j, ((-1025) & 1024) != 0 ? c24206u5M10250b.f81662k : null, c24206u5M10250b.f81663l, c24206u5M10250b.f81664m, c24206u5M10250b.f81665n, c24206u5M10250b.f81666o, c24206u5M10250b.f81667p, c24206u5M10250b.f81668q, c24206u5M10250b.f81669r, c24206u5M10250b.f81670s, c24206u5M10250b.f81671t, c24206u5M10250b.f81672u, c24206u5M10250b.f81673v, c24206u5M10250b.f81674w, c24206u5M10250b.f81675x, c24206u5M10250b.f81676y, c24206u5M10250b.f81677z, c24206u5M10250b.f81635A, c24206u5M10250b.f81636B, c24206u5M10250b.f81637C, c24206u5M10250b.f81638D, c24206u5M10250b.f81639E, c24206u5M10250b.f81640F, c24206u5M10250b.f81641G, c24206u5M10250b.f81642H, c24206u5M10250b.f81643I, c24206u5M10250b.f81644J, c24206u5M10250b.f81645K, c24206u5M10250b.f81646L, c24206u5M10250b.f81647M, c24206u5M10250b.f81648N, c24206u5M10250b.f81649O, c24206u5M10250b.f81650P, c24206u5M10250b.f81651Q);
            c25613qMo31819i.mo31810P(50661129);
            boolean z11 = (i12 & 896) == 256;
            Object objMo31795A4 = c25613qMo31819i.mo31795A();
            if (z11 || objMo31795A4 == c26305a) {
                objMo31795A4 = new C1335r(interfaceC21233l, 5);
                c25613qMo31819i.mo31830t(objMo31795A4);
            }
            c25613qMo31819i.m31917Y(false);
            C7789m.m10249a(interfaceC4280iM8195f2, str, (InterfaceC21233l) objMo31795A4, c25665xM24823d, 0, null, C10820H.f39905b, z10, false, false, 0, 0, null, null, c24206u5M30436a, c25613qMo31819i, (i12 & 112) | 1572864, 0, 16176);
            c25613qMo31819i.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.android.music.collection.mediaapi.fragment.i0
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    InterfaceC25604n interfaceC25604n2 = (InterfaceC25604n) obj;
                    ((Integer) obj2).getClass();
                    HashMap<String, String> map = PlaylistEditCoverFragment.f40012g;
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    this.f40337a.m15510v1(interfaceC4280i, str, interfaceC21233l, interfaceC25604n2, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: x1 */
    public final PlaylistEditViewModel m15511x1() {
        return (PlaylistEditViewModel) this.f40014b.getValue();
    }

    /* JADX INFO: renamed from: y1 */
    public final void m15512y1(Boolean bool) {
        boolean zBooleanValue;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            try {
                C0953M.m1666g(this).f14923b.m7306e(R.id.action_new_playlist);
                zBooleanValue = true;
            } catch (IllegalArgumentException unused) {
                zBooleanValue = false;
            }
        }
        if (!zBooleanValue) {
            m15511x1().endSession();
        }
        int integer = getResources().getInteger(R.integer.slide_animation_duration);
        C6429s.f21652a.getClass();
        C6429s.m8670g(C0911a.m1575g(this), integer);
        finish();
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10870c implements InterfaceC25546Q {
        @Override // p984z0.InterfaceC25546Q
        public final void dispose() {
        }
    }
}
