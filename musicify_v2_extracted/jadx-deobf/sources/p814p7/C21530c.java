package p814p7;

import androidx.lifecycle.MutableLiveData;
import androidx.paging.AbstractC9315e0;
import androidx.paging.AbstractC9320h;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd;
import kotlin.jvm.internal.C19981l;
import p890u3.C23408a;

/* JADX INFO: renamed from: p7.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C21530c extends AbstractC9320h.b<Integer, MediaEntity> {

    /* JADX INFO: renamed from: a */
    public final C23408a f69819a;

    /* JADX INFO: renamed from: b */
    public final MediaApiResponse f69820b;

    /* JADX INFO: renamed from: c */
    public final MutableLiveData<MediaApiResponse> f69821c;

    /* JADX INFO: renamed from: d */
    public AbstractC9315e0<MediaEntity> f69822d;

    public C21530c(C23408a c23408a, MediaApiResponse mediaApiResponse, MediaApiQueryCmd queryCmd, MutableLiveData playlistLoadLiveData) {
        C19981l.m26525g(queryCmd, "queryCmd");
        C19981l.m26525g(playlistLoadLiveData, "playlistLoadLiveData");
        this.f69819a = c23408a;
        this.f69820b = mediaApiResponse;
        this.f69821c = playlistLoadLiveData;
    }

    @Override // androidx.paging.AbstractC9320h.b
    /* JADX INFO: renamed from: a */
    public final AbstractC9320h<Integer, MediaEntity> mo10791a() {
        AbstractC9315e0<MediaEntity> abstractC9315e0 = this.f69822d;
        if (abstractC9315e0 != null) {
            return abstractC9315e0;
        }
        C21531d c21531d = new C21531d(this.f69819a, this.f69820b, this.f69821c);
        this.f69822d = c21531d;
        return c21531d;
    }
}
