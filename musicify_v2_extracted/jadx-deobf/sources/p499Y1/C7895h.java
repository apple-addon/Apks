package p499Y1;

/* JADX INFO: renamed from: Y1.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7895h extends C7890c {
    /* JADX INFO: renamed from: s */
    public static C7895h m10366s(String str) {
        C7895h c7895h = new C7895h(str.toCharArray());
        c7895h.f26952b = 0L;
        c7895h.m10364r(str.length() - 1);
        return c7895h;
    }

    @Override // p499Y1.C7890c
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof C7895h) && m10360f().equals(((C7895h) obj).m10360f())) {
            return true;
        }
        return super.equals(obj);
    }
}
