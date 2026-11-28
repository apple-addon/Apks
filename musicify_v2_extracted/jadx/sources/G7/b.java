package G7;

import android.content.Context;
import com.apple.android.music.commerce.billing.network.ITunesAuthApiImpl;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ITunesAuthApiImpl f5075a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f5076b = b.class.getSimpleName();

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        <T> T responseFromException(Class<T> cls, J7.a aVar);

        Object shouldRetryApiCall(int i10, Continuation<? super Boolean> continuation);
    }

    public b(Context context, ITunesAuthApiImpl iTunesAuthApiImpl) {
        this.f5075a = iTunesAuthApiImpl;
    }
}
