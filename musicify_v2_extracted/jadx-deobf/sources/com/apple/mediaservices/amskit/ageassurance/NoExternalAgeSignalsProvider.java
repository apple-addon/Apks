package com.apple.mediaservices.amskit.ageassurance;

import android.app.Activity;
import com.apple.mediaservices.amskit.bindings.Expected;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0096@¢\u0006\u0002\u0010\t¨\u0006\n"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/ageassurance/NoExternalAgeSignalsProvider;", "Lcom/apple/mediaservices/amskit/ageassurance/ExternalAgeSignalsProvider;", "<init>", "()V", "getAgeSignals", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/ageassurance/ExternalAgeSignalsResult;", "activity", "Landroid/app/Activity;", "(Landroid/app/Activity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class NoExternalAgeSignalsProvider implements ExternalAgeSignalsProvider {
    public static final NoExternalAgeSignalsProvider INSTANCE = new NoExternalAgeSignalsProvider();

    private NoExternalAgeSignalsProvider() {
    }

    @Override // com.apple.mediaservices.amskit.ageassurance.ExternalAgeSignalsProvider
    public Object getAgeSignals(Activity activity, Continuation<? super Expected<ExternalAgeSignalsResult>> continuation) {
        return Expected.INSTANCE.success(ExternalAgeSignalsResult.NoAgeSignals.INSTANCE);
    }
}
