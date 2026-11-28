package com.apple.android.music.connect.activity;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class UserFollowViewModel extends com.apple.android.music.common.StoreResponseViewModel {
    private java.util.List<com.apple.android.music.model.CollectionItemView> collectionItemViewsList;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements Dh.e<java.util.List<com.apple.android.music.model.CollectionItemView>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.connect.activity.UserFollowViewModel f42925a;

        public a(com.apple.android.music.connect.activity.UserFollowViewModel r1) {
                r0 = this;
                r0.<init>()
                r0.f42925a = r1
                return
        }

        @Override // Dh.e
        public final void accept(java.util.List<com.apple.android.music.model.CollectionItemView> r4) throws java.lang.Throwable {
                r3 = this;
                java.util.List r4 = (java.util.List) r4
                com.apple.android.music.connect.activity.UserFollowViewModel r3 = r3.f42925a
                r3.setCollectionItemViewsList(r4)
                androidx.lifecycle.MutableLiveData r3 = r3.getPageResponse()
                com.apple.android.music.common.T0 r0 = new com.apple.android.music.common.T0
                com.apple.android.music.common.U0 r1 = com.apple.android.music.common.U0.SUCCESS
                r2 = 0
                r0.<init>(r1, r4, r2)
                r3.setValue(r0)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements Dh.g<com.apple.android.music.model.FollowRecommendationsResponse, java.util.List<com.apple.android.music.model.CollectionItemView>> {
        @Override // Dh.g
        /* JADX INFO: renamed from: apply */
        public final java.util.List<com.apple.android.music.model.CollectionItemView> mo3apply(com.apple.android.music.model.FollowRecommendationsResponse r3) throws java.lang.Throwable {
                r2 = this;
                com.apple.android.music.model.FollowRecommendationsResponse r3 = (com.apple.android.music.model.FollowRecommendationsResponse) r3
                if (r3 == 0) goto L35
                boolean r2 = r3.isSuccess()
                if (r2 == 0) goto L35
                java.util.Map r2 = r3.getContentItems()
                java.util.Collection r2 = r2.values()
                java.util.Iterator r2 = r2.iterator()
            L16:
                boolean r0 = r2.hasNext()
                if (r0 == 0) goto L27
                java.lang.Object r0 = r2.next()
                com.apple.android.music.model.CollectionItemView r0 = (com.apple.android.music.model.CollectionItemView) r0
                r1 = 0
                r0.setFollowing(r1)
                goto L16
            L27:
                java.util.ArrayList r2 = new java.util.ArrayList
                java.util.Map r3 = r3.getContentItems()
                java.util.Collection r3 = r3.values()
                r2.<init>(r3)
                return r2
            L35:
                java.util.List r2 = java.util.Collections.EMPTY_LIST
                return r2
        }
    }

    public UserFollowViewModel(com.apple.android.music.figarometrics.events.PageRenderEvent r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    public static /* synthetic */ void b(com.apple.android.music.connect.activity.UserFollowViewModel r0, java.lang.Throwable r1) {
            r0.lambda$loadDataFromServer$0(r1)
            return
    }

    private /* synthetic */ void lambda$loadDataFromServer$0(java.lang.Throwable r4) throws java.lang.Throwable {
            r3 = this;
            androidx.lifecycle.MutableLiveData r3 = r3.getPageResponse()
            com.apple.android.music.common.T0 r0 = new com.apple.android.music.common.T0
            com.apple.android.music.common.U0 r1 = com.apple.android.music.common.U0.FAIL
            r2 = 0
            r0.<init>(r1, r2, r4)
            r3.setValue(r0)
            return
    }

    public java.util.List<com.apple.android.music.model.CollectionItemView> getCollectionItemViewsList() {
            r0 = this;
            java.util.List<com.apple.android.music.model.CollectionItemView> r0 = r0.collectionItemViewsList
            return r0
    }

    public void loadDataFromServer() {
            r5 = this;
            java.util.List r0 = r5.getCollectionItemViewsList()
            r1 = 0
            if (r0 != 0) goto L49
            androidx.lifecycle.MutableLiveData r0 = r5.getPageResponse()
            com.apple.android.music.common.T0 r2 = new com.apple.android.music.common.T0
            com.apple.android.music.common.U0 r3 = com.apple.android.music.common.U0.LOADING
            r2.<init>(r3, r1, r1)
            r0.setValue(r2)
            Ah.a r0 = r5.getCompositeDisposable()
            com.google.gson.Gson r1 = p224kb.C5252f.f62724a
            kb.b r1 = new kb.b
            r1.<init>()
            Mh.a r2 = new Mh.a
            r2.<init>(r1)
            zh.l r1 = p502yh.a.a()
            Mh.m r1 = r2.i(r1)
            com.apple.android.music.connect.activity.UserFollowViewModel$b r2 = new com.apple.android.music.connect.activity.UserFollowViewModel$b
            r2.<init>()
            Mh.l r1 = r1.h(r2)
            com.apple.android.music.connect.activity.UserFollowViewModel$a r2 = new com.apple.android.music.connect.activity.UserFollowViewModel$a
            r2.<init>(r5)
            I6.t r3 = new I6.t
            r4 = 3
            r3.<init>(r5, r4)
            Hh.f r5 = r1.j(r2, r3)
            r0.c(r5)
            return
        L49:
            androidx.lifecycle.MutableLiveData r0 = r5.getPageResponse()
            com.apple.android.music.common.T0 r2 = new com.apple.android.music.common.T0
            com.apple.android.music.common.U0 r3 = com.apple.android.music.common.U0.CACHED
            java.util.List r5 = r5.getCollectionItemViewsList()
            r2.<init>(r3, r5, r1)
            r0.setValue(r2)
            return
    }

    public void setCollectionItemViewsList(java.util.List<com.apple.android.music.model.CollectionItemView> r1) {
            r0 = this;
            r0.collectionItemViewsList = r1
            return
    }
}
