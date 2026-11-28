package bb;

import com.apple.android.music.social.lightidentity.C15221a;
import com.apple.android.music.utils.ExtensionsKt;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: bb.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class RunnableC9914h implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f36158a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f36159b;

    public /* synthetic */ RunnableC9914h(Object obj, int i10) {
        this.f36158a = i10;
        this.f36159b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f36158a) {
            case 0:
                ExtensionsKt.m19317w((C15221a) this.f36159b);
                return;
            default:
                try {
                    super/*android.app.Activity*/.onBackPressed();
                    return;
                } catch (IllegalStateException e10) {
                    if (!C19981l.m26521c(e10.getMessage(), "Can not perform this action after onSaveInstanceState")) {
                        throw e10;
                    }
                    return;
                } catch (NullPointerException e11) {
                    if (!C19981l.m26521c(e11.getMessage(), "Attempt to invoke virtual method 'android.os.Handler android.app.FragmentHostCallback.getHandler()' on a null object reference")) {
                        throw e11;
                    }
                    return;
                }
        }
    }
}
