package A6;

import Ba.C0964g;
import C3.C1004w;
import X8.m0;
import com.airbnb.epoxy.AbstractC3245w;
import com.airbnb.epoxy.i0;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.video.VideoDetailFragment;
import p509z3.F;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements Dh.c, C1004w.a, i0, Ve.g, Dh.e, p522zh.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f329a;

    public /* synthetic */ c(m0 m0Var, MediaEntity mediaEntity) {
        this.f329a = m0Var;
    }

    @Override // Dh.e
    public void accept(Object obj) {
        VideoDetailFragment videoDetailFragment = (VideoDetailFragment) this.f329a;
        videoDetailFragment.f51530d.b();
        videoDetailFragment.onResponseError((Throwable) obj);
    }

    @Override // Dh.c
    public Object apply(Object obj, Object obj2) {
        SVMediaError sVMediaError = (SVMediaError) obj2;
        ((com.apple.android.medialibrary.library.a) this.f329a).f37790t.c((com.apple.android.medialibrary.results.l) obj);
        return sVMediaError;
    }

    @Override // p522zh.e
    public void d(Ih.e.b bVar) {
        ((p379s8.g) this.f329a).f75475c = bVar;
    }

    @Override // com.airbnb.epoxy.i0
    public void g(AbstractC3245w abstractC3245w, Object obj, int i10) {
        m0 m0Var = (m0) this.f329a;
        if (i10 == 4) {
            m0Var.getClass();
        } else {
            m0Var.getClass();
        }
    }

    @Override // C3.C1004w.a
    public void invoke(Object obj) {
        ((F.c) obj).onPlaylistMetadataChanged(((androidx.media3.exoplayer.c) this.f329a).f31702S);
    }

    @Override // Ve.g
    public void onSuccess(Object obj) {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        ((C0964g) this.f329a).invoke(obj);
    }

    public /* synthetic */ c(Object obj) {
        this.f329a = obj;
    }
}
