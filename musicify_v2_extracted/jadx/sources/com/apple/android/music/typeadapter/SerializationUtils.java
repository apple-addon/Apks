package com.apple.android.music.typeadapter;

import ek.d;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p020ai.q;
import p020ai.r;
import p044bk.c;
import p088dk.e;
import p088dk.h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/apple/android/music/typeadapter/SerializationUtils;", "", "<init>", "()V", "AnyValueSerializer", "SV_DataModel_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SerializationUtils {

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0010\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/apple/android/music/typeadapter/SerializationUtils$AnyValueSerializer;", "Lbk/c;", "", "<init>", "()V", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Ljava/lang/Object;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Ljava/lang/Object;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "SV_DataModel_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class AnyValueSerializer implements c<Object> {
        public static final AnyValueSerializer INSTANCE = new AnyValueSerializer();
        private static final e descriptor = h.b("Any", new e[0]);

        private AnyValueSerializer() {
        }

        @Override // p044bk.b
        public Object deserialize(ek.c decoder) {
            Object objA;
            Object objA2;
            Object objA3;
            Object objA4;
            Object objA5;
            l.g(decoder, "decoder");
            try {
                objA = decoder.p0();
            } catch (Throwable th2) {
                objA = r.a(th2);
            }
            if (q.a(objA) == null) {
                return objA;
            }
            try {
                objA2 = Integer.valueOf(decoder.B());
            } catch (Throwable th3) {
                objA2 = r.a(th3);
            }
            if (q.a(objA2) == null) {
                return objA2;
            }
            try {
                objA3 = Double.valueOf(decoder.X());
            } catch (Throwable th4) {
                objA3 = r.a(th4);
            }
            if (q.a(objA3) == null) {
                return objA3;
            }
            try {
                objA4 = Boolean.valueOf(decoder.d0());
            } catch (Throwable th5) {
                objA4 = r.a(th5);
            }
            if (q.a(objA4) == null) {
                return objA4;
            }
            try {
                objA5 = Long.valueOf(decoder.I());
            } catch (Throwable th6) {
                objA5 = r.a(th6);
            }
            return q.a(objA5) == null ? objA5 : decoder.p0();
        }

        @Override // p044bk.j, p044bk.b
        public e getDescriptor() {
            return descriptor;
        }

        @Override // p044bk.j
        public void serialize(d encoder, Object value) {
            l.g(encoder, "encoder");
            l.g(value, "value");
            if (value instanceof String) {
                encoder.D0((String) value);
                return;
            }
            if (value instanceof Integer) {
                encoder.x0(((Number) value).intValue());
                return;
            }
            if (value instanceof Double) {
                encoder.r(((Number) value).doubleValue());
                return;
            }
            if (value instanceof Boolean) {
                encoder.h0(((Boolean) value).booleanValue());
            } else if (value instanceof Long) {
                encoder.T(((Number) value).longValue());
            } else {
                encoder.D0(value.toString());
            }
        }
    }
}
