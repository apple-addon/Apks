package com.apple.android.music.typeadapter;

import com.apple.android.music.model.BaseResponse;
import ek.d;
import gk.B;
import gk.k;
import gk.m;
import gk.p;
import gk.w;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p044bk.c;
import p088dk.e;
import p088dk.h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0010\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/apple/android/music/typeadapter/StatusSerializer;", "Lbk/c;", "", "<init>", "()V", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Ljava/lang/Object;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Ljava/lang/Object;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "SV_DataModel_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class StatusSerializer implements c<Object> {
    public static final StatusSerializer INSTANCE = new StatusSerializer();
    private static final e descriptor = h.b("StatusType", new e[0]);

    private StatusSerializer() {
    }

    @Override // p044bk.b
    public Object deserialize(ek.c decoder) {
        l.g(decoder, "decoder");
        k kVar = decoder instanceof k ? (k) decoder : null;
        if (kVar == null) {
            throw new IllegalStateException("This serializer can only be used with JSON");
        }
        gk.l lVarA = kVar.A();
        if ((lVarA instanceof w) || !(lVarA instanceof B)) {
            return BaseResponse.SUCCESS;
        }
        B b10 = (B) lVarA;
        if (b10.f()) {
            return b10.d();
        }
        return m.i(b10) != null ? Integer.valueOf(m.h(b10)) : BaseResponse.SUCCESS;
    }

    @Override // p044bk.j, p044bk.b
    public e getDescriptor() {
        return descriptor;
    }

    @Override // p044bk.j
    public void serialize(d encoder, Object value) {
        B b10;
        l.g(encoder, "encoder");
        l.g(value, "value");
        p pVar = encoder instanceof p ? (p) encoder : null;
        if (pVar == null) {
            throw new IllegalStateException("This serializer can only be used with JSON");
        }
        if (value instanceof String) {
            b10 = m.c((String) value);
        } else {
            b10 = value instanceof Integer ? m.b((Number) value) : m.c(BaseResponse.SUCCESS);
        }
        pVar.E(b10);
    }
}
