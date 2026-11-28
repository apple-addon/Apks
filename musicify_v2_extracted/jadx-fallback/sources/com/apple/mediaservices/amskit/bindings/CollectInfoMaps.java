package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\u000b\u001a\u00020\n2\u0012\u0010\t\u001a\n\u0012\u0006\b\u0001\u0012\u00020\b0\u0007\"\u00020\b¢\u0006\u0004\b\u000b\u0010\fR \u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\r8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;", "", "Lkotlin/Function1;", "", "cb", "<init>", "(Loi/l;)V", "", "", "cppNames", "Lorg/bytedeco/javacpp/tools/Info;", "Info", "([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;", "", "infoList", "Ljava/util/List;", "getInfoList$AMSKit_fullRelease", "()Ljava/util/List;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CollectInfoMaps {
    private final java.util.List<org.bytedeco.javacpp.tools.Info> infoList;

    public CollectInfoMaps(p308oi.l<? super com.apple.mediaservices.amskit.bindings.CollectInfoMaps, kotlin.Unit> r2) {
            r1 = this;
            java.lang.String r0 = "cb"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.infoList = r0
            r2.invoke(r1)
            return
    }

    public final org.bytedeco.javacpp.tools.Info Info(java.lang.String... r3) {
            r2 = this;
            java.lang.String r0 = "cppNames"
            kotlin.jvm.internal.l.g(r3, r0)
            org.bytedeco.javacpp.tools.Info r0 = new org.bytedeco.javacpp.tools.Info
            int r1 = r3.length
            java.lang.Object[] r3 = java.util.Arrays.copyOf(r3, r1)
            java.lang.String[] r3 = (java.lang.String[]) r3
            r0.<init>(r3)
            java.util.List<org.bytedeco.javacpp.tools.Info> r2 = r2.infoList
            r2.add(r0)
            return r0
    }

    public final java.util.List<org.bytedeco.javacpp.tools.Info> getInfoList$AMSKit_fullRelease() {
            r0 = this;
            java.util.List<org.bytedeco.javacpp.tools.Info> r0 = r0.infoList
            return r0
    }
}
