package com.google.android.gms.internal.play_billing;

import com.google.android.gms.internal.play_billing.AbstractC4802p1;
import com.google.android.gms.internal.play_billing.C4786l1;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.l1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C4786l1<MessageType extends AbstractC4802p1<MessageType, BuilderType>, BuilderType extends C4786l1<MessageType, BuilderType>> extends I0<MessageType, BuilderType> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC4802p1 f54126a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public AbstractC4802p1 f54127b;

    public C4786l1(MessageType messagetype) {
        this.f54126a = messagetype;
        if (messagetype.g()) {
            throw new IllegalArgumentException("Default instance must be immutable.");
        }
        this.f54127b = messagetype.o();
    }

    public final MessageType b() {
        MessageType messagetype = (MessageType) c();
        messagetype.getClass();
        if (AbstractC4802p1.h(messagetype, true)) {
            return messagetype;
        }
        throw new C4759e2();
    }

    public final MessageType c() {
        if (!this.f54127b.g()) {
            return (MessageType) this.f54127b;
        }
        this.f54127b.s();
        return (MessageType) this.f54127b;
    }

    public final Object clone() throws CloneNotSupportedException {
        C4786l1 c4786l1 = (C4786l1) this.f54126a.i(5);
        c4786l1.f54127b = c();
        return c4786l1;
    }

    public final void e() {
        if (this.f54127b.g()) {
            return;
        }
        f();
    }

    public final void f() {
        AbstractC4802p1 abstractC4802p1O = this.f54126a.o();
        Q1.f54018b.a(abstractC4802p1O.getClass()).b(abstractC4802p1O, this.f54127b);
        this.f54127b = abstractC4802p1O;
    }
}
