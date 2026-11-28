package com.apple.android.music.storeapi.model.responses.icloud;

import ai.InterfaceC8527d;
import ck.C10375a;
import com.apple.mediaservices.amskit.accounts.AccountProperties;
import com.google.android.exoplayer2.C16311C;
import dk.InterfaceC18177e;
import fk.C18521J;
import fk.C18529S;
import fk.C18540b0;
import fk.C18542c0;
import fk.C18551h;
import fk.C18558k0;
import fk.C18566o0;
import fk.InterfaceC18513C;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p569bk.C10099k;
import p569bk.InterfaceC10091c;
import p627ek.InterfaceC18338a;
import p627ek.InterfaceC18339b;
import p627ek.InterfaceC18340c;
import p627ek.InterfaceC18341d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m26487d2 = {"com/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember.$serializer", "Lfk/C;", "Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;", "<init>", "()V", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;", "", "Lbk/c;", "childSerializers", "()[Lbk/c;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC8527d
public /* synthetic */ class ICloudFamilyMember$$serializer implements InterfaceC18513C<ICloudFamilyMember> {
    public static final ICloudFamilyMember$$serializer INSTANCE;
    private static final InterfaceC18177e descriptor;

    static {
        ICloudFamilyMember$$serializer iCloudFamilyMember$$serializer = new ICloudFamilyMember$$serializer();
        INSTANCE = iCloudFamilyMember$$serializer;
        C18540b0 c18540b0 = new C18540b0("com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyMember", iCloudFamilyMember$$serializer, 15);
        c18540b0.m24721j("ageClassification", true);
        c18540b0.m24721j("appleId", true);
        c18540b0.m24721j("appleIdForPurchases", true);
        c18540b0.m24721j(AccountProperties.DSID, true);
        c18540b0.m24721j("dsidForPurchases", true);
        c18540b0.m24721j("familyId", true);
        c18540b0.m24721j(AccountProperties.FirstName, true);
        c18540b0.m24721j(AccountProperties.LastName, true);
        c18540b0.m24721j("originalInvitationEmail", true);
        c18540b0.m24721j("hasParentalPrivileges", true);
        c18540b0.m24721j("hasAskToBuyEnabled", true);
        c18540b0.m24721j("hasShareMyLocationEnabled", true);
        c18540b0.m24721j("hasSharePurchasesEnabled", true);
        c18540b0.m24721j("age", true);
        c18540b0.m24721j("shareMyLocationEnabledFamilyMembers", true);
        descriptor = c18540b0;
    }

    private ICloudFamilyMember$$serializer() {
    }

    @Override // fk.InterfaceC18513C
    public final InterfaceC10091c<?>[] childSerializers() {
        InterfaceC10091c[] interfaceC10091cArr = ICloudFamilyMember.$childSerializers;
        InterfaceC10091c<?> interfaceC10091cM14870b = C10375a.m14870b(interfaceC10091cArr[0]);
        C18566o0 c18566o0 = C18566o0.f59891a;
        InterfaceC10091c<?> interfaceC10091cM14870b2 = C10375a.m14870b(c18566o0);
        InterfaceC10091c<?> interfaceC10091cM14870b3 = C10375a.m14870b(c18566o0);
        InterfaceC10091c<?> interfaceC10091cM14870b4 = C10375a.m14870b(c18566o0);
        InterfaceC10091c<?> interfaceC10091cM14870b5 = C10375a.m14870b(c18566o0);
        InterfaceC10091c<?> interfaceC10091cM14870b6 = C10375a.m14870b(c18566o0);
        InterfaceC10091c<?> interfaceC10091cM14870b7 = C10375a.m14870b(c18566o0);
        InterfaceC10091c<?> interfaceC10091cM14870b8 = C10375a.m14870b(c18566o0);
        InterfaceC10091c<?> interfaceC10091cM14870b9 = C10375a.m14870b(interfaceC10091cArr[14]);
        C18551h c18551h = C18551h.f59868a;
        return new InterfaceC10091c[]{interfaceC10091cM14870b, interfaceC10091cM14870b2, interfaceC10091cM14870b3, C18529S.f59830a, interfaceC10091cM14870b4, interfaceC10091cM14870b5, interfaceC10091cM14870b6, interfaceC10091cM14870b7, interfaceC10091cM14870b8, c18551h, c18551h, c18551h, c18551h, C18521J.f59822a, interfaceC10091cM14870b9};
    }

    @Override // p569bk.InterfaceC10090b
    public final ICloudFamilyMember deserialize(InterfaceC18340c decoder) {
        InterfaceC10091c[] interfaceC10091cArr;
        C19981l.m26525g(decoder, "decoder");
        InterfaceC18177e interfaceC18177e = descriptor;
        InterfaceC18338a interfaceC18338aMo24117e = decoder.mo24117e(interfaceC18177e);
        InterfaceC10091c[] interfaceC10091cArr2 = ICloudFamilyMember.$childSerializers;
        String str = null;
        String str2 = null;
        List list = null;
        ICloudMemberType iCloudMemberType = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        long jMo1928C0 = 0;
        int i10 = 0;
        boolean z10 = true;
        boolean zMo1930K = false;
        boolean zMo1930K2 = false;
        boolean zMo1930K3 = false;
        boolean zMo1930K4 = false;
        int iMo1927C = 0;
        String str6 = null;
        String str7 = null;
        while (z10) {
            int iMo24451v0 = interfaceC18338aMo24117e.mo24451v0(interfaceC18177e);
            switch (iMo24451v0) {
                case -1:
                    z10 = false;
                    continue;
                case 0:
                    interfaceC10091cArr = interfaceC10091cArr2;
                    iCloudMemberType = (ICloudMemberType) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 0, interfaceC10091cArr[0], iCloudMemberType);
                    i10 |= 1;
                    break;
                case 1:
                    interfaceC10091cArr = interfaceC10091cArr2;
                    str3 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 1, C18566o0.f59891a, str3);
                    i10 |= 2;
                    break;
                case 2:
                    interfaceC10091cArr = interfaceC10091cArr2;
                    str4 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 2, C18566o0.f59891a, str4);
                    i10 |= 4;
                    break;
                case 3:
                    interfaceC10091cArr = interfaceC10091cArr2;
                    jMo1928C0 = interfaceC18338aMo24117e.mo1928C0(interfaceC18177e, 3);
                    i10 |= 8;
                    break;
                case 4:
                    interfaceC10091cArr = interfaceC10091cArr2;
                    str5 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 4, C18566o0.f59891a, str5);
                    i10 |= 16;
                    break;
                case 5:
                    interfaceC10091cArr = interfaceC10091cArr2;
                    str = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 5, C18566o0.f59891a, str);
                    i10 |= 32;
                    break;
                case 6:
                    interfaceC10091cArr = interfaceC10091cArr2;
                    str6 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 6, C18566o0.f59891a, str6);
                    i10 |= 64;
                    break;
                case 7:
                    interfaceC10091cArr = interfaceC10091cArr2;
                    str7 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 7, C18566o0.f59891a, str7);
                    i10 |= 128;
                    break;
                case 8:
                    interfaceC10091cArr = interfaceC10091cArr2;
                    str2 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 8, C18566o0.f59891a, str2);
                    i10 |= 256;
                    break;
                case 9:
                    interfaceC10091cArr = interfaceC10091cArr2;
                    zMo1930K = interfaceC18338aMo24117e.mo1930K(interfaceC18177e, 9);
                    i10 |= 512;
                    break;
                case 10:
                    interfaceC10091cArr = interfaceC10091cArr2;
                    zMo1930K2 = interfaceC18338aMo24117e.mo1930K(interfaceC18177e, 10);
                    i10 |= 1024;
                    break;
                case 11:
                    interfaceC10091cArr = interfaceC10091cArr2;
                    zMo1930K3 = interfaceC18338aMo24117e.mo1930K(interfaceC18177e, 11);
                    i10 |= C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                    break;
                case 12:
                    interfaceC10091cArr = interfaceC10091cArr2;
                    zMo1930K4 = interfaceC18338aMo24117e.mo1930K(interfaceC18177e, 12);
                    i10 |= 4096;
                    break;
                case 13:
                    interfaceC10091cArr = interfaceC10091cArr2;
                    iMo1927C = interfaceC18338aMo24117e.mo1927C(interfaceC18177e, 13);
                    i10 |= C16311C.ROLE_FLAG_EASY_TO_READ;
                    break;
                case 14:
                    interfaceC10091cArr = interfaceC10091cArr2;
                    list = (List) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 14, interfaceC10091cArr[14], list);
                    i10 |= C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                    break;
                default:
                    throw new C10099k(iMo24451v0);
            }
            interfaceC10091cArr2 = interfaceC10091cArr;
        }
        interfaceC18338aMo24117e.mo3436c(interfaceC18177e);
        return new ICloudFamilyMember(i10, iCloudMemberType, str3, str4, jMo1928C0, str5, str, str6, str7, str2, zMo1930K, zMo1930K2, zMo1930K3, zMo1930K4, iMo1927C, list, (C18558k0) null);
    }

    @Override // p569bk.InterfaceC10098j, p569bk.InterfaceC10090b
    public final InterfaceC18177e getDescriptor() {
        return descriptor;
    }

    @Override // p569bk.InterfaceC10098j
    public final void serialize(InterfaceC18341d encoder, ICloudFamilyMember value) {
        C19981l.m26525g(encoder, "encoder");
        C19981l.m26525g(value, "value");
        InterfaceC18177e interfaceC18177e = descriptor;
        InterfaceC18339b interfaceC18339bMo24118e = encoder.mo24118e(interfaceC18177e);
        ICloudFamilyMember.write$Self$StoreApi_musicRelease(value, interfaceC18339bMo24118e, interfaceC18177e);
        interfaceC18339bMo24118e.mo3436c(interfaceC18177e);
    }

    @Override // fk.InterfaceC18513C
    public /* bridge */ /* synthetic */ InterfaceC10091c[] typeParametersSerializers() {
        return C18542c0.f59859a;
    }
}
