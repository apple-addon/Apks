package com.apple.android.music.viewmodel;

import ai.C8535l;
import ai.C8541r;
import ai.InterfaceC8534k;
import android.app.Application;
import androidx.lifecycle.AbstractC9138H;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.C9161c0;
import androidx.lifecycle.MutableLiveData;
import bi.C10055G;
import bi.C10056H;
import bi.C10077p;
import bi.C10083v;
import bi.C10086y;
import com.apple.android.music.common.C11590T0;
import com.apple.android.music.common.EnumC11592U0;
import com.apple.android.music.library3.C12947Q0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.SocialProfile;
import com.apple.android.music.mediaapi.models.internals.ResultsResponse;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.mediaapi.repository.MediaApiSocialResponse;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.utils.C15588t0;
import com.google.android.exoplayer2.util.MimeTypes;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19960B;
import kotlin.jvm.internal.C19981l;
import p067D1.C0767v;
import p116F7.C1323f;
import p274N0.C3793i;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4046D;
import p292Nj.InterfaceC4052G;
import p292Nj.InterfaceC4124r0;
import p324P9.C4589a;
import p324P9.C4594f;
import p355Qj.InterfaceC4864g;
import p355Qj.InterfaceC4866h;
import p355Qj.InterfaceC4879n0;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p625ei.AbstractC18306a;
import p625ei.InterfaceC18310e;
import p712ja.C19403T0;
import p803oi.InterfaceC21237p;
import p890u3.C23408a;
import p929w9.InterfaceC24474a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0004\b\u0007\u0018\u0000 .2\u00020\u0001:\u0001/B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ9\u0010\u0010\u001a.\u0012*\u0012(\u0012$\u0012\"\u0012\u0004\u0012\u00020\f\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u000e0\r0\u000b0\n0\t¢\u0006\u0004\b\u0010\u0010\u0011J\u001b\u0010\u0014\u001a\u00020\u00062\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\f0\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u001a\u0010\bR\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001b\u0010#\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"RG\u0010(\u001a.\u0012*\u0012(\u0012$\u0012\"\u0012\u0004\u0012\u00020\f\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u000e0\r0\u000b0\n0$8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b%\u0010 \u001a\u0004\b&\u0010'R4\u0010*\u001a\"\u0012\u0004\u0012\u00020\f\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u000e0\r0)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R&\u0010-\u001a\u0014\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0,0)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010+¨\u00060"}, m26487d2 = {"Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "<init>", "(Landroid/app/Application;)V", "", "loadSocialBadgingMap", "()V", "Landroidx/lifecycle/H;", "Lcom/apple/android/music/common/T0;", "", "", "", "Lcom/apple/android/music/utils/t0;", "Lcom/apple/android/music/mediaapi/models/SocialProfile;", "getSocialBadgingLiveResult", "()Landroidx/lifecycle/H;", "", "ids", "lookupSocialProfiles", "(Ljava/util/Collection;)V", "", "forceEvictCache", "reload", "(Z)V", "onCleared", "LNj/r0;", "socialJob", "LNj/r0;", "Lw9/a;", "mMediaApi$delegate", "Lai/k;", "getMMediaApi", "()Lw9/a;", "mMediaApi", "Landroidx/lifecycle/MutableLiveData;", "mSocialBadgingResult$delegate", "getMSocialBadgingResult", "()Landroidx/lifecycle/MutableLiveData;", "mSocialBadgingResult", "", "mSocialBadgingMergeMap", "Ljava/util/Map;", "", "mProfileIdToAdamIdsBackMap", "Companion", "b", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class SocialBadgingViewModel extends AndroidViewModel {
    public static final int $stable = 8;
    public static final int SOCIAL_PROFILE_LOOKUP_LIMIT = 10;
    private static final String TAG = "SocialBadgingViewModel";

    /* JADX INFO: renamed from: mMediaApi$delegate, reason: from kotlin metadata */
    private final InterfaceC8534k mMediaApi;
    private final Map<String, List<String>> mProfileIdToAdamIdsBackMap;
    private final Map<String, List<C15588t0<String, SocialProfile>>> mSocialBadgingMergeMap;

    /* JADX INFO: renamed from: mSocialBadgingResult$delegate, reason: from kotlin metadata */
    private final InterfaceC8534k mSocialBadgingResult;
    private InterfaceC4124r0 socialJob;

    /* JADX INFO: renamed from: com.apple.android.music.viewmodel.SocialBadgingViewModel$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.viewmodel.SocialBadgingViewModel$1", m24904f = "SocialBadgingViewModel.kt", m24905l = {48}, m24906m = "invokeSuspend")
    public static final class C15607a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f52920a;

        /* JADX INFO: renamed from: com.apple.android.music.viewmodel.SocialBadgingViewModel$a$a */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "com.apple.android.music.viewmodel.SocialBadgingViewModel$1$2", m24904f = "SocialBadgingViewModel.kt", m24905l = {}, m24906m = "invokeSuspend")
        public static final class a extends AbstractC18781i implements InterfaceC21237p<C4589a, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ SocialBadgingViewModel f52922a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(SocialBadgingViewModel socialBadgingViewModel, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f52922a = socialBadgingViewModel;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f52922a, continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(C4589a c4589a, Continuation<? super Unit> continuation) {
                return ((a) create(c4589a, continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                C8541r.m11034b(obj);
                this.f52922a.reload(true);
                return Unit.f64582a;
            }
        }

        /* JADX INFO: renamed from: com.apple.android.music.viewmodel.SocialBadgingViewModel$a$b */
        /* JADX INFO: compiled from: MusicApp */
        public static final class b implements InterfaceC4864g<C4589a> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceC4879n0 f52923a;

            /* JADX INFO: renamed from: com.apple.android.music.viewmodel.SocialBadgingViewModel$a$b$a */
            /* JADX INFO: compiled from: MusicApp */
            public static final class a<T> implements InterfaceC4866h {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ InterfaceC4866h f52924a;

                /* JADX INFO: renamed from: com.apple.android.music.viewmodel.SocialBadgingViewModel$a$b$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: MusicApp */
                @InterfaceC18777e(m24903c = "com.apple.android.music.viewmodel.SocialBadgingViewModel$1$invokeSuspend$$inlined$filter$1$2", m24904f = "SocialBadgingViewModel.kt", m24905l = {50}, m24906m = "emit")
                public static final class C26196a extends AbstractC18775c {

                    /* JADX INFO: renamed from: a */
                    public /* synthetic */ Object f52925a;

                    /* JADX INFO: renamed from: b */
                    public int f52926b;

                    public C26196a(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // gi.AbstractC18773a
                    public final Object invokeSuspend(Object obj) {
                        this.f52925a = obj;
                        this.f52926b |= Integer.MIN_VALUE;
                        return a.this.emit(null, this);
                    }
                }

                public a(InterfaceC4866h interfaceC4866h) {
                    this.f52924a = interfaceC4866h;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p355Qj.InterfaceC4866h
                public final Object emit(Object obj, Continuation continuation) {
                    C26196a c26196a;
                    if (continuation instanceof C26196a) {
                        c26196a = (C26196a) continuation;
                        int i10 = c26196a.f52926b;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            c26196a.f52926b = i10 - Integer.MIN_VALUE;
                        } else {
                            c26196a = new C26196a(continuation);
                        }
                    } else {
                        c26196a = new C26196a(continuation);
                    }
                    Object obj2 = c26196a.f52925a;
                    EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                    int i11 = c26196a.f52926b;
                    if (i11 == 0) {
                        C8541r.m11034b(obj2);
                        if (((C4589a) obj).f15516a == EnumC15618e.SOCIAL_ONBOARDED_CHANGED) {
                            c26196a.f52926b = 1;
                            if (this.f52924a.emit(obj, c26196a) == enumC18475a) {
                                return enumC18475a;
                            }
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        C8541r.m11034b(obj2);
                    }
                    return Unit.f64582a;
                }
            }

            public b(InterfaceC4879n0 interfaceC4879n0) {
                this.f52923a = interfaceC4879n0;
            }

            @Override // p355Qj.InterfaceC4864g
            public final Object collect(InterfaceC4866h<? super C4589a> interfaceC4866h, Continuation continuation) {
                Object objCollect = this.f52923a.collect(new a(interfaceC4866h), continuation);
                return objCollect == EnumC18475a.COROUTINE_SUSPENDED ? objCollect : Unit.f64582a;
            }
        }

        public C15607a(Continuation<? super C15607a> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SocialBadgingViewModel.this.new C15607a(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C15607a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f52920a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C4594f.f15522a.getClass();
                b bVar = new b(C4594f.f15531j);
                a aVar = new a(SocialBadgingViewModel.this, null);
                this.f52920a = 1;
                if (C12947Q0.m16681k(bVar, aVar, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.viewmodel.SocialBadgingViewModel$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15609c extends AbstractC18306a implements InterfaceC4046D {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ SocialBadgingViewModel f52928a;

        /* JADX WARN: Illegal instructions before constructor call */
        public C15609c(SocialBadgingViewModel socialBadgingViewModel) {
            InterfaceC4046D.a aVar = InterfaceC4046D.a.f13735a;
            this.f52928a = socialBadgingViewModel;
            super(aVar);
        }

        @Override // p292Nj.InterfaceC4046D
        public final void handleException(InterfaceC18310e interfaceC18310e, Throwable th2) {
            String unused = SocialBadgingViewModel.TAG;
            this.f52928a.getMSocialBadgingResult().postValue(new C11590T0(EnumC11592U0.FAIL, C10086y.f36820a, th2));
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.viewmodel.SocialBadgingViewModel$d */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.viewmodel.SocialBadgingViewModel$loadSocialBadgingMap$1", m24904f = "SocialBadgingViewModel.kt", m24905l = {87, 93}, m24906m = "invokeSuspend")
    public static final class C15610d extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f52929a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f52930b;

        public C15610d(Continuation<? super C15610d> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C15610d c15610d = SocialBadgingViewModel.this.new C15610d(continuation);
            c15610d.f52930b = obj;
            return c15610d;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C15610d) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x005f, code lost:
        
            if (r13 == r0) goto L19;
         */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            InterfaceC4052G interfaceC4052G;
            ResultsResponse results;
            Map<String, String[]> badgingMap;
            LinkedHashMap linkedHashMap;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f52929a;
            SocialBadgingViewModel socialBadgingViewModel = SocialBadgingViewModel.this;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                interfaceC4052G = (InterfaceC4052G) this.f52930b;
                this.f52930b = interfaceC4052G;
                this.f52929a = 1;
                obj = C19403T0.m25719g(this);
                if (obj != enumC18475a) {
                }
                return enumC18475a;
            }
            if (i10 == 1) {
                interfaceC4052G = (InterfaceC4052G) this.f52930b;
                C8541r.m11034b(obj);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            MediaApiSocialResponse mediaApiSocialResponse = (MediaApiSocialResponse) obj;
            if (mediaApiSocialResponse == null || (results = mediaApiSocialResponse.getResults()) == null || (badgingMap = results.getBadgingMap()) == null) {
                Exception exc = new Exception("Unable to find a badging map in the response: " + (mediaApiSocialResponse != null ? mediaApiSocialResponse.getResults() : null));
                String unused = SocialBadgingViewModel.TAG;
                exc.getMessage();
                socialBadgingViewModel.getMSocialBadgingResult().postValue(new C11590T0(EnumC11592U0.FAIL, C10086y.f36820a, exc));
            } else {
                Map mapM14331z = C10056H.m14331z(socialBadgingViewModel.mSocialBadgingMergeMap);
                socialBadgingViewModel.mSocialBadgingMergeMap.clear();
                socialBadgingViewModel.mProfileIdToAdamIdsBackMap.clear();
                Set<Map.Entry<String, String[]>> setEntrySet = badgingMap.entrySet();
                Map map = socialBadgingViewModel.mSocialBadgingMergeMap;
                Iterator<T> it = setEntrySet.iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    List list = (List) mapM14331z.get(entry.getKey());
                    if (list != null) {
                        List<C15588t0> list2 = list;
                        int iM14317n = C10055G.m14317n(C10077p.m14397A(list2, 10));
                        if (iM14317n < 16) {
                            iM14317n = 16;
                        }
                        linkedHashMap = new LinkedHashMap(iM14317n);
                        for (C15588t0 c15588t0 : list2) {
                            linkedHashMap.put((String) c15588t0.f52818a, (SocialProfile) c15588t0.f52819b);
                        }
                    } else {
                        linkedHashMap = null;
                    }
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : (Object[]) entry.getValue()) {
                        String str = (String) obj2;
                        arrayList.add(new C15588t0(linkedHashMap != null ? (SocialProfile) linkedHashMap.get(str) : null, str));
                        Map map2 = socialBadgingViewModel.mProfileIdToAdamIdsBackMap;
                        Object arrayList2 = map2.get(str);
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList();
                            map2.put(str, arrayList2);
                        }
                        ((List) arrayList2).add(entry.getKey());
                    }
                    Pair pair = new Pair(entry.getKey(), arrayList);
                    map.put(pair.getFirst(), pair.getSecond());
                }
                socialBadgingViewModel.getMSocialBadgingResult().postValue(new C11590T0(EnumC11592U0.SUCCESS, socialBadgingViewModel.mSocialBadgingMergeMap, null));
            }
            return Unit.f64582a;
            if (!((Boolean) obj).booleanValue()) {
                return Unit.f64582a;
            }
            String unused2 = SocialBadgingViewModel.TAG;
            String strStoreFrontLanguageOrDefault = C0767v.m1394e().m26792d().storeFrontLanguageOrDefault();
            InterfaceC24474a mMediaApi = socialBadgingViewModel.getMMediaApi();
            this.f52930b = interfaceC4052G;
            this.f52929a = 2;
            obj = mMediaApi.mo30559A(strStoreFrontLanguageOrDefault, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.viewmodel.SocialBadgingViewModel$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15611e extends AbstractC18306a implements InterfaceC4046D {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ SocialBadgingViewModel f52932a;

        /* JADX WARN: Illegal instructions before constructor call */
        public C15611e(SocialBadgingViewModel socialBadgingViewModel) {
            InterfaceC4046D.a aVar = InterfaceC4046D.a.f13735a;
            this.f52932a = socialBadgingViewModel;
            super(aVar);
        }

        @Override // p292Nj.InterfaceC4046D
        public final void handleException(InterfaceC18310e interfaceC18310e, Throwable th2) {
            String unused = SocialBadgingViewModel.TAG;
            this.f52932a.getMSocialBadgingResult().postValue(new C11590T0(EnumC11592U0.NETWORK_FAIL, C10086y.f36820a, th2));
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.viewmodel.SocialBadgingViewModel$f */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.viewmodel.SocialBadgingViewModel$lookupSocialProfiles$1", m24904f = "SocialBadgingViewModel.kt", m24905l = {C13449BR.footerAction}, m24906m = "invokeSuspend")
    public static final class C15612f extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f52933a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ Collection<String> f52935c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C15612f(Collection<String> collection, Continuation<? super C15612f> continuation) {
            super(2, continuation);
            this.f52935c = collection;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SocialBadgingViewModel.this.new C15612f(this.f52935c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C15612f) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            MediaEntity[] data;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f52933a;
            SocialBadgingViewModel socialBadgingViewModel = SocialBadgingViewModel.this;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                String strStoreFrontLanguageOrDefault = C0767v.m1394e().m26792d().storeFrontLanguageOrDefault();
                InterfaceC24474a mMediaApi = socialBadgingViewModel.getMMediaApi();
                Set setM14433R0 = C10083v.m14433R0(this.f52935c);
                this.f52933a = 1;
                obj = mMediaApi.mo30614i(setM14433R0, strStoreFrontLanguageOrDefault, this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            MediaApiResponse mediaApiResponse = (MediaApiResponse) obj;
            C19960B c19960b = new C19960B();
            if (mediaApiResponse != null && (data = mediaApiResponse.getData()) != null) {
                for (MediaEntity mediaEntity : data) {
                    List list = (List) socialBadgingViewModel.mProfileIdToAdamIdsBackMap.get(mediaEntity.getId());
                    if (list != null) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            List<C15588t0> list2 = (List) socialBadgingViewModel.mSocialBadgingMergeMap.get((String) it.next());
                            if (list2 != null) {
                                for (C15588t0 c15588t0 : list2) {
                                    if (((String) c15588t0.f52818a).equals(mediaEntity.getId())) {
                                        SocialProfile socialProfile = mediaEntity instanceof SocialProfile ? (SocialProfile) mediaEntity : null;
                                        if (socialProfile != null) {
                                            String unused = SocialBadgingViewModel.TAG;
                                            socialProfile.getId();
                                            c19960b.f64583a = true;
                                        } else {
                                            socialProfile = null;
                                        }
                                        c15588t0.f52819b = socialProfile;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            if (c19960b.f64583a) {
                socialBadgingViewModel.getMSocialBadgingResult().postValue(new C11590T0(EnumC11592U0.SUCCESS, socialBadgingViewModel.mSocialBadgingMergeMap, null));
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.viewmodel.SocialBadgingViewModel$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15613g extends AbstractC18306a implements InterfaceC4046D {
        @Override // p292Nj.InterfaceC4046D
        public final void handleException(InterfaceC18310e interfaceC18310e, Throwable th2) {
            String unused = SocialBadgingViewModel.TAG;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SocialBadgingViewModel(Application application) {
        super(application);
        C19981l.m26525g(application, "application");
        this.socialJob = C4101g.m6221c(C9161c0.m12808a(this), new C15613g(InterfaceC4046D.a.f13735a), null, new C15607a(null), 2);
        this.mMediaApi = C8535l.m11031b(new C3793i(3));
        this.mSocialBadgingResult = C8535l.m11031b(new C1323f(this, 11));
        Map<String, List<C15588t0<String, SocialProfile>>> mapSynchronizedMap = Collections.synchronizedMap(new HashMap());
        C19981l.m26524f(mapSynchronizedMap, "synchronizedMap(...)");
        this.mSocialBadgingMergeMap = mapSynchronizedMap;
        Map<String, List<String>> mapSynchronizedMap2 = Collections.synchronizedMap(new HashMap());
        C19981l.m26524f(mapSynchronizedMap2, "synchronizedMap(...)");
        this.mProfileIdToAdamIdsBackMap = mapSynchronizedMap2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InterfaceC24474a getMMediaApi() {
        return (InterfaceC24474a) this.mMediaApi.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MutableLiveData<C11590T0<Map<String, List<C15588t0<String, SocialProfile>>>>> getMSocialBadgingResult() {
        return (MutableLiveData) this.mSocialBadgingResult.getValue();
    }

    private final void loadSocialBadgingMap() {
        C15609c c15609c = new C15609c(this);
        C23408a c23408aM12808a = C9161c0.m12808a(this);
        C7858c c7858c = C4087Y.f13770a;
        C4101g.m6221c(c23408aM12808a, ExecutorC7857b.f26834b.plus(c15609c), null, new C15610d(null), 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC24474a mMediaApi_delegate$lambda$1() {
        return MediaApiRepositoryHolder.INSTANCE.getMediaApiWithHTTPCache();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableLiveData mSocialBadgingResult_delegate$lambda$3(SocialBadgingViewModel socialBadgingViewModel) {
        MutableLiveData mutableLiveData = new MutableLiveData();
        socialBadgingViewModel.loadSocialBadgingMap();
        return mutableLiveData;
    }

    public final AbstractC9138H<C11590T0<Map<String, List<C15588t0<String, SocialProfile>>>>> getSocialBadgingLiveResult() {
        return getMSocialBadgingResult();
    }

    public final void lookupSocialProfiles(Collection<String> ids) {
        C19981l.m26525g(ids, "ids");
        C15611e c15611e = new C15611e(this);
        C23408a c23408aM12808a = C9161c0.m12808a(this);
        C7858c c7858c = C4087Y.f13770a;
        C4101g.m6221c(c23408aM12808a, ExecutorC7857b.f26834b.plus(c15611e), null, new C15612f(ids, null), 2);
    }

    @Override // androidx.lifecycle.AbstractC9159b0
    public void onCleared() {
        super.onCleared();
        InterfaceC4124r0 interfaceC4124r0 = this.socialJob;
        if (interfaceC4124r0 != null) {
            interfaceC4124r0.mo6132a(null);
        }
        this.socialJob = null;
    }

    public final void reload(boolean forceEvictCache) {
        loadSocialBadgingMap();
    }
}
