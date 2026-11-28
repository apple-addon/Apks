package com.apple.mediaservices.amsuikit.pageview.webcontainer.webview;

import Vb.N;
import ek.d;
import gk.B;
import gk.k;
import gk.m;
import gk.p;
import gk.y;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p020ai.n;
import p044bk.c;
import p044bk.i;
import p088dk.e;
import p088dk.h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eR \u0010\u0010\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u0012\u0004\b\u0014\u0010\u0004\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/StringOrObjectSerializer;", "Lbk/c;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/StringOrObject;", "<init>", "()V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/StringOrObject;", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/StringOrObject;)V", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "getDescriptor$annotations", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class StringOrObjectSerializer implements c<StringOrObject> {
    public static final StringOrObjectSerializer INSTANCE = new StringOrObjectSerializer();
    private static final e descriptor = h.c("StringOrObject", dk.c.b.f56951a, new e[0], new N(4));
    public static final int $stable = 8;

    private StringOrObjectSerializer() {
    }

    @Override // p044bk.j, p044bk.b
    public e getDescriptor() {
        return descriptor;
    }

    @Override // p044bk.b
    public StringOrObject deserialize(ek.c decoder) {
        l.g(decoder, "decoder");
        k kVar = decoder instanceof k ? (k) decoder : null;
        if (kVar == null) {
            throw new IllegalStateException("This serializer can be used only with Json");
        }
        gk.l lVarA = kVar.A();
        if (lVarA instanceof B) {
            B b10 = (B) lVarA;
            if (b10.f()) {
                return new StringOrObject.StringValue(b10.d());
            }
        }
        if (lVarA instanceof y) {
            return new StringOrObject.ObjectValue((y) kVar.g().a(y.Companion.serializer(), lVarA));
        }
        throw new i("Unexpected JSON element type: " + lVarA);
    }

    @Override // p044bk.j
    public void serialize(d encoder, StringOrObject value) {
        l.g(encoder, "encoder");
        l.g(value, "value");
        p pVar = encoder instanceof p ? (p) encoder : null;
        if (pVar == null) {
            throw new IllegalStateException("This serializer can be used only with Json");
        }
        if (value instanceof StringOrObject.StringValue) {
            pVar.E(m.c(((StringOrObject.StringValue) value).getContent()));
        } else {
            if (!(value instanceof StringOrObject.ObjectValue)) {
                throw new n();
            }
            pVar.E(pVar.g().c(y.Companion.serializer(), ((StringOrObject.ObjectValue) value).getContent()));
        }
    }

    public static /* synthetic */ void getDescriptor$annotations() {
    }
}
