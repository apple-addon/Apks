package com.apple.mediaservices.amsuikit.pageview.webcontainer.webview;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/apple/mediaservices/amsuikit/pageview/webcontainer/webview/WebJSError.$serializer", "Lfk/C;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/WebJSError;", "<init>", "()V", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/WebJSError;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/WebJSError;", "", "Lbk/c;", "childSerializers", "()[Lbk/c;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p020ai.InterfaceC2824d
public /* synthetic */ class WebJSError$$serializer implements fk.C<com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.WebJSError> {
    public static final int $stable = 0;
    public static final com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.WebJSError$$serializer INSTANCE = null;
    private static final p088dk.e descriptor = null;

    static {
            com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.WebJSError$$serializer r0 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.WebJSError$$serializer
            r0.<init>()
            com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.WebJSError$$serializer.INSTANCE = r0
            fk.b0 r1 = new fk.b0
            java.lang.String r2 = "com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.WebJSError"
            r3 = 6
            r1.<init>(r2, r0, r3)
            java.lang.String r0 = "type"
            r2 = 1
            r1.j(r0, r2)
            java.lang.String r0 = "code"
            r2 = 0
            r1.j(r0, r2)
            java.lang.String r0 = "domain"
            r1.j(r0, r2)
            java.lang.String r0 = "title"
            r1.j(r0, r2)
            java.lang.String r0 = "message"
            r1.j(r0, r2)
            java.lang.String r0 = "userInfo"
            r1.j(r0, r2)
            com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.WebJSError$$serializer.descriptor = r1
            r0 = 8
            com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.WebJSError$$serializer.$stable = r0
            return
    }

    private WebJSError$$serializer() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // fk.C
    public final p044bk.c<?>[] childSerializers() {
            r3 = this;
            r3 = 6
            bk.c[] r3 = new p044bk.c[r3]
            fk.o0 r0 = fk.o0.f58340a
            r1 = 0
            r3[r1] = r0
            fk.J r1 = fk.J.f58272a
            r2 = 1
            r3[r2] = r1
            r1 = 2
            r3[r1] = r0
            r1 = 3
            r3[r1] = r0
            r1 = 4
            r3[r1] = r0
            gk.A r0 = gk.A.f58892a
            r1 = 5
            r3[r1] = r0
            return r3
    }

    @Override // p044bk.b
    public final com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.WebJSError deserialize(ek.c r13) {
            r12 = this;
            java.lang.String r12 = "decoder"
            kotlin.jvm.internal.l.g(r13, r12)
            dk.e r12 = com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.WebJSError$$serializer.descriptor
            ek.a r13 = r13.e(r12)
            r0 = 1
            r1 = 0
            r2 = 0
            r4 = r1
            r6 = r4
            r5 = r2
            r7 = r5
            r8 = r7
            r9 = r8
            r10 = r9
            r2 = r0
        L16:
            if (r2 == 0) goto L5a
            int r3 = r13.v0(r12)
            switch(r3) {
                case -1: goto L58;
                case 0: goto L51;
                case 1: goto L4a;
                case 2: goto L42;
                case 3: goto L3a;
                case 4: goto L32;
                case 5: goto L25;
                default: goto L1f;
            }
        L1f:
            bk.k r12 = new bk.k
            r12.<init>(r3)
            throw r12
        L25:
            gk.A r3 = gk.A.f58892a
            r11 = 5
            java.lang.Object r3 = r13.i0(r12, r11, r3, r10)
            r10 = r3
            gk.y r10 = (gk.y) r10
            r4 = r4 | 32
            goto L16
        L32:
            r3 = 4
            java.lang.String r9 = r13.M(r12, r3)
            r4 = r4 | 16
            goto L16
        L3a:
            r3 = 3
            java.lang.String r8 = r13.M(r12, r3)
            r4 = r4 | 8
            goto L16
        L42:
            r3 = 2
            java.lang.String r7 = r13.M(r12, r3)
            r4 = r4 | 4
            goto L16
        L4a:
            int r6 = r13.C(r12, r0)
            r4 = r4 | 2
            goto L16
        L51:
            java.lang.String r5 = r13.M(r12, r1)
            r4 = r4 | 1
            goto L16
        L58:
            r2 = r1
            goto L16
        L5a:
            r13.c(r12)
            com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.WebJSError r3 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.WebJSError
            r11 = 0
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11)
            return r3
    }

    @Override // p044bk.b
    public /* bridge */ /* synthetic */ java.lang.Object deserialize(ek.c r1) {
            r0 = this;
            com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.WebJSError r0 = r0.deserialize(r1)
            return r0
    }

    @Override // p044bk.j, p044bk.b
    public final p088dk.e getDescriptor() {
            r0 = this;
            dk.e r0 = com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.WebJSError$$serializer.descriptor
            return r0
    }

    public final void serialize(ek.d r1, com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.WebJSError r2) {
            r0 = this;
            java.lang.String r0 = "encoder"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r2, r0)
            dk.e r0 = com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.WebJSError$$serializer.descriptor
            ek.b r1 = r1.mo562e(r0)
            com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.WebJSError.write$Self$AMSUIKit_release(r2, r1, r0)
            r1.c(r0)
            return
    }

    @Override // p044bk.j
    public /* bridge */ /* synthetic */ void serialize(ek.d r1, java.lang.Object r2) {
            r0 = this;
            com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.WebJSError r2 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.WebJSError) r2
            r0.serialize(r1, r2)
            return
    }

    @Override // fk.C
    public /* bridge */ /* synthetic */ p044bk.c[] typeParametersSerializers() {
            r0 = this;
            bk.c<?>[] r0 = fk.C4960c0.f58308a
            return r0
    }
}
