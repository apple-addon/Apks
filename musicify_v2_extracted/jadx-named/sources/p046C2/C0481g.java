package p046C2;

import androidx.credentials.playservices.HiddenActivity;
import com.apple.android.music.medialibrary.actions.RemoveOfflineAvailableMLAction;
import com.apple.android.music.search.C14662f;
import com.apple.android.music.search.fragments.viewpager.SearchActivityBaseFragment;
import java.util.concurrent.CountDownLatch;
import p083Dh.InterfaceC0873e;
import p083Dh.InterfaceC0875g;
import p452Ve.AbstractC7201k;
import p452Ve.InterfaceC7192b;
import p452Ve.InterfaceC7197g;

/* JADX INFO: renamed from: C2.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0481g implements InterfaceC7197g, InterfaceC0873e, InterfaceC0875g, InterfaceC7192b {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object f1595a;

    @Override // p083Dh.InterfaceC0873e
    public void accept(Object obj) {
        RemoveOfflineAvailableMLAction removeOfflineAvailableMLAction = (RemoveOfflineAvailableMLAction) this.f1595a;
        removeOfflineAvailableMLAction.mo1477a();
        removeOfflineAvailableMLAction.m16893q(removeOfflineAvailableMLAction.f46647g, "RemoveOfflineAvailableMLAction getPid threw for type " + removeOfflineAvailableMLAction.f46650j + ": " + ((Throwable) obj).getMessage());
    }

    @Override // p083Dh.InterfaceC0875g
    /* JADX INFO: renamed from: apply */
    public Object mo32311apply(Object obj) {
        return SearchActivityBaseFragment.m18907r1((SearchActivityBaseFragment) this.f1595a, (C14662f.a) obj);
    }

    @Override // p452Ve.InterfaceC7192b
    /* JADX INFO: renamed from: c */
    public Object mo45c(AbstractC7201k abstractC7201k) {
        ((CountDownLatch) this.f1595a).countDown();
        return null;
    }

    @Override // p452Ve.InterfaceC7197g
    public void onSuccess(Object obj) {
        int i10 = HiddenActivity.f30998c;
        ((C0483i) this.f1595a).invoke(obj);
    }
}
