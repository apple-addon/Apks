package J4;

import Ve.InterfaceC2603f;
import com.apple.android.music.commerce.WebViewModel;
import com.apple.android.music.utils.C4184y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class R2 implements C1373a3.g, InterfaceC2603f, Dh.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f8253a;

    public /* synthetic */ R2(Object obj) {
        this.f8253a = obj;
    }

    @Override // Dh.g
    /* JADX INFO: renamed from: apply */
    public Object mo3apply(Object obj) {
        return ((p379s8.g) this.f8253a).f75482j;
    }

    @Override // J4.C1373a3.g
    public void f(C1452q2.e eVar) {
        ((C1373a3) this.f8253a).f8389f.f8095t.prepare();
    }

    @Override // Ve.InterfaceC2603f
    public void onFailure(Exception exc) {
        WebViewModel.b.C0474b c0474b = ((C4184y) this.f8253a).f51465c;
        if (c0474b != null) {
            c0474b.b(null);
        }
    }
}
