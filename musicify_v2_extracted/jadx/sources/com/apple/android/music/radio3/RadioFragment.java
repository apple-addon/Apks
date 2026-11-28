package com.apple.android.music.radio3;

import Ck.e0;
import E1.M;
import H.C1151a;
import J4.C1483x;
import N8.r;
import Yb.i;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.a0;
import androidx.lifecycle.d0;
import androidx.lifecycle.f0;
import com.apple.android.music.R;
import com.apple.android.music.common.v0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.RadioStation;
import com.apple.android.music.mediaapi.models.StationEvent;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.player.L0;
import com.apple.android.music.storeapi.model.BagConfig;
import java.lang.ref.WeakReference;
import java.time.Instant;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.n;
import p020ai.l;
import p020ai.t;
import p031b7.C3063a;
import p308oi.p;
import p308oi.q;
import p506z0.F;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0007²\u0006\f\u0010\u0006\u001a\u00020\u00058\nX\u008a\u0084\u0002"}, d2 = {"Lcom/apple/android/music/radio3/RadioFragment;", "LYb/i;", "LN8/r;", "<init>", "()V", "Lcom/apple/android/music/radio3/g;", "radioUiState", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RadioFragment extends i implements r {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f48273c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d0 f48274a = a0.a(this, G.f62970a.b(RadioViewModel.class), new b(), new c(), new d());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final t f48275b = l.b(new e0(this, 12));

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0 f48277b;

        public a(InterfaceC7000t0 interfaceC7000t0) {
            this.f48277b = interfaceC7000t0;
        }

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                int i10 = RadioFragment.f48273c;
                g gVar = (g) this.f48277b.getValue();
                interfaceC6988n2.P(-647034318);
                RadioFragment radioFragment = RadioFragment.this;
                boolean zC = interfaceC6988n2.C(radioFragment);
                Object objA = interfaceC6988n2.A();
                InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
                if (zC || objA == c0912a) {
                    com.apple.android.music.radio3.a aVar = new com.apple.android.music.radio3.a(0, radioFragment, RadioFragment.class, "onUpSellButtonClick", "onUpSellButtonClick()V", 0);
                    interfaceC6988n2.t(aVar);
                    objA = aVar;
                }
                interfaceC6988n2.J();
                p308oi.a aVar2 = (p308oi.a) ((p445vi.g) objA);
                interfaceC6988n2.P(-647032370);
                boolean zC2 = interfaceC6988n2.C(radioFragment);
                Object objA2 = interfaceC6988n2.A();
                if (zC2 || objA2 == c0912a) {
                    com.apple.android.music.radio3.b bVar = new com.apple.android.music.radio3.b(2, radioFragment, RadioFragment.class, "onHeaderClicked", "onHeaderClicked(Lcom/apple/android/music/mediaapi/models/MediaEntity;Z)V", 0);
                    interfaceC6988n2.t(bVar);
                    objA2 = bVar;
                }
                interfaceC6988n2.J();
                p pVar = (p) ((p445vi.g) objA2);
                interfaceC6988n2.P(-647030546);
                boolean zC3 = interfaceC6988n2.C(radioFragment);
                Object objA3 = interfaceC6988n2.A();
                if (zC3 || objA3 == c0912a) {
                    com.apple.android.music.radio3.c cVar = new com.apple.android.music.radio3.c(3, radioFragment, RadioFragment.class, "onLockupClicked", "onLockupClicked(ILjava/util/List;Landroid/os/Bundle;)V", 0);
                    interfaceC6988n2.t(cVar);
                    objA3 = cVar;
                }
                interfaceC6988n2.J();
                q qVar = (q) ((p445vi.g) objA3);
                interfaceC6988n2.P(-647028590);
                boolean zC4 = interfaceC6988n2.C(radioFragment);
                Object objA4 = interfaceC6988n2.A();
                if (zC4 || objA4 == c0912a) {
                    com.apple.android.music.radio3.d dVar = new com.apple.android.music.radio3.d(3, radioFragment, RadioFragment.class, "onLockupLongClicked", "onLockupLongClicked(ILjava/util/List;Landroid/os/Bundle;)V", 0);
                    interfaceC6988n2.t(dVar);
                    objA4 = dVar;
                }
                interfaceC6988n2.J();
                q qVar2 = (q) ((p445vi.g) objA4);
                interfaceC6988n2.P(-647026445);
                boolean zC5 = interfaceC6988n2.C(radioFragment);
                Object objA5 = interfaceC6988n2.A();
                if (zC5 || objA5 == c0912a) {
                    objA5 = new C3063a(radioFragment, 7);
                    interfaceC6988n2.t(objA5);
                }
                interfaceC6988n2.J();
                f.a(gVar, aVar2, pVar, qVar, qVar2, (p308oi.a) objA5, radioFragment.getMixedContentLockupFactory(), interfaceC6988n2, 0);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends n implements p308oi.a<f0> {
        public b() {
            super(0);
        }

        @Override // p308oi.a
        public final f0 invoke() {
            return RadioFragment.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends n implements p308oi.a<p374s3.a> {
        public c() {
            super(0);
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
            return RadioFragment.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends n implements p308oi.a<androidx.lifecycle.e0.c> {
        public d() {
            super(0);
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
            androidx.lifecycle.e0.c defaultViewModelProviderFactory = RadioFragment.this.requireActivity().getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.l.f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    @Override // N8.r
    public final String F0() {
        return t1().getPageRecoId();
    }

    @Override // Yb.f
    public final void PageContent(InterfaceC6988n interfaceC6988n, int i10) {
        interfaceC6988n.P(674125591);
        InterfaceC7000t0 interfaceC7000t0C = p333q3.b.c(t1().getRadioUiStateFlow(), interfaceC6988n);
        ((g) interfaceC7000t0C.getValue()).toString();
        F.a(Rb.n.f17013h.b(getLockupFactory()), H0.i.c(1078049367, true, new a(interfaceC7000t0C), interfaceC6988n), interfaceC6988n, 56);
        interfaceC6988n.J();
    }

    @Override // Yb.i
    public final Zb.g getLockupFactory() {
        return (Zb.g) this.f48275b.getValue();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPageContext() {
        return "Radio";
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final HashMap<String, Object> getMetricPageDetails() {
        HashMap<String, Object> map = new HashMap<>();
        HashMap<String, Object> metricPageDetails = super.getMetricPageDetails();
        if (metricPageDetails == null) {
            metricPageDetails = null;
        }
        if (metricPageDetails != null) {
            for (Map.Entry<String, Object> entry : metricPageDetails.entrySet()) {
                if (entry.getKey() != null) {
                    String key = entry.getKey();
                    Object value = entry.getValue();
                    if (key != null && value != null) {
                        map.put(key.toString(), value.toString());
                    }
                }
            }
        }
        map.put(Relationship.GROUPING_RELATIONSHIP_KEY, "Radio");
        return map;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPageId() {
        String pageId = t1().getPageId();
        return pageId == null ? "MusicBrowseNavigation" : pageId;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPageType() {
        return "Genre";
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPageUrl() {
        String path = getPath();
        return path == null ? "" : path;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final int getOptionsMenuLayout() {
        return R.menu.app_bar_main;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    /* JADX INFO: renamed from: getPageUrl */
    public final String getPath() {
        String mediaApiDefaultDomain;
        BagConfig bagConfigB = C1151a.b();
        if (bagConfigB == null || (mediaApiDefaultDomain = bagConfigB.getMediaApiDefaultDomain()) == null) {
            mediaApiDefaultDomain = "amp-api.music.apple.com";
        }
        String rootUrl = t1().getRootUrl();
        if (rootUrl != null) {
            return new Uri.Builder().scheme("https").authority(mediaApiDefaultDomain).path(rootUrl).build().toString();
        }
        return null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final boolean isMetricImpressionEnabled() {
        return true;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p182ia.a.InterfaceC0705a
    public final void onBrowserConnected(C1483x mediaBrowser) {
        kotlin.jvm.internal.l.g(mediaBrowser, "mediaBrowser");
        Bundle arguments = getArguments();
        if (arguments == null) {
            return;
        }
        Iterator<String> it = arguments.keySet().iterator();
        while (it.hasNext()) {
            Objects.toString(arguments.get(it.next()));
        }
        String string = arguments.getString("intent_key_play_content_url");
        if (string != null) {
            if (t1().shouldUseDirectPlay(string)) {
                Context contextRequireContext = requireContext();
                kotlin.jvm.internal.l.f(contextRequireContext, "requireContext(...)");
                L0.J(contextRequireContext, string);
            }
            arguments.putString("intent_key_play_content_url", null);
        }
    }

    @Override // Yb.f, com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        kotlin.jvm.internal.l.g(inflater, "inflater");
        setPlayActivityFeatureName("radio");
        return super.onCreateView(inflater, viewGroup, bundle);
    }

    @Override // Yb.i
    public final void onLockupClicked(int i10, List<? extends MediaEntity> entities, Bundle bundle) {
        MediaEntity mediaEntity;
        Map<String, Relationship> relationships;
        Relationship relationship;
        MediaEntity[] entities2;
        Relationship relationship2;
        MediaEntity[] entities3;
        String endTime;
        String startTime;
        kotlin.jvm.internal.l.g(entities, "entities");
        MediaEntity mediaEntity2 = entities.get(i10);
        if (bundle != null && bundle.getInt("key_parent_fc_kind") == 488) {
            Map<String, Relationship> relationships2 = mediaEntity2.getRelationships();
            MediaEntity mediaEntity3 = null;
            if (relationships2 != null && (relationship2 = relationships2.get(RadioStation.Relationship.EVENTS)) != null && (entities3 = relationship2.getEntities()) != null) {
                int length = entities3.length;
                int i11 = 0;
                while (true) {
                    if (i11 < length) {
                        mediaEntity = entities3[i11];
                        Attributes attributes = mediaEntity.getAttributes();
                        Instant instant = (attributes == null || (startTime = attributes.getStartTime()) == null) ? null : Instant.parse(startTime);
                        Attributes attributes2 = mediaEntity.getAttributes();
                        Instant instant2 = (attributes2 == null || (endTime = attributes2.getEndTime()) == null) ? null : Instant.parse(endTime);
                        Instant instantNow = Instant.now();
                        if (instant != null && instant2 != null && (instantNow.equals(instant) || (instantNow.isAfter(instant) && instantNow.isBefore(instant2)))) {
                            break;
                        } else {
                            i11++;
                        }
                    } else {
                        mediaEntity = null;
                        break;
                    }
                }
            } else {
                mediaEntity = null;
                break;
            }
            StationEvent stationEvent = mediaEntity instanceof StationEvent ? (StationEvent) mediaEntity : null;
            if (stationEvent != null && (relationships = stationEvent.getRelationships()) != null && (relationship = relationships.get("curator")) != null && (entities2 = relationship.getEntities()) != null) {
                mediaEntity3 = (MediaEntity) p042bi.n.S(entities2);
            }
            if (mediaEntity3 != null && mediaEntity2.getType() != null) {
                Bundle bundle2 = new Bundle();
                bundle2.putString("adamId", mediaEntity3.getId());
                bundle2.putString("url", mediaEntity3.getUrl());
                bundle2.putInt("intent_key_content_type", 12);
                M9.p.p(M.g(this), R.id.curator_label_fragment, bundle2, null, null, 12);
            }
        }
        super.onLockupClicked(i10, entities, bundle);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x004c  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    @Override // Yb.i
    public final void onLockupLongClicked(int i10, List<? extends MediaEntity> entities, Bundle bundle) {
        Relationship relationship;
        MediaEntity[] entities2;
        boolean zIsBefore;
        String endTime;
        Instant instant;
        kotlin.jvm.internal.l.g(entities, "entities");
        MediaEntity mediaEntity = entities.get(i10);
        Map<String, Relationship> relationships = mediaEntity.getRelationships();
        ?? r10 = 0;
        r10 = 0;
        r10 = 0;
        boolean z10 = false;
        if (relationships != null && (relationship = relationships.get(RadioStation.Relationship.EVENTS)) != null && (entities2 = relationship.getEntities()) != null) {
            ArrayList arrayList = new ArrayList();
            for (MediaEntity mediaEntity2 : entities2) {
                Attributes attributes = mediaEntity2.getAttributes();
                if (attributes == null || (endTime = attributes.getEndTime()) == null) {
                    zIsBefore = false;
                } else {
                    try {
                        instant = Instant.parse(endTime);
                    } catch (Exception unused) {
                        instant = null;
                    }
                    if (instant == null) {
                        zIsBefore = false;
                    } else {
                        zIsBefore = Instant.now().isBefore(instant);
                    }
                }
                if (zIsBefore) {
                    arrayList.add(mediaEntity2);
                }
            }
            r10 = (MediaEntity[]) arrayList.toArray(new MediaEntity[0]);
        }
        if (r10 != 0) {
            if (!(r10.length == 0)) {
                z10 = true;
            }
        }
        if (z10) {
            Bundle bundle2 = bundle;
            if (bundle == null) {
                bundle2 = new Bundle();
            }
            Bundle bundle3 = new Bundle(bundle2);
            bundle3.putSerializable("key_multiply_radio_upcoming_shows", r10);
            bundle3.putString("key_id", mediaEntity.getId());
            bundle = bundle3;
        }
        getViewController().E0(mediaEntity, p042bi.G.o(new Pair(Integer.valueOf(R.id.nav_controller_view_tag), new WeakReference(M.g(this)))), i10, bundle);
    }

    @Override // com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onStart() {
        super.onStart();
        setPlayActivityFeatureName("radio");
        reload();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onSubscriptionStatusUpdateEvent(I7.b e10) {
        kotlin.jvm.internal.l.g(e10, "e");
        super.onSubscriptionStatusUpdateEvent(e10);
        reload();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void refreshViews() {
        reload();
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final void reload() {
        t1().reload();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void reloadFromFavoriteUpdateEvent(v0 newFavoriteStateItem) {
        kotlin.jvm.internal.l.g(newFavoriteStateItem, "newFavoriteStateItem");
        reload();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void reloadViews() {
        reload();
    }

    public final RadioViewModel t1() {
        return (RadioViewModel) this.f48274a.getValue();
    }
}
