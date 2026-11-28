package com.apple.android.music.commerce.model;

import bi.C10083v;
import com.apple.android.music.storeapi.modelprivate.Response;
import dk.C18180h;
import dk.InterfaceC18177e;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p089E1.C0953M;
import p424U5.C6620D;
import p569bk.C10097i;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;
import p627ek.InterfaceC18340c;
import p627ek.InterfaceC18341d;
import p660gk.AbstractC18808c;
import p660gk.AbstractC18817l;
import p660gk.C18812g;
import p660gk.C18818m;
import p660gk.C18824s;
import p660gk.C18830y;
import p660gk.C18831z;
import p660gk.InterfaceC18816k;
import p660gk.InterfaceC18821p;
import p883tb.C23313f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\n\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0002\u0019\u001aB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0007\"\u0004\b\u0018\u0010\t¨\u0006\u001b"}, m26487d2 = {"Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse;", "Lcom/apple/android/music/commerce/model/CommerceBaseResponse;", "<init>", "()V", "buyParams", "", "getBuyParams", "()Ljava/lang/String;", "setBuyParams", "(Ljava/lang/String;)V", "redeemActionType", "Lcom/apple/android/music/commerce/model/RedeemActionType;", "getRedeemActionType", "()Lcom/apple/android/music/commerce/model/RedeemActionType;", "setRedeemActionType", "(Lcom/apple/android/music/commerce/model/RedeemActionType;)V", "hasError", "", "getHasError", "()Z", "setHasError", "(Z)V", "code", "getCode", "setCode", "RedeemCodeDetailsResponseSerializer", "Companion", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h(with = RedeemCodeDetailsResponseSerializer.class)
public final class RedeemCodeDetailsResponse extends CommerceBaseResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final AbstractC18808c json = C18824s.m25077a(new C6620D(1));
    private String buyParams;
    private String code;
    private boolean hasError;
    private RedeemActionType redeemActionType = RedeemActionType.REDEEM_CODE_SRV;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\t¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m26487d2 = {"Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse$Companion;", "", "<init>", "()V", "Ltb/f;", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse;", "toRedeemCodeDetailsResponse", "(Ltb/f;)Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse;", "Lbk/c;", "serializer", "()Lbk/c;", "Lgk/c;", "json", "Lgk/c;", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final InterfaceC10091c<RedeemCodeDetailsResponse> serializer() {
            return RedeemCodeDetailsResponseSerializer.INSTANCE;
        }

        public final RedeemCodeDetailsResponse toRedeemCodeDetailsResponse(C23313f<? extends Response> c23313f) {
            C19981l.m26525g(c23313f, "<this>");
            AbstractC18808c abstractC18808c = RedeemCodeDetailsResponse.json;
            String strBodyAsString = c23313f.f77956b.bodyAsString();
            abstractC18808c.getClass();
            return (RedeemCodeDetailsResponse) abstractC18808c.m25051b(RedeemCodeDetailsResponse.INSTANCE.serializer(), strBodyAsString);
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0015\u001a\u00020\u00148\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m26487d2 = {"Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse$RedeemCodeDetailsResponseSerializer;", "Lbk/c;", "Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse;", "<init>", "()V", "", "actionLowercase", "Lcom/apple/android/music/commerce/model/RedeemActionType;", "parseRedeemActionType", "(Ljava/lang/String;)Lcom/apple/android/music/commerce/model/RedeemActionType;", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse;", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse;)V", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class RedeemCodeDetailsResponseSerializer implements InterfaceC10091c<RedeemCodeDetailsResponse> {
        public static final RedeemCodeDetailsResponseSerializer INSTANCE = new RedeemCodeDetailsResponseSerializer();
        private static final InterfaceC18177e descriptor = C18180h.m24205b("RedeemCodeDetailsResponse", new InterfaceC18177e[0]);

        private RedeemCodeDetailsResponseSerializer() {
        }

        private final RedeemActionType parseRedeemActionType(String actionLowercase) {
            if (C19981l.m26521c(actionLowercase, "buyproduct")) {
                return RedeemActionType.BUY_PRODUCT;
            }
            if (C19981l.m26521c(actionLowercase, "redeemcodesrv")) {
                return RedeemActionType.REDEEM_CODE_SRV;
            }
            return actionLowercase == null ? RedeemActionType.REDEEM_CODE_SRV : RedeemActionType.REDEEM_CODE_SRV;
        }

        @Override // p569bk.InterfaceC10098j, p569bk.InterfaceC10090b
        public InterfaceC18177e getDescriptor() {
            return descriptor;
        }

        @Override // p569bk.InterfaceC10090b
        public RedeemCodeDetailsResponse deserialize(InterfaceC18340c decoder) {
            String lowerCase;
            AbstractC18817l abstractC18817l;
            AbstractC18817l abstractC18817l2;
            AbstractC18817l abstractC18817l3;
            AbstractC18817l abstractC18817l4;
            C19981l.m26525g(decoder, "decoder");
            String strMo25048d = null;
            InterfaceC18816k interfaceC18816k = decoder instanceof InterfaceC18816k ? (InterfaceC18816k) decoder : null;
            if (interfaceC18816k == null) {
                throw new C10097i("Expected JSON decoder");
            }
            RedeemActionType redeemActionType = RedeemActionType.REDEEM_CODE_SRV;
            AbstractC18817l abstractC18817lMo25057A = interfaceC18816k.mo25057A();
            if (!(abstractC18817lMo25057A instanceof C18830y)) {
                throw new C10097i(" Expected string or object");
            }
            C18830y c18830yM25069k = C18818m.m25069k(abstractC18817lMo25057A);
            AbstractC18817l abstractC18817l5 = (AbstractC18817l) c18830yM25069k.get("hasError");
            boolean z10 = false;
            if (abstractC18817l5 != null && !C18818m.m25063e(C18818m.m25070l(abstractC18817l5))) {
                z10 = true;
            }
            boolean z11 = !z10;
            AbstractC18817l abstractC18817l6 = (AbstractC18817l) c18830yM25069k.get("redeemableOptions");
            AbstractC18817l abstractC18817l7 = abstractC18817l6 != null ? (AbstractC18817l) C10083v.m14448d0(C18818m.m25068j(abstractC18817l6)) : null;
            String strMo25048d2 = (abstractC18817l7 == null || (abstractC18817l4 = (AbstractC18817l) C18818m.m25069k(abstractC18817l7).get("redeemActionType")) == null) ? null : C18818m.m25070l(abstractC18817l4).mo25048d();
            AbstractC18817l abstractC18817l8 = abstractC18817l7 != null ? (AbstractC18817l) C18818m.m25069k(abstractC18817l7).get("codeMetadata") : null;
            if (strMo25048d2 != null) {
                lowerCase = strMo25048d2.toLowerCase(Locale.ROOT);
                C19981l.m26524f(lowerCase, "toLowerCase(...)");
            } else {
                lowerCase = null;
            }
            RedeemActionType redeemActionType2 = parseRedeemActionType(lowerCase);
            String strMo25048d3 = (abstractC18817l8 == null || (abstractC18817l2 = (AbstractC18817l) C18818m.m25069k(abstractC18817l8).get("salableDetails")) == null || (abstractC18817l3 = (AbstractC18817l) C18818m.m25069k(abstractC18817l2).get("buyParams")) == null) ? null : C18818m.m25070l(abstractC18817l3).mo25048d();
            if (abstractC18817l8 != null && (abstractC18817l = (AbstractC18817l) C18818m.m25069k(abstractC18817l8).get("code")) != null) {
                strMo25048d = C18818m.m25070l(abstractC18817l).mo25048d();
            }
            RedeemCodeDetailsResponse redeemCodeDetailsResponse = new RedeemCodeDetailsResponse();
            redeemCodeDetailsResponse.setBuyParams(strMo25048d3);
            redeemCodeDetailsResponse.setRedeemActionType(redeemActionType2);
            redeemCodeDetailsResponse.setHasError(z11);
            redeemCodeDetailsResponse.setCode(strMo25048d);
            return redeemCodeDetailsResponse;
        }

        @Override // p569bk.InterfaceC10098j
        public void serialize(InterfaceC18341d encoder, RedeemCodeDetailsResponse value) {
            C19981l.m26525g(encoder, "encoder");
            C19981l.m26525g(value, "value");
            InterfaceC18821p interfaceC18821p = encoder instanceof InterfaceC18821p ? (InterfaceC18821p) encoder : null;
            if (interfaceC18821p == null) {
                throw new C10097i("This serializer can only be used with JSON");
            }
            C18831z c18831z = new C18831z();
            C0953M.m1676q(c18831z, "buyParams", value.getBuyParams());
            C0953M.m1676q(c18831z, "redeemActionType", value.getRedeemActionType().name());
            C0953M.m1675p(c18831z, "hasError", Boolean.valueOf(value.getHasError()));
            C0953M.m1676q(c18831z, "code", value.getCode());
            interfaceC18821p.mo25075E(c18831z.m25079a());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit json$lambda$0(C18812g Json) {
        C19981l.m26525g(Json, "$this$Json");
        Json.f60472c = true;
        return Unit.f64582a;
    }

    public final String getBuyParams() {
        return this.buyParams;
    }

    public final String getCode() {
        return this.code;
    }

    public final boolean getHasError() {
        return this.hasError;
    }

    public final RedeemActionType getRedeemActionType() {
        return this.redeemActionType;
    }

    public final void setBuyParams(String str) {
        this.buyParams = str;
    }

    public final void setCode(String str) {
        this.code = str;
    }

    public final void setHasError(boolean z10) {
        this.hasError = z10;
    }

    public final void setRedeemActionType(RedeemActionType redeemActionType) {
        C19981l.m26525g(redeemActionType, "<set-?>");
        this.redeemActionType = redeemActionType;
    }
}
