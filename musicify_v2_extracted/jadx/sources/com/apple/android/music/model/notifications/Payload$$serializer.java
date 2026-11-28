package com.apple.android.music.model.notifications;

import com.google.android.exoplayer2.util.MimeTypes;
import ek.b;
import ek.d;
import fk.C;
import fk.C4958b0;
import fk.C4960c0;
import fk.C4965h;
import fk.J;
import fk.k0;
import fk.o0;
import gk.n;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p020ai.InterfaceC2824d;
import p044bk.c;
import p044bk.k;
import p066ck.a;
import p088dk.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/apple/android/music/model/notifications/Payload.$serializer", "Lfk/C;", "Lcom/apple/android/music/model/notifications/Payload;", "<init>", "()V", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Lcom/apple/android/music/model/notifications/Payload;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Lcom/apple/android/music/model/notifications/Payload;", "", "Lbk/c;", "childSerializers", "()[Lbk/c;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "SV_DataModel_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@InterfaceC2824d
public /* synthetic */ class Payload$$serializer implements C<Payload> {
    public static final Payload$$serializer INSTANCE;
    private static final e descriptor;

    static {
        Payload$$serializer payload$$serializer = new Payload$$serializer();
        INSTANCE = payload$$serializer;
        C4958b0 c4958b0 = new C4958b0("com.apple.android.music.model.notifications.Payload", payload$$serializer, 11);
        c4958b0.j("version", true);
        c4958b0.j("category", true);
        c4958b0.j("title", true);
        c4958b0.j(MimeTypes.BASE_TYPE_TEXT, true);
        c4958b0.j("artworkUrl", true);
        c4958b0.j("metrics", true);
        c4958b0.j("isExplicit", true);
        c4958b0.j("buttons", true);
        c4958b0.j("additionalProperties", true);
        c4958b0.j(InappNotificationsDB.InappNotificationsEntry.COLUMN_NAME_EXPIRES_AT, true);
        c4958b0.j("payloadType", true);
        descriptor = c4958b0;
    }

    private Payload$$serializer() {
    }

    @Override // fk.C
    public final c<?>[] childSerializers() {
        c[] cVarArr = Payload.$childSerializers;
        c<?> cVarB = a.b(cVarArr[1]);
        o0 o0Var = o0.f58340a;
        return new c[]{J.f58272a, cVarB, a.b(o0Var), a.b(o0Var), a.b(o0Var), a.b(n.f58932a), C4965h.f58317a, a.b(cVarArr[7]), a.b(cVarArr[8]), a.b(o0Var), a.b(cVarArr[10])};
    }

    @Override // p044bk.b
    public final Payload deserialize(ek.c decoder) {
        l.g(decoder, "decoder");
        e eVar = descriptor;
        ek.a aVarE = decoder.e(eVar);
        c[] cVarArr = Payload.$childSerializers;
        HashMap map = null;
        String str = null;
        Payload.PayloadType payloadType = null;
        Payload.NotificationType notificationType = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        gk.l lVar = null;
        List list = null;
        boolean z10 = true;
        int i10 = 0;
        int iC = 0;
        boolean zK = false;
        while (z10) {
            int iV0 = aVarE.v0(eVar);
            switch (iV0) {
                case -1:
                    z10 = false;
                    break;
                case 0:
                    iC = aVarE.C(eVar, 0);
                    i10 |= 1;
                    break;
                case 1:
                    notificationType = (Payload.NotificationType) aVarE.z0(eVar, 1, cVarArr[1], notificationType);
                    i10 |= 2;
                    break;
                case 2:
                    str2 = (String) aVarE.z0(eVar, 2, o0.f58340a, str2);
                    i10 |= 4;
                    break;
                case 3:
                    str3 = (String) aVarE.z0(eVar, 3, o0.f58340a, str3);
                    i10 |= 8;
                    break;
                case 4:
                    str4 = (String) aVarE.z0(eVar, 4, o0.f58340a, str4);
                    i10 |= 16;
                    break;
                case 5:
                    lVar = (gk.l) aVarE.z0(eVar, 5, n.f58932a, lVar);
                    i10 |= 32;
                    break;
                case 6:
                    zK = aVarE.K(eVar, 6);
                    i10 |= 64;
                    break;
                case 7:
                    list = (List) aVarE.z0(eVar, 7, cVarArr[7], list);
                    i10 |= 128;
                    break;
                case 8:
                    map = (HashMap) aVarE.z0(eVar, 8, cVarArr[8], map);
                    i10 |= 256;
                    break;
                case 9:
                    str = (String) aVarE.z0(eVar, 9, o0.f58340a, str);
                    i10 |= 512;
                    break;
                case 10:
                    payloadType = (Payload.PayloadType) aVarE.z0(eVar, 10, cVarArr[10], payloadType);
                    i10 |= 1024;
                    break;
                default:
                    throw new k(iV0);
            }
        }
        aVarE.c(eVar);
        return new Payload(i10, iC, notificationType, str2, str3, str4, lVar, zK, list, map, str, payloadType, (k0) null);
    }

    @Override // p044bk.j, p044bk.b
    public final e getDescriptor() {
        return descriptor;
    }

    @Override // p044bk.j
    public final void serialize(d encoder, Payload value) {
        l.g(encoder, "encoder");
        l.g(value, "value");
        e eVar = descriptor;
        b bVarMo562e = encoder.mo562e(eVar);
        Payload.write$Self(value, bVarMo562e, eVar);
        bVarMo562e.c(eVar);
    }

    @Override // fk.C
    public /* bridge */ /* synthetic */ c[] typeParametersSerializers() {
        return C4960c0.f58308a;
    }
}
