package com.apple.android.music.model.notifications;

import ai.InterfaceC8527d;
import ck.C10375a;
import com.google.android.exoplayer2.util.MimeTypes;
import dk.InterfaceC18177e;
import fk.C18521J;
import fk.C18540b0;
import fk.C18542c0;
import fk.C18551h;
import fk.C18558k0;
import fk.C18566o0;
import fk.InterfaceC18513C;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p569bk.C10099k;
import p569bk.InterfaceC10091c;
import p627ek.InterfaceC18338a;
import p627ek.InterfaceC18339b;
import p627ek.InterfaceC18340c;
import p627ek.InterfaceC18341d;
import p660gk.AbstractC18817l;
import p660gk.C18819n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m26487d2 = {"com/apple/android/music/model/notifications/Payload.$serializer", "Lfk/C;", "Lcom/apple/android/music/model/notifications/Payload;", "<init>", "()V", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Lcom/apple/android/music/model/notifications/Payload;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Lcom/apple/android/music/model/notifications/Payload;", "", "Lbk/c;", "childSerializers", "()[Lbk/c;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "SV_DataModel_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC8527d
public /* synthetic */ class Payload$$serializer implements InterfaceC18513C<Payload> {
    public static final Payload$$serializer INSTANCE;
    private static final InterfaceC18177e descriptor;

    static {
        Payload$$serializer payload$$serializer = new Payload$$serializer();
        INSTANCE = payload$$serializer;
        C18540b0 c18540b0 = new C18540b0("com.apple.android.music.model.notifications.Payload", payload$$serializer, 11);
        c18540b0.m24721j("version", true);
        c18540b0.m24721j("category", true);
        c18540b0.m24721j("title", true);
        c18540b0.m24721j(MimeTypes.BASE_TYPE_TEXT, true);
        c18540b0.m24721j("artworkUrl", true);
        c18540b0.m24721j("metrics", true);
        c18540b0.m24721j("isExplicit", true);
        c18540b0.m24721j("buttons", true);
        c18540b0.m24721j("additionalProperties", true);
        c18540b0.m24721j(InappNotificationsDB.InappNotificationsEntry.COLUMN_NAME_EXPIRES_AT, true);
        c18540b0.m24721j("payloadType", true);
        descriptor = c18540b0;
    }

    private Payload$$serializer() {
    }

    @Override // fk.InterfaceC18513C
    public final InterfaceC10091c<?>[] childSerializers() {
        InterfaceC10091c[] interfaceC10091cArr = Payload.$childSerializers;
        InterfaceC10091c<?> interfaceC10091cM14870b = C10375a.m14870b(interfaceC10091cArr[1]);
        C18566o0 c18566o0 = C18566o0.f59891a;
        return new InterfaceC10091c[]{C18521J.f59822a, interfaceC10091cM14870b, C10375a.m14870b(c18566o0), C10375a.m14870b(c18566o0), C10375a.m14870b(c18566o0), C10375a.m14870b(C18819n.f60492a), C18551h.f59868a, C10375a.m14870b(interfaceC10091cArr[7]), C10375a.m14870b(interfaceC10091cArr[8]), C10375a.m14870b(c18566o0), C10375a.m14870b(interfaceC10091cArr[10])};
    }

    @Override // p569bk.InterfaceC10090b
    public final Payload deserialize(InterfaceC18340c decoder) {
        C19981l.m26525g(decoder, "decoder");
        InterfaceC18177e interfaceC18177e = descriptor;
        InterfaceC18338a interfaceC18338aMo24117e = decoder.mo24117e(interfaceC18177e);
        InterfaceC10091c[] interfaceC10091cArr = Payload.$childSerializers;
        HashMap map = null;
        String str = null;
        Payload.PayloadType payloadType = null;
        Payload.NotificationType notificationType = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        AbstractC18817l abstractC18817l = null;
        List list = null;
        boolean z10 = true;
        int i10 = 0;
        int iMo1927C = 0;
        boolean zMo1930K = false;
        while (z10) {
            int iMo24451v0 = interfaceC18338aMo24117e.mo24451v0(interfaceC18177e);
            switch (iMo24451v0) {
                case -1:
                    z10 = false;
                    break;
                case 0:
                    iMo1927C = interfaceC18338aMo24117e.mo1927C(interfaceC18177e, 0);
                    i10 |= 1;
                    break;
                case 1:
                    notificationType = (Payload.NotificationType) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 1, interfaceC10091cArr[1], notificationType);
                    i10 |= 2;
                    break;
                case 2:
                    str2 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 2, C18566o0.f59891a, str2);
                    i10 |= 4;
                    break;
                case 3:
                    str3 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 3, C18566o0.f59891a, str3);
                    i10 |= 8;
                    break;
                case 4:
                    str4 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 4, C18566o0.f59891a, str4);
                    i10 |= 16;
                    break;
                case 5:
                    abstractC18817l = (AbstractC18817l) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 5, C18819n.f60492a, abstractC18817l);
                    i10 |= 32;
                    break;
                case 6:
                    zMo1930K = interfaceC18338aMo24117e.mo1930K(interfaceC18177e, 6);
                    i10 |= 64;
                    break;
                case 7:
                    list = (List) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 7, interfaceC10091cArr[7], list);
                    i10 |= 128;
                    break;
                case 8:
                    map = (HashMap) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 8, interfaceC10091cArr[8], map);
                    i10 |= 256;
                    break;
                case 9:
                    str = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 9, C18566o0.f59891a, str);
                    i10 |= 512;
                    break;
                case 10:
                    payloadType = (Payload.PayloadType) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 10, interfaceC10091cArr[10], payloadType);
                    i10 |= 1024;
                    break;
                default:
                    throw new C10099k(iMo24451v0);
            }
        }
        interfaceC18338aMo24117e.mo3436c(interfaceC18177e);
        return new Payload(i10, iMo1927C, notificationType, str2, str3, str4, abstractC18817l, zMo1930K, list, map, str, payloadType, (C18558k0) null);
    }

    @Override // p569bk.InterfaceC10098j, p569bk.InterfaceC10090b
    public final InterfaceC18177e getDescriptor() {
        return descriptor;
    }

    @Override // p569bk.InterfaceC10098j
    public final void serialize(InterfaceC18341d encoder, Payload value) {
        C19981l.m26525g(encoder, "encoder");
        C19981l.m26525g(value, "value");
        InterfaceC18177e interfaceC18177e = descriptor;
        InterfaceC18339b interfaceC18339bMo24118e = encoder.mo24118e(interfaceC18177e);
        Payload.write$Self(value, interfaceC18339bMo24118e, interfaceC18177e);
        interfaceC18339bMo24118e.mo3436c(interfaceC18177e);
    }

    @Override // fk.InterfaceC18513C
    public /* bridge */ /* synthetic */ InterfaceC10091c[] typeParametersSerializers() {
        return C18542c0.f59859a;
    }
}
