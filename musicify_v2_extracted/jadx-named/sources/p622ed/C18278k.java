package p622ed;

/* JADX INFO: renamed from: ed.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18278k {

    /* JADX INFO: renamed from: a */
    public Class<?> f58756a;

    /* JADX INFO: renamed from: b */
    public Class<?> f58757b;

    /* JADX INFO: renamed from: c */
    public Class<?> f58758c;

    public C18278k() {
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C18278k.class != obj.getClass()) {
            return false;
        }
        C18278k c18278k = (C18278k) obj;
        return this.f58756a.equals(c18278k.f58756a) && this.f58757b.equals(c18278k.f58757b) && C18279l.m24289b(this.f58758c, c18278k.f58758c);
    }

    public final int hashCode() {
        int iHashCode = (this.f58757b.hashCode() + (this.f58756a.hashCode() * 31)) * 31;
        Class<?> cls = this.f58758c;
        return iHashCode + (cls != null ? cls.hashCode() : 0);
    }

    public final String toString() {
        return "MultiClassKey{first=" + this.f58756a + ", second=" + this.f58757b + '}';
    }

    public C18278k(Class<?> cls, Class<?> cls2, Class<?> cls3) {
        this.f58756a = cls;
        this.f58757b = cls2;
        this.f58758c = cls3;
    }
}
