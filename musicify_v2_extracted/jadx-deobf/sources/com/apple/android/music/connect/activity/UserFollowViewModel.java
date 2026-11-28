package com.apple.android.music.connect.activity;

import com.apple.android.music.common.C11590T0;
import com.apple.android.music.common.EnumC11592U0;
import com.apple.android.music.common.StoreResponseViewModel;
import com.apple.android.music.figarometrics.events.PageRenderEvent;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.FollowRecommendationsResponse;
import com.google.gson.Gson;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p017Ah.C0135a;
import p083Dh.InterfaceC0873e;
import p083Dh.InterfaceC0875g;
import p177I6.C2307t;
import p270Mh.C3747a;
import p734kb.C19888b;
import p734kb.C19892f;
import p979yh.C25431a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class UserFollowViewModel extends StoreResponseViewModel {
    private List<CollectionItemView> collectionItemViewsList;

    /* JADX INFO: renamed from: com.apple.android.music.connect.activity.UserFollowViewModel$a */
    /* JADX INFO: compiled from: MusicApp */
    public class C12287a implements InterfaceC0873e<List<CollectionItemView>> {
        public C12287a() {
        }

        @Override // p083Dh.InterfaceC0873e
        public final void accept(List<CollectionItemView> list) throws Throwable {
            List<CollectionItemView> list2 = list;
            UserFollowViewModel userFollowViewModel = UserFollowViewModel.this;
            userFollowViewModel.setCollectionItemViewsList(list2);
            userFollowViewModel.getPageResponse().setValue(new C11590T0(EnumC11592U0.SUCCESS, list2, null));
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.connect.activity.UserFollowViewModel$b */
    /* JADX INFO: compiled from: MusicApp */
    public class C12288b implements InterfaceC0875g<FollowRecommendationsResponse, List<CollectionItemView>> {
        @Override // p083Dh.InterfaceC0875g
        /* JADX INFO: renamed from: apply */
        public final List<CollectionItemView> mo32311apply(FollowRecommendationsResponse followRecommendationsResponse) throws Throwable {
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
        getPageResponse().setValue(new C11590T0(EnumC11592U0.FAIL, null, th2));
    }

    public List<CollectionItemView> getCollectionItemViewsList() {
        return this.collectionItemViewsList;
    }

    public void loadDataFromServer() {
        if (getCollectionItemViewsList() != null) {
            getPageResponse().setValue(new C11590T0(EnumC11592U0.CACHED, getCollectionItemViewsList(), null));
            return;
        }
        getPageResponse().setValue(new C11590T0(EnumC11592U0.LOADING, null, null));
        C0135a compositeDisposable = getCompositeDisposable();
        Gson gson = C19892f.f64339a;
        compositeDisposable.mo316c(new C3747a(new C19888b()).m32294i(C25431a.m31570a()).m32293h(new C12288b()).m32295j(new C12287a(), new C2307t(this, 3)));
    }

    public void setCollectionItemViewsList(List<CollectionItemView> list) {
        this.collectionItemViewsList = list;
    }
}
