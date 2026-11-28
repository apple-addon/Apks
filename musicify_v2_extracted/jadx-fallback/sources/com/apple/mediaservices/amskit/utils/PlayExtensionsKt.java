package com.apple.mediaservices.amskit.utils;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a \u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0080@¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"T", "LVe/k;", "await", "(LVe/k;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "AMSKit_fullRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class PlayExtensionsKt {
    public static final <T> java.lang.Object await(Ve.k<T> r2, kotlin.coroutines.Continuation<? super T> r3) {
            Nj.l r0 = new Nj.l
            kotlin.coroutines.Continuation r3 = com.apple.android.music.library3.W.c(r3)
            r1 = 1
            r0.<init>(r1, r3)
            r0.s()
            com.apple.mediaservices.amskit.utils.PlayExtensionsKt$await$2$1 r3 = new com.apple.mediaservices.amskit.utils.PlayExtensionsKt$await$2$1
            r3.<init>(r0)
            com.apple.mediaservices.amskit.utils.PlayExtensionsKt$sam$com_google_android_gms_tasks_OnSuccessListener$0 r1 = new com.apple.mediaservices.amskit.utils.PlayExtensionsKt$sam$com_google_android_gms_tasks_OnSuccessListener$0
            r1.<init>(r3)
            r2.f(r1)
            com.apple.mediaservices.amskit.utils.PlayExtensionsKt$await$2$2 r3 = new com.apple.mediaservices.amskit.utils.PlayExtensionsKt$await$2$2
            r3.<init>(r0)
            r2.d(r3)
            com.apple.mediaservices.amskit.utils.PlayExtensionsKt$await$2$3 r3 = new com.apple.mediaservices.amskit.utils.PlayExtensionsKt$await$2$3
            r3.<init>(r0)
            Ve.F r2 = (Ve.F) r2
            Ve.E r1 = Ve.m.f24188a
            r2.a(r1, r3)
            java.lang.Object r2 = r0.r()
            fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
            return r2
    }
}
