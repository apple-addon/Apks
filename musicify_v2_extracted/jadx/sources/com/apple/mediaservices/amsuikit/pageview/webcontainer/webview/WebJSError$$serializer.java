package com.apple.mediaservices.amsuikit.pageview.webcontainer.webview;

import ek.a;
import ek.b;
import ek.d;
import fk.C;
import fk.C4958b0;
import fk.C4960c0;
import fk.J;
import fk.k0;
import fk.o0;
import gk.A;
import gk.y;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p020ai.InterfaceC2824d;
import p044bk.c;
import p044bk.k;
import p088dk.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/apple/mediaservices/amsuikit/pageview/webcontainer/webview/WebJSError.$serializer", "Lfk/C;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/WebJSError;", "<init>", "()V", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/WebJSError;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/WebJSError;", "", "Lbk/c;", "childSerializers", "()[Lbk/c;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@InterfaceC2824d
public /* synthetic */ class WebJSError$$serializer implements C<WebJSError> {
    public static final int $stable;
    public static final WebJSError$$serializer INSTANCE;
    private static final e descriptor;

    static {
        WebJSError$$serializer webJSError$$serializer = new WebJSError$$serializer();
        INSTANCE = webJSError$$serializer;
        C4958b0 c4958b0 = new C4958b0("com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.WebJSError", webJSError$$serializer, 6);
        c4958b0.j("type", true);
        c4958b0.j("code", false);
        c4958b0.j("domain", false);
        c4958b0.j("title", false);
        c4958b0.j("message", false);
        c4958b0.j("userInfo", false);
        descriptor = c4958b0;
        $stable = 8;
    }

    private WebJSError$$serializer() {
    }

    @Override // fk.C
    public final c<?>[] childSerializers() {
        o0 o0Var = o0.f58340a;
        return new c[]{o0Var, J.f58272a, o0Var, o0Var, o0Var, A.f58892a};
    }

    @Override // p044bk.b
    public final WebJSError deserialize(ek.c decoder) {
        l.g(decoder, "decoder");
        e eVar = descriptor;
        a aVarE = decoder.e(eVar);
        int i10 = 0;
        int iC = 0;
        String strM = null;
        String strM2 = null;
        String strM3 = null;
        String strM4 = null;
        y yVar = null;
        boolean z10 = true;
        while (z10) {
            int iV0 = aVarE.v0(eVar);
            switch (iV0) {
                case -1:
                    z10 = false;
                    break;
                case 0:
                    strM = aVarE.M(eVar, 0);
                    i10 |= 1;
                    break;
                case 1:
                    iC = aVarE.C(eVar, 1);
                    i10 |= 2;
                    break;
                case 2:
                    strM2 = aVarE.M(eVar, 2);
                    i10 |= 4;
                    break;
                case 3:
                    strM3 = aVarE.M(eVar, 3);
                    i10 |= 8;
                    break;
                case 4:
                    strM4 = aVarE.M(eVar, 4);
                    i10 |= 16;
                    break;
                case 5:
                    yVar = (y) aVarE.i0(eVar, 5, A.f58892a, yVar);
                    i10 |= 32;
                    break;
                default:
                    throw new k(iV0);
            }
        }
        aVarE.c(eVar);
        return new WebJSError(i10, strM, iC, strM2, strM3, strM4, yVar, (k0) null);
    }

    @Override // p044bk.j, p044bk.b
    public final e getDescriptor() {
        return descriptor;
    }

    @Override // p044bk.j
    public final void serialize(d encoder, WebJSError value) {
        l.g(encoder, "encoder");
        l.g(value, "value");
        e eVar = descriptor;
        b bVarMo562e = encoder.mo562e(eVar);
        WebJSError.write$Self$AMSUIKit_release(value, bVarMo562e, eVar);
        bVarMo562e.c(eVar);
    }

    @Override // fk.C
    public /* bridge */ /* synthetic */ c[] typeParametersSerializers() {
        return C4960c0.f58308a;
    }
}
