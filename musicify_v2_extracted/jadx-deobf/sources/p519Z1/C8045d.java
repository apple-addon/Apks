package p519Z1;

import java.util.ArrayList;
import java.util.Collections;
import p541a2.InterfaceC8382e;
import p573c2.C10111e;
import p573c2.C10116j;

/* JADX INFO: renamed from: Z1.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C8045d extends C8042a implements InterfaceC8382e {

    /* JADX INFO: renamed from: k0 */
    public final C8047f f27983k0;

    /* JADX INFO: renamed from: l0 */
    public final C8047f.d f27984l0;

    /* JADX INFO: renamed from: m0 */
    public final ArrayList<Object> f27985m0;

    public C8045d(C8047f c8047f, C8047f.d dVar) {
        super(c8047f);
        this.f27985m0 = new ArrayList<>();
        this.f27983k0 = c8047f;
        this.f27984l0 = dVar;
    }

    @Override // p519Z1.C8042a, p519Z1.InterfaceC8046e
    /* JADX INFO: renamed from: b */
    public final C10111e mo10566b() {
        return mo10594s();
    }

    /* JADX INFO: renamed from: q */
    public final void m10592q(Object... objArr) {
        Collections.addAll(this.f27985m0, objArr);
    }

    /* JADX INFO: renamed from: r */
    public final void m10593r() {
        super.apply();
    }

    /* JADX INFO: renamed from: s */
    public C10116j mo10594s() {
        return null;
    }

    @Override // p519Z1.C8042a, p519Z1.InterfaceC8046e
    public void apply() {
    }
}
