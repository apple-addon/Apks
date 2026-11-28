package com.apple.android.music.social.fragments.onboarding;

import Nj.G;
import androidx.lifecycle.C;
import androidx.lifecycle.H;
import androidx.lifecycle.MutableLiveData;
import com.apple.android.music.common.T0;
import com.apple.android.music.common.U0;
import com.apple.android.music.figarometrics.events.PageRenderEvent;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.PlaylistCollectionItem;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.social.fragments.onboarding.SharePlaylistStepFragment$SheetContent$1$1", f = "SharePlaylistStepFragment.kt", l = {}, m = "invokeSuspend")
public final class w extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SharePlaylistStepFragment f50259a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C f50260b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0<Boolean> f50261c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0<List<p013ab.b>> f50262d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0<Boolean> f50263e;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f50264a;

        static {
            int[] iArr = new int[U0.values().length];
            try {
                iArr[U0.LOADING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[U0.SUCCESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f50264a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(SharePlaylistStepFragment sharePlaylistStepFragment, C c10, InterfaceC7000t0<Boolean> interfaceC7000t0, InterfaceC7000t0<List<p013ab.b>> interfaceC7000t1, InterfaceC7000t0<Boolean> interfaceC7000t2, Continuation<? super w> continuation) {
        super(2, continuation);
        this.f50259a = sharePlaylistStepFragment;
        this.f50260b = c10;
        this.f50261c = interfaceC7000t0;
        this.f50262d = interfaceC7000t1;
        this.f50263e = interfaceC7000t2;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new w(this.f50259a, this.f50260b, this.f50261c, this.f50262d, this.f50263e, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((w) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        p020ai.r.b(obj);
        final InterfaceC7000t0<Boolean> interfaceC7000t0 = this.f50261c;
        SharePlaylistStepFragment.g1(interfaceC7000t0, true);
        final SharePlaylistStepFragment sharePlaylistStepFragment = this.f50259a;
        ((PageRenderEvent) sharePlaylistStepFragment.f26926c.getValue()).setPrimaryDataRequestStartTime(System.currentTimeMillis());
        sharePlaylistStepFragment.i1().loadPlaylists();
        H<T0<Map<String, CollectionItemView>>> playlistsResult = sharePlaylistStepFragment.i1().getPlaylistsResult();
        final InterfaceC7000t0<List<p013ab.b>> interfaceC7000t1 = this.f50262d;
        final InterfaceC7000t0<Boolean> interfaceC7000t2 = this.f50263e;
        SharePlaylistStepFragment$sam$androidx_lifecycle_Observer$0 sharePlaylistStepFragment$sam$androidx_lifecycle_Observer$0 = new SharePlaylistStepFragment$sam$androidx_lifecycle_Observer$0(new p308oi.l() { // from class: com.apple.android.music.social.fragments.onboarding.u
            @Override // p308oi.l
            public final Object invoke(Object obj2) {
                T0 t9 = (T0) obj2;
                U0 u9 = t9.f40702a;
                int i10 = u9 == null ? -1 : w.a.f50264a[u9.ordinal()];
                InterfaceC7000t0 interfaceC7000t3 = interfaceC7000t0;
                if (i10 == 1) {
                    SharePlaylistStepFragment.g1(interfaceC7000t3, true);
                } else if (i10 != 2) {
                    SharePlaylistStepFragment.g1(interfaceC7000t3, false);
                    interfaceC7000t2.setValue(Boolean.TRUE);
                } else {
                    SharePlaylistStepFragment.g1(interfaceC7000t3, false);
                    SharePlaylistStepFragment sharePlaylistStepFragment2 = sharePlaylistStepFragment;
                    sharePlaylistStepFragment2.e1();
                    Map map = (Map) t9.f40704c;
                    if (map == null || map.isEmpty()) {
                        interfaceC7000t3.setValue(Boolean.TRUE);
                        sharePlaylistStepFragment2.i1().fetchProfileId();
                    } else {
                        LinkedHashMap linkedHashMap = new LinkedHashMap(p042bi.G.n(map.size()));
                        for (Map.Entry entry : map.entrySet()) {
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            kotlin.jvm.internal.l.e(value, "null cannot be cast to non-null type com.apple.android.music.model.PlaylistCollectionItem");
                            linkedHashMap.put(key, (PlaylistCollectionItem) value);
                        }
                        Collection<PlaylistCollectionItem> collectionValues = linkedHashMap.values();
                        ArrayList arrayList = new ArrayList(p042bi.p.A(collectionValues, 10));
                        for (PlaylistCollectionItem playlistCollectionItem : collectionValues) {
                            String libraryPlaylistId = playlistCollectionItem.getLibraryPlaylistId();
                            String str = "";
                            if (libraryPlaylistId == null && (libraryPlaylistId = playlistCollectionItem.getId()) == null) {
                                libraryPlaylistId = "";
                            }
                            String title = playlistCollectionItem.getTitle();
                            if (title != null) {
                                str = title;
                            }
                            arrayList.add(new p013ab.b(libraryPlaylistId, str, playlistCollectionItem.getSubTitle(), playlistCollectionItem.getImageUrl()));
                        }
                        interfaceC7000t1.setValue(arrayList);
                        if (!sharePlaylistStepFragment2.i1().getSelectionSeeded()) {
                            MutableLiveData<Set<String>> selectedPlaylistIds = sharePlaylistStepFragment2.i1().getSelectedPlaylistIds();
                            Collection collectionValues2 = linkedHashMap.values();
                            ArrayList<PlaylistCollectionItem> arrayList2 = new ArrayList();
                            for (Object obj3 : collectionValues2) {
                                if (((PlaylistCollectionItem) obj3).isSharedPlaylist()) {
                                    arrayList2.add(obj3);
                                }
                            }
                            ArrayList arrayList3 = new ArrayList();
                            for (PlaylistCollectionItem playlistCollectionItem2 : arrayList2) {
                                String libraryPlaylistId2 = playlistCollectionItem2.getLibraryPlaylistId();
                                if (libraryPlaylistId2 == null) {
                                    libraryPlaylistId2 = playlistCollectionItem2.getId();
                                }
                                if (libraryPlaylistId2 != null) {
                                    arrayList3.add(libraryPlaylistId2);
                                }
                            }
                            selectedPlaylistIds.setValue(p042bi.v.R0(arrayList3));
                            sharePlaylistStepFragment2.i1().setSelectionSeeded(true);
                        }
                    }
                }
                return Unit.f62964a;
            }
        });
        C c10 = this.f50260b;
        playlistsResult.observe(c10, sharePlaylistStepFragment$sam$androidx_lifecycle_Observer$0);
        sharePlaylistStepFragment.i1().getPostPlaylistsResult().observe(c10, new SharePlaylistStepFragment$sam$androidx_lifecycle_Observer$0(new v(sharePlaylistStepFragment, interfaceC7000t0, interfaceC7000t2, 0)));
        sharePlaylistStepFragment.i1().getProfileIdResult().observe(c10, new SharePlaylistStepFragment$sam$androidx_lifecycle_Observer$0(new p011a9.c(sharePlaylistStepFragment, 1, interfaceC7000t0)));
        return Unit.f62964a;
    }
}
