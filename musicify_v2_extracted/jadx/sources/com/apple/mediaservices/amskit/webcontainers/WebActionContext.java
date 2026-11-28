package com.apple.mediaservices.amskit.webcontainers;

import Nj.G;
import com.apple.mediaservices.amskit.AMSKit;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.bindings.LongVector;
import com.apple.mediaservices.amskit.bindings.webcontainers.AndroidWebAction;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import p042bi.E;
import p042bi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B!\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0086@¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0007\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00180\u00178F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u001f\u001a\u00020\u001c8F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\"\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b \u0010!¨\u0006#"}, d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/WebActionContext;", "", "Lcom/apple/mediaservices/amskit/bindings/webcontainers/AndroidWebAction;", "internal", "Lcom/apple/mediaservices/amskit/AMSKit;", "amsKit", "LNj/G;", "scope", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/webcontainers/AndroidWebAction;Lcom/apple/mediaservices/amskit/AMSKit;LNj/G;)V", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "", "getPresentingSceneIdentifier", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/apple/mediaservices/amskit/bindings/webcontainers/AndroidWebAction;", "getInternal$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/webcontainers/AndroidWebAction;", "Lcom/apple/mediaservices/amskit/AMSKit;", "getAmsKit$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/AMSKit;", "LNj/G;", "getScope$AMSKit_fullRelease", "()LNj/G;", "", "", "getAcceptedResponseVersions", "()Ljava/util/List;", "acceptedResponseVersions", "Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;", "getContext", "()Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;", "context", "getPresentingSceneBundleIdentifier", "()Ljava/lang/String;", "presentingSceneBundleIdentifier", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WebActionContext {
    private final AMSKit amsKit;
    private final AndroidWebAction internal;
    private final G scope;

    public WebActionContext(AndroidWebAction internal, AMSKit amsKit, G scope) {
        kotlin.jvm.internal.l.g(internal, "internal");
        kotlin.jvm.internal.l.g(amsKit, "amsKit");
        kotlin.jvm.internal.l.g(scope, "scope");
        this.internal = internal;
        this.amsKit = amsKit;
        this.scope = scope;
    }

    public final List<Long> getAcceptedResponseVersions() {
        LongVector acceptedResponseVersions = this.internal.getAcceptedResponseVersions();
        p425ui.i iVarO = p425ui.j.o(acceptedResponseVersions.size());
        ArrayList arrayList = new ArrayList(p.A(iVarO, 10));
        Iterator<Long> it = iVarO.iterator();
        while (((p425ui.h) it).f76989c) {
            arrayList.add(Long.valueOf(acceptedResponseVersions.get(((E) it).a())));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: getAmsKit$AMSKit_fullRelease, reason: from getter */
    public final AMSKit getAmsKit() {
        return this.amsKit;
    }

    public final WebClientContext getContext() {
        return new WebClientContext(this.amsKit, this.scope, this.internal.getContext());
    }

    /* JADX INFO: renamed from: getInternal$AMSKit_fullRelease, reason: from getter */
    public final AndroidWebAction getInternal() {
        return this.internal;
    }

    public final String getPresentingSceneBundleIdentifier() {
        return this.internal.getPresentingSceneBundleIdentifier();
    }

    public final Object getPresentingSceneIdentifier(Continuation<? super Expected<String>> continuation) {
        return this.internal.getPresentingSceneIdentifier().await(this.internal, continuation);
    }

    /* JADX INFO: renamed from: getScope$AMSKit_fullRelease, reason: from getter */
    public final G getScope() {
        return this.scope;
    }
}
