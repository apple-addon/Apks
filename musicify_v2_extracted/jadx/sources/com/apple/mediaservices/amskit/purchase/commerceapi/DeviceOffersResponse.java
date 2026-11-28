package com.apple.mediaservices.amskit.purchase.commerceapi;

import Rb.C1878g;
import Rb.C1879h;
import ek.b;
import fk.C4962e;
import fk.i0;
import fk.k0;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.C5263g;
import kotlin.jvm.internal.G;
import p020ai.k;
import p020ai.l;
import p020ai.m;
import p044bk.c;
import p044bk.h;
import p088dk.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\b\u0001\u0018\u0000  2\u00020\u0001:\u0002! B\u0019\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006BY\b\u0010\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0005\u0010\u0013J'\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0001¢\u0006\u0004\b\u001a\u0010\u001bR\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006\""}, d2 = {"Lcom/apple/mediaservices/amskit/purchase/commerceapi/DeviceOffersResponse;", "Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse;", "", "Lcom/apple/mediaservices/amskit/purchase/commerceapi/DeviceOffer;", "offers", "<init>", "(Ljava/util/List;)V", "", "seen0", "responseCode", "", "Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceError;", "errors", "", "error", "Lcom/apple/mediaservices/amskit/purchase/commerceapi/ErrorDialog;", "dialog", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/Integer;[Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceError;Ljava/lang/String;Lcom/apple/mediaservices/amskit/purchase/commerceapi/ErrorDialog;Ljava/util/List;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$AMSKit_fullRelease", "(Lcom/apple/mediaservices/amskit/purchase/commerceapi/DeviceOffersResponse;Lek/b;Ldk/e;)V", "write$Self", "Ljava/util/List;", "getOffers", "()Ljava/util/List;", "Companion", "$serializer", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@h
public final class DeviceOffersResponse extends CommerceBaseResponse {
    private static final k<c<Object>>[] $childSerializers;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final List<DeviceOffer> offers;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/mediaservices/amskit/purchase/commerceapi/DeviceOffersResponse$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/mediaservices/amskit/purchase/commerceapi/DeviceOffersResponse;", "serializer", "()Lbk/c;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final c<DeviceOffersResponse> serializer() {
            return DeviceOffersResponse$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C5263g c5263g) {
            this();
        }
    }

    static {
        m mVar = m.PUBLICATION;
        $childSerializers = new k[]{null, l.a(mVar, new C1878g(5)), null, null, l.a(mVar, new C1879h(6))};
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DeviceOffersResponse() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final c _childSerializers$_anonymous_() {
        return new i0(G.f62970a.b(CommerceError.class), CommerceError$$serializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ c _childSerializers$_anonymous_$0() {
        return new C4962e(DeviceOffer$$serializer.INSTANCE);
    }

    public static final /* synthetic */ void write$Self$AMSKit_fullRelease(DeviceOffersResponse self, b output, e serialDesc) {
        CommerceBaseResponse.write$Self(self, output, serialDesc);
        k<c<Object>>[] kVarArr = $childSerializers;
        if (!output.u0(serialDesc) && self.offers == null) {
            return;
        }
        output.Z(serialDesc, 4, kVarArr[4].getValue(), self.offers);
    }

    public final List<DeviceOffer> getOffers() {
        return this.offers;
    }

    public /* synthetic */ DeviceOffersResponse(int i10, Integer num, CommerceError[] commerceErrorArr, String str, ErrorDialog errorDialog, List list, k0 k0Var) {
        super(i10, num, commerceErrorArr, str, errorDialog, k0Var);
        if ((i10 & 16) == 0) {
            this.offers = null;
        } else {
            this.offers = list;
        }
    }

    public DeviceOffersResponse(List<DeviceOffer> list) {
        super((Integer) null, (CommerceError[]) null, (String) null, (ErrorDialog) null, 15, (C5263g) null);
        this.offers = list;
    }

    public /* synthetic */ DeviceOffersResponse(List list, int i10, C5263g c5263g) {
        this((i10 & 1) != 0 ? null : list);
    }
}
