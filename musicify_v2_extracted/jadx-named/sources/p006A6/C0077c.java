package p006A6;

import androidx.media3.exoplayer.C9200c;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10427i0;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.video.VideoDetailFragment;
import p032Ba.C0315g;
import p047C3.C0549w;
import p083Dh.InterfaceC0871c;
import p083Dh.InterfaceC0873e;
import p1000zh.InterfaceC25919e;
import p188Ih.C2407e;
import p452Ve.InterfaceC7197g;
import p485X8.C7735m0;
import p870s8.C23125g;
import p987z3.InterfaceC25705F;

/* JADX INFO: renamed from: A6.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0077c implements InterfaceC0871c, C0549w.a, InterfaceC10427i0, InterfaceC7197g, InterfaceC0873e, InterfaceC25919e {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object f292a;

    public /* synthetic */ C0077c(C7735m0 c7735m0, MediaEntity mediaEntity) {
        this.f292a = c7735m0;
    }

    @Override // p083Dh.InterfaceC0873e
    public void accept(Object obj) {
        VideoDetailFragment videoDetailFragment = (VideoDetailFragment) this.f292a;
        videoDetailFragment.f52916d.m16160b();
        videoDetailFragment.onResponseError((Throwable) obj);
    }

    @Override // p083Dh.InterfaceC0871c
    public Object apply(Object obj, Object obj2) {
        SVMediaError sVMediaError = (SVMediaError) obj2;
        ((C10503a) this.f292a).f38384t.mo1744c((AbstractC10525l) obj);
        return sVMediaError;
    }

    @Override // p1000zh.InterfaceC25919e
    /* JADX INFO: renamed from: d */
    public void mo217d(C2407e.b bVar) {
        ((C23125g) this.f292a).f77206c = bVar;
    }

    @Override // com.airbnb.epoxy.InterfaceC10427i0
    /* JADX INFO: renamed from: g */
    public void mo218g(AbstractC10469w abstractC10469w, Object obj, int i10) {
        C7735m0 c7735m0 = (C7735m0) this.f292a;
        if (i10 == 4) {
            c7735m0.getClass();
        } else {
            c7735m0.getClass();
        }
    }

    @Override // p047C3.C0549w.a
    public void invoke(Object obj) {
        ((InterfaceC25705F.c) obj).onPlaylistMetadataChanged(((C9200c) this.f292a).f32171S);
    }

    @Override // p452Ve.InterfaceC7197g
    public void onSuccess(Object obj) {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        ((C0315g) this.f292a).invoke(obj);
    }

    public /* synthetic */ C0077c(Object obj) {
        this.f292a = obj;
    }
}
