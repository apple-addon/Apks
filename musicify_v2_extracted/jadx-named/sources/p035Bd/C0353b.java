package p035Bd;

import java.io.Serializable;
import java.lang.reflect.Array;

/* JADX INFO: renamed from: Bd.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0353b {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1219a = 1;

    /* JADX INFO: renamed from: b */
    public int f1220b;

    /* JADX INFO: renamed from: c */
    public Serializable f1221c;

    /* JADX INFO: renamed from: d */
    public Object f1222d;

    public /* synthetic */ C0353b() {
    }

    public boolean equals(Object obj) {
        switch (this.f1219a) {
            case 0:
                if (obj == this) {
                    return true;
                }
                if (C0358g.m587k((Class) this.f1221c, obj)) {
                    int length = Array.getLength(obj);
                    int i10 = this.f1220b;
                    if (length == i10) {
                        for (int i11 = 0; i11 < i10; i11++) {
                            Object obj2 = Array.get(this.f1222d, i11);
                            Object obj3 = Array.get(obj, i11);
                            if (obj2 == obj3 || obj2 == null || obj2.equals(obj3)) {
                            }
                        }
                        return true;
                    }
                }
                return false;
            default:
                return super.equals(obj);
        }
    }

    public C0353b(int i10, Class cls, Object obj) {
        this.f1221c = cls;
        this.f1220b = i10;
        this.f1222d = obj;
    }
}
