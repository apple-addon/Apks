package p231Ki;

import bi.C10085x;
import java.lang.reflect.Type;
import java.util.Collection;
import kotlin.jvm.internal.C19981l;
import p040Bi.EnumC0425p;
import p435Ui.InterfaceC6840a;
import p435Ui.InterfaceC6860u;
import p754lj.EnumC20409c;

/* JADX INFO: renamed from: Ki.E */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3350E extends AbstractC3352G implements InterfaceC6860u {

    /* JADX INFO: renamed from: a */
    public final Class<?> f11342a;

    /* JADX INFO: renamed from: b */
    public final C10085x f11343b = C10085x.f36819a;

    public C3350E(Class<?> cls) {
        this.f11342a = cls;
    }

    @Override // p231Ki.AbstractC3352G
    /* JADX INFO: renamed from: H */
    public final Type mo5230H() {
        return this.f11342a;
    }

    @Override // p435Ui.InterfaceC6843d
    public final Collection<InterfaceC6840a> getAnnotations() {
        return this.f11343b;
    }

    @Override // p435Ui.InterfaceC6860u
    public final EnumC0425p getType() {
        Class cls = Void.TYPE;
        Class<?> cls2 = this.f11342a;
        if (C19981l.m26521c(cls2, cls)) {
            return null;
        }
        return EnumC20409c.m26903g(cls2.getName()).m26906p();
    }
}
