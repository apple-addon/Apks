package com.apple.android.music.pushnotifications;

import com.apple.android.music.model.notifications.Payload;
import fk.C;
import fk.C4958b0;
import fk.C4960c0;
import fk.J;
import fk.S;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p020ai.InterfaceC2824d;
import p044bk.k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/apple/android/music/pushnotifications/PendingDialog.$serializer", "Lfk/C;", "Lcom/apple/android/music/pushnotifications/PendingDialog;", "<init>", "()V", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Lcom/apple/android/music/pushnotifications/PendingDialog;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Lcom/apple/android/music/pushnotifications/PendingDialog;", "", "Lbk/c;", "childSerializers", "()[Lbk/c;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@InterfaceC2824d
public /* synthetic */ class PendingDialog$$serializer implements C<PendingDialog> {
    public static final int $stable;
    public static final PendingDialog$$serializer INSTANCE;
    private static final p088dk.e descriptor;

    static {
        PendingDialog$$serializer pendingDialog$$serializer = new PendingDialog$$serializer();
        INSTANCE = pendingDialog$$serializer;
        $stable = 8;
        C4958b0 c4958b0 = new C4958b0("com.apple.android.music.pushnotifications.PendingDialog", pendingDialog$$serializer, 3);
        c4958b0.j("pushType", true);
        c4958b0.j("payload", false);
        c4958b0.j("timestamp", true);
        descriptor = c4958b0;
    }

    private PendingDialog$$serializer() {
    }

    @Override // fk.C
    public final p044bk.c<?>[] childSerializers() {
        return new p044bk.c[]{J.f58272a, p066ck.a.b(PendingDialog.$childSerializers[1]), S.f58280a};
    }

    @Override // p044bk.b
    public final PendingDialog deserialize(ek.c decoder) {
        l.g(decoder, "decoder");
        p088dk.e eVar = descriptor;
        ek.a aVarE = decoder.e(eVar);
        p044bk.c[] cVarArr = PendingDialog.$childSerializers;
        int i10 = 0;
        int iC = 0;
        Payload payload = null;
        long jC0 = 0;
        boolean z10 = true;
        while (z10) {
            int iV0 = aVarE.v0(eVar);
            if (iV0 == -1) {
                z10 = false;
            } else if (iV0 == 0) {
                iC = aVarE.C(eVar, 0);
                i10 |= 1;
            } else if (iV0 == 1) {
                payload = (Payload) aVarE.z0(eVar, 1, cVarArr[1], payload);
                i10 |= 2;
            } else {
                if (iV0 != 2) {
                    throw new k(iV0);
                }
                jC0 = aVarE.C0(eVar, 2);
                i10 |= 4;
            }
        }
        aVarE.c(eVar);
        return new PendingDialog(i10, iC, payload, jC0, null);
    }

    @Override // p044bk.j, p044bk.b
    public final p088dk.e getDescriptor() {
        return descriptor;
    }

    @Override // p044bk.j
    public final void serialize(ek.d encoder, PendingDialog value) {
        l.g(encoder, "encoder");
        l.g(value, "value");
        p088dk.e eVar = descriptor;
        ek.b bVarMo562e = encoder.mo562e(eVar);
        PendingDialog.write$Self$app_fuseRelease(value, bVarMo562e, eVar);
        bVarMo562e.c(eVar);
    }

    @Override // fk.C
    public /* bridge */ /* synthetic */ p044bk.c[] typeParametersSerializers() {
        return C4960c0.f58308a;
    }
}
