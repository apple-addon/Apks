package com.google.android.exoplayer2.drm.appledrm;

import ek.b;
import ek.d;
import fk.C;
import fk.C4958b0;
import fk.C4960c0;
import fk.C4965h;
import fk.J;
import fk.S;
import fk.o0;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p020ai.InterfaceC2824d;
import p044bk.c;
import p044bk.k;
import p066ck.a;
import p088dk.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/google/android/exoplayer2/drm/appledrm/LicenseKeyData.$serializer", "Lfk/C;", "Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;", "<init>", "()V", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;", "", "Lbk/c;", "childSerializers", "()[Lbk/c;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "ExoPlayerCore_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@InterfaceC2824d
public /* synthetic */ class LicenseKeyData$$serializer implements C<LicenseKeyData> {
    public static final LicenseKeyData$$serializer INSTANCE;
    private static final e descriptor;

    static {
        LicenseKeyData$$serializer licenseKeyData$$serializer = new LicenseKeyData$$serializer();
        INSTANCE = licenseKeyData$$serializer;
        C4958b0 c4958b0 = new C4958b0("com.google.android.exoplayer2.drm.appledrm.LicenseKeyData", licenseKeyData$$serializer, 15);
        c4958b0.j("assetId", false);
        c4958b0.j("serverUrl", false);
        c4958b0.j("keyUri", false);
        c4958b0.j("key", false);
        c4958b0.j("keyServerProtocol", false);
        c4958b0.j("keyFormatVersion", false);
        c4958b0.j("certificateUrl", false);
        c4958b0.j("isOffline", false);
        c4958b0.j("renewAfterInSecs", false);
        c4958b0.j("creationTimeInMillis", false);
        c4958b0.j("expiryTimeInMillis", false);
        c4958b0.j("sourceReleasedTimeMillis", true);
        c4958b0.j("previousLicenseKeyData", true);
        c4958b0.j("MAX_LICENSE_DURATION_TO_RENEW_MILLIS", true);
        c4958b0.j("usedForRendering", true);
        descriptor = c4958b0;
    }

    private LicenseKeyData$$serializer() {
    }

    @Override // fk.C
    public final c<?>[] childSerializers() {
        c<?> cVarB = a.b(INSTANCE);
        o0 o0Var = o0.f58340a;
        C4965h c4965h = C4965h.f58317a;
        S s10 = S.f58280a;
        return new c[]{o0Var, o0Var, o0Var, o0Var, o0Var, o0Var, o0Var, c4965h, s10, s10, s10, s10, cVarB, J.f58272a, c4965h};
    }

    @Override // p044bk.b
    public final LicenseKeyData deserialize(ek.c decoder) {
        l.g(decoder, "decoder");
        e eVar = descriptor;
        ek.a aVarE = decoder.e(eVar);
        LicenseKeyData licenseKeyData = null;
        int i10 = 0;
        boolean zK = false;
        int iC = 0;
        boolean zK2 = false;
        String strM = null;
        String strM2 = null;
        String strM3 = null;
        String strM4 = null;
        String strM5 = null;
        String strM6 = null;
        String strM7 = null;
        long jC0 = 0;
        long jC1 = 0;
        long jC2 = 0;
        long jC3 = 0;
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
                    strM2 = aVarE.M(eVar, 1);
                    i10 |= 2;
                    break;
                case 2:
                    strM3 = aVarE.M(eVar, 2);
                    i10 |= 4;
                    break;
                case 3:
                    strM4 = aVarE.M(eVar, 3);
                    i10 |= 8;
                    break;
                case 4:
                    strM5 = aVarE.M(eVar, 4);
                    i10 |= 16;
                    break;
                case 5:
                    strM6 = aVarE.M(eVar, 5);
                    i10 |= 32;
                    break;
                case 6:
                    strM7 = aVarE.M(eVar, 6);
                    i10 |= 64;
                    break;
                case 7:
                    zK = aVarE.K(eVar, 7);
                    i10 |= 128;
                    break;
                case 8:
                    jC0 = aVarE.C0(eVar, 8);
                    i10 |= 256;
                    break;
                case 9:
                    jC1 = aVarE.C0(eVar, 9);
                    i10 |= 512;
                    break;
                case 10:
                    jC2 = aVarE.C0(eVar, 10);
                    i10 |= 1024;
                    break;
                case 11:
                    jC3 = aVarE.C0(eVar, 11);
                    i10 |= com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                    break;
                case 12:
                    licenseKeyData = (LicenseKeyData) aVarE.z0(eVar, 12, INSTANCE, licenseKeyData);
                    i10 |= 4096;
                    break;
                case 13:
                    iC = aVarE.C(eVar, 13);
                    i10 |= com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
                    break;
                case 14:
                    zK2 = aVarE.K(eVar, 14);
                    i10 |= com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                    break;
                default:
                    throw new k(iV0);
            }
        }
        aVarE.c(eVar);
        return new LicenseKeyData(i10, strM, strM2, strM3, strM4, strM5, strM6, strM7, zK, jC0, jC1, jC2, jC3, licenseKeyData, iC, zK2, null);
    }

    @Override // p044bk.j, p044bk.b
    public final e getDescriptor() {
        return descriptor;
    }

    @Override // p044bk.j
    public final void serialize(d encoder, LicenseKeyData value) {
        l.g(encoder, "encoder");
        l.g(value, "value");
        e eVar = descriptor;
        b bVarMo562e = encoder.mo562e(eVar);
        LicenseKeyData.write$Self$ExoPlayerCore_release(value, bVarMo562e, eVar);
        bVarMo562e.c(eVar);
    }

    @Override // fk.C
    public /* bridge */ /* synthetic */ c[] typeParametersSerializers() {
        return C4960c0.f58308a;
    }
}
