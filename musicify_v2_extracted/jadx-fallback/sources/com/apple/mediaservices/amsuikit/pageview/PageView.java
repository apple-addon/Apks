package com.apple.mediaservices.amsuikit.pageview;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/PageView;", "", "<init>", "()V", "isSupportedURL", "", "url", "", "bag", "Lcom/apple/mediaservices/amskit/bag/Bag;", "(Ljava/lang/String;Lcom/apple/mediaservices/amskit/bag/Bag;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PageView {
    public static final int $stable = 0;
    public static final com.apple.mediaservices.amsuikit.pageview.PageView INSTANCE = null;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
                com.apple.mediaservices.amskit.urlhandling.URLPatternMatcher$Type[] r0 = com.apple.mediaservices.amskit.urlhandling.URLPatternMatcher.Type.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.mediaservices.amskit.urlhandling.URLPatternMatcher$Type r1 = com.apple.mediaservices.amskit.urlhandling.URLPatternMatcher.Type.Dynamic     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                com.apple.mediaservices.amskit.urlhandling.URLPatternMatcher$Type r1 = com.apple.mediaservices.amskit.urlhandling.URLPatternMatcher.Type.Web     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                com.apple.mediaservices.amskit.urlhandling.URLPatternMatcher$Type r1 = com.apple.mediaservices.amskit.urlhandling.URLPatternMatcher.Type.WebLegacy     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                com.apple.mediaservices.amsuikit.pageview.PageView.WhenMappings.$EnumSwitchMapping$0 = r0
                return
        }
    }

    static {
            com.apple.mediaservices.amsuikit.pageview.PageView r0 = new com.apple.mediaservices.amsuikit.pageview.PageView
            r0.<init>()
            com.apple.mediaservices.amsuikit.pageview.PageView.INSTANCE = r0
            return
    }

    private PageView() {
            r0 = this;
            r0.<init>()
            return
    }

    public static /* synthetic */ com.apple.mediaservices.amskit.urlhandling.URLPatternMatcher.Type a(com.apple.mediaservices.amskit.urlhandling.URLPatternMatcher.Type r0) {
            com.apple.mediaservices.amskit.urlhandling.URLPatternMatcher$Type r0 = isSupportedURL$lambda$0(r0)
            return r0
    }

    private static final com.apple.mediaservices.amskit.urlhandling.URLPatternMatcher.Type isSupportedURL$lambda$0(com.apple.mediaservices.amskit.urlhandling.URLPatternMatcher.Type r1) {
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r1, r0)
            return r1
    }

    public final java.lang.Object isSupportedURL(java.lang.String r1, com.apple.mediaservices.amskit.bag.Bag r2, kotlin.coroutines.Continuation<? super java.lang.Boolean> r3) {
            r0 = this;
            com.apple.mediaservices.amskit.urlhandling.URLPatternMatcher r0 = com.apple.mediaservices.amskit.urlhandling.URLPatternMatcher.INSTANCE
            java.net.URL r3 = new java.net.URL
            r3.<init>(r1)
            com.apple.mediaservices.amskit.bindings.Expected r0 = r0.match(r3, r2)
            Sa.z r1 = new Sa.z
            r2 = 4
            r1.<init>(r2)
            com.apple.mediaservices.amskit.bindings.Expected r0 = com.apple.mediaservices.amskit.bindings.ExpectedKt.map(r0, r1)
            boolean r1 = r0 instanceof com.apple.mediaservices.amskit.bindings.Expected.Success
            if (r1 == 0) goto L20
            com.apple.mediaservices.amskit.bindings.Expected$Success r0 = (com.apple.mediaservices.amskit.bindings.Expected.Success) r0
            java.lang.Object r0 = r0.getValue()
            goto L2a
        L20:
            boolean r1 = r0 instanceof com.apple.mediaservices.amskit.bindings.Expected.Failure
            if (r1 == 0) goto L54
            com.apple.mediaservices.amskit.bindings.Expected$Failure r0 = (com.apple.mediaservices.amskit.bindings.Expected.Failure) r0
            r0.getException()
            r0 = 0
        L2a:
            com.apple.mediaservices.amskit.urlhandling.URLPatternMatcher$Type r0 = (com.apple.mediaservices.amskit.urlhandling.URLPatternMatcher.Type) r0
            java.util.Objects.toString(r0)
            r1 = -1
            if (r0 != 0) goto L34
            r0 = r1
            goto L3c
        L34:
            int[] r2 = com.apple.mediaservices.amsuikit.pageview.PageView.WhenMappings.$EnumSwitchMapping$0
            int r0 = r0.ordinal()
            r0 = r2[r0]
        L3c:
            if (r0 == r1) goto L4e
            r1 = 1
            if (r0 == r1) goto L4f
            r2 = 2
            if (r0 == r2) goto L4f
            r1 = 3
            if (r0 != r1) goto L48
            goto L4e
        L48:
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
        L4e:
            r1 = 0
        L4f:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
            return r0
        L54:
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
    }
}
