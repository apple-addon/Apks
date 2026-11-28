package p808p1;

import ai.InterfaceC8529f;
import android.os.Binder;
import android.os.Parcelable;
import android.util.Size;
import android.util.SizeF;
import android.util.SparseArray;
import java.io.Serializable;
import p253M0.InterfaceC3582o;
import p984z0.C25525G1;
import p984z0.C25567a1;
import p984z0.C25629v0;

/* JADX INFO: renamed from: p1.v0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21492v0 {

    /* JADX INFO: renamed from: a */
    public static final Class<? extends Object>[] f69731a = {Serializable.class, Parcelable.class, String.class, SparseArray.class, Binder.class, Size.class, SizeF.class};

    /* JADX INFO: renamed from: a */
    public static final boolean m28203a(Object obj) {
        if (obj instanceof InterfaceC3582o) {
            InterfaceC3582o interfaceC3582o = (InterfaceC3582o) obj;
            if (interfaceC3582o.mo5551b() == C25629v0.f88111a || interfaceC3582o.mo5551b() == C25525G1.f87792a || interfaceC3582o.mo5551b() == C25567a1.f87906a) {
                T value = interfaceC3582o.getValue();
                if (value == 0) {
                    return true;
                }
                return m28203a(value);
            }
        } else {
            if ((obj instanceof InterfaceC8529f) && (obj instanceof Serializable)) {
                return false;
            }
            Class<? extends Object>[] clsArr = f69731a;
            for (int i10 = 0; i10 < 7; i10++) {
                if (clsArr[i10].isInstance(obj)) {
                    return true;
                }
            }
        }
        return false;
    }
}
