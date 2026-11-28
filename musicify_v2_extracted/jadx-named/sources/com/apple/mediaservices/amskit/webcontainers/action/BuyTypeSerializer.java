package com.apple.mediaservices.amskit.webcontainers.action;

import dk.AbstractC18176d;
import dk.C18180h;
import dk.InterfaceC18177e;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p118F9.C1357c;
import p569bk.C10097i;
import p569bk.InterfaceC10091c;
import p627ek.InterfaceC18340c;
import p627ek.InterfaceC18341d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0010\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/action/BuyTypeSerializer;", "Lbk/c;", "Lcom/apple/mediaservices/amskit/webcontainers/action/BuyType;", "<init>", "()V", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Lcom/apple/mediaservices/amskit/webcontainers/action/BuyType;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Lcom/apple/mediaservices/amskit/webcontainers/action/BuyType;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class BuyTypeSerializer implements InterfaceC10091c<BuyType> {
    public static final BuyTypeSerializer INSTANCE = new BuyTypeSerializer();
    private static final InterfaceC18177e descriptor = C18180h.m24204a("type", AbstractC18176d.f.f58468a);

    private BuyTypeSerializer() {
    }

    @Override // p569bk.InterfaceC10098j, p569bk.InterfaceC10090b
    public InterfaceC18177e getDescriptor() {
        return descriptor;
    }

    @Override // p569bk.InterfaceC10090b
    public BuyType deserialize(InterfaceC18340c decoder) {
        BuyType next;
        C19981l.m26525g(decoder, "decoder");
        int iMo1925B = decoder.mo1925B();
        Iterator<BuyType> it = BuyType.getEntries().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (next.getValue() != iMo1925B);
        BuyType buyType = next;
        if (buyType != null) {
            return buyType;
        }
        throw new C10097i(C1357c.m2282a(iMo1925B, "BuyType not found for "));
    }

    @Override // p569bk.InterfaceC10098j
    public void serialize(InterfaceC18341d encoder, BuyType value) {
        C19981l.m26525g(encoder, "encoder");
        C19981l.m26525g(value, "value");
        encoder.mo3461x0(value.getValue());
    }
}
