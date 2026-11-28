package com.apple.android.music.playback.foothill.sinfs;

import ai.C8541r;
import android.net.Uri;
import android.os.Looper;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.storeapi.model.Bag;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.apple.android.music.storeapi.modelprivate.Request;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import lb.C20307b;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p067D1.C0767v;
import p149Gj.C1711b;
import p152H1.C1878n;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p625ei.C18311f;
import p803oi.InterfaceC21237p;
import p883tb.AbstractC23310c;
import p883tb.C23309b;
import p883tb.C23313f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u0007H\u0086@¢\u0006\u0002\u0010\bJ4\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0007H\u0086@¢\u0006\u0002\u0010\u000fJV\u0010\u0010\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00110\u0011j\u0002`\u00122\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00052\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\fH\u0082@¢\u0006\u0002\u0010\u0015J,\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u00052\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\fH\u0007J\u0018\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u000e\u001a\u00020\u0007H\u0007J\b\u0010\u001a\u001a\u00020\u0007H\u0007J.\u0010\u001b\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0007H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001c"}, m26487d2 = {"Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsController;", "", "<init>", "()V", "TAG", "", "getMiniSinfsMetadata", "Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsMetadata;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getMiniSinfs", "Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsData;", "adamIds", "", "flavors", "miniSinfsMetadata", "(Ljava/util/List;Ljava/util/List;Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsMetadata;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "requestMiniSinfs", "", "Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsResponseData;", TtmlNode.TAG_METADATA, "guid", "(Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsMetadata;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createJsonBody", "Lorg/json/JSONObject;", "createResponseMiniSinfs", "miniSinfs", "getMiniSinfConfigBlocking", "getMiniSinfsBlocking", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class MiniSinfsController {
    public static final MiniSinfsController INSTANCE = new MiniSinfsController();
    public static final String TAG = "MiniSinfsController";

    /* JADX INFO: renamed from: com.apple.android.music.playback.foothill.sinfs.MiniSinfsController$getMiniSinfConfigBlocking$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsMetadata;", "<anonymous>", "(LNj/G;)Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsMetadata;"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.android.music.playback.foothill.sinfs.MiniSinfsController$getMiniSinfConfigBlocking$1", m24904f = "MiniSinfsController.kt", m24905l = {C13449BR.foregroundDrawable}, m24906m = "invokeSuspend")
    public static final class C134681 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super MiniSinfsMetadata>, Object> {
        int label;

        public C134681(Continuation<? super C134681> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C134681(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super MiniSinfsMetadata> continuation) {
            return ((C134681) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
                return obj;
            }
            C8541r.m11034b(obj);
            MiniSinfsController miniSinfsController = MiniSinfsController.INSTANCE;
            this.label = 1;
            Object miniSinfsMetadata = miniSinfsController.getMiniSinfsMetadata(this);
            return miniSinfsMetadata == enumC18475a ? enumC18475a : miniSinfsMetadata;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.playback.foothill.sinfs.MiniSinfsController$getMiniSinfs$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.android.music.playback.foothill.sinfs.MiniSinfsController", m24904f = "MiniSinfsController.kt", m24905l = {44, 59}, m24906m = "getMiniSinfs")
    public static final class C134691 extends AbstractC18775c {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public C134691(Continuation<? super C134691> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MiniSinfsController.this.getMiniSinfs(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.playback.foothill.sinfs.MiniSinfsController$getMiniSinfsBlocking$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsData;", "<anonymous>", "(LNj/G;)Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsData;"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.android.music.playback.foothill.sinfs.MiniSinfsController$getMiniSinfsBlocking$1", m24904f = "MiniSinfsController.kt", m24905l = {C13449BR.hasNext}, m24906m = "invokeSuspend")
    public static final class C134701 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super MiniSinfsData>, Object> {
        final /* synthetic */ List<String> $adamIds;
        final /* synthetic */ List<String> $flavors;
        final /* synthetic */ MiniSinfsMetadata $miniSinfsMetadata;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C134701(List<String> list, List<String> list2, MiniSinfsMetadata miniSinfsMetadata, Continuation<? super C134701> continuation) {
            super(2, continuation);
            this.$adamIds = list;
            this.$flavors = list2;
            this.$miniSinfsMetadata = miniSinfsMetadata;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C134701(this.$adamIds, this.$flavors, this.$miniSinfsMetadata, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super MiniSinfsData> continuation) {
            return ((C134701) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
                return obj;
            }
            C8541r.m11034b(obj);
            MiniSinfsController miniSinfsController = MiniSinfsController.INSTANCE;
            List<String> list = this.$adamIds;
            List<String> list2 = this.$flavors;
            MiniSinfsMetadata miniSinfsMetadata = this.$miniSinfsMetadata;
            this.label = 1;
            Object miniSinfs = miniSinfsController.getMiniSinfs(list, list2, miniSinfsMetadata, this);
            return miniSinfs == enumC18475a ? enumC18475a : miniSinfs;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.playback.foothill.sinfs.MiniSinfsController$getMiniSinfsMetadata$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.android.music.playback.foothill.sinfs.MiniSinfsController", m24904f = "MiniSinfsController.kt", m24905l = {24}, m24906m = "getMiniSinfsMetadata")
    public static final class C134711 extends AbstractC18775c {
        int label;
        /* synthetic */ Object result;

        public C134711(Continuation<? super C134711> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MiniSinfsController.this.getMiniSinfsMetadata(this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.playback.foothill.sinfs.MiniSinfsController$requestMiniSinfs$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.android.music.playback.foothill.sinfs.MiniSinfsController", m24904f = "MiniSinfsController.kt", m24905l = {94}, m24906m = "requestMiniSinfs")
    public static final class C134721 extends AbstractC18775c {
        int label;
        /* synthetic */ Object result;

        public C134721(Continuation<? super C134721> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MiniSinfsController.this.requestMiniSinfs(null, null, null, null, this);
        }
    }

    private MiniSinfsController() {
    }

    public static final MiniSinfsMetadata getMiniSinfConfigBlocking() {
        if (C19981l.m26521c(Looper.myLooper(), Looper.getMainLooper())) {
            throw new IllegalStateException("This function cannot be called from the main thread.");
        }
        return (MiniSinfsMetadata) C4101g.m6222d(C18311f.f58862a, new C134681(null));
    }

    public static final MiniSinfsData getMiniSinfsBlocking(List<String> adamIds, List<String> flavors, MiniSinfsMetadata miniSinfsMetadata) {
        C19981l.m26525g(adamIds, "adamIds");
        C19981l.m26525g(flavors, "flavors");
        C19981l.m26521c(Looper.getMainLooper().getThread(), Thread.currentThread());
        return (MiniSinfsData) C4101g.m6222d(C18311f.f58862a, new C134701(adamIds, flavors, miniSinfsMetadata, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object requestMiniSinfs(MiniSinfsMetadata miniSinfsMetadata, String str, List<String> list, List<String> list2, Continuation<? super Map<String, ? extends Map<String, String>>> continuation) throws JSONException {
        C134721 c134721;
        if (continuation instanceof C134721) {
            c134721 = (C134721) continuation;
            int i10 = c134721.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c134721.label = i10 - Integer.MIN_VALUE;
            } else {
                c134721 = new C134721(continuation);
            }
        } else {
            c134721 = new C134721(continuation);
        }
        Object objM29616a = c134721.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c134721.label;
        try {
            if (i11 == 0) {
                C8541r.m11034b(objM29616a);
                Uri uri = Uri.parse(miniSinfsMetadata.getFetchUrl());
                if (uri.getScheme() == null || uri.getHost() == null || uri.getPath() == null) {
                    uri.toString();
                    return new HashMap();
                }
                JSONObject jSONObjectCreateJsonBody = createJsonBody(str, list, list2);
                AbstractC23310c.a aVar = new AbstractC23310c.a();
                aVar.m29623f(miniSinfsMetadata.getFetchUrl());
                aVar.m29622e(Request.Method.POST);
                String string = jSONObjectCreateJsonBody.toString();
                C19981l.m26524f(string, "toString(...)");
                byte[] bytes = string.getBytes(C1711b.f5563b);
                C19981l.m26524f(bytes, "getBytes(...)");
                aVar.m29619b(bytes);
                aVar.m29620c("Content-Type", AppleHeaderName.ContentTypeApplicationJson);
                C23309b c23309bM29618a = aVar.m29618a();
                c134721.label = 1;
                objM29616a = AbstractC23310c.m29616a(c23309bM29618a, c134721);
                if (objM29616a == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(objM29616a);
            }
            C23313f c23313f = (C23313f) objM29616a;
            C1878n.m3126i(c23313f);
            Object objFromJson = new Gson().fromJson(c23313f.f77956b.bodyAsString(), new TypeToken<Map<String, ? extends Map<String, ? extends String>>>() { // from class: com.apple.android.music.playback.foothill.sinfs.MiniSinfsController$requestMiniSinfs$responseType$1
            }.getType());
            C19981l.m26522d(objFromJson);
            return (Map) objFromJson;
        } catch (Exception e10) {
            e10.toString();
            return new HashMap();
        }
    }

    public final JSONObject createJsonBody(String guid, List<String> adamIds, List<String> flavors) throws JSONException {
        C19981l.m26525g(guid, "guid");
        C19981l.m26525g(adamIds, "adamIds");
        C19981l.m26525g(flavors, "flavors");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("guid", guid);
        JSONArray jSONArray = new JSONArray();
        Iterator<String> it = flavors.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next());
        }
        jSONObject.put("flavors", jSONArray);
        JSONArray jSONArray2 = new JSONArray();
        Iterator<String> it2 = adamIds.iterator();
        while (it2.hasNext()) {
            jSONArray2.put(it2.next());
        }
        jSONObject.put("adamIds", jSONArray2);
        return jSONObject;
    }

    public final MiniSinfsData createResponseMiniSinfs(JSONObject miniSinfs, MiniSinfsMetadata miniSinfsMetadata) throws JSONException {
        C19981l.m26525g(miniSinfs, "miniSinfs");
        C19981l.m26525g(miniSinfsMetadata, "miniSinfsMetadata");
        HashMap map = new HashMap();
        Iterator<String> itKeys = miniSinfs.keys();
        C19981l.m26524f(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            HashMap map2 = new HashMap();
            Object obj = miniSinfs.get(next);
            C19981l.m26523e(obj, "null cannot be cast to non-null type org.json.JSONObject");
            JSONObject jSONObject = (JSONObject) obj;
            Iterator<String> itKeys2 = jSONObject.keys();
            C19981l.m26524f(itKeys2, "keys(...)");
            while (itKeys2.hasNext()) {
                String next2 = itKeys2.next();
                Object obj2 = jSONObject.get(next2);
                C19981l.m26523e(obj2, "null cannot be cast to non-null type kotlin.String");
                map2.put(next2, (String) obj2);
                Objects.toString(jSONObject.get(next2));
            }
            map.put(next, map2);
        }
        MiniSinfsData miniSinfsData = new MiniSinfsData(miniSinfsMetadata);
        miniSinfsData.addMiniSinfsResponseData(map);
        return miniSinfsData;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x009f A[Catch: Exception -> 0x0047, TryCatch #0 {Exception -> 0x0047, blocks: (B:13:0x003c, B:42:0x00d6, B:32:0x0099, B:34:0x009f, B:36:0x00aa, B:38:0x00b0), top: B:47:0x003c }] */
    /* JADX WARN: Code duplicated, block: B:36:0x00aa A[Catch: Exception -> 0x0047, TryCatch #0 {Exception -> 0x0047, blocks: (B:13:0x003c, B:42:0x00d6, B:32:0x0099, B:34:0x009f, B:36:0x00aa, B:38:0x00b0), top: B:47:0x003c }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00af  */
    /* JADX WARN: Code duplicated, block: B:41:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:44:0x00dc A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x00d5 -> B:42:0x00d6). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object getMiniSinfs(java.util.List<java.lang.String> r11, java.util.List<java.lang.String> r12, com.apple.android.music.playback.foothill.sinfs.MiniSinfsMetadata r13, kotlin.coroutines.Continuation<? super com.apple.android.music.playback.foothill.sinfs.MiniSinfsData> r14) {
        /*
            Method dump skipped, instruction units count: 225
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.playback.foothill.sinfs.MiniSinfsController.getMiniSinfs(java.util.List, java.util.List, com.apple.android.music.playback.foothill.sinfs.MiniSinfsMetadata, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object getMiniSinfsMetadata(Continuation<? super MiniSinfsMetadata> continuation) {
        C134711 c134711;
        if (continuation instanceof C134711) {
            c134711 = (C134711) continuation;
            int i10 = c134711.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c134711.label = i10 - Integer.MIN_VALUE;
            } else {
                c134711 = new C134711(continuation);
            }
        } else {
            c134711 = new C134711(continuation);
        }
        Object objM26789b = c134711.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c134711.label;
        try {
            if (i11 == 0) {
                C8541r.m11034b(objM26789b);
                C20307b c20307bM1394e = C0767v.m1394e();
                c134711.label = 1;
                objM26789b = C20307b.m26789b(c20307bM1394e, null, c134711, 3);
                if (objM26789b == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(objM26789b);
            }
            Bag bag = (Bag) objM26789b;
            String strUrlFromKey = bag.urlFromKey("fetchSinfs");
            int iIntFromKey = bag.intFromKey("mini-sinf-version", 0);
            int iIntFromKey2 = bag.intFromKey("max-mini-sinf-batch-size", 0);
            if (iIntFromKey != 0 && iIntFromKey2 != 0) {
                C19981l.m26522d(strUrlFromKey);
                return new MiniSinfsMetadata(iIntFromKey, iIntFromKey2, strUrlFromKey);
            }
            throw new Exception("version or size was not found " + iIntFromKey + " " + iIntFromKey2);
        } catch (Exception e10) {
            e10.toString();
            return new MiniSinfsMetadata(0, 0, null, 7, null);
        }
    }
}
