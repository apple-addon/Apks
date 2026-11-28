package pa;

import java.util.UUID;
import kotlin.jvm.internal.C19981l;
import p195J3.C2448C;

/* JADX INFO: renamed from: pa.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C21546a {

    /* JADX INFO: renamed from: a */
    public final String f69882a;

    /* JADX INFO: renamed from: b */
    public final String f69883b;

    /* JADX INFO: renamed from: c */
    public final String f69884c;

    /* JADX INFO: renamed from: d */
    public final String f69885d;

    /* JADX INFO: renamed from: e */
    public final UUID f69886e;

    /* JADX INFO: renamed from: f */
    public final String f69887f;

    /* JADX INFO: renamed from: g */
    public final String f69888g;

    /* JADX INFO: renamed from: h */
    public final String f69889h;

    /* JADX INFO: renamed from: i */
    public final String f69890i;

    public C21546a(String str, String str2, String str3, String str4, UUID uuid, String str5, String modelId, String str6, String str7) {
        C19981l.m26525g(modelId, "modelId");
        this.f69882a = str;
        this.f69883b = str2;
        this.f69884c = str3;
        this.f69885d = str4;
        this.f69886e = uuid;
        this.f69887f = str5;
        this.f69888g = modelId;
        this.f69889h = str6;
        this.f69890i = str7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21546a)) {
            return false;
        }
        C21546a c21546a = (C21546a) obj;
        return C19981l.m26521c(this.f69882a, c21546a.f69882a) && C19981l.m26521c(this.f69883b, c21546a.f69883b) && C19981l.m26521c(this.f69884c, c21546a.f69884c) && C19981l.m26521c(this.f69885d, c21546a.f69885d) && C19981l.m26521c(this.f69886e, c21546a.f69886e) && C19981l.m26521c(this.f69887f, c21546a.f69887f) && C19981l.m26521c(this.f69888g, c21546a.f69888g) && C19981l.m26521c(this.f69889h, c21546a.f69889h) && C19981l.m26521c(this.f69890i, c21546a.f69890i);
    }

    public final int hashCode() {
        return this.f69890i.hashCode() + C2448C.m3853a(C2448C.m3853a(C2448C.m3853a((this.f69886e.hashCode() + C2448C.m3853a(C2448C.m3853a(C2448C.m3853a(this.f69882a.hashCode() * 31, 31, this.f69883b), 31, this.f69884c), 31, this.f69885d)) * 31, 31, this.f69887f), 31, this.f69888g), 31, this.f69889h);
    }

    public final String toString() {
        return this.f69882a + ", " + this.f69883b + ", " + this.f69884c + ", " + this.f69885d + ", " + this.f69886e + ", " + this.f69887f + ", " + this.f69888g + " " + this.f69889h + " " + this.f69890i;
    }
}
