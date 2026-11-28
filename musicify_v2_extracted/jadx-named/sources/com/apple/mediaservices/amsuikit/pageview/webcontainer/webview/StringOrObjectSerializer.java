package com.apple.mediaservices.amsuikit.pageview.webcontainer.webview;

import ai.C8537n;
import dk.AbstractC18175c;
import dk.C18180h;
import dk.InterfaceC18177e;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p449Vb.C7109N;
import p569bk.C10097i;
import p569bk.InterfaceC10091c;
import p627ek.InterfaceC18340c;
import p627ek.InterfaceC18341d;
import p660gk.AbstractC18803B;
import p660gk.AbstractC18817l;
import p660gk.C18818m;
import p660gk.C18830y;
import p660gk.InterfaceC18816k;
import p660gk.InterfaceC18821p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eR \u0010\u0010\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u0012\u0004\b\u0014\u0010\u0004\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/StringOrObjectSerializer;", "Lbk/c;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/StringOrObject;", "<init>", "()V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/StringOrObject;", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/StringOrObject;)V", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "getDescriptor$annotations", "AMSUIKit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class StringOrObjectSerializer implements InterfaceC10091c<StringOrObject> {
    public static final StringOrObjectSerializer INSTANCE = new StringOrObjectSerializer();
    private static final InterfaceC18177e descriptor = C18180h.m24206c("StringOrObject", AbstractC18175c.b.f58462a, new InterfaceC18177e[0], new C7109N(4));
    public static final int $stable = 8;

    private StringOrObjectSerializer() {
    }

    @Override // p569bk.InterfaceC10098j, p569bk.InterfaceC10090b
    public InterfaceC18177e getDescriptor() {
        return descriptor;
    }

    @Override // p569bk.InterfaceC10090b
    public StringOrObject deserialize(InterfaceC18340c decoder) {
        C19981l.m26525g(decoder, "decoder");
        InterfaceC18816k interfaceC18816k = decoder instanceof InterfaceC18816k ? (InterfaceC18816k) decoder : null;
        if (interfaceC18816k == null) {
            throw new IllegalStateException("This serializer can be used only with Json");
        }
        AbstractC18817l abstractC18817lMo25057A = interfaceC18816k.mo25057A();
        if (abstractC18817lMo25057A instanceof AbstractC18803B) {
            AbstractC18803B abstractC18803B = (AbstractC18803B) abstractC18817lMo25057A;
            if (abstractC18803B.mo25049f()) {
                return new StringOrObject.StringValue(abstractC18803B.mo25048d());
            }
        }
        if (abstractC18817lMo25057A instanceof C18830y) {
            return new StringOrObject.ObjectValue((C18830y) interfaceC18816k.mo25058g().m25050a(C18830y.Companion.serializer(), abstractC18817lMo25057A));
        }
        throw new C10097i("Unexpected JSON element type: " + abstractC18817lMo25057A);
    }

    @Override // p569bk.InterfaceC10098j
    public void serialize(InterfaceC18341d encoder, StringOrObject value) {
        C19981l.m26525g(encoder, "encoder");
        C19981l.m26525g(value, "value");
        InterfaceC18821p interfaceC18821p = encoder instanceof InterfaceC18821p ? (InterfaceC18821p) encoder : null;
        if (interfaceC18821p == null) {
            throw new IllegalStateException("This serializer can be used only with Json");
        }
        if (value instanceof StringOrObject.StringValue) {
            interfaceC18821p.mo25075E(C18818m.m25061c(((StringOrObject.StringValue) value).getContent()));
        } else {
            if (!(value instanceof StringOrObject.ObjectValue)) {
                throw new C8537n();
            }
            interfaceC18821p.mo25075E(interfaceC18821p.mo25076g().m25052c(C18830y.Companion.serializer(), ((StringOrObject.ObjectValue) value).getContent()));
        }
    }

    public static /* synthetic */ void getDescriptor$annotations() {
    }
}
