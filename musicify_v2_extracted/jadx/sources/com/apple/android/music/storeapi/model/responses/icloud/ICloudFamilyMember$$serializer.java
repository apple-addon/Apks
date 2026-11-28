package com.apple.android.music.storeapi.model.responses.icloud;

import com.apple.mediaservices.amskit.accounts.AccountProperties;
import ek.b;
import ek.d;
import fk.C;
import fk.C4958b0;
import fk.C4960c0;
import fk.C4965h;
import fk.J;
import fk.S;
import fk.k0;
import fk.o0;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p020ai.InterfaceC2824d;
import p044bk.c;
import p044bk.k;
import p066ck.a;
import p088dk.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember.$serializer", "Lfk/C;", "Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;", "<init>", "()V", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;", "", "Lbk/c;", "childSerializers", "()[Lbk/c;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@InterfaceC2824d
public /* synthetic */ class ICloudFamilyMember$$serializer implements C<ICloudFamilyMember> {
    public static final ICloudFamilyMember$$serializer INSTANCE;
    private static final e descriptor;

    static {
        ICloudFamilyMember$$serializer iCloudFamilyMember$$serializer = new ICloudFamilyMember$$serializer();
        INSTANCE = iCloudFamilyMember$$serializer;
        C4958b0 c4958b0 = new C4958b0("com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyMember", iCloudFamilyMember$$serializer, 15);
        c4958b0.j("ageClassification", true);
        c4958b0.j("appleId", true);
        c4958b0.j("appleIdForPurchases", true);
        c4958b0.j(AccountProperties.DSID, true);
        c4958b0.j("dsidForPurchases", true);
        c4958b0.j("familyId", true);
        c4958b0.j(AccountProperties.FirstName, true);
        c4958b0.j(AccountProperties.LastName, true);
        c4958b0.j("originalInvitationEmail", true);
        c4958b0.j("hasParentalPrivileges", true);
        c4958b0.j("hasAskToBuyEnabled", true);
        c4958b0.j("hasShareMyLocationEnabled", true);
        c4958b0.j("hasSharePurchasesEnabled", true);
        c4958b0.j("age", true);
        c4958b0.j("shareMyLocationEnabledFamilyMembers", true);
        descriptor = c4958b0;
    }

    private ICloudFamilyMember$$serializer() {
    }

    @Override // fk.C
    public final c<?>[] childSerializers() {
        c[] cVarArr = ICloudFamilyMember.$childSerializers;
        c<?> cVarB = a.b(cVarArr[0]);
        o0 o0Var = o0.f58340a;
        c<?> cVarB2 = a.b(o0Var);
        c<?> cVarB3 = a.b(o0Var);
        c<?> cVarB4 = a.b(o0Var);
        c<?> cVarB5 = a.b(o0Var);
        c<?> cVarB6 = a.b(o0Var);
        c<?> cVarB7 = a.b(o0Var);
        c<?> cVarB8 = a.b(o0Var);
        c<?> cVarB9 = a.b(cVarArr[14]);
        C4965h c4965h = C4965h.f58317a;
        return new c[]{cVarB, cVarB2, cVarB3, S.f58280a, cVarB4, cVarB5, cVarB6, cVarB7, cVarB8, c4965h, c4965h, c4965h, c4965h, J.f58272a, cVarB9};
    }

    @Override // p044bk.b
    public final ICloudFamilyMember deserialize(ek.c decoder) {
        c[] cVarArr;
        l.g(decoder, "decoder");
        e eVar = descriptor;
        ek.a aVarE = decoder.e(eVar);
        c[] cVarArr2 = ICloudFamilyMember.$childSerializers;
        String str = null;
        String str2 = null;
        List list = null;
        ICloudMemberType iCloudMemberType = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        long jC0 = 0;
        int i10 = 0;
        boolean z10 = true;
        boolean zK = false;
        boolean zK2 = false;
        boolean zK3 = false;
        boolean zK4 = false;
        int iC = 0;
        String str6 = null;
        String str7 = null;
        while (z10) {
            int iV0 = aVarE.v0(eVar);
            switch (iV0) {
                case -1:
                    z10 = false;
                    continue;
                case 0:
                    cVarArr = cVarArr2;
                    iCloudMemberType = (ICloudMemberType) aVarE.z0(eVar, 0, cVarArr[0], iCloudMemberType);
                    i10 |= 1;
                    break;
                case 1:
                    cVarArr = cVarArr2;
                    str3 = (String) aVarE.z0(eVar, 1, o0.f58340a, str3);
                    i10 |= 2;
                    break;
                case 2:
                    cVarArr = cVarArr2;
                    str4 = (String) aVarE.z0(eVar, 2, o0.f58340a, str4);
                    i10 |= 4;
                    break;
                case 3:
                    cVarArr = cVarArr2;
                    jC0 = aVarE.C0(eVar, 3);
                    i10 |= 8;
                    break;
                case 4:
                    cVarArr = cVarArr2;
                    str5 = (String) aVarE.z0(eVar, 4, o0.f58340a, str5);
                    i10 |= 16;
                    break;
                case 5:
                    cVarArr = cVarArr2;
                    str = (String) aVarE.z0(eVar, 5, o0.f58340a, str);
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
                    str2 = (String) aVarE.z0(eVar, 8, o0.f58340a, str2);
                    i10 |= 256;
                    break;
                case 9:
                    cVarArr = cVarArr2;
                    zK = aVarE.K(eVar, 9);
                    i10 |= 512;
                    break;
                case 10:
                    cVarArr = cVarArr2;
                    zK2 = aVarE.K(eVar, 10);
                    i10 |= 1024;
                    break;
                case 11:
                    cVarArr = cVarArr2;
                    zK3 = aVarE.K(eVar, 11);
                    i10 |= com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                    break;
                case 12:
                    cVarArr = cVarArr2;
                    zK4 = aVarE.K(eVar, 12);
                    i10 |= 4096;
                    break;
                case 13:
                    cVarArr = cVarArr2;
                    iC = aVarE.C(eVar, 13);
                    i10 |= com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
                    break;
                case 14:
                    cVarArr = cVarArr2;
                    list = (List) aVarE.z0(eVar, 14, cVarArr[14], list);
                    i10 |= com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                    break;
                default:
                    throw new k(iV0);
            }
            cVarArr2 = cVarArr;
        }
        aVarE.c(eVar);
        return new ICloudFamilyMember(i10, iCloudMemberType, str3, str4, jC0, str5, str, str6, str7, str2, zK, zK2, zK3, zK4, iC, list, (k0) null);
    }

    @Override // p044bk.j, p044bk.b
    public final e getDescriptor() {
        return descriptor;
    }

    @Override // p044bk.j
    public final void serialize(d encoder, ICloudFamilyMember value) {
        l.g(encoder, "encoder");
        l.g(value, "value");
        e eVar = descriptor;
        b bVarMo562e = encoder.mo562e(eVar);
        ICloudFamilyMember.write$Self$StoreApi_musicRelease(value, bVarMo562e, eVar);
        bVarMo562e.c(eVar);
    }

    @Override // fk.C
    public /* bridge */ /* synthetic */ c[] typeParametersSerializers() {
        return C4960c0.f58308a;
    }
}
