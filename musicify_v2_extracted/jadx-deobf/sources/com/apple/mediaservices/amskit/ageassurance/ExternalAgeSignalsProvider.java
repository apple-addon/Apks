package com.apple.mediaservices.amskit.ageassurance;

import android.app.Activity;
import com.apple.mediaservices.amskit.bindings.Expected;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0006H¦@¢\u0006\u0002\u0010\u0007\u0082\u0001\u0002\b\tø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\nÀ\u0006\u0001"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/ageassurance/ExternalAgeSignalsProvider;", "", "getAgeSignals", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/ageassurance/ExternalAgeSignalsResult;", "activity", "Landroid/app/Activity;", "(Landroid/app/Activity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignalsProvider;", "Lcom/apple/mediaservices/amskit/ageassurance/NoExternalAgeSignalsProvider;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public interface ExternalAgeSignalsProvider {
    Object getAgeSignals(Activity activity, Continuation<? super Expected<ExternalAgeSignalsResult>> continuation);
}
