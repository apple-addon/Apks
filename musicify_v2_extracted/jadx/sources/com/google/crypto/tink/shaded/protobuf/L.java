package com.google.crypto.tink.shaded.protobuf;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class L implements K {
    @Override // com.google.crypto.tink.shaded.protobuf.K
    public final J a(Object obj, Object obj2) {
        J j10;
        J j11 = (J) obj;
        J j12 = (J) obj2;
        if (!j12.isEmpty()) {
            if (!j11.f55390a) {
                if (j11.isEmpty()) {
                    j10 = new J();
                } else {
                    j10 = new J(j11);
                    j10.f55390a = true;
                }
                j11 = j10;
            }
            j11.b();
            if (!j12.isEmpty()) {
                j11.putAll(j12);
            }
        }
        return j11;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.K
    public final void b(Object obj) {
        ((I) obj).getClass();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.K
    public final J c(Object obj) {
        return (J) obj;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.K
    public final J d(Object obj) {
        return (J) obj;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.K
    public final Object e(Object obj) {
        ((J) obj).f55390a = false;
        return obj;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.K
    public final int f(Object obj, int i10, Object obj2) {
        J j10 = (J) obj;
        I i11 = (I) obj2;
        if (j10.isEmpty()) {
            return 0;
        }
        Iterator it = j10.entrySet().iterator();
        if (!it.hasNext()) {
            return 0;
        }
        Map.Entry entry = (Map.Entry) it.next();
        entry.getKey();
        entry.getValue();
        i11.getClass();
        AbstractC4860k.q1(i10);
        throw null;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.K
    public final boolean g(Object obj) {
        return !((J) obj).f55390a;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.K
    public final J h() {
        J j10 = J.f55389b;
        if (j10.isEmpty()) {
            return new J();
        }
        J j11 = new J(j10);
        j11.f55390a = true;
        return j11;
    }
}
