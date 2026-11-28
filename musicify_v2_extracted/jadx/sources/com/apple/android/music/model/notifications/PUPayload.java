package com.apple.android.music.model.notifications;

import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.util.MimeTypes;
import ek.b;
import fk.C4962e;
import fk.E;
import fk.k0;
import fk.o0;
import gk.l;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.C5263g;
import p044bk.c;
import p044bk.h;
import p088dk.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\b\u0007\u0018\u0000 -2\u00020\u0001:\u0002.-B\u0007¢\u0006\u0004\b\u0002\u0010\u0003B«\u0001\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011\u0012\u0014\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0018\u00010\u0014\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b\u0002\u0010\u001dJ'\u0010&\u001a\u00020#2\u0006\u0010\u001e\u001a\u00020\u00002\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!H\u0001¢\u0006\u0004\b$\u0010%J\r\u0010\u0019\u001a\u00020\u000f¢\u0006\u0004\b\u0019\u0010'R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010(R$\u0010\u001a\u001a\u0004\u0018\u00010\t8F@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,¨\u0006/"}, d2 = {"Lcom/apple/android/music/model/notifications/PUPayload;", "Lcom/apple/android/music/model/notifications/Payload;", "<init>", "()V", "", "seen0", "version", "Lcom/apple/android/music/model/notifications/Payload$NotificationType;", "category", "", "title", MimeTypes.BASE_TYPE_TEXT, "artworkUrl", "Lgk/l;", "notificationMetrics", "", "isExplicit", "", "Lcom/apple/android/music/model/notifications/Button;", "buttons", "Ljava/util/HashMap;", "additionalProperties", InappNotificationsDB.InappNotificationsEntry.COLUMN_NAME_EXPIRES_AT, "Lcom/apple/android/music/model/notifications/Payload$PayloadType;", "payloadType", "shouldInvokePriceChangeFlow", "priceChangeSkuId", "Lfk/k0;", "serializationConstructorMarker", "(IILcom/apple/android/music/model/notifications/Payload$NotificationType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lgk/l;ZLjava/util/List;Ljava/util/HashMap;Ljava/lang/String;Lcom/apple/android/music/model/notifications/Payload$PayloadType;Ljava/lang/String;Ljava/lang/String;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_DataModel_release", "(Lcom/apple/android/music/model/notifications/PUPayload;Lek/b;Ldk/e;)V", "write$Self", "()Z", "Ljava/lang/String;", "getPriceChangeSkuId", "()Ljava/lang/String;", "setPriceChangeSkuId", "(Ljava/lang/String;)V", "Companion", "$serializer", "SV_DataModel_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@h
public final class PUPayload extends Payload {
    private static final c<Object>[] $childSerializers;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private String priceChangeSkuId;
    private String shouldInvokePriceChangeFlow;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/model/notifications/PUPayload$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/model/notifications/PUPayload;", "serializer", "()Lbk/c;", "SV_DataModel_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final c<PUPayload> serializer() {
            return PUPayload$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C5263g c5263g) {
            this();
        }
    }

    static {
        c<Payload.NotificationType> cVarSerializer = Payload.NotificationType.INSTANCE.serializer();
        C4962e c4962e = new C4962e(Button$$serializer.INSTANCE);
        o0 o0Var = o0.f58340a;
        $childSerializers = new c[]{null, cVarSerializer, null, null, null, null, null, c4962e, new E(o0Var, o0Var), null, Payload.PayloadType.INSTANCE.serializer(), null, null};
    }

    public /* synthetic */ PUPayload(int i10, int i11, Payload.NotificationType notificationType, String str, String str2, String str3, l lVar, boolean z10, List list, HashMap map, String str4, Payload.PayloadType payloadType, String str5, String str6, k0 k0Var) {
        super(i10, i11, notificationType, str, str2, str3, lVar, z10, list, map, str4, payloadType, k0Var);
        if ((i10 & C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) == 0) {
            this.shouldInvokePriceChangeFlow = null;
        } else {
            this.shouldInvokePriceChangeFlow = str5;
        }
        if ((i10 & 4096) == 0) {
            this.priceChangeSkuId = null;
        } else {
            this.priceChangeSkuId = str6;
        }
    }

    public static final /* synthetic */ void write$Self$SV_DataModel_release(PUPayload self, b output, e serialDesc) {
        Payload.write$Self(self, output, serialDesc);
        if (output.u0(serialDesc) || self.shouldInvokePriceChangeFlow != null) {
            output.Z(serialDesc, 11, o0.f58340a, self.shouldInvokePriceChangeFlow);
        }
        if (!output.u0(serialDesc) && self.getPriceChangeSkuId() == null) {
            return;
        }
        output.Z(serialDesc, 12, o0.f58340a, self.getPriceChangeSkuId());
    }

    public final String getPriceChangeSkuId() {
        return this.priceChangeSkuId;
    }

    public final void setPriceChangeSkuId(String str) {
        this.priceChangeSkuId = str;
    }

    public final boolean shouldInvokePriceChangeFlow() {
        String str = this.shouldInvokePriceChangeFlow;
        if (str != null) {
            return Boolean.parseBoolean(str);
        }
        return false;
    }

    public PUPayload() {
        super(0, (Payload.NotificationType) null, (String) null, (String) null, (String) null, (l) null, false, (List) null, (HashMap) null, (String) null, (Payload.PayloadType) null, 2047, (C5263g) null);
    }
}
