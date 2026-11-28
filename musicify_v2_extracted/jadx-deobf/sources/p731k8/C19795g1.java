package p731k8;

import androidx.lifecycle.AbstractC9187u;
import androidx.lifecycle.InterfaceC9129A;
import androidx.lifecycle.InterfaceC9131C;
import com.apple.android.music.concerts.ConcertHubLocationPickerFragment;

/* JADX INFO: renamed from: k8.g1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C19795g1 implements InterfaceC9129A {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ConcertHubLocationPickerFragment.C12211c f63978a;

    public C19795g1(ConcertHubLocationPickerFragment.C12211c c12211c) {
        this.f63978a = c12211c;
    }

    @Override // androidx.lifecycle.InterfaceC9129A
    /* JADX INFO: renamed from: i */
    public final void mo205i(InterfaceC9131C interfaceC9131C, AbstractC9187u.a aVar) {
        if (aVar == AbstractC9187u.a.ON_RESUME) {
            this.f63978a.invoke();
        }
    }
}
