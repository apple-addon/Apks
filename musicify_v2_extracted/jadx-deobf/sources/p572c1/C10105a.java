package p572c1;

import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import kotlin.jvm.internal.C19981l;
import p195J3.C2533x;
import p210Ji.C2932d;
import p758m2.C20567i;

/* JADX INFO: renamed from: c1.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C10105a {

    /* JADX INFO: renamed from: a */
    public final XmlResourceParser f36929a;

    /* JADX INFO: renamed from: b */
    public int f36930b = 0;

    /* JADX INFO: renamed from: c */
    public final C2932d f36931c;

    public C10105a(XmlResourceParser xmlResourceParser) {
        this.f36929a = xmlResourceParser;
        C2932d c2932d = new C2932d();
        c2932d.f9522a = new float[64];
        this.f36931c = c2932d;
    }

    /* JADX INFO: renamed from: a */
    public final float m14492a(TypedArray typedArray, String str, int i10, float f10) {
        if (C20567i.m27120d(this.f36929a, str)) {
            f10 = typedArray.getFloat(i10, f10);
        }
        m14493b(typedArray.getChangingConfigurations());
        return f10;
    }

    /* JADX INFO: renamed from: b */
    public final void m14493b(int i10) {
        this.f36930b = i10 | this.f36930b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10105a)) {
            return false;
        }
        C10105a c10105a = (C10105a) obj;
        return C19981l.m26521c(this.f36929a, c10105a.f36929a) && this.f36930b == c10105a.f36930b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f36930b) + (this.f36929a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("AndroidVectorParser(xmlParser=");
        sb2.append(this.f36929a);
        sb2.append(", config=");
        return C2533x.m4043d(sb2, this.f36930b, ')');
    }
}
