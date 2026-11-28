package com.apple.mediaservices.amskit.webcontainers;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0019\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004*\u0016\u0010\u0006\"\b\u0012\u0004\u0012\u00020\u00020\u00052\b\u0012\u0004\u0012\u00020\u00020\u0005¨\u0006\u0007"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/ViewAction;", "Lkotlin/reflect/KFunction0;", "", "wrap", "(Lcom/apple/mediaservices/amskit/bindings/ViewAction;)Lvi/g;", "Lkotlin/Function0;", "ViewAction", "AMSKit_fullRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ViewActionKt {

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.webcontainers.ViewActionKt$wrap$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class AnonymousClass1 extends kotlin.jvm.internal.C5267k implements p308oi.a<kotlin.Unit> {
        public AnonymousClass1(java.lang.Object r8) {
                r7 = this;
                java.lang.String r5 = "run()V"
                r6 = 0
                r1 = 0
                java.lang.Class<com.apple.mediaservices.amskit.bindings.ViewAction> r3 = com.apple.mediaservices.amskit.bindings.ViewAction.class
                java.lang.String r4 = "run"
                r0 = r7
                r2 = r8
                r0.<init>(r1, r2, r3, r4, r5, r6)
                return
        }

        @Override // p308oi.a
        public /* bridge */ /* synthetic */ kotlin.Unit invoke() {
                r0 = this;
                r0.invoke2()
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
                r0 = this;
                java.lang.Object r0 = r0.receiver
                com.apple.mediaservices.amskit.bindings.ViewAction r0 = (com.apple.mediaservices.amskit.bindings.ViewAction) r0
                r0.run()
                return
        }
    }

    public static final p445vi.g<kotlin.Unit> wrap(com.apple.mediaservices.amskit.bindings.ViewAction r1) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            com.apple.mediaservices.amskit.webcontainers.ViewActionKt$wrap$1 r0 = new com.apple.mediaservices.amskit.webcontainers.ViewActionKt$wrap$1
            r0.<init>(r1)
            return r0
    }
}
