package com.apple.mediaservices.amsuikit.pageview.webcontainer.webview;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eR \u0010\u0010\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u0012\u0004\b\u0014\u0010\u0004\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/StringOrObjectSerializer;", "Lbk/c;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/StringOrObject;", "<init>", "()V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/StringOrObject;", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/StringOrObject;)V", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "getDescriptor$annotations", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class StringOrObjectSerializer implements p044bk.c<com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.StringOrObject> {
    public static final int $stable = 0;
    public static final com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.StringOrObjectSerializer INSTANCE = null;
    private static final p088dk.e descriptor = null;

    static {
            com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.StringOrObjectSerializer r0 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.StringOrObjectSerializer
            r0.<init>()
            com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.StringOrObjectSerializer.INSTANCE = r0
            dk.c$b r0 = dk.c.b.f56951a
            r1 = 0
            dk.e[] r1 = new p088dk.e[r1]
            Vb.N r2 = new Vb.N
            r3 = 4
            r2.<init>(r3)
            java.lang.String r3 = "StringOrObject"
            dk.f r0 = p088dk.h.c(r3, r0, r1, r2)
            com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.StringOrObjectSerializer.descriptor = r0
            r0 = 8
            com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.StringOrObjectSerializer.$stable = r0
            return
    }

    private StringOrObjectSerializer() {
            r0 = this;
            r0.<init>()
            return
    }

    public static /* synthetic */ void getDescriptor$annotations() {
            return
    }

    @Override // p044bk.b
    public com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.StringOrObject deserialize(ek.c r3) {
            r2 = this;
            java.lang.String r2 = "decoder"
            kotlin.jvm.internal.l.g(r3, r2)
            boolean r2 = r3 instanceof gk.k
            if (r2 == 0) goto Lc
            gk.k r3 = (gk.k) r3
            goto Ld
        Lc:
            r3 = 0
        Ld:
            if (r3 == 0) goto L58
            gk.l r2 = r3.A()
            boolean r0 = r2 instanceof gk.B
            if (r0 == 0) goto L2a
            r0 = r2
            gk.B r0 = (gk.B) r0
            boolean r1 = r0.f()
            if (r1 == 0) goto L2a
            com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.StringOrObject$StringValue r2 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.StringOrObject$StringValue
            java.lang.String r3 = r0.d()
            r2.<init>(r3)
            return r2
        L2a:
            boolean r0 = r2 instanceof gk.y
            if (r0 == 0) goto L44
            com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.StringOrObject$ObjectValue r0 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.StringOrObject$ObjectValue
            gk.c r3 = r3.g()
            gk.y$a r1 = gk.y.Companion
            bk.c r1 = r1.serializer()
            java.lang.Object r2 = r3.a(r1, r2)
            gk.y r2 = (gk.y) r2
            r0.<init>(r2)
            return r0
        L44:
            bk.i r3 = new bk.i
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Unexpected JSON element type: "
            r0.<init>(r1)
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            r3.<init>(r2)
            throw r3
        L58:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "This serializer can be used only with Json"
            r2.<init>(r3)
            throw r2
    }

    @Override // p044bk.b
    public /* bridge */ /* synthetic */ java.lang.Object deserialize(ek.c r1) {
            r0 = this;
            com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.StringOrObject r0 = r0.deserialize(r1)
            return r0
    }

    @Override // p044bk.j, p044bk.b
    public p088dk.e getDescriptor() {
            r0 = this;
            dk.e r0 = com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.StringOrObjectSerializer.descriptor
            return r0
    }

    public void serialize(ek.d r2, com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.StringOrObject r3) {
            r1 = this;
            java.lang.String r1 = "encoder"
            kotlin.jvm.internal.l.g(r2, r1)
            java.lang.String r1 = "value"
            kotlin.jvm.internal.l.g(r3, r1)
            boolean r1 = r2 instanceof gk.p
            if (r1 == 0) goto L11
            gk.p r2 = (gk.p) r2
            goto L12
        L11:
            r2 = 0
        L12:
            if (r2 == 0) goto L48
            boolean r1 = r3 instanceof com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.StringOrObject.StringValue
            if (r1 == 0) goto L26
            com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.StringOrObject$StringValue r3 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.StringOrObject.StringValue) r3
            java.lang.String r1 = r3.getContent()
            gk.B r1 = gk.m.c(r1)
            r2.E(r1)
            return
        L26:
            boolean r1 = r3 instanceof com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.StringOrObject.ObjectValue
            if (r1 == 0) goto L42
            gk.c r1 = r2.g()
            gk.y$a r0 = gk.y.Companion
            bk.c r0 = r0.serializer()
            com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.StringOrObject$ObjectValue r3 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.StringOrObject.ObjectValue) r3
            gk.y r3 = r3.getContent()
            gk.l r1 = r1.c(r0, r3)
            r2.E(r1)
            return
        L42:
            ai.n r1 = new ai.n
            r1.<init>()
            throw r1
        L48:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "This serializer can be used only with Json"
            r1.<init>(r2)
            throw r1
    }

    @Override // p044bk.j
    public /* bridge */ /* synthetic */ void serialize(ek.d r1, java.lang.Object r2) {
            r0 = this;
            com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.StringOrObject r2 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.StringOrObject) r2
            r0.serialize(r1, r2)
            return
    }
}
