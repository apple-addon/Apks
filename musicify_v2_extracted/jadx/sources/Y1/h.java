package Y1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h extends c {
    public static h s(String str) {
        h hVar = new h(str.toCharArray());
        hVar.f26594b = 0L;
        hVar.r(str.length() - 1);
        return hVar;
    }

    @Override // Y1.c
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof h) && f().equals(((h) obj).f())) {
            return true;
        }
        return super.equals(obj);
    }
}
