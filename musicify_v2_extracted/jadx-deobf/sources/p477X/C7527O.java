package p477X;

/* JADX INFO: renamed from: X.O */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7527O {

    /* JADX INFO: renamed from: a */
    public final int f25546a;

    public C7527O(int i10) {
        this.f25546a = i10;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C7527O) {
            if (this.f25546a == ((C7527O) obj).f25546a) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f25546a);
    }
}
