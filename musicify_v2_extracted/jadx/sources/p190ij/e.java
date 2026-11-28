package p190ij;

import Bi.m;
import Bi.p;
import Ei.D;
import java.util.Arrays;
import kotlin.jvm.internal.l;
import p426uj.AbstractC6333z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e extends r {
    @Override // p190ij.g
    public final AbstractC6333z a(D module) {
        l.g(module, "module");
        m mVarJ = module.j();
        mVarJ.getClass();
        return mVarJ.t(p.CHAR);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p190ij.g
    public final String toString() {
        String strValueOf;
        T t9 = this.f59905a;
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
