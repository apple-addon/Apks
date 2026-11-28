package com.apple.android.music.social.viewmodel;

import C3.C0984b;
import D1.v;
import F.C1093a;
import F9.k;
import Mh.m;
import Nj.C1699g;
import Nj.D;
import Nj.G;
import Nj.Y;
import android.app.Application;
import android.net.Uri;
import androidx.lifecycle.H;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.c0;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.l;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.common.T0;
import com.apple.android.music.common.U0;
import com.apple.android.music.mediaapi.models.Error;
import com.apple.android.music.mediaapi.models.PersonalSocialProfile;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.Playlist;
import com.apple.android.music.model.PlaylistCollectionItem;
import com.apple.android.music.model.SocialPlaylistResponse;
import com.apple.android.music.model.SocialProfileAdditionalSettings;
import com.apple.android.music.model.SocialProfileAdditionalSettingsResponse;
import com.apple.android.music.playback.BR;
import com.apple.android.music.storeapi.model.UserProfile;
import com.apple.android.music.storeapi.model.UserProfileImage;
import com.apple.android.music.utils.C4153i;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.gson.Gson;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p042bi.n;
import p042bi.x;
import p202ja.C5105b;
import p202ja.a1;
import p224kb.C5250d;
import p224kb.C5252f;
import p224kb.w;
import p308oi.p;
import p516zb.q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0082@¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u000f¢\u0006\u0004\b\u0014\u0010\u0013J\u001f\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\u000f¢\u0006\u0004\b\u001b\u0010\u0013R\u0014\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u001d\u0010$\u001a\b\u0012\u0004\u0012\u00020 0#8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R$\u0010*\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010)\u0018\u00010(0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010\"R'\u0010+\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010)\u0018\u00010(0#8\u0006¢\u0006\f\n\u0004\b+\u0010%\u001a\u0004\b,\u0010'R$\u0010-\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010)\u0018\u00010(0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010\"R'\u0010.\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010)\u0018\u00010(0#8\u0006¢\u0006\f\n\u0004\b.\u0010%\u001a\u0004\b/\u0010'R\u0014\u00101\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u00103\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00102R\u0014\u00104\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00102¨\u00065"}, d2 = {"Lcom/apple/android/music/social/viewmodel/SocialProfileEditViewModel;", "Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "Landroidx/lifecycle/SavedStateHandle;", "savedStateHandle", "<init>", "(Landroid/app/Application;Landroidx/lifecycle/SavedStateHandle;)V", "", PersonalSocialProfile.Attribute.HANDLE, "", "commitHandle", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ldb/f;", "failure", "", "postSaveFailure", "(Ldb/f;)V", "clearResults", "()V", "loadEditProfile", "Ldb/c;", "request", "Landroid/net/Uri;", "croppedImageUri", "saveEditProfile", "(Ldb/c;Landroid/net/Uri;)V", "deleteProfile", "LXa/c;", "socialHelper", "LXa/c;", "Landroidx/lifecycle/MutableLiveData;", "Lcom/apple/android/music/social/viewmodel/a;", "_editUiState", "Landroidx/lifecycle/MutableLiveData;", "Landroidx/lifecycle/H;", "editUiState", "Landroidx/lifecycle/H;", "getEditUiState", "()Landroidx/lifecycle/H;", "Lcom/apple/android/music/common/T0;", "", "_saveResult", "saveResult", "getSaveResult", "_deleteResult", "deleteResult", "getDeleteResult", "LNj/D;", "loadErrorHandler", "LNj/D;", "saveErrorHandler", "deleteErrorHandler", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SocialProfileEditViewModel extends ProfileEditViewModel {
    public static final int $stable = 8;
    private final MutableLiveData<T0<Object>> _deleteResult;
    private final MutableLiveData<com.apple.android.music.social.viewmodel.a> _editUiState;
    private final MutableLiveData<T0<Object>> _saveResult;
    private final D deleteErrorHandler;
    private final H<T0<Object>> deleteResult;
    private final H<com.apple.android.music.social.viewmodel.a> editUiState;
    private final D loadErrorHandler;
    private final D saveErrorHandler;
    private final H<T0<Object>> saveResult;
    private final Xa.c socialHelper;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.social.viewmodel.SocialProfileEditViewModel", f = "SocialProfileEditViewModel.kt", l = {BR.isPointerOnTop}, m = "commitHandle")
    public static final class a extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public SocialProfileEditViewModel f50368a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f50369b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f50370c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f50372e;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f50370c = obj;
            this.f50372e |= Integer.MIN_VALUE;
            return SocialProfileEditViewModel.this.commitHandle(null, this);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p308oi.a<String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f50373a = new b();

        @Override // p308oi.a
        public final /* bridge */ /* synthetic */ String invoke() {
            return "Error deleting social profile: ";
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.social.viewmodel.SocialProfileEditViewModel$deleteProfile$1", f = "SocialProfileEditViewModel.kt", l = {BR.lineText, BR.lyrics}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f50374a;

        public c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SocialProfileEditViewModel.this.new c(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((c) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0057, code lost:
        
            if (r6 == r0) goto L15;
         */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.f50374a
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1c
                if (r1 == r3) goto L18
                if (r1 != r2) goto L10
                p020ai.r.b(r6)
                goto L5a
            L10:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L18:
                p020ai.r.b(r6)
                goto L3b
            L1c:
                p020ai.r.b(r6)
                com.apple.android.music.social.viewmodel.SocialProfileEditViewModel r6 = com.apple.android.music.social.viewmodel.SocialProfileEditViewModel.this
                Xa.c r6 = com.apple.android.music.social.viewmodel.SocialProfileEditViewModel.access$getSocialHelper$p(r6)
                r6.getClass()
                kb.B r6 = new kb.B
                r6.<init>()
                Mh.a r1 = new Mh.a
                r1.<init>(r6)
                r5.f50374a = r3
                java.lang.Object r6 = p515z9.j.b(r1, r5)
                if (r6 != r0) goto L3b
                goto L59
            L3b:
                Xa.q r6 = Xa.q.f26161a
                r6.getClass()
                Xa.q.f26167g = r3
                D1.v.e()
                lb.b r6 = D1.v.e()
                com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r6 = r6.a()
                long r3 = r6.dsid()
                r5.f50374a = r2
                java.lang.Object r6 = p516zb.q.a(r3, r5)
                if (r6 != r0) goto L5a
            L59:
                return r0
            L5a:
                com.apple.android.music.storeapi.model.UserProfile r6 = (com.apple.android.music.storeapi.model.UserProfile) r6
                Xa.q.a(r6)
                com.apple.android.music.social.viewmodel.SocialProfileEditViewModel r5 = com.apple.android.music.social.viewmodel.SocialProfileEditViewModel.this
                androidx.lifecycle.MutableLiveData r5 = com.apple.android.music.social.viewmodel.SocialProfileEditViewModel.access$get_deleteResult$p(r5)
                com.apple.android.music.common.T0 r6 = new com.apple.android.music.common.T0
                com.apple.android.music.common.U0 r0 = com.apple.android.music.common.U0.SUCCESS
                r1 = 0
                r6.<init>(r0, r1, r1)
                r5.postValue(r6)
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.social.viewmodel.SocialProfileEditViewModel.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.social.viewmodel.SocialProfileEditViewModel$loadEditProfile$1", f = "SocialProfileEditViewModel.kt", l = {132, 135, BR.gradientColorOverride}, m = "invokeSuspend")
    public static final class d extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public UserProfile f50376a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public ArrayList f50377b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f50378c;

        public d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SocialProfileEditViewModel.this.new d(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((d) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code duplicated, block: B:100:0x022b  */
        /* JADX WARN: Code duplicated, block: B:103:0x0232  */
        /* JADX WARN: Code duplicated, block: B:106:0x025b  */
        /* JADX WARN: Code duplicated, block: B:110:0x0279  */
        /* JADX WARN: Code duplicated, block: B:113:0x0286  */
        /* JADX WARN: Code duplicated, block: B:116:0x0293  */
        /* JADX WARN: Code duplicated, block: B:118:0x0298  */
        /* JADX WARN: Code duplicated, block: B:119:0x029a  */
        /* JADX WARN: Code duplicated, block: B:122:0x02a1  */
        /* JADX WARN: Code duplicated, block: B:126:0x02aa  */
        /* JADX WARN: Code duplicated, block: B:128:0x02ad  */
        /* JADX WARN: Code duplicated, block: B:132:0x02b6  */
        /* JADX WARN: Code duplicated, block: B:134:0x02b9  */
        /* JADX WARN: Code duplicated, block: B:145:0x02d4  */
        /* JADX WARN: Code duplicated, block: B:153:0x0118 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:161:0x01ee A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:163:0x019e A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:27:0x00b3  */
        /* JADX WARN: Code duplicated, block: B:29:0x00c6  */
        /* JADX WARN: Code duplicated, block: B:36:0x00d3 A[LOOP:1: B:34:0x00d0->B:36:0x00d3, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:39:0x00ee  */
        /* JADX WARN: Code duplicated, block: B:41:0x00f6  */
        /* JADX WARN: Code duplicated, block: B:42:0x00fe  */
        /* JADX WARN: Code duplicated, block: B:44:0x0104  */
        /* JADX WARN: Code duplicated, block: B:45:0x010e  */
        /* JADX WARN: Code duplicated, block: B:46:0x0116  */
        /* JADX WARN: Code duplicated, block: B:50:0x0124  */
        /* JADX WARN: Code duplicated, block: B:53:0x013a  */
        /* JADX WARN: Code duplicated, block: B:55:0x0142  */
        /* JADX WARN: Code duplicated, block: B:56:0x014c  */
        /* JADX WARN: Code duplicated, block: B:65:0x0191  */
        /* JADX WARN: Code duplicated, block: B:69:0x01a4  */
        /* JADX WARN: Code duplicated, block: B:71:0x01b2  */
        /* JADX WARN: Code duplicated, block: B:72:0x01b5  */
        /* JADX WARN: Code duplicated, block: B:74:0x01b8  */
        /* JADX WARN: Code duplicated, block: B:79:0x01c9 A[PHI: r9
          0x01c9: PHI (r9v2 java.lang.String) = (r9v1 java.lang.String), (r9v3 java.lang.String) binds: [B:75:0x01be, B:77:0x01c4] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:82:0x01d4  */
        /* JADX WARN: Code duplicated, block: B:83:0x01d7  */
        /* JADX WARN: Code duplicated, block: B:85:0x01eb  */
        /* JADX WARN: Code duplicated, block: B:91:0x0211  */
        /* JADX WARN: Code duplicated, block: B:94:0x021e  */
        /* JADX WARN: Code duplicated, block: B:96:0x0223  */
        /* JADX WARN: Code duplicated, block: B:98:0x0227  */
        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            Object objA;
            UserProfile userProfile;
            Object objB;
            UserProfile userProfile2;
            final Map<String, CollectionItemView> contentItems;
            Map<String, CollectionItemView> contentItems2;
            List<String> itemIds;
            ArrayList arrayList;
            Object objB2;
            ArrayList arrayList2;
            UserProfile userProfile3;
            CollectionItemView collectionItemView;
            PlaylistCollectionItem playlistCollectionItem;
            p079db.a aVar;
            String libraryPlaylistId;
            String str;
            String title;
            String str2;
            final C1093a c1093a;
            ArrayList<String> arrayList3;
            Iterator<String> it;
            final boolean z10;
            boolean z11;
            ArrayList arrayList4;
            M6.d dVar;
            CollectionItemView collectionItemView2;
            boolean z12;
            String[] formerIds;
            PlaylistCollectionItem playlistCollectionItem2;
            int i10;
            SocialProfileAdditionalSettings socialProfileAdditionalSettings;
            boolean z13;
            Object objD;
            Integer num;
            Object objD2;
            boolean zK;
            C4153i c4153i;
            boolean z14;
            String str3;
            String str4;
            String str5;
            UserProfileImage profileImage;
            String url;
            String handle;
            String name;
            boolean z15 = true;
            p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
            int i11 = this.f50378c;
            SocialProfileEditViewModel socialProfileEditViewModel = SocialProfileEditViewModel.this;
            if (i11 == 0) {
                r.b(obj);
                long jDsid = v.e().a().dsid();
                v.e();
                this.f50378c = 1;
                objA = q.a(jDsid, this);
                if (objA != aVar2) {
                }
                return aVar2;
            }
            if (i11 == 1) {
                r.b(obj);
                objA = obj;
            } else {
                if (i11 == 2) {
                    userProfile = this.f50376a;
                    r.b(obj);
                    objB = obj;
                    userProfile2 = userProfile;
                    SocialPlaylistResponse socialPlaylistResponse = (SocialPlaylistResponse) objB;
                    AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                    AppleMusicApplication.a.a();
                    contentItems = socialPlaylistResponse.getContentItems();
                    MediaLibrary.e eVar = MediaLibrary.e.EntityTypeUnknown;
                    if (com.apple.android.medialibrary.library.a.d0() != null && ((com.apple.android.medialibrary.library.a) com.apple.android.medialibrary.library.a.d0()).r()) {
                        c1093a = new C1093a();
                        arrayList3 = new ArrayList();
                        it = contentItems.keySet().iterator();
                        z10 = false;
                        while (it.hasNext()) {
                            collectionItemView2 = contentItems.get(it.next());
                            if (collectionItemView2.getContentType() == 4) {
                                formerIds = collectionItemView2.getFormerIds();
                                if (formerIds != null && formerIds.length > 0) {
                                    i10 = 0;
                                    while (i10 < formerIds.length) {
                                        c1093a.put(formerIds[i10], collectionItemView2.getId());
                                        arrayList3.add(formerIds[i10]);
                                        i10++;
                                        z15 = z15;
                                    }
                                }
                                z12 = z15;
                                if (collectionItemView2 instanceof PlaylistCollectionItem) {
                                    playlistCollectionItem2 = (PlaylistCollectionItem) collectionItemView2;
                                    if (playlistCollectionItem2.getId() != null) {
                                        arrayList3.add(playlistCollectionItem2.getId());
                                    } else if (playlistCollectionItem2.getLibraryPlaylistId() != null) {
                                        arrayList3.add(playlistCollectionItem2.getLibraryPlaylistId());
                                        z10 = z12;
                                    }
                                } else {
                                    arrayList3.add(collectionItemView2.getId());
                                }
                            } else {
                                z12 = z15;
                            }
                            z15 = z12;
                        }
                        z11 = z15;
                        if (!arrayList3.isEmpty()) {
                            final CountDownLatch countDownLatch = new CountDownLatch(z11 ? 1 : 0);
                            arrayList4 = new ArrayList();
                            for (String str6 : arrayList3) {
                                if (z10) {
                                    dVar = new M6.d(MediaLibrary.e.EntityTypeContainer, M6.d.b.ID_TYPE_UNIVERSAL_CLOUD_ID, str6);
                                } else {
                                    dVar = new M6.d(MediaLibrary.e.EntityTypeContainer, M6.d.b.ID_TYPE_STORE_CLOUD_ID, str6);
                                }
                                arrayList4.add(dVar);
                            }
                            Fh.a.j jVar = Fh.a.f4432e;
                            N6.i.a aVar3 = new N6.i.a();
                            aVar3.f13181f = true;
                            aVar3.f13195n = z10;
                            ((com.apple.android.medialibrary.library.a) com.apple.android.medialibrary.library.a.d0()).D(arrayList4, aVar3.a()).j(new Dh.e() { // from class: e8.a
                                /* JADX WARN: Multi-variable type inference failed */
                                @Override // Dh.e
                                public final void accept(Object obj2) {
                                    l lVar = (l) obj2;
                                    if (lVar != null && lVar.getItemCount() > 0) {
                                        for (int i12 = 0; i12 < lVar.getItemCount(); i12++) {
                                            BaseContentItem baseContentItem = (BaseContentItem) lVar.getItemAtIndex(i12);
                                            String cloudLibraryUniversalId = (z10 && (baseContentItem instanceof Playlist)) ? ((Playlist) baseContentItem).getCloudLibraryUniversalId() : baseContentItem.getId();
                                            C1093a c1093a2 = c1093a;
                                            if (c1093a2.containsKey(cloudLibraryUniversalId)) {
                                                cloudLibraryUniversalId = (String) c1093a2.get(cloudLibraryUniversalId);
                                            }
                                            BaseContentItem baseContentItem2 = (BaseContentItem) contentItems.get(cloudLibraryUniversalId);
                                            if (baseContentItem2 != null) {
                                                if (baseContentItem != null) {
                                                    baseContentItem2.uniteDataFrom(baseContentItem);
                                                }
                                                baseContentItem2.setId(cloudLibraryUniversalId);
                                            }
                                        }
                                    }
                                    countDownLatch.countDown();
                                    if (lVar != null) {
                                        lVar.release();
                                    }
                                }
                            }, jVar);
                            try {
                                countDownLatch.await(10L, TimeUnit.SECONDS);
                            } catch (InterruptedException e10) {
                                e10.printStackTrace();
                            }
                        }
                    }
                    contentItems2 = socialPlaylistResponse.getContentItems();
                    itemIds = socialPlaylistResponse.getItemIds();
                    if (itemIds == null) {
                        itemIds = x.f36258a;
                    }
                    arrayList = new ArrayList();
                    for (String str7 : itemIds) {
                        collectionItemView = contentItems2.get(str7);
                        if (collectionItemView instanceof PlaylistCollectionItem) {
                            playlistCollectionItem = (PlaylistCollectionItem) collectionItemView;
                        } else {
                            playlistCollectionItem = null;
                        }
                        if (playlistCollectionItem != null) {
                            libraryPlaylistId = playlistCollectionItem.getLibraryPlaylistId();
                            if (libraryPlaylistId == null || (libraryPlaylistId = playlistCollectionItem.getId()) != null) {
                                str = libraryPlaylistId;
                            } else {
                                str = str7;
                            }
                            kotlin.jvm.internal.l.d(str);
                            title = playlistCollectionItem.getTitle();
                            if (title == null) {
                                str2 = "";
                            } else {
                                str2 = title;
                            }
                            aVar = new p079db.a(str, str2, playlistCollectionItem.getSubTitle(), playlistCollectionItem.isSharedPlaylist(), playlistCollectionItem.getImageUrl());
                        } else {
                            aVar = null;
                        }
                        if (aVar != null) {
                            arrayList.add(aVar);
                        }
                    }
                    socialProfileEditViewModel.socialHelper.getClass();
                    Mh.a aVar4 = new Mh.a(new w());
                    this.f50376a = userProfile2;
                    this.f50377b = arrayList;
                    this.f50378c = 3;
                    objB2 = p515z9.j.b(aVar4, this);
                    if (objB2 != aVar2) {
                        arrayList2 = arrayList;
                        userProfile3 = userProfile2;
                    }
                    return aVar2;
                }
                if (i11 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ArrayList arrayList5 = this.f50377b;
                userProfile3 = this.f50376a;
                r.b(obj);
                arrayList2 = arrayList5;
                objB2 = obj;
            }
            kotlin.jvm.internal.l.f(objB2, "toSuspendable(...)");
            socialProfileAdditionalSettings = ((SocialProfileAdditionalSettingsResponse) objB2).additionalSettings;
            if (socialProfileAdditionalSettings != null) {
                z13 = true;
                boolean z16 = socialProfileAdditionalSettings.hideListeningTo;
                if (userProfile3 == null && userProfile3.getIsPrivate() == z13) {
                    z14 = true;
                } else {
                    Application context = socialProfileEditViewModel.getApplication();
                    C4153i c4153i2 = C4153i.f51285a;
                    kotlin.jvm.internal.l.g(context, "context");
                    C5105b c5105b = C5105b.f60694a;
                    c5105b.getClass();
                    objD = C5105b.a().d(C5105b.f60696c, -1);
                    if (((Number) objD).intValue() < 0) {
                        objD = null;
                    }
                    num = (Integer) objD;
                    c5105b.getClass();
                    objD2 = C5105b.a().d(C5105b.f60695b, -1);
                    if (((Number) objD2).intValue() < 0) {
                        objD2 = null;
                    }
                    zK = a1.k();
                    c4153i = C4153i.f51285a;
                    if (num != null || num.intValue() >= 18) {
                        kotlin.jvm.internal.l.g(c4153i, "<this>");
                    } else {
                        kotlin.jvm.internal.l.g(c4153i, "<this>");
                        zK = true;
                    }
                    if (zK) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                }
                MutableLiveData mutableLiveData = socialProfileEditViewModel._editUiState;
                if (userProfile3 != null || (name = userProfile3.getName()) == null) {
                    str3 = "";
                } else {
                    str3 = name;
                }
                if (userProfile3 != null || (handle = userProfile3.getHandle()) == null) {
                    str4 = "";
                } else {
                    str4 = handle;
                }
                if (userProfile3 != null || (profileImage = userProfile3.getProfileImage()) == null || (url = profileImage.getUrl()) == null) {
                    str5 = null;
                } else if (url.length() > 0) {
                    str5 = url;
                } else {
                    str5 = null;
                }
                mutableLiveData.postValue(new com.apple.android.music.social.viewmodel.a.c(new p079db.b(str3, str4, str5, z14, arrayList2, !z16)));
                return Unit.f62964a;
            }
            z13 = true;
            if (userProfile3 == null) {
                Application context2 = socialProfileEditViewModel.getApplication();
                C4153i c4153i3 = C4153i.f51285a;
                kotlin.jvm.internal.l.g(context2, "context");
                C5105b c5105b2 = C5105b.f60694a;
                c5105b2.getClass();
                objD = C5105b.a().d(C5105b.f60696c, -1);
                if (((Number) objD).intValue() < 0) {
                    objD = null;
                }
                num = (Integer) objD;
                c5105b2.getClass();
                objD2 = C5105b.a().d(C5105b.f60695b, -1);
                if (((Number) objD2).intValue() < 0) {
                    objD2 = null;
                }
                zK = a1.k();
                c4153i = C4153i.f51285a;
                if (num != null) {
                    kotlin.jvm.internal.l.g(c4153i, "<this>");
                } else {
                    kotlin.jvm.internal.l.g(c4153i, "<this>");
                }
                if (zK) {
                    z14 = true;
                } else {
                    z14 = false;
                }
            } else {
                Application context3 = socialProfileEditViewModel.getApplication();
                C4153i c4153i4 = C4153i.f51285a;
                kotlin.jvm.internal.l.g(context3, "context");
                C5105b c5105b3 = C5105b.f60694a;
                c5105b3.getClass();
                objD = C5105b.a().d(C5105b.f60696c, -1);
                if (((Number) objD).intValue() < 0) {
                    objD = null;
                }
                num = (Integer) objD;
                c5105b3.getClass();
                objD2 = C5105b.a().d(C5105b.f60695b, -1);
                if (((Number) objD2).intValue() < 0) {
                    objD2 = null;
                }
                zK = a1.k();
                c4153i = C4153i.f51285a;
                if (num != null) {
                    kotlin.jvm.internal.l.g(c4153i, "<this>");
                } else {
                    kotlin.jvm.internal.l.g(c4153i, "<this>");
                }
                if (zK) {
                    z14 = true;
                } else {
                    z14 = false;
                }
            }
            MutableLiveData mutableLiveData2 = socialProfileEditViewModel._editUiState;
            if (userProfile3 != null) {
                str3 = "";
            } else {
                str3 = "";
            }
            if (userProfile3 != null) {
                str4 = "";
            } else {
                str4 = "";
            }
            if (userProfile3 != null) {
                str5 = null;
            } else {
                str5 = null;
            }
            mutableLiveData2.postValue(new com.apple.android.music.social.viewmodel.a.c(new p079db.b(str3, str4, str5, z14, arrayList2, !z16)));
            return Unit.f62964a;
            userProfile = (UserProfile) objA;
            Xa.q.a(userProfile);
            Gson gson = C5252f.f62724a;
            m mVarI = new Mh.a(new C5250d()).i(p502yh.a.a());
            this.f50376a = userProfile;
            this.f50378c = 2;
            objB = p515z9.j.b(mVarI, this);
            if (objB != aVar2) {
                userProfile2 = userProfile;
                SocialPlaylistResponse socialPlaylistResponse2 = (SocialPlaylistResponse) objB;
                AppleMusicApplication appleMusicApplication2 = AppleMusicApplication.f37873Q;
                AppleMusicApplication.a.a();
                contentItems = socialPlaylistResponse2.getContentItems();
                MediaLibrary.e eVar2 = MediaLibrary.e.EntityTypeUnknown;
                if (com.apple.android.medialibrary.library.a.d0() != null) {
                    c1093a = new C1093a();
                    arrayList3 = new ArrayList();
                    it = contentItems.keySet().iterator();
                    z10 = false;
                    while (it.hasNext()) {
                        collectionItemView2 = contentItems.get(it.next());
                        if (collectionItemView2.getContentType() == 4) {
                            formerIds = collectionItemView2.getFormerIds();
                            if (formerIds != null) {
                                i10 = 0;
                                while (i10 < formerIds.length) {
                                    c1093a.put(formerIds[i10], collectionItemView2.getId());
                                    arrayList3.add(formerIds[i10]);
                                    i10++;
                                    z15 = z15;
                                }
                            }
                            z12 = z15;
                            if (collectionItemView2 instanceof PlaylistCollectionItem) {
                                playlistCollectionItem2 = (PlaylistCollectionItem) collectionItemView2;
                                if (playlistCollectionItem2.getId() != null) {
                                    arrayList3.add(playlistCollectionItem2.getId());
                                } else if (playlistCollectionItem2.getLibraryPlaylistId() != null) {
                                    arrayList3.add(playlistCollectionItem2.getLibraryPlaylistId());
                                    z10 = z12;
                                }
                            } else {
                                arrayList3.add(collectionItemView2.getId());
                            }
                        } else {
                            z12 = z15;
                        }
                        z15 = z12;
                    }
                    z11 = z15;
                    if (!arrayList3.isEmpty()) {
                        final CountDownLatch countDownLatch2 = new CountDownLatch(z11 ? 1 : 0);
                        arrayList4 = new ArrayList();
                        while (r6.hasNext()) {
                            if (z10) {
                                dVar = new M6.d(MediaLibrary.e.EntityTypeContainer, M6.d.b.ID_TYPE_UNIVERSAL_CLOUD_ID, str6);
                            } else {
                                dVar = new M6.d(MediaLibrary.e.EntityTypeContainer, M6.d.b.ID_TYPE_STORE_CLOUD_ID, str6);
                            }
                            arrayList4.add(dVar);
                        }
                        Fh.a.j jVar2 = Fh.a.f4432e;
                        N6.i.a aVar5 = new N6.i.a();
                        aVar5.f13181f = true;
                        aVar5.f13195n = z10;
                        ((com.apple.android.medialibrary.library.a) com.apple.android.medialibrary.library.a.d0()).D(arrayList4, aVar5.a()).j(new Dh.e() { // from class: e8.a
                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // Dh.e
                            public final void accept(Object obj2) {
                                l lVar = (l) obj2;
                                if (lVar != null && lVar.getItemCount() > 0) {
                                    for (int i12 = 0; i12 < lVar.getItemCount(); i12++) {
                                        BaseContentItem baseContentItem = (BaseContentItem) lVar.getItemAtIndex(i12);
                                        String cloudLibraryUniversalId = (z10 && (baseContentItem instanceof Playlist)) ? ((Playlist) baseContentItem).getCloudLibraryUniversalId() : baseContentItem.getId();
                                        C1093a c1093a2 = c1093a;
                                        if (c1093a2.containsKey(cloudLibraryUniversalId)) {
                                            cloudLibraryUniversalId = (String) c1093a2.get(cloudLibraryUniversalId);
                                        }
                                        BaseContentItem baseContentItem2 = (BaseContentItem) contentItems.get(cloudLibraryUniversalId);
                                        if (baseContentItem2 != null) {
                                            if (baseContentItem != null) {
                                                baseContentItem2.uniteDataFrom(baseContentItem);
                                            }
                                            baseContentItem2.setId(cloudLibraryUniversalId);
                                        }
                                    }
                                }
                                countDownLatch2.countDown();
                                if (lVar != null) {
                                    lVar.release();
                                }
                            }
                        }, jVar2);
                        countDownLatch2.await(10L, TimeUnit.SECONDS);
                    }
                }
                contentItems2 = socialPlaylistResponse2.getContentItems();
                itemIds = socialPlaylistResponse2.getItemIds();
                if (itemIds == null) {
                    itemIds = x.f36258a;
                }
                arrayList = new ArrayList();
                while (r2.hasNext()) {
                    collectionItemView = contentItems2.get(str7);
                    if (collectionItemView instanceof PlaylistCollectionItem) {
                        playlistCollectionItem = (PlaylistCollectionItem) collectionItemView;
                    } else {
                        playlistCollectionItem = null;
                    }
                    if (playlistCollectionItem != null) {
                        libraryPlaylistId = playlistCollectionItem.getLibraryPlaylistId();
                        if (libraryPlaylistId == null) {
                            str = libraryPlaylistId;
                        } else {
                            str = libraryPlaylistId;
                        }
                        kotlin.jvm.internal.l.d(str);
                        title = playlistCollectionItem.getTitle();
                        if (title == null) {
                            str2 = "";
                        } else {
                            str2 = title;
                        }
                        aVar = new p079db.a(str, str2, playlistCollectionItem.getSubTitle(), playlistCollectionItem.isSharedPlaylist(), playlistCollectionItem.getImageUrl());
                    } else {
                        aVar = null;
                    }
                    if (aVar != null) {
                        arrayList.add(aVar);
                    }
                }
                socialProfileEditViewModel.socialHelper.getClass();
                Mh.a aVar6 = new Mh.a(new w());
                this.f50376a = userProfile2;
                this.f50377b = arrayList;
                this.f50378c = 3;
                objB2 = p515z9.j.b(aVar6, this);
                if (objB2 != aVar2) {
                    arrayList2 = arrayList;
                    userProfile3 = userProfile2;
                    kotlin.jvm.internal.l.f(objB2, "toSuspendable(...)");
                    socialProfileAdditionalSettings = ((SocialProfileAdditionalSettingsResponse) objB2).additionalSettings;
                    if (socialProfileAdditionalSettings != null) {
                        z13 = true;
                        if (socialProfileAdditionalSettings.hideListeningTo) {
                        }
                        if (userProfile3 == null) {
                            Application context4 = socialProfileEditViewModel.getApplication();
                            C4153i c4153i5 = C4153i.f51285a;
                            kotlin.jvm.internal.l.g(context4, "context");
                            C5105b c5105b4 = C5105b.f60694a;
                            c5105b4.getClass();
                            objD = C5105b.a().d(C5105b.f60696c, -1);
                            if (((Number) objD).intValue() < 0) {
                                objD = null;
                            }
                            num = (Integer) objD;
                            c5105b4.getClass();
                            objD2 = C5105b.a().d(C5105b.f60695b, -1);
                            if (((Number) objD2).intValue() < 0) {
                                objD2 = null;
                            }
                            zK = a1.k();
                            c4153i = C4153i.f51285a;
                            if (num != null) {
                                kotlin.jvm.internal.l.g(c4153i, "<this>");
                            } else {
                                kotlin.jvm.internal.l.g(c4153i, "<this>");
                            }
                            if (zK) {
                                z14 = true;
                            } else {
                                z14 = false;
                            }
                        } else {
                            Application context5 = socialProfileEditViewModel.getApplication();
                            C4153i c4153i6 = C4153i.f51285a;
                            kotlin.jvm.internal.l.g(context5, "context");
                            C5105b c5105b5 = C5105b.f60694a;
                            c5105b5.getClass();
                            objD = C5105b.a().d(C5105b.f60696c, -1);
                            if (((Number) objD).intValue() < 0) {
                                objD = null;
                            }
                            num = (Integer) objD;
                            c5105b5.getClass();
                            objD2 = C5105b.a().d(C5105b.f60695b, -1);
                            if (((Number) objD2).intValue() < 0) {
                                objD2 = null;
                            }
                            zK = a1.k();
                            c4153i = C4153i.f51285a;
                            if (num != null) {
                                kotlin.jvm.internal.l.g(c4153i, "<this>");
                            } else {
                                kotlin.jvm.internal.l.g(c4153i, "<this>");
                            }
                            if (zK) {
                                z14 = true;
                            } else {
                                z14 = false;
                            }
                        }
                        MutableLiveData mutableLiveData3 = socialProfileEditViewModel._editUiState;
                        if (userProfile3 != null) {
                            str3 = "";
                        } else {
                            str3 = "";
                        }
                        if (userProfile3 != null) {
                            str4 = "";
                        } else {
                            str4 = "";
                        }
                        if (userProfile3 != null) {
                            str5 = null;
                        } else {
                            str5 = null;
                        }
                        mutableLiveData3.postValue(new com.apple.android.music.social.viewmodel.a.c(new p079db.b(str3, str4, str5, z14, arrayList2, !z16)));
                        return Unit.f62964a;
                    }
                    z13 = true;
                    if (userProfile3 == null) {
                        Application context6 = socialProfileEditViewModel.getApplication();
                        C4153i c4153i7 = C4153i.f51285a;
                        kotlin.jvm.internal.l.g(context6, "context");
                        C5105b c5105b6 = C5105b.f60694a;
                        c5105b6.getClass();
                        objD = C5105b.a().d(C5105b.f60696c, -1);
                        if (((Number) objD).intValue() < 0) {
                            objD = null;
                        }
                        num = (Integer) objD;
                        c5105b6.getClass();
                        objD2 = C5105b.a().d(C5105b.f60695b, -1);
                        if (((Number) objD2).intValue() < 0) {
                            objD2 = null;
                        }
                        zK = a1.k();
                        c4153i = C4153i.f51285a;
                        if (num != null) {
                            kotlin.jvm.internal.l.g(c4153i, "<this>");
                        } else {
                            kotlin.jvm.internal.l.g(c4153i, "<this>");
                        }
                        if (zK) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                    } else {
                        Application context7 = socialProfileEditViewModel.getApplication();
                        C4153i c4153i8 = C4153i.f51285a;
                        kotlin.jvm.internal.l.g(context7, "context");
                        C5105b c5105b7 = C5105b.f60694a;
                        c5105b7.getClass();
                        objD = C5105b.a().d(C5105b.f60696c, -1);
                        if (((Number) objD).intValue() < 0) {
                            objD = null;
                        }
                        num = (Integer) objD;
                        c5105b7.getClass();
                        objD2 = C5105b.a().d(C5105b.f60695b, -1);
                        if (((Number) objD2).intValue() < 0) {
                            objD2 = null;
                        }
                        zK = a1.k();
                        c4153i = C4153i.f51285a;
                        if (num != null) {
                            kotlin.jvm.internal.l.g(c4153i, "<this>");
                        } else {
                            kotlin.jvm.internal.l.g(c4153i, "<this>");
                        }
                        if (zK) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                    }
                    MutableLiveData mutableLiveData4 = socialProfileEditViewModel._editUiState;
                    if (userProfile3 != null) {
                        str3 = "";
                    } else {
                        str3 = "";
                    }
                    if (userProfile3 != null) {
                        str4 = "";
                    } else {
                        str4 = "";
                    }
                    if (userProfile3 != null) {
                        str5 = null;
                    } else {
                        str5 = null;
                    }
                    mutableLiveData4.postValue(new com.apple.android.music.social.viewmodel.a.c(new p079db.b(str3, str4, str5, z14, arrayList2, !z16)));
                    return Unit.f62964a;
                }
            }
            return aVar2;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e implements p308oi.a<String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final e f50380a = new e();

        @Override // p308oi.a
        public final /* bridge */ /* synthetic */ String invoke() {
            return "Error loading edit-profile data: ";
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.social.viewmodel.SocialProfileEditViewModel$saveEditProfile$1", f = "SocialProfileEditViewModel.kt", l = {BR.includedLayoutMargins, BR.isButtonEnabled, BR.isExplicit, BR.isGroup}, m = "invokeSuspend")
    public static final class f extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Map f50381a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f50382b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f50383c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public /* synthetic */ Object f50384d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ p079db.c f50385e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ Uri f50386f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ SocialProfileEditViewModel f50387g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(p079db.c cVar, Uri uri, SocialProfileEditViewModel socialProfileEditViewModel, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f50385e = cVar;
            this.f50386f = uri;
            this.f50387g = socialProfileEditViewModel;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            f fVar = new f(this.f50385e, this.f50386f, this.f50387g, continuation);
            fVar.f50384d = obj;
            return fVar;
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((f) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code duplicated, block: B:42:0x00c8  */
        /* JADX WARN: Code duplicated, block: B:45:0x00d7  */
        /* JADX WARN: Code duplicated, block: B:49:0x00fb  */
        /* JADX WARN: Code duplicated, block: B:52:0x0104  */
        /* JADX WARN: Code duplicated, block: B:54:0x011b  */
        /* JADX WARN: Code duplicated, block: B:56:0x011f  */
        /* JADX WARN: Code duplicated, block: B:58:0x0125  */
        /* JADX WARN: Code duplicated, block: B:64:0x0158  */
        /* JADX WARN: Code duplicated, block: B:66:0x015a A[DONT_INVERT, PHI: r14
          0x015a: PHI (r14v7 int) = (r14v6 int), (r14v8 int) binds: [B:55:0x011d, B:65:0x0159] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:67:0x015c  */
        /* JADX WARN: Code restructure failed: missing block: B:68:0x0167, code lost:
        
            if (r0 == r1) goto L69;
         */
        /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Object, java.util.List] */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r17) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 393
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.social.viewmodel.SocialProfileEditViewModel.f.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g implements p308oi.a<String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final g f50388a = new g();

        @Override // p308oi.a
        public final /* bridge */ /* synthetic */ String invoke() {
            return "Error saving edit-profile data: ";
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends p108ei.a implements D {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ SocialProfileEditViewModel f50389a;

        /* JADX WARN: Illegal instructions before constructor call */
        public h(SocialProfileEditViewModel socialProfileEditViewModel) {
            D.a aVar = D.a.f13561a;
            this.f50389a = socialProfileEditViewModel;
            super(aVar);
        }

        @Override // Nj.D
        public final void handleException(p108ei.e eVar, Throwable th2) {
            e eVar2 = e.f50380a;
            SocialProfileEditViewModel socialProfileEditViewModel = this.f50389a;
            C0984b.i(socialProfileEditViewModel, eVar2);
            socialProfileEditViewModel._editUiState.postValue(new com.apple.android.music.social.viewmodel.a.C0608a(th2));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends p108ei.a implements D {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ SocialProfileEditViewModel f50390a;

        /* JADX WARN: Illegal instructions before constructor call */
        public i(SocialProfileEditViewModel socialProfileEditViewModel) {
            D.a aVar = D.a.f13561a;
            this.f50390a = socialProfileEditViewModel;
            super(aVar);
        }

        @Override // Nj.D
        public final void handleException(p108ei.e eVar, Throwable th2) {
            g gVar = g.f50388a;
            SocialProfileEditViewModel socialProfileEditViewModel = this.f50390a;
            C0984b.i(socialProfileEditViewModel, gVar);
            socialProfileEditViewModel._saveResult.postValue(new T0(socialProfileEditViewModel.isNetworkError(th2) ? U0.NETWORK_FAIL : U0.FAIL, null, th2));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class j extends p108ei.a implements D {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ SocialProfileEditViewModel f50391a;

        /* JADX WARN: Illegal instructions before constructor call */
        public j(SocialProfileEditViewModel socialProfileEditViewModel) {
            D.a aVar = D.a.f13561a;
            this.f50391a = socialProfileEditViewModel;
            super(aVar);
        }

        @Override // Nj.D
        public final void handleException(p108ei.e eVar, Throwable th2) {
            b bVar = b.f50373a;
            SocialProfileEditViewModel socialProfileEditViewModel = this.f50391a;
            C0984b.i(socialProfileEditViewModel, bVar);
            socialProfileEditViewModel._deleteResult.postValue(new T0(socialProfileEditViewModel.isNetworkError(th2) ? U0.NETWORK_FAIL : U0.FAIL, null, th2));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SocialProfileEditViewModel(Application application, SavedStateHandle savedStateHandle) {
        super(application, savedStateHandle);
        kotlin.jvm.internal.l.g(application, "application");
        kotlin.jvm.internal.l.g(savedStateHandle, "savedStateHandle");
        this.socialHelper = new Xa.c();
        MutableLiveData<com.apple.android.music.social.viewmodel.a> mutableLiveData = new MutableLiveData<>(com.apple.android.music.social.viewmodel.a.b.f50508a);
        this._editUiState = mutableLiveData;
        this.editUiState = mutableLiveData;
        MutableLiveData<T0<Object>> mutableLiveData2 = new MutableLiveData<>();
        this._saveResult = mutableLiveData2;
        this.saveResult = mutableLiveData2;
        MutableLiveData<T0<Object>> mutableLiveData3 = new MutableLiveData<>();
        this._deleteResult = mutableLiveData3;
        this.deleteResult = mutableLiveData3;
        this.loadErrorHandler = new h(this);
        this.saveErrorHandler = new i(this);
        this.deleteErrorHandler = new j(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object commitHandle(String str, Continuation<? super Boolean> continuation) throws Throwable {
        a aVar;
        Error[] errors;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f50372e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f50372e = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object objF = aVar.f50370c;
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = aVar.f50372e;
        Error error = null;
        if (i11 == 0) {
            r.b(objF);
            Xa.q qVar = Xa.q.f26161a;
            Map mapA = F9.d.a(PersonalSocialProfile.Attribute.HANDLE, str);
            aVar.f50368a = this;
            aVar.f50369b = str;
            aVar.f50372e = 1;
            qVar.getClass();
            Xj.c cVar = Y.f13596a;
            objF = C1699g.f(Xj.b.f26480b, new Xa.x(mapA, null), aVar);
            if (objF == aVar2) {
                return aVar2;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = aVar.f50369b;
            this = aVar.f50368a;
            r.b(objF);
        }
        MediaApiResponse mediaApiResponse = (MediaApiResponse) objF;
        if (mediaApiResponse != null && (errors = mediaApiResponse.getErrors()) != null) {
            error = (Error) n.S(errors);
        }
        if (mediaApiResponse != null && error == null) {
            return Boolean.TRUE;
        }
        C0984b.i(this, new Rb.r(str, error));
        this.postSaveFailure(this.profileWriteFailureFor(error));
        return Boolean.FALSE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String commitHandle$lambda$3(String str, Error error) {
        Integer status = error != null ? error.getStatus() : null;
        String code = error != null ? error.getCode() : null;
        String detail = error != null ? error.getDetail() : null;
        StringBuilder sb2 = new StringBuilder("commitHandle(): handle '");
        sb2.append(str);
        sb2.append("' rejected status=");
        sb2.append(status);
        sb2.append(" code=");
        return k.c(sb2, code, " detail=", detail);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void postSaveFailure(p079db.f failure) {
        this._saveResult.postValue(new T0<>(U0.FAIL, failure, null));
    }

    public final void clearResults() {
        this._saveResult.setValue(null);
        this._deleteResult.setValue(null);
    }

    public final void deleteProfile() {
        this._deleteResult.postValue(new T0<>(U0.LOADING, null, null));
        p413u3.a aVarA = c0.a(this);
        Xj.c cVar = Y.f13596a;
        C1699g.c(aVarA, Xj.b.f26480b.plus(this.deleteErrorHandler), null, new c(null), 2);
    }

    public final H<T0<Object>> getDeleteResult() {
        return this.deleteResult;
    }

    public final H<com.apple.android.music.social.viewmodel.a> getEditUiState() {
        return this.editUiState;
    }

    public final H<T0<Object>> getSaveResult() {
        return this.saveResult;
    }

    public final void loadEditProfile() {
        this._editUiState.postValue(com.apple.android.music.social.viewmodel.a.b.f50508a);
        p413u3.a aVarA = c0.a(this);
        Xj.c cVar = Y.f13596a;
        C1699g.c(aVarA, Xj.b.f26480b.plus(this.loadErrorHandler), null, new d(null), 2);
    }

    public final void saveEditProfile(p079db.c request, Uri croppedImageUri) {
        kotlin.jvm.internal.l.g(request, "request");
        this._saveResult.postValue(new T0<>(U0.LOADING, null, null));
        p413u3.a aVarA = c0.a(this);
        Xj.c cVar = Y.f13596a;
        C1699g.c(aVarA, Xj.b.f26480b.plus(this.saveErrorHandler), null, new f(request, croppedImageUri, this, null), 2);
    }
}
