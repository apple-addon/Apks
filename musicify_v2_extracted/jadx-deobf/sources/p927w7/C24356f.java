package p927w7;

import com.apple.android.music.collection.mediaapi.viewmodel.C11161o;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: w7.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C24356f {

    /* JADX INFO: renamed from: a */
    public final String f82313a;

    /* JADX INFO: renamed from: b */
    public final String f82314b;

    /* JADX INFO: renamed from: c */
    public final C11161o f82315c;

    public C24356f() {
        throw null;
    }

    public C24356f(String str, String str2, C11161o c11161o) {
        this.f82313a = str;
        this.f82314b = str2;
        this.f82315c = c11161o;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C24356f)) {
            return false;
        }
        C24356f c24356f = (C24356f) obj;
        return C19981l.m26521c(this.f82313a, c24356f.f82313a) && C19981l.m26521c(this.f82314b, c24356f.f82314b) && C19981l.m26521c(this.f82315c, c24356f.f82315c);
    }

    public final int hashCode() {
        String str = this.f82313a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f82314b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        C11161o c11161o = this.f82315c;
        return (iHashCode2 + (c11161o != null ? c11161o.hashCode() : 0)) * 31;
    }

    public final String toString() {
        return "IdeasUIData(title=" + this.f82313a + ", queryText=" + this.f82314b + ", onClick=" + this.f82315c + ", id=null)";
    }
}
