package com.apple.mediaservices.amskit.webcontainers.action;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p044bk.c;
import p044bk.i;
import p088dk.d;
import p088dk.e;
import p088dk.h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0010\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/action/BuyTypeSerializer;", "Lbk/c;", "Lcom/apple/mediaservices/amskit/webcontainers/action/BuyType;", "<init>", "()V", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Lcom/apple/mediaservices/amskit/webcontainers/action/BuyType;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Lcom/apple/mediaservices/amskit/webcontainers/action/BuyType;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BuyTypeSerializer implements c<BuyType> {
    public static final BuyTypeSerializer INSTANCE = new BuyTypeSerializer();
    private static final e descriptor = h.a("type", d.f.f56957a);

    private BuyTypeSerializer() {
    }

    @Override // p044bk.j, p044bk.b
    public e getDescriptor() {
        return descriptor;
    }

    @Override // p044bk.b
    public BuyType deserialize(ek.c decoder) {
        BuyType next;
        l.g(decoder, "decoder");
        int iB = decoder.B();
        Iterator<BuyType> it = BuyType.getEntries().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (next.getValue() != iB);
        BuyType buyType = next;
        if (buyType != null) {
            return buyType;
        }
        throw new i(F9.c.a(iB, "BuyType not found for "));
    }

    @Override // p044bk.j
    public void serialize(ek.d encoder, BuyType value) {
        l.g(encoder, "encoder");
        l.g(value, "value");
        encoder.x0(value.getValue());
    }
}
