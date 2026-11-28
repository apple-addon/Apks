package com.apple.android.music.mediaapi.models.anthem;

import K6.b;
import ek.d;
import fk.C;
import fk.C4958b0;
import fk.C4960c0;
import fk.k0;
import fk.o0;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p020ai.InterfaceC2824d;
import p044bk.c;
import p044bk.k;
import p066ck.a;
import p088dk.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/apple/android/music/mediaapi/models/anthem/Revision.$serializer", "Lfk/C;", "Lcom/apple/android/music/mediaapi/models/anthem/Revision;", "<init>", "()V", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Lcom/apple/android/music/mediaapi/models/anthem/Revision;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Lcom/apple/android/music/mediaapi/models/anthem/Revision;", "", "Lbk/c;", "childSerializers", "()[Lbk/c;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@InterfaceC2824d
public /* synthetic */ class Revision$$serializer implements C<Revision> {
    public static final Revision$$serializer INSTANCE;
    private static final e descriptor;

    static {
        Revision$$serializer revision$$serializer = new Revision$$serializer();
        INSTANCE = revision$$serializer;
        C4958b0 c4958b0 = new C4958b0("com.apple.android.music.mediaapi.models.anthem.Revision", revision$$serializer, 7);
        c4958b0.j("id", false);
        c4958b0.j("operations", false);
        c4958b0.j("rationale", true);
        c4958b0.j("suggestedEdits", true);
        c4958b0.j("playlistName", true);
        c4958b0.j("query", true);
        c4958b0.j("safetyMessage", true);
        descriptor = c4958b0;
    }

    private Revision$$serializer() {
    }

    @Override // fk.C
    public final c<?>[] childSerializers() {
        c<?>[] cVarArr = Revision.$childSerializers;
        o0 o0Var = o0.f58340a;
        return new c[]{o0Var, cVarArr[1], a.b(o0Var), a.b(cVarArr[3]), a.b(o0Var), a.b(o0Var), a.b(cVarArr[6])};
    }

    @Override // p044bk.b
    public final Revision deserialize(ek.c decoder) {
        l.g(decoder, "decoder");
        e eVar = descriptor;
        ek.a aVarE = decoder.e(eVar);
        c[] cVarArr = Revision.$childSerializers;
        int i10 = 0;
        String strM = null;
        ArrayList arrayList = null;
        String str = null;
        ArrayList arrayList2 = null;
        String str2 = null;
        String str3 = null;
        b bVar = null;
        boolean z10 = true;
        while (z10) {
            int iV0 = aVarE.v0(eVar);
            switch (iV0) {
                case -1:
                    z10 = false;
                    break;
                case 0:
                    strM = aVarE.M(eVar, 0);
                    i10 |= 1;
                    break;
                case 1:
                    arrayList = (ArrayList) aVarE.i0(eVar, 1, cVarArr[1], arrayList);
                    i10 |= 2;
                    break;
                case 2:
                    str = (String) aVarE.z0(eVar, 2, o0.f58340a, str);
                    i10 |= 4;
                    break;
                case 3:
                    arrayList2 = (ArrayList) aVarE.z0(eVar, 3, cVarArr[3], arrayList2);
                    i10 |= 8;
                    break;
                case 4:
                    str2 = (String) aVarE.z0(eVar, 4, o0.f58340a, str2);
                    i10 |= 16;
                    break;
                case 5:
                    str3 = (String) aVarE.z0(eVar, 5, o0.f58340a, str3);
                    i10 |= 32;
                    break;
                case 6:
                    bVar = (b) aVarE.z0(eVar, 6, cVarArr[6], bVar);
                    i10 |= 64;
                    break;
                default:
                    throw new k(iV0);
            }
        }
        aVarE.c(eVar);
        return new Revision(i10, strM, arrayList, str, arrayList2, str2, str3, bVar, (k0) null);
    }

    @Override // p044bk.j, p044bk.b
    public final e getDescriptor() {
        return descriptor;
    }

    @Override // p044bk.j
    public final void serialize(d encoder, Revision value) {
        l.g(encoder, "encoder");
        l.g(value, "value");
        e eVar = descriptor;
        ek.b bVarMo562e = encoder.mo562e(eVar);
        Revision.write$Self$SV_MediaApi_release(value, bVarMo562e, eVar);
        bVarMo562e.c(eVar);
    }

    @Override // fk.C
    public /* bridge */ /* synthetic */ c[] typeParametersSerializers() {
        return C4960c0.f58308a;
    }
}
