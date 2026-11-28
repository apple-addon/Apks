package com.google.android.gms.internal.cast;

import com.google.android.gms.internal.cast.H6;
import com.google.android.gms.internal.cast.K6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class H6<MessageType extends com.google.android.gms.internal.cast.K6<MessageType, BuilderType>, BuilderType extends com.google.android.gms.internal.cast.H6<MessageType, BuilderType>> extends com.google.android.gms.internal.cast.AbstractC4423i6<MessageType, BuilderType> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.gms.internal.cast.K6 f52921a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.google.android.gms.internal.cast.K6 f52922b;

    public H6(MessageType r3) {
            r2 = this;
            r2.<init>()
            r2.f52921a = r3
            boolean r0 = r3.m()
            if (r0 != 0) goto L16
            r0 = 4
            r1 = 0
            java.lang.Object r3 = r3.l(r0, r1)
            com.google.android.gms.internal.cast.K6 r3 = (com.google.android.gms.internal.cast.K6) r3
            r2.f52922b = r3
            return
        L16:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "Default instance must be immutable."
            r2.<init>(r3)
            throw r2
    }

    public final java.lang.Object clone() throws java.lang.CloneNotSupportedException {
            r3 = this;
            com.google.android.gms.internal.cast.K6 r0 = r3.f52921a
            r1 = 5
            r2 = 0
            java.lang.Object r0 = r0.l(r1, r2)
            com.google.android.gms.internal.cast.H6 r0 = (com.google.android.gms.internal.cast.H6) r0
            com.google.android.gms.internal.cast.K6 r3 = r3.f()
            r0.f52922b = r3
            return r0
    }

    public final void e() {
            r4 = this;
            com.google.android.gms.internal.cast.K6 r0 = r4.f52922b
            boolean r0 = r0.m()
            if (r0 != 0) goto L23
            r0 = 0
            com.google.android.gms.internal.cast.K6 r1 = r4.f52921a
            r2 = 4
            java.lang.Object r0 = r1.l(r2, r0)
            com.google.android.gms.internal.cast.K6 r0 = (com.google.android.gms.internal.cast.K6) r0
            com.google.android.gms.internal.cast.K6 r1 = r4.f52922b
            com.google.android.gms.internal.cast.o7 r2 = com.google.android.gms.internal.cast.o7.f53234c
            java.lang.Class r3 = r0.getClass()
            com.google.android.gms.internal.cast.r7 r2 = r2.a(r3)
            r2.c(r0, r1)
            r4.f52922b = r0
        L23:
            return
    }

    public final MessageType f() {
            r3 = this;
            com.google.android.gms.internal.cast.K6 r0 = r3.f52922b
            boolean r0 = r0.m()
            if (r0 != 0) goto Lb
            com.google.android.gms.internal.cast.K6 r3 = r3.f52922b
            return r3
        Lb:
            com.google.android.gms.internal.cast.K6 r0 = r3.f52922b
            r0.getClass()
            com.google.android.gms.internal.cast.o7 r1 = com.google.android.gms.internal.cast.o7.f53234c
            java.lang.Class r2 = r0.getClass()
            com.google.android.gms.internal.cast.r7 r1 = r1.a(r2)
            r1.h(r0)
            r0.n()
            com.google.android.gms.internal.cast.K6 r3 = r3.f52922b
            return r3
    }

    public final MessageType g() {
            r4 = this;
            com.google.android.gms.internal.cast.K6 r4 = r4.f()
            r4.getClass()
            r0 = 1
            r1 = 0
            java.lang.Object r2 = r4.l(r0, r1)
            java.lang.Byte r2 = (java.lang.Byte) r2
            byte r2 = r2.byteValue()
            if (r2 != r0) goto L16
            goto L31
        L16:
            if (r2 != 0) goto L1a
            r0 = 0
            goto L31
        L1a:
            com.google.android.gms.internal.cast.o7 r2 = com.google.android.gms.internal.cast.o7.f53234c
            java.lang.Class r3 = r4.getClass()
            com.google.android.gms.internal.cast.r7 r2 = r2.a(r3)
            boolean r2 = r2.g(r4)
            if (r0 == r2) goto L2b
            goto L2c
        L2b:
            r1 = r4
        L2c:
            r0 = 2
            r4.l(r0, r1)
            r0 = r2
        L31:
            if (r0 == 0) goto L34
            return r4
        L34:
            ai.n r4 = new ai.n
            java.lang.String r0 = "Message was missing required fields.  (Lite runtime could not determine which fields were missing)."
            r4.<init>(r0)
            throw r4
    }
}
