package p476Wi;

import bj.C10088a;
import kotlin.jvm.internal.C19981l;
import p395Si.C6216i;
import p515Yi.C8011p;
import p838qj.InterfaceC22863s;
import p903uj.AbstractC23547H;
import p903uj.AbstractC23607z;
import p903uj.C23542C;
import p938wj.C24724l;
import p938wj.EnumC24723k;

/* JADX INFO: renamed from: Wi.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C7501o implements InterfaceC22863s {

    /* JADX INFO: renamed from: a */
    public static final C7501o f25469a = new C7501o();

    @Override // p838qj.InterfaceC22863s
    /* JADX INFO: renamed from: a */
    public final AbstractC23607z mo9953a(C8011p proto, String flexibleId, AbstractC23547H lowerBound, AbstractC23547H upperBound) {
        C19981l.m26525g(proto, "proto");
        C19981l.m26525g(flexibleId, "flexibleId");
        C19981l.m26525g(lowerBound, "lowerBound");
        C19981l.m26525g(upperBound, "upperBound");
        if (flexibleId.equals("kotlin.jvm.PlatformType")) {
            return proto.m24423g(C10088a.f36828g) ? new C6216i(lowerBound, upperBound) : C23542C.m29868a(lowerBound, upperBound);
        }
        return C24724l.m30716c(EnumC24723k.ERROR_FLEXIBLE_TYPE, flexibleId, lowerBound.toString(), upperBound.toString());
    }
}
