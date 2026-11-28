package com.apple.android.music.playback.queue;

import D1.v;
import Nj.C1699g;
import Nj.G;
import com.apple.android.music.playback.model.StoreMediaItemContainer;
import com.apple.android.music.playback.util.LookupResponseParser;
import com.apple.android.music.storeapi.modelprivate.Response;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.r;
import p042bi.n;
import p150gi.i;
import p308oi.p;
import p516zb.j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\t2\u0006\u0010\n\u001a\u00020\u0006H\u0007¢\u0006\u0002\u0010\u000bJ3\u0010\f\u001a\u00020\r2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\t2\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0006H\u0007¢\u0006\u0002\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/apple/android/music/playback/queue/LookupHelper;", "", "<init>", "()V", "lookupItemsBlocking", "", "", "Lcom/apple/android/music/playback/model/StoreMediaItemContainer;", "itemIds", "", "lookupType", "([Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;", "lookupMLCoreBlocking", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "personalized", "", "caller", "([Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)Lcom/apple/android/music/storeapi/modelprivate/Response;", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LookupHelper {
    public static final LookupHelper INSTANCE = new LookupHelper();

    /* JADX INFO: renamed from: com.apple.android.music.playback.queue.LookupHelper$lookupItemsBlocking$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\b\u0002\u0010\u0006\u001aB\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00040\u0004 \u0003* \u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00050\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"LNj/G;", "", "", "kotlin.jvm.PlatformType", "Lcom/apple/android/music/playback/model/StoreMediaItemContainer;", "", "<anonymous>", "(LNj/G;)Ljava/util/Map;"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.android.music.playback.queue.LookupHelper$lookupItemsBlocking$1", f = "LookupHelper.kt", l = {28}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends i implements p<G, Continuation<? super Map<String, StoreMediaItemContainer>>, Object> {
        final /* synthetic */ String[] $itemIds;
        final /* synthetic */ String $lookupType;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String[] strArr, String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$itemIds = strArr;
            this.$lookupType = str;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$itemIds, this.$lookupType, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Map<String, StoreMediaItemContainer>> continuation) {
            return ((AnonymousClass1) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) throws IOException {
            InputStream bodyStream;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                r.b(obj);
                v.e();
                List listM0 = n.m0(this.$itemIds);
                String str = this.$lookupType;
                this.label = 1;
                obj = j.b(listM0, str, this, 12);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            Response response = (Response) obj;
            if (response == null || (bodyStream = response.getBodyStream()) == null) {
                throw new IOException("Lookup request failed");
            }
            return LookupResponseParser.parseLookupResponse(bodyStream);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.playback.queue.LookupHelper$lookupMLCoreBlocking$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "<anonymous>", "(LNj/G;)Lcom/apple/android/music/storeapi/modelprivate/Response;"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.android.music.playback.queue.LookupHelper$lookupMLCoreBlocking$1", f = "LookupHelper.kt", l = {37}, m = "invokeSuspend")
    public static final class C38751 extends i implements p<G, Continuation<? super Response>, Object> {
        final /* synthetic */ String $caller;
        final /* synthetic */ String[] $itemIds;
        final /* synthetic */ String $lookupType;
        final /* synthetic */ boolean $personalized;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C38751(String[] strArr, String str, boolean z10, String str2, Continuation<? super C38751> continuation) {
            super(2, continuation);
            this.$itemIds = strArr;
            this.$lookupType = str;
            this.$personalized = z10;
            this.$caller = str2;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C38751(this.$itemIds, this.$lookupType, this.$personalized, this.$caller, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Response> continuation) {
            return ((C38751) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) throws IOException {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                r.b(obj);
                v.e();
                List listM0 = n.m0(this.$itemIds);
                String str = this.$lookupType;
                boolean z10 = this.$personalized;
                String str2 = this.$caller;
                this.label = 1;
                obj = Pb.e.b(new p516zb.i(listM0, z10, str2, str, null), this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            Response response = (Response) obj;
            if (response != null) {
                return response;
            }
            throw new IOException("Lookup request failed");
        }
    }

    private LookupHelper() {
    }

    public static final Map<String, StoreMediaItemContainer> lookupItemsBlocking(String[] itemIds, String lookupType) throws IOException {
        l.g(itemIds, "itemIds");
        l.g(lookupType, "lookupType");
        Object objD = C1699g.d(p108ei.f.f57341a, new AnonymousClass1(itemIds, lookupType, null));
        l.d(objD);
        return (Map) objD;
    }

    public static final Response lookupMLCoreBlocking(String[] itemIds, String lookupType, boolean personalized, String caller) throws IOException {
        l.g(itemIds, "itemIds");
        l.g(lookupType, "lookupType");
        l.g(caller, "caller");
        return (Response) C1699g.d(p108ei.f.f57341a, new C38751(itemIds, lookupType, personalized, caller, null));
    }
}
