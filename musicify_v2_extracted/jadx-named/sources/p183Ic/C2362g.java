package p183Ic;

import android.content.Context;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import p225Kc.InterfaceC3281v;

/* JADX INFO: renamed from: Ic.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2362g<T> implements InterfaceC2368m<T> {

    /* JADX INFO: renamed from: b */
    public final List f7668b;

    @SafeVarargs
    public C2362g(InterfaceC2368m<T>... interfaceC2368mArr) {
        if (interfaceC2368mArr.length == 0) {
            throw new IllegalArgumentException("MultiTransformation must contain at least one Transformation");
        }
        this.f7668b = Arrays.asList(interfaceC2368mArr);
    }

    @Override // p183Ic.InterfaceC2368m
    /* JADX INFO: renamed from: a */
    public final InterfaceC3281v<T> mo3730a(Context context, InterfaceC3281v<T> interfaceC3281v, int i10, int i11) {
        Iterator it = this.f7668b.iterator();
        InterfaceC3281v<T> interfaceC3281v2 = interfaceC3281v;
        while (it.hasNext()) {
            InterfaceC3281v<T> interfaceC3281vMo3730a = ((InterfaceC2368m) it.next()).mo3730a(context, interfaceC3281v2, i10, i11);
            if (interfaceC3281v2 != null && !interfaceC3281v2.equals(interfaceC3281v) && !interfaceC3281v2.equals(interfaceC3281vMo3730a)) {
                interfaceC3281v2.mo5162b();
            }
            interfaceC3281v2 = interfaceC3281vMo3730a;
        }
        return interfaceC3281v2;
    }

    @Override // p183Ic.InterfaceC2361f
    /* JADX INFO: renamed from: b */
    public final void mo3729b(MessageDigest messageDigest) {
        Iterator it = this.f7668b.iterator();
        while (it.hasNext()) {
            ((InterfaceC2368m) it.next()).mo3729b(messageDigest);
        }
    }

    @Override // p183Ic.InterfaceC2361f
    public final boolean equals(Object obj) {
        if (obj instanceof C2362g) {
            return this.f7668b.equals(((C2362g) obj).f7668b);
        }
        return false;
    }

    @Override // p183Ic.InterfaceC2361f
    public final int hashCode() {
        return this.f7668b.hashCode();
    }

    public C2362g(ArrayList arrayList) {
        if (!arrayList.isEmpty()) {
            this.f7668b = arrayList;
            return;
        }
        throw new IllegalArgumentException("MultiTransformation must contain at least one Transformation");
    }
}
