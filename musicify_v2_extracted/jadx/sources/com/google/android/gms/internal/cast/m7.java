package com.google.android.gms.internal.cast;

import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class m7 implements r7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i7 f53210a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final B1 f53211b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f53212c;

    public m7(B1 b10, i7 i7Var) {
        C4558z6 c4558z6 = A6.f52867a;
        this.f53211b = b10;
        this.f53212c = i7Var instanceof I6;
        this.f53210a = i7Var;
    }

    @Override // com.google.android.gms.internal.cast.r7
    public final K6 a() {
        i7 i7Var = this.f53210a;
        return i7Var instanceof K6 ? (K6) ((K6) i7Var).l(4, null) : i7Var.b().f();
    }

    @Override // com.google.android.gms.internal.cast.r7
    public final boolean b(K6 k10, K6 k11) {
        if (!k10.zzc.equals(k11.zzc)) {
            return false;
        }
        if (this.f53212c) {
            return ((I6) k10).zzb.equals(((I6) k11).zzb);
        }
        return true;
    }

    @Override // com.google.android.gms.internal.cast.r7
    public final void c(Object obj, Object obj2) {
        s7.b(obj, obj2);
        if (this.f53212c) {
            C4558z6 c4558z6 = A6.f52867a;
            if (((I6) obj2).zzb.f52878a.isEmpty()) {
                return;
            }
            throw null;
        }
    }

    @Override // com.google.android.gms.internal.cast.r7
    public final int d(K6 k10) {
        C4376d c4376d = k10.zzc;
        int i10 = c4376d.f53098c;
        if (i10 == -1) {
            c4376d.f53098c = 0;
            i10 = 0;
        }
        if (this.f53212c) {
            t7 t7Var = ((I6) k10).zzb.f52878a;
            if (t7Var.f53369b > 0) {
                C6.e(t7Var.b(0));
                throw null;
            }
            Iterator it = t7Var.c().iterator();
            if (it.hasNext()) {
                C6.e((Map.Entry) it.next());
                throw null;
            }
        }
        return i10;
    }

    @Override // com.google.android.gms.internal.cast.r7
    public final int e(K6 k10) {
        k10.zzc.getClass();
        if (this.f53212c) {
            return ((I6) k10).zzb.f52878a.hashCode() + 26870523;
        }
        return 506991;
    }

    @Override // com.google.android.gms.internal.cast.r7
    public final void f(Object obj, C4534w6 c4534w6) throws IOException {
        Iterator itB = ((I6) obj).zzb.b();
        if (itB.hasNext()) {
            ((B6) ((Map.Entry) itB.next()).getKey()).c();
            throw null;
        }
        ((K6) obj).zzc.getClass();
    }

    @Override // com.google.android.gms.internal.cast.r7
    public final boolean g(Object obj) {
        ((I6) obj).zzb.c();
        return true;
    }

    @Override // com.google.android.gms.internal.cast.r7
    public final void h(Object obj) {
        this.f53211b.getClass();
        C4376d c4376d = ((K6) obj).zzc;
        if (c4376d.f53099d) {
            c4376d.f53099d = false;
        }
        C4558z6 c4558z6 = A6.f52867a;
        ((I6) obj).zzb.a();
    }
}
