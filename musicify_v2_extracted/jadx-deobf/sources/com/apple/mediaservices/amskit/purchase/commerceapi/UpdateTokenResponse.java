package com.apple.mediaservices.amskit.purchase.commerceapi;

import ai.C8535l;
import ai.EnumC8536m;
import ai.InterfaceC8534k;
import com.apple.android.music.figarometrics.events.Event;
import dk.InterfaceC18177e;
import fk.C18516E;
import fk.C18554i0;
import fk.C18558k0;
import fk.C18566o0;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19976g;
import p368Rb.C5063i;
import p368Rb.C5064j;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;
import p627ek.InterfaceC18339b;
import p660gk.AbstractC18817l;
import p660gk.C18819n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\b\u0001\u0018\u0000 '2\u00020\u0001:\u0002('BI\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012(\b\u0002\u0010\b\u001a\"\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u0007¢\u0006\u0004\b\t\u0010\nBs\b\u0010\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000b\u0012\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\t\u0010\u0016J'\u0010\u001f\u001a\u00020\u001c2\u0006\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0001¢\u0006\u0004\b\u001d\u0010\u001eR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\"R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010 \u001a\u0004\b#\u0010\"R7\u0010\b\u001a\"\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010$\u001a\u0004\b%\u0010&¨\u0006)"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/purchase/commerceapi/UpdateTokenResponse;", "Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse;", "", Event.EVENT_TYPE, "skuType", "Ljava/util/HashMap;", "Lgk/l;", "Lkotlin/collections/HashMap;", "metrics", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;)V", "", "seen0", "responseCode", "", "Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceError;", "errors", "error", "Lcom/apple/mediaservices/amskit/purchase/commerceapi/ErrorDialog;", "dialog", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/Integer;[Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceError;Ljava/lang/String;Lcom/apple/mediaservices/amskit/purchase/commerceapi/ErrorDialog;Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$AMSKit_fullRelease", "(Lcom/apple/mediaservices/amskit/purchase/commerceapi/UpdateTokenResponse;Lek/b;Ldk/e;)V", "write$Self", "Ljava/lang/String;", "getEventType", "()Ljava/lang/String;", "getSkuType", "Ljava/util/HashMap;", "getMetrics", "()Ljava/util/HashMap;", "Companion", "$serializer", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h
public final class UpdateTokenResponse extends CommerceBaseResponse {
    private static final InterfaceC8534k<InterfaceC10091c<Object>>[] $childSerializers;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String eventType;
    private final HashMap<String, AbstractC18817l> metrics;
    private final String skuType;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/purchase/commerceapi/UpdateTokenResponse$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/mediaservices/amskit/purchase/commerceapi/UpdateTokenResponse;", "serializer", "()Lbk/c;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC10091c<UpdateTokenResponse> serializer() {
            return UpdateTokenResponse$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }
    }

    static {
        EnumC8536m enumC8536m = EnumC8536m.PUBLICATION;
        $childSerializers = new InterfaceC8534k[]{null, C8535l.m11030a(enumC8536m, new C5063i(7)), null, null, null, null, C8535l.m11030a(enumC8536m, new C5064j(8))};
    }

    public UpdateTokenResponse() {
        this(null, null, null, 7, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC10091c _childSerializers$_anonymous_() {
        return new C18554i0(C19965G.f64588a.mo26494b(CommerceError.class), CommerceError$$serializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ InterfaceC10091c _childSerializers$_anonymous_$0() {
        return new C18516E(C18566o0.f59891a, C18819n.f60492a);
    }

    public static final /* synthetic */ void write$Self$AMSKit_fullRelease(UpdateTokenResponse self, InterfaceC18339b output, InterfaceC18177e serialDesc) {
        CommerceBaseResponse.write$Self(self, output, serialDesc);
        InterfaceC8534k<InterfaceC10091c<Object>>[] interfaceC8534kArr = $childSerializers;
        if (output.mo24452u0(serialDesc) || self.eventType != null) {
            output.mo3434Z(serialDesc, 4, C18566o0.f59891a, self.eventType);
        }
        if (output.mo24452u0(serialDesc) || self.skuType != null) {
            output.mo3434Z(serialDesc, 5, C18566o0.f59891a, self.skuType);
        }
        if (!output.mo24452u0(serialDesc) && self.metrics == null) {
            return;
        }
        output.mo3434Z(serialDesc, 6, interfaceC8534kArr[6].getValue(), self.metrics);
    }

    public final String getEventType() {
        return this.eventType;
    }

    public final HashMap<String, AbstractC18817l> getMetrics() {
        return this.metrics;
    }

    public final String getSkuType() {
        return this.skuType;
    }

    public /* synthetic */ UpdateTokenResponse(int i10, Integer num, CommerceError[] commerceErrorArr, String str, ErrorDialog errorDialog, String str2, String str3, HashMap map, C18558k0 c18558k0) {
        super(i10, num, commerceErrorArr, str, errorDialog, c18558k0);
        if ((i10 & 16) == 0) {
            this.eventType = null;
        } else {
            this.eventType = str2;
        }
        if ((i10 & 32) == 0) {
            this.skuType = null;
        } else {
            this.skuType = str3;
        }
        if ((i10 & 64) == 0) {
            this.metrics = null;
        } else {
            this.metrics = map;
        }
    }

    public /* synthetic */ UpdateTokenResponse(String str, String str2, HashMap map, int i10, C19976g c19976g) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : map);
    }

    public UpdateTokenResponse(String str, String str2, HashMap<String, AbstractC18817l> map) {
        super((Integer) null, (CommerceError[]) null, (String) null, (ErrorDialog) null, 15, (C19976g) null);
        this.eventType = str;
        this.skuType = str2;
        this.metrics = map;
    }
}
