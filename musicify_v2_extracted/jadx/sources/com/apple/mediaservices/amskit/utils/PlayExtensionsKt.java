package com.apple.mediaservices.amskit.utils;

import Nj.C1709l;
import Ve.F;
import Ve.InterfaceC2601d;
import Ve.InterfaceC2603f;
import Ve.g;
import Ve.k;
import Ve.m;
import com.apple.android.music.library3.W;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p129fi.a;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a \u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0080@¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"T", "LVe/k;", "await", "(LVe/k;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "AMSKit_fullRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class PlayExtensionsKt {
    public static final <T> Object await(k<T> kVar, Continuation<? super T> continuation) {
        final C1709l c1709l = new C1709l(1, W.c(continuation));
        c1709l.s();
        final l<T, Unit> lVar = new l<T, Unit>() { // from class: com.apple.mediaservices.amskit.utils.PlayExtensionsKt$await$2$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // p308oi.l
            public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
                invoke2(obj);
                return Unit.f62964a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(T t9) {
                c1709l.resumeWith(t9);
            }
        };
        kVar.f(new g(lVar) { // from class: com.apple.mediaservices.amskit.utils.PlayExtensionsKt$sam$com_google_android_gms_tasks_OnSuccessListener$0
            private final /* synthetic */ l function;

            {
                kotlin.jvm.internal.l.g(lVar, "function");
                this.function = lVar;
            }

            @Override // Ve.g
            public final /* synthetic */ void onSuccess(Object obj) {
                this.function.invoke(obj);
            }
        });
        kVar.d(new InterfaceC2603f() { // from class: com.apple.mediaservices.amskit.utils.PlayExtensionsKt$await$2$2
            @Override // Ve.InterfaceC2603f
            public final void onFailure(Exception it) {
                kotlin.jvm.internal.l.g(it, "it");
                c1709l.resumeWith(r.a(it));
            }
        });
        ((F) kVar).a(m.f24188a, new InterfaceC2601d() { // from class: com.apple.mediaservices.amskit.utils.PlayExtensionsKt$await$2$3
            @Override // Ve.InterfaceC2601d
            public final void onCanceled() {
                c1709l.q(null);
            }
        });
        Object objR = c1709l.r();
        a aVar = a.COROUTINE_SUSPENDED;
        return objR;
    }
}
