package com.apple.mediaservices.amskit.datastorage;

import kotlin.Metadata;
import kotlin.Unit;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a'\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0007"}, d2 = {"Lkotlin/Function1;", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapBuilder;", "", "block", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "buildAMSAnyMap", "(Loi/l;)Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "AMSKit_fullRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class AMSAnyMapBuilderKt {
    public static final AMSAnyMap buildAMSAnyMap(l<? super AMSAnyMapBuilder, Unit> block) {
        kotlin.jvm.internal.l.g(block, "block");
        AMSAnyMapBuilder aMSAnyMapBuilder = new AMSAnyMapBuilder();
        block.invoke(aMSAnyMapBuilder);
        return aMSAnyMapBuilder.getData();
    }
}
