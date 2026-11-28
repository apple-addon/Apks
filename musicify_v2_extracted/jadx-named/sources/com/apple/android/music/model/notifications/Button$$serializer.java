package com.apple.android.music.model.notifications;

import ai.InterfaceC8527d;
import ck.C10375a;
import com.apple.android.music.figarometrics.events.Event;
import dk.InterfaceC18177e;
import fk.C18540b0;
import fk.C18542c0;
import fk.C18566o0;
import fk.InterfaceC18513C;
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
@Metadata(m26486d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m26487d2 = {"com/apple/android/music/model/notifications/Button.$serializer", "Lfk/C;", "Lcom/apple/android/music/model/notifications/Button;", "<init>", "()V", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Lcom/apple/android/music/model/notifications/Button;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Lcom/apple/android/music/model/notifications/Button;", "", "Lbk/c;", "childSerializers", "()[Lbk/c;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "SV_DataModel_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC8527d
public /* synthetic */ class Button$$serializer implements InterfaceC18513C<Button> {
    public static final Button$$serializer INSTANCE;
    private static final InterfaceC18177e descriptor;

    static {
        Button$$serializer button$$serializer = new Button$$serializer();
        INSTANCE = button$$serializer;
        C18540b0 c18540b0 = new C18540b0("com.apple.android.music.model.notifications.Button", button$$serializer, 10);
        c18540b0.m24721j("type", true);
        c18540b0.m24721j("clientActionDeepLink", true);
        c18540b0.m24721j("metrics", true);
        c18540b0.m24721j("title", true);
        c18540b0.m24721j("serverAction", true);
        c18540b0.m24721j("actionType", true);
        c18540b0.m24721j("targetType", true);
        c18540b0.m24721j(Event.EVENT_TYPE, true);
        c18540b0.m24721j(Event.EVENT_VERSION, true);
        c18540b0.m24721j("targetId", true);
        descriptor = c18540b0;
    }

    private Button$$serializer() {
    }

    @Override // fk.InterfaceC18513C
    public final InterfaceC10091c<?>[] childSerializers() {
        InterfaceC10091c<?> interfaceC10091cM14870b = C10375a.m14870b(Button.$childSerializers[0]);
        C18566o0 c18566o0 = C18566o0.f59891a;
        return new InterfaceC10091c[]{interfaceC10091cM14870b, C10375a.m14870b(c18566o0), C10375a.m14870b(C18819n.f60492a), C10375a.m14870b(c18566o0), C10375a.m14870b(ServerAction$$serializer.INSTANCE), C10375a.m14870b(c18566o0), C10375a.m14870b(c18566o0), C10375a.m14870b(c18566o0), C10375a.m14870b(c18566o0), C10375a.m14870b(c18566o0)};
    }

    @Override // p569bk.InterfaceC10090b
    public final Button deserialize(InterfaceC18340c decoder) {
        InterfaceC10091c[] interfaceC10091cArr;
        C19981l.m26525g(decoder, "decoder");
        InterfaceC18177e interfaceC18177e = descriptor;
        InterfaceC18338a interfaceC18338aMo24117e = decoder.mo24117e(interfaceC18177e);
        InterfaceC10091c[] interfaceC10091cArr2 = Button.$childSerializers;
        String str = null;
        String str2 = null;
        Button.NotificationClicksTypes notificationClicksTypes = null;
        String str3 = null;
        AbstractC18817l abstractC18817l = null;
        String str4 = null;
        ServerAction serverAction = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        int i10 = 0;
        boolean z10 = true;
        while (z10) {
            int iMo24451v0 = interfaceC18338aMo24117e.mo24451v0(interfaceC18177e);
            switch (iMo24451v0) {
                case -1:
                    z10 = false;
                    continue;
                case 0:
                    interfaceC10091cArr = interfaceC10091cArr2;
                    notificationClicksTypes = (Button.NotificationClicksTypes) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 0, interfaceC10091cArr[0], notificationClicksTypes);
                    i10 |= 1;
                    break;
                case 1:
                    interfaceC10091cArr = interfaceC10091cArr2;
                    str3 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 1, C18566o0.f59891a, str3);
                    i10 |= 2;
                    break;
                case 2:
                    interfaceC10091cArr = interfaceC10091cArr2;
                    abstractC18817l = (AbstractC18817l) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 2, C18819n.f60492a, abstractC18817l);
                    i10 |= 4;
                    break;
                case 3:
                    interfaceC10091cArr = interfaceC10091cArr2;
                    str4 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 3, C18566o0.f59891a, str4);
                    i10 |= 8;
                    break;
                case 4:
                    interfaceC10091cArr = interfaceC10091cArr2;
                    serverAction = (ServerAction) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 4, ServerAction$$serializer.INSTANCE, serverAction);
                    i10 |= 16;
                    break;
                case 5:
                    interfaceC10091cArr = interfaceC10091cArr2;
                    str5 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 5, C18566o0.f59891a, str5);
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
                    str = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 8, C18566o0.f59891a, str);
                    i10 |= 256;
                    break;
                case 9:
                    interfaceC10091cArr = interfaceC10091cArr2;
                    str2 = (String) interfaceC18338aMo24117e.mo1963z0(interfaceC18177e, 9, C18566o0.f59891a, str2);
                    i10 |= 512;
                    break;
                default:
                    throw new C10099k(iMo24451v0);
            }
            interfaceC10091cArr2 = interfaceC10091cArr;
        }
        interfaceC18338aMo24117e.mo3436c(interfaceC18177e);
        return new Button(i10, notificationClicksTypes, str3, abstractC18817l, str4, serverAction, str5, str6, str7, str, str2, null);
    }

    @Override // p569bk.InterfaceC10098j, p569bk.InterfaceC10090b
    public final InterfaceC18177e getDescriptor() {
        return descriptor;
    }

    @Override // p569bk.InterfaceC10098j
    public final void serialize(InterfaceC18341d encoder, Button value) {
        C19981l.m26525g(encoder, "encoder");
        C19981l.m26525g(value, "value");
        InterfaceC18177e interfaceC18177e = descriptor;
        InterfaceC18339b interfaceC18339bMo24118e = encoder.mo24118e(interfaceC18177e);
        Button.write$Self$SV_DataModel_release(value, interfaceC18339bMo24118e, interfaceC18177e);
        interfaceC18339bMo24118e.mo3436c(interfaceC18177e);
    }

    @Override // fk.InterfaceC18513C
    public /* bridge */ /* synthetic */ InterfaceC10091c[] typeParametersSerializers() {
        return C18542c0.f59859a;
    }
}
