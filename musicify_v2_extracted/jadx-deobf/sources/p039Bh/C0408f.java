package p039Bh;

/* JADX INFO: renamed from: Bh.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0408f extends RuntimeException {
    private static final long serialVersionUID = 8517344746016032542L;

    public C0408f() {
        super("Queue overflow due to illegal concurrent onNext calls or a bug in an operator");
    }
}
