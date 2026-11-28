package com.apple.android.music.connect.activity;

import Dh.e;
import Dh.g;
import I6.C1323t;
import com.apple.android.music.common.StoreResponseViewModel;
import com.apple.android.music.common.T0;
import com.apple.android.music.common.U0;
import com.apple.android.music.figarometrics.events.PageRenderEvent;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.FollowRecommendationsResponse;
import com.google.gson.Gson;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p224kb.C5248b;
import p224kb.C5252f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class UserFollowViewModel extends StoreResponseViewModel {
    private List<CollectionItemView> collectionItemViewsList;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements e<List<CollectionItemView>> {
        public a() {
        }

        @Override // Dh.e
        public final void accept(List<CollectionItemView> list) throws Throwable {
            List<CollectionItemView> list2 = list;
            UserFollowViewModel userFollowViewModel = UserFollowViewModel.this;
            userFollowViewModel.setCollectionItemViewsList(list2);
            userFollowViewModel.getPageResponse().setValue(new T0(U0.SUCCESS, list2, null));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements g<FollowRecommendationsResponse, List<CollectionItemView>> {
        @Override // Dh.g
        /* JADX INFO: renamed from: apply */
        public final List<CollectionItemView> mo3apply(FollowRecommendationsResponse followRecommendationsResponse) throws Throwable {
            FollowRecommendationsResponse followRecommendationsResponse2 = followRecommendationsResponse;
            if (followRecommendationsResponse2 == null || !followRecommendationsResponse2.isSuccess()) {
                return Collections.EMPTY_LIST;
            }
            Iterator<CollectionItemView> it = followRecommendationsResponse2.getContentItems().values().iterator();
            while (it.hasNext()) {
                it.next().setFollowing(false);
            }
            return new ArrayList(followRecommendationsResponse2.getContentItems().values());
        }
    }

    public UserFollowViewModel(PageRenderEvent pageRenderEvent) {
        super(pageRenderEvent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$loadDataFromServer$0(Throwable th2) throws Throwable {
        getPageResponse().setValue(new T0(U0.FAIL, null, th2));
    }

    public List<CollectionItemView> getCollectionItemViewsList() {
        return this.collectionItemViewsList;
    }

    public void loadDataFromServer() {
        if (getCollectionItemViewsList() != null) {
            getPageResponse().setValue(new T0(U0.CACHED, getCollectionItemViewsList(), null));
            return;
        }
        getPageResponse().setValue(new T0(U0.LOADING, null, null));
        Ah.a compositeDisposable = getCompositeDisposable();
        Gson gson = C5252f.f62724a;
        compositeDisposable.c(new Mh.a(new C5248b()).i(p502yh.a.a()).h(new b()).j(new a(), new C1323t(this, 3)));
    }

    public void setCollectionItemViewsList(List<CollectionItemView> list) {
        this.collectionItemViewsList = list;
    }
}
