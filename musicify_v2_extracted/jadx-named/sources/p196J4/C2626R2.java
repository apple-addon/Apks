package p196J4;

import com.apple.android.music.commerce.WebViewModel;
import com.apple.android.music.utils.C15597y;
import p083Dh.InterfaceC0875g;
import p452Ve.InterfaceC7196f;
import p870s8.C23125g;

/* JADX INFO: renamed from: J4.R2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2626R2 implements C2672a3.g, InterfaceC7196f, InterfaceC0875g {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object f8346a;

    public /* synthetic */ C2626R2(Object obj) {
        this.f8346a = obj;
    }

    @Override // p083Dh.InterfaceC0875g
    /* JADX INFO: renamed from: apply */
    public Object mo32311apply(Object obj) {
        return ((C23125g) this.f8346a).f77213j;
    }

    @Override // p196J4.C2672a3.g
    /* JADX INFO: renamed from: f */
    public void mo219f(C2767q2.e eVar) {
        ((C2672a3) this.f8346a).f8482f.f8187t.prepare();
    }

    @Override // p452Ve.InterfaceC7196f
    public void onFailure(Exception exc) {
        WebViewModel.C11241b.b bVar = ((C15597y) this.f8346a).f52848c;
        if (bVar != null) {
            bVar.m15629b(null);
        }
    }
}
