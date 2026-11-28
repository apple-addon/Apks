package hk;

import dk.AbstractC18182j;
import dk.InterfaceC18177e;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: hk.C */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18970C {

    /* JADX INFO: renamed from: a */
    public Object[] f60826a;

    /* JADX INFO: renamed from: b */
    public int[] f60827b;

    /* JADX INFO: renamed from: c */
    public int f60828c;

    /* JADX INFO: renamed from: hk.C$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public static final a f60829a = new a();
    }

    /* JADX INFO: renamed from: a */
    public final String m25169a() {
        StringBuilder sb2 = new StringBuilder("$");
        int i10 = this.f60828c + 1;
        for (int i11 = 0; i11 < i10; i11++) {
            Object obj = this.f60826a[i11];
            if (obj instanceof InterfaceC18177e) {
                InterfaceC18177e interfaceC18177e = (InterfaceC18177e) obj;
                if (!C19981l.m26521c(interfaceC18177e.getKind(), AbstractC18182j.b.f58489a)) {
                    int i12 = this.f60827b[i11];
                    if (i12 >= 0) {
                        sb2.append(".");
                        sb2.append(interfaceC18177e.mo24198e(i12));
                    }
                } else if (this.f60827b[i11] != -1) {
                    sb2.append("[");
                    sb2.append(this.f60827b[i11]);
                    sb2.append("]");
                }
            } else if (obj != a.f60829a) {
                sb2.append("['");
                sb2.append(obj);
                sb2.append("']");
            }
        }
        return sb2.toString();
    }

    public final String toString() {
        return m25169a();
    }
}
