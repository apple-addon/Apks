package p329Pe;

import java.util.Objects;
import p452Ve.AbstractC7201k;
import p452Ve.C7202l;
import p452Ve.InterfaceC7192b;
import p452Ve.InterfaceC7198h;

/* JADX INFO: renamed from: Pe.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C4620d implements InterfaceC7192b, InterfaceC7198h {

    /* JADX INFO: renamed from: a */
    public final Object f15599a;

    @Override // p452Ve.InterfaceC7192b
    /* JADX INFO: renamed from: c */
    public Object mo45c(AbstractC7201k abstractC7201k) {
        boolean zMo9675o = abstractC7201k.mo9675o();
        C7202l c7202l = (C7202l) this.f15599a;
        if (!zMo9675o) {
            if (abstractC7201k.mo9670j() != null) {
                Exception excMo9670j = abstractC7201k.mo9670j();
                if (excMo9670j != null) {
                    c7202l.m9685a(excMo9670j);
                }
            } else {
                c7202l.m9688d(null);
            }
        }
        return c7202l.f24506a;
    }

    @Override // p452Ve.InterfaceC7198h
    public void onCanceled() {
        ((C7202l) this.f15599a).f24506a.m9681u();
    }

    public C4620d(C7202l c7202l) {
        Objects.requireNonNull(c7202l);
        this.f15599a = c7202l;
    }
}
