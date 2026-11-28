package com.apple.android.music.typeadapter;

import com.apple.android.music.model.BaseResponse;
import dk.C18180h;
import dk.InterfaceC18177e;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p569bk.InterfaceC10091c;
import p627ek.InterfaceC18340c;
import p627ek.InterfaceC18341d;
import p660gk.AbstractC18803B;
import p660gk.AbstractC18817l;
import p660gk.C18818m;
import p660gk.C18828w;
import p660gk.InterfaceC18816k;
import p660gk.InterfaceC18821p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0010\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m26487d2 = {"Lcom/apple/android/music/typeadapter/StatusSerializer;", "Lbk/c;", "", "<init>", "()V", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Ljava/lang/Object;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Ljava/lang/Object;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "SV_DataModel_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class StatusSerializer implements InterfaceC10091c<Object> {
    public static final StatusSerializer INSTANCE = new StatusSerializer();
    private static final InterfaceC18177e descriptor = C18180h.m24205b("StatusType", new InterfaceC18177e[0]);

    private StatusSerializer() {
    }

    @Override // p569bk.InterfaceC10090b
    public Object deserialize(InterfaceC18340c decoder) {
        C19981l.m26525g(decoder, "decoder");
        InterfaceC18816k interfaceC18816k = decoder instanceof InterfaceC18816k ? (InterfaceC18816k) decoder : null;
        if (interfaceC18816k == null) {
            throw new IllegalStateException("This serializer can only be used with JSON");
        }
        AbstractC18817l abstractC18817lMo25057A = interfaceC18816k.mo25057A();
        if ((abstractC18817lMo25057A instanceof C18828w) || !(abstractC18817lMo25057A instanceof AbstractC18803B)) {
            return BaseResponse.SUCCESS;
        }
        AbstractC18803B abstractC18803B = (AbstractC18803B) abstractC18817lMo25057A;
        if (abstractC18803B.mo25049f()) {
            return abstractC18803B.mo25048d();
        }
        return C18818m.m25067i(abstractC18803B) != null ? Integer.valueOf(C18818m.m25066h(abstractC18803B)) : BaseResponse.SUCCESS;
    }

    @Override // p569bk.InterfaceC10098j, p569bk.InterfaceC10090b
    public InterfaceC18177e getDescriptor() {
        return descriptor;
    }

    @Override // p569bk.InterfaceC10098j
    public void serialize(InterfaceC18341d encoder, Object value) {
        AbstractC18803B abstractC18803BM25060b;
        C19981l.m26525g(encoder, "encoder");
        C19981l.m26525g(value, "value");
        InterfaceC18821p interfaceC18821p = encoder instanceof InterfaceC18821p ? (InterfaceC18821p) encoder : null;
        if (interfaceC18821p == null) {
            throw new IllegalStateException("This serializer can only be used with JSON");
        }
        if (value instanceof String) {
            abstractC18803BM25060b = C18818m.m25061c((String) value);
        } else {
            abstractC18803BM25060b = value instanceof Integer ? C18818m.m25060b((Number) value) : C18818m.m25061c(BaseResponse.SUCCESS);
        }
        interfaceC18821p.mo25075E(abstractC18803BM25060b);
    }
}
