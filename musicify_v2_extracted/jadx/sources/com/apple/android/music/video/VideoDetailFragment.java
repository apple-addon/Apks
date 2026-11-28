package com.apple.android.music.video;

import A6.c;
import android.os.Bundle;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.g;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.R;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.common.I0;
import com.apple.android.music.common.views.Loader;
import com.apple.android.music.figarometrics.events.Event;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.PageModule;
import com.apple.android.music.model.VideoPageResponse;
import com.apple.android.music.player.L0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p160h8.a;
import p224kb.C5252f;
import p338q8.If;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class VideoDetailFragment extends BaseActivityFragment {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final ArrayList f51526h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f51527a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f51528b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f51529c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Loader f51530d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public RecyclerView f51531e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final PageModule f51532f = new PageModule();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public CollectionItemView f51533g;

    static {
        ArrayList arrayList = new ArrayList();
        f51526h = arrayList;
        arrayList.add(new a(R.id.header_container, R.id.header_top_imageview, 0));
    }

    public static PageModule r1(VideoDetailFragment videoDetailFragment, List list, Map map, String str) {
        if (list == null) {
            return null;
        }
        PageModule pageModule = new PageModule();
        pageModule.setKind(326);
        pageModule.setTitle(str);
        pageModule.setContentIds(list);
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            CollectionItemView collectionItemView = (CollectionItemView) map.get((String) it.next());
            if (collectionItemView != null) {
                arrayList.add(collectionItemView);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        pageModule.setContentItems(arrayList);
        return pageModule;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void autoPlayContent() {
        CollectionItemView collectionItemView = this.f51533g;
        if (collectionItemView != null) {
            L0.u(collectionItemView, getContext(), new Pair[0]);
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final HashMap<String, Object> getMetricPageDetails() {
        if (this.f51533g == null) {
            return super.getMetricPageDetails();
        }
        HashMap<String, Object> map = new HashMap<>();
        map.put("name", this.f51533g.getTitle());
        return map;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPageId() {
        String str = this.f51527a;
        return str != null ? str : super.getMetricPageId();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPageType() {
        return Event.PageType.MusicVideo.name();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p160h8.b
    public final RecyclerView getRecyclerView() {
        return this.f51531e;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p160h8.b
    public final List<a> getTitleScrollListenerViewBundles() {
        return f51526h;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final boolean isMetricImpressionEnabled() {
        return true;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        pushPlayActivityFeatureName("music_video_detail");
        Bundle arguments = getArguments();
        if (arguments == null || arguments.getString("url") == null) {
            return;
        }
        this.f51528b = arguments.getString("url");
        this.f51529c = arguments.getString("titleOfPage");
        this.f51527a = arguments.getString("adamId");
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        super.onCreateView(layoutInflater, viewGroup, bundle);
        If r10 = (If) g.d(layoutInflater, R.layout.video_main_layout, viewGroup, false, g.f30585b);
        this.f51530d = (Loader) r10.f30564d.findViewById(R.id.fuse_progress_indicator);
        RecyclerView recyclerView = r10.f70203Y;
        this.f51531e = recyclerView;
        recyclerView.setVisibility(0);
        this.f51531e.getContext();
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(1);
        linearLayoutManager.v1(1);
        this.f51531e.setLayoutManager(linearLayoutManager);
        reload();
        return r10.f30564d;
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final void reload() {
        if (initLoadContent()) {
            this.f51530d.e(true);
            bindToUIAndSubscribeSingle(C5252f.a(this.f51528b, null, null, VideoPageResponse.class), new p163hc.a(this, new ArrayList()), new c(this));
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p160h8.b
    public final I0.b getCallback() {
        return this;
    }
}
