package p312p1;

import M0.o;
import android.os.Binder;
import android.os.Parcelable;
import android.util.Size;
import android.util.SizeF;
import android.util.SparseArray;
import java.io.Serializable;
import p020ai.InterfaceC2826f;
import p506z0.C6955a1;
import p506z0.C7004v0;
import p506z0.G1;

/* JADX INFO: renamed from: p1.v0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5688v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Class<? extends Object>[] f68044a = {Serializable.class, Parcelable.class, String.class, SparseArray.class, Binder.class, Size.class, SizeF.class};

    public static final boolean a(Object obj) {
        if (obj instanceof o) {
            o oVar = (o) obj;
            if (oVar.b() == C7004v0.f86196a || oVar.b() == G1.f85886a || oVar.b() == C6955a1.f85997a) {
                T value = oVar.getValue();
                if (value == 0) {
                    return true;
                }
                return a(value);
            }
        } else {
            if ((obj instanceof InterfaceC2826f) && (obj instanceof Serializable)) {
                return false;
            }
            Class<? extends Object>[] clsArr = f68044a;
            for (int i10 = 0; i10 < 7; i10++) {
                if (clsArr[i10].isInstance(obj)) {
                    return true;
                }
            }
        }
        return false;
    }
}
