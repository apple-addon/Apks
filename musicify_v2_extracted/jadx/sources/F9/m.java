package F9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class m implements Dh.c<Integer, Integer, Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f4126a;

    public m(boolean z10) {
        this.f4126a = z10;
    }

    @Override // Dh.c
    public final Boolean apply(Integer num, Integer num2) throws Throwable {
        Integer num3 = num;
        Integer num4 = num2;
        if (num3.intValue() == 0) {
            return !this.f4126a ? Boolean.FALSE : Boolean.FALSE;
        }
        return Boolean.valueOf(num3.equals(num4) && num3.intValue() != 0);
    }
}
