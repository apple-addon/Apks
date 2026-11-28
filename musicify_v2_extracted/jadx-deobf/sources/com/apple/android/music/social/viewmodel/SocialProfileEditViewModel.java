package com.apple.android.music.social.viewmodel;

import ai.C8541r;
import android.app.Application;
import android.net.Uri;
import androidx.lifecycle.AbstractC9138H;
import androidx.lifecycle.C9161c0;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.SavedStateHandle;
import bi.C10075n;
import bi.C10085x;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.common.C11590T0;
import com.apple.android.music.common.EnumC11592U0;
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
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.storeapi.model.UserProfile;
import com.apple.android.music.storeapi.model.UserProfileImage;
import com.apple.android.music.utils.C15564i;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.gson.Gson;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p047C3.C0514b;
import p067D1.C0767v;
import p083Dh.InterfaceC0873e;
import p108F.C1199a;
import p118F9.C1358d;
import p118F9.C1365k;
import p126Fh.C1434a;
import p259M6.C3651d;
import p270Mh.C3747a;
import p270Mh.C3759m;
import p279N5.C3869Y;
import p280N6.C3921i;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4046D;
import p292Nj.InterfaceC4052G;
import p368Rb.C5072r;
import p487Xa.C7754c;
import p487Xa.C7768q;
import p487Xa.C7775x;
import p487Xa.C7776y;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p602db.C18075a;
import p602db.C18076b;
import p602db.C18077c;
import p602db.C18080f;
import p625ei.AbstractC18306a;
import p625ei.InterfaceC18310e;
import p712ja.C19403T0;
import p712ja.C19418a1;
import p712ja.C19419b;
import p734kb.C19878B;
import p734kb.C19890d;
import p734kb.C19892f;
import p734kb.C19909w;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p890u3.C23408a;
import p979yh.C25431a;
import p993z9.C25772j;
import p994zb.C25789q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0082@¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u000f¢\u0006\u0004\b\u0014\u0010\u0013J\u001f\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\u000f¢\u0006\u0004\b\u001b\u0010\u0013R\u0014\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u001d\u0010$\u001a\b\u0012\u0004\u0012\u00020 0#8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R$\u0010*\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010)\u0018\u00010(0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010\"R'\u0010+\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010)\u0018\u00010(0#8\u0006¢\u0006\f\n\u0004\b+\u0010%\u001a\u0004\b,\u0010'R$\u0010-\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010)\u0018\u00010(0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010\"R'\u0010.\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010)\u0018\u00010(0#8\u0006¢\u0006\f\n\u0004\b.\u0010%\u001a\u0004\b/\u0010'R\u0014\u00101\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u00103\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00102R\u0014\u00104\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00102¨\u00065"}, m26487d2 = {"Lcom/apple/android/music/social/viewmodel/SocialProfileEditViewModel;", "Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "Landroidx/lifecycle/SavedStateHandle;", "savedStateHandle", "<init>", "(Landroid/app/Application;Landroidx/lifecycle/SavedStateHandle;)V", "", PersonalSocialProfile.Attribute.HANDLE, "", "commitHandle", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ldb/f;", "failure", "", "postSaveFailure", "(Ldb/f;)V", "clearResults", "()V", "loadEditProfile", "Ldb/c;", "request", "Landroid/net/Uri;", "croppedImageUri", "saveEditProfile", "(Ldb/c;Landroid/net/Uri;)V", "deleteProfile", "LXa/c;", "socialHelper", "LXa/c;", "Landroidx/lifecycle/MutableLiveData;", "Lcom/apple/android/music/social/viewmodel/a;", "_editUiState", "Landroidx/lifecycle/MutableLiveData;", "Landroidx/lifecycle/H;", "editUiState", "Landroidx/lifecycle/H;", "getEditUiState", "()Landroidx/lifecycle/H;", "Lcom/apple/android/music/common/T0;", "", "_saveResult", "saveResult", "getSaveResult", "_deleteResult", "deleteResult", "getDeleteResult", "LNj/D;", "loadErrorHandler", "LNj/D;", "saveErrorHandler", "deleteErrorHandler", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class SocialProfileEditViewModel extends ProfileEditViewModel {
    public static final int $stable = 8;
    private final MutableLiveData<C11590T0<Object>> _deleteResult;
    private final MutableLiveData<AbstractC15302a> _editUiState;
    private final MutableLiveData<C11590T0<Object>> _saveResult;
    private final InterfaceC4046D deleteErrorHandler;
    private final AbstractC9138H<C11590T0<Object>> deleteResult;
    private final AbstractC9138H<AbstractC15302a> editUiState;
    private final InterfaceC4046D loadErrorHandler;
    private final InterfaceC4046D saveErrorHandler;
    private final AbstractC9138H<C11590T0<Object>> saveResult;
    private final C7754c socialHelper;

    /* JADX INFO: renamed from: com.apple.android.music.social.viewmodel.SocialProfileEditViewModel$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.social.viewmodel.SocialProfileEditViewModel", m24904f = "SocialProfileEditViewModel.kt", m24905l = {C13449BR.isPointerOnTop}, m24906m = "commitHandle")
    public static final class C15248a extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public SocialProfileEditViewModel f51739a;

        /* JADX INFO: renamed from: b */
        public String f51740b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f51741c;

        /* JADX INFO: renamed from: e */
        public int f51743e;

        public C15248a(Continuation<? super C15248a> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f51741c = obj;
            this.f51743e |= Integer.MIN_VALUE;
            return SocialProfileEditViewModel.this.commitHandle(null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.viewmodel.SocialProfileEditViewModel$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15249b implements InterfaceC21222a<String> {

        /* JADX INFO: renamed from: a */
        public static final C15249b f51744a = new C15249b();

        @Override // p803oi.InterfaceC21222a
        public final /* bridge */ /* synthetic */ String invoke() {
            return "Error deleting social profile: ";
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.viewmodel.SocialProfileEditViewModel$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.social.viewmodel.SocialProfileEditViewModel$deleteProfile$1", m24904f = "SocialProfileEditViewModel.kt", m24905l = {C13449BR.lineText, C13449BR.lyrics}, m24906m = "invokeSuspend")
    public static final class C15250c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f51745a;

        public C15250c(Continuation<? super C15250c> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SocialProfileEditViewModel.this.new C15250c(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C15250c) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0057, code lost:
        
            if (r6 == r0) goto L15;
         */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f51745a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                SocialProfileEditViewModel.this.socialHelper.getClass();
                C3747a c3747a = new C3747a(new C19878B());
                this.f51745a = 1;
                if (C25772j.m32194b(c3747a, this) != enumC18475a) {
                }
                return enumC18475a;
            }
            if (i10 == 1) {
                C8541r.m11034b(obj);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            C7768q.m10244a((UserProfile) obj);
            SocialProfileEditViewModel.this._deleteResult.postValue(new C11590T0(EnumC11592U0.SUCCESS, null, null));
            return Unit.f64582a;
            C7768q.f26510a.getClass();
            C7768q.f26516g = true;
            C0767v.m1394e();
            long jDsid = C0767v.m1394e().m26791a().dsid();
            this.f51745a = 2;
            obj = C25789q.m32202a(jDsid, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.viewmodel.SocialProfileEditViewModel$d */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.social.viewmodel.SocialProfileEditViewModel$loadEditProfile$1", m24904f = "SocialProfileEditViewModel.kt", m24905l = {132, 135, C13449BR.gradientColorOverride}, m24906m = "invokeSuspend")
    public static final class C15251d extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public UserProfile f51747a;

        /* JADX INFO: renamed from: b */
        public ArrayList f51748b;

        /* JADX INFO: renamed from: c */
        public int f51749c;

        public C15251d(Continuation<? super C15251d> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SocialProfileEditViewModel.this.new C15251d(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C15251d) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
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
        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            Object objM32202a;
            UserProfile userProfile;
            Object objM32194b;
            UserProfile userProfile2;
            final Map<String, CollectionItemView> contentItems;
            Map<String, CollectionItemView> contentItems2;
            List<String> itemIds;
            ArrayList arrayList;
            Object objM32194b2;
            ArrayList arrayList2;
            UserProfile userProfile3;
            CollectionItemView collectionItemView;
            PlaylistCollectionItem playlistCollectionItem;
            C18075a c18075a;
            String libraryPlaylistId;
            String str;
            String title;
            String str2;
            final C1199a c1199a;
            ArrayList<String> arrayList3;
            Iterator<String> it;
            final boolean z10;
            boolean z11;
            ArrayList arrayList4;
            C3651d c3651d;
            CollectionItemView collectionItemView2;
            boolean z12;
            String[] formerIds;
            PlaylistCollectionItem playlistCollectionItem2;
            int i10;
            SocialProfileAdditionalSettings socialProfileAdditionalSettings;
            boolean z13;
            Object objM25679d;
            Integer num;
            Object objM25679d2;
            boolean zM25770k;
            C15564i c15564i;
            boolean z14;
            String str3;
            String str4;
            String str5;
            UserProfileImage profileImage;
            String url;
            String handle;
            String name;
            boolean z15 = true;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i11 = this.f51749c;
            SocialProfileEditViewModel socialProfileEditViewModel = SocialProfileEditViewModel.this;
            if (i11 == 0) {
                C8541r.m11034b(obj);
                long jDsid = C0767v.m1394e().m26791a().dsid();
                C0767v.m1394e();
                this.f51749c = 1;
                objM32202a = C25789q.m32202a(jDsid, this);
                if (objM32202a != enumC18475a) {
                }
                return enumC18475a;
            }
            if (i11 == 1) {
                C8541r.m11034b(obj);
                objM32202a = obj;
            } else {
                if (i11 == 2) {
                    userProfile = this.f51747a;
                    C8541r.m11034b(obj);
                    objM32194b = obj;
                    userProfile2 = userProfile;
                    SocialPlaylistResponse socialPlaylistResponse = (SocialPlaylistResponse) objM32194b;
                    AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                    AppleMusicApplication.C10541a.m15193a();
                    contentItems = socialPlaylistResponse.getContentItems();
                    MediaLibrary.EnumC10500e enumC10500e = MediaLibrary.EnumC10500e.EntityTypeUnknown;
                    if (C10503a.m15114d0() != null && ((C10503a) C10503a.m15114d0()).mo15094r()) {
                        c1199a = new C1199a();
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
                                        c1199a.put(formerIds[i10], collectionItemView2.getId());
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
                                    c3651d = new C3651d(MediaLibrary.EnumC10500e.EntityTypeContainer, C3651d.b.ID_TYPE_UNIVERSAL_CLOUD_ID, str6);
                                } else {
                                    c3651d = new C3651d(MediaLibrary.EnumC10500e.EntityTypeContainer, C3651d.b.ID_TYPE_STORE_CLOUD_ID, str6);
                                }
                                arrayList4.add(c3651d);
                            }
                            C1434a.j jVar = C1434a.f4452e;
                            C3921i.a aVar = new C3921i.a();
                            aVar.f13347f = true;
                            aVar.f13362n = z10;
                            ((C10503a) C10503a.m15114d0()).mo15064D(arrayList4, aVar.mo5990a()).m32295j(new InterfaceC0873e() { // from class: e8.a
                                /* JADX WARN: Multi-variable type inference failed */
                                @Override // p083Dh.InterfaceC0873e
                                public final void accept(Object obj2) {
                                    AbstractC10525l abstractC10525l = (AbstractC10525l) obj2;
                                    if (abstractC10525l != null && abstractC10525l.getItemCount() > 0) {
                                        for (int i12 = 0; i12 < abstractC10525l.getItemCount(); i12++) {
                                            BaseContentItem baseContentItem = (BaseContentItem) abstractC10525l.getItemAtIndex(i12);
                                            String cloudLibraryUniversalId = (z10 && (baseContentItem instanceof Playlist)) ? ((Playlist) baseContentItem).getCloudLibraryUniversalId() : baseContentItem.getId();
                                            C1199a c1199a2 = c1199a;
                                            if (c1199a2.containsKey(cloudLibraryUniversalId)) {
                                                cloudLibraryUniversalId = (String) c1199a2.get(cloudLibraryUniversalId);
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
                                    if (abstractC10525l != null) {
                                        abstractC10525l.release();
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
                        itemIds = C10085x.f36819a;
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
                            C19981l.m26522d(str);
                            title = playlistCollectionItem.getTitle();
                            if (title == null) {
                                str2 = "";
                            } else {
                                str2 = title;
                            }
                            c18075a = new C18075a(str, str2, playlistCollectionItem.getSubTitle(), playlistCollectionItem.isSharedPlaylist(), playlistCollectionItem.getImageUrl());
                        } else {
                            c18075a = null;
                        }
                        if (c18075a != null) {
                            arrayList.add(c18075a);
                        }
                    }
                    socialProfileEditViewModel.socialHelper.getClass();
                    C3747a c3747a = new C3747a(new C19909w());
                    this.f51747a = userProfile2;
                    this.f51748b = arrayList;
                    this.f51749c = 3;
                    objM32194b2 = C25772j.m32194b(c3747a, this);
                    if (objM32194b2 != enumC18475a) {
                        arrayList2 = arrayList;
                        userProfile3 = userProfile2;
                    }
                    return enumC18475a;
                }
                if (i11 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ArrayList arrayList5 = this.f51748b;
                userProfile3 = this.f51747a;
                C8541r.m11034b(obj);
                arrayList2 = arrayList5;
                objM32194b2 = obj;
            }
            C19981l.m26524f(objM32194b2, "toSuspendable(...)");
            socialProfileAdditionalSettings = ((SocialProfileAdditionalSettingsResponse) objM32194b2).additionalSettings;
            if (socialProfileAdditionalSettings != null) {
                z13 = true;
                boolean z16 = socialProfileAdditionalSettings.hideListeningTo;
                if (userProfile3 == null && userProfile3.getIsPrivate() == z13) {
                    z14 = true;
                } else {
                    Application context = socialProfileEditViewModel.getApplication();
                    C15564i c15564i2 = C15564i.f52666a;
                    C19981l.m26525g(context, "context");
                    C19419b c19419b = C19419b.f62274a;
                    c19419b.getClass();
                    objM25679d = C19419b.m25773a().m25679d(C19419b.f62276c, -1);
                    if (((Number) objM25679d).intValue() < 0) {
                        objM25679d = null;
                    }
                    num = (Integer) objM25679d;
                    c19419b.getClass();
                    objM25679d2 = C19419b.m25773a().m25679d(C19419b.f62275b, -1);
                    if (((Number) objM25679d2).intValue() < 0) {
                        objM25679d2 = null;
                    }
                    zM25770k = C19418a1.m25770k();
                    c15564i = C15564i.f52666a;
                    if (num != null || num.intValue() >= 18) {
                        C19981l.m26525g(c15564i, "<this>");
                    } else {
                        C19981l.m26525g(c15564i, "<this>");
                        zM25770k = true;
                    }
                    if (zM25770k) {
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
                mutableLiveData.postValue(new AbstractC15302a.c(new C18076b(str3, str4, str5, z14, arrayList2, !z16)));
                return Unit.f64582a;
            }
            z13 = true;
            if (userProfile3 == null) {
                Application context2 = socialProfileEditViewModel.getApplication();
                C15564i c15564i3 = C15564i.f52666a;
                C19981l.m26525g(context2, "context");
                C19419b c19419b2 = C19419b.f62274a;
                c19419b2.getClass();
                objM25679d = C19419b.m25773a().m25679d(C19419b.f62276c, -1);
                if (((Number) objM25679d).intValue() < 0) {
                    objM25679d = null;
                }
                num = (Integer) objM25679d;
                c19419b2.getClass();
                objM25679d2 = C19419b.m25773a().m25679d(C19419b.f62275b, -1);
                if (((Number) objM25679d2).intValue() < 0) {
                    objM25679d2 = null;
                }
                zM25770k = C19418a1.m25770k();
                c15564i = C15564i.f52666a;
                if (num != null) {
                    C19981l.m26525g(c15564i, "<this>");
                } else {
                    C19981l.m26525g(c15564i, "<this>");
                }
                if (zM25770k) {
                    z14 = true;
                } else {
                    z14 = false;
                }
            } else {
                Application context3 = socialProfileEditViewModel.getApplication();
                C15564i c15564i4 = C15564i.f52666a;
                C19981l.m26525g(context3, "context");
                C19419b c19419b3 = C19419b.f62274a;
                c19419b3.getClass();
                objM25679d = C19419b.m25773a().m25679d(C19419b.f62276c, -1);
                if (((Number) objM25679d).intValue() < 0) {
                    objM25679d = null;
                }
                num = (Integer) objM25679d;
                c19419b3.getClass();
                objM25679d2 = C19419b.m25773a().m25679d(C19419b.f62275b, -1);
                if (((Number) objM25679d2).intValue() < 0) {
                    objM25679d2 = null;
                }
                zM25770k = C19418a1.m25770k();
                c15564i = C15564i.f52666a;
                if (num != null) {
                    C19981l.m26525g(c15564i, "<this>");
                } else {
                    C19981l.m26525g(c15564i, "<this>");
                }
                if (zM25770k) {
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
            mutableLiveData2.postValue(new AbstractC15302a.c(new C18076b(str3, str4, str5, z14, arrayList2, !z16)));
            return Unit.f64582a;
            userProfile = (UserProfile) objM32202a;
            C7768q.m10244a(userProfile);
            Gson gson = C19892f.f64339a;
            C3759m c3759mM32294i = new C3747a(new C19890d()).m32294i(C25431a.m31570a());
            this.f51747a = userProfile;
            this.f51749c = 2;
            objM32194b = C25772j.m32194b(c3759mM32294i, this);
            if (objM32194b != enumC18475a) {
                userProfile2 = userProfile;
                SocialPlaylistResponse socialPlaylistResponse2 = (SocialPlaylistResponse) objM32194b;
                AppleMusicApplication appleMusicApplication2 = AppleMusicApplication.f38470Q;
                AppleMusicApplication.C10541a.m15193a();
                contentItems = socialPlaylistResponse2.getContentItems();
                MediaLibrary.EnumC10500e enumC10500e2 = MediaLibrary.EnumC10500e.EntityTypeUnknown;
                if (C10503a.m15114d0() != null) {
                    c1199a = new C1199a();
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
                                    c1199a.put(formerIds[i10], collectionItemView2.getId());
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
                                c3651d = new C3651d(MediaLibrary.EnumC10500e.EntityTypeContainer, C3651d.b.ID_TYPE_UNIVERSAL_CLOUD_ID, str6);
                            } else {
                                c3651d = new C3651d(MediaLibrary.EnumC10500e.EntityTypeContainer, C3651d.b.ID_TYPE_STORE_CLOUD_ID, str6);
                            }
                            arrayList4.add(c3651d);
                        }
                        C1434a.j jVar2 = C1434a.f4452e;
                        C3921i.a aVar2 = new C3921i.a();
                        aVar2.f13347f = true;
                        aVar2.f13362n = z10;
                        ((C10503a) C10503a.m15114d0()).mo15064D(arrayList4, aVar2.mo5990a()).m32295j(new InterfaceC0873e() { // from class: e8.a
                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // p083Dh.InterfaceC0873e
                            public final void accept(Object obj2) {
                                AbstractC10525l abstractC10525l = (AbstractC10525l) obj2;
                                if (abstractC10525l != null && abstractC10525l.getItemCount() > 0) {
                                    for (int i12 = 0; i12 < abstractC10525l.getItemCount(); i12++) {
                                        BaseContentItem baseContentItem = (BaseContentItem) abstractC10525l.getItemAtIndex(i12);
                                        String cloudLibraryUniversalId = (z10 && (baseContentItem instanceof Playlist)) ? ((Playlist) baseContentItem).getCloudLibraryUniversalId() : baseContentItem.getId();
                                        C1199a c1199a2 = c1199a;
                                        if (c1199a2.containsKey(cloudLibraryUniversalId)) {
                                            cloudLibraryUniversalId = (String) c1199a2.get(cloudLibraryUniversalId);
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
                                if (abstractC10525l != null) {
                                    abstractC10525l.release();
                                }
                            }
                        }, jVar2);
                        countDownLatch2.await(10L, TimeUnit.SECONDS);
                    }
                }
                contentItems2 = socialPlaylistResponse2.getContentItems();
                itemIds = socialPlaylistResponse2.getItemIds();
                if (itemIds == null) {
                    itemIds = C10085x.f36819a;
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
                        C19981l.m26522d(str);
                        title = playlistCollectionItem.getTitle();
                        if (title == null) {
                            str2 = "";
                        } else {
                            str2 = title;
                        }
                        c18075a = new C18075a(str, str2, playlistCollectionItem.getSubTitle(), playlistCollectionItem.isSharedPlaylist(), playlistCollectionItem.getImageUrl());
                    } else {
                        c18075a = null;
                    }
                    if (c18075a != null) {
                        arrayList.add(c18075a);
                    }
                }
                socialProfileEditViewModel.socialHelper.getClass();
                C3747a c3747a2 = new C3747a(new C19909w());
                this.f51747a = userProfile2;
                this.f51748b = arrayList;
                this.f51749c = 3;
                objM32194b2 = C25772j.m32194b(c3747a2, this);
                if (objM32194b2 != enumC18475a) {
                    arrayList2 = arrayList;
                    userProfile3 = userProfile2;
                    C19981l.m26524f(objM32194b2, "toSuspendable(...)");
                    socialProfileAdditionalSettings = ((SocialProfileAdditionalSettingsResponse) objM32194b2).additionalSettings;
                    if (socialProfileAdditionalSettings != null) {
                        z13 = true;
                        if (socialProfileAdditionalSettings.hideListeningTo) {
                        }
                        if (userProfile3 == null) {
                            Application context4 = socialProfileEditViewModel.getApplication();
                            C15564i c15564i5 = C15564i.f52666a;
                            C19981l.m26525g(context4, "context");
                            C19419b c19419b4 = C19419b.f62274a;
                            c19419b4.getClass();
                            objM25679d = C19419b.m25773a().m25679d(C19419b.f62276c, -1);
                            if (((Number) objM25679d).intValue() < 0) {
                                objM25679d = null;
                            }
                            num = (Integer) objM25679d;
                            c19419b4.getClass();
                            objM25679d2 = C19419b.m25773a().m25679d(C19419b.f62275b, -1);
                            if (((Number) objM25679d2).intValue() < 0) {
                                objM25679d2 = null;
                            }
                            zM25770k = C19418a1.m25770k();
                            c15564i = C15564i.f52666a;
                            if (num != null) {
                                C19981l.m26525g(c15564i, "<this>");
                            } else {
                                C19981l.m26525g(c15564i, "<this>");
                            }
                            if (zM25770k) {
                                z14 = true;
                            } else {
                                z14 = false;
                            }
                        } else {
                            Application context5 = socialProfileEditViewModel.getApplication();
                            C15564i c15564i6 = C15564i.f52666a;
                            C19981l.m26525g(context5, "context");
                            C19419b c19419b5 = C19419b.f62274a;
                            c19419b5.getClass();
                            objM25679d = C19419b.m25773a().m25679d(C19419b.f62276c, -1);
                            if (((Number) objM25679d).intValue() < 0) {
                                objM25679d = null;
                            }
                            num = (Integer) objM25679d;
                            c19419b5.getClass();
                            objM25679d2 = C19419b.m25773a().m25679d(C19419b.f62275b, -1);
                            if (((Number) objM25679d2).intValue() < 0) {
                                objM25679d2 = null;
                            }
                            zM25770k = C19418a1.m25770k();
                            c15564i = C15564i.f52666a;
                            if (num != null) {
                                C19981l.m26525g(c15564i, "<this>");
                            } else {
                                C19981l.m26525g(c15564i, "<this>");
                            }
                            if (zM25770k) {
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
                        mutableLiveData3.postValue(new AbstractC15302a.c(new C18076b(str3, str4, str5, z14, arrayList2, !z16)));
                        return Unit.f64582a;
                    }
                    z13 = true;
                    if (userProfile3 == null) {
                        Application context6 = socialProfileEditViewModel.getApplication();
                        C15564i c15564i7 = C15564i.f52666a;
                        C19981l.m26525g(context6, "context");
                        C19419b c19419b6 = C19419b.f62274a;
                        c19419b6.getClass();
                        objM25679d = C19419b.m25773a().m25679d(C19419b.f62276c, -1);
                        if (((Number) objM25679d).intValue() < 0) {
                            objM25679d = null;
                        }
                        num = (Integer) objM25679d;
                        c19419b6.getClass();
                        objM25679d2 = C19419b.m25773a().m25679d(C19419b.f62275b, -1);
                        if (((Number) objM25679d2).intValue() < 0) {
                            objM25679d2 = null;
                        }
                        zM25770k = C19418a1.m25770k();
                        c15564i = C15564i.f52666a;
                        if (num != null) {
                            C19981l.m26525g(c15564i, "<this>");
                        } else {
                            C19981l.m26525g(c15564i, "<this>");
                        }
                        if (zM25770k) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                    } else {
                        Application context7 = socialProfileEditViewModel.getApplication();
                        C15564i c15564i8 = C15564i.f52666a;
                        C19981l.m26525g(context7, "context");
                        C19419b c19419b7 = C19419b.f62274a;
                        c19419b7.getClass();
                        objM25679d = C19419b.m25773a().m25679d(C19419b.f62276c, -1);
                        if (((Number) objM25679d).intValue() < 0) {
                            objM25679d = null;
                        }
                        num = (Integer) objM25679d;
                        c19419b7.getClass();
                        objM25679d2 = C19419b.m25773a().m25679d(C19419b.f62275b, -1);
                        if (((Number) objM25679d2).intValue() < 0) {
                            objM25679d2 = null;
                        }
                        zM25770k = C19418a1.m25770k();
                        c15564i = C15564i.f52666a;
                        if (num != null) {
                            C19981l.m26525g(c15564i, "<this>");
                        } else {
                            C19981l.m26525g(c15564i, "<this>");
                        }
                        if (zM25770k) {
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
                    mutableLiveData4.postValue(new AbstractC15302a.c(new C18076b(str3, str4, str5, z14, arrayList2, !z16)));
                    return Unit.f64582a;
                }
            }
            return enumC18475a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.viewmodel.SocialProfileEditViewModel$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15252e implements InterfaceC21222a<String> {

        /* JADX INFO: renamed from: a */
        public static final C15252e f51751a = new C15252e();

        @Override // p803oi.InterfaceC21222a
        public final /* bridge */ /* synthetic */ String invoke() {
            return "Error loading edit-profile data: ";
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.viewmodel.SocialProfileEditViewModel$f */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.social.viewmodel.SocialProfileEditViewModel$saveEditProfile$1", m24904f = "SocialProfileEditViewModel.kt", m24905l = {C13449BR.includedLayoutMargins, C13449BR.isButtonEnabled, C13449BR.isExplicit, C13449BR.isGroup}, m24906m = "invokeSuspend")
    public static final class C15253f extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public Map f51752a;

        /* JADX INFO: renamed from: b */
        public int f51753b;

        /* JADX INFO: renamed from: c */
        public int f51754c;

        /* JADX INFO: renamed from: d */
        public /* synthetic */ Object f51755d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ C18077c f51756e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ Uri f51757f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ SocialProfileEditViewModel f51758g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C15253f(C18077c c18077c, Uri uri, SocialProfileEditViewModel socialProfileEditViewModel, Continuation<? super C15253f> continuation) {
            super(2, continuation);
            this.f51756e = c18077c;
            this.f51757f = uri;
            this.f51758g = socialProfileEditViewModel;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C15253f c15253f = new C15253f(this.f51756e, this.f51757f, this.f51758g, continuation);
            c15253f.f51755d = obj;
            return c15253f;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C15253f) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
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
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            InterfaceC4052G interfaceC4052G;
            int i10;
            Map linkedHashMap;
            UserProfileImage userProfileImage;
            Object objUploadImageToServer;
            Map map;
            Map map2;
            Object objM10245d;
            InterfaceC4052G interfaceC4052G2;
            String token;
            MediaLibrary mediaLibraryM15114d0;
            ?? r10;
            int i11;
            Object objCommitHandle;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i12 = this.f51754c;
            SocialProfileEditViewModel socialProfileEditViewModel = this.f51758g;
            C18077c c18077c = this.f51756e;
            String str = c18077c.f58203b;
            if (i12 != 0) {
                if (i12 == 1) {
                    int i13 = this.f51753b;
                    map = this.f51752a;
                    interfaceC4052G = (InterfaceC4052G) this.f51755d;
                    C8541r.m11034b(obj);
                    i10 = i13;
                    objUploadImageToServer = obj;
                } else {
                    if (i12 == 2) {
                        int i14 = this.f51753b;
                        map2 = this.f51752a;
                        interfaceC4052G2 = (InterfaceC4052G) this.f51755d;
                        C8541r.m11034b(obj);
                        i10 = i14;
                        objM10245d = obj;
                        if (!((Boolean) objM10245d).booleanValue()) {
                            C0514b.m950i(interfaceC4052G2, new C3869Y(map2, 5));
                            socialProfileEditViewModel.postSaveFailure(new C18080f(R.string.userprofile_update_common_error_onboarding_title, null));
                            return Unit.f64582a;
                        }
                        if (!c18077c.f58210i) {
                            if (i10 != 0) {
                                this.f51755d = null;
                                this.f51752a = null;
                                this.f51754c = 4;
                                objCommitHandle = socialProfileEditViewModel.commitHandle(str, this);
                            }
                            C19403T0.m25726n(true);
                            socialProfileEditViewModel._saveResult.postValue(new C11590T0(EnumC11592U0.SUCCESS, null, null));
                            return Unit.f64582a;
                        }
                        mediaLibraryM15114d0 = C10503a.m15114d0();
                        if (mediaLibraryM15114d0 != null && ((C10503a) mediaLibraryM15114d0).isReady()) {
                            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                            AppleMusicApplication.C10541a.m15195c().m15192l(MediaLibrary.EnumC10502g.UserInitiatedPoll, null, null);
                        }
                        C7768q c7768q = C7768q.f26510a;
                        r10 = c18077c.f58205d;
                        this.f51755d = null;
                        this.f51752a = null;
                        this.f51753b = i10;
                        this.f51754c = 3;
                        c7768q.getClass();
                        C7858c c7858c = C4087Y.f13770a;
                        if (C4101g.m6224f(ExecutorC7857b.f26834b, new C7776y(r10, null), this) != enumC18475a) {
                            i11 = i10;
                            i10 = i11;
                            if (i10 != 0) {
                                this.f51755d = null;
                                this.f51752a = null;
                                this.f51754c = 4;
                                objCommitHandle = socialProfileEditViewModel.commitHandle(str, this);
                            }
                            C19403T0.m25726n(true);
                            socialProfileEditViewModel._saveResult.postValue(new C11590T0(EnumC11592U0.SUCCESS, null, null));
                            return Unit.f64582a;
                        }
                        return enumC18475a;
                    }
                    if (i12 == 3) {
                        i11 = this.f51753b;
                        C8541r.m11034b(obj);
                        i10 = i11;
                        if (i10 != 0) {
                            this.f51755d = null;
                            this.f51752a = null;
                            this.f51754c = 4;
                            objCommitHandle = socialProfileEditViewModel.commitHandle(str, this);
                        }
                        C19403T0.m25726n(true);
                        socialProfileEditViewModel._saveResult.postValue(new C11590T0(EnumC11592U0.SUCCESS, null, null));
                        return Unit.f64582a;
                    }
                    if (i12 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                    objCommitHandle = obj;
                }
                if (!((Boolean) objCommitHandle).booleanValue()) {
                    return Unit.f64582a;
                }
                C19403T0.m25726n(true);
                socialProfileEditViewModel._saveResult.postValue(new C11590T0(EnumC11592U0.SUCCESS, null, null));
                return Unit.f64582a;
            }
            C8541r.m11034b(obj);
            interfaceC4052G = (InterfaceC4052G) this.f51755d;
            String str2 = c18077c.f58207f;
            String str3 = c18077c.f58202a;
            boolean zM26521c = C19981l.m26521c(str3, str2);
            i10 = !C19981l.m26521c(str, c18077c.f58208g) ? 1 : 0;
            Uri uri = this.f51757f;
            boolean z10 = (uri == null || uri.equals(Uri.EMPTY)) ? false : true;
            linkedHashMap = new LinkedHashMap();
            if (!zM26521c) {
                linkedHashMap.put("name", str3);
            }
            if (z10) {
                socialProfileEditViewModel.setCroppedImageFileUri(uri);
                byte[] imageData = socialProfileEditViewModel.readImageData();
                if (imageData != null) {
                    this.f51755d = interfaceC4052G;
                    this.f51752a = linkedHashMap;
                    this.f51753b = i10;
                    this.f51754c = 1;
                    objUploadImageToServer = socialProfileEditViewModel.uploadImageToServer(imageData, this);
                    if (objUploadImageToServer != enumC18475a) {
                        map = linkedHashMap;
                    }
                } else {
                    userProfileImage = null;
                    if (userProfileImage != null && (token = userProfileImage.getToken()) != null) {
                        linkedHashMap.put(PersonalSocialProfile.Attribute.ARTWORK_TOKEN, token);
                    }
                    map2 = linkedHashMap;
                    if (c18077c.f58209h) {
                        map2.put(PersonalSocialProfile.Attribute.IS_PRIVATE, Boolean.valueOf(c18077c.f58204c));
                    }
                    if (c18077c.f58211j) {
                        map2.put(PersonalSocialProfile.Attribute.HIDE_LISTENING_TO, Boolean.valueOf(!c18077c.f58206e));
                    }
                    C7768q c7768q2 = C7768q.f26510a;
                    this.f51755d = interfaceC4052G;
                    this.f51752a = map2;
                    this.f51753b = i10;
                    this.f51754c = 2;
                    c7768q2.getClass();
                    objM10245d = C7768q.m10245d(map2, this);
                    if (objM10245d != enumC18475a) {
                        interfaceC4052G2 = interfaceC4052G;
                        if (!((Boolean) objM10245d).booleanValue()) {
                            C0514b.m950i(interfaceC4052G2, new C3869Y(map2, 5));
                            socialProfileEditViewModel.postSaveFailure(new C18080f(R.string.userprofile_update_common_error_onboarding_title, null));
                            return Unit.f64582a;
                        }
                        if (!c18077c.f58210i) {
                            if (i10 != 0) {
                                this.f51755d = null;
                                this.f51752a = null;
                                this.f51754c = 4;
                                objCommitHandle = socialProfileEditViewModel.commitHandle(str, this);
                            }
                            C19403T0.m25726n(true);
                            socialProfileEditViewModel._saveResult.postValue(new C11590T0(EnumC11592U0.SUCCESS, null, null));
                            return Unit.f64582a;
                        }
                        mediaLibraryM15114d0 = C10503a.m15114d0();
                        if (mediaLibraryM15114d0 != null) {
                            AppleMusicApplication appleMusicApplication2 = AppleMusicApplication.f38470Q;
                            AppleMusicApplication.C10541a.m15195c().m15192l(MediaLibrary.EnumC10502g.UserInitiatedPoll, null, null);
                        }
                        C7768q c7768q3 = C7768q.f26510a;
                        r10 = c18077c.f58205d;
                        this.f51755d = null;
                        this.f51752a = null;
                        this.f51753b = i10;
                        this.f51754c = 3;
                        c7768q3.getClass();
                        C7858c c7858c2 = C4087Y.f13770a;
                        if (C4101g.m6224f(ExecutorC7857b.f26834b, new C7776y(r10, null), this) != enumC18475a) {
                            i11 = i10;
                            i10 = i11;
                            if (i10 != 0) {
                                this.f51755d = null;
                                this.f51752a = null;
                                this.f51754c = 4;
                                objCommitHandle = socialProfileEditViewModel.commitHandle(str, this);
                            }
                            C19403T0.m25726n(true);
                            socialProfileEditViewModel._saveResult.postValue(new C11590T0(EnumC11592U0.SUCCESS, null, null));
                            return Unit.f64582a;
                        }
                    }
                }
            } else {
                if (C19981l.m26521c(uri, Uri.EMPTY)) {
                    linkedHashMap.put(PersonalSocialProfile.Attribute.ARTWORK_TOKEN, " ");
                }
                map2 = linkedHashMap;
                if (c18077c.f58209h) {
                    map2.put(PersonalSocialProfile.Attribute.IS_PRIVATE, Boolean.valueOf(c18077c.f58204c));
                }
                if (c18077c.f58211j) {
                    map2.put(PersonalSocialProfile.Attribute.HIDE_LISTENING_TO, Boolean.valueOf(!c18077c.f58206e));
                }
                C7768q c7768q4 = C7768q.f26510a;
                this.f51755d = interfaceC4052G;
                this.f51752a = map2;
                this.f51753b = i10;
                this.f51754c = 2;
                c7768q4.getClass();
                objM10245d = C7768q.m10245d(map2, this);
                if (objM10245d != enumC18475a) {
                    interfaceC4052G2 = interfaceC4052G;
                    if (!((Boolean) objM10245d).booleanValue()) {
                        C0514b.m950i(interfaceC4052G2, new C3869Y(map2, 5));
                        socialProfileEditViewModel.postSaveFailure(new C18080f(R.string.userprofile_update_common_error_onboarding_title, null));
                        return Unit.f64582a;
                    }
                    if (!c18077c.f58210i) {
                        if (i10 != 0) {
                            this.f51755d = null;
                            this.f51752a = null;
                            this.f51754c = 4;
                            objCommitHandle = socialProfileEditViewModel.commitHandle(str, this);
                        }
                        C19403T0.m25726n(true);
                        socialProfileEditViewModel._saveResult.postValue(new C11590T0(EnumC11592U0.SUCCESS, null, null));
                        return Unit.f64582a;
                    }
                    mediaLibraryM15114d0 = C10503a.m15114d0();
                    if (mediaLibraryM15114d0 != null) {
                        AppleMusicApplication appleMusicApplication3 = AppleMusicApplication.f38470Q;
                        AppleMusicApplication.C10541a.m15195c().m15192l(MediaLibrary.EnumC10502g.UserInitiatedPoll, null, null);
                    }
                    C7768q c7768q5 = C7768q.f26510a;
                    r10 = c18077c.f58205d;
                    this.f51755d = null;
                    this.f51752a = null;
                    this.f51753b = i10;
                    this.f51754c = 3;
                    c7768q5.getClass();
                    C7858c c7858c3 = C4087Y.f13770a;
                    if (C4101g.m6224f(ExecutorC7857b.f26834b, new C7776y(r10, null), this) != enumC18475a) {
                        i11 = i10;
                        i10 = i11;
                        if (i10 != 0) {
                            this.f51755d = null;
                            this.f51752a = null;
                            this.f51754c = 4;
                            objCommitHandle = socialProfileEditViewModel.commitHandle(str, this);
                        }
                        C19403T0.m25726n(true);
                        socialProfileEditViewModel._saveResult.postValue(new C11590T0(EnumC11592U0.SUCCESS, null, null));
                        return Unit.f64582a;
                    }
                }
            }
            return enumC18475a;
            userProfileImage = (UserProfileImage) objUploadImageToServer;
            linkedHashMap = map;
            if (userProfileImage != null) {
                linkedHashMap.put(PersonalSocialProfile.Attribute.ARTWORK_TOKEN, token);
            }
            map2 = linkedHashMap;
            if (c18077c.f58209h) {
                map2.put(PersonalSocialProfile.Attribute.IS_PRIVATE, Boolean.valueOf(c18077c.f58204c));
            }
            if (c18077c.f58211j) {
                map2.put(PersonalSocialProfile.Attribute.HIDE_LISTENING_TO, Boolean.valueOf(!c18077c.f58206e));
            }
            C7768q c7768q6 = C7768q.f26510a;
            this.f51755d = interfaceC4052G;
            this.f51752a = map2;
            this.f51753b = i10;
            this.f51754c = 2;
            c7768q6.getClass();
            objM10245d = C7768q.m10245d(map2, this);
            if (objM10245d != enumC18475a) {
                interfaceC4052G2 = interfaceC4052G;
                if (!((Boolean) objM10245d).booleanValue()) {
                    C0514b.m950i(interfaceC4052G2, new C3869Y(map2, 5));
                    socialProfileEditViewModel.postSaveFailure(new C18080f(R.string.userprofile_update_common_error_onboarding_title, null));
                    return Unit.f64582a;
                }
                if (!c18077c.f58210i) {
                    if (i10 != 0) {
                        this.f51755d = null;
                        this.f51752a = null;
                        this.f51754c = 4;
                        objCommitHandle = socialProfileEditViewModel.commitHandle(str, this);
                    }
                    C19403T0.m25726n(true);
                    socialProfileEditViewModel._saveResult.postValue(new C11590T0(EnumC11592U0.SUCCESS, null, null));
                    return Unit.f64582a;
                }
                mediaLibraryM15114d0 = C10503a.m15114d0();
                if (mediaLibraryM15114d0 != null) {
                    AppleMusicApplication appleMusicApplication4 = AppleMusicApplication.f38470Q;
                    AppleMusicApplication.C10541a.m15195c().m15192l(MediaLibrary.EnumC10502g.UserInitiatedPoll, null, null);
                }
                C7768q c7768q7 = C7768q.f26510a;
                r10 = c18077c.f58205d;
                this.f51755d = null;
                this.f51752a = null;
                this.f51753b = i10;
                this.f51754c = 3;
                c7768q7.getClass();
                C7858c c7858c4 = C4087Y.f13770a;
                if (C4101g.m6224f(ExecutorC7857b.f26834b, new C7776y(r10, null), this) != enumC18475a) {
                    i11 = i10;
                    i10 = i11;
                    if (i10 != 0) {
                        this.f51755d = null;
                        this.f51752a = null;
                        this.f51754c = 4;
                        objCommitHandle = socialProfileEditViewModel.commitHandle(str, this);
                    }
                    C19403T0.m25726n(true);
                    socialProfileEditViewModel._saveResult.postValue(new C11590T0(EnumC11592U0.SUCCESS, null, null));
                    return Unit.f64582a;
                }
            }
            return enumC18475a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.viewmodel.SocialProfileEditViewModel$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15254g implements InterfaceC21222a<String> {

        /* JADX INFO: renamed from: a */
        public static final C15254g f51759a = new C15254g();

        @Override // p803oi.InterfaceC21222a
        public final /* bridge */ /* synthetic */ String invoke() {
            return "Error saving edit-profile data: ";
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.viewmodel.SocialProfileEditViewModel$h */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15255h extends AbstractC18306a implements InterfaceC4046D {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ SocialProfileEditViewModel f51760a;

        /* JADX WARN: Illegal instructions before constructor call */
        public C15255h(SocialProfileEditViewModel socialProfileEditViewModel) {
            InterfaceC4046D.a aVar = InterfaceC4046D.a.f13735a;
            this.f51760a = socialProfileEditViewModel;
            super(aVar);
        }

        @Override // p292Nj.InterfaceC4046D
        public final void handleException(InterfaceC18310e interfaceC18310e, Throwable th2) {
            C15252e c15252e = C15252e.f51751a;
            SocialProfileEditViewModel socialProfileEditViewModel = this.f51760a;
            C0514b.m950i(socialProfileEditViewModel, c15252e);
            socialProfileEditViewModel._editUiState.postValue(new AbstractC15302a.a(th2));
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.viewmodel.SocialProfileEditViewModel$i */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15256i extends AbstractC18306a implements InterfaceC4046D {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ SocialProfileEditViewModel f51761a;

        /* JADX WARN: Illegal instructions before constructor call */
        public C15256i(SocialProfileEditViewModel socialProfileEditViewModel) {
            InterfaceC4046D.a aVar = InterfaceC4046D.a.f13735a;
            this.f51761a = socialProfileEditViewModel;
            super(aVar);
        }

        @Override // p292Nj.InterfaceC4046D
        public final void handleException(InterfaceC18310e interfaceC18310e, Throwable th2) {
            C15254g c15254g = C15254g.f51759a;
            SocialProfileEditViewModel socialProfileEditViewModel = this.f51761a;
            C0514b.m950i(socialProfileEditViewModel, c15254g);
            socialProfileEditViewModel._saveResult.postValue(new C11590T0(socialProfileEditViewModel.isNetworkError(th2) ? EnumC11592U0.NETWORK_FAIL : EnumC11592U0.FAIL, null, th2));
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.viewmodel.SocialProfileEditViewModel$j */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15257j extends AbstractC18306a implements InterfaceC4046D {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ SocialProfileEditViewModel f51762a;

        /* JADX WARN: Illegal instructions before constructor call */
        public C15257j(SocialProfileEditViewModel socialProfileEditViewModel) {
            InterfaceC4046D.a aVar = InterfaceC4046D.a.f13735a;
            this.f51762a = socialProfileEditViewModel;
            super(aVar);
        }

        @Override // p292Nj.InterfaceC4046D
        public final void handleException(InterfaceC18310e interfaceC18310e, Throwable th2) {
            C15249b c15249b = C15249b.f51744a;
            SocialProfileEditViewModel socialProfileEditViewModel = this.f51762a;
            C0514b.m950i(socialProfileEditViewModel, c15249b);
            socialProfileEditViewModel._deleteResult.postValue(new C11590T0(socialProfileEditViewModel.isNetworkError(th2) ? EnumC11592U0.NETWORK_FAIL : EnumC11592U0.FAIL, null, th2));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SocialProfileEditViewModel(Application application, SavedStateHandle savedStateHandle) {
        super(application, savedStateHandle);
        C19981l.m26525g(application, "application");
        C19981l.m26525g(savedStateHandle, "savedStateHandle");
        this.socialHelper = new C7754c();
        MutableLiveData<AbstractC15302a> mutableLiveData = new MutableLiveData<>(AbstractC15302a.b.f51879a);
        this._editUiState = mutableLiveData;
        this.editUiState = mutableLiveData;
        MutableLiveData<C11590T0<Object>> mutableLiveData2 = new MutableLiveData<>();
        this._saveResult = mutableLiveData2;
        this.saveResult = mutableLiveData2;
        MutableLiveData<C11590T0<Object>> mutableLiveData3 = new MutableLiveData<>();
        this._deleteResult = mutableLiveData3;
        this.deleteResult = mutableLiveData3;
        this.loadErrorHandler = new C15255h(this);
        this.saveErrorHandler = new C15256i(this);
        this.deleteErrorHandler = new C15257j(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object commitHandle(String str, Continuation<? super Boolean> continuation) throws Throwable {
        C15248a c15248a;
        Error[] errors;
        if (continuation instanceof C15248a) {
            c15248a = (C15248a) continuation;
            int i10 = c15248a.f51743e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c15248a.f51743e = i10 - Integer.MIN_VALUE;
            } else {
                c15248a = new C15248a(continuation);
            }
        } else {
            c15248a = new C15248a(continuation);
        }
        Object objM6224f = c15248a.f51741c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c15248a.f51743e;
        Error error = null;
        if (i11 == 0) {
            C8541r.m11034b(objM6224f);
            C7768q c7768q = C7768q.f26510a;
            Map mapM2285a = C1358d.m2285a(PersonalSocialProfile.Attribute.HANDLE, str);
            c15248a.f51739a = this;
            c15248a.f51740b = str;
            c15248a.f51743e = 1;
            c7768q.getClass();
            C7858c c7858c = C4087Y.f13770a;
            objM6224f = C4101g.m6224f(ExecutorC7857b.f26834b, new C7775x(mapM2285a, null), c15248a);
            if (objM6224f == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = c15248a.f51740b;
            this = c15248a.f51739a;
            C8541r.m11034b(objM6224f);
        }
        MediaApiResponse mediaApiResponse = (MediaApiResponse) objM6224f;
        if (mediaApiResponse != null && (errors = mediaApiResponse.getErrors()) != null) {
            error = (Error) C10075n.m14359S(errors);
        }
        if (mediaApiResponse != null && error == null) {
            return Boolean.TRUE;
        }
        C0514b.m950i(this, new C5072r(str, error));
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
        return C1365k.m2299c(sb2, code, " detail=", detail);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void postSaveFailure(C18080f failure) {
        this._saveResult.postValue(new C11590T0<>(EnumC11592U0.FAIL, failure, null));
    }

    public final void clearResults() {
        this._saveResult.setValue(null);
        this._deleteResult.setValue(null);
    }

    public final void deleteProfile() {
        this._deleteResult.postValue(new C11590T0<>(EnumC11592U0.LOADING, null, null));
        C23408a c23408aM12808a = C9161c0.m12808a(this);
        C7858c c7858c = C4087Y.f13770a;
        C4101g.m6221c(c23408aM12808a, ExecutorC7857b.f26834b.plus(this.deleteErrorHandler), null, new C15250c(null), 2);
    }

    public final AbstractC9138H<C11590T0<Object>> getDeleteResult() {
        return this.deleteResult;
    }

    public final AbstractC9138H<AbstractC15302a> getEditUiState() {
        return this.editUiState;
    }

    public final AbstractC9138H<C11590T0<Object>> getSaveResult() {
        return this.saveResult;
    }

    public final void loadEditProfile() {
        this._editUiState.postValue(AbstractC15302a.b.f51879a);
        C23408a c23408aM12808a = C9161c0.m12808a(this);
        C7858c c7858c = C4087Y.f13770a;
        C4101g.m6221c(c23408aM12808a, ExecutorC7857b.f26834b.plus(this.loadErrorHandler), null, new C15251d(null), 2);
    }

    public final void saveEditProfile(C18077c request, Uri croppedImageUri) {
        C19981l.m26525g(request, "request");
        this._saveResult.postValue(new C11590T0<>(EnumC11592U0.LOADING, null, null));
        C23408a c23408aM12808a = C9161c0.m12808a(this);
        C7858c c7858c = C4087Y.f13770a;
        C4101g.m6221c(c23408aM12808a, ExecutorC7857b.f26834b.plus(this.saveErrorHandler), null, new C15253f(request, croppedImageUri, this, null), 2);
    }
}
