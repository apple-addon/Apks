package com.apple.mediaservices.amskit.bindings;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import org.bytedeco.javacpp.tools.Info;
import p803oi.InterfaceC21233l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\u000b\u001a\u00020\n2\u0012\u0010\t\u001a\n\u0012\u0006\b\u0001\u0012\u00020\b0\u0007\"\u00020\b¢\u0006\u0004\b\u000b\u0010\fR \u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\r8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;", "", "Lkotlin/Function1;", "", "cb", "<init>", "(Loi/l;)V", "", "", "cppNames", "Lorg/bytedeco/javacpp/tools/Info;", "Info", "([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;", "", "infoList", "Ljava/util/List;", "getInfoList$AMSKit_fullRelease", "()Ljava/util/List;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class CollectInfoMaps {
    private final List<Info> infoList;

    public CollectInfoMaps(InterfaceC21233l<? super CollectInfoMaps, Unit> cb2) {
        C19981l.m26525g(cb2, "cb");
        this.infoList = new ArrayList();
        cb2.invoke(this);
    }

    public final Info Info(String... cppNames) {
        C19981l.m26525g(cppNames, "cppNames");
        Info info = new Info((String[]) Arrays.copyOf(cppNames, cppNames.length));
        this.infoList.add(info);
        return info;
    }

    public final List<Info> getInfoList$AMSKit_fullRelease() {
        return this.infoList;
    }
}
