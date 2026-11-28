package com.apple.android.music.room;

import ai.C8541r;
import android.app.Application;
import android.net.Uri;
import androidx.lifecycle.AbstractC9138H;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.C9161c0;
import androidx.lifecycle.MutableLiveData;
import com.apple.android.music.mediaapi.models.internals.MultiplexResult;
import com.apple.android.music.mediaapi.models.internals.Target;
import com.apple.android.music.mediaapi.repository.MediaApiMultiplexResponse;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel;
import com.apple.android.music.utils.C15564i;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.exoplayer2.util.MimeTypes;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1708A;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;
import p929w9.InterfaceC24474a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001fB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u0010\u001a\u00020\u000f2\u0012\b\u0002\u0010\u000e\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\r\u0018\u00010\f¢\u0006\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R$\u0010\u0015\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u0019\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\f8F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c¨\u0006 "}, m26487d2 = {"Lcom/apple/android/music/room/MultiRoomVM;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "<init>", "(Landroid/app/Application;)V", "", "url", "Lkotlin/Pair;", "", "parseUrl", "(Ljava/lang/String;)Lkotlin/Pair;", "Landroidx/lifecycle/H;", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "resultOverride", "", "loadData", "(Landroidx/lifecycle/H;)V", "Landroidx/lifecycle/MutableLiveData;", "_groupingsLiveData", "Landroidx/lifecycle/MutableLiveData;", "roomUrl", "Ljava/lang/String;", "getRoomUrl", "()Ljava/lang/String;", "setRoomUrl", "(Ljava/lang/String;)V", "getGroupingsLiveData", "()Landroidx/lifecycle/H;", "groupingsLiveData", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class MultiRoomVM extends AndroidViewModel {
    public static final int $stable = 8;
    private static final String TAG = "MultiRoomVM";
    private final MutableLiveData<MediaApiResponse> _groupingsLiveData;
    private String roomUrl;

    /* JADX INFO: renamed from: com.apple.android.music.room.MultiRoomVM$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.room.MultiRoomVM$loadData$1", m24904f = "MultiRoomVM.kt", m24905l = {61, 64, 68}, m24906m = "invokeSuspend")
    public static final class C14552b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f49955a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ boolean f49956b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC24474a f49957c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ String f49958d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ HashMap<String, String> f49959e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ AbstractC9138H<MediaApiResponse> f49960f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14552b(boolean z10, InterfaceC24474a interfaceC24474a, String str, HashMap<String, String> map, AbstractC9138H<MediaApiResponse> abstractC9138H, Continuation<? super C14552b> continuation) {
            super(2, continuation);
            this.f49956b = z10;
            this.f49957c = interfaceC24474a;
            this.f49958d = str;
            this.f49959e = map;
            this.f49960f = abstractC9138H;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C14552b(this.f49956b, this.f49957c, this.f49958d, this.f49959e, this.f49960f, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C14552b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code duplicated, block: B:24:0x004f  */
        /* JADX WARN: Code duplicated, block: B:26:0x0052  */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x0058, code lost:
        
            if (r8 == r0) goto L32;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x0065, code lost:
        
            if (r8 == r0) goto L32;
         */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            MediaApiMultiplexResponse mediaApiMultiplexResponse;
            MediaApiResponse mediaApiResponse;
            String href;
            MultiplexResult results;
            Target target;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f49955a;
            HashMap<String, String> map = this.f49959e;
            InterfaceC24474a interfaceC24474a = this.f49957c;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                boolean z10 = this.f49956b;
                String str = this.f49958d;
                if (z10) {
                    this.f49955a = 1;
                    obj = interfaceC24474a.mo30588Q(str, map, this);
                    if (obj != enumC18475a) {
                        mediaApiMultiplexResponse = (MediaApiMultiplexResponse) obj;
                        mediaApiResponse = null;
                        if (mediaApiMultiplexResponse != null) {
                            href = null;
                        } else {
                            href = null;
                        }
                        if (href != null) {
                            this.f49955a = 2;
                            obj = interfaceC24474a.mo30591T(this, href, map);
                        }
                    }
                } else {
                    this.f49955a = 3;
                    obj = interfaceC24474a.mo30644y(str, map, this);
                }
                return enumC18475a;
            }
            if (i10 == 1) {
                C8541r.m11034b(obj);
                mediaApiMultiplexResponse = (MediaApiMultiplexResponse) obj;
                mediaApiResponse = null;
                if (mediaApiMultiplexResponse != null || (results = mediaApiMultiplexResponse.getResults()) == null || (target = results.getTarget()) == null) {
                    href = null;
                } else {
                    href = target.getHref();
                }
                if (href != null) {
                    this.f49955a = 2;
                    obj = interfaceC24474a.mo30591T(this, href, map);
                }
            } else if (i10 == 2) {
                C8541r.m11034b(obj);
            } else {
                if (i10 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
                mediaApiResponse = (MediaApiResponse) obj;
            }
            mediaApiResponse = (MediaApiResponse) obj;
            C15564i.f52666a.getClass();
            C15564i.m19413B(this.f49960f, mediaApiResponse);
            return Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiRoomVM(Application application) {
        super(application);
        C19981l.m26525g(application, "application");
        this._groupingsLiveData = new MutableLiveData<>();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void loadData$default(MultiRoomVM multiRoomVM, AbstractC9138H abstractC9138H, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            abstractC9138H = null;
        }
        multiRoomVM.loadData(abstractC9138H);
    }

    private final Pair<String, Boolean> parseUrl(String url) {
        Uri uri = Uri.parse(url);
        String encodedPath = uri.getEncodedPath();
        boolean z10 = true;
        String str = "";
        if (encodedPath == null || !C1708A.m2849F(encodedPath, "/WebObjects/MZStore.woa/wa/viewFeature", false)) {
            if (encodedPath != null && C1708A.m2849F(encodedPath, "/WebObjects/MZStore.woa/wa/viewMultiRoom", false)) {
                String queryParameter = uri.getQueryParameter("fcId");
                if (queryParameter != null) {
                    str = queryParameter;
                }
            } else if (encodedPath != null) {
                Matcher matcher = Pattern.compile("(?:/[a-zA-Z][a-zA-Z]/)?multi-room/([0-9]+)").matcher(encodedPath);
                if (matcher.find()) {
                    String strGroup = matcher.group(1);
                    str = strGroup != null ? strGroup : "";
                    matcher.group(1);
                }
            }
            z10 = false;
        } else {
            String queryParameter2 = uri.getQueryParameter("id");
            if (queryParameter2 != null) {
                str = queryParameter2;
            }
        }
        return new Pair<>(str, Boolean.valueOf(z10));
    }

    public final AbstractC9138H<MediaApiResponse> getGroupingsLiveData() {
        return this._groupingsLiveData;
    }

    public final String getRoomUrl() {
        return this.roomUrl;
    }

    public final void loadData(AbstractC9138H<MediaApiResponse> resultOverride) {
        if (resultOverride == null) {
            resultOverride = getGroupingsLiveData();
        }
        AbstractC9138H<MediaApiResponse> abstractC9138H = resultOverride;
        String str = this.roomUrl;
        if (str == null) {
            C15564i.f52666a.getClass();
            C15564i.m19413B(abstractC9138H, null);
            return;
        }
        Pair<String, Boolean> url = parseUrl(str);
        String strComponent1 = url.component1();
        boolean zBooleanValue = url.component2().booleanValue();
        if (strComponent1.length() == 0) {
            C15564i.f52666a.getClass();
            C15564i.m19413B(abstractC9138H, null);
            return;
        }
        InterfaceC24474a mediaApi = MediaApiRepositoryHolder.INSTANCE.getMediaApi();
        HashMap map = new HashMap();
        map.put("platform", "android");
        map.put(SocialProfileRoomViewModel.QUERY_PARAM_EXTEND, "uber,lockupStyle");
        C4101g.m6221c(C9161c0.m12808a(this), null, null, new C14552b(zBooleanValue, mediaApi, strComponent1, map, abstractC9138H, null), 3);
    }

    public final void setRoomUrl(String str) {
        this.roomUrl = str;
    }
}
