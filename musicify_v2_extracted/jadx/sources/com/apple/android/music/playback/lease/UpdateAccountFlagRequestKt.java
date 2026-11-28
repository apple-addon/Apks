package com.apple.android.music.playback.lease;

import Gj.C1150b;
import H1.n;
import com.apple.android.music.playback.lease.model.AccountFlagsStatus;
import com.apple.android.music.storeapi.modelprivate.Request;
import com.apple.android.music.storeapi.modelprivate.Response;
import com.google.gson.Gson;
import java.io.IOException;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.r;
import p042bi.G;
import p129fi.a;
import p150gi.c;
import p150gi.e;
import p243lb.b;
import p400tb.f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0005\u001a(\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\u0086@¢\u0006\u0004\b\u0006\u0010\u0007\u001a#\u0010\t\u001a\u00020\b2\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\u0002¢\u0006\u0004\b\t\u0010\n\"\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Llb/b;", "", "", "", "flagsToUpdate", "Lcom/apple/android/music/playback/lease/model/AccountFlagsStatus;", "updateAccountFlags", "(Llb/b;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "createRequestBody", "(Ljava/util/Map;)[B", "TAG", "Ljava/lang/String;", "SV_MediaPlayback_fuseRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class UpdateAccountFlagRequestKt {
    private static final String TAG = "UpdateAccountFlagRequest";

    /* JADX INFO: renamed from: com.apple.android.music.playback.lease.UpdateAccountFlagRequestKt$updateAccountFlags$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.android.music.playback.lease.UpdateAccountFlagRequestKt", f = "UpdateAccountFlagRequest.kt", l = {23}, m = "updateAccountFlags")
    public static final class AnonymousClass1 extends c {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UpdateAccountFlagRequestKt.updateAccountFlags(null, null, this);
        }
    }

    private static final byte[] createRequestBody(Map<String, Boolean> map) {
        String json = new Gson().toJson(G.o(new Pair("flags", map)));
        l.f(json, "toJson(...)");
        byte[] bytes = json.getBytes(C1150b.f5517b);
        l.f(bytes, "getBytes(...)");
        return bytes;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object updateAccountFlags(b bVar, Map<String, Boolean> map, Continuation<? super AccountFlagsStatus> continuation) throws IOException {
        AnonymousClass1 anonymousClass1;
        AccountFlagsStatus.Companion companion;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i10 = anonymousClass1.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i10 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        a aVar = a.COROUTINE_SUSPENDED;
        int i11 = anonymousClass1.label;
        if (i11 == 0) {
            r.b(obj);
            Objects.toString(map);
            AccountFlagsStatus.Companion companion2 = AccountFlagsStatus.INSTANCE;
            tb.c.a aVar2 = new tb.c.a();
            aVar2.e(Request.Method.POST);
            aVar2.f76189a = "account-flags";
            aVar2.c("Content-Type", "application/json; charset=UTF-8");
            aVar2.b(createRequestBody(map));
            p400tb.b bVarA = aVar2.a();
            anonymousClass1.L$0 = companion2;
            anonymousClass1.label = 1;
            Object objA = p400tb.c.a(bVarA, anonymousClass1);
            if (objA == aVar) {
                return aVar;
            }
            obj = objA;
            companion = companion2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion = (AccountFlagsStatus.Companion) anonymousClass1.L$0;
            r.b(obj);
        }
        f<? extends Response> fVar = (f) obj;
        n.i(fVar);
        AccountFlagsStatus accountFlagsStatus = companion.toAccountFlagsStatus(fVar);
        Objects.toString(accountFlagsStatus);
        return accountFlagsStatus;
    }
}
