package com.google.android.gms.internal.cast;

import com.google.android.gms.internal.cast.H6;
import com.google.android.gms.internal.cast.K6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class H6<MessageType extends K6<MessageType, BuilderType>, BuilderType extends H6<MessageType, BuilderType>> extends AbstractC4423i6<MessageType, BuilderType> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final K6 f52921a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public K6 f52922b;

    public H6(MessageType messagetype) {
        this.f52921a = messagetype;
        if (messagetype.m()) {
            throw new IllegalArgumentException("Default instance must be immutable.");
        }
        this.f52922b = (K6) messagetype.l(4, null);
    }

    public final Object clone() throws CloneNotSupportedException {
        H6 h10 = (H6) this.f52921a.l(5, null);
        h10.f52922b = f();
        return h10;
    }

    public final void e() {
        if (this.f52922b.m()) {
            return;
        }
        K6 k10 = (K6) this.f52921a.l(4, null);
        o7.f53234c.a(k10.getClass()).c(k10, this.f52922b);
        this.f52922b = k10;
    }

    public final MessageType f() {
        if (!this.f52922b.m()) {
            return (MessageType) this.f52922b;
        }
        K6 k10 = this.f52922b;
        k10.getClass();
        o7.f53234c.a(k10.getClass()).h(k10);
        k10.n();
        return (MessageType) this.f52922b;
    }

    public final MessageType g() {
        E3 e10 = (MessageType) f();
        e10.getClass();
        boolean z10 = true;
        byte bByteValue = ((Byte) e10.l(1, null)).byteValue();
        if (bByteValue != 1) {
            if (bByteValue == 0) {
                z10 = false;
            } else {
                boolean zG = o7.f53234c.a(e10.getClass()).g(e10);
                e10.l(2, true == zG ? e10 : null);
                z10 = zG;
            }
        }
        if (z10) {
            return e10;
        }
        throw new p020ai.n("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }
}
