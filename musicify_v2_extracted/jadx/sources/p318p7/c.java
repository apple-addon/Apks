package p318p7;

import androidx.lifecycle.MutableLiveData;
import androidx.paging.AbstractC2935h;
import androidx.paging.e0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd;
import kotlin.jvm.internal.l;
import p413u3.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class c extends AbstractC2935h.b<Integer, MediaEntity> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f68132a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final MediaApiResponse f68133b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final MutableLiveData<MediaApiResponse> f68134c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public e0<MediaEntity> f68135d;

    public c(a aVar, MediaApiResponse mediaApiResponse, MediaApiQueryCmd queryCmd, MutableLiveData playlistLoadLiveData) {
        l.g(queryCmd, "queryCmd");
        l.g(playlistLoadLiveData, "playlistLoadLiveData");
        this.f68132a = aVar;
        this.f68133b = mediaApiResponse;
        this.f68134c = playlistLoadLiveData;
    }

    @Override // androidx.paging.AbstractC2935h.b
    public final AbstractC2935h<Integer, MediaEntity> a() {
        e0<MediaEntity> e0Var = this.f68135d;
        if (e0Var != null) {
            return e0Var;
        }
        d dVar = new d(this.f68132a, this.f68133b, this.f68134c);
        this.f68135d = dVar;
        return dVar;
    }
}
