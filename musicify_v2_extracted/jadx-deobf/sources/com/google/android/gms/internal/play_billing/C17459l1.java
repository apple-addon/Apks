package com.google.android.gms.internal.play_billing;

import com.google.android.gms.internal.play_billing.AbstractC17479p1;
import com.google.android.gms.internal.play_billing.C17459l1;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.l1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C17459l1<MessageType extends AbstractC17479p1<MessageType, BuilderType>, BuilderType extends C17459l1<MessageType, BuilderType>> extends AbstractC17332I0<MessageType, BuilderType> {

    /* JADX INFO: renamed from: a */
    public final AbstractC17479p1 f55571a;

    /* JADX INFO: renamed from: b */
    public AbstractC17479p1 f55572b;

    public C17459l1(MessageType messagetype) {
        this.f55571a = messagetype;
        if (messagetype.m22134g()) {
            throw new IllegalArgumentException("Default instance must be immutable.");
        }
        this.f55572b = messagetype.m22137o();
    }

    /* JADX INFO: renamed from: b */
    public final MessageType m22110b() {
        MessageType messagetype = (MessageType) m22111c();
        messagetype.getClass();
        if (AbstractC17479p1.m22128h(messagetype, true)) {
            return messagetype;
        }
        throw new C17425e2();
    }

    /* JADX INFO: renamed from: c */
    public final MessageType m22111c() {
        if (!this.f55572b.m22134g()) {
            return (MessageType) this.f55572b;
        }
        this.f55572b.m22138s();
        return (MessageType) this.f55572b;
    }

    public final Object clone() throws CloneNotSupportedException {
        C17459l1 c17459l1 = (C17459l1) this.f55571a.mo21773i(5);
        c17459l1.f55572b = m22111c();
        return c17459l1;
    }

    /* JADX INFO: renamed from: e */
    public final void m22112e() {
        if (this.f55572b.m22134g()) {
            return;
        }
        m22113f();
    }

    /* JADX INFO: renamed from: f */
    public final void m22113f() {
        AbstractC17479p1 abstractC17479p1M22137o = this.f55571a.m22137o();
        C17365Q1.f55463b.m21921a(abstractC17479p1M22137o.getClass()).mo21900b(abstractC17479p1M22137o, this.f55572b);
        this.f55572b = abstractC17479p1M22137o;
    }
}
