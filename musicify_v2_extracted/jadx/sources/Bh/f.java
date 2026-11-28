package Bh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f extends RuntimeException {
    private static final long serialVersionUID = 8517344746016032542L;

    public f() {
        super("Queue overflow due to illegal concurrent onNext calls or a bug in an operator");
    }
}
