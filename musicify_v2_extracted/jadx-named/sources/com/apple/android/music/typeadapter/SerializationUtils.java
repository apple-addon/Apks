package com.apple.android.music.typeadapter;

import ai.C8540q;
import ai.C8541r;
import dk.C18180h;
import dk.InterfaceC18177e;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p569bk.InterfaceC10091c;
import p627ek.InterfaceC18340c;
import p627ek.InterfaceC18341d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m26487d2 = {"Lcom/apple/android/music/typeadapter/SerializationUtils;", "", "<init>", "()V", "AnyValueSerializer", "SV_DataModel_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class SerializationUtils {

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0010\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m26487d2 = {"Lcom/apple/android/music/typeadapter/SerializationUtils$AnyValueSerializer;", "Lbk/c;", "", "<init>", "()V", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Ljava/lang/Object;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Ljava/lang/Object;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "SV_DataModel_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class AnyValueSerializer implements InterfaceC10091c<Object> {
        public static final AnyValueSerializer INSTANCE = new AnyValueSerializer();
        private static final InterfaceC18177e descriptor = C18180h.m24205b("Any", new InterfaceC18177e[0]);

        private AnyValueSerializer() {
        }

        @Override // p569bk.InterfaceC10090b
        public Object deserialize(InterfaceC18340c decoder) {
            Object objM11033a;
            Object objM11033a2;
            Object objM11033a3;
            Object objM11033a4;
            Object objM11033a5;
            C19981l.m26525g(decoder, "decoder");
            try {
                objM11033a = decoder.mo1954p0();
            } catch (Throwable th2) {
                objM11033a = C8541r.m11033a(th2);
            }
            if (C8540q.m11032a(objM11033a) == null) {
                return objM11033a;
            }
            try {
                objM11033a2 = Integer.valueOf(decoder.mo1925B());
            } catch (Throwable th3) {
                objM11033a2 = C8541r.m11033a(th3);
            }
            if (C8540q.m11032a(objM11033a2) == null) {
                return objM11033a2;
            }
            try {
                objM11033a3 = Double.valueOf(decoder.mo1937X());
            } catch (Throwable th4) {
                objM11033a3 = C8541r.m11033a(th4);
            }
            if (C8540q.m11032a(objM11033a3) == null) {
                return objM11033a3;
            }
            try {
                objM11033a4 = Boolean.valueOf(decoder.mo1940d0());
            } catch (Throwable th5) {
                objM11033a4 = C8541r.m11033a(th5);
            }
            if (C8540q.m11032a(objM11033a4) == null) {
                return objM11033a4;
            }
            try {
                objM11033a5 = Long.valueOf(decoder.mo1929I());
            } catch (Throwable th6) {
                objM11033a5 = C8541r.m11033a(th6);
            }
            return C8540q.m11032a(objM11033a5) == null ? objM11033a5 : decoder.mo1954p0();
        }

        @Override // p569bk.InterfaceC10098j, p569bk.InterfaceC10090b
        public InterfaceC18177e getDescriptor() {
            return descriptor;
        }

        @Override // p569bk.InterfaceC10098j
        public void serialize(InterfaceC18341d encoder, Object value) {
            C19981l.m26525g(encoder, "encoder");
            C19981l.m26525g(value, "value");
            if (value instanceof String) {
                encoder.mo3426D0((String) value);
                return;
            }
            if (value instanceof Integer) {
                encoder.mo3461x0(((Number) value).intValue());
                return;
            }
            if (value instanceof Double) {
                encoder.mo3455r(((Number) value).doubleValue());
                return;
            }
            if (value instanceof Boolean) {
                encoder.mo3441h0(((Boolean) value).booleanValue());
            } else if (value instanceof Long) {
                encoder.mo3432T(((Number) value).longValue());
            } else {
                encoder.mo3426D0(value.toString());
            }
        }
    }
}
