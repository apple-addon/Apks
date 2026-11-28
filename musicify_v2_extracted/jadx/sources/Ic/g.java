package Ic;

import Kc.v;
import android.content.Context;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g<T> implements m<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f7588b;

    @SafeVarargs
    public g(m<T>... mVarArr) {
        if (mVarArr.length == 0) {
            throw new IllegalArgumentException("MultiTransformation must contain at least one Transformation");
        }
        this.f7588b = Arrays.asList(mVarArr);
    }

    @Override // Ic.m
    public final v<T> a(Context context, v<T> vVar, int i10, int i11) {
        Iterator it = this.f7588b.iterator();
        v<T> vVar2 = vVar;
        while (it.hasNext()) {
            v<T> vVarA = ((m) it.next()).a(context, vVar2, i10, i11);
            if (vVar2 != null && !vVar2.equals(vVar) && !vVar2.equals(vVarA)) {
                vVar2.b();
            }
            vVar2 = vVarA;
        }
        return vVar2;
    }

    @Override // Ic.f
    public final void b(MessageDigest messageDigest) {
        Iterator it = this.f7588b.iterator();
        while (it.hasNext()) {
            ((m) it.next()).b(messageDigest);
        }
    }

    @Override // Ic.f
    public final boolean equals(Object obj) {
        if (obj instanceof g) {
            return this.f7588b.equals(((g) obj).f7588b);
        }
        return false;
    }

    @Override // Ic.f
    public final int hashCode() {
        return this.f7588b.hashCode();
    }

    public g(ArrayList arrayList) {
        if (!arrayList.isEmpty()) {
            this.f7588b = arrayList;
            return;
        }
        throw new IllegalArgumentException("MultiTransformation must contain at least one Transformation");
    }
}
