package p720jj;

import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: jj.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC19569a implements Comparable<AbstractC19569a> {
    /* JADX INFO: renamed from: a */
    public abstract EnumC19570b mo6107a();

    @Override // java.lang.Comparable
    public final int compareTo(AbstractC19569a abstractC19569a) {
        AbstractC19569a other = abstractC19569a;
        C19981l.m26525g(other, "other");
        return mo6107a().compareTo(other.mo6107a());
    }
}
