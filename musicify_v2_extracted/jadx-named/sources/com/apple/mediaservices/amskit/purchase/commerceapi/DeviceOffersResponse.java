package com.apple.mediaservices.amskit.purchase.commerceapi;

import ai.C8535l;
import ai.EnumC8536m;
import ai.InterfaceC8534k;
import dk.InterfaceC18177e;
import fk.C18545e;
import fk.C18554i0;
import fk.C18558k0;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19976g;
import p368Rb.C5061g;
import p368Rb.C5062h;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;
import p627ek.InterfaceC18339b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\b\u0001\u0018\u0000  2\u00020\u0001:\u0002! B\u0019\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006BY\b\u0010\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0005\u0010\u0013J'\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0001¢\u0006\u0004\b\u001a\u0010\u001bR\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006\""}, m26487d2 = {"Lcom/apple/mediaservices/amskit/purchase/commerceapi/DeviceOffersResponse;", "Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse;", "", "Lcom/apple/mediaservices/amskit/purchase/commerceapi/DeviceOffer;", "offers", "<init>", "(Ljava/util/List;)V", "", "seen0", "responseCode", "", "Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceError;", "errors", "", "error", "Lcom/apple/mediaservices/amskit/purchase/commerceapi/ErrorDialog;", "dialog", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/Integer;[Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceError;Ljava/lang/String;Lcom/apple/mediaservices/amskit/purchase/commerceapi/ErrorDialog;Ljava/util/List;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$AMSKit_fullRelease", "(Lcom/apple/mediaservices/amskit/purchase/commerceapi/DeviceOffersResponse;Lek/b;Ldk/e;)V", "write$Self", "Ljava/util/List;", "getOffers", "()Ljava/util/List;", "Companion", "$serializer", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h
public final class DeviceOffersResponse extends CommerceBaseResponse {
    private static final InterfaceC8534k<InterfaceC10091c<Object>>[] $childSerializers;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final List<DeviceOffer> offers;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/purchase/commerceapi/DeviceOffersResponse$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/mediaservices/amskit/purchase/commerceapi/DeviceOffersResponse;", "serializer", "()Lbk/c;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC10091c<DeviceOffersResponse> serializer() {
            return DeviceOffersResponse$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }
    }

    static {
        EnumC8536m enumC8536m = EnumC8536m.PUBLICATION;
        $childSerializers = new InterfaceC8534k[]{null, C8535l.m11030a(enumC8536m, new C5061g(5)), null, null, C8535l.m11030a(enumC8536m, new C5062h(6))};
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DeviceOffersResponse() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC10091c _childSerializers$_anonymous_() {
        return new C18554i0(C19965G.f64588a.mo26494b(CommerceError.class), CommerceError$$serializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ InterfaceC10091c _childSerializers$_anonymous_$0() {
        return new C18545e(DeviceOffer$$serializer.INSTANCE);
    }

    public static final /* synthetic */ void write$Self$AMSKit_fullRelease(DeviceOffersResponse self, InterfaceC18339b output, InterfaceC18177e serialDesc) {
        CommerceBaseResponse.write$Self(self, output, serialDesc);
        InterfaceC8534k<InterfaceC10091c<Object>>[] interfaceC8534kArr = $childSerializers;
        if (!output.mo24452u0(serialDesc) && self.offers == null) {
            return;
        }
        output.mo3434Z(serialDesc, 4, interfaceC8534kArr[4].getValue(), self.offers);
    }

    public final List<DeviceOffer> getOffers() {
        return this.offers;
    }

    public /* synthetic */ DeviceOffersResponse(int i10, Integer num, CommerceError[] commerceErrorArr, String str, ErrorDialog errorDialog, List list, C18558k0 c18558k0) {
        super(i10, num, commerceErrorArr, str, errorDialog, c18558k0);
        if ((i10 & 16) == 0) {
            this.offers = null;
        } else {
            this.offers = list;
        }
    }

    public DeviceOffersResponse(List<DeviceOffer> list) {
        super((Integer) null, (CommerceError[]) null, (String) null, (ErrorDialog) null, 15, (C19976g) null);
        this.offers = list;
    }

    public /* synthetic */ DeviceOffersResponse(List list, int i10, C19976g c19976g) {
        this((i10 & 1) != 0 ? null : list);
    }
}
