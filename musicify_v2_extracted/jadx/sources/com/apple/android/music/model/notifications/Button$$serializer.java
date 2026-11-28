package com.apple.android.music.model.notifications;

import com.apple.android.music.figarometrics.events.Event;
import ek.b;
import ek.d;
import fk.C;
import fk.C4958b0;
import fk.C4960c0;
import fk.o0;
import gk.n;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p020ai.InterfaceC2824d;
import p044bk.c;
import p044bk.k;
import p066ck.a;
import p088dk.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/apple/android/music/model/notifications/Button.$serializer", "Lfk/C;", "Lcom/apple/android/music/model/notifications/Button;", "<init>", "()V", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Lcom/apple/android/music/model/notifications/Button;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Lcom/apple/android/music/model/notifications/Button;", "", "Lbk/c;", "childSerializers", "()[Lbk/c;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "SV_DataModel_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@InterfaceC2824d
public /* synthetic */ class Button$$serializer implements C<Button> {
    public static final Button$$serializer INSTANCE;
    private static final e descriptor;

    static {
        Button$$serializer button$$serializer = new Button$$serializer();
        INSTANCE = button$$serializer;
        C4958b0 c4958b0 = new C4958b0("com.apple.android.music.model.notifications.Button", button$$serializer, 10);
        c4958b0.j("type", true);
        c4958b0.j("clientActionDeepLink", true);
        c4958b0.j("metrics", true);
        c4958b0.j("title", true);
        c4958b0.j("serverAction", true);
        c4958b0.j("actionType", true);
        c4958b0.j("targetType", true);
        c4958b0.j(Event.EVENT_TYPE, true);
        c4958b0.j(Event.EVENT_VERSION, true);
        c4958b0.j("targetId", true);
        descriptor = c4958b0;
    }

    private Button$$serializer() {
    }

    @Override // fk.C
    public final c<?>[] childSerializers() {
        c<?> cVarB = a.b(Button.$childSerializers[0]);
        o0 o0Var = o0.f58340a;
        return new c[]{cVarB, a.b(o0Var), a.b(n.f58932a), a.b(o0Var), a.b(ServerAction$$serializer.INSTANCE), a.b(o0Var), a.b(o0Var), a.b(o0Var), a.b(o0Var), a.b(o0Var)};
    }

    @Override // p044bk.b
    public final Button deserialize(ek.c decoder) {
        c[] cVarArr;
        l.g(decoder, "decoder");
        e eVar = descriptor;
        ek.a aVarE = decoder.e(eVar);
        c[] cVarArr2 = Button.$childSerializers;
        String str = null;
        String str2 = null;
        Button.NotificationClicksTypes notificationClicksTypes = null;
        String str3 = null;
        gk.l lVar = null;
        String str4 = null;
        ServerAction serverAction = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        int i10 = 0;
        boolean z10 = true;
        while (z10) {
            int iV0 = aVarE.v0(eVar);
            switch (iV0) {
                case -1:
                    z10 = false;
                    continue;
                case 0:
                    cVarArr = cVarArr2;
                    notificationClicksTypes = (Button.NotificationClicksTypes) aVarE.z0(eVar, 0, cVarArr[0], notificationClicksTypes);
                    i10 |= 1;
                    break;
                case 1:
                    cVarArr = cVarArr2;
                    str3 = (String) aVarE.z0(eVar, 1, o0.f58340a, str3);
                    i10 |= 2;
                    break;
                case 2:
                    cVarArr = cVarArr2;
                    lVar = (gk.l) aVarE.z0(eVar, 2, n.f58932a, lVar);
                    i10 |= 4;
                    break;
                case 3:
                    cVarArr = cVarArr2;
                    str4 = (String) aVarE.z0(eVar, 3, o0.f58340a, str4);
                    i10 |= 8;
                    break;
                case 4:
                    cVarArr = cVarArr2;
                    serverAction = (ServerAction) aVarE.z0(eVar, 4, ServerAction$$serializer.INSTANCE, serverAction);
                    i10 |= 16;
                    break;
                case 5:
                    cVarArr = cVarArr2;
                    str5 = (String) aVarE.z0(eVar, 5, o0.f58340a, str5);
                    i10 |= 32;
                    break;
                case 6:
                    cVarArr = cVarArr2;
                    str6 = (String) aVarE.z0(eVar, 6, o0.f58340a, str6);
                    i10 |= 64;
                    break;
                case 7:
                    cVarArr = cVarArr2;
                    str7 = (String) aVarE.z0(eVar, 7, o0.f58340a, str7);
                    i10 |= 128;
                    break;
                case 8:
                    cVarArr = cVarArr2;
                    str = (String) aVarE.z0(eVar, 8, o0.f58340a, str);
                    i10 |= 256;
                    break;
                case 9:
                    cVarArr = cVarArr2;
                    str2 = (String) aVarE.z0(eVar, 9, o0.f58340a, str2);
                    i10 |= 512;
                    break;
                default:
                    throw new k(iV0);
            }
            cVarArr2 = cVarArr;
        }
        aVarE.c(eVar);
        return new Button(i10, notificationClicksTypes, str3, lVar, str4, serverAction, str5, str6, str7, str, str2, null);
    }

    @Override // p044bk.j, p044bk.b
    public final e getDescriptor() {
        return descriptor;
    }

    @Override // p044bk.j
    public final void serialize(d encoder, Button value) {
        l.g(encoder, "encoder");
        l.g(value, "value");
        e eVar = descriptor;
        b bVarMo562e = encoder.mo562e(eVar);
        Button.write$Self$SV_DataModel_release(value, bVarMo562e, eVar);
        bVarMo562e.c(eVar);
    }

    @Override // fk.C
    public /* bridge */ /* synthetic */ c[] typeParametersSerializers() {
        return C4960c0.f58308a;
    }
}
