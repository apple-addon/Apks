package com.apple.android.music.room;

import Gj.A;
import Nj.C1699g;
import Nj.G;
import android.app.Application;
import android.net.Uri;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.H;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.c0;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel;
import com.apple.android.music.utils.C4153i;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p308oi.p;
import p455w9.InterfaceC6589a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001fB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u0010\u001a\u00020\u000f2\u0012\b\u0002\u0010\u000e\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\r\u0018\u00010\f¢\u0006\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R$\u0010\u0015\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u0019\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\f8F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c¨\u0006 "}, d2 = {"Lcom/apple/android/music/room/MultiRoomVM;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "<init>", "(Landroid/app/Application;)V", "", "url", "Lkotlin/Pair;", "", "parseUrl", "(Ljava/lang/String;)Lkotlin/Pair;", "Landroidx/lifecycle/H;", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "resultOverride", "", "loadData", "(Landroidx/lifecycle/H;)V", "Landroidx/lifecycle/MutableLiveData;", "_groupingsLiveData", "Landroidx/lifecycle/MutableLiveData;", "roomUrl", "Ljava/lang/String;", "getRoomUrl", "()Ljava/lang/String;", "setRoomUrl", "(Ljava/lang/String;)V", "getGroupingsLiveData", "()Landroidx/lifecycle/H;", "groupingsLiveData", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MultiRoomVM extends AndroidViewModel {
    public static final int $stable = 8;
    private static final String TAG = "MultiRoomVM";
    private final MutableLiveData<MediaApiResponse> _groupingsLiveData;
    private String roomUrl;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.room.MultiRoomVM$loadData$1", f = "MultiRoomVM.kt", l = {61, 64, 68}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f48595a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f48596b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ InterfaceC6589a f48597c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String f48598d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ HashMap<String, String> f48599e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ H<MediaApiResponse> f48600f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(boolean z10, InterfaceC6589a interfaceC6589a, String str, HashMap<String, String> map, H<MediaApiResponse> h3, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f48596b = z10;
            this.f48597c = interfaceC6589a;
            this.f48598d = str;
            this.f48599e = map;
            this.f48600f = h3;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f48596b, this.f48597c, this.f48598d, this.f48599e, this.f48600f, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code duplicated, block: B:24:0x004f  */
        /* JADX WARN: Code duplicated, block: B:26:0x0052  */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x0058, code lost:
        
            if (r8 == r0) goto L32;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x0065, code lost:
        
            if (r8 == r0) goto L32;
         */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r7.f48595a
                java.util.HashMap<java.lang.String, java.lang.String> r2 = r7.f48599e
                r3 = 3
                r4 = 2
                r5 = 1
                w9.a r6 = r7.f48597c
                if (r1 == 0) goto L27
                if (r1 == r5) goto L23
                if (r1 == r4) goto L1f
                if (r1 != r3) goto L17
                p020ai.r.b(r8)
                goto L68
            L17:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L1f:
                p020ai.r.b(r8)
                goto L5b
            L23:
                p020ai.r.b(r8)
                goto L39
            L27:
                p020ai.r.b(r8)
                boolean r8 = r7.f48596b
                java.lang.String r1 = r7.f48598d
                if (r8 == 0) goto L5f
                r7.f48595a = r5
                java.lang.Object r8 = r6.Q(r1, r2, r7)
                if (r8 != r0) goto L39
                goto L67
            L39:
                com.apple.android.music.mediaapi.repository.MediaApiMultiplexResponse r8 = (com.apple.android.music.mediaapi.repository.MediaApiMultiplexResponse) r8
                r1 = 0
                if (r8 == 0) goto L4f
                com.apple.android.music.mediaapi.models.internals.MultiplexResult r8 = r8.getResults()
                if (r8 == 0) goto L4f
                com.apple.android.music.mediaapi.models.internals.Target r8 = r8.getTarget()
                if (r8 == 0) goto L4f
                java.lang.String r8 = r8.getHref()
                goto L50
            L4f:
                r8 = r1
            L50:
                if (r8 == 0) goto L6b
                r7.f48595a = r4
                java.lang.Object r8 = r6.T(r7, r8, r2)
                if (r8 != r0) goto L5b
                goto L67
            L5b:
                r1 = r8
                com.apple.android.music.mediaapi.repository.MediaApiResponse r1 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r1
                goto L6b
            L5f:
                r7.f48595a = r3
                java.lang.Object r8 = r6.y(r1, r2, r7)
                if (r8 != r0) goto L68
            L67:
                return r0
            L68:
                r1 = r8
                com.apple.android.music.mediaapi.repository.MediaApiResponse r1 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r1
            L6b:
                com.apple.android.music.utils.i r8 = com.apple.android.music.utils.C4153i.f51285a
                r8.getClass()
                androidx.lifecycle.H<com.apple.android.music.mediaapi.repository.MediaApiResponse> r7 = r7.f48600f
                com.apple.android.music.utils.C4153i.B(r7, r1)
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.room.MultiRoomVM.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiRoomVM(Application application) {
        super(application);
        kotlin.jvm.internal.l.g(application, "application");
        this._groupingsLiveData = new MutableLiveData<>();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void loadData$default(MultiRoomVM multiRoomVM, H h3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            h3 = null;
        }
        multiRoomVM.loadData(h3);
    }

    private final Pair<String, Boolean> parseUrl(String url) {
        Uri uri = Uri.parse(url);
        String encodedPath = uri.getEncodedPath();
        boolean z10 = true;
        String str = "";
        if (encodedPath == null || !A.F(encodedPath, "/WebObjects/MZStore.woa/wa/viewFeature", false)) {
            if (encodedPath != null && A.F(encodedPath, "/WebObjects/MZStore.woa/wa/viewMultiRoom", false)) {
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

    public final H<MediaApiResponse> getGroupingsLiveData() {
        return this._groupingsLiveData;
    }

    public final String getRoomUrl() {
        return this.roomUrl;
    }

    public final void loadData(H<MediaApiResponse> resultOverride) {
        if (resultOverride == null) {
            resultOverride = getGroupingsLiveData();
        }
        H<MediaApiResponse> h3 = resultOverride;
        String str = this.roomUrl;
        if (str == null) {
            C4153i.f51285a.getClass();
            C4153i.B(h3, null);
            return;
        }
        Pair<String, Boolean> url = parseUrl(str);
        String strComponent1 = url.component1();
        boolean zBooleanValue = url.component2().booleanValue();
        if (strComponent1.length() == 0) {
            C4153i.f51285a.getClass();
            C4153i.B(h3, null);
            return;
        }
        InterfaceC6589a mediaApi = MediaApiRepositoryHolder.INSTANCE.getMediaApi();
        HashMap map = new HashMap();
        map.put("platform", "android");
        map.put(SocialProfileRoomViewModel.QUERY_PARAM_EXTEND, "uber,lockupStyle");
        C1699g.c(c0.a(this), null, null, new b(zBooleanValue, mediaApi, strComponent1, map, h3, null), 3);
    }

    public final void setRoomUrl(String str) {
        this.roomUrl = str;
    }
}
