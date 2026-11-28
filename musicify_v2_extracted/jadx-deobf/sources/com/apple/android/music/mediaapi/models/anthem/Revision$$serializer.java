package com.apple.android.music.mediaapi.models.anthem;

import ai.InterfaceC8527d;
import ck.C10375a;
import dk.InterfaceC18177e;
import fk.C18540b0;
import fk.C18542c0;
import fk.C18558k0;
import fk.C18566o0;
import fk.InterfaceC18513C;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p219K6.C3241b;
import p569bk.C10099k;
import p569bk.InterfaceC10091c;
import p627ek.InterfaceC18338a;
import p627ek.InterfaceC18339b;
import p627ek.InterfaceC18340c;
import p627ek.InterfaceC18341d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m26487d2 = {"com/apple/android/music/mediaapi/models/anthem/Revision.$serializer", "Lfk/C;", "Lcom/apple/android/music/mediaapi/models/anthem/Revision;", "<init>", "()V", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Lcom/apple/android/music/mediaapi/models/anthem/Revision;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Lcom/apple/android/music/mediaapi/models/anthem/Revision;", "", "Lbk/c;", "childSerializers", "()[Lbk/c;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC8527d
public /* synthetic */ class Revision$$serializer implements InterfaceC18513C<Revision> {
    public static final Revision$$serializer INSTANCE;
    private static final InterfaceC18177e descriptor;

    static {
        Revision$$serializer revision$$serializer = new Revision$$serializer();
        INSTANCE = revision$$serializer;
        C18540b0 c18540b0 = new C18540b0("com.apple.android.music.mediaapi.models.anthem.Revision", revision$$serializer, 7);
        c18540b0.m24721j("id", false);
        c18540b0.m24721j("operations", false);
        c18540b0.m24721j("rationale", true);
        c18540b0.m24721j("suggestedEdits", true);
        c18540b0.m24721j("playlistName", true);
        c18540b0.m24721j("query", true);
        c18540b0.m24721j("safetyMessage", true);
        descriptor = c18540b0;
    }

    private Revision$$serializer() {
    }

    @Override // fk.InterfaceC18513C
    public final InterfaceC10091c<?>[] childSerializers() {
        InterfaceC10091c<?>[] interfaceC10091cArr = Revision.$childSerializers;
        C18566o0 c18566o0 = C18566o0.f59891a;
        return new InterfaceC10091c[]{c18566o0, interfaceC10091cArr[1], C10375a.m14870b(c18566o0), C10375a.m14870b(interfaceC10091cArr[3]), C10375a.m14870b(c18566o0), C10375a.m14870b(c18566o0), C10375a.m14870b(interfaceC10091cArr[6])};
    }

    @Override // p569bk.InterfaceC10090b
    public final Revision deserialize(InterfaceC18340c decoder) {
        C19981l.m26525g(decoder, "decoder");
        InterfaceC18177e interfaceC18177e = descriptor;
        InterfaceC18338a interfaceC18338aMo24117e = decoder.mo24117e(interfaceC18177e);
        InterfaceC10091c[] interfaceC10091cArr = Revision.$childSerializers;
        int i10 = 0;
        String strMo1931M = null;
        ArrayList arrayList = null;
        String str = null;
        ArrayList arrayList2 = null;
        String str2 = null;
        String str3 = null;
        C3241b c3241b = null;
        boolean z10 = true;
        while (z10) {
            int iMo24451v0 = interfaceC18338aMo24117e.mo24451v0(interfaceC18177e);
            switch (iMo24451v0) {
                case -1:
                    z10 = false;
                    break;
                case 0:
                    strMo1931M = interfaceC18338aMo24117e.mo1931M(interfaceC18177e, 0);
                    i10 |= 1;
                    break;
                case 1:
                    arrayList = (ArrayList) interfaceC18338aMo24117e.mo1946i0(interfaceC18177e, 1, interfaceC10091cArr[1], arrayList);
                    i10 |= 2;
                    break;
                case 2:
                    str = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 2, C18566o0.f59891a, str);
                    i10 |= 4;
                    break;
                case 3:
                    arrayList2 = (ArrayList) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 3, interfaceC10091cArr[3], arrayList2);
                    i10 |= 8;
                    break;
                case 4:
                    str2 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 4, C18566o0.f59891a, str2);
                    i10 |= 16;
                    break;
                case 5:
                    str3 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 5, C18566o0.f59891a, str3);
                    i10 |= 32;
                    break;
                case 6:
                    c3241b = (C3241b) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 6, interfaceC10091cArr[6], c3241b);
                    i10 |= 64;
                    break;
                default:
                    throw new C10099k(iMo24451v0);
            }
        }
        interfaceC18338aMo24117e.mo3436c(interfaceC18177e);
        return new Revision(i10, strMo1931M, arrayList, str, arrayList2, str2, str3, c3241b, (C18558k0) null);
    }

    @Override // p569bk.InterfaceC10098j, p569bk.InterfaceC10090b
    public final InterfaceC18177e getDescriptor() {
        return descriptor;
    }

    @Override // p569bk.InterfaceC10098j
    public final void serialize(InterfaceC18341d encoder, Revision value) {
        C19981l.m26525g(encoder, "encoder");
        C19981l.m26525g(value, "value");
        InterfaceC18177e interfaceC18177e = descriptor;
        InterfaceC18339b interfaceC18339bMo24118e = encoder.mo24118e(interfaceC18177e);
        Revision.write$Self$SV_MediaApi_release(value, interfaceC18339bMo24118e, interfaceC18177e);
        interfaceC18339bMo24118e.mo3436c(interfaceC18177e);
    }

    @Override // fk.InterfaceC18513C
    public /* bridge */ /* synthetic */ InterfaceC10091c[] typeParametersSerializers() {
        return C18542c0.f59859a;
    }
}
