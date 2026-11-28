package com.apple.mediaservices.amsuikit.pageview.webcontainer.webview;

import com.apple.android.music.model.notifications.InappNotificationsDB;
import ek.a;
import ek.b;
import ek.d;
import fk.C;
import fk.C4958b0;
import fk.C4960c0;
import fk.o0;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p020ai.InterfaceC2824d;
import p044bk.c;
import p044bk.k;
import p088dk.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/apple/mediaservices/amsuikit/pageview/webcontainer/webview/PostMessage.$serializer", "Lfk/C;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/PostMessage;", "<init>", "()V", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/PostMessage;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/PostMessage;", "", "Lbk/c;", "childSerializers", "()[Lbk/c;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@InterfaceC2824d
public /* synthetic */ class PostMessage$$serializer implements C<PostMessage> {
    public static final int $stable;
    public static final PostMessage$$serializer INSTANCE;
    private static final e descriptor;

    static {
        PostMessage$$serializer postMessage$$serializer = new PostMessage$$serializer();
        INSTANCE = postMessage$$serializer;
        C4958b0 c4958b0 = new C4958b0("com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.PostMessage", postMessage$$serializer, 2);
        c4958b0.j(InappNotificationsDB.InappNotificationsEntry.COLUMN_NAME_COMMAND, false);
        c4958b0.j("data", false);
        descriptor = c4958b0;
        $stable = 8;
    }

    private PostMessage$$serializer() {
    }

    @Override // fk.C
    public final c<?>[] childSerializers() {
        return new c[]{o0.f58340a, StringOrObjectSerializer.INSTANCE};
    }

    @Override // p044bk.b
    public final PostMessage deserialize(ek.c decoder) {
        l.g(decoder, "decoder");
        e eVar = descriptor;
        a aVarE = decoder.e(eVar);
        boolean z10 = true;
        int i10 = 0;
        String strM = null;
        StringOrObject stringOrObject = null;
        while (z10) {
            int iV0 = aVarE.v0(eVar);
            if (iV0 == -1) {
                z10 = false;
            } else if (iV0 == 0) {
                strM = aVarE.M(eVar, 0);
                i10 |= 1;
            } else {
                if (iV0 != 1) {
                    throw new k(iV0);
                }
                stringOrObject = (StringOrObject) aVarE.i0(eVar, 1, StringOrObjectSerializer.INSTANCE, stringOrObject);
                i10 |= 2;
            }
        }
        aVarE.c(eVar);
        return new PostMessage(i10, strM, stringOrObject, null);
    }

    @Override // p044bk.j, p044bk.b
    public final e getDescriptor() {
        return descriptor;
    }

    @Override // p044bk.j
    public final void serialize(d encoder, PostMessage value) {
        l.g(encoder, "encoder");
        l.g(value, "value");
        e eVar = descriptor;
        b bVarMo562e = encoder.mo562e(eVar);
        PostMessage.write$Self$AMSUIKit_release(value, bVarMo562e, eVar);
        bVarMo562e.c(eVar);
    }

    @Override // fk.C
    public /* bridge */ /* synthetic */ c[] typeParametersSerializers() {
        return C4960c0.f58308a;
    }
}
