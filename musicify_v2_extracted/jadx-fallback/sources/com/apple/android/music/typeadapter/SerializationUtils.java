package com.apple.android.music.typeadapter;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/apple/android/music/typeadapter/SerializationUtils;", "", "<init>", "()V", "AnyValueSerializer", "SV_DataModel_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SerializationUtils {

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0010\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/apple/android/music/typeadapter/SerializationUtils$AnyValueSerializer;", "Lbk/c;", "", "<init>", "()V", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Ljava/lang/Object;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Ljava/lang/Object;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "SV_DataModel_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class AnyValueSerializer implements p044bk.c<java.lang.Object> {
        public static final com.apple.android.music.typeadapter.SerializationUtils.AnyValueSerializer INSTANCE = null;
        private static final p088dk.e descriptor = null;

        static {
                com.apple.android.music.typeadapter.SerializationUtils$AnyValueSerializer r0 = new com.apple.android.music.typeadapter.SerializationUtils$AnyValueSerializer
                r0.<init>()
                com.apple.android.music.typeadapter.SerializationUtils.AnyValueSerializer.INSTANCE = r0
                r0 = 0
                dk.e[] r0 = new p088dk.e[r0]
                java.lang.String r1 = "Any"
                dk.f r0 = p088dk.h.b(r1, r0)
                com.apple.android.music.typeadapter.SerializationUtils.AnyValueSerializer.descriptor = r0
                return
        }

        private AnyValueSerializer() {
                r0 = this;
                r0.<init>()
                return
        }

        @Override // p044bk.b
        public java.lang.Object deserialize(ek.c r3) {
                r2 = this;
                java.lang.String r2 = "decoder"
                kotlin.jvm.internal.l.g(r3, r2)
                java.lang.String r2 = r3.p0()     // Catch: java.lang.Throwable -> La
                goto Lf
            La:
                r2 = move-exception
                ai.q$a r2 = p020ai.r.a(r2)
            Lf:
                java.lang.Throwable r0 = p020ai.q.a(r2)
                if (r0 != 0) goto L16
                goto L6e
            L16:
                int r2 = r3.B()     // Catch: java.lang.Throwable -> L1f
                java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.Throwable -> L1f
                goto L24
            L1f:
                r2 = move-exception
                ai.q$a r2 = p020ai.r.a(r2)
            L24:
                java.lang.Throwable r0 = p020ai.q.a(r2)
                if (r0 != 0) goto L2b
                goto L6e
            L2b:
                double r0 = r3.X()     // Catch: java.lang.Throwable -> L34
                java.lang.Double r2 = java.lang.Double.valueOf(r0)     // Catch: java.lang.Throwable -> L34
                goto L39
            L34:
                r2 = move-exception
                ai.q$a r2 = p020ai.r.a(r2)
            L39:
                java.lang.Throwable r0 = p020ai.q.a(r2)
                if (r0 != 0) goto L40
                goto L6e
            L40:
                boolean r2 = r3.d0()     // Catch: java.lang.Throwable -> L49
                java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)     // Catch: java.lang.Throwable -> L49
                goto L4e
            L49:
                r2 = move-exception
                ai.q$a r2 = p020ai.r.a(r2)
            L4e:
                java.lang.Throwable r0 = p020ai.q.a(r2)
                if (r0 != 0) goto L55
                goto L6e
            L55:
                long r0 = r3.I()     // Catch: java.lang.Throwable -> L5e
                java.lang.Long r2 = java.lang.Long.valueOf(r0)     // Catch: java.lang.Throwable -> L5e
                goto L63
            L5e:
                r2 = move-exception
                ai.q$a r2 = p020ai.r.a(r2)
            L63:
                java.lang.Throwable r0 = p020ai.q.a(r2)
                if (r0 != 0) goto L6a
                goto L6e
            L6a:
                java.lang.String r2 = r3.p0()
            L6e:
                return r2
        }

        @Override // p044bk.j, p044bk.b
        public p088dk.e getDescriptor() {
                r0 = this;
                dk.e r0 = com.apple.android.music.typeadapter.SerializationUtils.AnyValueSerializer.descriptor
                return r0
        }

        @Override // p044bk.j
        public void serialize(ek.d r3, java.lang.Object r4) {
                r2 = this;
                java.lang.String r2 = "encoder"
                kotlin.jvm.internal.l.g(r3, r2)
                java.lang.String r2 = "value"
                kotlin.jvm.internal.l.g(r4, r2)
                boolean r2 = r4 instanceof java.lang.String
                if (r2 == 0) goto L14
                java.lang.String r4 = (java.lang.String) r4
                r3.D0(r4)
                return
            L14:
                boolean r2 = r4 instanceof java.lang.Integer
                if (r2 == 0) goto L22
                java.lang.Number r4 = (java.lang.Number) r4
                int r2 = r4.intValue()
                r3.x0(r2)
                return
            L22:
                boolean r2 = r4 instanceof java.lang.Double
                if (r2 == 0) goto L30
                java.lang.Number r4 = (java.lang.Number) r4
                double r0 = r4.doubleValue()
                r3.r(r0)
                return
            L30:
                boolean r2 = r4 instanceof java.lang.Boolean
                if (r2 == 0) goto L3e
                java.lang.Boolean r4 = (java.lang.Boolean) r4
                boolean r2 = r4.booleanValue()
                r3.h0(r2)
                return
            L3e:
                boolean r2 = r4 instanceof java.lang.Long
                if (r2 == 0) goto L4c
                java.lang.Number r4 = (java.lang.Number) r4
                long r0 = r4.longValue()
                r3.T(r0)
                return
            L4c:
                java.lang.String r2 = r4.toString()
                r3.D0(r2)
                return
        }
    }

    public SerializationUtils() {
            r0 = this;
            r0.<init>()
            return
    }
}
