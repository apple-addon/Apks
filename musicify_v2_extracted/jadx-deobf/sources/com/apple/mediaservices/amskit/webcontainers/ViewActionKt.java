package com.apple.mediaservices.amskit.webcontainers;

import com.apple.mediaservices.amskit.bindings.ViewAction;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19980k;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21222a;
import vi.InterfaceC23818g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0019\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004*\u0016\u0010\u0006\"\b\u0012\u0004\u0012\u00020\u00020\u00052\b\u0012\u0004\u0012\u00020\u00020\u0005¨\u0006\u0007"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/ViewAction;", "Lkotlin/reflect/KFunction0;", "", "wrap", "(Lcom/apple/mediaservices/amskit/bindings/ViewAction;)Lvi/g;", "Lkotlin/Function0;", "ViewAction", "AMSKit_fullRelease"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ViewActionKt {

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.webcontainers.ViewActionKt$wrap$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    public /* synthetic */ class C159191 extends C19980k implements InterfaceC21222a<Unit> {
        public C159191(Object obj) {
            super(0, obj, ViewAction.class, "run", "run()V", 0);
        }

        @Override // p803oi.InterfaceC21222a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f64582a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((ViewAction) this.receiver).run();
        }
    }

    public static final InterfaceC23818g<Unit> wrap(ViewAction viewAction) {
        C19981l.m26525g(viewAction, "<this>");
        return new C159191(viewAction);
    }
}
