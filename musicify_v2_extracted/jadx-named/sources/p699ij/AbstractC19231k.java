package p699ij;

import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p106Ei.InterfaceC1108D;
import p903uj.AbstractC23607z;
import p938wj.C24724l;
import p938wj.EnumC24723k;

/* JADX INFO: renamed from: ij.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC19231k extends AbstractC19227g<Unit> {

    /* JADX INFO: renamed from: ij.k$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC19231k {

        /* JADX INFO: renamed from: b */
        public final String f61477b;

        public a(String str) {
            super(Unit.f64582a);
            this.f61477b = str;
        }

        @Override // p699ij.AbstractC19227g
        /* JADX INFO: renamed from: a */
        public final AbstractC23607z mo25599a(InterfaceC1108D module) {
            C19981l.m26525g(module, "module");
            return C24724l.m30716c(EnumC24723k.ERROR_CONSTANT_VALUE, this.f61477b);
        }

        @Override // p699ij.AbstractC19227g
        public final String toString() {
            return this.f61477b;
        }
    }

    @Override // p699ij.AbstractC19227g
    /* JADX INFO: renamed from: b */
    public final Unit mo25600b() {
        throw new UnsupportedOperationException();
    }
}
