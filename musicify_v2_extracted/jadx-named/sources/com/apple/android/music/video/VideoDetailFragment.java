package com.apple.android.music.video;

import android.os.Bundle;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.C8878g;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.R;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.common.C11507I0;
import com.apple.android.music.common.views.Loader;
import com.apple.android.music.figarometrics.events.Event;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.PageModule;
import com.apple.android.music.model.VideoPageResponse;
import com.apple.android.music.player.C13606L0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p006A6.C0077c;
import p669h8.C18884a;
import p673hc.C18915a;
import p734kb.C19892f;
import p829q8.AbstractC22021If;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class VideoDetailFragment extends BaseActivityFragment {

    /* JADX INFO: renamed from: h */
    public static final ArrayList f52912h;

    /* JADX INFO: renamed from: a */
    public String f52913a;

    /* JADX INFO: renamed from: b */
    public String f52914b;

    /* JADX INFO: renamed from: c */
    public String f52915c;

    /* JADX INFO: renamed from: d */
    public Loader f52916d;

    /* JADX INFO: renamed from: e */
    public RecyclerView f52917e;

    /* JADX INFO: renamed from: f */
    public final PageModule f52918f = new PageModule();

    /* JADX INFO: renamed from: g */
    public CollectionItemView f52919g;

    static {
        ArrayList arrayList = new ArrayList();
        f52912h = arrayList;
        arrayList.add(new C18884a(R.id.header_container, R.id.header_top_imageview, 0));
    }

    /* JADX INFO: renamed from: r1 */
    public static PageModule m19500r1(VideoDetailFragment videoDetailFragment, List list, Map map, String str) {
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
        CollectionItemView collectionItemView = this.f52919g;
        if (collectionItemView != null) {
            C13606L0.m17246u(collectionItemView, getContext(), new Pair[0]);
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final HashMap<String, Object> getMetricPageDetails() {
        if (this.f52919g == null) {
            return super.getMetricPageDetails();
        }
        HashMap<String, Object> map = new HashMap<>();
        map.put("name", this.f52919g.getTitle());
        return map;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPageId() {
        String str = this.f52913a;
        return str != null ? str : super.getMetricPageId();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPageType() {
        return Event.PageType.MusicVideo.name();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p669h8.InterfaceC18885b
    public final RecyclerView getRecyclerView() {
        return this.f52917e;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p669h8.InterfaceC18885b
    public final List<C18884a> getTitleScrollListenerViewBundles() {
        return f52912h;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final boolean isMetricImpressionEnabled() {
        return true;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        pushPlayActivityFeatureName("music_video_detail");
        Bundle arguments = getArguments();
        if (arguments == null || arguments.getString("url") == null) {
            return;
        }
        this.f52914b = arguments.getString("url");
        this.f52915c = arguments.getString("titleOfPage");
        this.f52913a = arguments.getString("adamId");
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        super.onCreateView(layoutInflater, viewGroup, bundle);
        AbstractC22021If abstractC22021If = (AbstractC22021If) C8878g.m11715d(layoutInflater, R.layout.video_main_layout, viewGroup, false, C8878g.f31039b);
        this.f52916d = (Loader) abstractC22021If.f31017d.findViewById(R.id.fuse_progress_indicator);
        RecyclerView recyclerView = abstractC22021If.f71911Y;
        this.f52917e = recyclerView;
        recyclerView.setVisibility(0);
        this.f52917e.getContext();
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(1);
        linearLayoutManager.m13420v1(1);
        this.f52917e.setLayoutManager(linearLayoutManager);
        reload();
        return abstractC22021If.f31017d;
    }

    @Override // com.apple.android.music.common.fragment.C11883a
    public final void reload() {
        if (initLoadContent()) {
            this.f52916d.m16163e(true);
            bindToUIAndSubscribeSingle(C19892f.m26350a(this.f52914b, null, null, VideoPageResponse.class), new C18915a(this, new ArrayList()), new C0077c(this));
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p669h8.InterfaceC18885b
    public final C11507I0.b getCallback() {
        return this;
    }
}
