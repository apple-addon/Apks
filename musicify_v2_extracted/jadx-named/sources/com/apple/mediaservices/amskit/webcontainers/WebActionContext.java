package com.apple.mediaservices.amskit.webcontainers;

import bi.AbstractC10053E;
import bi.C10077p;
import com.apple.mediaservices.amskit.AMSKit;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.bindings.LongVector;
import com.apple.mediaservices.amskit.bindings.webcontainers.AndroidWebAction;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p292Nj.InterfaceC4052G;
import p902ui.C23537h;
import p902ui.C23538i;
import p902ui.C23539j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B!\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0086@¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0007\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00180\u00178F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u001f\u001a\u00020\u001c8F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\"\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b \u0010!¨\u0006#"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/WebActionContext;", "", "Lcom/apple/mediaservices/amskit/bindings/webcontainers/AndroidWebAction;", "internal", "Lcom/apple/mediaservices/amskit/AMSKit;", "amsKit", "LNj/G;", "scope", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/webcontainers/AndroidWebAction;Lcom/apple/mediaservices/amskit/AMSKit;LNj/G;)V", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "", "getPresentingSceneIdentifier", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/apple/mediaservices/amskit/bindings/webcontainers/AndroidWebAction;", "getInternal$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/webcontainers/AndroidWebAction;", "Lcom/apple/mediaservices/amskit/AMSKit;", "getAmsKit$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/AMSKit;", "LNj/G;", "getScope$AMSKit_fullRelease", "()LNj/G;", "", "", "getAcceptedResponseVersions", "()Ljava/util/List;", "acceptedResponseVersions", "Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;", "getContext", "()Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;", "context", "getPresentingSceneBundleIdentifier", "()Ljava/lang/String;", "presentingSceneBundleIdentifier", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class WebActionContext {
    private final AMSKit amsKit;
    private final AndroidWebAction internal;
    private final InterfaceC4052G scope;

    public WebActionContext(AndroidWebAction internal, AMSKit amsKit, InterfaceC4052G scope) {
        C19981l.m26525g(internal, "internal");
        C19981l.m26525g(amsKit, "amsKit");
        C19981l.m26525g(scope, "scope");
        this.internal = internal;
        this.amsKit = amsKit;
        this.scope = scope;
    }

    public final List<Long> getAcceptedResponseVersions() {
        LongVector acceptedResponseVersions = this.internal.getAcceptedResponseVersions();
        C23538i c23538iM29867o = C23539j.m29867o(acceptedResponseVersions.size());
        ArrayList arrayList = new ArrayList(C10077p.m14397A(c23538iM29867o, 10));
        Iterator<Long> it = c23538iM29867o.iterator();
        while (((C23537h) it).f78745c) {
            arrayList.add(Long.valueOf(acceptedResponseVersions.get(((AbstractC10053E) it).mo14315a())));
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
    public final InterfaceC4052G getScope() {
        return this.scope;
    }
}
