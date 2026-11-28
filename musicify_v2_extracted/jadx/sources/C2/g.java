package C2;

import Ve.InterfaceC2599b;
import androidx.credentials.playservices.HiddenActivity;
import com.apple.android.music.medialibrary.actions.RemoveOfflineAvailableMLAction;
import com.apple.android.music.search.fragments.viewpager.SearchActivityBaseFragment;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g implements Ve.g, Dh.e, Dh.g, InterfaceC2599b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f1602a;

    @Override // Dh.e
    public void accept(Object obj) {
        RemoveOfflineAvailableMLAction removeOfflineAvailableMLAction = (RemoveOfflineAvailableMLAction) this.f1602a;
        removeOfflineAvailableMLAction.a();
        removeOfflineAvailableMLAction.q(removeOfflineAvailableMLAction.f45406g, "RemoveOfflineAvailableMLAction getPid threw for type " + removeOfflineAvailableMLAction.f45409j + ": " + ((Throwable) obj).getMessage());
    }

    @Override // Dh.g
    /* JADX INFO: renamed from: apply */
    public Object mo3apply(Object obj) {
        return SearchActivityBaseFragment.r1((SearchActivityBaseFragment) this.f1602a, (com.apple.android.music.search.f.a) obj);
    }

    @Override // Ve.InterfaceC2599b
    public Object c(Ve.k kVar) {
        ((CountDownLatch) this.f1602a).countDown();
        return null;
    }

    @Override // Ve.g
    public void onSuccess(Object obj) {
        int i10 = HiddenActivity.f30545c;
        ((i) this.f1602a).invoke(obj);
    }
}
