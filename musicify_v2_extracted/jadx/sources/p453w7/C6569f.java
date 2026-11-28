package p453w7;

import com.apple.android.music.collection.mediaapi.viewmodel.o;
import kotlin.jvm.internal.l;

/* JADX INFO: renamed from: w7.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6569f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f80478a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f80479b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final o f80480c;

    public C6569f() {
        throw null;
    }

    public C6569f(String str, String str2, o oVar) {
        this.f80478a = str;
        this.f80479b = str2;
        this.f80480c = oVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6569f)) {
            return false;
        }
        C6569f c6569f = (C6569f) obj;
        return l.c(this.f80478a, c6569f.f80478a) && l.c(this.f80479b, c6569f.f80479b) && l.c(this.f80480c, c6569f.f80480c);
    }

    public final int hashCode() {
        String str = this.f80478a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f80479b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        o oVar = this.f80480c;
        return (iHashCode2 + (oVar != null ? oVar.hashCode() : 0)) * 31;
    }

    public final String toString() {
        return "IdeasUIData(title=" + this.f80478a + ", queryText=" + this.f80479b + ", onClick=" + this.f80480c + ", id=null)";
    }
}
