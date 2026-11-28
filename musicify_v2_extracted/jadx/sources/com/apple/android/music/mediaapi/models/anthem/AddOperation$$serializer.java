package com.apple.android.music.mediaapi.models.anthem;

import ek.b;
import ek.d;
import fk.C;
import fk.C4958b0;
import fk.C4960c0;
import fk.J;
import fk.o0;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p020ai.InterfaceC2824d;
import p044bk.c;
import p044bk.k;
import p066ck.a;
import p088dk.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/apple/android/music/mediaapi/models/anthem/AddOperation.$serializer", "Lfk/C;", "Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;", "<init>", "()V", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;", "", "Lbk/c;", "childSerializers", "()[Lbk/c;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@InterfaceC2824d
public /* synthetic */ class AddOperation$$serializer implements C<AddOperation> {
    public static final AddOperation$$serializer INSTANCE;
    private static final e descriptor;

    static {
        AddOperation$$serializer addOperation$$serializer = new AddOperation$$serializer();
        INSTANCE = addOperation$$serializer;
        C4958b0 c4958b0 = new C4958b0("Add", addOperation$$serializer, 9);
        c4958b0.j("contentType", true);
        c4958b0.j("catalogId", false);
        c4958b0.j("cloudID", true);
        c4958b0.j("itemUUID", false);
        c4958b0.j("positionUUID", false);
        c4958b0.j("positionType", false);
        c4958b0.j("insertUUID", true);
        c4958b0.j("type", false);
        c4958b0.j("action", true);
        descriptor = c4958b0;
    }

    private AddOperation$$serializer() {
    }

    @Override // fk.C
    public final c<?>[] childSerializers() {
        J j10 = J.f58272a;
        c<?> cVarB = a.b(j10);
        o0 o0Var = o0.f58340a;
        return new c[]{cVarB, a.b(o0Var), a.b(o0Var), a.b(o0Var), a.b(o0Var), j10, a.b(o0Var), a.b(o0Var), j10};
    }

    @Override // p044bk.b
    public final AddOperation deserialize(ek.c decoder) {
        l.g(decoder, "decoder");
        e eVar = descriptor;
        ek.a aVarE = decoder.e(eVar);
        Integer num = null;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        int i10 = 0;
        int iC = 0;
        int iC2 = 0;
        boolean z10 = true;
        while (z10) {
            int iV0 = aVarE.v0(eVar);
            switch (iV0) {
                case -1:
                    z10 = false;
                    break;
                case 0:
                    num = (Integer) aVarE.z0(eVar, 0, J.f58272a, num);
                    i10 |= 1;
                    break;
                case 1:
                    str = (String) aVarE.z0(eVar, 1, o0.f58340a, str);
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
                    iC = aVarE.C(eVar, 5);
                    i10 |= 32;
                    break;
                case 6:
                    str5 = (String) aVarE.z0(eVar, 6, o0.f58340a, str5);
                    i10 |= 64;
                    break;
                case 7:
                    str6 = (String) aVarE.z0(eVar, 7, o0.f58340a, str6);
                    i10 |= 128;
                    break;
                case 8:
                    iC2 = aVarE.C(eVar, 8);
                    i10 |= 256;
                    break;
                default:
                    throw new k(iV0);
            }
        }
        aVarE.c(eVar);
        return new AddOperation(i10, num, str, str2, str3, str4, iC, str5, str6, iC2, null);
    }

    @Override // p044bk.j, p044bk.b
    public final e getDescriptor() {
        return descriptor;
    }

    @Override // p044bk.j
    public final void serialize(d encoder, AddOperation value) {
        l.g(encoder, "encoder");
        l.g(value, "value");
        e eVar = descriptor;
        b bVarMo562e = encoder.mo562e(eVar);
        AddOperation.write$Self$SV_MediaApi_release(value, bVarMo562e, eVar);
        bVarMo562e.c(eVar);
    }

    @Override // fk.C
    public /* bridge */ /* synthetic */ c[] typeParametersSerializers() {
        return C4960c0.f58308a;
    }
}
