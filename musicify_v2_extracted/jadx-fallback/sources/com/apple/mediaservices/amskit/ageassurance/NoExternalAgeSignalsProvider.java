package com.apple.mediaservices.amskit.ageassurance;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0096@¢\u0006\u0002\u0010\t¨\u0006\n"}, d2 = {"Lcom/apple/mediaservices/amskit/ageassurance/NoExternalAgeSignalsProvider;", "Lcom/apple/mediaservices/amskit/ageassurance/ExternalAgeSignalsProvider;", "<init>", "()V", "getAgeSignals", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/ageassurance/ExternalAgeSignalsResult;", "activity", "Landroid/app/Activity;", "(Landroid/app/Activity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NoExternalAgeSignalsProvider implements com.apple.mediaservices.amskit.ageassurance.ExternalAgeSignalsProvider {
    public static final com.apple.mediaservices.amskit.ageassurance.NoExternalAgeSignalsProvider INSTANCE = null;

    static {
            com.apple.mediaservices.amskit.ageassurance.NoExternalAgeSignalsProvider r0 = new com.apple.mediaservices.amskit.ageassurance.NoExternalAgeSignalsProvider
            r0.<init>()
            com.apple.mediaservices.amskit.ageassurance.NoExternalAgeSignalsProvider.INSTANCE = r0
            return
    }

    private NoExternalAgeSignalsProvider() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // com.apple.mediaservices.amskit.ageassurance.ExternalAgeSignalsProvider
    public java.lang.Object getAgeSignals(android.app.Activity r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.ageassurance.ExternalAgeSignalsResult>> r2) {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.Expected$Companion r0 = com.apple.mediaservices.amskit.bindings.Expected.Companion
            com.apple.mediaservices.amskit.ageassurance.ExternalAgeSignalsResult$NoAgeSignals r1 = com.apple.mediaservices.amskit.ageassurance.ExternalAgeSignalsResult.NoAgeSignals.INSTANCE
            com.apple.mediaservices.amskit.bindings.Expected r0 = r0.success(r1)
            return r0
    }
}
