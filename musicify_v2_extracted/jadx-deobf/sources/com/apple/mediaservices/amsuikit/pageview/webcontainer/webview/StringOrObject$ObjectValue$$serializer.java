package com.apple.mediaservices.amsuikit.pageview.webcontainer.webview;

import ai.InterfaceC8527d;
import com.apple.android.music.playback.model.GetTracksResponseConstants;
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
import p660gk.C18802A;
import p660gk.C18830y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m26487d2 = {"com/apple/mediaservices/amsuikit/pageview/webcontainer/webview/StringOrObject.ObjectValue.$serializer", "Lfk/C;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/StringOrObject$ObjectValue;", "<init>", "()V", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/StringOrObject$ObjectValue;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/StringOrObject$ObjectValue;", "", "Lbk/c;", "childSerializers", "()[Lbk/c;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "AMSUIKit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC8527d
public /* synthetic */ class StringOrObject$ObjectValue$$serializer implements InterfaceC18513C<StringOrObject.ObjectValue> {
    public static final int $stable;
    public static final StringOrObject$ObjectValue$$serializer INSTANCE;
    private static final InterfaceC18177e descriptor;

    static {
        StringOrObject$ObjectValue$$serializer stringOrObject$ObjectValue$$serializer = new StringOrObject$ObjectValue$$serializer();
        INSTANCE = stringOrObject$ObjectValue$$serializer;
        C18540b0 c18540b0 = new C18540b0("com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.StringOrObject.ObjectValue", stringOrObject$ObjectValue$$serializer, 1);
        c18540b0.m24721j(GetTracksResponseConstants.RESPONSE_KEY_CONTENT, false);
        descriptor = c18540b0;
        $stable = 8;
    }

    private StringOrObject$ObjectValue$$serializer() {
    }

    @Override // fk.InterfaceC18513C
    public final InterfaceC10091c<?>[] childSerializers() {
        return new InterfaceC10091c[]{C18802A.f60452a};
    }

    @Override // p569bk.InterfaceC10090b
    public final StringOrObject.ObjectValue deserialize(InterfaceC18340c decoder) {
        C19981l.m26525g(decoder, "decoder");
        InterfaceC18177e interfaceC18177e = descriptor;
        InterfaceC18338a interfaceC18338aMo24117e = decoder.mo24117e(interfaceC18177e);
        boolean z10 = true;
        int i10 = 0;
        C18830y c18830y = null;
        while (z10) {
            int iMo24451v0 = interfaceC18338aMo24117e.mo24451v0(interfaceC18177e);
            if (iMo24451v0 == -1) {
                z10 = false;
            } else {
                if (iMo24451v0 != 0) {
                    throw new C10099k(iMo24451v0);
                }
                c18830y = (C18830y) interfaceC18338aMo24117e.mo1946i0(interfaceC18177e, 0, C18802A.f60452a, c18830y);
                i10 = 1;
            }
        }
        interfaceC18338aMo24117e.mo3436c(interfaceC18177e);
        return new StringOrObject.ObjectValue(i10, c18830y, null);
    }

    @Override // p569bk.InterfaceC10098j, p569bk.InterfaceC10090b
    public final InterfaceC18177e getDescriptor() {
        return descriptor;
    }

    @Override // p569bk.InterfaceC10098j
    public final void serialize(InterfaceC18341d encoder, StringOrObject.ObjectValue value) {
        C19981l.m26525g(encoder, "encoder");
        C19981l.m26525g(value, "value");
        InterfaceC18177e interfaceC18177e = descriptor;
        InterfaceC18339b interfaceC18339bMo24118e = encoder.mo24118e(interfaceC18177e);
        StringOrObject.ObjectValue.write$Self$AMSUIKit_release(value, interfaceC18339bMo24118e, interfaceC18177e);
        interfaceC18339bMo24118e.mo3436c(interfaceC18177e);
    }

    @Override // fk.InterfaceC18513C
    public /* bridge */ /* synthetic */ InterfaceC10091c[] typeParametersSerializers() {
        return C18542c0.f59859a;
    }
}
