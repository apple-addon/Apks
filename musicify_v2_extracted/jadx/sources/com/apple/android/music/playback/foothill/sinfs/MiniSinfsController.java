package com.apple.android.music.playback.foothill.sinfs;

import D1.v;
import Gj.C1150b;
import H1.n;
import Nj.C1699g;
import Nj.G;
import android.net.Uri;
import android.os.Looper;
import com.apple.android.music.playback.BR;
import com.apple.android.music.storeapi.model.Bag;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.apple.android.music.storeapi.modelprivate.Request;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p020ai.r;
import p108ei.f;
import p129fi.a;
import p150gi.c;
import p150gi.e;
import p150gi.i;
import p308oi.p;
import p400tb.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u0007H\u0086@¢\u0006\u0002\u0010\bJ4\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0007H\u0086@¢\u0006\u0002\u0010\u000fJV\u0010\u0010\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00110\u0011j\u0002`\u00122\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00052\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\fH\u0082@¢\u0006\u0002\u0010\u0015J,\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u00052\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\fH\u0007J\u0018\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u000e\u001a\u00020\u0007H\u0007J\b\u0010\u001a\u001a\u00020\u0007H\u0007J.\u0010\u001b\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0007H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsController;", "", "<init>", "()V", "TAG", "", "getMiniSinfsMetadata", "Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsMetadata;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getMiniSinfs", "Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsData;", "adamIds", "", "flavors", "miniSinfsMetadata", "(Ljava/util/List;Ljava/util/List;Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsMetadata;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "requestMiniSinfs", "", "Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsResponseData;", TtmlNode.TAG_METADATA, "guid", "(Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsMetadata;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createJsonBody", "Lorg/json/JSONObject;", "createResponseMiniSinfs", "miniSinfs", "getMiniSinfConfigBlocking", "getMiniSinfsBlocking", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MiniSinfsController {
    public static final MiniSinfsController INSTANCE = new MiniSinfsController();
    public static final String TAG = "MiniSinfsController";

    /* JADX INFO: renamed from: com.apple.android.music.playback.foothill.sinfs.MiniSinfsController$getMiniSinfConfigBlocking$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsMetadata;", "<anonymous>", "(LNj/G;)Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsMetadata;"}, k = 3, mv = {2, 1, 0})
    @e(c = "com.apple.android.music.playback.foothill.sinfs.MiniSinfsController$getMiniSinfConfigBlocking$1", f = "MiniSinfsController.kt", l = {BR.foregroundDrawable}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends i implements p<G, Continuation<? super MiniSinfsMetadata>, Object> {
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super MiniSinfsMetadata> continuation) {
            return ((AnonymousClass1) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            a aVar = a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
                return obj;
            }
            r.b(obj);
            MiniSinfsController miniSinfsController = MiniSinfsController.INSTANCE;
            this.label = 1;
            Object miniSinfsMetadata = miniSinfsController.getMiniSinfsMetadata(this);
            return miniSinfsMetadata == aVar ? aVar : miniSinfsMetadata;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.playback.foothill.sinfs.MiniSinfsController$getMiniSinfs$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.android.music.playback.foothill.sinfs.MiniSinfsController", f = "MiniSinfsController.kt", l = {44, 59}, m = "getMiniSinfs")
    public static final class C38521 extends c {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public C38521(Continuation<? super C38521> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MiniSinfsController.this.getMiniSinfs(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.playback.foothill.sinfs.MiniSinfsController$getMiniSinfsBlocking$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsData;", "<anonymous>", "(LNj/G;)Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsData;"}, k = 3, mv = {2, 1, 0})
    @e(c = "com.apple.android.music.playback.foothill.sinfs.MiniSinfsController$getMiniSinfsBlocking$1", f = "MiniSinfsController.kt", l = {BR.hasNext}, m = "invokeSuspend")
    public static final class C38531 extends i implements p<G, Continuation<? super MiniSinfsData>, Object> {
        final /* synthetic */ List<String> $adamIds;
        final /* synthetic */ List<String> $flavors;
        final /* synthetic */ MiniSinfsMetadata $miniSinfsMetadata;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C38531(List<String> list, List<String> list2, MiniSinfsMetadata miniSinfsMetadata, Continuation<? super C38531> continuation) {
            super(2, continuation);
            this.$adamIds = list;
            this.$flavors = list2;
            this.$miniSinfsMetadata = miniSinfsMetadata;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C38531(this.$adamIds, this.$flavors, this.$miniSinfsMetadata, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super MiniSinfsData> continuation) {
            return ((C38531) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            a aVar = a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
                return obj;
            }
            r.b(obj);
            MiniSinfsController miniSinfsController = MiniSinfsController.INSTANCE;
            List<String> list = this.$adamIds;
            List<String> list2 = this.$flavors;
            MiniSinfsMetadata miniSinfsMetadata = this.$miniSinfsMetadata;
            this.label = 1;
            Object miniSinfs = miniSinfsController.getMiniSinfs(list, list2, miniSinfsMetadata, this);
            return miniSinfs == aVar ? aVar : miniSinfs;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.playback.foothill.sinfs.MiniSinfsController$getMiniSinfsMetadata$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.android.music.playback.foothill.sinfs.MiniSinfsController", f = "MiniSinfsController.kt", l = {24}, m = "getMiniSinfsMetadata")
    public static final class C38541 extends c {
        int label;
        /* synthetic */ Object result;

        public C38541(Continuation<? super C38541> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MiniSinfsController.this.getMiniSinfsMetadata(this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.playback.foothill.sinfs.MiniSinfsController$requestMiniSinfs$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.android.music.playback.foothill.sinfs.MiniSinfsController", f = "MiniSinfsController.kt", l = {94}, m = "requestMiniSinfs")
    public static final class C38551 extends c {
        int label;
        /* synthetic */ Object result;

        public C38551(Continuation<? super C38551> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MiniSinfsController.this.requestMiniSinfs(null, null, null, null, this);
        }
    }

    private MiniSinfsController() {
    }

    public static final MiniSinfsMetadata getMiniSinfConfigBlocking() {
        if (l.c(Looper.myLooper(), Looper.getMainLooper())) {
            throw new IllegalStateException("This function cannot be called from the main thread.");
        }
        return (MiniSinfsMetadata) C1699g.d(f.f57341a, new AnonymousClass1(null));
    }

    public static final MiniSinfsData getMiniSinfsBlocking(List<String> adamIds, List<String> flavors, MiniSinfsMetadata miniSinfsMetadata) {
        l.g(adamIds, "adamIds");
        l.g(flavors, "flavors");
        l.c(Looper.getMainLooper().getThread(), Thread.currentThread());
        return (MiniSinfsData) C1699g.d(f.f57341a, new C38531(adamIds, flavors, miniSinfsMetadata, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object requestMiniSinfs(MiniSinfsMetadata miniSinfsMetadata, String str, List<String> list, List<String> list2, Continuation<? super Map<String, ? extends Map<String, String>>> continuation) throws JSONException {
        C38551 c38551;
        if (continuation instanceof C38551) {
            c38551 = (C38551) continuation;
            int i10 = c38551.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c38551.label = i10 - Integer.MIN_VALUE;
            } else {
                c38551 = new C38551(continuation);
            }
        } else {
            c38551 = new C38551(continuation);
        }
        Object objA = c38551.result;
        a aVar = a.COROUTINE_SUSPENDED;
        int i11 = c38551.label;
        try {
            if (i11 == 0) {
                r.b(objA);
                Uri uri = Uri.parse(miniSinfsMetadata.getFetchUrl());
                if (uri.getScheme() == null || uri.getHost() == null || uri.getPath() == null) {
                    uri.toString();
                    return new HashMap();
                }
                JSONObject jSONObjectCreateJsonBody = createJsonBody(str, list, list2);
                tb.c.a aVar2 = new tb.c.a();
                aVar2.f(miniSinfsMetadata.getFetchUrl());
                aVar2.e(Request.Method.POST);
                String string = jSONObjectCreateJsonBody.toString();
                l.f(string, "toString(...)");
                byte[] bytes = string.getBytes(C1150b.f5517b);
                l.f(bytes, "getBytes(...)");
                aVar2.b(bytes);
                aVar2.c("Content-Type", AppleHeaderName.ContentTypeApplicationJson);
                b bVarA = aVar2.a();
                c38551.label = 1;
                objA = p400tb.c.a(bVarA, c38551);
                if (objA == aVar) {
                    return aVar;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(objA);
            }
            p400tb.f fVar = (p400tb.f) objA;
            n.i(fVar);
            Object objFromJson = new Gson().fromJson(fVar.f76211b.bodyAsString(), new TypeToken<Map<String, ? extends Map<String, ? extends String>>>() { // from class: com.apple.android.music.playback.foothill.sinfs.MiniSinfsController$requestMiniSinfs$responseType$1
            }.getType());
            l.d(objFromJson);
            return (Map) objFromJson;
        } catch (Exception e10) {
            e10.toString();
            return new HashMap();
        }
    }

    public final JSONObject createJsonBody(String guid, List<String> adamIds, List<String> flavors) throws JSONException {
        l.g(guid, "guid");
        l.g(adamIds, "adamIds");
        l.g(flavors, "flavors");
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
        l.g(miniSinfs, "miniSinfs");
        l.g(miniSinfsMetadata, "miniSinfsMetadata");
        HashMap map = new HashMap();
        Iterator<String> itKeys = miniSinfs.keys();
        l.f(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            HashMap map2 = new HashMap();
            Object obj = miniSinfs.get(next);
            l.e(obj, "null cannot be cast to non-null type org.json.JSONObject");
            JSONObject jSONObject = (JSONObject) obj;
            Iterator<String> itKeys2 = jSONObject.keys();
            l.f(itKeys2, "keys(...)");
            while (itKeys2.hasNext()) {
                String next2 = itKeys2.next();
                Object obj2 = jSONObject.get(next2);
                l.e(obj2, "null cannot be cast to non-null type kotlin.String");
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
        C38541 c38541;
        if (continuation instanceof C38541) {
            c38541 = (C38541) continuation;
            int i10 = c38541.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c38541.label = i10 - Integer.MIN_VALUE;
            } else {
                c38541 = new C38541(continuation);
            }
        } else {
            c38541 = new C38541(continuation);
        }
        Object objB = c38541.result;
        a aVar = a.COROUTINE_SUSPENDED;
        int i11 = c38541.label;
        try {
            if (i11 == 0) {
                r.b(objB);
                p243lb.b bVarE = v.e();
                c38541.label = 1;
                objB = p243lb.b.b(bVarE, null, c38541, 3);
                if (objB == aVar) {
                    return aVar;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(objB);
            }
            Bag bag = (Bag) objB;
            String strUrlFromKey = bag.urlFromKey("fetchSinfs");
            int iIntFromKey = bag.intFromKey("mini-sinf-version", 0);
            int iIntFromKey2 = bag.intFromKey("max-mini-sinf-batch-size", 0);
            if (iIntFromKey != 0 && iIntFromKey2 != 0) {
                l.d(strUrlFromKey);
                return new MiniSinfsMetadata(iIntFromKey, iIntFromKey2, strUrlFromKey);
            }
            throw new Exception("version or size was not found " + iIntFromKey + " " + iIntFromKey2);
        } catch (Exception e10) {
            e10.toString();
            return new MiniSinfsMetadata(0, 0, null, 7, null);
        }
    }
}
