package U8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a implements android.widget.CompoundButton.OnCheckedChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final U8.a.InterfaceC0232a f22218a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f22219b;

    /* JADX INFO: renamed from: U8.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public interface InterfaceC0232a {
        void i(int r1, android.widget.CompoundButton r2, boolean r3);
    }

    public a(U8.a.InterfaceC0232a r1, int r2) {
            r0 = this;
            r0.<init>()
            r0.f22218a = r1
            r0.f22219b = r2
            return
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(android.widget.CompoundButton r2, boolean r3) {
            r1 = this;
            U8.a$a r0 = r1.f22218a
            int r1 = r1.f22219b
            r0.i(r1, r2, r3)
            return
    }
}
