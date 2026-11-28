package com.apple.android.music.social.fragments.onboarding;

import ai.C8541r;
import androidx.lifecycle.AbstractC9138H;
import androidx.lifecycle.InterfaceC9131C;
import androidx.lifecycle.MutableLiveData;
import bi.C10055G;
import bi.C10077p;
import bi.C10083v;
import com.apple.android.music.common.C11590T0;
import com.apple.android.music.common.EnumC11592U0;
import com.apple.android.music.figarometrics.events.PageRenderEvent;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.PlaylistCollectionItem;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p292Nj.InterfaceC4052G;
import p548a9.C8446c;
import p550ab.C8468b;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: com.apple.android.music.social.fragments.onboarding.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.social.fragments.onboarding.SharePlaylistStepFragment$SheetContent$1$1", m24904f = "SharePlaylistStepFragment.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C15208w extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ SharePlaylistStepFragment f51630a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC9131C f51631b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC25623t0<Boolean> f51632c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC25623t0<List<C8468b>> f51633d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceC25623t0<Boolean> f51634e;

    /* JADX INFO: renamed from: com.apple.android.music.social.fragments.onboarding.w$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f51635a;

        static {
            int[] iArr = new int[EnumC11592U0.values().length];
            try {
                iArr[EnumC11592U0.LOADING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC11592U0.SUCCESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f51635a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C15208w(SharePlaylistStepFragment sharePlaylistStepFragment, InterfaceC9131C interfaceC9131C, InterfaceC25623t0<Boolean> interfaceC25623t0, InterfaceC25623t0<List<C8468b>> interfaceC25623t1, InterfaceC25623t0<Boolean> interfaceC25623t2, Continuation<? super C15208w> continuation) {
        super(2, continuation);
        this.f51630a = sharePlaylistStepFragment;
        this.f51631b = interfaceC9131C;
        this.f51632c = interfaceC25623t0;
        this.f51633d = interfaceC25623t1;
        this.f51634e = interfaceC25623t2;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C15208w(this.f51630a, this.f51631b, this.f51632c, this.f51633d, this.f51634e, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C15208w) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        final InterfaceC25623t0<Boolean> interfaceC25623t0 = this.f51632c;
        SharePlaylistStepFragment.m19152g1(interfaceC25623t0, true);
        final SharePlaylistStepFragment sharePlaylistStepFragment = this.f51630a;
        ((PageRenderEvent) sharePlaylistStepFragment.f27292c.getValue()).setPrimaryDataRequestStartTime(System.currentTimeMillis());
        sharePlaylistStepFragment.m19154i1().loadPlaylists();
        AbstractC9138H<C11590T0<Map<String, CollectionItemView>>> playlistsResult = sharePlaylistStepFragment.m19154i1().getPlaylistsResult();
        final InterfaceC25623t0<List<C8468b>> interfaceC25623t1 = this.f51633d;
        final InterfaceC25623t0<Boolean> interfaceC25623t2 = this.f51634e;
        SharePlaylistStepFragment$sam$androidx_lifecycle_Observer$0 sharePlaylistStepFragment$sam$androidx_lifecycle_Observer$0 = new SharePlaylistStepFragment$sam$androidx_lifecycle_Observer$0(new InterfaceC21233l() { // from class: com.apple.android.music.social.fragments.onboarding.u
            @Override // p803oi.InterfaceC21233l
            public final Object invoke(Object obj2) {
                C11590T0 c11590t0 = (C11590T0) obj2;
                EnumC11592U0 enumC11592U0 = c11590t0.f41890a;
                int i10 = enumC11592U0 == null ? -1 : C15208w.a.f51635a[enumC11592U0.ordinal()];
                InterfaceC25623t0 interfaceC25623t3 = interfaceC25623t0;
                if (i10 == 1) {
                    SharePlaylistStepFragment.m19152g1(interfaceC25623t3, true);
                } else if (i10 != 2) {
                    SharePlaylistStepFragment.m19152g1(interfaceC25623t3, false);
                    interfaceC25623t2.setValue(Boolean.TRUE);
                } else {
                    SharePlaylistStepFragment.m19152g1(interfaceC25623t3, false);
                    SharePlaylistStepFragment sharePlaylistStepFragment2 = sharePlaylistStepFragment;
                    sharePlaylistStepFragment2.m10419e1();
                    Map map = (Map) c11590t0.f41892c;
                    if (map == null || map.isEmpty()) {
                        interfaceC25623t3.setValue(Boolean.TRUE);
                        sharePlaylistStepFragment2.m19154i1().fetchProfileId();
                    } else {
                        LinkedHashMap linkedHashMap = new LinkedHashMap(C10055G.m14317n(map.size()));
                        for (Map.Entry entry : map.entrySet()) {
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            C19981l.m26523e(value, "null cannot be cast to non-null type com.apple.android.music.model.PlaylistCollectionItem");
                            linkedHashMap.put(key, (PlaylistCollectionItem) value);
                        }
                        Collection<PlaylistCollectionItem> collectionValues = linkedHashMap.values();
                        ArrayList arrayList = new ArrayList(C10077p.m14397A(collectionValues, 10));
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
                            arrayList.add(new C8468b(libraryPlaylistId, str, playlistCollectionItem.getSubTitle(), playlistCollectionItem.getImageUrl()));
                        }
                        interfaceC25623t1.setValue(arrayList);
                        if (!sharePlaylistStepFragment2.m19154i1().getSelectionSeeded()) {
                            MutableLiveData<Set<String>> selectedPlaylistIds = sharePlaylistStepFragment2.m19154i1().getSelectedPlaylistIds();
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
                            selectedPlaylistIds.setValue(C10083v.m14433R0(arrayList3));
                            sharePlaylistStepFragment2.m19154i1().setSelectionSeeded(true);
                        }
                    }
                }
                return Unit.f64582a;
            }
        });
        InterfaceC9131C interfaceC9131C = this.f51631b;
        playlistsResult.observe(interfaceC9131C, sharePlaylistStepFragment$sam$androidx_lifecycle_Observer$0);
        sharePlaylistStepFragment.m19154i1().getPostPlaylistsResult().observe(interfaceC9131C, new SharePlaylistStepFragment$sam$androidx_lifecycle_Observer$0(new C15207v(sharePlaylistStepFragment, interfaceC25623t0, interfaceC25623t2, 0)));
        sharePlaylistStepFragment.m19154i1().getProfileIdResult().observe(interfaceC9131C, new SharePlaylistStepFragment$sam$androidx_lifecycle_Observer$0(new C8446c(sharePlaylistStepFragment, 1, interfaceC25623t0)));
        return Unit.f64582a;
    }
}
