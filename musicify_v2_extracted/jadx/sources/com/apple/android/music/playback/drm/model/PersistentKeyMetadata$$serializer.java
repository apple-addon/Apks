package com.apple.android.music.playback.drm.model;

import ek.b;
import ek.d;
import fk.C;
import fk.C4958b0;
import fk.C4960c0;
import fk.k0;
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
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/apple/android/music/playback/drm/model/PersistentKeyMetadata.$serializer", "Lfk/C;", "Lcom/apple/android/music/playback/drm/model/PersistentKeyMetadata;", "<init>", "()V", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Lcom/apple/android/music/playback/drm/model/PersistentKeyMetadata;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Lcom/apple/android/music/playback/drm/model/PersistentKeyMetadata;", "", "Lbk/c;", "childSerializers", "()[Lbk/c;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@InterfaceC2824d
public /* synthetic */ class PersistentKeyMetadata$$serializer implements C<PersistentKeyMetadata> {
    public static final PersistentKeyMetadata$$serializer INSTANCE;
    private static final e descriptor;

    static {
        PersistentKeyMetadata$$serializer persistentKeyMetadata$$serializer = new PersistentKeyMetadata$$serializer();
        INSTANCE = persistentKeyMetadata$$serializer;
        C4958b0 c4958b0 = new C4958b0("com.apple.android.music.playback.drm.model.PersistentKeyMetadata", persistentKeyMetadata$$serializer, 8);
        c4958b0.j("storeId", true);
        c4958b0.j("keyUri", true);
        c4958b0.j("keyFormat", true);
        c4958b0.j("keyFormatVersion", true);
        c4958b0.j("keyServerUri", true);
        c4958b0.j("keyCertUri", true);
        c4958b0.j("keyServerProtocolType", true);
        c4958b0.j("prefetchKeyUri", true);
        descriptor = c4958b0;
    }

    private PersistentKeyMetadata$$serializer() {
    }

    @Override // fk.C
    public final c<?>[] childSerializers() {
        o0 o0Var = o0.f58340a;
        return new c[]{a.b(o0Var), a.b(o0Var), a.b(o0Var), a.b(o0Var), a.b(o0Var), a.b(o0Var), a.b(o0Var), a.b(o0Var)};
    }

    @Override // p044bk.b
    public final PersistentKeyMetadata deserialize(ek.c decoder) {
        l.g(decoder, "decoder");
        e eVar = descriptor;
        ek.a aVarE = decoder.e(eVar);
        int i10 = 0;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        String str8 = null;
        boolean z10 = true;
        while (z10) {
            int iV0 = aVarE.v0(eVar);
            switch (iV0) {
                case -1:
                    z10 = false;
                    break;
                case 0:
                    str = (String) aVarE.z0(eVar, 0, o0.f58340a, str);
                    i10 |= 1;
                    break;
                case 1:
                    str2 = (String) aVarE.z0(eVar, 1, o0.f58340a, str2);
                    i10 |= 2;
                    break;
                case 2:
                    str3 = (String) aVarE.z0(eVar, 2, o0.f58340a, str3);
                    i10 |= 4;
                    break;
                case 3:
                    str4 = (String) aVarE.z0(eVar, 3, o0.f58340a, str4);
                    i10 |= 8;
                    break;
                case 4:
                    str5 = (String) aVarE.z0(eVar, 4, o0.f58340a, str5);
                    i10 |= 16;
                    break;
                case 5:
                    str6 = (String) aVarE.z0(eVar, 5, o0.f58340a, str6);
                    i10 |= 32;
                    break;
                case 6:
                    str7 = (String) aVarE.z0(eVar, 6, o0.f58340a, str7);
                    i10 |= 64;
                    break;
                case 7:
                    str8 = (String) aVarE.z0(eVar, 7, o0.f58340a, str8);
                    i10 |= 128;
                    break;
                default:
                    throw new k(iV0);
            }
        }
        aVarE.c(eVar);
        return new PersistentKeyMetadata(i10, str, str2, str3, str4, str5, str6, str7, str8, (k0) null);
    }

    @Override // p044bk.j, p044bk.b
    public final e getDescriptor() {
        return descriptor;
    }

    @Override // p044bk.j
    public final void serialize(d encoder, PersistentKeyMetadata value) {
        l.g(encoder, "encoder");
        l.g(value, "value");
        e eVar = descriptor;
        b bVarMo562e = encoder.mo562e(eVar);
        PersistentKeyMetadata.write$Self$SV_MediaPlayback_fuseRelease(value, bVarMo562e, eVar);
        bVarMo562e.c(eVar);
    }

    @Override // fk.C
    public /* bridge */ /* synthetic */ c[] typeParametersSerializers() {
        return C4960c0.f58308a;
    }
}
