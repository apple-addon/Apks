package p137G7;

import android.content.Context;
import com.apple.android.music.commerce.billing.network.ITunesAuthApiImpl;
import kotlin.coroutines.Continuation;
import p199J7.C2849a;

/* JADX INFO: renamed from: G7.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C1574b {

    /* JADX INFO: renamed from: a */
    public final ITunesAuthApiImpl f5113a;

    /* JADX INFO: renamed from: b */
    public final String f5114b = C1574b.class.getSimpleName();

    /* JADX INFO: renamed from: G7.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        <T> T responseFromException(Class<T> cls, C2849a c2849a);

        Object shouldRetryApiCall(int i10, Continuation<? super Boolean> continuation);
    }

    public C1574b(Context context, ITunesAuthApiImpl iTunesAuthApiImpl) {
        this.f5113a = iTunesAuthApiImpl;
    }
}
