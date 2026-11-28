package com.google.android.gms.internal.cast;

import ai.C8537n;
import com.google.android.gms.internal.cast.AbstractC16578K6;
import com.google.android.gms.internal.cast.C16554H6;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.H6 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C16554H6<MessageType extends AbstractC16578K6<MessageType, BuilderType>, BuilderType extends C16554H6<MessageType, BuilderType>> extends AbstractC16777i6<MessageType, BuilderType> {

    /* JADX INFO: renamed from: a */
    public final AbstractC16578K6 f54357a;

    /* JADX INFO: renamed from: b */
    public AbstractC16578K6 f54358b;

    public C16554H6(MessageType messagetype) {
        this.f54357a = messagetype;
        if (messagetype.m20423m()) {
            throw new IllegalArgumentException("Default instance must be immutable.");
        }
        this.f54358b = (AbstractC16578K6) messagetype.mo20368l(4, null);
    }

    public final Object clone() throws CloneNotSupportedException {
        C16554H6 c16554h6 = (C16554H6) this.f54357a.mo20368l(5, null);
        c16554h6.f54358b = m20397f();
        return c16554h6;
    }

    /* JADX INFO: renamed from: e */
    public final void m20396e() {
        if (this.f54358b.m20423m()) {
            return;
        }
        AbstractC16578K6 abstractC16578K6 = (AbstractC16578K6) this.f54357a.mo20368l(4, null);
        C16832o7.f54673c.m20632a(abstractC16578K6.getClass()).mo20605c(abstractC16578K6, this.f54358b);
        this.f54358b = abstractC16578K6;
    }

    /* JADX INFO: renamed from: f */
    public final MessageType m20397f() {
        if (!this.f54358b.m20423m()) {
            return (MessageType) this.f54358b;
        }
        AbstractC16578K6 abstractC16578K6 = this.f54358b;
        abstractC16578K6.getClass();
        C16832o7.f54673c.m20632a(abstractC16578K6.getClass()).mo20610h(abstractC16578K6);
        abstractC16578K6.m20424n();
        return (MessageType) this.f54358b;
    }

    /* JADX INFO: renamed from: g */
    public final MessageType m20398g() {
        C16527E3 c16527e3 = (MessageType) m20397f();
        c16527e3.getClass();
        boolean z10 = true;
        byte bByteValue = ((Byte) c16527e3.mo20368l(1, null)).byteValue();
        if (bByteValue != 1) {
            if (bByteValue == 0) {
                z10 = false;
            } else {
                boolean zMo20609g = C16832o7.f54673c.m20632a(c16527e3.getClass()).mo20609g(c16527e3);
                c16527e3.mo20368l(2, true == zMo20609g ? c16527e3 : null);
                z10 = zMo20609g;
            }
        }
        if (z10) {
            return c16527e3;
        }
        throw new C8537n("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }
}
