package com.google.android.gms.internal.play_billing;

import com.google.android.gms.internal.play_billing.AbstractC4802p1;
import com.google.android.gms.internal.play_billing.C4786l1;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.l1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C4786l1<MessageType extends com.google.android.gms.internal.play_billing.AbstractC4802p1<MessageType, BuilderType>, BuilderType extends com.google.android.gms.internal.play_billing.C4786l1<MessageType, BuilderType>> extends com.google.android.gms.internal.play_billing.I0<MessageType, BuilderType> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.gms.internal.play_billing.AbstractC4802p1 f54126a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.google.android.gms.internal.play_billing.AbstractC4802p1 f54127b;

    public C4786l1(MessageType r2) {
            r1 = this;
            r1.<init>()
            r1.f54126a = r2
            boolean r0 = r2.g()
            if (r0 != 0) goto L12
            com.google.android.gms.internal.play_billing.p1 r2 = r2.o()
            r1.f54127b = r2
            return
        L12:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "Default instance must be immutable."
            r1.<init>(r2)
            throw r1
    }

    public final MessageType b() {
            r1 = this;
            com.google.android.gms.internal.play_billing.p1 r1 = r1.c()
            r1.getClass()
            r0 = 1
            boolean r0 = com.google.android.gms.internal.play_billing.AbstractC4802p1.h(r1, r0)
            if (r0 == 0) goto Lf
            return r1
        Lf:
            com.google.android.gms.internal.play_billing.e2 r1 = new com.google.android.gms.internal.play_billing.e2
            r1.<init>()
            throw r1
    }

    public final MessageType c() {
            r1 = this;
            com.google.android.gms.internal.play_billing.p1 r0 = r1.f54127b
            boolean r0 = r0.g()
            if (r0 != 0) goto Lb
            com.google.android.gms.internal.play_billing.p1 r1 = r1.f54127b
            return r1
        Lb:
            com.google.android.gms.internal.play_billing.p1 r0 = r1.f54127b
            r0.s()
            com.google.android.gms.internal.play_billing.p1 r1 = r1.f54127b
            return r1
    }

    public final java.lang.Object clone() throws java.lang.CloneNotSupportedException {
            r2 = this;
            com.google.android.gms.internal.play_billing.p1 r0 = r2.f54126a
            r1 = 5
            java.lang.Object r0 = r0.i(r1)
            com.google.android.gms.internal.play_billing.l1 r0 = (com.google.android.gms.internal.play_billing.C4786l1) r0
            com.google.android.gms.internal.play_billing.p1 r2 = r2.c()
            r0.f54127b = r2
            return r0
    }

    public final void e() {
            r1 = this;
            com.google.android.gms.internal.play_billing.p1 r0 = r1.f54127b
            boolean r0 = r0.g()
            if (r0 != 0) goto Lb
            r1.f()
        Lb:
            return
    }

    public final void f() {
            r4 = this;
            com.google.android.gms.internal.play_billing.p1 r0 = r4.f54126a
            com.google.android.gms.internal.play_billing.p1 r0 = r0.o()
            com.google.android.gms.internal.play_billing.p1 r1 = r4.f54127b
            com.google.android.gms.internal.play_billing.Q1 r2 = com.google.android.gms.internal.play_billing.Q1.f54018b
            java.lang.Class r3 = r0.getClass()
            com.google.android.gms.internal.play_billing.T1 r2 = r2.a(r3)
            r2.b(r0, r1)
            r4.f54127b = r0
            return
    }
}
