package com.apple.android.music.playback.lease;

import ai.C8541r;
import bi.C10055G;
import com.apple.android.music.playback.lease.model.AccountFlagsStatus;
import com.apple.android.music.storeapi.modelprivate.Request;
import com.apple.android.music.storeapi.modelprivate.Response;
import com.google.gson.Gson;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import java.io.IOException;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import lb.C20307b;
import p149Gj.C1711b;
import p152H1.C1878n;
import p883tb.AbstractC23310c;
import p883tb.C23309b;
import p883tb.C23313f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0005\u001a(\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\u0086@¢\u0006\u0004\b\u0006\u0010\u0007\u001a#\u0010\t\u001a\u00020\b2\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\u0002¢\u0006\u0004\b\t\u0010\n\"\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, m26487d2 = {"Llb/b;", "", "", "", "flagsToUpdate", "Lcom/apple/android/music/playback/lease/model/AccountFlagsStatus;", "updateAccountFlags", "(Llb/b;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "createRequestBody", "(Ljava/util/Map;)[B", "TAG", "Ljava/lang/String;", "SV_MediaPlayback_fuseRelease"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class UpdateAccountFlagRequestKt {
    private static final String TAG = "UpdateAccountFlagRequest";

    /* JADX INFO: renamed from: com.apple.android.music.playback.lease.UpdateAccountFlagRequestKt$updateAccountFlags$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.android.music.playback.lease.UpdateAccountFlagRequestKt", m24904f = "UpdateAccountFlagRequest.kt", m24905l = {23}, m24906m = "updateAccountFlags")
    public static final class C134731 extends AbstractC18775c {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C134731(Continuation<? super C134731> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UpdateAccountFlagRequestKt.updateAccountFlags(null, null, this);
        }
    }

    private static final byte[] createRequestBody(Map<String, Boolean> map) {
        String json = new Gson().toJson(C10055G.m14318o(new Pair("flags", map)));
        C19981l.m26524f(json, "toJson(...)");
        byte[] bytes = json.getBytes(C1711b.f5563b);
        C19981l.m26524f(bytes, "getBytes(...)");
        return bytes;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object updateAccountFlags(C20307b c20307b, Map<String, Boolean> map, Continuation<? super AccountFlagsStatus> continuation) throws IOException {
        C134731 c134731;
        AccountFlagsStatus.Companion companion;
        if (continuation instanceof C134731) {
            c134731 = (C134731) continuation;
            int i10 = c134731.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c134731.label = i10 - Integer.MIN_VALUE;
            } else {
                c134731 = new C134731(continuation);
            }
        } else {
            c134731 = new C134731(continuation);
        }
        Object obj = c134731.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c134731.label;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            Objects.toString(map);
            AccountFlagsStatus.Companion companion2 = AccountFlagsStatus.INSTANCE;
            AbstractC23310c.a aVar = new AbstractC23310c.a();
            aVar.m29622e(Request.Method.POST);
            aVar.f77934a = "account-flags";
            aVar.m29620c("Content-Type", "application/json; charset=UTF-8");
            aVar.m29619b(createRequestBody(map));
            C23309b c23309bM29618a = aVar.m29618a();
            c134731.L$0 = companion2;
            c134731.label = 1;
            Object objM29616a = AbstractC23310c.m29616a(c23309bM29618a, c134731);
            if (objM29616a == enumC18475a) {
                return enumC18475a;
            }
            obj = objM29616a;
            companion = companion2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion = (AccountFlagsStatus.Companion) c134731.L$0;
            C8541r.m11034b(obj);
        }
        C23313f<? extends Response> c23313f = (C23313f) obj;
        C1878n.m3126i(c23313f);
        AccountFlagsStatus accountFlagsStatus = companion.toAccountFlagsStatus(c23313f);
        Objects.toString(accountFlagsStatus);
        return accountFlagsStatus;
    }
}
