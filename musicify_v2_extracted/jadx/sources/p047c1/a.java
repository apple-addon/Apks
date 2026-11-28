package p047c1;

import J3.C1366x;
import Ji.d;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import kotlin.jvm.internal.l;
import p253m2.i;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final XmlResourceParser f36365a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f36366b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d f36367c;

    public a(XmlResourceParser xmlResourceParser) {
        this.f36365a = xmlResourceParser;
        d dVar = new d();
        dVar.f9410a = new float[64];
        this.f36367c = dVar;
    }

    public final float a(TypedArray typedArray, String str, int i10, float f10) {
        if (i.d(this.f36365a, str)) {
            f10 = typedArray.getFloat(i10, f10);
        }
        b(typedArray.getChangingConfigurations());
        return f10;
    }

    public final void b(int i10) {
        this.f36366b = i10 | this.f36366b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return l.c(this.f36365a, aVar.f36365a) && this.f36366b == aVar.f36366b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f36366b) + (this.f36365a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("AndroidVectorParser(xmlParser=");
        sb2.append(this.f36365a);
        sb2.append(", config=");
        return C1366x.d(sb2, this.f36366b, ')');
    }
}
