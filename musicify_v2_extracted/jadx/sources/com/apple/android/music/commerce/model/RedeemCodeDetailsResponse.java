package com.apple.android.music.commerce.model;

import E1.M;
import U5.D;
import com.apple.android.music.storeapi.modelprivate.Response;
import ek.d;
import gk.AbstractC5005c;
import gk.g;
import gk.k;
import gk.m;
import gk.p;
import gk.s;
import gk.y;
import gk.z;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C5263g;
import kotlin.jvm.internal.l;
import p042bi.v;
import p044bk.c;
import p044bk.h;
import p044bk.i;
import p088dk.e;
import p400tb.f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\n\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0002\u0019\u001aB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0007\"\u0004\b\u0018\u0010\t¨\u0006\u001b"}, d2 = {"Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse;", "Lcom/apple/android/music/commerce/model/CommerceBaseResponse;", "<init>", "()V", "buyParams", "", "getBuyParams", "()Ljava/lang/String;", "setBuyParams", "(Ljava/lang/String;)V", "redeemActionType", "Lcom/apple/android/music/commerce/model/RedeemActionType;", "getRedeemActionType", "()Lcom/apple/android/music/commerce/model/RedeemActionType;", "setRedeemActionType", "(Lcom/apple/android/music/commerce/model/RedeemActionType;)V", "hasError", "", "getHasError", "()Z", "setHasError", "(Z)V", "code", "getCode", "setCode", "RedeemCodeDetailsResponseSerializer", "Companion", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@h(with = RedeemCodeDetailsResponseSerializer.class)
public final class RedeemCodeDetailsResponse extends CommerceBaseResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final AbstractC5005c json = s.a(new D(1));
    private String buyParams;
    private String code;
    private boolean hasError;
    private RedeemActionType redeemActionType = RedeemActionType.REDEEM_CODE_SRV;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\t¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse$Companion;", "", "<init>", "()V", "Ltb/f;", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse;", "toRedeemCodeDetailsResponse", "(Ltb/f;)Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse;", "Lbk/c;", "serializer", "()Lbk/c;", "Lgk/c;", "json", "Lgk/c;", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C5263g c5263g) {
            this();
        }

        public final c<RedeemCodeDetailsResponse> serializer() {
            return RedeemCodeDetailsResponseSerializer.INSTANCE;
        }

        public final RedeemCodeDetailsResponse toRedeemCodeDetailsResponse(f<? extends Response> fVar) {
            l.g(fVar, "<this>");
            AbstractC5005c abstractC5005c = RedeemCodeDetailsResponse.json;
            String strBodyAsString = fVar.f76211b.bodyAsString();
            abstractC5005c.getClass();
            return (RedeemCodeDetailsResponse) abstractC5005c.b(RedeemCodeDetailsResponse.INSTANCE.serializer(), strBodyAsString);
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0015\u001a\u00020\u00148\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse$RedeemCodeDetailsResponseSerializer;", "Lbk/c;", "Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse;", "<init>", "()V", "", "actionLowercase", "Lcom/apple/android/music/commerce/model/RedeemActionType;", "parseRedeemActionType", "(Ljava/lang/String;)Lcom/apple/android/music/commerce/model/RedeemActionType;", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse;", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse;)V", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class RedeemCodeDetailsResponseSerializer implements c<RedeemCodeDetailsResponse> {
        public static final RedeemCodeDetailsResponseSerializer INSTANCE = new RedeemCodeDetailsResponseSerializer();
        private static final e descriptor = p088dk.h.b("RedeemCodeDetailsResponse", new e[0]);

        private RedeemCodeDetailsResponseSerializer() {
        }

        private final RedeemActionType parseRedeemActionType(String actionLowercase) {
            if (l.c(actionLowercase, "buyproduct")) {
                return RedeemActionType.BUY_PRODUCT;
            }
            if (l.c(actionLowercase, "redeemcodesrv")) {
                return RedeemActionType.REDEEM_CODE_SRV;
            }
            return actionLowercase == null ? RedeemActionType.REDEEM_CODE_SRV : RedeemActionType.REDEEM_CODE_SRV;
        }

        @Override // p044bk.j, p044bk.b
        public e getDescriptor() {
            return descriptor;
        }

        @Override // p044bk.b
        public RedeemCodeDetailsResponse deserialize(ek.c decoder) {
            String lowerCase;
            gk.l lVar;
            gk.l lVar2;
            gk.l lVar3;
            gk.l lVar4;
            l.g(decoder, "decoder");
            String strD = null;
            k kVar = decoder instanceof k ? (k) decoder : null;
            if (kVar == null) {
                throw new i("Expected JSON decoder");
            }
            RedeemActionType redeemActionType = RedeemActionType.REDEEM_CODE_SRV;
            gk.l lVarA = kVar.A();
            if (!(lVarA instanceof y)) {
                throw new i(" Expected string or object");
            }
            y yVarK = m.k(lVarA);
            gk.l lVar5 = (gk.l) yVarK.get("hasError");
            boolean z10 = false;
            if (lVar5 != null && !m.e(m.l(lVar5))) {
                z10 = true;
            }
            boolean z11 = !z10;
            gk.l lVar6 = (gk.l) yVarK.get("redeemableOptions");
            gk.l lVar7 = lVar6 != null ? (gk.l) v.d0(m.j(lVar6)) : null;
            String strD2 = (lVar7 == null || (lVar4 = (gk.l) m.k(lVar7).get("redeemActionType")) == null) ? null : m.l(lVar4).d();
            gk.l lVar8 = lVar7 != null ? (gk.l) m.k(lVar7).get("codeMetadata") : null;
            if (strD2 != null) {
                lowerCase = strD2.toLowerCase(Locale.ROOT);
                l.f(lowerCase, "toLowerCase(...)");
            } else {
                lowerCase = null;
            }
            RedeemActionType redeemActionType2 = parseRedeemActionType(lowerCase);
            String strD3 = (lVar8 == null || (lVar2 = (gk.l) m.k(lVar8).get("salableDetails")) == null || (lVar3 = (gk.l) m.k(lVar2).get("buyParams")) == null) ? null : m.l(lVar3).d();
            if (lVar8 != null && (lVar = (gk.l) m.k(lVar8).get("code")) != null) {
                strD = m.l(lVar).d();
            }
            RedeemCodeDetailsResponse redeemCodeDetailsResponse = new RedeemCodeDetailsResponse();
            redeemCodeDetailsResponse.setBuyParams(strD3);
            redeemCodeDetailsResponse.setRedeemActionType(redeemActionType2);
            redeemCodeDetailsResponse.setHasError(z11);
            redeemCodeDetailsResponse.setCode(strD);
            return redeemCodeDetailsResponse;
        }

        @Override // p044bk.j
        public void serialize(d encoder, RedeemCodeDetailsResponse value) {
            l.g(encoder, "encoder");
            l.g(value, "value");
            p pVar = encoder instanceof p ? (p) encoder : null;
            if (pVar == null) {
                throw new i("This serializer can only be used with JSON");
            }
            z zVar = new z();
            M.q(zVar, "buyParams", value.getBuyParams());
            M.q(zVar, "redeemActionType", value.getRedeemActionType().name());
            M.p(zVar, "hasError", Boolean.valueOf(value.getHasError()));
            M.q(zVar, "code", value.getCode());
            pVar.E(zVar.a());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit json$lambda$0(g Json) {
        l.g(Json, "$this$Json");
        Json.f58912c = true;
        return Unit.f62964a;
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
        l.g(redeemActionType, "<set-?>");
        this.redeemActionType = redeemActionType;
    }
}
