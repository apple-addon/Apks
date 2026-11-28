package com.apple.android.music.playback.queue;

import ai.C8541r;
import bi.C10075n;
import com.apple.android.music.playback.model.StoreMediaItemContainer;
import com.apple.android.music.playback.util.LookupResponseParser;
import com.apple.android.music.storeapi.modelprivate.Response;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p067D1.C0767v;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p326Pb.C4603e;
import p625ei.C18311f;
import p803oi.InterfaceC21237p;
import p994zb.C25781i;
import p994zb.C25782j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\t2\u0006\u0010\n\u001a\u00020\u0006H\u0007¢\u0006\u0002\u0010\u000bJ3\u0010\f\u001a\u00020\r2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\t2\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0006H\u0007¢\u0006\u0002\u0010\u0011¨\u0006\u0012"}, m26487d2 = {"Lcom/apple/android/music/playback/queue/LookupHelper;", "", "<init>", "()V", "lookupItemsBlocking", "", "", "Lcom/apple/android/music/playback/model/StoreMediaItemContainer;", "itemIds", "", "lookupType", "([Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;", "lookupMLCoreBlocking", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "personalized", "", "caller", "([Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)Lcom/apple/android/music/storeapi/modelprivate/Response;", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class LookupHelper {
    public static final LookupHelper INSTANCE = new LookupHelper();

    /* JADX INFO: renamed from: com.apple.android.music.playback.queue.LookupHelper$lookupItemsBlocking$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\b\u0002\u0010\u0006\u001aB\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00040\u0004 \u0003* \u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00050\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m26487d2 = {"LNj/G;", "", "", "kotlin.jvm.PlatformType", "Lcom/apple/android/music/playback/model/StoreMediaItemContainer;", "", "<anonymous>", "(LNj/G;)Ljava/util/Map;"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.android.music.playback.queue.LookupHelper$lookupItemsBlocking$1", m24904f = "LookupHelper.kt", m24905l = {28}, m24906m = "invokeSuspend")
    public static final class C135631 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Map<String, StoreMediaItemContainer>>, Object> {
        final /* synthetic */ String[] $itemIds;
        final /* synthetic */ String $lookupType;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C135631(String[] strArr, String str, Continuation<? super C135631> continuation) {
            super(2, continuation);
            this.$itemIds = strArr;
            this.$lookupType = str;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C135631(this.$itemIds, this.$lookupType, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Map<String, StoreMediaItemContainer>> continuation) {
            return ((C135631) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) throws IOException {
            InputStream bodyStream;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C0767v.m1394e();
                List listM14379m0 = C10075n.m14379m0(this.$itemIds);
                String str = this.$lookupType;
                this.label = 1;
                obj = C25782j.m32200b(listM14379m0, str, this, 12);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            Response response = (Response) obj;
            if (response == null || (bodyStream = response.getBodyStream()) == null) {
                throw new IOException("Lookup request failed");
            }
            return LookupResponseParser.parseLookupResponse(bodyStream);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.playback.queue.LookupHelper$lookupMLCoreBlocking$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "<anonymous>", "(LNj/G;)Lcom/apple/android/music/storeapi/modelprivate/Response;"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.android.music.playback.queue.LookupHelper$lookupMLCoreBlocking$1", m24904f = "LookupHelper.kt", m24905l = {37}, m24906m = "invokeSuspend")
    public static final class C135641 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Response>, Object> {
        final /* synthetic */ String $caller;
        final /* synthetic */ String[] $itemIds;
        final /* synthetic */ String $lookupType;
        final /* synthetic */ boolean $personalized;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C135641(String[] strArr, String str, boolean z10, String str2, Continuation<? super C135641> continuation) {
            super(2, continuation);
            this.$itemIds = strArr;
            this.$lookupType = str;
            this.$personalized = z10;
            this.$caller = str2;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C135641(this.$itemIds, this.$lookupType, this.$personalized, this.$caller, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Response> continuation) {
            return ((C135641) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) throws IOException {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C0767v.m1394e();
                List listM14379m0 = C10075n.m14379m0(this.$itemIds);
                String str = this.$lookupType;
                boolean z10 = this.$personalized;
                String str2 = this.$caller;
                this.label = 1;
                obj = C4603e.m6901b(new C25781i(listM14379m0, z10, str2, str, null), this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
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
        C19981l.m26525g(itemIds, "itemIds");
        C19981l.m26525g(lookupType, "lookupType");
        Object objM6222d = C4101g.m6222d(C18311f.f58862a, new C135631(itemIds, lookupType, null));
        C19981l.m26522d(objM6222d);
        return (Map) objM6222d;
    }

    public static final Response lookupMLCoreBlocking(String[] itemIds, String lookupType, boolean personalized, String caller) throws IOException {
        C19981l.m26525g(itemIds, "itemIds");
        C19981l.m26525g(lookupType, "lookupType");
        C19981l.m26525g(caller, "caller");
        return (Response) C4101g.m6222d(C18311f.f58862a, new C135641(itemIds, lookupType, personalized, caller, null));
    }
}
