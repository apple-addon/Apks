package p723k0;

import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.C19981l;
import p118F9.C1362h;
import p149Gj.C1732w;
import p292Nj.C4130u0;
import p985z1.C25664W;
import p985z1.C25672c;

/* JADX INFO: renamed from: k0.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C19632b implements CharSequence {

    /* JADX INFO: renamed from: a */
    public final List<C25672c.d<C25672c.a>> f63338a;

    /* JADX INFO: renamed from: b */
    public final List<C25672c.d<C25672c.a>> f63339b;

    /* JADX INFO: renamed from: c */
    public final CharSequence f63340c;

    /* JADX INFO: renamed from: d */
    public final long f63341d;

    /* JADX INFO: renamed from: e */
    public final C25664W f63342e;

    /* JADX INFO: renamed from: f */
    public final Pair<C19637g, C25664W> f63343f;

    public C19632b() {
        throw null;
    }

    public C19632b(CharSequence charSequence, long j10, C25664W c25664w, Pair pair, List list, List list2, int i10) {
        c25664w = (i10 & 4) != 0 ? null : c25664w;
        pair = (i10 & 8) != 0 ? null : pair;
        list = (i10 & 16) != 0 ? null : list;
        list2 = (i10 & 32) != 0 ? null : list2;
        this.f63338a = list;
        this.f63339b = list2;
        this.f63340c = charSequence instanceof C19632b ? ((C19632b) charSequence).f63340c : charSequence;
        this.f63341d = C4130u0.m6264h(charSequence.length(), j10);
        this.f63342e = c25664w != null ? new C25664W(C4130u0.m6264h(charSequence.length(), c25664w.f88247a)) : null;
        this.f63343f = pair != null ? Pair.copy$default(pair, null, new C25664W(C4130u0.m6264h(charSequence.length(), ((C25664W) pair.getSecond()).f88247a)), 1, null) : null;
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i10) {
        return this.f63340c.charAt(i10);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C19632b.class != obj.getClass()) {
            return false;
        }
        C19632b c19632b = (C19632b) obj;
        return C25664W.m31987c(this.f63341d, c19632b.f63341d) && C19981l.m26521c(this.f63342e, c19632b.f63342e) && C19981l.m26521c(this.f63343f, c19632b.f63343f) && C19981l.m26521c(this.f63338a, c19632b.f63338a) && C1732w.m2977v(this.f63340c, c19632b.f63340c);
    }

    public final int hashCode() {
        int iHashCode = this.f63340c.hashCode() * 31;
        int i10 = C25664W.f88246c;
        int iM2292b = C1362h.m2292b(iHashCode, 31, this.f63341d);
        C25664W c25664w = this.f63342e;
        int iHashCode2 = (iM2292b + (c25664w != null ? Long.hashCode(c25664w.f88247a) : 0)) * 31;
        Pair<C19637g, C25664W> pair = this.f63343f;
        int iHashCode3 = (iHashCode2 + (pair != null ? pair.hashCode() : 0)) * 31;
        List<C25672c.d<C25672c.a>> list = this.f63338a;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.f63340c.length();
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int i10, int i11) {
        return this.f63340c.subSequence(i10, i11);
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        return this.f63340c.toString();
    }
}
