package com.apple.android.music.radio3;

import ai.C8535l;
import ai.C8543t;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.C9009a0;
import androidx.lifecycle.C9163d0;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import bi.C10055G;
import bi.C10075n;
import com.apple.android.music.R;
import com.apple.android.music.common.C11954v0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.RadioStation;
import com.apple.android.music.mediaapi.models.StationEvent;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.player.C13606L0;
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
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p064Ck.C0687e0;
import p089E1.C0953M;
import p150H.C1787a;
import p151H0.C1853i;
import p178I7.C2315b;
import p196J4.C2806x;
import p262M9.C3671p;
import p282N8.InterfaceC3946r;
import p368Rb.C5068n;
import p508Yb.AbstractC7975i;
import p529Zb.InterfaceC8260g;
import p565b7.C9820a;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p824q3.C21844b;
import p865s3.AbstractC23015a;
import p984z0.C25520F;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;
import vi.InterfaceC23818g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0007²\u0006\f\u0010\u0006\u001a\u00020\u00058\nX\u008a\u0084\u0002"}, m26487d2 = {"Lcom/apple/android/music/radio3/RadioFragment;", "LYb/i;", "LN8/r;", "<init>", "()V", "Lcom/apple/android/music/radio3/g;", "radioUiState", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class RadioFragment extends AbstractC7975i implements InterfaceC3946r {

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ int f49574c = 0;

    /* JADX INFO: renamed from: a */
    public final C9163d0 f49575a = C9009a0.m12306a(this, C19965G.f64588a.mo26494b(RadioViewModel.class), new C14272b(), new C14273c(), new C14274d());

    /* JADX INFO: renamed from: b */
    public final C8543t f49576b = C8535l.m11031b(new C0687e0(this, 12));

    /* JADX INFO: renamed from: com.apple.android.music.radio3.RadioFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14271a implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC25623t0 f49578b;

        public C14271a(InterfaceC25623t0 interfaceC25623t0) {
            this.f49578b = interfaceC25623t0;
        }

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                int i10 = RadioFragment.f49574c;
                InterfaceC14299g interfaceC14299g = (InterfaceC14299g) this.f49578b.getValue();
                interfaceC25604n2.mo31810P(-647034318);
                RadioFragment radioFragment = RadioFragment.this;
                boolean zMo31797C = interfaceC25604n2.mo31797C(radioFragment);
                Object objMo31795A = interfaceC25604n2.mo31795A();
                InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
                if (zMo31797C || objMo31795A == c26305a) {
                    C14293a c14293a = new C14293a(0, radioFragment, RadioFragment.class, "onUpSellButtonClick", "onUpSellButtonClick()V", 0);
                    interfaceC25604n2.mo31830t(c14293a);
                    objMo31795A = c14293a;
                }
                interfaceC25604n2.mo31804J();
                InterfaceC21222a interfaceC21222a = (InterfaceC21222a) ((InterfaceC23818g) objMo31795A);
                interfaceC25604n2.mo31810P(-647032370);
                boolean zMo31797C2 = interfaceC25604n2.mo31797C(radioFragment);
                Object objMo31795A2 = interfaceC25604n2.mo31795A();
                if (zMo31797C2 || objMo31795A2 == c26305a) {
                    C14294b c14294b = new C14294b(2, radioFragment, RadioFragment.class, "onHeaderClicked", "onHeaderClicked(Lcom/apple/android/music/mediaapi/models/MediaEntity;Z)V", 0);
                    interfaceC25604n2.mo31830t(c14294b);
                    objMo31795A2 = c14294b;
                }
                interfaceC25604n2.mo31804J();
                InterfaceC21237p interfaceC21237p = (InterfaceC21237p) ((InterfaceC23818g) objMo31795A2);
                interfaceC25604n2.mo31810P(-647030546);
                boolean zMo31797C3 = interfaceC25604n2.mo31797C(radioFragment);
                Object objMo31795A3 = interfaceC25604n2.mo31795A();
                if (zMo31797C3 || objMo31795A3 == c26305a) {
                    C14295c c14295c = new C14295c(3, radioFragment, RadioFragment.class, "onLockupClicked", "onLockupClicked(ILjava/util/List;Landroid/os/Bundle;)V", 0);
                    interfaceC25604n2.mo31830t(c14295c);
                    objMo31795A3 = c14295c;
                }
                interfaceC25604n2.mo31804J();
                InterfaceC21238q interfaceC21238q = (InterfaceC21238q) ((InterfaceC23818g) objMo31795A3);
                interfaceC25604n2.mo31810P(-647028590);
                boolean zMo31797C4 = interfaceC25604n2.mo31797C(radioFragment);
                Object objMo31795A4 = interfaceC25604n2.mo31795A();
                if (zMo31797C4 || objMo31795A4 == c26305a) {
                    C14296d c14296d = new C14296d(3, radioFragment, RadioFragment.class, "onLockupLongClicked", "onLockupLongClicked(ILjava/util/List;Landroid/os/Bundle;)V", 0);
                    interfaceC25604n2.mo31830t(c14296d);
                    objMo31795A4 = c14296d;
                }
                interfaceC25604n2.mo31804J();
                InterfaceC21238q interfaceC21238q2 = (InterfaceC21238q) ((InterfaceC23818g) objMo31795A4);
                interfaceC25604n2.mo31810P(-647026445);
                boolean zMo31797C5 = interfaceC25604n2.mo31797C(radioFragment);
                Object objMo31795A5 = interfaceC25604n2.mo31795A();
                if (zMo31797C5 || objMo31795A5 == c26305a) {
                    objMo31795A5 = new C9820a(radioFragment, 7);
                    interfaceC25604n2.mo31830t(objMo31795A5);
                }
                interfaceC25604n2.mo31804J();
                C14298f.m17712a(interfaceC14299g, interfaceC21222a, interfaceC21237p, interfaceC21238q, interfaceC21238q2, (InterfaceC21222a) objMo31795A5, radioFragment.getMixedContentLockupFactory(), interfaceC25604n2, 0);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.radio3.RadioFragment$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14272b extends AbstractC19983n implements InterfaceC21222a<C9167f0> {
        public C14272b() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return RadioFragment.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.radio3.RadioFragment$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14273c extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {
        public C14273c() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            return RadioFragment.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.radio3.RadioFragment$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14274d extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {
        public C14274d() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory = RadioFragment.this.requireActivity().getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    @Override // p282N8.InterfaceC3946r
    /* JADX INFO: renamed from: F0 */
    public final String mo6051F0() {
        return m17705t1().getPageRecoId();
    }

    @Override // p508Yb.AbstractC7972f
    public final void PageContent(InterfaceC25604n interfaceC25604n, int i10) {
        interfaceC25604n.mo31810P(674125591);
        InterfaceC25623t0 interfaceC25623t0M28510c = C21844b.m28510c(m17705t1().getRadioUiStateFlow(), interfaceC25604n);
        ((InterfaceC14299g) interfaceC25623t0M28510c.getValue()).toString();
        C25520F.m31681a(C5068n.f17229h.mo31680b(getLockupFactory()), C1853i.m3073c(1078049367, true, new C14271a(interfaceC25623t0M28510c), interfaceC25604n), interfaceC25604n, 56);
        interfaceC25604n.mo31804J();
    }

    @Override // p508Yb.AbstractC7975i
    public final InterfaceC8260g getLockupFactory() {
        return (InterfaceC8260g) this.f49576b.getValue();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPageContext() {
        return "Radio";
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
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

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPageId() {
        String pageId = m17705t1().getPageId();
        return pageId == null ? "MusicBrowseNavigation" : pageId;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPageType() {
        return "Genre";
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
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
        BagConfig bagConfigM3016b = C1787a.m3016b();
        if (bagConfigM3016b == null || (mediaApiDefaultDomain = bagConfigM3016b.getMediaApiDefaultDomain()) == null) {
            mediaApiDefaultDomain = "amp-api.music.apple.com";
        }
        String rootUrl = m17705t1().getRootUrl();
        if (rootUrl != null) {
            return new Uri.Builder().scheme("https").authority(mediaApiDefaultDomain).path(rootUrl).build().toString();
        }
        return null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final boolean isMetricImpressionEnabled() {
        return true;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p692ia.C19132a.a
    public final void onBrowserConnected(C2806x mediaBrowser) {
        C19981l.m26525g(mediaBrowser, "mediaBrowser");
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
            if (m17705t1().shouldUseDirectPlay(string)) {
                Context contextRequireContext = requireContext();
                C19981l.m26524f(contextRequireContext, "requireContext(...)");
                C13606L0.m17215J(contextRequireContext, string);
            }
            arguments.putString("intent_key_play_content_url", null);
        }
    }

    @Override // p508Yb.AbstractC7972f, com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        C19981l.m26525g(inflater, "inflater");
        setPlayActivityFeatureName("radio");
        return super.onCreateView(inflater, viewGroup, bundle);
    }

    @Override // p508Yb.AbstractC7975i
    public final void onLockupClicked(int i10, List<? extends MediaEntity> entities, Bundle bundle) {
        MediaEntity mediaEntity;
        Map<String, Relationship> relationships;
        Relationship relationship;
        MediaEntity[] entities2;
        Relationship relationship2;
        MediaEntity[] entities3;
        String endTime;
        String startTime;
        C19981l.m26525g(entities, "entities");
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
                mediaEntity3 = (MediaEntity) C10075n.m14359S(entities2);
            }
            if (mediaEntity3 != null && mediaEntity2.getType() != null) {
                Bundle bundle2 = new Bundle();
                bundle2.putString("adamId", mediaEntity3.getId());
                bundle2.putString("url", mediaEntity3.getUrl());
                bundle2.putInt("intent_key_content_type", 12);
                C3671p.m5699p(C0953M.m1666g(this), R.id.curator_label_fragment, bundle2, null, null, 12);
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
    @Override // p508Yb.AbstractC7975i
    public final void onLockupLongClicked(int i10, List<? extends MediaEntity> entities, Bundle bundle) {
        Relationship relationship;
        MediaEntity[] entities2;
        boolean zIsBefore;
        String endTime;
        Instant instant;
        C19981l.m26525g(entities, "entities");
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
        getViewController().m16106E0(mediaEntity, C10055G.m14318o(new Pair(Integer.valueOf(R.id.nav_controller_view_tag), new WeakReference(C0953M.m1666g(this)))), i10, bundle);
    }

    @Override // com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onStart() {
        super.onStart();
        setPlayActivityFeatureName("radio");
        reload();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onSubscriptionStatusUpdateEvent(C2315b e10) {
        C19981l.m26525g(e10, "e");
        super.onSubscriptionStatusUpdateEvent(e10);
        reload();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void refreshViews() {
        reload();
    }

    @Override // com.apple.android.music.common.fragment.C11883a
    public final void reload() {
        m17705t1().reload();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void reloadFromFavoriteUpdateEvent(C11954v0 newFavoriteStateItem) {
        C19981l.m26525g(newFavoriteStateItem, "newFavoriteStateItem");
        reload();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void reloadViews() {
        reload();
    }

    /* JADX INFO: renamed from: t1 */
    public final RadioViewModel m17705t1() {
        return (RadioViewModel) this.f49575a.getValue();
    }
}
