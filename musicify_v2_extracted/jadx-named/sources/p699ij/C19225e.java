package p699ij;

import java.util.Arrays;
import kotlin.jvm.internal.C19981l;
import p040Bi.AbstractC0422m;
import p040Bi.EnumC0425p;
import p106Ei.InterfaceC1108D;
import p903uj.AbstractC23607z;

/* JADX INFO: renamed from: ij.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C19225e extends AbstractC19238r {
    @Override // p699ij.AbstractC19227g
    /* JADX INFO: renamed from: a */
    public final AbstractC23607z mo25599a(InterfaceC1108D module) {
        C19981l.m26525g(module, "module");
        AbstractC0422m abstractC0422mMo1816j = module.mo1816j();
        abstractC0422mMo1816j.getClass();
        return abstractC0422mMo1816j.m787t(EnumC0425p.CHAR);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p699ij.AbstractC19227g
    public final String toString() {
        String strValueOf;
        T t9 = this.f61473a;
        Integer numValueOf = Integer.valueOf(((Character) t9).charValue());
        char cCharValue = ((Character) t9).charValue();
        switch (cCharValue) {
            case '\b':
                strValueOf = "\\b";
                break;
            case '\t':
                strValueOf = "\\t";
                break;
            case '\n':
                strValueOf = "\\n";
                break;
            case 11:
            default:
                byte type = (byte) Character.getType(cCharValue);
                strValueOf = (type != 0 && type != 13 && type != 14 && type != 15 && type != 16 && type != 18 && type != 19) ? String.valueOf(cCharValue) : "?";
                break;
            case '\f':
                strValueOf = "\\f";
                break;
            case '\r':
                strValueOf = "\\r";
                break;
        }
        return String.format("\\u%04X ('%s')", Arrays.copyOf(new Object[]{numValueOf, strValueOf}, 2));
    }
}
