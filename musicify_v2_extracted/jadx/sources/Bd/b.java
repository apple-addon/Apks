package Bd;

import java.io.Serializable;
import java.lang.reflect.Array;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1237a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1238b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Serializable f1239c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f1240d;

    public /* synthetic */ b() {
    }

    public boolean equals(Object obj) {
        switch (this.f1237a) {
            case 0:
                if (obj == this) {
                    return true;
                }
                if (g.k((Class) this.f1239c, obj)) {
                    int length = Array.getLength(obj);
                    int i10 = this.f1238b;
                    if (length == i10) {
                        for (int i11 = 0; i11 < i10; i11++) {
                            Object obj2 = Array.get(this.f1240d, i11);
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

    public b(int i10, Class cls, Object obj) {
        this.f1239c = cls;
        this.f1238b = i10;
        this.f1240d = obj;
    }
}
