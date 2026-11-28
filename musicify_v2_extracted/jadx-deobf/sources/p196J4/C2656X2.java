package p196J4;

import bi.C10076o;
import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.common.C11497D0;
import com.apple.android.music.model.CollectionItemView;
import kotlin.jvm.internal.C19981l;
import p083Dh.InterfaceC0873e;
import p174I3.C2190J;

/* JADX INFO: renamed from: J4.X2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2656X2 implements C2672a3.g, InterfaceC0873e {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ long f8435a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f8436b;

    public /* synthetic */ C2656X2(Object obj, long j10) {
        this.f8436b = obj;
        this.f8435a = j10;
    }

    @Override // p083Dh.InterfaceC0873e
    public void accept(Object obj) {
        AbstractC10525l results = (AbstractC10525l) obj;
        C19981l.m26525g(results, "results");
        if (results.getItemCount() > 0) {
            CollectionItemView itemAtIndex = results.getItemAtIndex(0);
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
            if (itemAtIndex.isDownloaded()) {
                AppleMusicApplication.C10544d c10544d = (AppleMusicApplication.C10544d) this.f8436b;
                c10544d.getClass();
                long j10 = this.f8435a;
                if (j10 > 0) {
                    AppleMusicApplication.this.f38487x.mo316c(AppleMusicApplication.C10544d.m15197e(4, C10076o.m14392v(Long.valueOf(j10))).m32295j(new C2190J(c10544d, 2), new C11497D0().m15767a()));
                }
            }
        }
    }

    @Override // p196J4.C2672a3.g
    /* JADX INFO: renamed from: f */
    public void mo219f(C2767q2.e eVar) {
        ((C2672a3) this.f8436b).f8482f.f8187t.seekTo(this.f8435a);
    }
}
