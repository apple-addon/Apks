package com.apple.mediaservices.amskit.utils;

import ai.C8541r;
import com.apple.android.music.library3.C12957W;
import fi.EnumC18475a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p292Nj.C4111l;
import p452Ve.AbstractC7201k;
import p452Ve.C7190F;
import p452Ve.C7203m;
import p452Ve.InterfaceC7194d;
import p452Ve.InterfaceC7196f;
import p452Ve.InterfaceC7197g;
import p803oi.InterfaceC21233l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a \u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0080@¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"T", "LVe/k;", "await", "(LVe/k;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "AMSKit_fullRelease"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class PlayExtensionsKt {
    public static final <T> Object await(AbstractC7201k<T> abstractC7201k, Continuation<? super T> continuation) {
        final C4111l c4111l = new C4111l(1, C12957W.m16698c(continuation));
        c4111l.m6245s();
        final InterfaceC21233l<T, Unit> interfaceC21233l = new InterfaceC21233l<T, Unit>() { // from class: com.apple.mediaservices.amskit.utils.PlayExtensionsKt$await$2$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // p803oi.InterfaceC21233l
            public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
                invoke2(obj);
                return Unit.f64582a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(T t9) {
                c4111l.resumeWith(t9);
            }
        };
        abstractC7201k.mo9666f(new InterfaceC7197g(interfaceC21233l) { // from class: com.apple.mediaservices.amskit.utils.PlayExtensionsKt$sam$com_google_android_gms_tasks_OnSuccessListener$0
            private final /* synthetic */ InterfaceC21233l function;

            {
                C19981l.m26525g(interfaceC21233l, "function");
                this.function = interfaceC21233l;
            }

            @Override // p452Ve.InterfaceC7197g
            public final /* synthetic */ void onSuccess(Object obj) {
                this.function.invoke(obj);
            }
        });
        abstractC7201k.mo9664d(new InterfaceC7196f() { // from class: com.apple.mediaservices.amskit.utils.PlayExtensionsKt$await$2$2
            @Override // p452Ve.InterfaceC7196f
            public final void onFailure(Exception it) {
                C19981l.m26525g(it, "it");
                c4111l.resumeWith(C8541r.m11033a(it));
            }
        });
        ((C7190F) abstractC7201k).mo9661a(C7203m.f24507a, new InterfaceC7194d() { // from class: com.apple.mediaservices.amskit.utils.PlayExtensionsKt$await$2$3
            @Override // p452Ve.InterfaceC7194d
            public final void onCanceled() {
                c4111l.mo6231q(null);
            }
        });
        Object objM6244r = c4111l.m6244r();
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        return objM6244r;
    }
}
