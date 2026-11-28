package com.apple.mediaservices.amsuikit;

import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import com.apple.mediaservices.amskit.metrics.MetricsProvider;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p660gk.C18831z;
import p803oi.InterfaceC21233l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0006\u0007R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005\u0082\u0001\u0002\b\t¨\u0006\n"}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/AMSUIMetricsEvent;", "", "payload", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "getPayload", "()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "Page", "Click", "Lcom/apple/mediaservices/amsuikit/AMSUIMetricsEvent$Click;", "Lcom/apple/mediaservices/amsuikit/AMSUIMetricsEvent$Page;", "AMSUIKit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public interface AMSUIMetricsEvent {

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B)\b\u0010\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0004\b\u0004\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\r¨\u0006\u001d"}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/AMSUIMetricsEvent$Click;", "Lcom/apple/mediaservices/amsuikit/AMSUIMetricsEvent;", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "payload", "<init>", "(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)V", "overlay", "Lkotlin/Function1;", "Lgk/z;", "", "builderAction", "(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Loi/l;)V", "component1", "()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "copy", "(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)Lcom/apple/mediaservices/amsuikit/AMSUIMetricsEvent$Click;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "getPayload", "AMSUIKit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final /* data */ class Click implements AMSUIMetricsEvent {
        public static final int $stable = 8;
        private final AMSAnyMap payload;

        public Click(AMSAnyMap payload) {
            C19981l.m26525g(payload, "payload");
            this.payload = payload;
        }

        public static /* synthetic */ Click copy$default(Click click, AMSAnyMap aMSAnyMap, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                aMSAnyMap = click.payload;
            }
            return click.copy(aMSAnyMap);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final AMSAnyMap getPayload() {
            return this.payload;
        }

        public final Click copy(AMSAnyMap payload) {
            C19981l.m26525g(payload, "payload");
            return new Click(payload);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Click) && C19981l.m26521c(this.payload, ((Click) other).payload);
        }

        @Override // com.apple.mediaservices.amsuikit.AMSUIMetricsEvent
        public AMSAnyMap getPayload() {
            return this.payload;
        }

        public int hashCode() {
            return this.payload.hashCode();
        }

        public String toString() {
            return "Click(payload=" + this.payload + ')';
        }

        public /* synthetic */ Click(AMSAnyMap aMSAnyMap, InterfaceC21233l interfaceC21233l, int i10, C19976g c19976g) {
            this((i10 & 1) != 0 ? null : aMSAnyMap, interfaceC21233l);
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Click(AMSAnyMap aMSAnyMap, InterfaceC21233l<? super C18831z, Unit> builderAction) {
            this(AMSUIMetricsEventKt.buildPayload(MetricsProvider.Event.INSTANCE.getTypeClick(), aMSAnyMap, builderAction));
            C19981l.m26525g(builderAction, "builderAction");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B)\b\u0010\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0004\b\u0004\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\r¨\u0006\u001d"}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/AMSUIMetricsEvent$Page;", "Lcom/apple/mediaservices/amsuikit/AMSUIMetricsEvent;", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "payload", "<init>", "(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)V", "overlay", "Lkotlin/Function1;", "Lgk/z;", "", "builderAction", "(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Loi/l;)V", "component1", "()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "copy", "(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)Lcom/apple/mediaservices/amsuikit/AMSUIMetricsEvent$Page;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "getPayload", "AMSUIKit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final /* data */ class Page implements AMSUIMetricsEvent {
        public static final int $stable = 8;
        private final AMSAnyMap payload;

        public Page(AMSAnyMap payload) {
            C19981l.m26525g(payload, "payload");
            this.payload = payload;
        }

        public static /* synthetic */ Page copy$default(Page page, AMSAnyMap aMSAnyMap, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                aMSAnyMap = page.payload;
            }
            return page.copy(aMSAnyMap);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final AMSAnyMap getPayload() {
            return this.payload;
        }

        public final Page copy(AMSAnyMap payload) {
            C19981l.m26525g(payload, "payload");
            return new Page(payload);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Page) && C19981l.m26521c(this.payload, ((Page) other).payload);
        }

        @Override // com.apple.mediaservices.amsuikit.AMSUIMetricsEvent
        public AMSAnyMap getPayload() {
            return this.payload;
        }

        public int hashCode() {
            return this.payload.hashCode();
        }

        public String toString() {
            return "Page(payload=" + this.payload + ')';
        }

        public /* synthetic */ Page(AMSAnyMap aMSAnyMap, InterfaceC21233l interfaceC21233l, int i10, C19976g c19976g) {
            this((i10 & 1) != 0 ? null : aMSAnyMap, interfaceC21233l);
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Page(AMSAnyMap aMSAnyMap, InterfaceC21233l<? super C18831z, Unit> builderAction) {
            this(AMSUIMetricsEventKt.buildPayload(MetricsProvider.Event.INSTANCE.getTypePage(), aMSAnyMap, builderAction));
            C19981l.m26525g(builderAction, "builderAction");
        }
    }

    AMSAnyMap getPayload();
}
