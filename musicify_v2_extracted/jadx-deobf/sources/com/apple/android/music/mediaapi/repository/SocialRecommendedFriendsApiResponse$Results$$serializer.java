package com.apple.android.music.mediaapi.repository;

import ai.InterfaceC8527d;
import ck.C10375a;
import dk.InterfaceC18177e;
import fk.C18540b0;
import fk.C18542c0;
import fk.InterfaceC18513C;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p569bk.C10099k;
import p569bk.InterfaceC10091c;
import p627ek.InterfaceC18338a;
import p627ek.InterfaceC18339b;
import p627ek.InterfaceC18340c;
import p627ek.InterfaceC18341d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m26487d2 = {"com/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse.Results.$serializer", "Lfk/C;", "Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$Results;", "<init>", "()V", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$Results;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$Results;", "", "Lbk/c;", "childSerializers", "()[Lbk/c;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC8527d
public /* synthetic */ class SocialRecommendedFriendsApiResponse$Results$$serializer implements InterfaceC18513C<SocialRecommendedFriendsApiResponse.Results> {
    public static final SocialRecommendedFriendsApiResponse$Results$$serializer INSTANCE;
    private static final InterfaceC18177e descriptor;

    static {
        SocialRecommendedFriendsApiResponse$Results$$serializer socialRecommendedFriendsApiResponse$Results$$serializer = new SocialRecommendedFriendsApiResponse$Results$$serializer();
        INSTANCE = socialRecommendedFriendsApiResponse$Results$$serializer;
        C18540b0 c18540b0 = new C18540b0("com.apple.android.music.mediaapi.repository.SocialRecommendedFriendsApiResponse.Results", socialRecommendedFriendsApiResponse$Results$$serializer, 2);
        c18540b0.m24721j("friendsToFollow", true);
        c18540b0.m24721j("contactsToInvite", true);
        descriptor = c18540b0;
    }

    private SocialRecommendedFriendsApiResponse$Results$$serializer() {
    }

    @Override // fk.InterfaceC18513C
    public final InterfaceC10091c<?>[] childSerializers() {
        SocialRecommendedFriendsApiResponse$ContactGroup$$serializer socialRecommendedFriendsApiResponse$ContactGroup$$serializer = SocialRecommendedFriendsApiResponse$ContactGroup$$serializer.INSTANCE;
        return new InterfaceC10091c[]{C10375a.m14870b(socialRecommendedFriendsApiResponse$ContactGroup$$serializer), C10375a.m14870b(socialRecommendedFriendsApiResponse$ContactGroup$$serializer)};
    }

    @Override // p569bk.InterfaceC10090b
    public final SocialRecommendedFriendsApiResponse.Results deserialize(InterfaceC18340c decoder) {
        C19981l.m26525g(decoder, "decoder");
        InterfaceC18177e interfaceC18177e = descriptor;
        InterfaceC18338a interfaceC18338aMo24117e = decoder.mo24117e(interfaceC18177e);
        boolean z10 = true;
        int i10 = 0;
        SocialRecommendedFriendsApiResponse.ContactGroup contactGroup = null;
        SocialRecommendedFriendsApiResponse.ContactGroup contactGroup2 = null;
        while (z10) {
            int iMo24451v0 = interfaceC18338aMo24117e.mo24451v0(interfaceC18177e);
            if (iMo24451v0 == -1) {
                z10 = false;
            } else if (iMo24451v0 == 0) {
                contactGroup = (SocialRecommendedFriendsApiResponse.ContactGroup) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 0, SocialRecommendedFriendsApiResponse$ContactGroup$$serializer.INSTANCE, contactGroup);
                i10 |= 1;
            } else {
                if (iMo24451v0 != 1) {
                    throw new C10099k(iMo24451v0);
                }
                contactGroup2 = (SocialRecommendedFriendsApiResponse.ContactGroup) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 1, SocialRecommendedFriendsApiResponse$ContactGroup$$serializer.INSTANCE, contactGroup2);
                i10 |= 2;
            }
        }
        interfaceC18338aMo24117e.mo3436c(interfaceC18177e);
        return new SocialRecommendedFriendsApiResponse.Results(i10, contactGroup, contactGroup2, null);
    }

    @Override // p569bk.InterfaceC10098j, p569bk.InterfaceC10090b
    public final InterfaceC18177e getDescriptor() {
        return descriptor;
    }

    @Override // p569bk.InterfaceC10098j
    public final void serialize(InterfaceC18341d encoder, SocialRecommendedFriendsApiResponse.Results value) {
        C19981l.m26525g(encoder, "encoder");
        C19981l.m26525g(value, "value");
        InterfaceC18177e interfaceC18177e = descriptor;
        InterfaceC18339b interfaceC18339bMo24118e = encoder.mo24118e(interfaceC18177e);
        SocialRecommendedFriendsApiResponse.Results.write$Self$SV_MediaApi_release(value, interfaceC18339bMo24118e, interfaceC18177e);
        interfaceC18339bMo24118e.mo3436c(interfaceC18177e);
    }

    @Override // fk.InterfaceC18513C
    public /* bridge */ /* synthetic */ InterfaceC10091c[] typeParametersSerializers() {
        return C18542c0.f59859a;
    }
}
