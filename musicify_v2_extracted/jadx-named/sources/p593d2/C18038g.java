package p593d2;

/* JADX INFO: renamed from: d2.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C18038g extends C18037f {

    /* JADX INFO: renamed from: m */
    public int f58044m;

    public C18038g(AbstractC18047p abstractC18047p) {
        super(abstractC18047p);
        if (abstractC18047p instanceof C18043l) {
            this.f58036e = C18037f.a.HORIZONTAL_DIMENSION;
        } else {
            this.f58036e = C18037f.a.VERTICAL_DIMENSION;
        }
    }

    @Override // p593d2.C18037f
    /* JADX INFO: renamed from: d */
    public final void mo24039d(int i10) {
        if (this.f58041j) {
            return;
        }
        this.f58041j = true;
        this.f58038g = i10;
        for (InterfaceC18035d interfaceC18035d : this.f58042k) {
            interfaceC18035d.mo24022a(interfaceC18035d);
        }
    }
}
