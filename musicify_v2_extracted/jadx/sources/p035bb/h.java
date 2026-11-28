package p035bb;

import com.apple.android.music.social.lightidentity.a;
import com.apple.android.music.utils.ExtensionsKt;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class h implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35611a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f35612b;

    public /* synthetic */ h(Object obj, int i10) {
        this.f35611a = i10;
        this.f35612b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f35611a) {
            case 0:
                ExtensionsKt.w((a) this.f35612b);
                return;
            default:
                try {
                    super/*android.app.Activity*/.onBackPressed();
                    return;
                } catch (IllegalStateException e10) {
                    if (!l.c(e10.getMessage(), "Can not perform this action after onSaveInstanceState")) {
                        throw e10;
                    }
                    return;
                } catch (NullPointerException e11) {
                    if (!l.c(e11.getMessage(), "Attempt to invoke virtual method 'android.os.Handler android.app.FragmentHostCallback.getHandler()' on a null object reference")) {
                        throw e11;
                    }
                    return;
                }
        }
    }
}
