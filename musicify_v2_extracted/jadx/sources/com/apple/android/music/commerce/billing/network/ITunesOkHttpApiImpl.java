package com.apple.android.music.commerce.billing.network;

import com.apple.android.music.figarometrics.events.CarPlaybackEvent;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p150gi.c;
import p150gi.e;
import p495y9.k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J6\u0010\f\u001a\u00020\u000b2\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0007H\u0096@¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/apple/android/music/commerce/billing/network/ITunesOkHttpApiImpl;", "Lcom/apple/android/music/commerce/billing/network/ITunesRetrofitApi;", "Ly9/k;", "okHttpService", "<init>", "(Ly9/k;)V", "", "", "headerParams", CarPlaybackEvent.CLIENT_ID, "scope", "Lcom/apple/android/music/commerce/billing/model/ITunesAuthBaseResponse;", "getBabyToken", "(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ly9/k;", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ITunesOkHttpApiImpl implements ITunesRetrofitApi {
    public static final int $stable = 8;
    private final k okHttpService;

    /* JADX INFO: renamed from: com.apple.android.music.commerce.billing.network.ITunesOkHttpApiImpl$getBabyToken$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.android.music.commerce.billing.network.ITunesOkHttpApiImpl", f = "ITunesOkHttpApiImpl.kt", l = {60, 75, 78, 78}, m = "getBabyToken")
    public static final class AnonymousClass1 extends c {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ITunesOkHttpApiImpl.this.getBabyToken(null, null, null, this);
        }
    }

    public ITunesOkHttpApiImpl(k okHttpService) {
        l.g(okHttpService, "okHttpService");
        this.okHttpService = okHttpService;
    }

    /* JADX WARN: Code duplicated, block: B:70:0x019b  */
    /* JADX WARN: Code duplicated, block: B:81:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:88:0x01df  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x01d7, code lost:
    
        if (r3 == r4) goto L85;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.apple.android.music.commerce.billing.network.ITunesRetrofitApi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object getBabyToken(java.util.Map<java.lang.String, java.lang.String> r18, java.lang.String r19, java.lang.String r20, kotlin.coroutines.Continuation<? super com.apple.android.music.commerce.billing.model.ITunesAuthBaseResponse> r21) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 483
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.commerce.billing.network.ITunesOkHttpApiImpl.getBabyToken(java.util.Map, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
